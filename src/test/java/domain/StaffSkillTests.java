package domain;

import domain.utility.Validator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@DisplayName("StaffSkill")
public class StaffSkillTests {
    static final UUID TEST_ID = UUID.fromString("0000-00-00-00-000000");
    static final String TEST_NOTES = "Staff Skill notes";
    static final SkillLevel TEST_LEVEL = Mockito.mock(SkillLevel.class);
    static final Optional<LocalDate> TEST_EXPIRY_DATE = Optional.of(Mockito.mock(LocalDate.class));
    static final String TEST_SKILL_DESCRIPTION_AND_CATEGORY = "Test Skill - Test Category";
    static Skill TEST_SKILL = Mockito.mock(Skill.class);

    @BeforeAll
    static void setup() {
        when(TEST_SKILL.toString()).thenReturn(TEST_SKILL_DESCRIPTION_AND_CATEGORY);
    }

    @Test
    @DisplayName("returns Skill description and category when toString called")
    void test01() {
        try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
            StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                    TEST_NOTES, TEST_EXPIRY_DATE);
            assertEquals(TEST_SKILL_DESCRIPTION_AND_CATEGORY, staffSkill.toString());
        }
    }

    @Nested
    @DisplayName("Constructor")
    public class Constructor {
        @Test
        @DisplayName("initialises with valid id, skill, level, notes, and expiryDate passed to constructor")
        void test02() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                assertInstanceOf(StaffSkill.class, new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null id value")
        void test03() {
            String ERROR_MESSAGE = "Staff skill id must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null,
                                ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new StaffSkill(null, TEST_SKILL,
                        TEST_LEVEL, TEST_NOTES, TEST_EXPIRY_DATE));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null skill value")
        void test04() {
            String ERROR_MESSAGE = "Staff skill must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null,
                                ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new StaffSkill(TEST_ID, null,
                        TEST_LEVEL, TEST_NOTES, TEST_EXPIRY_DATE));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null level value")
        void test05() {
            String ERROR_MESSAGE = "Staff skill level must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null,
                                ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new StaffSkill(TEST_ID, TEST_SKILL,
                        null, TEST_NOTES, TEST_EXPIRY_DATE));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null notes value")
        void test06() {
            String ERROR_MESSAGE = "Staff skill notes must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        null, TEST_EXPIRY_DATE));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with blank notes value")
        void test07() {
            String ERROR_MESSAGE = "Staff skill notes must not be blank";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        "", TEST_EXPIRY_DATE));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with notes over 120 chars")
        void test08() {
            String ERROR_MESSAGE = "Staff skill notes must be less than 120 characters";
            String TOO_LONG_NOTES =
                    "TheseNotesAreFarTooLongForTheStaffSkillObjectTheseNotesAreFarTooLongForTheStaffSkillObjectTheseNotesAreFarTooLongForTheStaffSkillObject";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isOverCharacterLimit(TOO_LONG_NOTES,
                                120, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TOO_LONG_NOTES, TEST_EXPIRY_DATE));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null expiryDate value")
        void test09() {
            String ERROR_MESSAGE = "Expiry date must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                assertThrows(IllegalArgumentException.class, () -> new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, null));
            }
        }
    }

    @Nested
    @DisplayName("Getters")
    public class Getters {
        @Test
        @DisplayName("returns id when getId called")
        void test10() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertEquals(TEST_ID, staffSkill.getId());
            }
        }

        @Test
        @DisplayName("returns skill when getSkill called")
        void test11() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertEquals(TEST_SKILL, staffSkill.getSkill());
            }
        }

        @Test
        @DisplayName("returns level when getLevel called")
        void test12() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertEquals(TEST_LEVEL, staffSkill.getLevel());
            }
        }

        @Test
        @DisplayName("returns notes when getNotes called")
        void test13() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertEquals(TEST_NOTES, staffSkill.getNotes());
            }
        }

        @Test
        @DisplayName("returns expiryDate when getExpiryDate called")
        void test14() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertEquals(TEST_EXPIRY_DATE, staffSkill.getExpiryDate());
            }
        }
    }

    @Nested
    @DisplayName("Setters")
    public class Setters {
        @Test
        @DisplayName("sets level when setLevel passed valid value")
        void test15() {
            SkillLevel NEW_LEVEL = Mockito.mock(SkillLevel.class);
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                staffSkill.setLevel(NEW_LEVEL);
                assertEquals(NEW_LEVEL, staffSkill.getLevel());
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setLevel passed null level value")
        void test16() {
            String ERROR_MESSAGE = "Staff skill level must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertThrows(IllegalArgumentException.class, () -> staffSkill.setLevel(null));
            }
        }

        @Test
        @DisplayName("sets notes when setNotes passed valid value")
        void test17() {
            String NEW_NOTES = "New Test Skill Notes";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                staffSkill.setNotes(NEW_NOTES);
                assertEquals(NEW_NOTES, staffSkill.getNotes());
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setNotes passed null notes value")
        void test18() {
            String ERROR_MESSAGE = "Staff skill notes must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertThrows(IllegalArgumentException.class, () -> staffSkill.setNotes(null));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setNotes passed blank notes value")
        void test19() {
            String ERROR_MESSAGE = "Staff skill notes must not be blank";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertThrows(IllegalArgumentException.class, () -> staffSkill.setNotes(""));
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setNotes passed notes over 120 chars")
        void test20() {
            String ERROR_MESSAGE = "Staff skill notes must be less than 120 characters";
            String TOO_LONG_NOTES =
                    "TheseNotesAreFarTooLongForTheStaffSkillObjectTheseNotesAreFarTooLongForTheStaffSkillObjectTheseNotesAreFarTooLongForTheStaffSkillObject";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                mockValidator.when(() -> Validator.isOverCharacterLimit(TOO_LONG_NOTES,
                                120, ERROR_MESSAGE))
                        .thenThrow(IllegalArgumentException.class);
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertThrows(IllegalArgumentException.class, () -> staffSkill.setNotes(TOO_LONG_NOTES));
            }
        }
    }

    @Nested
    @DisplayName("equals override")
    public class Equals {
        @Test
        @DisplayName("returns true when equals passed same object reference")
        void test21() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertTrue(staffSkill.equals(staffSkill));
            }
        }

        @Test
        @DisplayName("returns false when equals passed object that is not a StaffSkill")
        void test22() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                Object object = new Object();
                assertFalse(staffSkill.equals(object));
            }
        }

        @Test
        @DisplayName("returns true when equals passed StaffSkill with the same skill object")
        void test23() {
            UUID DIFFERENT_ID = UUID.fromString("1111-11-11-11-111111");
            SkillLevel DIFFERENT_LEVEL = Mockito.mock(SkillLevel.class);
            String DIFFERENT_NOTES = "Different staff skill notes";
            Optional<LocalDate> DIFFERENT_EXPIRY = Optional.empty();
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                StaffSkill differentStaffSkill = new StaffSkill(DIFFERENT_ID, TEST_SKILL, DIFFERENT_LEVEL,
                        DIFFERENT_NOTES, DIFFERENT_EXPIRY);
                assertTrue(staffSkill.equals(differentStaffSkill));
            }
        }

        @Test
        @DisplayName("returns false when equals passed identical StaffSkill with different skill object")
        void test24() {
            Skill DIFFERENT_SKILL = Mockito.mock(Skill.class);
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                StaffSkill staffSkill = new StaffSkill(TEST_ID, TEST_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                StaffSkill differentStaffSkill = new StaffSkill(TEST_ID, DIFFERENT_SKILL, TEST_LEVEL,
                        TEST_NOTES, TEST_EXPIRY_DATE);
                assertFalse(staffSkill.equals(differentStaffSkill));
            }
        }
    }


}


