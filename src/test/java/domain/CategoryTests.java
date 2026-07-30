package domain;

import domain.utility.Validator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Category")
public class CategoryTests {
    static final UUID TEST_ID = UUID.fromString("0000-00-00-00-000000");
    static final String TEST_DESCRIPTION = "Category description";

    @Test
    @DisplayName("returns description when toString is called then")
    void test01() {
        try (MockedStatic<Validator> mock = Mockito.mockStatic(Validator.class)) {
            Category category = new Category(TEST_ID, TEST_DESCRIPTION);
            assertEquals(category.toString(), TEST_DESCRIPTION);
        }
    }

    @Nested
    @DisplayName("Constructor")
    public class Constructor {

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with id as null value")
        void test02() {
            final String ERROR_MESSAGE = "Category id cannot be null";

            try (MockedStatic<Validator> mockVal = Mockito.mockStatic(Validator.class)) {
                mockVal.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Category(null,
                        TEST_DESCRIPTION));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with description as null value")
        void test03() {
            final String ERROR_MESSAGE = "Category description must not be null";

            try (MockedStatic<Validator> mockVal = Mockito.mockStatic(Validator.class)) {
                mockVal.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Category(TEST_ID,
                        null));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with description as blank value")
        void test04() {
            final String ERROR_MESSAGE = "Category description must not be blank";

            try (MockedStatic<Validator> mockVal = Mockito.mockStatic(Validator.class)) {
                mockVal.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Category(TEST_ID,
                        ""));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with description over 50 " +
                "characters")
        void test05() {
            final String ERROR_MESSAGE = "Category description must not be more than 50 characters";
            String TOO_LONG_DESCRIPTION = "ThisCategoryDescriptionIsHonestlyFarTooLongToHandle";
            try (MockedStatic<Validator> mockVal = Mockito.mockStatic(Validator.class)) {
                mockVal.when(() -> Validator.isOverCharacterLimit(TOO_LONG_DESCRIPTION,
                                50, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Category(TEST_ID,
                        TOO_LONG_DESCRIPTION));
            }
        }
    }

    @Nested
    @DisplayName("Getters")
    public class Getters {

        @Test
        @DisplayName("returns description when getDescription is called")
        void test06() {
            try (MockedStatic<Validator> mock = Mockito.mockStatic(Validator.class)) {
                Category category = new Category(TEST_ID, TEST_DESCRIPTION);
                assertEquals(category.getDescription(), TEST_DESCRIPTION);
            }
        }

        @Test
        @DisplayName("returns id when getId is called")
        void test07() {
            try (MockedStatic<Validator> mock = Mockito.mockStatic(Validator.class)) {
                Category category = new Category(TEST_ID, TEST_DESCRIPTION);
                assertEquals(category.getId(), TEST_ID);
            }
        }
    }

    @Nested
    @DisplayName("Setters")
    public class Setters {

        @Test
        @DisplayName("sets description when setDescription passed valid description value")
        void test08() {
            String NEW_DESCRIPTION = "New description";
            try (MockedStatic<Validator> mockVal = Mockito.mockStatic(Validator.class)) {
                Category category = new Category(TEST_ID, TEST_DESCRIPTION);
                category.setDescription(NEW_DESCRIPTION);
                assertEquals(NEW_DESCRIPTION, category.getDescription());
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setDescription passed null value")
        void test09() {
            final String ERROR_MESSAGE = "Category description must not be null";

            try (MockedStatic<Validator> mockVal = Mockito.mockStatic(Validator.class)) {
                Category category = new Category(TEST_ID, TEST_DESCRIPTION);
                mockVal.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> category.setDescription(null));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setDescription passed blank value")
        void test10() {
            final String ERROR_MESSAGE = "Category description must not be blank";

            try (MockedStatic<Validator> mockVal = Mockito.mockStatic(Validator.class)) {
                Category category = new Category(TEST_ID, TEST_DESCRIPTION);
                mockVal.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> category.setDescription(""));

            }
        }
    }

    @Nested
    @DisplayName("equals override")
    public class Equals {
        @Test
        @DisplayName("returns true when equals passed same object reference")
        void test11() {
            Category category = new Category(TEST_ID, TEST_DESCRIPTION);
            assertTrue(category.equals(category));
        }

        @Test
        @DisplayName("returns true when equals passed Category with the same description")
        void test12() {
            UUID DIFFERENT_ID = UUID.fromString("1111-11-11-11-111111");
            Category category = new Category(TEST_ID, TEST_DESCRIPTION);
            Category categoryWithSameDescription = new Category(DIFFERENT_ID, TEST_DESCRIPTION);
            assertTrue(category.equals(categoryWithSameDescription));
        }

        @Test
        @DisplayName("returns false when equals passed object that is not a Category")
        void test13() {
            Category category = new Category(TEST_ID, TEST_DESCRIPTION);
            Object object = new Object();
            assertFalse(category.equals(object));
        }
    }

}


