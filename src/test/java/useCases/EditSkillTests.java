package useCases;

import domain.Category;
import domain.Skill;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import useCases.utility.UUIDGenerator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.SkillRepositoryImpl;
import repositories.interfaces.SkillRepository;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@DisplayName("EditSkill")
public class EditSkillTests {
    static SkillRepository skillRepository;
    static MockedStatic<UUIDGenerator> mockUUIDGenerator;
    static MockedStatic<Validator> mockValidator;
    static UUID VALID_ID = UUID.fromString("0000-00-00-00-000000");
    static String VALID_DESCRIPTION = "VALID_DESCRIPTION";
    static Category VALID_CATEGORY = Mockito.mock(Category.class);

    @BeforeAll
    static void setup() {
        skillRepository = Mockito.mock(SkillRepositoryImpl.class);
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
        assertInstanceOf(EditSkill.class, new EditSkill(skillRepository));
    }

    @Test
    @DisplayName("edits user in userRepository when execute passed valid description and category")
    void test02() throws EntryAlreadyExistsException {
        EditSkill editSkill = new EditSkill(skillRepository);
        assertDoesNotThrow(() -> editSkill.execute(VALID_ID, VALID_DESCRIPTION, VALID_CATEGORY));
        Skill editedSkill = new Skill(VALID_ID, VALID_DESCRIPTION, VALID_CATEGORY);
        doNothing().when(skillRepository).edit(editedSkill);
        verify(skillRepository).edit(editedSkill);
    }

    @Test
    @DisplayName("throws EntryAlreadyExistsException when execute passed changed description and " +
            "category of skill that already exists in skillRepository")
    void test03() throws EntryAlreadyExistsException {
        EntryAlreadyExistsException EXCEPTION = Mockito.mock(EntryAlreadyExistsException.class);
        EditSkill editSkill = new EditSkill(skillRepository);
        Skill editedSkill = new Skill(VALID_ID, VALID_DESCRIPTION, VALID_CATEGORY);
        doThrow(EXCEPTION).when(skillRepository).edit(editedSkill);
        assertThrows(EntryAlreadyExistsException.class,
                () -> editSkill.execute(VALID_ID, VALID_DESCRIPTION, VALID_CATEGORY));
    }

    @Test
    @DisplayName("throws IllegalArgumentException when execute passed invalid id, description or " +
            "category value")
    void test04() {
        EditSkill editSkill = new EditSkill(skillRepository);
        assertThrows(IllegalArgumentException.class,
                () -> editSkill.execute(null, VALID_DESCRIPTION, VALID_CATEGORY));
        assertThrows(IllegalArgumentException.class,
                () -> editSkill.execute(VALID_ID, null, VALID_CATEGORY));
        assertThrows(IllegalArgumentException.class,
                () -> editSkill.execute(VALID_ID, VALID_DESCRIPTION, null));
    }

}