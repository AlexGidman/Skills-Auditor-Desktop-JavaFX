package domain;

import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@DisplayName("User")
public class UserTests {
    static final UUID TEST_ID = UUID.fromString("0000-00-00-00-000000");
    static final String TEST_FIRST_NAME = "Test First Name";
    static final String TEST_LAST_NAME = "Test Last Name";
    static final String TEST_EMAIL = "test@email.com";
    static final Password TEST_PASSWORD = Mockito.mock(Password.class);
    static final SystemRole TEST_SYSTEM_ROLE = Mockito.mock(SystemRole.class);
    static final JobRole TEST_JOB_ROLE = Mockito.mock(JobRole.class);

    @Test
    @DisplayName("returns full name when toString is called")
    void test01() {
        String MOCKED_FULLNAME = String.format("%s %s", TEST_FIRST_NAME, TEST_LAST_NAME);

        try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
            try (MockedConstruction<FullName> mockFullName =
                         Mockito.mockConstruction(FullName.class, (mock, context) -> {
                             when(mock.toString()).thenReturn(MOCKED_FULLNAME);
                         })) {
                User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                        TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                assertEquals(MOCKED_FULLNAME, user.toString());
            }
        }
    }

    @Nested
    @DisplayName("Constructor")
    public class Constructor {

        @Test
        @DisplayName("initialises with valid id, firstName, lastName, email, password, systemRole" +
                " and jobRole passed to constructor")
        void test02() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    assertInstanceOf(User.class, new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null id value")
        void test03() {
            String ERROR_MESSAGE = "User id must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    assertThrows(IllegalArgumentException.class, () -> new User(null, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null email value")
        void test04() {
            String ERROR_MESSAGE = "User email must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    assertThrows(IllegalArgumentException.class, () -> new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, null, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with blank email value")
        void test05() {
            String ERROR_MESSAGE = "User email must not be blank";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    assertThrows(IllegalArgumentException.class, () -> new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, "", TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with invalid format email " +
                "value")
        void test06() {
            String ERROR_MESSAGE = "User email must be in correct format e.g. example@email.com";
            String INVALID_EMAIL = "invalidEmail.com";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.matchesRegex(INVALID_EMAIL, "^(.+)@(.+)$", ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    assertThrows(IllegalArgumentException.class, () -> new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, INVALID_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with email value over 50 chars")
        void test07() {
            String ERROR_MESSAGE = "User email must not be longer than 50 characters";
            String TOO_LONG_EMAIL = "ThisEmailIsFarTooLongForComfort@SuperLongDomainsRUs.com";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isOverCharacterLimit(TOO_LONG_EMAIL, 50, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    assertThrows(IllegalArgumentException.class, () -> new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TOO_LONG_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null password value")
        void test08() {
            String ERROR_MESSAGE = "User password must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    assertThrows(IllegalArgumentException.class, () -> new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, null, TEST_SYSTEM_ROLE, TEST_JOB_ROLE));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null systemRole value")
        void test09() {
            String ERROR_MESSAGE = "User system role must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    assertThrows(IllegalArgumentException.class, () -> new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, null, TEST_JOB_ROLE));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with null jobRole value")
        void test10() {
            String ERROR_MESSAGE = "User job role must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    assertThrows(IllegalArgumentException.class, () -> new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, null));
                }
            }
        }
    }

    @Nested
    @DisplayName("Getters")
    public class Getters {

        @Test
        @DisplayName("returns id when getId called")
        void test11() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertEquals(TEST_ID, user.getId());
                }
            }
        }

        @Test
        @DisplayName("returns firstName when getFirstName is called")
        void test12() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName =
                             Mockito.mockConstruction(FullName.class, (mock, context) -> {
                                 when(mock.getFirstName()).thenReturn(TEST_FIRST_NAME);
                             })) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertEquals(TEST_FIRST_NAME, user.getFirstName());
                }
            }
        }

        @Test
        @DisplayName("returns lastName when getLastName is called")
        void test13() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName =
                             Mockito.mockConstruction(FullName.class, (mock, context) -> {
                                 when(mock.getLastName()).thenReturn(TEST_LAST_NAME);
                             })) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertEquals(TEST_LAST_NAME, user.getLastName());
                }
            }
        }

        @Test
        @DisplayName("returns email when getEmail called")
        void test14() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertEquals(TEST_EMAIL, user.getEmail());
                }
            }
        }

        @Test
        @DisplayName("returns password when getPassword called")
        void test15() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertEquals(TEST_PASSWORD, user.getPassword());
                }
            }
        }

        @Test
        @DisplayName("returns systemRole when getSystemRole called")
        void test16() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertEquals(TEST_SYSTEM_ROLE, user.getSystemRole());
                }
            }
        }

        @Test
        @DisplayName("returns jobRole when getJobRole called")
        void test17() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertEquals(TEST_JOB_ROLE, user.getJobRole());
                }
            }
        }

        @Test
        @DisplayName("returns staffSkills as StaffSkill array when getStaffSkills called")
        void test18() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    StaffSkill[] STAFF_SKILLS_ARRAY = new StaffSkill[0];
                    assertArrayEquals(STAFF_SKILLS_ARRAY, user.getStaffSkills());
                }
            }
        }

        @Test
        @DisplayName("returns directReports as User array when getAllReports called")
        void test19() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    User[] DIRECT_REPORTS_ARRAY = new User[0];
                    assertArrayEquals(DIRECT_REPORTS_ARRAY, user.getAllReports());
                }
            }
        }

    }

    @Nested
    @DisplayName("Setters")
    public class Setters {

        @Test
        @DisplayName("sets FullName when setFullName passed valid FullName object")
        void test20() {
            String NEW_FIRST_NAME = "New First Name";
            String NEW_LAST_NAME = "New Last Name";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName =
                             Mockito.mockConstruction(FullName.class, (mock, context) -> {
                                 when(mock.getFirstName()).thenReturn(NEW_FIRST_NAME);
                                 when(mock.getLastName()).thenReturn(NEW_LAST_NAME);
                             })) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    FullName NEW_FULL_NAME = new FullName(NEW_FIRST_NAME, NEW_LAST_NAME);
                    user.setFullName(NEW_FULL_NAME);
                    assertEquals(NEW_FULL_NAME.getFirstName(), user.getFirstName());
                    assertEquals(NEW_FULL_NAME.getLastName(), user.getLastName());

                }
            }
        }

        @Test
        @DisplayName("sets email when setEmail passed valid email value")
        void test21() {
            String NEW_EMAIL = "NewEmail@email.com";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    user.setEmail(NEW_EMAIL);
                    assertEquals(NEW_EMAIL, user.getEmail());
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setEmail passed null email value")
        void test22() {
            String ERROR_MESSAGE = "User email must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertThrows(IllegalArgumentException.class, () -> user.setEmail(null));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setEmail passed blank email value")
        void test23() {
            String ERROR_MESSAGE = "User email must not be blank";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isBlank("", ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertThrows(IllegalArgumentException.class, () -> user.setEmail(""));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with invalid format email " +
                "value")
        void test24() {
            String ERROR_MESSAGE = "User email must be in correct format e.g. example@email.com";
            String INVALID_EMAIL = "invalidEmail.com";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.matchesRegex(INVALID_EMAIL, "^(.+)@(.+)$", ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertThrows(IllegalArgumentException.class, () -> user.setEmail(INVALID_EMAIL));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when initialised with email value over 50 chars")
        void test25() {
            String ERROR_MESSAGE = "User email must not be longer than 50 characters";
            String TOO_LONG_EMAIL = "ThisEmailIsFarTooLongForComfort@SuperLongDomainsRUs.com";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isOverCharacterLimit(TOO_LONG_EMAIL, 50, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertThrows(IllegalArgumentException.class, () -> user.setEmail(TOO_LONG_EMAIL));
                }
            }
        }

        @Test
        @DisplayName("sets password when setPassword passed valid password object")
        void test26() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    Password NEW_PASSWORD = Mockito.mock(Password.class);
                    user.setPassword(NEW_PASSWORD);
                    assertEquals(NEW_PASSWORD, user.getPassword());
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setPassword passed null password value")
        void test27() {
            String ERROR_MESSAGE = "User password must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertThrows(IllegalArgumentException.class, () -> user.setPassword(null));
                }
            }
        }

        @Test
        @DisplayName("sets systemRole when setSystemRole passed valid systemRole object")
        void test28() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    SystemRole NEW_SYSTEM_ROLE = Mockito.mock(SystemRole.class);
                    user.setSystemRole(NEW_SYSTEM_ROLE);
                    assertEquals(NEW_SYSTEM_ROLE, user.getSystemRole());
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setSystemRole passed null systemRole value")
        void test29() {
            String ERROR_MESSAGE = "User system role must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertThrows(IllegalArgumentException.class, () -> user.setSystemRole(null));
                }
            }
        }

        @Test
        @DisplayName("sets jobRole when setJobRole passed valid jobRole object")
        void test30() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    JobRole NEW_JOB_ROLE = Mockito.mock(JobRole.class);
                    user.setJobRole(NEW_JOB_ROLE);
                    assertEquals(NEW_JOB_ROLE, user.getJobRole());
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when setJobRole passed null jobRole value")
        void test31() {
            String ERROR_MESSAGE = "User job role must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertThrows(IllegalArgumentException.class, () -> user.setJobRole(null));
                }
            }
        }
    }

    @Nested
    @DisplayName("equals override")
    public class Equals {

        @Test
        @DisplayName("returns true when equals passed same object reference")
        void test32() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertTrue(user.equals(user));
                }
            }
        }

        @Test
        @DisplayName("returns false when equals passed object that is not a User")
        void test33() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    Object object = new Object();
                    assertFalse(user.equals(object));
                }
            }
        }

        @Test
        @DisplayName("returns true when equals passed user with the same email")
        void test34() {
            UUID DIFFERENT_ID = UUID.fromString("1111-11-11-11-111111");
            String DIFFERENT_FIRST_NAME = "Different First Name";
            String DIFFERENT_LAST_NAME = "Different Last Name";
            Password DIFFERENT_PASSWORD = Mockito.mock(Password.class);
            SystemRole DIFFERENT_SYSTEM_ROLE = Mockito.mock(SystemRole.class);
            JobRole DIFFERENT_JOB_ROLE = Mockito.mock(JobRole.class);
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME,
                            TEST_LAST_NAME, TEST_EMAIL, TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);

                    User DIFFERENT_USER = new User(DIFFERENT_ID, DIFFERENT_FIRST_NAME,
                            DIFFERENT_LAST_NAME, TEST_EMAIL, DIFFERENT_PASSWORD, DIFFERENT_SYSTEM_ROLE,
                            DIFFERENT_JOB_ROLE);
                    assertTrue(user.equals(DIFFERENT_USER));
                }
            }
        }
    }

    @Nested
    @DisplayName("Staff skills")
    public class StaffSkills {
        @Test
        @DisplayName("adds staff skill to staffSkills when addStaffSkill passed valid staff skill")
        void test35() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    StaffSkill TEST_STAFF_SKILL = Mockito.mock(StaffSkill.class);
                    assertDoesNotThrow(() -> user.addStaffSkill(TEST_STAFF_SKILL));
                    StaffSkill[] EXPECTED_STAFF_SKILL_ARRAY = new StaffSkill[]{TEST_STAFF_SKILL};
                    assertArrayEquals(EXPECTED_STAFF_SKILL_ARRAY, user.getStaffSkills());
                }
            }
        }

        @Test
        @DisplayName("throws EntryAlreadyExistsException when addStaffSkill passed staff skill " +
                "already in staffSkills array")
        void test36() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    StaffSkill TEST_STAFF_SKILL = Mockito.mock(StaffSkill.class);
                    assertDoesNotThrow(() -> user.addStaffSkill(TEST_STAFF_SKILL));
                    assertThrows(EntryAlreadyExistsException.class,
                            () -> user.addStaffSkill(TEST_STAFF_SKILL));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when addStaffSkill passed null staff skill value")
        void test37() {
            String ERROR_MESSAGE = "Staff skill must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    StaffSkill TEST_STAFF_SKILL = Mockito.mock(StaffSkill.class);
                    assertThrows(IllegalArgumentException.class, () -> user.addStaffSkill(null));
                }
            }
        }

        @Test
        @DisplayName("removes staff skill from staffSkills when removeStaffSkill passed valid staff skill")
        void test38() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    StaffSkill TEST_STAFF_SKILL = Mockito.mock(StaffSkill.class);
                    assertDoesNotThrow(() -> user.addStaffSkill(TEST_STAFF_SKILL));
                    user.removeStaffSkill(TEST_STAFF_SKILL);
                    StaffSkill[] EXPECTED_STAFF_SKILL_ARRAY = new StaffSkill[0];
                    assertArrayEquals(EXPECTED_STAFF_SKILL_ARRAY, user.getStaffSkills());
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when removeStaffSkill passed null staff " +
                "skill value")
        void test39() {
            String ERROR_MESSAGE = "Staff skill must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    StaffSkill TEST_STAFF_SKILL = Mockito.mock(StaffSkill.class);
                    assertThrows(IllegalArgumentException.class, () -> user.removeStaffSkill(null));
                }
            }
        }
    }

    @Nested
    @DisplayName("Direct reports")
    public class DirectReports {
        @Test
        @DisplayName("adds direct report to directReports when addDirectReport passed valid User")
        void test40() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    User TEST_DIRECT_REPORT = Mockito.mock(User.class);
                        when(TEST_DIRECT_REPORT.getAllReports()).thenReturn(new User[0]);
                    assertDoesNotThrow(() -> user.addDirectReport(TEST_DIRECT_REPORT));
                    User[] EXPECTED_DIRECT_REPORT_ARRAY = new User[]{TEST_DIRECT_REPORT};
                    assertArrayEquals(EXPECTED_DIRECT_REPORT_ARRAY, user.getAllReports());
                }
            }
        }

        @Test
        @DisplayName("throws EntryAlreadyExistsException when addDirectReport passed user already" +
                " in directReports array")
        void test41() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    User TEST_DIRECT_REPORT = Mockito.mock(User.class);
                    assertDoesNotThrow(() -> user.addDirectReport(TEST_DIRECT_REPORT));
                    assertThrows(EntryAlreadyExistsException.class,
                            () -> user.addDirectReport(TEST_DIRECT_REPORT));
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when addDirectReport passed null user " +
                "value")
        void test42() {
            String ERROR_MESSAGE = "Direct report must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertThrows(IllegalArgumentException.class,
                            () -> user.addDirectReport(null));
                }
            }
        }

        @Test
        @DisplayName("removes user from directReports when removeDirectReport passed valid user")
        void test43() {
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    User TEST_DIRECT_REPORT = Mockito.mock(User.class);
                    assertDoesNotThrow(() -> user.addDirectReport(TEST_DIRECT_REPORT));
                    user.removeDirectReport(TEST_DIRECT_REPORT);
                    User[] EXPECTED_DIRECT_REPORT_ARRAY = new User[0];
                    assertArrayEquals(EXPECTED_DIRECT_REPORT_ARRAY, user.getAllReports());
                }
            }
        }

        @Test
        @DisplayName("throws IllegalArgumentException when removeDirectReport passed null user " +
                "value")
        void test44() {
            String ERROR_MESSAGE = "Direct report must not be null";
            try (MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class)) {
                try (MockedConstruction<FullName> mockFullName = Mockito.mockConstruction(FullName.class)) {
                    mockValidator.when(() -> Validator.isNull(null, ERROR_MESSAGE))
                            .thenThrow(IllegalArgumentException.class);
                    User user = new User(TEST_ID, TEST_FIRST_NAME, TEST_LAST_NAME, TEST_EMAIL,
                            TEST_PASSWORD, TEST_SYSTEM_ROLE, TEST_JOB_ROLE);
                    assertThrows(IllegalArgumentException.class,
                            () -> user.removeDirectReport(null));
                }
            }
        }
    }
}
