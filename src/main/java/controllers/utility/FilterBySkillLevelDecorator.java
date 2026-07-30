package controllers.utility;

import controllers.interfaces.FilterableUserCollection;
import domain.SkillLevel;
import domain.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FilterBySkillLevelDecorator extends FilterDecorator implements FilterableUserCollection {
    private SkillLevel skillLevel;

    public FilterBySkillLevelDecorator(SkillLevel skillLevel) {
        this.skillLevel = skillLevel;
    }

    @Override
    public User[] getItems() {
        ArrayList<User> list = new ArrayList<User>(List.of(super.getItems()));
        applyFilter(list, (User u) -> Arrays.stream(u.getStaffSkills()).anyMatch(skill ->
                skillLevel == skill.getLevel()));
        return list.toArray(new User[list.size()]);
    }

}
