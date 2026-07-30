package repositories.interfaces;

import domain.User;

public interface UserRepository extends GetAllDomainObjects<User>,
        AddDomainObject<User>, EditDomainObject<User> {
}
