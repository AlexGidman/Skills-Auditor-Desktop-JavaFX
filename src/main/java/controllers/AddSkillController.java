package controllers;

import domain.Category;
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

public class AddSkillController {
    @FXML
    private ChoiceBox<Category> categoryList;
    @FXML
    private TextField skillDescription;

    public void initialize() throws Exception {
        Command getAllCategories = CommandFactory.getCommand("GetAllCategories");
        ObservableList items =
                FXCollections.observableArrayList((Object[]) getAllCategories.execute());
        categoryList.setItems(items);
        categoryList.getSelectionModel().select(0);
    }

    @FXML
    public void handleSubmitAddSkill() {
        String description = this.skillDescription.getText();
        Object category = this.categoryList.getSelectionModel().getSelectedItem();
        try {
            Command addSkill = CommandFactory.getCommand("AddSkill");
            addSkill.execute(description, category);
            AlertMessage.showMessage(Alert.AlertType.INFORMATION,
                    String.format("Successfully added skill: %s", description));
            clearForm();
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
        this.skillDescription.requestFocus();
    }

    private void clearForm() {
        this.skillDescription.clear();
    }

    public void handleSubmitAddNewCategory(ActionEvent actionEvent) throws IOException {
        Router.changeRoute(RouteNames.ADD_CATEGORY, actionEvent);
    }
}
