package useCases;

import domain.User;
import exceptions.InvalidPasswordException;
import exceptions.UserDoesNotExistException;
import globals.State;
import repositories.interfaces.UserRepository;
import useCases.interfaces.Command;

import java.util.Optional;

public class LoginUser implements Command {
    private final UserRepository userRepository;

    public LoginUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Object execute(Object... args) throws UserDoesNotExistException,
            InvalidPasswordException {
        String username = (String) args[0];
        String password = (String) args[1];
        User user = getUserByUserName(username);
        validatePassword(user, password);
        State.setCurrentUser(Optional.of(user));
        return null;
    }

    private User getUserByUserName(String username) throws UserDoesNotExistException {
        for (User user : userRepository.getAll()) {
            if (user.getEmail().equals(username)) {
                return user;
            }
        }
        throw new UserDoesNotExistException(String.format("%s does not exist", username));
    }

    private void validatePassword(User user, String password) throws InvalidPasswordException {
        if (!user.getPassword().checkPasswordMatches(password)) {
            throw new InvalidPasswordException("Incorrect password");
        }
    }
}
