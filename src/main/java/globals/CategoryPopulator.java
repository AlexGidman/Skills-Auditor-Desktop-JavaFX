package globals;

import domain.Category;
import useCases.utility.UUIDGenerator;

import java.util.ArrayList;
import java.util.List;

public class CategoryPopulator {
    public static List<Category> populateCategories() {
        List<Category> categories = new ArrayList<>();
        categories.add(new Category(UUIDGenerator.generate(), "Office365"));
        categories.add(new Category(UUIDGenerator.generate(), "Programming"));
        categories.add(new Category(UUIDGenerator.generate(), "Testing Tools"));
        categories.add(new Category(UUIDGenerator.generate(), "Version Control"));
        return categories;
    }
}
