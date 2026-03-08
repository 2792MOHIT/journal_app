package in.arya.journalApp.service;

import in.arya.journalApp.entity.User;
import in.arya.journalApp.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    @Lazy
    private JournalEntryService journalEntryService;

    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User saveNewUser(User user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            user.setRoles(Arrays.asList("USER"));
            return userRepository.save(user);
        } catch (Exception e) {
//            log.error("Error saving user for username : {} ", user.getUsername(),e);
            log.error("Error saving user");
            log.warn("Warning saving user");
            log.info("Info saving user");
            log.trace("Trace saving user");
            log.debug("Debug saving user");
            throw new RuntimeException("User save failed");
        }
    }

    public void saveAdmin(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Arrays.asList("ADMIN", "USER"));
        userRepository.save(user);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public Optional<User> findById(ObjectId id) {
        return userRepository.findById(id);
    }

    public User findByUserName(String userName) {
        return userRepository.findByUsername(userName);
    }

    public void deleteById(ObjectId id) {
        userRepository.deleteById(id);
    }

    @Transactional
    public boolean deleteByUserName(String userName) {
        User user = findByUserName(userName);
        user.getJournalEntries().stream().forEach(journalEntry -> journalEntryService.deleteById(journalEntry.getId()));
        return userRepository.deleteByUsername(userName);
    }
}
