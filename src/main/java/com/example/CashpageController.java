package com.example;

import BLL.CashPageBLL;
import Beans.Db_cashmachineinfo;
import Beans.Db_productinfo;
import Beans.Db_saledetailinfo;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.fxml.JavaFXBuilderFactory;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import javafx.util.Pair;


import java.io.*;
import java.net.URL;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import javafx.scene.control.cell.TextFieldTableCell;
import utils.Tools;

import static com.example.HelloApplication.astage;


public class CashpageController extends BaseController implements Initializable {
    @FXML
// Labels
    public Label productcode, salescode, salescode_lb, Name, Discount, Price, Change, date,
            Total, label_ProductInfo, label_cashername, label_cashercode, cashmachinecode
            , label_cashmachinestatus, Unit,productname,amountl,price1,dp;

    // Buttons
    @FXML
    public Button btn_logout, btn_add, btn_check, btn_print, btn_copy;

    // TextFields
    @FXML
    public TextField prodcode_txtfield, amount1, salescode_txtfield, Payment, usercode_Source, password_Source;

    // TableView and Columns
    @FXML
    private TableView<Db_productinfo> tableView;
    @FXML
    private TableColumn<Db_productinfo, String> columnProductCode, columnProductName, columnProductPrice, columnQuantity, columnTotal;

    // Other UI elements
    @FXML
    public AnchorPane ap_cash;
    @FXML
    public BorderPane brp;
    @FXML
    public Tab ProductMng, CashPage;
    @FXML
    public TabPane tpc;
    @FXML
    private ListView<String> listView1; // ListView to display items

    // ObservableLists and other fields
    @FXML
    private ObservableList<String> items; // ObservableList to manage ListView items
    private final ObservableList<Db_productinfo> tableItems = FXCollections.observableArrayList();
    private ObservableList<Object> currentBillProductInfos, productinfos;
    private Db_productinfo productinfo, currentProductInfo;

    // Primitive types and other objects
    private float amount, total, change, finalTotal;
    private int getQuantity;
    public Object label_currenttime;
    public boolean exist = true;
    public static String list;
    private static final DecimalFormat df = new DecimalFormat("#.00");

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        /*Tools.color(brp, "#81c483", "#a2d9a3", "#5b8a72", 10.0, 2.0, "radial");
        Tools.color(tableView, "#81c483", "#a2d9a3", "#5b8a72", 10.0, 2.0, "radial");
        Tools.color(tpc, "#81c483", "#a2d9a3", "#5b8a72", 10.0, 2.0, "radial");
*/

        initializeTableView();
        setTime(date);
        currentProductInfo = new Db_productinfo();
        currentBillProductInfos = FXCollections.observableArrayList();
        productinfos = FXCollections.observableArrayList();

        //get the casher information who just logined from the globalobject class.
        label_cashername.setText(GlobalObject.currentcasher.getCasher_Name());
        label_cashercode.setText(GlobalObject.currentcasher.getCasher_Code());

        setSalescode(salescode_lb);

        //get the machine information from the globalobject class.
        cashmachinecode.setText("Machine code: "+Db_cashmachineinfo.Code);
        label_cashmachinestatus.setText(GlobalObject.cashmachineinfo.getCashMachineInfo_Status());

        /*Tools.color(brp,"#232323", "#3c3c3c", "#4b4b4b", 5.0, 1.5, "linear");

        Tools.applyLabelStyle(tpc,tableView, prodcode_txtfield,Payment, amount1,label_ProductInfo);
        Tools.applyButtonStyle(btn_add, btn_check, btn_print, btn_copy, label_cashername, label_cashercode, cashmachinecode, label_cashmachinestatus,productcode, salescode, salescode_lb, Name, Discount, Price, Change, date,
                Total, salescode_txtfield,productname,amountl,price1,dp);
*/
        /*try
        {//download all productinfos from DB to local system.
            GlobalObject.productinfos= BLL.ProductInfoBLL.getAllProductInfos();
        }
        catch (ClassNotFoundException e)
        {
            e.printStackTrace();
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        //once the textfield lost its focus, then the system will search the product in the productinfos list.
        prodcode_txtfield.focusedProperty().addListener(new ChangeListener<Boolean>()
        {
            @Override
            public void changed(ObservableValue<? extends Boolean> observable, Boolean oldValue, Boolean newValue)
            {
                if(oldValue && !newValue)
                {
                    for(Db_productinfo p : GlobalObject.productinfos)
                    {
                        if(p.getProduct_Code().equals(prodcode_txtfield.getText()))
                        {
                            currentProductInfo = p;
                            Name.setText(p.getProduct_Name());
                            Unit.setText(p.getProduct_Unit());
                            Price.setText(String.valueOf(p.getProduct_NormalPrice()));
                        }
                    }
                }
            }
        });

*/
    }



    private void setSalescode(Label salescodeLb) {
        StringBuilder a =new StringBuilder();
        GlobalObject.Salescode=a;
        DateFormat currentTime = new SimpleDateFormat("yyyyMMdd");

        a.append(currentTime.format(new Date()));
        for (int i=0;i<6;i++){
            char lottery = (char) (Math.random() * 25+65);
            a.append(lottery);
        }
        for (int i=0;i<3;i++){
            char lottery = (char) (Math.random() * 10+48);
            a.append(lottery);
        }


        salescodeLb.setText("Sales Code: "+String.valueOf(a));
    }

    public void setTime(Label labelTime){
        DateFormat currentTime = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
        EventHandler<ActionEvent> eventHandler= e->{
            labelTime.setText(currentTime.format(new Date()));
        };
        Timeline animation = new Timeline(
                new KeyFrame(Duration.millis(500),eventHandler));
        animation.setCycleCount(Timeline.INDEFINITE);
        animation.play();
    }


    private void initializeTableView() {
        columnProductCode.setCellValueFactory(new PropertyValueFactory<>("productCode"));
        columnProductName.setCellValueFactory(new PropertyValueFactory<>("productName"));
        columnProductPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        columnQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        columnTotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        tableView.setItems(tableItems);

        Payment.textProperty().addListener((observable, oldValue, newValue) -> updateChange());

        Total.setText(formatFloat(total));
        Change.setText(formatFloat(change));
    }


    @FXML
    private void on_btn_logout_ButtonClick(ActionEvent actionEvent) {
        getApp().navigateToLogin();
    }



    @FXML
    private void on_btn_addToTable_ButtonClick(ActionEvent actionEvent) {
        String prodCode = prodcode_txtfield.getText();
        String amountText = amount1.getText();

        if (!prodCode.isEmpty() && !amountText.isEmpty()) {
            try {
                int quantity = Integer.parseInt(amountText);
                Db_productinfo.setProduct_Unit(String.valueOf(quantity));

                    if (productinfo != null) {
                        double price = productinfo.getProduct_NormalPrice();
                            tableItems.add(new ProductTableRow(
                                    productinfo.getProduct_Code(),
                                    productinfo.getProduct_Name(),
                                    formatFloat((float) price),
                                    String.valueOf(quantity),
                                    formatFloat((float) (price * quantity))
                            ));
                        this.finalTotal+= Float.parseFloat(formatFloat((float) (price * quantity)));

                        updateTotals(); // Update total amount and change
                    } else {
                        label_ProductInfo.setText("Product not found");
                    }

            } catch (NumberFormatException e) {
                label_ProductInfo.setText("Invalid quantity");
            } catch (Exception e) {
                e.printStackTrace();
                label_ProductInfo.setText("Error adding product");
            }
            prodcode_txtfield.clear();
            amount1.clear();
        }
    }




    public void btn_GetProductInfo_Clicked(ActionEvent e) throws IllegalAccessException, ClassNotFoundException, InstantiationException {

        String prodCode = prodcode_txtfield.getText();
        Pair<String, Db_productinfo> result = new CashPageBLL().GetProductInfoByCode(prodCode);

        productinfo = result.getValue();
        if (productinfo == null) {
            this.exist = false;
            label_ProductInfo.setText("Doesn't exist");
        } else {
            String returnMsg = result.getKey();
            this.exist = true;
            label_ProductInfo.setText(returnMsg + " " + productinfo.getProduct_Code() + " \n" + productinfo.getProduct_Name()
                    + " Price: " + formatFloat((float) productinfo.getProduct_NormalPrice()));
            Price.setText(formatFloat((float) productinfo.getProduct_NormalPrice()));
            Name.setText( productinfo.getProduct_Name());
            this.amount = (float) productinfo.getProduct_NormalPrice();
        }
    }

    private void updateTotals() {
        Total.setText(formatFloat(finalTotal));
        updateChange();
    }

    private void updateChange() {
        try {
            double paymentAmount = Double.parseDouble(Payment.getText());
            change = (float) paymentAmount - finalTotal;
            Change.setText(formatFloat(change));
        } catch (NumberFormatException e) {
            Change.setText("Invalid payment amount");
        }
    }



    private String formatFloat(float value) {
        return df.format(value);
    }
    public void resetTableView(){
        total=0.0F;
        finalTotal=0.0F;
        Payment.clear();
        updateTotals();
        change=0.0F;
        Change.setText(formatFloat(change));
        tableItems.clear();
    }


    @FXML
    private void on_btn_print_ButtonClick(ActionEvent actionEvent) {
        Date today = new Date();
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String title = "("+dateFormat.format(today) + ") -Bill.txt";
        File file = new File(title);
        String title1 = "("+dateFormat.format(today) + ") -IndividualBill.txt";
        File file1 = new File(title1);
        DateFormat timeFormat=new SimpleDateFormat("HH:mm:ss");
        String currentTime=timeFormat.format(today);


        try (PrintWriter output = new PrintWriter(new FileWriter(file, true))) {
            output.println("____________________________");
            output.println("Casher info: "+GlobalObject.currentcasher.getCasher_Name()+" \nCasher code: "+
                    GlobalObject.currentcasher.getCasher_Code()
                    +" \nMachine code: "+ Db_cashmachineinfo.Code+" \nCash Machine Status: "+
                    GlobalObject.cashmachineinfo.getCashMachineInfo_Status()+" \n Sales Code: "+GlobalObject.Salescode
                    );
            output.println("____________________________");
            output.println("Time: "+currentTime);
            output.println("____________________________");
            output.println("Items Purchased:");

            for (Db_productinfo item : tableItems) {
                output.println(item);
            }

            output.println("Total: " + formatFloat(finalTotal));
            output.println("Payment: " + Payment.getText());
            output.println("Change: " + formatFloat(change));
            output.println("____________________________");
            output.println();
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file", e);
        }

        try (PrintWriter output1 = new PrintWriter(new FileWriter(file1, false))) {
            output1.println("____________________________");
            output1.println("Casher info: "+GlobalObject.currentcasher.getCasher_Name()+" \nCasher code: "+
                    GlobalObject.currentcasher.getCasher_Code()
                    +" \nMachine code: "+ Db_cashmachineinfo.Code+" \nCash Machine Status: "+
                    GlobalObject.cashmachineinfo.getCashMachineInfo_Status()+" \n Sales Code: "+GlobalObject.Salescode);
            output1.println("____________________________");
            output1.println("Time: "+currentTime);
            output1.println("____________________________");
            output1.println("Items Purchased:");
            int a= Integer.parseInt(Db_productinfo.getProduct_Unit());
            for (Db_productinfo item : tableItems) {
                output1.println("Code: " + item.getProduct_Code() +
                        " | Name: " + item.getProduct_Name() +
                        " | Price: " + formatFloat((float) item.getProduct_NormalPrice()) +
                        " | Quantity: " + item.getProduct_Unit() + // Make sure `getQuantity()` is available in `Db_productinfo`
                        " | Total: " + formatFloat((float) (item.getProduct_NormalPrice() * a))); // Calculate total
            }

            output1.println("Total: " + formatFloat(finalTotal));
            output1.println("Payment: " + Payment.getText());
            output1.println("Change: " + formatFloat(change));
            output1.println("____________________________");
            output1.println();
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file", e);
        }
        resetTableView();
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
    @FXML
    private void to_product() {
        HelloApplication app = getApp();
        if (app != null) {
            app.navigateToProduct();
        } else {
            System.out.println("Application instance is not set.");
        }
    }



    public class ProductTableRow extends Db_productinfo {
        private final SimpleStringProperty productCode;
        private final SimpleStringProperty productName;
        private final SimpleStringProperty price;
        private final SimpleStringProperty quantity;
        private static SimpleStringProperty total = new SimpleStringProperty();

        public ProductTableRow(String productCode, String productName, String price, String quantity, String total) {
            this.productCode = new SimpleStringProperty(productCode);
            this.productName = new SimpleStringProperty(productName);
            this.price = new SimpleStringProperty(price);
            this.quantity = new SimpleStringProperty(quantity);
            this.total = new SimpleStringProperty(total);
        }

        public String getProductCode() { return productCode.get(); }
        public String getProductName() { return productName.get(); }
        public String getPrice() { return price.get(); }
        public String getQuantity() { return quantity.get(); }
        public static String getTotal() { return total.get(); }
    }

}

