package in.arya.journalApp.service;

import in.arya.journalApp.entity.User;
import in.arya.journalApp.repository.UserRepository;
import net.bytebuddy.implementation.bind.annotation.IgnoreForBinding;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("qa")
@SpringBootTest
public class UserServiceTests {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @ParameterizedTest
    @ArgumentsSource(UserArgumentsProvider.class)
    public void testUser(User user) {
        User savedUser = userService.saveNewUser(user);
        assertNotNull(savedUser.getId());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "ram",
            "shyam",
            "ADMIN"
    })
    public void testFindByUserName(String userName) {
        User user = userRepository.findByUsername(userName);
        assertNotNull(user, "User not found : " + userName);
    }

    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,2,4",
            "3,3,6"
    })
    public void test(int a, int b, int expected){
        assertEquals(expected, a + b);
    }
}
