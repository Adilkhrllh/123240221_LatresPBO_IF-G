package DAO;

import Database.DatabaseConnection;
import Model.User;
import java.sql.*;

// DAO = yang ngurusin query ke database
public class UserDAO {

    // Cek login ke database, return User kalau cocok, null kalau gagal
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        try {
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Data ditemukan → bikin objek User dan return
                return new User(rs.getInt("id"), rs.getString("username"), rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // tidak ditemukan
    }
}
