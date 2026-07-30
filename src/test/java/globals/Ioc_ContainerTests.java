package globals;

import domain.utility.Validator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.interfaces.CategoryRepository;
import repositories.interfaces.SkillRepository;
import repositories.interfaces.UserRepository;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;

public class Ioc_ContainerTests {
    static CategoryRepository TEST_CATEGORY_REPO = Mockito.mock(CategoryRepository.class);
    static SkillRepository TEST_SKILLS_REPO = Mockito.mock(SkillRepository.class);
    static UserRepository TEST_USERS_REPO = Mockito.mock(UserRepository.class);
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
        assertInstanceOf(Ioc_Container.class, new Ioc_Container(TEST_CATEGORY_REPO,
                TEST_SKILLS_REPO, TEST_USERS_REPO));
    }

    @Test
    @DisplayName("returns categoryRepository when getCategoryRepository called")
    void test02() {
        new Ioc_Container(TEST_CATEGORY_REPO,
                TEST_SKILLS_REPO, TEST_USERS_REPO);
        assertEquals(TEST_CATEGORY_REPO, Ioc_Container.getCategoryRepository());
    }

    @Test
    @DisplayName("returns skillRepository when getSkillRepository called")
    void test03() {
        new Ioc_Container(TEST_CATEGORY_REPO,
                TEST_SKILLS_REPO, TEST_USERS_REPO);
        assertEquals(TEST_SKILLS_REPO, Ioc_Container.getSkillRepository());
    }

    @Test
    @DisplayName("returns userRepository when getUserRepository called")
    void test04() {
        new Ioc_Container(TEST_CATEGORY_REPO,
                TEST_SKILLS_REPO, TEST_USERS_REPO);
        assertEquals(TEST_USERS_REPO, Ioc_Container.getUserRepository());
    }

    @Test
    @DisplayName("throws IllegalArgumentException when null categoryRepository value passed to " +
            "constructor")
    void test05() {
        assertThrows(IllegalArgumentException.class, () -> new Ioc_Container(null,
                TEST_SKILLS_REPO, TEST_USERS_REPO));
    }

    @Test
    @DisplayName("throws IllegalArgumentException when null skillRepository value passed to " +
            "constructor")
    void test06() {
        assertThrows(IllegalArgumentException.class, () -> new Ioc_Container(TEST_CATEGORY_REPO,
                null, TEST_USERS_REPO));
    }


    @Test
    @DisplayName("throws IllegalArgumentException when null userRepository value passed to " +
            "constructor")
    void test07() {
        assertThrows(IllegalArgumentException.class, () -> new Ioc_Container(TEST_CATEGORY_REPO,
                TEST_SKILLS_REPO, null));
    }
}
