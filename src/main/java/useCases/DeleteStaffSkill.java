package useCases;

import domain.StaffSkill;
import domain.User;
import domain.utility.Validator;
import exceptions.UserDoesNotExistException;
import repositories.interfaces.UserRepository;
import useCases.interfaces.Command;

public class DeleteStaffSkill implements Command {
    private final UserRepository userRepository;

    public DeleteStaffSkill(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Object execute(Object... args) throws UserDoesNotExistException,
            IllegalArgumentException {
        StaffSkill staffSkill = (StaffSkill) args[0];
        User user = (User) args[1];
        Validator.isNull(staffSkill, "Staff skill must not be null");
        Validator.isNull(user, "User must not be null");
        User repoUser = getUserFromRepository(user);
        repoUser.removeStaffSkill(staffSkill);
        return null;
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
