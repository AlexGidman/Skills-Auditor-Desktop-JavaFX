package controllers;

import controllers.interfaces.DomainObjectToEdit;
import domain.Skill;
import general.AlertMessage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;

public class EditSkillController implements DomainObjectToEdit {
    private Skill selectedSkill;
    @FXML
    private TextField skillDescription;
    @FXML
    private ChoiceBox categoryList;

    public void initialize() throws Exception {
        Command getAllCategories = CommandFactory.getCommand("GetAllCategories");
        ObservableList items;
        items = FXCollections.observableArrayList((Object[]) getAllCategories.execute());
        categoryList.setItems(items);
    }

    @Override
    public void passItemToEdit(Object skillToEdit) {
        this.selectedSkill = (Skill) skillToEdit;
        this.skillDescription.setText(this.selectedSkill.getDescription());
        this.categoryList.getSelectionModel().select(this.selectedSkill.getCategory());
    }

    public void handleSubmitEditSkill(ActionEvent actionEvent) throws IOException {
        String description = this.skillDescription.getText();
        Object category = this.categoryList.getSelectionModel().getSelectedItem();
        try {
            Command editSkill = CommandFactory.getCommand("EditSkill");
            editSkill.execute(selectedSkill.getId(), description, category);
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.INFORMATION, e.getMessage());
        }
        Router.changeRoute(RouteNames.VIEW_SKILLS, actionEvent);
    }

    public void handleBack(ActionEvent actionEvent) throws IOException {
        Router.changeRoute(RouteNames.VIEW_SKILLS, actionEvent);
    }
}
