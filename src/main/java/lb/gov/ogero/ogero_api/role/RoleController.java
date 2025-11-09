package lb.gov.ogero.ogero_api.role;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    public Iterable<Role> all() {
        return roleService.findAll();
    }

    @GetMapping("/{id}")
    public Role byId(@PathVariable Long id) {
        return roleService.findById(id);
    }

    @PostMapping
    public Role create(@RequestBody Role r) {
        return roleService.create(r);
    }

    @PutMapping("/{id}")
    public Role update(@PathVariable Long id, @RequestBody Role r) {
        return roleService.update(id, r);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        roleService.delete(id);
    }

   
    @PostMapping("/{roleId}/permissions/{permissionId}")
    public Role addPermission(@PathVariable Long roleId, @PathVariable Long permissionId) {
        return roleService.addPermissionToRole(roleId, permissionId);
    }

    @DeleteMapping("/{roleId}/permissions/{permissionId}")
    public Role removePermission(@PathVariable Long roleId, @PathVariable Long permissionId) {
        return roleService.removePermissionFromRole(roleId, permissionId);
    }
}
