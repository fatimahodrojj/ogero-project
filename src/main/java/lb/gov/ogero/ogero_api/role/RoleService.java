package lb.gov.ogero.ogero_api.role;

import lb.gov.ogero.ogero_api.ResourceNotFoundException; // حسب مكانك الحالي
import lb.gov.ogero.ogero_api.permission.Permission;
import lb.gov.ogero.ogero_api.permission.PermissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public RoleService(RoleRepository roleRepository, PermissionRepository permissionRepository) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    public Iterable<Role> findAll() {
        return roleRepository.findAll();
    }

    public Role findById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + id));
    }

    public Role create(Role r) {
        try { r.setId(null); } catch (Exception ignored) {}
        return roleRepository.save(r);
    }

    public Role update(Long id, Role payload) {
        Role existing = findById(id);
        payload.setId(existing.getId());
        return roleRepository.save(payload);
    }

    public void delete(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Role not found: " + id);
        }
        roleRepository.deleteById(id);
    }

    public Role addPermissionToRole(Long roleId, Long permissionId) {
        Role role = findById(roleId);
        Permission perm = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Permission not found: " + permissionId));
        try { role.getPermissions().add(perm); } catch (Exception ignored) {}
        return roleRepository.save(role);
    }

    public Role removePermissionFromRole(Long roleId, Long permissionId) {
        Role role = findById(roleId);
        try { role.getPermissions().removeIf(p -> p.getId().equals(permissionId)); } catch (Exception ignored) {}
        return roleRepository.save(role);
    }
}
