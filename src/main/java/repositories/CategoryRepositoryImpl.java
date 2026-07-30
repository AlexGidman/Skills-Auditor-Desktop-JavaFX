package repositories;

import domain.Category;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import globals.interfaces.DataProvider;
import repositories.interfaces.CategoryRepository;

import java.util.List;

public class CategoryRepositoryImpl implements CategoryRepository {
    private final DataProvider IN_MEMORY_DATABASE;

    public CategoryRepositoryImpl(DataProvider dataProviderImpl) {
        Validator.isNull(dataProviderImpl, "Data provider must not be null");
        this.IN_MEMORY_DATABASE = dataProviderImpl;
    }

    @Override
    public List<Category> getAll() {
        return IN_MEMORY_DATABASE.getCategories();
    }

    @Override
    public void add(Category category) throws EntryAlreadyExistsException {
        Validator.isNull(category, "Category must not be null");
        checkIfAlreadyExists(category);
        getAll().add(category);
    }

    private void checkIfAlreadyExists(Category category) throws EntryAlreadyExistsException {
        if (getAll().contains(category)) {
            throw new EntryAlreadyExistsException("Category already exists");
        }
    }
}
