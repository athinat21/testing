package com.testing.fundamental.advanced;

import com.testing.fundamental.advanced.model.User;
import com.testing.fundamental.advanced.repository.UserRepository;
import com.testing.fundamental.advanced.service.UserService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) //aktivizon Mockiton
@SpringBootTest
public class UserServiceTest {

    //mockito krijon nje version fake te kesaj klase
    //qe imiton sjelljen e vertete te repos
    //por pa u lidh me nje baze te dhenash
    @Mock
    private UserRepository userRepository;

    //mockito merr automatikisht objektet e klasave
    // qe krijohen me @Mock dhe do ti injektoje ne fushat
    //perkatese te klases qe testojme
    @InjectMocks
    private UserService userService;

    //test i parametrizuar per krijiin e perdoruesve
    @ParameterizedTest
    @CsvSource(
            {"Ana, 25, ana@gmail.com",
            "Tom, 30, tom@gmail.com",
            "Bob, 30, bob@gmail.com"
            })
    void createUser_shouldWorkWithValidData(String name, int age, String email){
        //simulojme krijiin e perdoruesit dhe ruajtja e tji ne repo
        User user = new User(name, age, email);
        when(userRepository.save(any(User.class))).thenReturn(user);
        //kjo metode perdoret per te specifikuar se kur userRepository.save(...)
        //thirret me nje objekt User, duhet te kthehet nje rezultat i caktuar
        // qe ne kete rast eshteobjekti user
        //any(User.class) eshte nje matcher i ofruar nga mockito qe tregon
        //se do te pranohet cdo objekt qe eshte nje shembull i klases User

        User createdUser = userService.createUser(name, age, email);

        //verifikimin
        assertNotNull(createdUser);
        assertEquals(name, createdUser.getName());
        assertEquals(age, createdUser.getAge());
        assertEquals(email, createdUser.getEmail());

        //verifiko qe metoda save() eshte thirrur sakte
        verify(userRepository, times(1)).save(any(User.class));

    }

    @ParameterizedTest
    @CsvSource(
            {"Ana, 12, ana@gmail.com"
            })

    void createUser_shouldthrowAnException(String name, int age, String email){
        assertThrows(IllegalArgumentException.class, () ->{
            userService.createUser(name, age, email);
        });
    }

    //test qe verifikon validimin e formatit te emailit
    @ParameterizedTest
    @CsvSource({
            "Ana, 34, invalidEmail.com",
            "Tom, 31, @example.com"
    })
    void createUser_shouldThrownException_whenEmailIsInvalid(String name, int age, String email){
        if (email.equals("athina.tumani@gmail.com")){
            User user = new User(name, age, email);
                    when(userRepository.save(user)).thenReturn(user);

            //krijo user duke perdor userService
            User createdUser = userService.createUser(name, age, email);
            assertEquals(name, createdUser.getName());
            assertEquals(email, createdUser.getEmail());
        } else {
            //poho qe do te hidhet nje exception kur kemi email jo korekt
            assertThrows(IllegalArgumentException.class, () ->
            {userService.createUser(name, age, email);
            });
        }
    }
}
