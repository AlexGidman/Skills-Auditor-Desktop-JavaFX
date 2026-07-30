package exceptions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Exceptions")
public class ExceptionTests {
    final String ERROR_MESSAGE = "Task failed succesfully";

    @Nested
    @DisplayName("EntryAlreadyExistsException")
    public class EntryAlreadyExistsExceptionTests {

        @Test
        @DisplayName("should initialise when errorMessage passed to constructor")
        void test01() {
            assertInstanceOf(EntryAlreadyExistsException.class,
                    new EntryAlreadyExistsException(ERROR_MESSAGE));
        }

        @Test
        @DisplayName("returns errorMessage when getMessage called")
        void test02() {
            EntryAlreadyExistsException exception = new EntryAlreadyExistsException(ERROR_MESSAGE);
            assertEquals(ERROR_MESSAGE, exception.getMessage());
        }

        @Test
        @DisplayName("throws EntryAlreadyExistsException")
        void test03() {
            assertThrows(EntryAlreadyExistsException.class, () -> {
                throw new EntryAlreadyExistsException(ERROR_MESSAGE);
            });
        }
    }

    @Nested
    @DisplayName("InvalidPasswordException")
    public class InvalidPasswordExceptionTests {

        @Test
        @DisplayName("should initialise when errorMessage passed to constructor")
        void test04() {
            assertInstanceOf(InvalidPasswordException.class,
                    new InvalidPasswordException(ERROR_MESSAGE));
        }

        @Test
        @DisplayName("returns errorMessage when getMessage called")
        void test05() {
            InvalidPasswordException exception = new InvalidPasswordException(ERROR_MESSAGE);
            assertEquals(ERROR_MESSAGE, exception.getMessage());
        }

        @Test
        @DisplayName("throws InvalidPasswordException")
        void test06() {
            assertThrows(InvalidPasswordException.class, () -> {
                throw new InvalidPasswordException(ERROR_MESSAGE);
            });
        }
    }

    @Nested
    @DisplayName("NoUserLoggedInException")
    public class NoUserLoggedInExceptionTests {

        @Test
        @DisplayName("should initialise when errorMessage passed to constructor")
        void test07() {
            assertInstanceOf(NoUserLoggedInException.class,
                    new NoUserLoggedInException(ERROR_MESSAGE));
        }

        @Test
        @DisplayName("returns errorMessage when getMessage called")
        void test08() {
            NoUserLoggedInException exception = new NoUserLoggedInException(ERROR_MESSAGE);
            assertEquals(ERROR_MESSAGE, exception.getMessage());
        }

        @Test
        @DisplayName("throws NoUserLoggedInException")
        void test09() {
            assertThrows(NoUserLoggedInException.class, () -> {
                throw new NoUserLoggedInException(ERROR_MESSAGE);
            });
        }
    }

    @Nested
    @DisplayName("SkillDoesNotExistException")
    public class SkillDoesNotExistExceptionTests {

        @Test
        @DisplayName("should initialise when errorMessage passed to constructor")
        void test07() {
            assertInstanceOf(SkillDoesNotExistException.class,
                    new SkillDoesNotExistException(ERROR_MESSAGE));
        }

        @Test
        @DisplayName("returns errorMessage when getMessage called")
        void test08() {
            SkillDoesNotExistException exception = new SkillDoesNotExistException(ERROR_MESSAGE);
            assertEquals(ERROR_MESSAGE, exception.getMessage());
        }

        @Test
        @DisplayName("throws SkillDoesNotExistException")
        void test09() {
            assertThrows(SkillDoesNotExistException.class, () -> {
                throw new SkillDoesNotExistException(ERROR_MESSAGE);
            });
        }
    }

    @Nested
    @DisplayName("UserDoesNotExistException")
    public class UserDoesNotExistExceptionTests {

        @Test
        @DisplayName("should initialise when errorMessage passed to constructor")
        void test07() {
            assertInstanceOf(UserDoesNotExistException.class,
                    new UserDoesNotExistException(ERROR_MESSAGE));
        }

        @Test
        @DisplayName("returns errorMessage when getMessage called")
        void test08() {
            UserDoesNotExistException exception = new UserDoesNotExistException(ERROR_MESSAGE);
            assertEquals(ERROR_MESSAGE, exception.getMessage());
        }

        @Test
        @DisplayName("throws UserDoesNotExistException")
        void test09() {
            assertThrows(UserDoesNotExistException.class, () -> {
                throw new UserDoesNotExistException(ERROR_MESSAGE);
            });
        }
    }

}


