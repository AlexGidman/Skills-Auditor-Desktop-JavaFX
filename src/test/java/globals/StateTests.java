package globals;

import domain.User;
import domain.utility.Validator;
import exceptions.NoUserLoggedInException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.interfaces.CategoryRepository;
import repositories.interfaces.SkillRepository;
import repositories.interfaces.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class StateTests {
    static CategoryRepository TEST_CATEGORY_REPO = Mockito.mock(CategoryRepository.class);
    static SkillRepository TEST_SKILLS_REPO = Mockito.mock(SkillRepository.class);
    static UserRepository TEST_USERS_REPO = Mockito.mock(UserRepository.class);

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(State.class, new State());
    }

    @Test
    @DisplayName("throws NoUserLoggedInException if getCurrentUSer called with no currentUser ")
    void test02() {
        assertThrows(NoUserLoggedInException.class, () -> State.getCurrentUser());
    }

    @Test
    @DisplayName("throws IllegalArgumentException when setCurrentUser passed null user value")
    void test04() {
        String ERROR_MESSAGE = "State user cannot be null";
        try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
            mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                    .thenThrow(new IllegalArgumentException(ERROR_MESSAGE));
            assertThrows(IllegalArgumentException.class, () -> State.setCurrentUser(null));
        }
    }

    @Test
    @DisplayName("returns currentUser when getCurrentUSer called after valid user passed to " +
            "setCurrentUser")
    void test05() throws NoUserLoggedInException {
        User MOCK_USER = Mockito.mock(User.class);
        State.setCurrentUser(Optional.of(MOCK_USER));
        assertEquals(MOCK_USER, State.getCurrentUser());
    }
}
