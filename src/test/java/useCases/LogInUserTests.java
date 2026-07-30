package useCases;

import domain.Password;
import domain.User;
import exceptions.InvalidPasswordException;
import exceptions.UserDoesNotExistException;
import globals.State;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.UserRepositoryImpl;
import repositories.interfaces.UserRepository;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("LogInUser")
public class LogInUserTests {
    static User TEST_USER = Mockito.mock(User.class);
    static String TEST_USERNAME = "TEST_USERNAME";
    static String TEST_PASSWORD = "TEST_PASSWORD";
    static Password MOCK_PASSWORD_IMPL = Mockito.mock(Password.class);
    static UserRepository userRepository = Mockito.mock(UserRepositoryImpl.class);


    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(LoginUser.class, new LoginUser(userRepository));
    }

    @Test
    @DisplayName("sets current user as logged in when execute passed valid username and password")
    void test02() {
        when(TEST_USER.getEmail()).thenReturn(TEST_USERNAME);
        when(MOCK_PASSWORD_IMPL.checkPasswordMatches(TEST_PASSWORD)).thenReturn(true);
        when(TEST_USER.getPassword()).thenReturn(MOCK_PASSWORD_IMPL);
        when(userRepository.getAll()).thenReturn(Arrays.asList(TEST_USER));
        LoginUser loginUser = new LoginUser(userRepository);
        try (MockedStatic<State> mockState = Mockito.mockStatic(State.class)) {
            assertDoesNotThrow(() -> loginUser.execute(TEST_USERNAME, TEST_PASSWORD));
            mockState.verify(() -> State.setCurrentUser(Optional.of(TEST_USER)), times(1));
        }
    }

    @Test
    @DisplayName("throws UserDoesNotExistException when execute is passed username that does not " +
            "match user email in the user repository")
    void test03() {
        when(TEST_USER.getEmail()).thenReturn(TEST_USERNAME);
        when(userRepository.getAll()).thenReturn(Arrays.asList());
        LoginUser loginUser = new LoginUser(userRepository);
        try (MockedStatic<State> mockState = Mockito.mockStatic(State.class)) {
            assertThrows(UserDoesNotExistException.class, () -> loginUser.execute(TEST_USERNAME,
                    TEST_PASSWORD));
            mockState.verify(() -> State.setCurrentUser(Optional.of(TEST_USER)), never());
        }

    }

    @Test
    @DisplayName("throws InvalidPasswordException when execute is passed password that does not " +
            "match user password in the user repository")
    void test04() {
        String WRONG_PASSWORD = "WRONG_PASSWORD";
        when(TEST_USER.getEmail()).thenReturn(TEST_USERNAME);
        when(MOCK_PASSWORD_IMPL.checkPasswordMatches(WRONG_PASSWORD)).thenReturn(false);
        when(TEST_USER.getPassword()).thenReturn(MOCK_PASSWORD_IMPL);
        when(userRepository.getAll()).thenReturn(Arrays.asList(TEST_USER));
        LoginUser loginUser = new LoginUser(userRepository);
        try (MockedStatic<State> mockState = Mockito.mockStatic(State.class)) {
            assertThrows(InvalidPasswordException.class, () -> loginUser.execute(TEST_USERNAME,
                    WRONG_PASSWORD));
            mockState.verify(() -> State.setCurrentUser(Optional.of(TEST_USER)), never());
        }
    }

}