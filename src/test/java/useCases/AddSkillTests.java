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

@DisplayName("AddSkill")
public class AddSkillTests {
    static SkillRepository skillRepository;
    static MockedStatic<UUIDGenerator> mockUUIDGenerator;
    static MockedStatic<Validator> mockValidator;
    static String INVALID_DESCRIPTION = null;
    static String VALID_DESCRIPTION = "VALID_DESCRIPTION";
    static Category INVALID_CATEGORY = null;
    static Category VALID_CATEGORY = Mockito.mock(Category.class);

    @BeforeAll
    static void setup() {
        skillRepository = Mockito.mock(SkillRepositoryImpl.class);
        mockUUIDGenerator = Mockito.mockStatic(UUIDGenerator.class);
        mockUUIDGenerator.when(() -> UUIDGenerator.generate())
                .thenReturn(UUID.fromString("0000-00-00-00-000000"));
        mockValidator = Mockito.mockStatic(Validator.class);
        mockValidator.when(() -> Validator.isNull(eq(null), anyString()))
                .thenThrow(new IllegalArgumentException());
    }

    @AfterAll
    static void teardown() {
        mockUUIDGenerator.close();
        mockValidator.close();
    }

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(AddSkill.class, new AddSkill(skillRepository));
    }

    @Test
    @DisplayName("adds new skill to skillRepository when execute passed valid description and " +
            "category values")
    void test02() throws EntryAlreadyExistsException {
        AddSkill addSkill = new AddSkill(skillRepository);
        assertDoesNotThrow(() -> addSkill.execute(VALID_DESCRIPTION, VALID_CATEGORY));

        Skill skillCreated = new Skill(UUIDGenerator.generate(), VALID_DESCRIPTION,
                VALID_CATEGORY);
        doNothing().when(skillRepository).add(skillCreated);
        verify(skillRepository).add(skillCreated);
    }

    @Test
    @DisplayName("throws EntryAlreadyExistsException when execute passed description and category" +
            " of skill that already exists in skillRepository")
    void test03() throws EntryAlreadyExistsException {
        EntryAlreadyExistsException EXCEPTION = Mockito.mock(EntryAlreadyExistsException.class);
        AddSkill addSkill = new AddSkill(skillRepository);
        Skill skillCreated = new Skill(UUIDGenerator.generate(), VALID_DESCRIPTION,
                VALID_CATEGORY);
        doThrow(EXCEPTION).when(skillRepository).add(skillCreated);
        assertThrows(EntryAlreadyExistsException.class,
                () -> addSkill.execute(VALID_DESCRIPTION, VALID_CATEGORY));
    }

    @Test
    @DisplayName("throws IllegalArgumentException when execute passed invalid description or " +
            "category value")
    void test04() {
        AddSkill addSkill = new AddSkill(skillRepository);
        assertThrows(IllegalArgumentException.class,
                () -> addSkill.execute(INVALID_DESCRIPTION, VALID_CATEGORY));
        assertThrows(IllegalArgumentException.class,
                () -> addSkill.execute(VALID_DESCRIPTION, INVALID_CATEGORY));
    }

}