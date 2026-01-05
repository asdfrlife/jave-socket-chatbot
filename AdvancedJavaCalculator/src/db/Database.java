package db;

import java.sql.*;
import model.Calculation;

public class Database {
    public static void save(Calculation<Double> c) {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/calculator",
                "root", "");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO history VALUES (?, ?, ?, ?)");

            ps.setDouble(1, c.a);
            ps.setString(2, c.operation);
            ps.setDouble(3, c.b);
            ps.setDouble(4, c.result);
            ps.executeUpdate();
            con.close();
        } catch (Exception e) {
            // optional DB
        }
    }
}
