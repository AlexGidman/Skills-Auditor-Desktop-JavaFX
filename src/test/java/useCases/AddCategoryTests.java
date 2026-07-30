package useCases;

import domain.Category;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import useCases.utility.UUIDGenerator;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import repositories.CategoryRepositoryImpl;
import repositories.interfaces.CategoryRepository;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@DisplayName("AddCategory")
public class AddCategoryTests {
    static CategoryRepository categoryRepository;
    static MockedStatic<UUIDGenerator> mockUUIDGenerator;
    static MockedStatic<Validator> mockValidator;
    static String INVALID_DESCRIPTION = null;
    static String VALID_DESCRIPTION = "VALID_DESCRIPTION";

    @BeforeAll
    static void setup() {
        categoryRepository = Mockito.mock(CategoryRepositoryImpl.class);
        mockUUIDGenerator = Mockito.mockStatic(UUIDGenerator.class);
        mockUUIDGenerator.when(() -> UUIDGenerator.generate())
                .thenReturn(UUID.fromString("0000-00-00-00-000000"));
        mockValidator = Mockito.mockStatic(Validator.class);
        mockValidator.when(() -> Validator.isNull(eq(null), anyString()))
                .thenThrow(new IllegalArgumentException());
    }

    @AfterAll
    static void teardown() {
        mockUUIDGenerator.close();
        mockValidator.close();
    }

    @Test
    @DisplayName("initialises correctly")
    void test01() {
        assertInstanceOf(AddCategory.class, new AddCategory(categoryRepository));
    }

    @Test
    @DisplayName("adds new category to categoryRepository when execute passed valid description value")
    void test02() throws EntryAlreadyExistsException {
        AddCategory addCategory = new AddCategory(categoryRepository);
        assertDoesNotThrow(() -> addCategory.execute(VALID_DESCRIPTION));

        Category categoryCreated = new Category(UUIDGenerator.generate(), VALID_DESCRIPTION);
        doNothing().when(categoryRepository).add(categoryCreated);
        verify(categoryRepository).add(categoryCreated);
    }

    @Test
    @DisplayName("throws EntryAlreadyExistsException when execute passed description of category " +
            "that already exists in categoryRepository")
    void test03() throws EntryAlreadyExistsException {
        EntryAlreadyExistsException EXCEPTION = Mockito.mock(EntryAlreadyExistsException.class);
        AddCategory addCategory = new AddCategory(categoryRepository);
        Category categoryCreated = new Category(UUIDGenerator.generate(), VALID_DESCRIPTION);
        doThrow(EXCEPTION).when(categoryRepository).add(categoryCreated);
        assertThrows(EntryAlreadyExistsException.class,
                () -> addCategory.execute(VALID_DESCRIPTION));
    }

    @Test
    @DisplayName("throws IllegalArgumentException when execute passed invalid description value")
    void test04() {
        AddCategory addCategory = new AddCategory(categoryRepository);
        assertThrows(IllegalArgumentException.class, () -> addCategory.execute(INVALID_DESCRIPTION));
    }

}