package useCases;

import domain.Category;
import repositories.interfaces.CategoryRepository;
import useCases.interfaces.Command;

import java.util.List;

public class GetAllCategories implements Command {
    private final CategoryRepository categoryRepository;

    public GetAllCategories(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Object execute(Object... args) {
        List<Category> categoryList = categoryRepository.getAll();
        return categoryList.toArray(new Category[categoryList.size()]);
    }
}
