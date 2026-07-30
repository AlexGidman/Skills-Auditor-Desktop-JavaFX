package useCases;

import domain.Category;
import domain.Skill;
import exceptions.EntryAlreadyExistsException;
import repositories.interfaces.SkillRepository;
import useCases.interfaces.Command;
import useCases.utility.UUIDGenerator;

public class AddSkill implements Command {
    private final SkillRepository skillRepository;

    public AddSkill(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Override
    public Object execute(Object... args) throws IllegalArgumentException,
            EntryAlreadyExistsException {
        String description = (String) args[0];
        Category category = (Category) args[1];
        Skill skill = new Skill(UUIDGenerator.generate(), description, category);
        skillRepository.add(skill);
        return null;
    }
}