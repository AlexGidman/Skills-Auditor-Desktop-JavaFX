import general.ScreenHelp;
import globals.Constants;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import routers.RouteNames;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        new InitialiseSetup();

        try {
            FXMLLoader loader =
                    new FXMLLoader(this.getClass().getResource(RouteNames.LOGIN.location));

            Parent root = loader.load();
            root.getStylesheets().add(getClass().getResource(Constants.CSS_FILE).toExternalForm());
            stage.setResizable(false);
            stage.setTitle("Student Module Example");
            stage.initStyle(StageStyle.UNDECORATED);

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

            ScreenHelp.centreScreen(stage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
