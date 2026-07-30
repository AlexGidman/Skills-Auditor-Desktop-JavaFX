package useCases;

import domain.Skill;
import repositories.interfaces.SkillRepository;
import useCases.interfaces.Command;

import java.util.List;

public class GetAllSkills implements Command {
    private final SkillRepository skillRepository;

    public GetAllSkills(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Override
    public Object execute(Object... args) {
        List<Skill> skillList = skillRepository.getAll();
        return skillList.toArray(new Skill[skillList.size()]);
    }

}
