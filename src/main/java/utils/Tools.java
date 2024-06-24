package utils;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.util.Duration;

import java.io.FileNotFoundException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.Scanner;

public class Tools {
    public String CasherName;
    public int CasherID;
    private PasswordField CasherPwd;
public static int salesCounter=0;
    public static void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void casher(String name, int id, PasswordField pwd) {
    name = this.CasherName;
    id = this.CasherID;
    pwd=this.CasherPwd;
    }
    public void cashmachineinfo(String name, int machineID,String machineCode){}
    public void productinfo(String name, int id){}
    public void saleinfo(String name, int id){
        salesCounter++;
    }


    public void saledetailinfo(String name, int id) throws Exception{

        java.io.File file = new java.io.File("Bill.txt");

        try {
            java.io.PrintWriter output = new java.io.PrintWriter(file);
            output.print(CasherID+ " "+CasherName);


            output.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        Scanner input = new Scanner(file);
        while (input.hasNext()) {
            String CashersName = input.next();
            String CashersID = input.next();
            if (!Objects.equals(name, CashersName) && !Objects.equals(id, CashersID)) {
                System.out.println(
                        CashersName + " " + CashersID);
            }
            else
                System.out.println("Different Casher detected");
        }
        input.close();

    }
    public static void setTime(Label labelTime)
    {
        DateFormat currentTime = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        EventHandler<ActionEvent> eventHandler= e->{
            labelTime.setText(currentTime.format(new Date()));
        };
        Timeline animation = new Timeline(
                new KeyFrame(Duration.millis(1000),eventHandler));
        animation.setCycleCount(Timeline.INDEFINITE);
        animation.play();
    }

    public static void color(Region container, String bgColor, String bgColor2, String borderColor,
                             double borderRadius, double borderWidth, String style) {
        Background background = null;

        switch (style.toLowerCase()) {
            case "solid":
                // Solid Background
                background = new Background(new BackgroundFill(Color.web(bgColor), new CornerRadii(borderRadius), null));
                break;

            case "radial":
                // Radial Gradient Background
                RadialGradient radialGradient = new RadialGradient(0, 0, 0.5, 0.5, 0.5, true,
                        javafx.scene.paint.CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web(bgColor)),
                        new Stop(1, Color.web(bgColor2)));
                background = new Background(new BackgroundFill(radialGradient, new CornerRadii(borderRadius), null));
                break;

            case "linear":
                // Linear Gradient Background
                LinearGradient linearGradient = new LinearGradient(
                        0, 0, 1, 1, true, javafx.scene.paint.CycleMethod.NO_CYCLE,
                        new Stop(0, Color.web(bgColor)), new Stop(1, Color.web(bgColor2))
                );
                background = new Background(new BackgroundFill(linearGradient, new CornerRadii(borderRadius), null));
                break;

            case "image":
                // Background Image
                BackgroundImage bgImage = new BackgroundImage(
                        new Image("/com/example/images/Yase.png"),
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundRepeat.NO_REPEAT,
                        BackgroundPosition.CENTER,
                        new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, false)
                );
                background = new Background(bgImage);
                break;

            default:
                throw new IllegalArgumentException("Invalid style: " + style);
        }

        // Set the background
        container.setBackground(background);

        // Set the border
        BorderStroke borderStroke = new BorderStroke(
                Color.web(borderColor),
                BorderStrokeStyle.SOLID,
                new CornerRadii(borderRadius),
                new BorderWidths(borderWidth),
                null
        );
        Border border = new Border(borderStroke);

        container.setBorder(border);
    }
    public static void applyCommonStyle(javafx.scene.control.Control... controls) {
        for (javafx.scene.control.Control control : controls) {
            if (control != null) {
                control.getStyleClass().add("linear-gradient-background");
            } else {
                System.err.println("Warning: Control is null");
            }
        }
    }
    public static void applyLabelStyle(javafx.scene.control.Control... controls) {
        for (javafx.scene.control.Control control : controls) {
            if (control != null) {
                control.getStyleClass().add("radial-gradient-background");
            } else {
                System.err.println("Warning: Control is null");
            }
        }
    }
    public static void applyButtonStyle(javafx.scene.control.Control... controls) {
        for (javafx.scene.control.Control control : controls) {
            if (control != null) {
                control.getStyleClass().add("button");
            } else {
                System.err.println("Warning: Control is null");
            }
        }
    }






    }





