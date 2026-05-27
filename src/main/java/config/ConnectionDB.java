package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    public static Connection openConnection() {

        // kha 01
        //String url = "jdbc:postgresql://localhost:5432/ql_movies";
        // kha 02
        //String url = "jdbc:postgresql://localhost:5432/todo_db";
        // gioi 01
        //String url = "jdbc:postgresql://localhost:5432/library_db";
        // gioi 02
        //String url = "jdbc:postgresql://localhost:5432/shop_db";
        // xuat sac 01
        //String url = "jdbc:postgresql://localhost:5432/company_db";
        // xuat sac 02
        String url = "jdbc:postgresql://localhost:5432/school_db";
        String user = "postgres";
        String password = "root";

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Loi ket noi database", e
            );
        }
    }
}
