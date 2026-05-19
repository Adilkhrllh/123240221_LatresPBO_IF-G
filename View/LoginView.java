package View;

import Controller.LoginController;
import Model.User;
import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    private JTextField     txtUsername = new JTextField(20);
    private JPasswordField txtPassword = new JPasswordField(20);
    private JButton        btnLogin    = new JButton("Login");
    private LoginController controller  = new LoginController();

    public LoginView() {
        setTitle("LogistikApp - Login");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Layout
        JPanel panel = new JPanel(new GridLayout(4, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel judul = new JLabel("Login Sistem", SwingConstants.CENTER);
        judul.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(judul);

        JPanel rowUser = new JPanel(new BorderLayout(5, 0));
        rowUser.add(new JLabel("Username: "), BorderLayout.WEST);
        rowUser.add(txtUsername, BorderLayout.CENTER);
        panel.add(rowUser);

        JPanel rowPass = new JPanel(new BorderLayout(5, 0));
        rowPass.add(new JLabel("Password:  "), BorderLayout.WEST);
        rowPass.add(txtPassword, BorderLayout.CENTER);
        panel.add(rowPass);

        panel.add(btnLogin);
        add(panel);

        // Aksi tombol
        btnLogin.addActionListener(e -> prosesLogin());
        // Bisa juga tekan Enter di field password
        txtPassword.addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        try {
            // Minta controller untuk cek login
            User user = controller.login(username, password);

            // Kalau berhasil → buka menu, tutup login
            new MenuView(user.getUsername()).setVisible(true);
            dispose();

        } catch (Exception ex) {
            // Kalau gagal → tampilkan pesan error dari controller
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Login Gagal",
            JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
        }
    }
}
