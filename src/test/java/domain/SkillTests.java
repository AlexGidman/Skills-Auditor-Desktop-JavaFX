package domain;

import domain.utility.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@DisplayName("Skill")
public class SkillTests {
    static final UUID TEST_ID = UUID.fromString("0000-00-00-00-000000");
    static final String TEST_DESCRIPTION = "Skill description";
    static final String TEST_CATEGORY_DESCRIPTION = "TEST CATEGORY";
    static Category TEST_CATEGORY = Mockito.mock(Category.class);

    @BeforeAll
    static void setup() {
        when(TEST_CATEGORY.getDescription()).thenReturn(TEST_CATEGORY_DESCRIPTION);
        when(TEST_CATEGORY.toString()).thenReturn(TEST_CATEGORY_DESCRIPTION);
    }

    @Test
    @DisplayName("returns description and category description when toString called")
    void test01() {
        try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
            Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
            assertEquals(String.format("%s - %s", TEST_DESCRIPTION, TEST_CATEGORY_DESCRIPTION),
                    skill.toString());
        }
    }

    @Nested
    @DisplayName("Constructor")
    public class Constructor {

        @Test
        @DisplayName("initialises with valid id, description and category passed to constructor")
        void test02() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                assertInstanceOf(Skill.class, new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null id value")
        void test03() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                String ERROR_MESSAGE = "Skill id must not be null";
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Skill(null, TEST_DESCRIPTION,
                        TEST_CATEGORY));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null description value")
        void test04() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                String ERROR_MESSAGE = "Skill description must not be null";
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Skill(TEST_ID, null,
                        TEST_CATEGORY));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with blank description value")
        void test05() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                String ERROR_MESSAGE = "Skill description must not be blank";
                mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Skill(TEST_ID, "", TEST_CATEGORY));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with description more than 50 " +
                "chars")
        void test06() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                String ERROR_MESSAGE = "Skill description must not exceed 50 characters";
                String TOO_LONG_DESCRIPTION = "ThisDescriptionIsFarTooLongThisDescriptionIsFarTooLong";
                mockValidator.when(() -> Validator.isOverCharacterLimit(TOO_LONG_DESCRIPTION,
                                50, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Skill(TEST_ID, TOO_LONG_DESCRIPTION,
                        TEST_CATEGORY));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null category value")
        void test07() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                String ERROR_MESSAGE = "Skill category must not be null";
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new Skill(TEST_ID, TEST_DESCRIPTION,
                        null));
            }
        }

    }

    @Nested
    @DisplayName("Getters")
    public class Getters {
        @Test
        @DisplayName("returns id when getId called")
        void test08() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                assertEquals(TEST_ID, skill.getId());
            }
        }

        @Test
        @DisplayName("returns description when getDescription called")
        void test09() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                assertEquals(TEST_DESCRIPTION, skill.getDescription());
            }
        }

        @Test
        @DisplayName("returns category when getCategory called")
        void test10() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                assertEquals(TEST_CATEGORY, skill.getCategory());
            }
        }
    }

    @Nested
    @DisplayName("Setters")
    public class Setters {
        @Test
        @DisplayName("sets description when valid description passed to setDescription")
        void test11() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                String NEW_DESCRIPTION = "New Skill Description";
                skill.setDescription(NEW_DESCRIPTION);
                assertEquals(NEW_DESCRIPTION, skill.getDescription());
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setDescription is passed null value")
        void test12() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                String ERROR_MESSAGE = "Skill description must not be null";
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                assertThrows(IllegalArgumentException.class, () -> skill.setDescription(null));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setDescription is passed blank value")
        void test13() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                String ERROR_MESSAGE = "Skill description must not be blank";
                mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                assertThrows(IllegalArgumentException.class, () -> skill.setDescription(""));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setDescription is passed more than 50 chars")
        void test14() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                String ERROR_MESSAGE = "Skill description must not exceed 50 characters";
                String TOO_LONG_DESCRIPTION = "ThisDescriptionIsFarTooLongThisDescriptionIsFarTooLong";
                mockValidator.when(() -> Validator.isOverCharacterLimit(TOO_LONG_DESCRIPTION,
                                50, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                assertThrows(IllegalArgumentException.class, () -> skill.setDescription(TOO_LONG_DESCRIPTION));
            }
        }

        @Test
        @DisplayName("sets category when valid category passed to setCategory")
        void test15() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                Category NEW_CATEGORY = Mockito.mock(Category.class);
                skill.setCategory(NEW_CATEGORY);
                assertEquals(NEW_CATEGORY, skill.getCategory());
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setCategory is passed null value")
        void test16() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                String ERROR_MESSAGE = "Skill category must not be null";
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                assertThrows(IllegalArgumentException.class, () -> skill.setCategory(null));
            }
        }
    }

    @Nested
    @DisplayName("equals override")
    public class Equals {

        @Test
        @DisplayName("returns true when equals passed same object reference")
        void test17() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                assertTrue(skill.equals(skill));
            }
        }

        @Test
        @DisplayName("returns true when equals passed Skill with the same description and category")
        void test18() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                UUID DIFFERENT_ID = UUID.fromString("1111-11-11-11-111111");
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                Skill skillWithSameDescriptionAndCategory = new Skill(DIFFERENT_ID, TEST_DESCRIPTION,
                        TEST_CATEGORY);
                assertTrue(skill.equals(skillWithSameDescriptionAndCategory));
            }
        }

        @Test
        @DisplayName("returns false when equals passed object that is not a Skill")
        void test19() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                Object object = new Object();
                assertFalse(skill.equals(object));
            }
        }

        @Test
        @DisplayName("returns false when equals passed Skill with the same description and " +
                "different category")
        void test20() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                UUID DIFFERENT_ID = UUID.fromString("1111-11-11-11-111111");
                Category DIFFERENT_CATEGORY = Mockito.mock(Category.class);
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                Skill skillWithSameDescriptionDifferentCategory = new Skill(DIFFERENT_ID, TEST_DESCRIPTION,
                        DIFFERENT_CATEGORY);
                assertFalse(skill.equals(skillWithSameDescriptionDifferentCategory));
            }
        }

        @Test
        @DisplayName("returns false when equals passed Skill with the same category and " +
                "different description")
        void test21() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                UUID DIFFERENT_ID = UUID.fromString("1111-11-11-11-111111");
                String DIFFERENT_DESCRIPTION = "Different skill description";
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                Skill skillWithSameCategoryDifferentDescription = new Skill(DIFFERENT_ID,
                        DIFFERENT_DESCRIPTION,
                        TEST_CATEGORY);
                assertFalse(skill.equals(skillWithSameCategoryDifferentDescription));
            }
        }

        @Test
        @DisplayName(
                "returns false when equals passed Skill with the different category and different description")
        void test22() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                UUID DIFFERENT_ID = UUID.fromString("1111-11-11-11-111111");
                String DIFFERENT_DESCRIPTION = "Different skill description";
                Category DIFFERENT_CATEGORY = Mockito.mock(Category.class);
                Skill skill = new Skill(TEST_ID, TEST_DESCRIPTION, TEST_CATEGORY);
                Skill differentSkill = new Skill(DIFFERENT_ID,
                        DIFFERENT_DESCRIPTION,
                        DIFFERENT_CATEGORY);
                assertFalse(skill.equals(differentSkill));
            }
        }
    }

}


