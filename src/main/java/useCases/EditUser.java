package useCases;

import domain.JobRole;
import domain.Password;
import domain.SystemRole;
import domain.User;
import exceptions.EntryAlreadyExistsException;
import repositories.interfaces.UserRepository;
import useCases.interfaces.Command;

import java.util.UUID;

public class EditUser implements Command {
    private final UserRepository userRepository;

    public EditUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Object execute(Object... args) throws IllegalArgumentException,
            EntryAlreadyExistsException {
        UUID id = (UUID) args[0];
        String firstName = (String) args[1];
        String lastName = (String) args[2];
        String email = (String) args[3];
        Password password = (Password) args[4];
        SystemRole systemRole = (SystemRole) args[5];
        JobRole jobRole = (JobRole) args[6];
        userRepository.edit(new User(id, firstName, lastName, email, password, systemRole,
                jobRole));
        return null;
    }
}
