package controllers;

import domain.SystemRole;
import domain.User;
import general.AlertMessage;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;
import java.util.Arrays;

public class NavBarController {
    private final Command getLoggedInUser = CommandFactory.getCommand("GetLoggedInUser");
    @FXML
    private Label loggedInUserLabel;

    @FXML
    private VBox navBar;

    @FXML
    private Hyperlink homeLink, myDetailsLink, mySkillsLink, viewEditStaffLink, addStaffLink,
            viewEditSkillsLink, addSkillLink;

    @FXML
    public void initialize() throws Exception {
        setUserDataForLinks();
        try {
            User loggedInUser = (User) getLoggedInUser.execute();
            loggedInUserLabel.setText(loggedInUser.getEmail());
            loadUserNavbar(loggedInUser.getSystemRole());
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
            handleLogout(new ActionEvent());
        }
    }

    @FXML
    private void handleQuit(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    private void handleMyDetails(ActionEvent actionEvent) throws IOException {
        RouteNames route = (RouteNames) ((Hyperlink) actionEvent.getSource()).getUserData();
        try {
            Router.changeRouteToEdit(route, actionEvent, getLoggedInUser.execute());
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, "No user is currently logged in!");
            Router.changeRoute(RouteNames.LOGIN, actionEvent);
        }
    }

    @FXML
    private void handleRoute(ActionEvent actionEvent) throws IOException {
        RouteNames route = (RouteNames) ((Hyperlink) actionEvent.getSource()).getUserData();
        Router.changeRoute(route, actionEvent);
    }

    @FXML
    void handleLogout(ActionEvent actionEvent) throws Exception {
        Command logOutUser = CommandFactory.getCommand("LogOutUser");
        logOutUser.execute();
        Router.changeRoute(RouteNames.LOGIN, actionEvent);
    }

    private void loadUserNavbar(SystemRole systemRole) {
        for (Node link : navBar.getChildren()) {
            if (Arrays.stream(systemRole.navRoutes).anyMatch(route -> route == (RouteNames) link.getUserData())) {
                link.setVisible(true);
                link.setManaged(true);
            }
        }
    }

    private void setUserDataForLinks() {
        homeLink.setUserData(RouteNames.HOMEPAGE);
        myDetailsLink.setUserData(RouteNames.EDIT_USER_DETAILS);
        mySkillsLink.setUserData(RouteNames.VIEW_USER_SKILLS);
        viewEditStaffLink.setUserData(RouteNames.VIEW_STAFF);
        addStaffLink.setUserData(RouteNames.ADD_STAFF);
        viewEditSkillsLink.setUserData(RouteNames.VIEW_SKILLS);
        addSkillLink.setUserData(RouteNames.ADD_SKILL);
    }
}
