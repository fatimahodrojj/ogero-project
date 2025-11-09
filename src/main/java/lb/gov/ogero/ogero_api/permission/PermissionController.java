package lb.gov.ogero.ogero_api.permission;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/permissions")
public class PermissionController {

    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @GetMapping
    public Iterable<Permission> all() {
        return permissionService.findAll();
    }

    @GetMapping("/{id}")
    public Permission byId(@PathVariable Long id) {
        return permissionService.findById(id);
    }

    @PostMapping
    public Permission create(@RequestBody Permission p) {
        return permissionService.create(p);
    }

    @PutMapping("/{id}")
    public Permission update(@PathVariable Long id, @RequestBody Permission p) {
        return permissionService.update(id, p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        permissionService.delete(id);
    }
}
