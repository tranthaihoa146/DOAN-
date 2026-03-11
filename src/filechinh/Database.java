package filechinh;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Database {

    public static Connection connect() {

        try {

            String url = "jdbc:sqlite:database.db";

            Connection conn = DriverManager.getConnection(url);

            Statement stmt = conn.createStatement();

            stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS files (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "receiver TEXT," +
                    "filename TEXT," +
                    "filepath TEXT)"
            );

            return conn;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

}