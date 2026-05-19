package Controller;

import DAO.UserDAO;
import Model.User;

// Controller = yang ngatur logika login
public class LoginController {

    private UserDAO userDAO = new UserDAO();

    // Return User kalau login berhasil, lempar Exception kalau gagal
    public User login(String username, String password) throws Exception {
        // Validasi: field tidak boleh kosong
        if (username.isEmpty()) throw new Exception("Username tidak boleh kosong!");
        if (password.isEmpty()) throw new Exception("Password tidak boleh kosong!");

        // Cek ke database lewat DAO
        User user = userDAO.login(username, password);
        if (user == null) throw new Exception("Username atau password salah!");

        return user;
    }
}
