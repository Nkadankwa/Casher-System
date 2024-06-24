package Beans;

import org.apache.commons.dbutils.DbUtils;
import org.apache.commons.dbutils.QueryRunner;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;

import static utils.DBHelper.connectDB;

/**
    * db_cashmachineinfo entity class
    * Fri Jul 05 10:24:36 CST 2024 null
    */ 


public class Db_cashmachineinfo{
	public static String Code;
	private int CashMachineInfo_ID;
	public static String CashMachineInfo_Code;
	private static String CashMachineInfo_Status;
	public void setCashMachineInfo_ID(int CashMachineInfo_ID){
		this.CashMachineInfo_ID=CashMachineInfo_ID;
	}
	public int getCashMachineInfo_ID(){
		return CashMachineInfo_ID;
	}
	public static void setCashMachineInfo_Code(String cashMachineInfo_Code){
		cashMachineInfo_Code=CashMachineInfo_Code;
	}
	public static String getCashMachineInfo_Code(){
		return CashMachineInfo_Code;
	}
	public static void setCashMachineInfo_Status(String cashMachineInfo_Status){
		CashMachineInfo_Status=cashMachineInfo_Status;
	}
	public String getCashMachineInfo_Status(){
		return CashMachineInfo_Status;
	}

	public Db_cashmachineinfo(int id,String code, String status,boolean insert) {
		Code=code;
		Connection conn = connectDB();
		QueryRunner runner = new QueryRunner();
		setCashMachineInfo_Code(Code);
		if (insert == true){
		String sql = "insert into db_cashmachineinfo(CashMachineInfo_ID,CashMachineInfo_Code,CashMachineInfo_Status)" +
				" values("+id+","+code+","+status+")";
		int num;
		try {
			num = runner.update(conn, sql);
			System.out.println("成功插入" + num + "条数据！");
		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("didn't execute SQL");
		}}
		DbUtils.closeQuietly(conn);
	}
}

