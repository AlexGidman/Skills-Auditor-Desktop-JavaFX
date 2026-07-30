package useCases;

import domain.Skill;
import domain.SkillLevel;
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
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("AddStaffSkill")
public class AddStaffSkillTests {
    static final Skill VALID_SKILL = Mockito.mock(Skill.class);
    static final SkillLevel VALID_SKILL_LEVEL = Mockito.mock(SkillLevel.class);
    static final String VALID_NOTES = "VALID_NOTES";
    static final Optional VALID_EXPIRY_DATE = Optional.empty();
    static final UUID VALID_USER_ID = UUID.fromString("1111-11-11-11-111111");
    static UserRepository userRepository = Mockito.mock(UserRepositoryImpl.class);
    static MockedStatic<Validator> mockValidator;

    @BeforeAll
    static void setup() {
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
        assertInstanceOf(AddStaffSkill.class, new AddStaffSkill(userRepository));
    }

    @Test
    @DisplayName("adds staff skill to user in userRepository when execute passed valid values")
    void test02() throws EntryAlreadyExistsException {
        User user = Mockito.mock(User.class);
        when(user.getId()).thenReturn(VALID_USER_ID);
        when(userRepository.getAll()).thenReturn(Arrays.asList(user));
        AddStaffSkill addStaffSkillImpl = new AddStaffSkill(userRepository);

        assertDoesNotThrow(() -> addStaffSkillImpl.execute(VALID_SKILL, VALID_SKILL_LEVEL,
            VALID_NOTES, VALID_EXPIRY_DATE, VALID_USER_ID));
        verify(user).addStaffSkill(any(StaffSkill.class));
    }

    @Test
    @DisplayName("throws EntryAlreadyExistsException when execute passed StaffSkill that already " +
            "exists in users StaffSkills")
    void test03() throws EntryAlreadyExistsException {
        EntryAlreadyExistsException EXCEPTION = Mockito.mock(EntryAlreadyExistsException.class);
        User user = Mockito.mock(User.class);
        when(user.getId()).thenReturn(VALID_USER_ID);
        when(userRepository.getAll()).thenReturn(Arrays.asList(user));
        AddStaffSkill addStaffSkillImpl = new AddStaffSkill(userRepository);
        doThrow(EXCEPTION).when(user).addStaffSkill(any(StaffSkill.class));

        assertThrows(EntryAlreadyExistsException.class,
                () -> addStaffSkillImpl.execute(VALID_SKILL, VALID_SKILL_LEVEL, VALID_NOTES,
                        VALID_EXPIRY_DATE, VALID_USER_ID));
        verify(user).addStaffSkill(any(StaffSkill.class));
    }

    @Test
    @DisplayName("throws UserDoesNotExistException when execute passed user id that does not " +
            "exist in userRepository")
    void test04() {
        User user = Mockito.mock(User.class);
        when(user.getId()).thenReturn(VALID_USER_ID);
        when(userRepository.getAll()).thenReturn(Arrays.asList());
        AddStaffSkill addStaffSkillImpl = new AddStaffSkill(userRepository);

        assertThrows(UserDoesNotExistException.class,
                () -> addStaffSkillImpl.execute(VALID_SKILL, VALID_SKILL_LEVEL, VALID_NOTES,
                        VALID_EXPIRY_DATE, VALID_USER_ID));
    }

    @Test
    @DisplayName("throws IllegalArgumentException when execute passed null staff skill value")
    void test05() throws EntryAlreadyExistsException {
        AddStaffSkill addStaffSkillImpl = new AddStaffSkill(userRepository);

        assertThrows(IllegalArgumentException.class,
                () -> addStaffSkillImpl.execute(null, VALID_SKILL_LEVEL, VALID_NOTES,
                        VALID_EXPIRY_DATE, VALID_USER_ID));
    }


}