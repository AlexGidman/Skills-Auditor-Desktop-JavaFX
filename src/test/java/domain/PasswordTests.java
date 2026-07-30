package domain;

import domain.interfaces.HashAlgorithm;
import domain.utility.PBKDF2;
import domain.utility.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@DisplayName("Password")
public class PasswordTests {
    static final String TEST_PASSWORD = "TestPassword";
    static final String TEST_PASSWORD_HASH = "TestPasswordHash";
    static HashAlgorithm mockHashAlgorithm = Mockito.mock(HashAlgorithm.class);

    @BeforeAll
    static void setup() {
        when(mockHashAlgorithm.generateHash(TEST_PASSWORD)).thenReturn(TEST_PASSWORD_HASH);
    }

    @Nested
    @DisplayName("Constructor")
    public class Constructor {

        @Test
        @DisplayName("initialises with password and hashAlgorithm passed to constructor")
        void test01() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                assertInstanceOf(Password.class, new Password(TEST_PASSWORD, mockHashAlgorithm));
            }
        }

        @Test
        @DisplayName("initialises with only password passed to constructor")
        void test02() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                HashAlgorithm mockPBKDF2 = Mockito.mock(PBKDF2.class);
                when(mockPBKDF2.generateHash(TEST_PASSWORD)).thenReturn(TEST_PASSWORD_HASH);
                assertInstanceOf(Password.class, new Password(TEST_PASSWORD));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null password value")
        void test03() {
            final String ERROR_MESSAGE = "Password must not be null";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Password(null,
                        mockHashAlgorithm));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null hashAlgorithm " +
                "value")
        void test04() {
            final String ERROR_MESSAGE = "Hash algorithm must not be null";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Password(TEST_PASSWORD,
                        null));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with password under 8 chars")
        void test05() {
            final String ERROR_MESSAGE = "Password must be more than 8 characters";
            final String TOO_SHORT_PASSWORD = "ToShort";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isUnderCharacterMinimum(TOO_SHORT_PASSWORD,
                                8, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Password(TOO_SHORT_PASSWORD,
                        mockHashAlgorithm));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with password over 50 chars")
        void test06() {
            final String ERROR_MESSAGE = "Password must be less than 50 characters";
            final String TOO_LONG_PASSWORD = "ThisPasswordIsFarTooLongThisPasswordIsFarTooLong";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isOverCharacterLimit(TOO_LONG_PASSWORD,
                                50, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Password(TOO_LONG_PASSWORD,
                        mockHashAlgorithm));
            }
        }
    }

    @Nested
    @DisplayName("Setters")
    public class Setters {

        @Test
        @DisplayName("sets passwordHash when setPasswordHash is passed valid password value")
        void test07() {
            String NEW_PASSWORD = "NewPassword";
            String NEW_PASSWORD_HASH = "NewPasswordHash";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                when(mockHashAlgorithm.generateHash(NEW_PASSWORD)).thenReturn(NEW_PASSWORD_HASH);
                Password password = new Password(TEST_PASSWORD, mockHashAlgorithm);
                password.setPasswordHash(NEW_PASSWORD);
                assertTrue(password.checkPasswordMatches(NEW_PASSWORD));

            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setPasswordHash is passed null value")
        void test08() {
            final String ERROR_MESSAGE = "Password must not be null";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                Password password = new Password(TEST_PASSWORD, mockHashAlgorithm);
                assertThrows(IllegalArgumentException.class, () -> password.setPasswordHash(null));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setPasswordHash is passed less than 8 chars")
        void test09() {
            final String ERROR_MESSAGE = "Password must be more than 8 characters";
            final String TOO_SHORT_PASSWORD = "ToShort";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isUnderCharacterMinimum(TOO_SHORT_PASSWORD,
                                8, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                Password password = new Password(TEST_PASSWORD, mockHashAlgorithm);
                assertThrows(IllegalArgumentException.class, () -> password.setPasswordHash(TOO_SHORT_PASSWORD));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setPasswordHash is passed more than 50 chars")
        void test10() {
            final String ERROR_MESSAGE = "Password must be less than 50 characters";
            final String TOO_LONG_PASSWORD = "ThisPasswordIsFarTooLongThisPasswordIsFarTooLong";

            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isOverCharacterLimit(TOO_LONG_PASSWORD,
                                50, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                Password password = new Password(TEST_PASSWORD, mockHashAlgorithm);
                assertThrows(IllegalArgumentException.class, () -> password.setPasswordHash(TOO_LONG_PASSWORD));
            }
        }

    }

    @Nested
    @DisplayName("Check Password Matches")
    public class CheckPasswordMatches {
        @Test
        @DisplayName("returns true when checkPasswordMatches passed original password text")
        void test11() {
            try (MockedStatic<Validator> mock = Mockito.mockStatic(Validator.class)) {
                Password password = new Password(TEST_PASSWORD, mockHashAlgorithm);
                assertTrue(password.checkPasswordMatches(TEST_PASSWORD));
            }
        }

        @Test
        @DisplayName("returns false when checkPasswordMatches passed different password text")
        void test12() {
            final String DIFFERENT_PASSWORD = "DifferentPassword";
            try (MockedStatic<Validator> mock = Mockito.mockStatic(Validator.class)) {
                Password password = new Password(TEST_PASSWORD, mockHashAlgorithm);
                assertFalse(password.checkPasswordMatches(DIFFERENT_PASSWORD));
            }
        }
    }


}


