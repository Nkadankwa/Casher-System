package com.example;

import Beans.Db_cashmachineinfo;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

public class HelloApplication extends Application {
    public static Stage astage;
    public static HelloApplication application;

    @Override
    public void start(Stage stage) throws IOException {
        application = this;
        astage = stage;
        navigateToLogin();  // Load the login page when the application starts
    }

    public static void main(String[] args) {
        launch(args);
    }

    public Initializable replaceSceneContent(String fxml) throws Exception {
        FXMLLoader loader = new FXMLLoader();
        try (InputStream in = HelloApplication.class.getResourceAsStream(fxml)) {
            if (in == null) {
                throw new IOException("Resource not found: " + fxml);
            }
            loader.setBuilderFactory(new JavaFXBuilderFactory());
            loader.setLocation(HelloApplication.class.getResource(fxml));
            Pane page = loader.load(in);

            Scene scene = new Scene(page, 870, 550);
            astage.setScene(scene);
            astage.sizeToScene();
            astage.show();  // Ensure the stage is shown

            Initializable controller = loader.getController();
            if (controller instanceof BaseController) {
                ((BaseController) controller).setApp(this);  // Set the application instance in the controller
            }

            return controller;
        }
    }

    public void navigateToPage(String fxml, String title) {
        try {
            BaseController controller = (BaseController) replaceSceneContent(fxml);
            astage.setTitle(title);
        } catch (IOException ex) {
            Logger.getLogger(HelloApplication.class.getName()).log(Level.SEVERE, "Failed to load page: " + fxml, ex);
        } catch (Exception ex) {
            Logger.getLogger(HelloApplication.class.getName()).log(Level.SEVERE, "An error occurred while navigating to the page: " + fxml, ex);
        }
    }

    public void navigateToCashPage() {
        GlobalObject.cashmachineinfo = new Db_cashmachineinfo(2, "1002", "1", false);
        navigateToPage("Cashpage_class.fxml", "Cash Page");
    }

    public void navigateToLogin() {
        navigateToPage("hello-view2.fxml", "Login Page");
    }

    public void navigateToProduct() {
        navigateToPage("ProductMng.fxml", "Product Management Page");
    }
}