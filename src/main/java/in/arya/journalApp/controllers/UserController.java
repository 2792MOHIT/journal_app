package in.arya.journalApp.controllers;

import in.arya.journalApp.entity.User;
import in.arya.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PutMapping()
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        try {
            User userInDb = userService.findByUserName(username);
            userInDb.setUsername(user.getUsername());
            userInDb.setPassword(user.getPassword());
            return ResponseEntity.ok(userService.saveNewUser(userInDb));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        try {
            User userInDb = userService.findByUserName(username);
            boolean deleted = userService.deleteByUserName(username);
            if (deleted) {
                return ResponseEntity.ok(userInDb);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

}
