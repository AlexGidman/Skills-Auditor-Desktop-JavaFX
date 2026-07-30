package repositories;

import domain.Category;
import domain.Skill;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import globals.interfaces.DataProvider;
import org.junit.jupiter.api.*;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.interfaces.SkillRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@DisplayName("SkillRepositoryImpl")
public class SkillRepositoryImplTests {
    static DataProvider TEST_DATA_PROVIDER;
    static List<Skill> TEST_SKILLS;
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
         * actual Skill objects to be used.
         */

        @BeforeEach
        void setup() {
            TEST_DATA_PROVIDER = Mockito.mock(DataProvider.class);
            TEST_SKILLS = new ArrayList<>();
        }

        @Test
        @DisplayName("throws EntryAlreadyExistsException if edit passed skill that exists in the " +
                "DataProvider with the same category and description as another skill in the " +
                "DataProvider")
        void test01() {
            UUID TEST_ID_1 = UUID.fromString("0000-00-00-00-000000");
            UUID TEST_ID_2 = UUID.fromString("1111-11-11-11-111111");
            String TEST_DESCRIPTION_1 = "TEST_DESCRIPTION_1";
            String TEST_DESCRIPTION_2 = "TEST_DESCRIPTION_2";
            Category TEST_CATEGORY_1 = Mockito.mock(Category.class);
            Category TEST_CATEGORY_2 = Mockito.mock(Category.class);

            Skill FIRST_SKILL = new Skill(TEST_ID_1, TEST_DESCRIPTION_1, TEST_CATEGORY_1);
            Skill SECOND_SKILL = new Skill(TEST_ID_2, TEST_DESCRIPTION_2, TEST_CATEGORY_2);
            TEST_SKILLS.add(FIRST_SKILL);
            TEST_SKILLS.add(SECOND_SKILL);

            when(TEST_DATA_PROVIDER.getSkills()).thenReturn(TEST_SKILLS);

            Skill EDITED_SECOND_SKILL = new Skill(TEST_ID_2, TEST_DESCRIPTION_1, TEST_CATEGORY_1);
            SkillRepository skillRepository = new SkillRepositoryImpl(TEST_DATA_PROVIDER);
            assertThrows(EntryAlreadyExistsException.class, () -> skillRepository.edit(EDITED_SECOND_SKILL));

        }

        @Test
        @DisplayName("sets Skill description and category when edit passed valid skill that does " +
                "not already exist in DataProvider")
        void test02() {
            UUID TEST_ID = UUID.fromString("0000-00-00-00-000000");
            String TEST_DESCRIPTION_1 = "TEST_DESCRIPTION_1";
            String TEST_DESCRIPTION_2 = "TEST_DESCRIPTION_2";
            Category TEST_CATEGORY_1 = Mockito.mock(Category.class);
            Category TEST_CATEGORY_2 = Mockito.mock(Category.class);

            Skill SKILL = new Skill(TEST_ID, TEST_DESCRIPTION_1, TEST_CATEGORY_1);
            Skill EDITED_SKILL = new Skill(TEST_ID, TEST_DESCRIPTION_2, TEST_CATEGORY_2);

            TEST_SKILLS.add(SKILL);
            when(TEST_DATA_PROVIDER.getSkills()).thenReturn(TEST_SKILLS);
            SkillRepository skillRepository = new SkillRepositoryImpl(TEST_DATA_PROVIDER);
            assertEquals(1, skillRepository.getAll().size());
            assertDoesNotThrow(() -> skillRepository.edit(EDITED_SKILL));
            assertEquals(1, skillRepository.getAll().size());
            assertEquals(TEST_DESCRIPTION_2, skillRepository.getAll().get(0).getDescription());
            assertEquals(TEST_CATEGORY_2, skillRepository.getAll().get(0).getCategory());

        }
    }

    @Nested
    @DisplayName("Fully stubbed tests")
    public class FullyStubbed {
        static final Skill MOCK_SKILL = Mockito.mock(Skill.class);

        @BeforeEach
        void setup() {
            TEST_DATA_PROVIDER = Mockito.mock(DataProvider.class);
            TEST_SKILLS = new ArrayList<>();

            TEST_SKILLS.add(MOCK_SKILL);
            when(TEST_DATA_PROVIDER.getSkills()).thenReturn(TEST_SKILLS);
        }

        @Test
        @DisplayName("initialises correctly")
        void test03() {
            assertInstanceOf(SkillRepositoryImpl.class, new SkillRepositoryImpl(TEST_DATA_PROVIDER));
            assertInstanceOf(SkillRepository.class, new SkillRepositoryImpl(TEST_DATA_PROVIDER));
        }

        @Test
        @DisplayName("throws IllegalArgumentException if null data provider value passed to " +
                "constructor")
        void test04() {
            assertThrows(IllegalArgumentException.class, () -> new SkillRepositoryImpl(null));
        }


        @Test
        @DisplayName("returns list of skills from DataProvider when getAll called")
        void test05() {
            SkillRepository skillRepository = new SkillRepositoryImpl(TEST_DATA_PROVIDER);
            assertArrayEquals(TEST_SKILLS.toArray(), skillRepository.getAll().toArray());
        }

        @Test
        @DisplayName("throws EntryAlreadyExistsException if add passed skill that already exists " +
                "in DataProvider")
        void test06() {
            SkillRepository skillRepository = new SkillRepositoryImpl(TEST_DATA_PROVIDER);
            assertThrows(EntryAlreadyExistsException.class, () -> skillRepository.add(MOCK_SKILL));
        }

        @Test
        @DisplayName("adds skill to DataProvider skill list when passed valid skill value")
        void test07() {
            Skill ANOTHER_MOCK_SKILL = Mockito.mock(Skill.class);
            SkillRepository skillRepository = new SkillRepositoryImpl(TEST_DATA_PROVIDER);
            assertDoesNotThrow(() -> skillRepository.add(ANOTHER_MOCK_SKILL));
            assertTrue(skillRepository.getAll().contains(ANOTHER_MOCK_SKILL));
        }

        @Test
        @DisplayName("throws IllegalArgumentException if null skill value passed to add")
        void test08() {
            SkillRepository skillRepository = new SkillRepositoryImpl(TEST_DATA_PROVIDER);
            assertThrows(IllegalArgumentException.class, () -> skillRepository.add(null));
        }

        @Test
        @DisplayName("throws IllegalArgumentException if null skill value passed to edit")
        void test09() {
            SkillRepository skillRepository = new SkillRepositoryImpl(TEST_DATA_PROVIDER);
            assertThrows(IllegalArgumentException.class, () -> skillRepository.edit(null));
        }
    }

}
