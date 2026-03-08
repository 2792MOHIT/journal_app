package in.arya.journalApp.controllers;

import in.arya.journalApp.entity.User;
import in.arya.journalApp.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
@Slf4j
public class PublicController {

    @Autowired
    private UserService userService;

    @PostMapping("create-user")
    public ResponseEntity<?> createUser(@RequestBody User user) {
        try {
            log.info("createUser in public controller in info");
            log.trace("createUser in public controller in trace");
            return ResponseEntity.status(201).body(userService.saveNewUser(user));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/health-check")
    public String healthCheck() {
        return "OK";
    }
}
