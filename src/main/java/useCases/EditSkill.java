package useCases;

import domain.Category;
import domain.Skill;
import exceptions.EntryAlreadyExistsException;
import repositories.interfaces.SkillRepository;
import useCases.interfaces.Command;

import java.util.UUID;

public class EditSkill implements Command {
    private final SkillRepository skillRepository;

    public EditSkill(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Override
    public Object execute(Object... args) throws IllegalArgumentException,
            EntryAlreadyExistsException {
        UUID id = (UUID) args[0];
        String description = (String) args[1];
        Category category = (Category) args[2];
        skillRepository.edit(new Skill(id, description, category));
        return null;
    }
}
