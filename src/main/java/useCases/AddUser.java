package useCases;

import domain.JobRole;
import domain.Password;
import domain.SystemRole;
import domain.User;
import exceptions.EntryAlreadyExistsException;
import repositories.interfaces.UserRepository;
import useCases.interfaces.Command;

import java.security.NoSuchAlgorithmException;
import java.util.UUID;

public class AddUser implements Command {

    private final UserRepository userRepository;

    public AddUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Object execute(Object... args) throws IllegalArgumentException,
            NoSuchAlgorithmException,
            EntryAlreadyExistsException {
        UUID id = (UUID) args[0];
        String firstName = (String) args[1];
        String lastName = (String) args[2];
        String email = (String) args[3];
        String password = (String) args[4];
        SystemRole systemRole = (SystemRole) args[5];
        JobRole jobRole = (JobRole) args[6];
        Password passwordObj = new Password(password);
        userRepository.add(new User(id, firstName, lastName, email, passwordObj, systemRole, jobRole));
        return null;
    }
}
