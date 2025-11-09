package lb.gov.ogero.ogero_api.permission;

import java.util.Optional;
import org.springframework.data.repository.CrudRepository;

public interface PermissionRepository extends CrudRepository<Permission, Long> {
    Optional<Permission> findByName(String name);
}
