package lb.gov.ogero.ogero_api.auth;

import lb.gov.ogero.ogero_api.auth.dto.AuthResponse;
import lb.gov.ogero.ogero_api.auth.dto.LoginRequest;
import lb.gov.ogero.ogero_api.auth.dto.RegisterRequest;
import lb.gov.ogero.ogero_api.role.Role;
import lb.gov.ogero.ogero_api.role.RoleRepository;
import lb.gov.ogero.ogero_api.user.User;
import lb.gov.ogero.ogero_api.user.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authManager,
                          JwtService jwtService,
                          UserRepository userRepository,
                          RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("username exists");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("email exists");
        }

        User u = new User();
        u.setUsername(request.getUsername());
        u.setEmail(request.getEmail());
        u.setPassword(passwordEncoder.encode(request.getPassword()));

 
        Set<Role> roles = new HashSet<>();
        if (request.getRoleIds() != null && !request.getRoleIds().isEmpty()) {
            request.getRoleIds().forEach(id ->
                    roleRepository.findById(id).ifPresent(roles::add)
            );
        } else {
           
            roleRepository.findByName("USER").ifPresent(roles::add);
        }
        u.setRoles(roles);

        userRepository.save(u);

        String token = jwtService.generateToken(u.getUsername());
        return new AuthResponse(u.getId(), u.getUsername(), token);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword()
                )
        );

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user.getUsername());
        return new AuthResponse(user.getId(), user.getUsername(), token);
    }
}
