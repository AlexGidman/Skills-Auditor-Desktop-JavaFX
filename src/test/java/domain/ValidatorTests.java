package domain;

import domain.utility.Validator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Validator")
public class ValidatorTests {
    static final String ERROR_MESSAGE = "TEST MESSAGE";

    @Nested
    @DisplayName("isNull")
    public class isNull {
        @Test
        @DisplayName("throws IllegalArgumentException when isNull passed null attributeToCheck value")
        void test01() {
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Validator.isNull(null, ERROR_MESSAGE);
            });
            assertEquals(exception.getMessage(), ERROR_MESSAGE);
        }

        @Test
        @DisplayName("does not throw IllegalArgumentException when isNull passed non-null attributeToCheck value")
        void test02() {
            final String NOT_NULL_VALUE = "NOT NULL";
            assertDoesNotThrow(() -> Validator.isNull(NOT_NULL_VALUE, ERROR_MESSAGE));
        }
    }

    @Nested
    @DisplayName("isBlank")
    public class isBlank {

        @Test
        @DisplayName("throws IllegalArgumentException when isBlank passed empty string value")
        void test03() {
            final String BLANK_VALUE = "";
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Validator.isBlank(BLANK_VALUE, ERROR_MESSAGE);
            });
            assertEquals(exception.getMessage(), ERROR_MESSAGE);
        }

        @Test
        @DisplayName("does not throw IllegalArgumentException when isBlank passed valid string value")
        void test04() {
            final String NOT_BLANK_VALUE = "NOT BLANK";
            assertDoesNotThrow(() -> Validator.isNull(NOT_BLANK_VALUE, ERROR_MESSAGE));
        }
    }

    @Nested
    @DisplayName("isOverCharacterLimit")
    public class isOverCharacterLimit {
        @Test
        @DisplayName("throws IllegalArgumentException when isOverCharacterLimit passed string value " +
                "longer than passed in limit value")
        void test05() {
            final String TOO_LONG_STRING = "12345";
            final int LIMIT = 4;
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Validator.isOverCharacterLimit(TOO_LONG_STRING, LIMIT, ERROR_MESSAGE);
            });
            assertEquals(exception.getMessage(), ERROR_MESSAGE);
        }

        @Test
        @DisplayName("does not throw IllegalArgumentException when isOverCharacterLimit passed string" +
                " value same length of passed in limit value")
        void test06() {
            final String VALID_STRING = "12345";
            assertDoesNotThrow(() -> Validator.isOverCharacterLimit(VALID_STRING, VALID_STRING.length(),
                    ERROR_MESSAGE));
        }

        @Test
        @DisplayName("does not throw IllegalArgumentException when isOverCharacterLimit passed string" +
                " value shorter than passed in limit value")
        void test07() {
            final String VALID_STRING = "12345";
            final int LIMIT = 6;
            assertDoesNotThrow(() -> Validator.isOverCharacterLimit(VALID_STRING, LIMIT,
                    ERROR_MESSAGE));
        }

    }

    @Nested
    @DisplayName("isUnderCharacterMinimum")
    public class isUnderCharacterMinimum {
        @Test
        @DisplayName("throws IllegalArgumentException when isUnderCharacterMinimum passed string value " +
                "shorter than passed in limit value")
        void test08() {
            final String TOO_SHORT_STRING = "12345";
            final int LIMIT = 6;
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Validator.isUnderCharacterMinimum(TOO_SHORT_STRING, LIMIT, ERROR_MESSAGE);
            });
            assertEquals(exception.getMessage(), ERROR_MESSAGE);
        }

        @Test
        @DisplayName("does not throw IllegalArgumentException when isUnderCharacterMinimum passed string" +
                " value same length of passed in limit value")
        void test09() {
            final String VALID_STRING = "12345";
            assertDoesNotThrow(() -> Validator.isUnderCharacterMinimum(VALID_STRING, VALID_STRING.length(),
                    ERROR_MESSAGE));
        }

        @Test
        @DisplayName("does not throw IllegalArgumentException when isUnderCharacterMinimum passed string" +
                " value longer than passed in limit value")
        void test10() {
            final String VALID_STRING = "12345";
            final int LIMIT = 4;
            assertDoesNotThrow(() -> Validator.isUnderCharacterMinimum(VALID_STRING, LIMIT,
                    ERROR_MESSAGE));
        }

    }

    @Nested
    @DisplayName("matchesRegex")
    public class matchesRegex {
        @Test
        @DisplayName("throws IllegalArgumentException when matchesRegex passed string value that " +
                "doesn't match passed in regex")
        void test11() {
            final String INVALID_STRING = "Test";
            final String REGEX = "^VALID";
            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Validator.matchesRegex(INVALID_STRING, REGEX, ERROR_MESSAGE);
            });
            assertEquals(exception.getMessage(), ERROR_MESSAGE);
        }

        @Test
        @DisplayName("does not throw IllegalArgumentException when matchesRegex passed string " +
                "value that matches passed in regex ")
        void test12() {
            final String VALID_STRING = "VALID";
            final String REGEX = "^VALID";
            assertDoesNotThrow(() -> Validator.matchesRegex(VALID_STRING, REGEX, ERROR_MESSAGE));
        }

    }

}
