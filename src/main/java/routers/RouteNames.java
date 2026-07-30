package routers;

import globals.Constants;

public enum RouteNames {
    LOGIN("login.fxml"),
    HOMEPAGE("homepage.fxml"),
    ADD_CATEGORY("add_category.fxml"),
    VIEW_STAFF("view_staff.fxml"),
    ADD_STAFF("add_staff.fxml"),
    VIEW_SKILLS("view_skills.fxml"),
    EDIT_SKILL("edit_skill.fxml"),
    ADD_SKILL("add_skill.fxml"),
    VIEW_USER_SKILLS("view_user_skills.fxml"),
    EDIT_USER_SKILL("edit_user_skill.fxml"),
    ADD_USER_SKILL("add_user_skill.fxml"),
    EDIT_USER_DETAILS("edit_user_details.fxml");

    public final String location;

    RouteNames(String filePath) {
        this.location = String.format("%s%s", Constants.VIEW_PATH, filePath);
    }
}
