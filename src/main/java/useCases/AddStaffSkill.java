package useCases;

import domain.Skill;
import domain.SkillLevel;
import domain.StaffSkill;
import domain.User;
import exceptions.EntryAlreadyExistsException;
import exceptions.UserDoesNotExistException;
import repositories.interfaces.UserRepository;
import useCases.interfaces.Command;
import useCases.utility.UUIDGenerator;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public class AddStaffSkill implements Command {
    private final UserRepository userRepository;

    public AddStaffSkill(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Object execute(Object... args) throws EntryAlreadyExistsException,
            UserDoesNotExistException, IllegalArgumentException {
        Skill skill = (Skill) args[0];
        SkillLevel skillLevel = (SkillLevel) args[1];
        String notes = (String) args[2];
        Optional<LocalDate> expiryDate = (Optional<LocalDate>) args[3];
        UUID userId = (UUID) args[4];
        StaffSkill staffSkill = new StaffSkill(UUIDGenerator.generate(), skill, skillLevel, notes
                , expiryDate);
        User repoUser = getUserFromRepository(userId);
        repoUser.addStaffSkill(staffSkill);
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
