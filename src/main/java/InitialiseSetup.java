import globals.InMemoryDatabase;
import globals.Ioc_Container;
import globals.interfaces.DataProvider;
import repositories.CategoryRepositoryImpl;
import repositories.SkillRepositoryImpl;
import repositories.UserRepositoryImpl;
import repositories.interfaces.CategoryRepository;
import repositories.interfaces.SkillRepository;
import repositories.interfaces.UserRepository;

public class InitialiseSetup {
    public InitialiseSetup() {
        DataProvider dataProvider = InMemoryDatabase.getInstance();
        CategoryRepository categoryRepository = new CategoryRepositoryImpl(dataProvider);
        SkillRepository skillRepository = new SkillRepositoryImpl(dataProvider);
        UserRepository userRepository = new UserRepositoryImpl(dataProvider);

        new Ioc_Container(categoryRepository, skillRepository, userRepository);
    }
}
