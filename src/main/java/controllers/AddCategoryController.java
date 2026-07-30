package controllers;

import general.AlertMessage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;

public class AddCategoryController {
    @FXML
    private TextField categoryDescription;

    @FXML
    public void handleSubmitAddCategory(ActionEvent actionEvent) throws IOException {
        String description = categoryDescription.getText();
        try {
            Command addCategory = CommandFactory.getCommand("AddCategory");
            addCategory.execute(description);
            AlertMessage.showMessage(Alert.AlertType.INFORMATION,
                    String.format("Successfully added category: %s", description));
            clearForm();
            Router.changeRoute(RouteNames.ADD_SKILL, actionEvent);
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    private void clearForm() {
        categoryDescription.clear();
    }

    public void handleCancel(ActionEvent actionEvent) throws IOException {
        Router.changeRoute(RouteNames.ADD_SKILL, actionEvent);
    }
}
