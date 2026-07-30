package controllers;

import general.AlertMessage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import routers.RouteNames;
import routers.Router;
import useCases.CommandFactory;
import useCases.interfaces.Command;

import java.io.IOException;

public class HomeLoginController {
    @FXML
    private TextField userName;
    @FXML
    private PasswordField userPassword;


    public void handleLogin(ActionEvent actionEvent) throws IOException {
        String username = userName.getText();
        String password = userPassword.getText();
        try {
            Command loginUser = CommandFactory.getCommand("LoginUser");
            loginUser.execute(username, password);
            Router.changeRoute(RouteNames.HOMEPAGE, actionEvent);
        } catch (Exception e) {
            AlertMessage.showMessage(Alert.AlertType.ERROR, e.getMessage());
        }
    }
}
