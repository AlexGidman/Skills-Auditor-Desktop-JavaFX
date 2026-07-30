package useCases;

import domain.StaffSkill;
import domain.User;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import exceptions.UserDoesNotExistException;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.UserRepositoryImpl;
import repositories.interfaces.UserRepository;

import java.util.Arrays;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@DisplayName("DeleteStaffSkill")
public class DeleteStaffSkillTests {
    static final StaffSkill VALID_STAFF_SKILL = Mockito.mock(StaffSkill.class);
    static final UUID VALID_USER_ID = UUID.fromString("1111-11-11-11-111111");
    static UserRepository userRepository = Mockito.mock(UserRepositoryImpl.class);
    static MockedStatic<Validator> mockValidator = Mockito.mockStatic(Validator.class);

    @BeforeAll
    static void setup() {
        mockValidator.when(() -> Validator.isNull(null, "Staff skill must not be null"))
                .thenThrow(new IllegalArgumentException());
    }

    @AfterAll
    static void teardown() {
        mockValidator.close();
    }

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(DeleteStaffSkill.class, new DeleteStaffSkill(userRepository));
    }

    @Test
    @DisplayName("removes staff skill from user in userRepository when execute passed valid values")
    void test02() throws EntryAlreadyExistsException {
        User user = Mockito.mock(User.class);
        when(user.getId()).thenReturn(VALID_USER_ID);
        when(userRepository.getAll()).thenReturn(Arrays.asList(user));
        DeleteStaffSkill deleteStaffSkill = new DeleteStaffSkill(userRepository);

        assertDoesNotThrow(() -> deleteStaffSkill.execute(VALID_STAFF_SKILL, user));
        verify(user).removeStaffSkill(VALID_STAFF_SKILL);
    }

    @Test
    @DisplayName("throws UserDoesNotExistException when execute passed user id that does not " +
            "exist in userRepository")
    void test04() {
        User user = Mockito.mock(User.class);
        when(user.getId()).thenReturn(VALID_USER_ID);
        when(userRepository.getAll()).thenReturn(Arrays.asList());
        DeleteStaffSkill deleteStaffSkill = new DeleteStaffSkill(userRepository);

        assertThrows(UserDoesNotExistException.class,
                () -> deleteStaffSkill.execute(VALID_STAFF_SKILL, user));
    }

    @Test
    @DisplayName("throws IllegalArgumentException when execute passed null staffSkill value")
    void test05() {
        User user = Mockito.mock(User.class);
        DeleteStaffSkill deleteStaffSkill = new DeleteStaffSkill(userRepository);
        assertThrows(IllegalArgumentException.class,
                () -> deleteStaffSkill.execute(null, user));
    }


}