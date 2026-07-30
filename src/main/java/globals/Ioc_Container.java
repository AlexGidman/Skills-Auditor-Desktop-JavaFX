package globals;

import domain.utility.Validator;
import repositories.interfaces.CategoryRepository;
import repositories.interfaces.SkillRepository;
import repositories.interfaces.UserRepository;

public class Ioc_Container {
    private static CategoryRepository categoryRepository;
    private static SkillRepository skillRepository;
    private static UserRepository userRepository;

    public Ioc_Container(CategoryRepository categoryRepository, SkillRepository skillRepository,
                         UserRepository userRepository) throws IllegalArgumentException {
        Validator.isNull(categoryRepository, "Category repository cannot be null");
        Validator.isNull(skillRepository, "Skill repository cannot be null");
        Validator.isNull(userRepository, "User repository cannot be null");
        Ioc_Container.categoryRepository = categoryRepository;
        Ioc_Container.skillRepository = skillRepository;
        Ioc_Container.userRepository = userRepository;
    }

    public static final CategoryRepository getCategoryRepository() {
        return Ioc_Container.categoryRepository;
    }

    public static final SkillRepository getSkillRepository() {
        return Ioc_Container.skillRepository;
    }

    public static final UserRepository getUserRepository() {
        return Ioc_Container.userRepository;
    }
}