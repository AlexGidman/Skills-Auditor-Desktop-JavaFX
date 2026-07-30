package controllers.utility;

import controllers.interfaces.FilterableUserCollection;
import domain.Skill;
import domain.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FilterBySkillDecorator extends FilterDecorator implements FilterableUserCollection {
    private Skill skill;

    public FilterBySkillDecorator(Skill skill) {
        this.skill = skill;
    }

    @Override
    public User[] getItems() {
        ArrayList<User> list = new ArrayList<User>(List.of(super.getItems()));
        applyFilter(list, (User u) -> Arrays.stream(u.getStaffSkills()).anyMatch(skill ->
                this.skill == skill.getSkill()));
        return list.toArray(new User[list.size()]);
    }

}
