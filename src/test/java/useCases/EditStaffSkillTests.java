package useCases;

import domain.SkillLevel;
import domain.StaffSkill;
import domain.User;
import exceptions.EntryAlreadyExistsException;
import exceptions.SkillDoesNotExistException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import repositories.UserRepositoryImpl;
import repositories.interfaces.UserRepository;

import java.util.Arrays;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@DisplayName("EditStaffSkill")
public class EditStaffSkillTests {
    static final UUID VALID_STAFF_SKILL_ID = UUID.fromString("0000-00-00-00-000000");
    static final String VALID_SKILL_NOTES = "VALID_SKILL_NOTES";
    static final SkillLevel VALID_SKILL_LEVEL = Mockito.mock(SkillLevel.class);
    static UserRepository userRepository = Mockito.mock(UserRepositoryImpl.class);

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(EditStaffSkill.class, new EditStaffSkill(userRepository));
    }

    @Test
    @DisplayName("edits staff skill on user in userRespository when execute passed valid staff " +
            "skill id, notes and level")
    void test02() throws EntryAlreadyExistsException {
        User user = Mockito.mock(User.class);
        StaffSkill staffSkill = Mockito.mock(StaffSkill.class);
        when(staffSkill.getId()).thenReturn(VALID_STAFF_SKILL_ID);
        when(user.getStaffSkills()).thenReturn(new StaffSkill[]{staffSkill});
        when(userRepository.getAll()).thenReturn(Arrays.asList(user));

        EditStaffSkill editStaffSkill = new EditStaffSkill(userRepository);
        assertDoesNotThrow(() -> editStaffSkill.execute(VALID_STAFF_SKILL_ID, VALID_SKILL_NOTES,
                VALID_SKILL_LEVEL));
        verify(staffSkill).setNotes(VALID_SKILL_NOTES);
        verify(staffSkill).setLevel(VALID_SKILL_LEVEL);
    }

    @Test
    @DisplayName("throws SkillDoesNotExistException when execute passed staff skill id that does " +
            "not exist on user in userRepository")
    void test04() {
        User user = Mockito.mock(User.class);
        when(user.getStaffSkills()).thenReturn(new StaffSkill[0]);
        when(userRepository.getAll()).thenReturn(Arrays.asList(user));

        EditStaffSkill editStaffSkill = new EditStaffSkill(userRepository);
        assertThrows(SkillDoesNotExistException.class,
                () -> editStaffSkill.execute(VALID_STAFF_SKILL_ID, VALID_SKILL_NOTES,
                        VALID_SKILL_LEVEL));
    }

    @Test
    @DisplayName("throws IllegalArgumentException when execute passed null skillNotes value")
    void test05() {
        User user = Mockito.mock(User.class);
        StaffSkill staffSkill = Mockito.mock(StaffSkill.class);
        when(staffSkill.getId()).thenReturn(VALID_STAFF_SKILL_ID);
        doThrow(new IllegalArgumentException()).when(staffSkill).setNotes(eq(null));
        when(user.getStaffSkills()).thenReturn(new StaffSkill[]{staffSkill});
        when(userRepository.getAll()).thenReturn(Arrays.asList(user));

        EditStaffSkill editStaffSkill = new EditStaffSkill(userRepository);
        assertThrows(IllegalArgumentException.class,
                () -> editStaffSkill.execute(VALID_STAFF_SKILL_ID, null,
                        VALID_SKILL_LEVEL));
    }

    @Test
    @DisplayName("throws IllegalArgumentException when execute passed null skillLevel value")
    void test06() {
        User user = Mockito.mock(User.class);
        StaffSkill staffSkill = Mockito.mock(StaffSkill.class);
        when(staffSkill.getId()).thenReturn(VALID_STAFF_SKILL_ID);
        doThrow(new IllegalArgumentException()).when(staffSkill).setLevel(eq(null));
        when(user.getStaffSkills()).thenReturn(new StaffSkill[]{staffSkill});
        when(userRepository.getAll()).thenReturn(Arrays.asList(user));

        EditStaffSkill editStaffSkill = new EditStaffSkill(userRepository);
        assertThrows(IllegalArgumentException.class,
                () -> editStaffSkill.execute(VALID_STAFF_SKILL_ID, VALID_SKILL_NOTES,
                        null));
    }


}