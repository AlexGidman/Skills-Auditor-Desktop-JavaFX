package useCases;

import domain.Category;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import repositories.CategoryRepositoryImpl;
import repositories.interfaces.CategoryRepository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.when;

@DisplayName("GetAllCategories")
public class GetAllCategoriesTests {
    static CategoryRepository categoryRepository;
    static List<Category> categories;


    @BeforeAll
    static void setup() {
        Category TEST_CATEGORY_1 = Mockito.mock(Category.class);
        Category TEST_CATEGORY_2 = Mockito.mock(Category.class);
        categories = new ArrayList<>(Arrays.asList(TEST_CATEGORY_1, TEST_CATEGORY_2));
        categoryRepository = Mockito.mock(CategoryRepositoryImpl.class);
        when(categoryRepository.getAll()).thenReturn(categories);
    }


    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(GetAllCategories.class, new GetAllCategories(categoryRepository));
    }

    @Test
    @DisplayName("returns list of categories when execute called")
    void test02() {
        GetAllCategories getAllCategories = new GetAllCategories(categoryRepository);
        assertArrayEquals(categories.toArray(), (Category[]) getAllCategories.execute());
    }

}