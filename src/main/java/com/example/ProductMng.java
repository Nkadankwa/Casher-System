package com.example;

import Beans.Db_productinfo;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import utils.Tools;

import java.net.URL;
import java.text.DecimalFormat;
import java.util.ResourceBundle;

public class ProductMng extends BaseController implements Initializable {

    public BorderPane brp;
    public TabPane trp;
    @FXML
    private TableView<Db_productinfo> tableView;
    @FXML
    private TableColumn<Db_productinfo, String> columnProductCode;
    @FXML
    private TableColumn<Db_productinfo, String> columnProductName;
    @FXML
    private TableColumn<Db_productinfo, Double> columnProductPrice;
    @FXML
    private TableColumn<Db_productinfo, Double> columnAmount;
    @FXML
    private TableColumn<Db_productinfo, Double> columnTotal;

    private ObservableList<Db_productinfo> currentBillProductInfos;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        currentBillProductInfos = FXCollections.observableArrayList();
        initializeProductTable();
        loadProductData();
        Tools.color(brp,"#232323", "#3c3c3c", "#4b4b4b", 5.0, 1.5, "linear");

        Tools.applyCommonStyle(trp,tableView);

    }


    private void initializeProductTable() {
        columnProductCode.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getProduct_Code()));
        columnProductName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getProduct_Name()));
        columnProductPrice.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getProduct_NormalPrice()).asObject());
        columnAmount.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getProduct_Amount()).asObject());
        columnTotal.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getProduct_Amount() * cellData.getValue().getProduct_NormalPrice()).asObject());

        tableView.setItems(currentBillProductInfos);
    }

    private void loadProductData() {
        try {
            GlobalObject.productinfos = BLL.ProductInfoBLL.getAllProductInfos();
            currentBillProductInfos.clear();
            currentBillProductInfos.addAll(GlobalObject.productinfos);
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void to_product() {
        HelloApplication app = getApp();
        if (app != null) {
            app.navigateToProduct();
        } else {
            System.out.println("Application instance is not set.");
        }
    }

    @FXML
    private void to_cashpage() {
        HelloApplication app = getApp();
        if (app != null) {
            app.navigateToCashPage();
        } else {
            System.out.println("Application instance is not set.");
        }
    }
}