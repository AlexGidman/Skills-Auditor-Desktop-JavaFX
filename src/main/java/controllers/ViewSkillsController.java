package controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;

public class ViewSkillsController {
    @FXML
    ListView skillList;

    public void initialize() throws Exception {
        Command getAllSkills = CommandFactory.getCommand("GetAllSkills");
        ObservableList items = FXCollections.observableArrayList((Object[]) getAllSkills.execute());
        skillList.setItems(items);
        skillList.getSelectionModel().select(0);
    }

    public void handleEdit(ActionEvent actionEvent) throws IOException {
        Router.changeRouteToEdit(RouteNames.EDIT_SKILL, actionEvent,
                skillList.getSelectionModel().getSelectedItem());
    }


}
