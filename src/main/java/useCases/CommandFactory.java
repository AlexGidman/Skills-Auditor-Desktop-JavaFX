package useCases;

import globals.Ioc_Container;
import useCases.interfaces.Command;

public class CommandFactory {

    public static Command getCommand(String commandType) {
        switch (commandType) {
            case "AddCategory":
                return new AddCategory(Ioc_Container.getCategoryRepository());
            case "AddDirectReport":
                return new AddDirectReport(Ioc_Container.getUserRepository());
            case "AddSkill":
                return new AddSkill(Ioc_Container.getSkillRepository());
            case "AddStaffSkill":
                return new AddStaffSkill(Ioc_Container.getUserRepository());
            case "AddUser":
                return new AddUser(Ioc_Container.getUserRepository());
            case "DeleteStaffSkill":
                return new DeleteStaffSkill(Ioc_Container.getUserRepository());
            case "EditSkill":
                return new EditSkill(Ioc_Container.getSkillRepository());
            case "EditStaffSkill":
                return new EditStaffSkill(Ioc_Container.getUserRepository());
            case "EditUser":
                return new EditUser(Ioc_Container.getUserRepository());
            case "GetAllCategories":
                return new GetAllCategories(Ioc_Container.getCategoryRepository());
            case "GetAllSkills":
                return new GetAllSkills(Ioc_Container.getSkillRepository());
            case "GetLoggedInUser":
                return new GetLoggedInUser();
            case "GetAllUserReports":
                return new GetAllUserReports(Ioc_Container.getUserRepository());
            case "GetUserStaffSkills":
                return new GetUserStaffSkills(Ioc_Container.getUserRepository());
            case "LoginUser":
                return new LoginUser(Ioc_Container.getUserRepository());
            case "LogOutUser":
                return new LogOutUser();
            default:
                return null;
        }
    }
}
