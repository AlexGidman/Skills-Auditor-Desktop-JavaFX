package controllers;

import domain.JobRole;
import domain.SystemRole;
import domain.User;
import general.AlertMessage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;
import useCases.utility.UUIDGenerator;

import java.io.IOException;
import java.util.UUID;

public class AddStaffController {
    private User loggedInUser;

    @FXML
    private TextField firstName, lastName, username;
    @FXML
    private PasswordField password;
    @FXML
    private ChoiceBox jobRoleList;
    @FXML
    private ChoiceBox systemRoleList;

    public void initialize() throws IOException {
        initialiseListFromArray(JobRole.values(), jobRoleList);
        try {
            Command getLoggedInUser = CommandFactory.getCommand("GetLoggedInUser");
            this.loggedInUser = (User) getLoggedInUser.execute();
            SystemRole[] permittedSystemRoles = loggedInUser.getSystemRole().getPermittedRoleAssignment();
            initialiseListFromArray(permittedSystemRoles, systemRoleList);
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
            Router.changeRoute(RouteNames.LOGIN, new ActionEvent());
        }

    }

    @FXML
    private void handleAddUser(ActionEvent actionEvent) throws IOException {
        UUID id = UUIDGenerator.generate();
        String firstName = this.firstName.getText();
        String lastName = this.lastName.getText();
        String email = this.username.getText();
        String password = this.password.getText();
        Object jobRole = this.jobRoleList.getValue();
        Object systemRole = this.systemRoleList.getValue();
        try {
            Command addUser = CommandFactory.getCommand("AddUser");
            addUser.execute(id, firstName, lastName, email, password, systemRole,
                    jobRole);
            Command addDirectReport = CommandFactory.getCommand("AddDirectReport");
            addDirectReport.execute(id, this.loggedInUser.getId());
            clearForm();
            AlertMessage.showMessage(Alert.AlertType.INFORMATION, "User created successfully");
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void clearForm() {
        this.firstName.setText("");
        this.lastName.setText("");
        this.username.setText("");
        this.password.setText("");
        this.jobRoleList.getSelectionModel().select(0);
        this.systemRoleList.getSelectionModel().select(0);
    }

    private <T> void initialiseListFromArray(T[] itemArray, ChoiceBox<T> list) {
        ObservableList<T> items =
                FXCollections.observableArrayList(itemArray);
        list.setItems(items);
        list.getSelectionModel().select(0);
    }

}