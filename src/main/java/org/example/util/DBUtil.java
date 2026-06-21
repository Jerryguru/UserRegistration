package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    //public static final String URL = "jdbc:mysql://localhost:3306/callprocedures";
    public static final String URL =
            "jdbc:mysql://localhost:3306/advansedjava";
    // public static final String URL = "jdbc:mysql://localhost:3306/employee_db";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "Param@123";

    public static Connection getConnection() {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                            URL,
                            USERNAME,
                            PASSWORD);

            System.out.println("Database Connected Successfully");
            return con;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}








  /*  public static Connection getConnection(){
        try{
            Connection con =
                    DriverManager.getConnection(URL, USERNAME, PASSWORD);

            System.out.println("Database Connected Successfully");
            return  con;

        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
*/