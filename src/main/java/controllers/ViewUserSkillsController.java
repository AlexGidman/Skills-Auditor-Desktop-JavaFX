package controllers;

import domain.StaffSkill;
import domain.User;
import general.AlertMessage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.text.Text;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

public class ViewUserSkillsController {
    private User user;
    @FXML
    private ListView userSkillsList;
    @FXML
    private Text userSkillLevel, skillNotes, skillExpiryDate;

    public void initialize() {
        try {
            Command getLoggedInUser = CommandFactory.getCommand("GetLoggedInUser");
            this.user = (User) getLoggedInUser.execute();
            Command getUserStaffSkills = CommandFactory.getCommand("GetUserStaffSkills");
            ObservableList items =
                    FXCollections.observableArrayList((Object[]) getUserStaffSkills.execute(this.user));
            userSkillsList.setItems(items);
            userSkillsList.getSelectionModel().select(0);
            updateFieldValues();
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void handleSubmitDeleteSkill(ActionEvent actionEvent) {
        if (noUserSkills()) {
            return;
        }
        Object staffSkill = userSkillsList.getSelectionModel().getSelectedItem();
        try {
            Command deleteStaffSkill = CommandFactory.getCommand("DeleteStaffSkill");
            deleteStaffSkill.execute(staffSkill, this.user);
            AlertMessage.showMessage(Alert.AlertType.INFORMATION, String.format("%s successfully " +
                    "deleted", staffSkill));
            initialize();
            clearFields();
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void handleSubmitEditSkill(ActionEvent actionEvent) throws IOException {
        if (noUserSkills()) {
            return;
        }
        Object selectedSkill = this.userSkillsList.getSelectionModel().getSelectedItem();
        Router.changeRouteToEdit(RouteNames.EDIT_USER_SKILL, actionEvent,
                selectedSkill);
    }

    @FXML
    private void handleSubmitAddSkill(ActionEvent actionEvent) throws IOException {
        Router.changeRouteToEdit(RouteNames.ADD_USER_SKILL, actionEvent, this.user);
    }

    @FXML
    private void updateFieldValues() {
        if (noUserSkills()) {
            return;
        }
        StaffSkill currentSkill = (StaffSkill) userSkillsList.getSelectionModel().getSelectedItem();
        userSkillLevel.setText(currentSkill.getLevel().toString());
        skillNotes.setText(currentSkill.getNotes());
        Optional<LocalDate> expiryDate = currentSkill.getExpiryDate();
        if (expiryDate.isPresent()) {
            skillExpiryDate.setText(expiryDate.get().toString());
        } else {
            skillExpiryDate.setText("-");
        }
    }

    private boolean noUserSkills() {
        return userSkillsList.getItems().isEmpty();
    }

    private void clearFields() {
        this.skillNotes.setText("");
        this.userSkillLevel.setText("");
        this.skillExpiryDate.setText("");
    }
}
