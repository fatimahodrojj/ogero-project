package lb.gov.ogero.ogero_api.user;

import lb.gov.ogero.ogero_api.ResourceNotFoundException;
import lb.gov.ogero.ogero_api.role.Role;
import lb.gov.ogero.ogero_api.role.RoleRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    public User create(User u, boolean encodePassword) {
        u.setId(null);
        if (encodePassword && u.getPassword() != null) {
            u.setPassword(passwordEncoder.encode(u.getPassword()));
        }
        return userRepository.save(u);
    }

    public User update(Long id, User payload, boolean encodePassword) {
        User existing = findById(id);
        existing.setUsername(payload.getUsername());
        existing.setEmail(payload.getEmail());
        if (payload.getPassword() != null && !payload.getPassword().isBlank()) {
            existing.setPassword(encodePassword ? passwordEncoder.encode(payload.getPassword()) : payload.getPassword());
        }
        return userRepository.save(existing);
    }

    public void delete(Long id) {
        User existing = findById(id);
        userRepository.delete(existing);
    }

    public User addRoleToUser(Long userId, Long roleId) {
        User user = findById(userId);
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + roleId));
        user.getRoles().add(role);
        return userRepository.save(user);
    }

    public User removeRoleFromUser(Long userId, Long roleId) {
        User user = findById(userId);
        user.getRoles().removeIf(r -> r.getId().equals(roleId));
        return userRepository.save(user);
    }
}
