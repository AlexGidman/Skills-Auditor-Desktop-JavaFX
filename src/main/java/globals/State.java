package globals;

import domain.User;
import domain.utility.Validator;
import exceptions.NoUserLoggedInException;

import java.util.Optional;

public class State {
    private static Optional<User> currentUser;

    public static User getCurrentUser() throws NoUserLoggedInException {
        if (currentUser == null || !currentUser.isPresent()) {
            throw new NoUserLoggedInException("No user currently logged in!");
        }
        return currentUser.get();
    }

    public static void setCurrentUser(Optional<User> user) throws IllegalArgumentException {
        Validator.isNull(user, "State user cannot be null");
        currentUser = user;
    }
}
