package utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class GenEntityMySql
{
    private String packageOutPath="Beans"; // Specify the path of the package where the entity will be generated
    private String authorName; // Author name
    private String tablename; // Table name
    private String databasename; // Database name
    private List<String> tablenames; // Get all entity classes in the corresponding database (the entity classes need to be distinguished from other table names)
    private List<String> colnames; // Column name collection
    private List<String> colTypes; // Column type collection
    private boolean f_util = false; // Whether to import the package java.util.*
    private boolean f_sql = false; // Whether to import the package java.sql.*

    /* Constructor */
    public GenEntityMySql()
    {
        // Use properties to read the configuration file
//        Properties prop = new Properties();
//        try {
//            InputStream genentity = getClass().getResourceAsStream(
//                    "/genentity.properties");
//            prop.load(genentity);
//
//            if (genentity != null) {
//                genentity.close();
//            }
//        } catch (Exception e) {
//            System.out.println("file " + "catalogPath.properties"
//                    + " not found!\n" + e);
//        }
//
//        this.databasename = prop.getProperty("databasename").toString();
//       // this.tablename = prop.getProperty("tablename").toString();
//        this.packageOutPath = prop.getProperty("packageOutPath").toString();
//        this.authorName = prop.getProperty("authorName").toString();
    }

    // Create multiple entity classes: give me only one table name list and connection, return an entity class.
    private void genEntity(List<String> tablenames, Connection conn) {
        // Use loop to generate files
        for (String tablename : tablenames) {
            this.genEntity(tablename, conn);
        }
    }

    // Create a single entity class: give me only one table name and connection, return an entity class.
    private void genEntity(String tablename, Connection conn) {
        String sql = "select * from " + tablename;
        PreparedStatement pstmt = null;
        ResultSetMetaData rsmd = null;
        try {
            pstmt = DBUtils.getPStmt(conn, sql);
            rsmd = pstmt.getMetaData(); // Store the table name, column name, and other data
            int size = rsmd.getColumnCount(); // Get the number of columns
            colnames = new ArrayList<String>();
            colTypes = new ArrayList<String>();

            for (int i = 0; i < size; i++) {
                colnames.add(rsmd.getColumnName(i + 1)); // The index in the metadata starts at 1
                colTypes.add(rsmd.getColumnTypeName(i + 1));

                if (colTypes.get(i).equalsIgnoreCase("datetime")) {
                    f_util = true;
                }
                if (colTypes.get(i).equalsIgnoreCase("image")
                        || colTypes.get(i).equalsIgnoreCase("text")) {
                    f_sql = true;
                }
            }
            System.out.println(colnames);
            System.out.println(colTypes);
        } catch (SQLException e1) {
            e1.printStackTrace();
        } finally {
            DBUtils.close(pstmt);
        }
        // Generate the code in memory
        String content = parse(tablename);

        // Write to the file
        try {
            File directory = new File("");
            String outputPath = directory.getAbsolutePath() + "\\src\\main\\java\\"
                    + this.packageOutPath.replace(".", "\\") + "\\";
            System.out.println("Output path:" + outputPath);
            // Check if the path exists, create it if it doesn't
            File path = new File(outputPath);
            if (!path.exists() && !path.isDirectory()) {
                path.mkdir();
                System.out.println(path.exists());
            }
            // Create the file
            outputPath += initcap(tablename) + ".java";
            File file = new File(outputPath);
            if (!file.exists()) {
                file.createNewFile();
            }
            // Write to the disk
            FileWriter fw = new FileWriter(file);
            PrintWriter pw = new PrintWriter(fw);
            pw.println(content);
            pw.flush();
            pw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void getAllEntityTable(Connection conn, List<String> tablenames) {
        ResultSet rs = null;
        try {
            DatabaseMetaData dmd = (DatabaseMetaData) conn.getMetaData();
            /*
             * TABLE_CAT String => Table category (can be null)
             * TABLE_SCHEM String => Table schema (can be null)
             * TABLE_NAME String => Table name
             * TABLE_TYPE String => Table type
             */
            rs = dmd.getTables(conn.getCatalog(), "root", null, new String[]{"TABLE"});
            while (rs.next()) {
                tablenames.add(rs.getString("TABLE_NAME"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private String parse(String tablename) {
        StringBuffer sb = new StringBuffer();

        // Determine whether to import the utility package
        if (f_util) {
            sb.append("import java.util.Date;\r\n");
        }
        if (f_sql) {
            sb.append("import java.sql.*;\r\n");
        }
        sb.append("package " + this.packageOutPath + ";\r\n");
        sb.append("\r\n");
        // Comment section
        sb.append("   /**\r\n");
        sb.append("    * " + tablename + " entity class\r\n");
        sb.append("    * " + new Date() + " " + this.authorName + "\r\n");
        sb.append("    */ \r\n");
        // Entity section
        sb.append("\r\n\r\npublic class " + initcap(tablename) + "{\r\n");
        processAllAttrs(sb); // Attributes
        processAllMethod(sb); // Get and set methods
        sb.append("}\r\n");

        return sb.toString();
    }

    private void processAllAttrs(StringBuffer sb) {
        for (int i = 0; i < colnames.size(); i++) {
            sb.append("\tprivate " + sqlType2JavaType(colTypes.get(i)) + " "
                    + colnames.get(i) + ";\r\n");
        }
    }

    private void processAllMethod(StringBuffer sb) {
        for (int i = 0; i < colnames.size(); i++) {
            sb.append("\tpublic void set" + initcap(colnames.get(i)) + "("
                    + sqlType2JavaType(colTypes.get(i)) + " " + colnames.get(i)
                    + "){\r\n");
            sb.append("\t\tthis." + colnames.get(i) + "=" + colnames.get(i)
                    + ";\r\n");
            sb.append("\t}\r\n");

            sb.append("\tpublic " + sqlType2JavaType(colTypes.get(i)) + " get"
                    + initcap(colnames.get(i)) + "(){\r\n");
            sb.append("\t\treturn " + colnames.get(i) + ";\r\n");
            sb.append("\t}\r\n");
        }
    }

    private String initcap(String str) {
        char[] ch = str.toCharArray();
        if (ch[0] >= 'a' && ch[0] <= 'z') {
            ch[0] = (char) (ch[0] - 32);
        }

        return new String(ch);
    }

    private String sqlType2JavaType(String sqlType) {
        if (sqlType.equalsIgnoreCase("bit")) {
            return "boolean";
        } else if (sqlType.equalsIgnoreCase("tinyint")) {
            return "byte";
        } else if (sqlType.equalsIgnoreCase("smallint")) {
            return "short";
        } else if (sqlType.equalsIgnoreCase("int")) {
            return "int";
        } else if (sqlType.equalsIgnoreCase("bigint")) {
            return "long";
        } else if (sqlType.equalsIgnoreCase("float")) {
            return "float";
        } else if (sqlType.equalsIgnoreCase("decimal")
                || sqlType.equalsIgnoreCase("numeric")
                || sqlType.equalsIgnoreCase("real")
                || sqlType.equalsIgnoreCase("money")
                || sqlType.equalsIgnoreCase("smallmoney")) {
            return "double";
        } else if (sqlType.equalsIgnoreCase("varchar")
                || sqlType.equalsIgnoreCase("char")
                || sqlType.equalsIgnoreCase("nvarchar")
                || sqlType.equalsIgnoreCase("nchar")
                || sqlType.equalsIgnoreCase("text")
                || sqlType.equalsIgnoreCase("MEDIUMTEXT")
                || sqlType.equalsIgnoreCase("LONGTEXT")) {
            return "String";
        } else if (sqlType.equalsIgnoreCase("datetime")) {
            return "Date";
        } else if (sqlType.equalsIgnoreCase("image")) {
            return "Blob";
        }

        return null;
    }

    // Main method
//    public static void main(String[] args) {
//
//        new GenEntityMySql().start();
//
//    }

    public void start() throws SQLException
    {
	        // 创建连接
	        Connection conn = DBUtils.getConn();
            databasename = conn.getCatalog(); //get the DB's name
	        if (databasename != null && !databasename.equals("")
	                && tablename != null && !tablename.equals("")) {
	            System.out.println("databasename 和 tablename 不能同时存在");
	        } else {
	            // 如果配置文件中有数据库名字，则可以拿到其中所有的实体类
	            if (databasename != null && !databasename.equals("")) {
	                // 获取所有实体表名字
	                tablenames = new ArrayList<String>();
	                getAllEntityTable(conn, tablenames);//获取指定库中的所有表。get all tables in DB.
	                System.out.println(tablenames);
	                // 为每个实体表生成实体类
	                genEntity(tablenames, conn);//获取指定表中的所有字段并生成类 generate all entities by genEntity().
	            } else {
	                // 为指定实体表生成实体类
	                genEntity(tablename, conn);
	            }

	            // 关闭数据库连接
	            if (conn != null) {
	            	DBUtils.close(conn);
	            }
	        }

	    }
}
