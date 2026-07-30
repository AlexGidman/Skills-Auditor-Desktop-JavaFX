package domain;

import domain.utility.Validator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FullNameTests {
    static final String TEST_FIRST_NAME = "Firstname";
    static final String TEST_LAST_NAME = "Lastname";

    @Test
    @DisplayName("returns full name when toString is called")
    void test01() {
        String expectedToString = String.format("%s %s", TEST_FIRST_NAME, TEST_LAST_NAME);

        try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
            FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
            assertEquals(fullName.toString(), expectedToString);
        }
    }

    @Nested
    @DisplayName("Constructor")
    public class Constructor {
        @Test
        @DisplayName("initialises with valid firstName and LastName passed to constructor")
        void test02() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                assertInstanceOf(FullName.class, new FullName(TEST_FIRST_NAME, TEST_LAST_NAME));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null firstName value")
        void test03() {
            final String ERROR_MESSAGE = "First name must not be null";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new FullName(null, TEST_LAST_NAME));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with blank firstName value")
        void test04() {
            final String ERROR_MESSAGE = "First name must not be blank";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                assertThrows(IllegalArgumentException.class, () -> new FullName("", TEST_LAST_NAME));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with firstName over 15 chars")
        void test05() {
            final String ERROR_MESSAGE = "First name must not be longer than 15 characters";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                mockValidator.when(() -> Validator.isOverCharacterLimit("firstNameOverFifteen", 15,
                        ERROR_MESSAGE)).thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new FullName("firstNameOverFifteen", TEST_LAST_NAME));

            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null lastName value")
        void test06() {
            final String ERROR_MESSAGE = "Last name must not be null";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new FullName(TEST_FIRST_NAME, null));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with blank lastName value")
        void test07() {
            final String ERROR_MESSAGE = "Last name must not be blank";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new FullName(TEST_FIRST_NAME, ""));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with lastName over 15 chars")
        void test08() {
            final String ERROR_MESSAGE = "Last name must not be longer than 15 characters";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isOverCharacterLimit("lastNameOverFifteen", 15,
                        ERROR_MESSAGE)).thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new FullName(TEST_FIRST_NAME, "lastNameOverFifteen"));
            }
        }
    }

    @Nested
    @DisplayName("Getters")
    public class Getters {
        @Test
        @DisplayName("returns firstname when getFirstName is called")
        void test09() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                assertEquals(fullName.getFirstName(), TEST_FIRST_NAME);
            }
        }

        @Test
        @DisplayName("returns lastName when getLastName is called")
        void test10() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                assertEquals(fullName.getLastName(), TEST_LAST_NAME);
            }
        }
    }

    @Nested
    @DisplayName("Setters")
    public class Setters {

        @Test
        @DisplayName("sets firstName when setFirstName is passed valid value")
        void test11() {
            final String NEW_FIRST_NAME = "Bob";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                fullName.setFirstName(NEW_FIRST_NAME);
                assertEquals(fullName.getFirstName(), NEW_FIRST_NAME);
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setFirstName is passed null value")
        void test12() {
            final String ERROR_MESSAGE = "First name must not be null";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                assertThrows(IllegalArgumentException.class, () -> fullName.setFirstName(null));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setFirstName is passed blank value")
        void test13() {
            final String ERROR_MESSAGE = "First name must not be blank";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                assertThrows(IllegalArgumentException.class, () -> fullName.setFirstName(""));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setFirstName is passed more than 15 chars")
        void test14() {
            final String ERROR_MESSAGE = "First name must not be longer than 15 characters";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                mockValidator.when(() -> Validator.isOverCharacterLimit("firstNameOverFifteen", 15,
                        ERROR_MESSAGE)).thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> fullName.setFirstName("firstNameOverFifteen"));
            }
        }

        @Test
        @DisplayName("sets lastName when setLastName is passed valid value")
        void test15() {
            final String NEW_LAST_NAME = "Fossil";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                fullName.setLastName(NEW_LAST_NAME);
                assertEquals(fullName.getLastName(), NEW_LAST_NAME);
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setLastName is passed null value")
        void test16() {
            final String ERROR_MESSAGE = "Last name must not be null";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                assertThrows(IllegalArgumentException.class, () -> fullName.setLastName(null));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setLastName is passed blank value")
        void test17() {
            final String ERROR_MESSAGE = "Last name must not be blank";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                assertThrows(IllegalArgumentException.class, () -> fullName.setLastName(""));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setLastName is passed more than 15 chars")
        void test18() {
            final String ERROR_MESSAGE = "Last name must not be longer than 15 characters";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                FullName fullName = new FullName(TEST_FIRST_NAME, TEST_LAST_NAME);
                mockValidator.when(() -> Validator.isOverCharacterLimit("lastNameOverFifteen", 15,
                        ERROR_MESSAGE)).thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> fullName.setLastName("lastNameOverFifteen"));
            }
        }
    }

}