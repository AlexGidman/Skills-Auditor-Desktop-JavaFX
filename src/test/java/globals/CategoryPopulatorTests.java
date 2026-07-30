package globals;

import domain.Category;
import useCases.utility.UUIDGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

@DisplayName("CategoryPopulator")
public class CategoryPopulatorTests {

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(CategoryPopulator.class, new CategoryPopulator());
    }

    @Test
    @DisplayName("returns list of 4 categories when populateCategories called")
    void test02() {
        try (MockedConstruction<Category> mockCategory = Mockito.mockConstruction(Category.class)) {
            try (MockedStatic<UUIDGenerator> mockUUIDGenerator = Mockito.mockStatic(UUIDGenerator.class)) {
                mockUUIDGenerator.when(() -> UUIDGenerator.generate()).thenReturn(UUID.fromString("0000-00-00-00-000000"));
                assertEquals(4, CategoryPopulator.populateCategories().size());
            }
        }
    }

    @Test
    @DisplayName("returns categories with correct descriptions when populateCategories called")
    void test03() {
        try (MockedStatic<UUIDGenerator> mockUUIDGenerator = Mockito.mockStatic(UUIDGenerator.class)) {
            mockUUIDGenerator.when(() -> UUIDGenerator.generate()).thenReturn(UUID.fromString("0000-00-00-00-000000"));
            List<Category> categoryList = CategoryPopulator.populateCategories();
            assertEquals("Office365", categoryList.get(0).getDescription());
            assertEquals("Programming", categoryList.get(1).getDescription());
            assertEquals("Testing Tools", categoryList.get(2).getDescription());
            assertEquals("Version Control", categoryList.get(3).getDescription());
        }
    }
}
