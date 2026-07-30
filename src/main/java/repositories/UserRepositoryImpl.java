package repositories;

import domain.FullName;
import domain.User;
import domain.utility.Validator;
import exceptions.EntryAlreadyExistsException;
import globals.interfaces.DataProvider;
import repositories.interfaces.UserRepository;

import java.util.List;

public class UserRepositoryImpl implements UserRepository {
    private final DataProvider IN_MEMORY_DATABASE;

    public UserRepositoryImpl(DataProvider dataProviderImpl) {
        Validator.isNull(dataProviderImpl, "Data provider must not be null");
        this.IN_MEMORY_DATABASE = dataProviderImpl;
    }

    @Override
    public void add(User userToBeAdded) throws EntryAlreadyExistsException {
        Validator.isNull(userToBeAdded, "User must not be null");
        checkIfAlreadyExists(userToBeAdded);
        getAll().add(userToBeAdded);
    }

    @Override
    public void edit(User userToBeEdited) throws EntryAlreadyExistsException {
        Validator.isNull(userToBeEdited, "User must not be null");
        for (User u : getAll()) {
            if (u.getId().equals(userToBeEdited.getId())) {
                if (hasDifferentEmail(userToBeEdited, u)) {
                    checkIfAlreadyExists(userToBeEdited);
                }
                u.setFullName(new FullName(userToBeEdited.getFirstName(), userToBeEdited.getLastName()));
                u.setEmail(userToBeEdited.getEmail());
                u.setPassword(userToBeEdited.getPassword());
                u.setJobRole(userToBeEdited.getJobRole());
                u.setSystemRole(userToBeEdited.getSystemRole());
            }
        }
    }

    @Override
    public List<User> getAll() {
        return IN_MEMORY_DATABASE.getUsers();
    }

    private void checkIfAlreadyExists(User user) throws EntryAlreadyExistsException {
        if (getAll().contains(user)) {
            throw new EntryAlreadyExistsException("User already exists");
        }
    }

    private boolean hasDifferentEmail(User user1, User user2) {
        return !user1.getEmail().equals(user2.getEmail());
    }
}

