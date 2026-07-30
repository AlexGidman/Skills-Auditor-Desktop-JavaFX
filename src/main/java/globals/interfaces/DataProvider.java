package globals.interfaces;

import domain.Category;
import domain.Skill;
import domain.User;

import java.util.List;

public interface DataProvider {
    List<Category> getCategories();

    List<Skill> getSkills();

    List<User> getUsers();
}


