package controllers;

import controllers.interfaces.DomainObjectToEdit;
import domain.Skill;
import domain.SkillLevel;
import domain.SystemRole;
import domain.User;
import exceptions.UserDoesNotExistException;
import general.AlertMessage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;

public class AddUserSkillController implements DomainObjectToEdit {
    private User user;

    @FXML
    private ChoiceBox<Skill> skillChoiceBox;
    @FXML
    private ChoiceBox skillLevelChoiceBox;
    @FXML
    private TextField skillNotes;
    @FXML
    private DatePicker expiryDate;

    public void initialize() throws Exception {
        Command getAllSkills = CommandFactory.getCommand("GetAllSkills");
        ObservableList skillItems = FXCollections.observableArrayList((Object[]) getAllSkills.execute());
        skillChoiceBox.setItems(skillItems);
        ObservableList skillLevelItems = FXCollections.observableArrayList(SkillLevel.values());
        skillLevelChoiceBox.setItems(skillLevelItems);
        skillChoiceBox.getSelectionModel().select(0);
        skillLevelChoiceBox.getSelectionModel().select(0);
    }

    @Override
    public void passItemToEdit(Object userToAddSkillTo) {
        this.user = (User) userToAddSkillTo;
    }

    @FXML
    private void handleSubmitAddUserSkill(ActionEvent actionEvent) throws IOException {
        Object skill = this.skillChoiceBox.getValue();
        Object skillLevel = this.skillLevelChoiceBox.getValue();
        String notes = this.skillNotes.getText();
        Optional<LocalDate> expiryDate = Optional.ofNullable(this.expiryDate.getValue());
        try {
            Command addStaffSkill = CommandFactory.getCommand("AddStaffSkill");
            addStaffSkill.execute(skill, skillLevel, notes, expiryDate, this.user.getId());
            AlertMessage.showMessage(Alert.AlertType.INFORMATION, "Successfully added skill");
            clearForm();
        } catch (UserDoesNotExistException e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
            Router.changeRoute(RouteNames.LOGIN, actionEvent);
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void clearForm() {
        this.skillChoiceBox.getSelectionModel().select(0);
        this.skillLevelChoiceBox.getSelectionModel().select(0);
        this.skillNotes.clear();
        this.expiryDate.getEditor().clear();
        this.expiryDate.setValue(null);
    }

    @FXML
    private void handleCancel(ActionEvent actionEvent) throws IOException {
        try {
            Command getLoggedInUser = CommandFactory.getCommand("GetLoggedInUser");
            User loggedInUser = (User) getLoggedInUser.execute();
            if (loggedInUser.getSystemRole() == SystemRole.STAFF_USER) {
                Router.changeRoute(RouteNames.VIEW_USER_SKILLS, actionEvent);
            } else {
                Router.changeRoute(RouteNames.VIEW_STAFF, actionEvent);
            }
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
            Router.changeRoute(RouteNames.LOGIN, actionEvent);
        }
    }
}
