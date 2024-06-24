package utils;

import org.apache.commons.dbutils.DbUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;

public class DBHelper
{
    public static void insertApplication(String sql) {

        Connection conn = connectDB();

        QueryRunner runner = new QueryRunner();

        int num;
        try {
            num = runner.update(conn, sql);
            System.out.println("成功插入" + num + "条数据！");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        DbUtils.closeQuietly(conn);
    }

    @SuppressWarnings("unchecked")
    public static <E> ArrayList<E> selectData(String tableName, E en)
            throws InstantiationException, IllegalAccessException, ClassNotFoundException
    {
        String className = en.getClass().getName();
        ArrayList<E> resultSet = new ArrayList<E>();

        Connection conn = connectDB();

        QueryRunner runner = new QueryRunner();
        String sql = "select * from "+tableName;
        ArrayList<E> classList;
        try {
            classList = (ArrayList<E>) runner.query(conn, sql, new BeanListHandler(Class.forName(className)));
            for (E bean : classList)
            {
                resultSet.add(bean);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        DbUtils.closeQuietly(conn);
        return resultSet;
    }





    public static Connection connectDB() {
        //if the version of your mysql is 8.0,use the follow code.
        String driverClassName = "com.mysql.cj.jdbc.Driver";

        //if the version of your mysql is 5.0, use the follow code.
        //String driverClassName = "com.mysql.jdbc.Driver";

        //the url is the connection string of mysql.
        //  String url = "jdbc:mysql://42.159.10.89:3306/sms_v1?characterEncoding=utf8&useSSL=false&serverTimezone=UTC&rewriteBatchedStatements=true";
        String url = "jdbc:mysql://localhost:3306/billingsystem?characterEncoding=utf8&allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC&rewriteBatchedStatements=true";
        String userName = "root";
        String password = "12345";
        Connection conn = null;
        try {
            Class.forName(driverClassName).newInstance();
            conn = DriverManager.getConnection(url, userName, password);
            System.out.println("connect successfully");//display connect successfully
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}

