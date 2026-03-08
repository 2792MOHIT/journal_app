package in.arya.journalApp.controllers;

import in.arya.journalApp.entity.User;
import in.arya.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @GetMapping("/all-users")
    public ResponseEntity<?> getAllUsers() {
        List<User> allUsers = userService.getAll();

        return !CollectionUtils.isEmpty(allUsers) ? ResponseEntity.ok(allUsers) : ResponseEntity.notFound().build();
    }

    @PostMapping("create-admin-user")
    public void createUser(@RequestBody User user) {
        userService.saveAdmin(user);
    }
}
