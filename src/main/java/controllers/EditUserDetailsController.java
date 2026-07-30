package controllers;

import controllers.interfaces.DomainObjectToEdit;
import domain.JobRole;
import domain.Password;
import domain.SystemRole;
import domain.User;
import general.AlertMessage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;

public class EditUserDetailsController implements DomainObjectToEdit {
    private User selectedUser;
    @FXML
    private Button cancel;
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
            SystemRole loggedInUserRole = ((User) getLoggedInUser.execute()).getSystemRole();

            initialiseListFromArray(loggedInUserRole.getPermittedRoleAssignment(),
                    systemRoleList);
            if (loggedInUserRole != SystemRole.STAFF_USER) {
                showCancelButton();
            }
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
            Router.changeRoute(RouteNames.LOGIN, new ActionEvent());
        }

    }

    @Override
    public void passItemToEdit(Object userToEdit) {
        this.selectedUser = (User) userToEdit;
        this.firstName.setText(this.selectedUser.getFirstName());
        this.lastName.setText(this.selectedUser.getLastName());
        this.username.setText(this.selectedUser.getEmail());
        this.jobRoleList.getSelectionModel().select(this.selectedUser.getJobRole());
        this.systemRoleList.getSelectionModel().select(this.selectedUser.getSystemRole());

    }

    public void handleSubmitSaveChanges(ActionEvent actionEvent) {
        String firstName = this.firstName.getText();
        String lastName = this.lastName.getText();
        String email = this.username.getText();
        Object jobRole = this.jobRoleList.getSelectionModel().getSelectedItem();
        Object systemRole = this.systemRoleList.getSelectionModel().getSelectedItem();
        try {
            Command editUser = CommandFactory.getCommand("EditUser");
            Password password = determinePassword();
            editUser.execute(selectedUser.getId(), firstName, lastName, email, password,
                    systemRole, jobRole);
            AlertMessage.showMessage(Alert.AlertType.INFORMATION, "User details updated " +
                    "successfully");
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
    }


    private Password determinePassword() throws IllegalArgumentException {
        String passwordText = this.password.getText();
        if (passwordText == "") {
            return selectedUser.getPassword();
        } else {
            return new Password(passwordText);
        }
    }

    public void handleCancel(ActionEvent actionEvent) throws IOException {
        Router.changeRoute(RouteNames.VIEW_STAFF, actionEvent);
    }

    private <T> void initialiseListFromArray(T[] itemArray, ChoiceBox<T> list) {
        ObservableList<T> items =
                FXCollections.observableArrayList(itemArray);
        list.setItems(items);
        list.getSelectionModel().select(0);
    }

    private void showCancelButton() {
        cancel.setManaged(true);
        cancel.setVisible(true);
    }
}
