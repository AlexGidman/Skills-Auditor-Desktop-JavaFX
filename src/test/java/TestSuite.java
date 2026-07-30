import domain.*;
import exceptions.ExceptionTests;
import globals.*;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import repositories.CategoryRepositoryImplTests;
import repositories.SkillRepositoryImplTests;
import repositories.UserRepositoryImplTests;
import useCases.*;

@Suite
@SelectClasses({
        CategoryTests.class,
        FullNameTests.class,
        PasswordTests.class,
        PBKDF2Tests.class,
        SkillTests.class,
        StaffSkillTests.class,
        UserTests.class,
        ValidatorTests.class,
        ExceptionTests.class,
        CategoryPopulatorTests.class,
        InMemoryDatabaseTests.class,
        SkillPopulatorTests.class,
        UserPopulatorTests.class,
        Ioc_ContainerTests.class,
        StateTests.class,
        CategoryRepositoryImplTests.class,
        SkillRepositoryImplTests.class,
        UserRepositoryImplTests.class,
        AddCategoryTests.class,
        AddDirectReportTests.class,
        AddSkillTests.class,
        AddStaffSkillTests.class,
        AddUserTests.class,
        DeleteStaffSkillTests.class,
        EditSkillTests.class,
        EditStaffSkillTests.class,
        EditUserTests.class,
        GetAllCategoriesTests.class,
        GetAllSkillsTests.class,
        GetLoggedInUserTests.class,
        LogInUserTests.class,
        LogOutUserTests.class,
        UUIDGeneratorTests.class,
})
public class TestSuite {
}
