package lb.gov.ogero.ogero_api.common;

import jakarta.transaction.Transactional;
import lb.gov.ogero.ogero_api.permission.Permission;
import lb.gov.ogero.ogero_api.permission.PermissionRepository;
import lb.gov.ogero.ogero_api.role.Role;
import lb.gov.ogero.ogero_api.role.RoleRepository;
import lb.gov.ogero.ogero_api.user.User;
import lb.gov.ogero.ogero_api.user.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DataLoader {

    @Transactional
    void init(RoleRepository roleRepo,
              PermissionRepository permRepo,
              UserRepository userRepo,
              PasswordEncoder encoder) {

        // -------- 1) Roles --------
        Role admin = roleRepo.findByName("ADMIN")
                .orElseGet(() -> roleRepo.save(new Role(null, "ADMIN")));

        Role user = roleRepo.findByName("USER")
                .orElseGet(() -> roleRepo.save(new Role(null, "USER")));

        // -------- 2) Permissions --------
        Permission pReadUsers;
        pReadUsers = permRepo.findByName("READ_USERS")
                .orElseGet(() -> permRepo.save(new Permission(null, "READ_USERS")));

        Permission pManageRoles = permRepo.findByName("MANAGE_ROLES")
                .orElseGet(() -> permRepo.save(new Permission(null, "MANAGE_ROLES")));

        Permission pManagePerms = permRepo.findByName("MANAGE_PERMISSIONS")
                .orElseGet(() -> permRepo.save(new Permission(null, "MANAGE_PERMISSIONS")));

        // اربط الـ permissions مع admin
        admin.getPermissions().add(pReadUsers);
        admin.getPermissions().add(pManageRoles);
        admin.getPermissions().add(pManagePerms);
        roleRepo.save(admin);

        // -------- 3) Default Admin User --------
        Optional<User> existingAdmin = userRepo.findByEmail("admin@ogero.local");
        if (existingAdmin.isEmpty()) {
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setEmail("admin@ogero.local");
            adminUser.setPassword(encoder.encode("Admin@123"));
            adminUser.getRoles().add(admin);
            userRepo.save(adminUser);
        }
    }
}
