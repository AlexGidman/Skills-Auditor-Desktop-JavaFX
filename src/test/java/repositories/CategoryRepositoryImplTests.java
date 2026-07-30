package repositories;

import domain.Category;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import globals.interfaces.DataProvider;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.interfaces.CategoryRepository;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@DisplayName("CategoryRepositoryImpl")
public class CategoryRepositoryImplTests {
    static final DataProvider TEST_DATA_PROVIDER = Mockito.mock(DataProvider.class);
    static final List<Category> TEST_CATEGORIES = new ArrayList<>();
    static final Category MOCK_CATEGORY = Mockito.mock(Category.class);
    static MockedStatic<Validator> mockValidator;

    @BeforeAll
    static void setup() {
        mockValidator = Mockito.mockStatic(Validator.class);
        mockValidator.when(() -> Validator.isNull(eq(null), anyString())).thenThrow(new IllegalArgumentException());
        TEST_CATEGORIES.add(MOCK_CATEGORY);
        when(TEST_DATA_PROVIDER.getCategories()).thenReturn(TEST_CATEGORIES);
    }

    @AfterAll
    static void teardown() {
        mockValidator.close();
    }

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(CategoryRepositoryImpl.class, new CategoryRepositoryImpl(TEST_DATA_PROVIDER));
        assertInstanceOf(CategoryRepository.class, new CategoryRepositoryImpl(TEST_DATA_PROVIDER));
    }

    @Test
    @DisplayName("throws IllegalArgumentException if null data provider value passed to " +
            "constructor")
    void test02() {
        assertThrows(IllegalArgumentException.class, () -> new CategoryRepositoryImpl(null));
    }

    @Test
    @DisplayName("returns list of categories from DataProvider when getAll called")
    void test03() {
        CategoryRepository categoryRepository = new CategoryRepositoryImpl(TEST_DATA_PROVIDER);
        assertArrayEquals(TEST_CATEGORIES.toArray(), categoryRepository.getAll().toArray());
    }

    @Test
    @DisplayName("throws EntryAlreadyExistsException if add passed category that already exists " +
            "in DataProvider")
    void test04() {
        CategoryRepository categoryRepository = new CategoryRepositoryImpl(TEST_DATA_PROVIDER);
        assertThrows(EntryAlreadyExistsException.class, () -> categoryRepository.add(MOCK_CATEGORY));
    }

    @Test
    @DisplayName("adds category to DataProvider category list when passed valid category value")
    void test05() {
        Category ANOTHER_MOCK_CATEGORY = Mockito.mock(Category.class);
        CategoryRepository categoryRepository = new CategoryRepositoryImpl(TEST_DATA_PROVIDER);
        assertDoesNotThrow(() -> categoryRepository.add(ANOTHER_MOCK_CATEGORY));
        assertTrue(categoryRepository.getAll().contains(ANOTHER_MOCK_CATEGORY));
    }

    @Test
    @DisplayName("throws IllegalArgumentException if null category value passed to add")
    void test06() {
        CategoryRepository categoryRepository = new CategoryRepositoryImpl(TEST_DATA_PROVIDER);
        assertThrows(IllegalArgumentException.class, () -> categoryRepository.add(null));

    }
}
