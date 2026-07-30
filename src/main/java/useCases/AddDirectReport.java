package useCases;

import domain.User;
import exceptions.EntryAlreadyExistsException;
import exceptions.UserDoesNotExistException;
import repositories.interfaces.UserRepository;
import useCases.interfaces.Command;

import java.util.UUID;

public class AddDirectReport implements Command {
    private final UserRepository userRepository;

    public AddDirectReport(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Object[] execute(Object... args) throws EntryAlreadyExistsException,
            UserDoesNotExistException {
        UUID directReportId = (UUID) args[0];
        UUID userId = (UUID) args[1];
        User repoUser = getUserFromRepository(userId);
        User repoDirectReport = getUserFromRepository(directReportId);
        repoUser.addDirectReport(repoDirectReport);
        return null;
    }

    private User getUserFromRepository(UUID userId) throws UserDoesNotExistException {
        User repoUser = null;
        for (User u : userRepository.getAll()) {
            if (userId.equals(u.getId())) {
                return u;
            }
        }
        throw new UserDoesNotExistException("User does not exist - unable to add direct report");
    }
}
