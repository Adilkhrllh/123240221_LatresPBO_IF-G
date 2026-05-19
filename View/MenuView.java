package View;

import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {

    private String username;

    public MenuView(String username) {
        this.username = username;

        setTitle("LogistikApp - Menu Utama");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Layout
        JPanel panel = new JPanel(new GridLayout(5, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        // Tampilkan nama user yang login
        JLabel lblSambut = new JLabel("Selamat Datang, " + username + "!", SwingConstants.CENTER);
        lblSambut.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel lblPilih = new JLabel("Pilih menu kelola data:", SwingConstants.CENTER);

        JButton btnKendaraan = new JButton("Data Kendaraan");
        JButton btnSopir     = new JButton("Data Sopir");
        JButton btnLogout    = new JButton("Logout");

        panel.add(lblSambut);
        panel.add(lblPilih);
        panel.add(btnKendaraan);
        panel.add(btnSopir);
        panel.add(btnLogout);
        add(panel);

        // Aksi tombol
        btnKendaraan.addActionListener(e -> {
            new KendaraanView(username).setVisible(true);
            dispose();
        });

        btnSopir.addActionListener(e -> {
            new SopirView(username).setVisible(true);
            dispose();
        });

        btnLogout.addActionListener(e -> {
            int pilih = JOptionPane.showConfirmDialog(this, "Yakin mau logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (pilih == JOptionPane.YES_OPTION) {
                new LoginView().setVisible(true);
                dispose();
            }
        });
    }
}
