package repositories;

import domain.JobRole;
import domain.Password;
import domain.SystemRole;
import domain.User;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import globals.interfaces.DataProvider;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.interfaces.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@DisplayName("UserRepositoryImpl")
public class UserRepositoryImplTests {
    static DataProvider TEST_DATA_PROVIDER;
    static List<User> TEST_USERS;
    static MockedStatic<Validator> mockValidator;

    @BeforeAll
    static void setup() {
        mockValidator = Mockito.mockStatic(Validator.class);
        mockValidator.when(() -> Validator.isNull(eq(null), anyString())).thenThrow(new IllegalArgumentException());
    }

    @AfterAll
    static void teardown() {
        mockValidator.close();
    }

    @Nested
    @DisplayName("Partially stubbed tests")
    public class PartiallyStubbedTests {

        /*
         * Mockito does not allow for stubbing equals() calls therefore, these test requires
         * actual User objects to be used.
         */

        @BeforeEach
        void setup() {
            TEST_DATA_PROVIDER = Mockito.mock(DataProvider.class);
            TEST_USERS = new ArrayList<>();
        }

        @Test
        @DisplayName("throws EntryAlreadyExistsException if edit passed user that exists in the " +
                "DataProvider with the same email as another user in the DataProvider")
        void test01() {
            UUID TEST_ID_1 = UUID.fromString("0000-00-00-00-000000");
            UUID TEST_ID_2 = UUID.fromString("1111-11-11-11-111111");
            String TEST_FIRST_NAME_1 = "TEST_FIRST_NAME_1";
            String TEST_FIRST_NAME_2 = "TEST_FIRST_NAME_2";
            String TEST_LAST_NAME_1 = "TEST_LAST_NAME_1";
            String TEST_LAST_NAME_2 = "TEST_LAST_NAME_2";
            String TEST_EMAIL_1 = "TEST_1@EMAIL.COM";
            String TEST_EMAIL_2 = "TEST_2@EMAIL.COM";
            Password TEST_PASSWORD_1 = Mockito.mock(Password.class);
            Password TEST_PASSWORD_2 = Mockito.mock(Password.class);
            SystemRole TEST_SYSROLE_1 = Mockito.mock(SystemRole.class);
            SystemRole TEST_SYSROLE_2 = Mockito.mock(SystemRole.class);
            JobRole TEST_JOBROLE_1 = Mockito.mock(JobRole.class);
            JobRole TEST_JOBROLE_2 = Mockito.mock(JobRole.class);

            User FIRST_USER = new User(TEST_ID_1, TEST_FIRST_NAME_1, TEST_LAST_NAME_1,
                    TEST_EMAIL_1, TEST_PASSWORD_1, TEST_SYSROLE_1, TEST_JOBROLE_1);
            User SECOND_USER = new User(TEST_ID_2, TEST_FIRST_NAME_2, TEST_LAST_NAME_2,
                    TEST_EMAIL_2, TEST_PASSWORD_2, TEST_SYSROLE_2, TEST_JOBROLE_2);

            TEST_USERS.add(FIRST_USER);
            TEST_USERS.add(SECOND_USER);
            when(TEST_DATA_PROVIDER.getUsers()).thenReturn(TEST_USERS);

            User EDITED_SECOND_USER = new User(TEST_ID_2, TEST_FIRST_NAME_2, TEST_LAST_NAME_2,
                    TEST_EMAIL_1, TEST_PASSWORD_2, TEST_SYSROLE_2, TEST_JOBROLE_2);
            UserRepository userRepository = new UserRepositoryImpl(TEST_DATA_PROVIDER);
            assertThrows(EntryAlreadyExistsException.class, () -> userRepository.edit(EDITED_SECOND_USER));

        }

        @Test
        @DisplayName("sets User fullname, email, password, jobrole, and systemrole when edit " +
                "passed valid user that does not already exist in DataProvider")
        void test02() {
            UUID TEST_ID = UUID.fromString("0000-00-00-00-000000");
            String TEST_FIRST_NAME_1 = "TEST_FIRST_NAME_1";
            String TEST_FIRST_NAME_2 = "TEST_FIRST_NAME_2";
            String TEST_LAST_NAME_1 = "TEST_LAST_NAME_1";
            String TEST_LAST_NAME_2 = "TEST_LAST_NAME_2";
            String TEST_EMAIL_1 = "TEST_1@EMAIL.COM";
            String TEST_EMAIL_2 = "TEST_2@EMAIL.COM";
            Password TEST_PASSWORD_1 = Mockito.mock(Password.class);
            Password TEST_PASSWORD_2 = Mockito.mock(Password.class);
            SystemRole TEST_SYSROLE_1 = Mockito.mock(SystemRole.class);
            SystemRole TEST_SYSROLE_2 = Mockito.mock(SystemRole.class);
            JobRole TEST_JOBROLE_1 = Mockito.mock(JobRole.class);
            JobRole TEST_JOBROLE_2 = Mockito.mock(JobRole.class);

            User USER = new User(TEST_ID, TEST_FIRST_NAME_1, TEST_LAST_NAME_1,
                    TEST_EMAIL_1, TEST_PASSWORD_1, TEST_SYSROLE_1, TEST_JOBROLE_1);
            User EDITED_USER = new User(TEST_ID, TEST_FIRST_NAME_2, TEST_LAST_NAME_2,
                    TEST_EMAIL_2, TEST_PASSWORD_2, TEST_SYSROLE_2, TEST_JOBROLE_2);

            TEST_USERS.add(USER);
            when(TEST_DATA_PROVIDER.getUsers()).thenReturn(TEST_USERS);
            UserRepository userRepository = new UserRepositoryImpl(TEST_DATA_PROVIDER);
            assertEquals(1, userRepository.getAll().size());
            assertDoesNotThrow(() -> userRepository.edit(EDITED_USER));
            assertEquals(1, userRepository.getAll().size());
            assertEquals(TEST_FIRST_NAME_2, userRepository.getAll().get(0).getFirstName());
            assertEquals(TEST_LAST_NAME_2, userRepository.getAll().get(0).getLastName());
            assertEquals(TEST_EMAIL_2, userRepository.getAll().get(0).getEmail());
            assertEquals(TEST_PASSWORD_2, userRepository.getAll().get(0).getPassword());
            assertEquals(TEST_SYSROLE_2, userRepository.getAll().get(0).getSystemRole());
            assertEquals(TEST_JOBROLE_2, userRepository.getAll().get(0).getJobRole());
        }
    }

    @Nested
    @DisplayName("Fully stubbed tests")
    public class FullyStubbed {
        static final User MOCK_USER = Mockito.mock(User.class);

        @BeforeEach
        void setup() {
            TEST_DATA_PROVIDER = Mockito.mock(DataProvider.class);
            TEST_USERS = new ArrayList<>();

            TEST_USERS.add(MOCK_USER);
            when(TEST_DATA_PROVIDER.getUsers()).thenReturn(TEST_USERS);
        }

        @Test
        @DisplayName("initialises correctly")
        void test03() {
            assertInstanceOf(UserRepositoryImpl.class, new UserRepositoryImpl(TEST_DATA_PROVIDER));
            assertInstanceOf(UserRepository.class, new UserRepositoryImpl(TEST_DATA_PROVIDER));
        }

        @Test
        @DisplayName("throws IllegalArgumentException if null data provider value passed to " +
                "constructor")
        void test04() {
            assertThrows(IllegalArgumentException.class, () -> new UserRepositoryImpl(null));
        }

        @Test
        @DisplayName("returns list of users from DataProvider when getAll called")
        void test05() {
            UserRepository userRepository = new UserRepositoryImpl(TEST_DATA_PROVIDER);
            assertArrayEquals(TEST_USERS.toArray(), userRepository.getAll().toArray());
        }

        @Test
        @DisplayName("throws EntryAlreadyExistsException if add passed user that already exists " +
                "in DataProvider")
        void test06() {
            UserRepository userRepository = new UserRepositoryImpl(TEST_DATA_PROVIDER);
            assertThrows(EntryAlreadyExistsException.class, () -> userRepository.add(MOCK_USER));
        }

        @Test
        @DisplayName("adds user to DataProvider user list when passed valid user value")
        void test07() {
            User ANOTHER_MOCK_USER = Mockito.mock(User.class);
            UserRepository userRepository = new UserRepositoryImpl(TEST_DATA_PROVIDER);
            assertDoesNotThrow(() -> userRepository.add(ANOTHER_MOCK_USER));
            assertTrue(userRepository.getAll().contains(ANOTHER_MOCK_USER));
        }

        @Test
        @DisplayName("throws IllegalArgumentException if null user value passed to add")
        void test08() {
            UserRepository userRepository = new UserRepositoryImpl(TEST_DATA_PROVIDER);
            assertThrows(IllegalArgumentException.class, () -> userRepository.add(null));

        }

        @Test
        @DisplayName("throws IllegalArgumentException if null user value passed to edit")
        void test09() {
            UserRepository userRepository = new UserRepositoryImpl(TEST_DATA_PROVIDER);
            assertThrows(IllegalArgumentException.class, () -> userRepository.edit(null));
        }
    }

}
