package com.example;

import Beans.Db_casher;
import Beans.Db_cashmachineinfo;
import Beans.Db_productinfo;
import javafx.fxml.Initializable;
import org.apache.commons.dbutils.DbUtils;
import org.apache.commons.dbutils.QueryRunner;
import utils.DBHelper;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;

import static utils.DBHelper.connectDB;

public class GlobalObject
{
    public static Db_casher currentcasher;
    public static Db_cashmachineinfo cashmachineinfo;
    public static ArrayList<Db_productinfo> productinfos = new ArrayList<>();
    public static String code;
    public static StringBuilder Salescode;


    /*public String a;
    public static String sql;
    public void setDb_cashmachineinfo(String a){

        Db_cashmachineinfo.setCashMachineInfo_Code(code);
       cashmachineinfo = (Db_cashmachineinfo) getDb_cashmachineinfo(code);
        a=this.a;
        DBHelper.insertApplication(a);

    }
    public void initialize(URL url, ResourceBundle resourceBundle) {
        GlobalObject.code="1001";
        GlobalObject.sql="insert into Db_cashmachineinfo values(1,'1001','1')";
        setDb_cashmachineinfo(sql);
    }
    public Object getDb_cashmachineinfo(String a){
        return Db_cashmachineinfo.getCashMachineInfo_Code();
    }
    */










}
