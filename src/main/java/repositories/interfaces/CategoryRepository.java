package repositories.interfaces;

import domain.Category;

public interface CategoryRepository extends GetAllDomainObjects<Category>,
        AddDomainObject<Category> {
}
