package useCases;

import domain.Category;
import exceptions.EntryAlreadyExistsException;
import repositories.interfaces.CategoryRepository;
import useCases.interfaces.Command;
import useCases.utility.UUIDGenerator;

public class AddCategory implements Command {
    private final CategoryRepository categoryRepository;

    public AddCategory(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Object execute(Object... args) throws IllegalArgumentException,
            EntryAlreadyExistsException {
        String description = (String) args[0];
        Category category = new Category(UUIDGenerator.generate(), description);
        this.categoryRepository.add(category);
        return null;
    }

}
