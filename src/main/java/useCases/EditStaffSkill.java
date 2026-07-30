package useCases;

import domain.SkillLevel;
import domain.StaffSkill;
import domain.User;
import exceptions.SkillDoesNotExistException;
import repositories.interfaces.UserRepository;
import useCases.interfaces.Command;

import java.util.UUID;

public class EditStaffSkill implements Command {
    private UserRepository userRepository;

    public EditStaffSkill(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Object execute(Object... args) throws SkillDoesNotExistException,
            IllegalArgumentException {
        UUID skillId = (UUID) args[0];
        String skillNotes = (String) args[1];
        SkillLevel skillLevel = (SkillLevel) args[2];
        StaffSkill staffSkillToBeEdited = getStaffSkillFromUser(skillId);
        staffSkillToBeEdited.setNotes(skillNotes);
        staffSkillToBeEdited.setLevel(skillLevel);
        return null;
    }

    private StaffSkill getStaffSkillFromUser(UUID skillId) throws SkillDoesNotExistException {
        for (User user : userRepository.getAll()) {
            for (StaffSkill s : user.getStaffSkills()) {
                if (s.getId().equals(skillId)) {
                    return s;
                }
            }
        }
        throw new SkillDoesNotExistException("Staff skill does not exist");
    }
}
