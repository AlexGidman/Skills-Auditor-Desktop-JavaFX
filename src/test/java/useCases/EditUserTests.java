package useCases;

import domain.JobRole;
import domain.Password;
import domain.SystemRole;
import domain.User;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.UserRepositoryImpl;
import repositories.interfaces.UserRepository;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@DisplayName("EditUser")
public class EditUserTests {
    static final UUID VALID_ID = UUID.fromString("0000-00-00-00-000000");
    static final String VALID_FIRSTNAME = "VALID_FIRSTNAME";
    static final String VALID_LASTNAME = "VALID_LASTNAME";
    static final String VALID_EMAIL = "VALID@EMAIL.COM";
    static final Password VALID_PASSWORD = Mockito.mock(Password.class);
    static final SystemRole VALID_SYSTEM_ROLE = Mockito.mock(SystemRole.class);
    static final JobRole VALID_JOB_ROLE = Mockito.mock(JobRole.class);
    static UserRepository userRepository;
    static MockedStatic<Validator> mockValidator;

    @BeforeAll
    static void setup() {
        userRepository = Mockito.mock(UserRepositoryImpl.class);
        mockValidator = Mockito.mockStatic(Validator.class);
        mockValidator.when(() -> Validator.isNull(eq(null), anyString()))
                .thenThrow(new IllegalArgumentException());
    }

    @AfterAll
    static void teardown() {
        mockValidator.close();
    }

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(EditUser.class, new EditUser(userRepository));
    }

    @Test
    @DisplayName("edits user in userRepository when execute passed valid params")
    void test02() throws EntryAlreadyExistsException {
        EditUser editUser = new EditUser(userRepository);
        assertDoesNotThrow(() -> editUser.execute(VALID_ID, VALID_FIRSTNAME, VALID_LASTNAME,
                VALID_EMAIL, VALID_PASSWORD, VALID_SYSTEM_ROLE, VALID_JOB_ROLE));

        User userEdited = new User(VALID_ID, VALID_FIRSTNAME, VALID_LASTNAME,
                VALID_EMAIL, VALID_PASSWORD, VALID_SYSTEM_ROLE, VALID_JOB_ROLE);
        doNothing().when(userRepository).edit(userEdited);
        verify(userRepository).edit(userEdited);
    }

    @Test
    @DisplayName("throws EntryAlreadyExistsException when execute passed changed email of user " +
            "that already exists in userRepository")
    void test03() throws EntryAlreadyExistsException {
        EntryAlreadyExistsException EXCEPTION = Mockito.mock(EntryAlreadyExistsException.class);
        EditUser editUser = new EditUser(userRepository);
        User userCreated = new User(VALID_ID, VALID_FIRSTNAME, VALID_LASTNAME,
                VALID_EMAIL, VALID_PASSWORD, VALID_SYSTEM_ROLE, VALID_JOB_ROLE);
        doThrow(EXCEPTION).when(userRepository).edit(userCreated);
        assertThrows(EntryAlreadyExistsException.class,
                () -> editUser.execute(VALID_ID, VALID_FIRSTNAME, VALID_LASTNAME,
                        VALID_EMAIL, VALID_PASSWORD, VALID_SYSTEM_ROLE, VALID_JOB_ROLE));
    }

    @Test
    @DisplayName("throws IllegalArgumentException when execute passed invalid value for User " +
            "constructor")
    void test04() {
        EditUser editUser = new EditUser(userRepository);
        assertThrows(IllegalArgumentException.class,
                () -> editUser.execute(null, VALID_FIRSTNAME, VALID_LASTNAME,
                        VALID_EMAIL, VALID_PASSWORD, VALID_SYSTEM_ROLE, VALID_JOB_ROLE));
        assertThrows(IllegalArgumentException.class,
                () -> editUser.execute(VALID_ID, null, VALID_LASTNAME,
                        VALID_EMAIL, VALID_PASSWORD, VALID_SYSTEM_ROLE, VALID_JOB_ROLE));
        assertThrows(IllegalArgumentException.class,
                () -> editUser.execute(VALID_ID, VALID_FIRSTNAME, null,
                        VALID_EMAIL, VALID_PASSWORD, VALID_SYSTEM_ROLE, VALID_JOB_ROLE));
        assertThrows(IllegalArgumentException.class,
                () -> editUser.execute(VALID_ID, VALID_FIRSTNAME, VALID_LASTNAME,
                        null, VALID_PASSWORD, VALID_SYSTEM_ROLE, VALID_JOB_ROLE));
        assertThrows(IllegalArgumentException.class,
                () -> editUser.execute(VALID_ID, VALID_FIRSTNAME, VALID_LASTNAME,
                        VALID_EMAIL, null, VALID_SYSTEM_ROLE, VALID_JOB_ROLE));
        assertThrows(IllegalArgumentException.class,
                () -> editUser.execute(VALID_ID, VALID_FIRSTNAME, VALID_LASTNAME,
                        VALID_EMAIL, VALID_PASSWORD, null, VALID_JOB_ROLE));
        assertThrows(IllegalArgumentException.class,
                () -> editUser.execute(VALID_ID, VALID_FIRSTNAME, VALID_LASTNAME,
                        VALID_EMAIL, VALID_PASSWORD, VALID_SYSTEM_ROLE, null));
    }

}