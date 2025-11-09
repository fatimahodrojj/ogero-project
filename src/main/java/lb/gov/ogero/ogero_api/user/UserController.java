package lb.gov.ogero.ogero_api.user;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> all() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public User byId(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PostMapping
    public User create(@RequestBody User u) {
        return userService.create(u, true); // يشفّر الباسورد إذا موجود
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User u) {
        return userService.update(id, u, true);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }

    
    @PostMapping("/{userId}/roles/{roleId}")
    public User addRole(@PathVariable Long userId, @PathVariable Long roleId) {
        return userService.addRoleToUser(userId, roleId);
    }

    @DeleteMapping("/{userId}/roles/{roleId}")
    public User removeRole(@PathVariable Long userId, @PathVariable Long roleId) {
        return userService.removeRoleFromUser(userId, roleId);
    }
}
