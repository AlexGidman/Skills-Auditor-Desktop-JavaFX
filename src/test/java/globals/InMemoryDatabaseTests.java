package globals;

import domain.Category;
import domain.Skill;
import domain.User;
import globals.interfaces.DataProvider;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class InMemoryDatabaseTests {
    static List<Category> TEST_CATEGORIES = new ArrayList<>();
    static List<Skill> TEST_SKILLS = new ArrayList<>();
    static List<User> TEST_USERS = new ArrayList<>();
    static MockedStatic<CategoryPopulator> mockCategoryPopulator;
    static MockedStatic<SkillPopulator> mockSkillPopulator;
    static MockedStatic<UserPopulator> mockUserPopulator;


    @BeforeAll
    static void setup() {
        TEST_CATEGORIES.add(Mockito.mock(Category.class));
        mockCategoryPopulator = Mockito.mockStatic(CategoryPopulator.class);
        mockCategoryPopulator.when(() -> CategoryPopulator.populateCategories()).thenReturn(TEST_CATEGORIES);

        TEST_SKILLS.add(Mockito.mock(Skill.class));
        mockSkillPopulator = Mockito.mockStatic(SkillPopulator.class);
        mockSkillPopulator.when(() -> SkillPopulator.populateSkills(TEST_CATEGORIES)).thenReturn(TEST_SKILLS);

        TEST_USERS.add(Mockito.mock(User.class));
        mockUserPopulator = Mockito.mockStatic(UserPopulator.class);
        mockUserPopulator.when(() -> UserPopulator.populateUsers()).thenReturn(TEST_USERS);
    }

    @AfterAll
    static void teardown() {
        mockCategoryPopulator.close();
        mockSkillPopulator.close();
        mockUserPopulator.close();
    }

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(InMemoryDatabase.class, InMemoryDatabase.getInstance());
        assertInstanceOf(DataProvider.class, InMemoryDatabase.getInstance());
    }

    @Test
    @DisplayName("returns categories when getCategories called")
    void test02() {
        DataProvider dataProvider = InMemoryDatabase.getInstance();
        assertArrayEquals(TEST_CATEGORIES.toArray(), dataProvider.getCategories().toArray());
    }

    @Test
    @DisplayName("returns skills when getSkills called")
    void test03() {
        DataProvider dataProvider = InMemoryDatabase.getInstance();
        assertArrayEquals(TEST_SKILLS.toArray(), dataProvider.getSkills().toArray());
    }

    @Test
    @DisplayName("returns users when getUsers called")
    void test04() {
        DataProvider dataProvider = InMemoryDatabase.getInstance();
        assertArrayEquals(TEST_USERS.toArray(), dataProvider.getUsers().toArray());
    }


}
