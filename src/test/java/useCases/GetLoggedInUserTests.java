package useCases;

import domain.User;
import exceptions.NoUserLoggedInException;
import globals.State;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("GetLoggedInUser")
public class GetLoggedInUserTests {
    static State state;
    static User TEST_USER;


    @BeforeAll
    static void setup() {
        TEST_USER = Mockito.mock(User.class);
    }


    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(GetLoggedInUser.class, new GetLoggedInUser());
    }

    @Test
    @DisplayName("returns current user when execute called and there is a user set")
    void test02() throws NoUserLoggedInException {
        try (MockedStatic<State> mockState = Mockito.mockStatic(State.class)) {
            mockState.when(() -> State.getCurrentUser()).thenReturn(TEST_USER);
            assertEquals(TEST_USER, new GetLoggedInUser().execute());
        }
    }

    @Test
    @DisplayName("throws NoUserLoggedInException when execute called and there is not a user set")
    void test03() {
        NoUserLoggedInException EXCEPTION = Mockito.mock(NoUserLoggedInException.class);
        try (MockedStatic<State> mockState = Mockito.mockStatic(State.class)) {
            mockState.when(() -> State.getCurrentUser()).thenThrow(EXCEPTION);
            assertThrows(NoUserLoggedInException.class, () -> new GetLoggedInUser().execute());
        }
    }

}