package useCases;

import globals.State;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.times;

@DisplayName("LogOutUser")
public class LogOutUserTests {

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(LogOutUser.class, new LogOutUser());
    }

    @Test
    @DisplayName("sets current user as to optional empty when execute called")
    void test02() {
        LogOutUser logOutUser = new LogOutUser();
        try (MockedStatic<State> mockState = Mockito.mockStatic(State.class)) {
            assertDoesNotThrow(() -> logOutUser.execute());
            mockState.verify(() -> State.setCurrentUser(Optional.empty()), times(1));
        }
    }
}