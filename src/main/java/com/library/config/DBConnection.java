package com.library.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static String url = "jdbc:mysql://localhost:3306/cheatsheet";

    private static String username = "root";
    private static String password = "root";

    // Connection အသစ်များမဖွင့်မိအောင် shared connection သုံးထား
    private static Connection con;

    public static synchronized Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(url, username, password);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}
