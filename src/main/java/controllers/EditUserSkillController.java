package controllers;

import controllers.interfaces.DomainObjectToEdit;
import domain.SkillLevel;
import domain.StaffSkill;
import domain.SystemRole;
import domain.User;
import exceptions.SkillDoesNotExistException;
import general.AlertMessage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

public class EditUserSkillController implements DomainObjectToEdit {
    private StaffSkill selectedSkill;
    @FXML
    private ChoiceBox<SkillLevel> skillLevelChoiceBox;
    @FXML
    private TextField skillNotes;
    @FXML
    private Text skill, skillExpiryDate;

    public void initialize() {
        ObservableList<SkillLevel> items = FXCollections.observableArrayList(SkillLevel.values());
        skillLevelChoiceBox.setItems(items);
    }

    @Override
    public void passItemToEdit(Object staffSkillToEdit) {
        this.selectedSkill = (StaffSkill) staffSkillToEdit;
        this.skill.setText(this.selectedSkill.getSkill().toString());
        this.skillLevelChoiceBox.setValue(this.selectedSkill.getLevel());
        this.skillNotes.setText(this.selectedSkill.getNotes());
        Optional<LocalDate> expiryDate = this.selectedSkill.getExpiryDate();
        if (expiryDate.isPresent()) {
            this.skillExpiryDate.setText(expiryDate.get().toString());
        } else {
            this.skillExpiryDate.setText("-");
        }
    }

    @FXML
    private void handleSaveChanges(ActionEvent actionEvent) throws IOException {
        UUID skillId = this.selectedSkill.getId();
        String skillNotes = this.skillNotes.getText();
        SkillLevel skillLevel = this.skillLevelChoiceBox.getSelectionModel().getSelectedItem();
        try {
            Command editStaffSkill = CommandFactory.getCommand("EditStaffSkill");
            editStaffSkill.execute(skillId, skillNotes, skillLevel);
            AlertMessage.showMessage(Alert.AlertType.INFORMATION, "Successfully edited skill");
        } catch (SkillDoesNotExistException e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
            handleCancel(actionEvent);
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void handleCancel(ActionEvent actionEvent) throws IOException {
        try {
            Command getLoggedInUser = CommandFactory.getCommand("GetLoggedInUser");
            if (((User) getLoggedInUser.execute()).getSystemRole() == SystemRole.STAFF_USER) {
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
