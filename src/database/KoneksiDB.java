package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class KoneksiDB {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/pet_grooming",
                "root",
                ""
            );
        } catch (Exception e) {
            System.out.println("Koneksi database gagal");
            return null;
        }
    }
}

