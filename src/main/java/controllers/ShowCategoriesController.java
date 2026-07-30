package controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import useCases.CommandFactory;
import useCases.interfaces.Command;


public class ShowCategoriesController {
    @FXML
    ListView categoryList;

    public void initialize() throws Exception {
        Command getAllCategories = CommandFactory.getCommand("GetAllCategories");
        ObservableList items;
        items = FXCollections.observableArrayList((Object[]) getAllCategories.execute());
        categoryList.setItems(items);
        categoryList.getSelectionModel().select(0);
    }

}
