package lb.gov.ogero.ogero_api.permission;

import lb.gov.ogero.ogero_api.ResourceNotFoundException; // حسب مكانك الحالي
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional
public class PermissionService {

    private final PermissionRepository permissionRepository;

    public PermissionService(PermissionRepository permissionRepository) {
        this.permissionRepository = permissionRepository;
    }

    public Iterable<Permission> findAll() {
        return permissionRepository.findAll();
    }

    public Permission findById(Long id) {
        return permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permission not found: " + id));
    }

    public Permission create(Permission p) {
        
        try { p.setId(null); } catch (Exception ignored) {}
        return permissionRepository.save(p);
    }

    public Permission update(Long id, Permission payload) {
        Permission existing = findById(id);
      
        payload.setId(existing.getId());
        return permissionRepository.save(payload);
    }

    public void delete(Long id) {
     
        if (!permissionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Permission not found: " + id);
        }
        permissionRepository.deleteById(id);
    }
}
