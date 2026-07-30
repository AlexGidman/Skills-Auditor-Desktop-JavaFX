package globals;

import domain.Category;
import domain.Skill;
import useCases.utility.UUIDGenerator;

import java.util.ArrayList;
import java.util.List;

public class SkillPopulator {

    public static List<Skill> populateSkills(List<Category> categories) {
        List<Skill> skills = new ArrayList<>();
        skills.add(new Skill(UUIDGenerator.generate(), "Word", categories.get(0)));
        skills.add(new Skill(UUIDGenerator.generate(), "Java", categories.get(1)));
        skills.add(new Skill(UUIDGenerator.generate(), "JUnit", categories.get(2)));
        skills.add(new Skill(UUIDGenerator.generate(), "Git", categories.get(3)));
        return skills;
    }
}
