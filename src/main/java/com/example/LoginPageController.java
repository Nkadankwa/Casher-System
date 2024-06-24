package com.example;

import BLL.*;
import Beans.Db_casher;
import Beans.Db_cashmachineinfo;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import utils.Tools;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import static utils.Tools.applyCommonStyle;

public class LoginPageController extends BaseController {
    @FXML
    public ImageView jetImage;
    @FXML
    public Button btn_ok;
    @FXML
    public Button btn_cancel;
    @FXML
    public PasswordField password_Source;
    @FXML
    public TextField usercode_Source;
    @FXML
    public Label usercode;
    @FXML
    public Label password;
    @FXML
    public Button btn_copy;
    public Button btn_login;
    public BorderPane brp;
    public GridPane grp;
    public GridPane grp1;
    public GridPane grp2;
    @FXML
    private AnchorPane bp_anch;
    public static String usercode1;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        File jetImageFile = new File(getClass().getResource("/com/example/images/Yase.png").getFile());
        Image jet = new Image(jetImageFile.toURI().toString());
        jetImage.setImage(jet);

        // Apply the CSS style classes programmatically if needed
        /*Tools.color(grp,"#232323", "#3c3c3c", "#4b4b4b", 5.0, 1.5, "linear");
        Tools.color(grp1,"#232323", "#3c3c3c", "#4b4b4b", 5.0, 1.5, "linear");
        Tools.color(grp2,"#232323", "#3c3c3c", "#4b4b4b", 5.0, 1.5, "linear");

        Tools.color(brp,"#232323", "#3c3c3c", "#4b4b4b", 5.0, 1.5, "linear");
        Tools.applyCommonStyle( password_Source, usercode_Source, password, usercode);
        Tools.applyButtonStyle(btn_login,btn_copy,btn_ok, btn_cancel);*/
    }



    public void on_btn_copy_ButtonClick(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        FileChooser.ExtensionFilter extFilter1 = new FileChooser.ExtensionFilter("png files (*.png)", "*.png");
        FileChooser.ExtensionFilter extFilter2 = new FileChooser.ExtensionFilter("jpg files (*.jpg)", "*.jpg");
        fileChooser.getExtensionFilters().addAll(extFilter1, extFilter2);
        File file = fileChooser.showOpenDialog((Stage) bp_anch.getScene().getWindow());
        if (file != null) {
            Image image = new Image(file.toURI().toString());
            jetImage.setImage(image);
        }
    }

    public void on_btn_cancel_ButtonClick1(ActionEvent actionEvent) {
        System.exit(0);
    }

    public void on_btn_login_ButtonClick1(ActionEvent actionEvent) throws Exception {
        usercode1 = usercode_Source.getText();
        String password = password_Source.getText();
        Db_casher casher = new Db_casher();
        casher.setCasher_Code(usercode1);
        casher.setCasher_PWD(password);

        LoginBLL loginBLL = new LoginBLL();
        Db_casher loginCasher = loginBLL.Login(casher);

        if (loginCasher != null) {
            Db_cashmachineinfo.setCashMachineInfo_Status("Online");
            GlobalObject.currentcasher = (Db_casher) loginCasher.clone();
            GlobalObject.currentcasher.setCasher_Status(1);
            CashPageBLL.updateCasherOnlineStatus(GlobalObject.currentcasher);

            if (getApp() != null) {
                getApp().navigateToCashPage();
            } else {
                System.err.println("Application instance is null! Ensure setApp() was called.");
            }
        } else {
            System.out.println("Login error: Invalid credentials");
        }
    }


}