package globals;

import domain.Category;
import domain.Skill;
import domain.User;
import globals.interfaces.DataProvider;

import java.util.List;

public class InMemoryDatabase implements DataProvider {
    private final static List<Category> categories = CategoryPopulator.populateCategories();
    private final static List<Skill> skills = SkillPopulator.populateSkills(categories);
    private final static List<User> users = UserPopulator.populateUsers();
    private static InMemoryDatabase instance;

    private InMemoryDatabase() {
    }

    public static InMemoryDatabase getInstance() {
        if (instance == null) {
            instance = new InMemoryDatabase();
        }
        return instance;
    }

    @Override
    public List<Category> getCategories() {
        return InMemoryDatabase.categories;
    }

    @Override
    public List<Skill> getSkills() {
        return InMemoryDatabase.skills;
    }

    @Override
    public List<User> getUsers() {
        return InMemoryDatabase.users;
    }
}


