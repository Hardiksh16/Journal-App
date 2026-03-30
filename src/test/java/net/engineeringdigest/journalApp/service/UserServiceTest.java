package net.engineeringdigest.journalApp.service;

import static org.junit.jupiter.api.Assertions.*;

import net.engineeringdigest.entity.User;
import net.engineeringdigest.repository.UserRepository;
import net.engineeringdigest.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ArgumentsSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    @Test
    public void testFindByUserName(){
       assertEquals("Ram",userRepository.findByUserName("Ram").getUserName());
    //
    }

    @ParameterizedTest
    @ArgumentsSource(UserArgumentsProvider.class)
    public void testSaveNewUser(User user){
        assertTrue(userService.saveNewUser(user));

    }

    @ParameterizedTest
    @CsvSource({
            "8,5,3",
            "10,5,5",
            "10,10,6"

    })
    public void test(int a, int b, int expected){
        assertEquals(expected,a - b);

    }

}
