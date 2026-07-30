package useCases;

import domain.User;
import exceptions.UserDoesNotExistException;
import repositories.interfaces.UserRepository;
import useCases.interfaces.Command;

public class GetUserStaffSkills implements Command {
    private UserRepository userRepository;

    public GetUserStaffSkills(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Object execute(Object... args) throws UserDoesNotExistException {
        User user = (User) args[0];
        return getUserFromRepository(user).getStaffSkills();
    }

    private User getUserFromRepository(User user) throws UserDoesNotExistException {
        for (User u : userRepository.getAll()) {
            if (u.getId().equals(user.getId())) {
                return user;
            }
        }
        throw new UserDoesNotExistException("User does not exist");
    }
}

