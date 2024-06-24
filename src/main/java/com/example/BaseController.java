package com.example;

import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

public class BaseController implements Initializable {
    protected HelloApplication application;

    public void initialize(URL location, ResourceBundle resources) {
        // Initialization code here
    }

    public void setApp(HelloApplication application) {
        this.application = application;
    }

    public HelloApplication getApp() {
        return application;
    }
}