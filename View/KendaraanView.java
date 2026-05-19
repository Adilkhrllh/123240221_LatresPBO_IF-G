package View;

import Controller.KendaraanController;
import Model.Kendaraan;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KendaraanView extends JFrame {

    private String username;
    private KendaraanController controller = new KendaraanController();

    // Komponen tabel
    private DefaultTableModel modelTabel = new DefaultTableModel(
        new String[]{"ID", "Plat Nomor", "Jenis", "Merk"}, 0
    ) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private JTable tabel = new JTable(modelTabel);

    // Komponen cari
    private JTextField txtCari = new JTextField(15);

    public KendaraanView(String username) {
        this.username = username;

        setTitle("Kelola Data Kendaraan");
        setSize(620, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // PANEL ATAS: judul + cari
        JPanel atas = new JPanel(new BorderLayout());
        JLabel judul = new JLabel("Tabel Data Kendaraan");
        judul.setFont(new Font("Arial", Font.BOLD, 16));
        atas.add(judul, BorderLayout.WEST);

        JPanel cariPanel = new JPanel();
        cariPanel.add(new JLabel("Cari:"));
        cariPanel.add(txtCari);
        JButton btnCari = new JButton("Cari");
        cariPanel.add(btnCari);
        atas.add(cariPanel, BorderLayout.EAST);

        // TABEL
        JScrollPane scroll = new JScrollPane(tabel);

        // PANEL BAWAH: tombol aksi
        JPanel bawah = new JPanel();
        JButton btnTambah  = new JButton("Tambah");
        JButton btnEdit    = new JButton("Edit");
        JButton btnHapus   = new JButton("Hapus");
        JButton btnKembali = new JButton("Kembali");
        bawah.add(btnTambah);
        bawah.add(btnEdit);
        bawah.add(btnHapus);
        bawah.add(btnKembali);

        // SUSUN KE FRAME
        setLayout(new BorderLayout(5, 5));
        add(atas,   BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(bawah,  BorderLayout.SOUTH);

        // LOAD DATA AWAL
        loadData();

        // EVENT LISTENER
        btnCari.addActionListener(e -> {
            List<Kendaraan> hasil = controller.cari(txtCari.getText().trim());
            isiTabel(hasil);
        });

        // tekan Enter di kolom cari juga search
        txtCari.addActionListener(e -> {
            List<Kendaraan> hasil = controller.cari(txtCari.getText().trim());
            isiTabel(hasil);
        });

        btnTambah.addActionListener(e -> formTambah());
        btnEdit.addActionListener(e   -> formEdit());
        btnHapus.addActionListener(e  -> hapus());
        btnKembali.addActionListener(e -> {
            new MenuView(username).setVisible(true);
            dispose();
        });
    }

    // Muat semua data ke tabel
    private void loadData() {
        isiTabel(controller.getAll());
    }

    // Isi tabel dari list
    private void isiTabel(List<Kendaraan> list) {
        modelTabel.setRowCount(0);
        for (Kendaraan k : list) {
            modelTabel.addRow(new Object[]{k.getId(), k.getPlatNomor(), k.getJenis(), k.getMerk()});
        }
    }

    // Form dialog Tambah
    private void formTambah() {
        JTextField txtPlat = new JTextField();
        JComboBox<String> cmbJenis = new JComboBox<>(new String[]{"Truk", "Pickup", "Van"});
        JTextField txtMerk = new JTextField();

        Object[] fields = {"Plat Nomor:", txtPlat, "Jenis:", cmbJenis, "Merk:", txtMerk};
        int ok = JOptionPane.showConfirmDialog(this, fields, "Tambah Kendaraan", JOptionPane.OK_CANCEL_OPTION);

        if (ok == JOptionPane.OK_OPTION) {
            try {
                controller.tambah(txtPlat.getText().trim(), (String) cmbJenis.getSelectedItem(), txtMerk.getText().trim());
                JOptionPane.showMessageDialog(this, "Berhasil ditambahkan!");
                loadData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Form dialog Edit
    private void formEdit() {
        int baris = tabel.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang mau diedit!");
            return;
        }

        // Ambil data dari baris yang dipilih
        int    id   = (int)    modelTabel.getValueAt(baris, 0);
        String plat = (String) modelTabel.getValueAt(baris, 1);
        String jen  = (String) modelTabel.getValueAt(baris, 2);
        String merk = (String) modelTabel.getValueAt(baris, 3);

        JTextField txtPlat = new JTextField(plat);      // isi data lama
        JComboBox<String> cmbJenis = new JComboBox<>(new String[]{"Truk", "Pickup", "Van"});
        cmbJenis.setSelectedItem(jen);
        JTextField txtMerk = new JTextField(merk);

        Object[] fields = {"Plat Nomor:", txtPlat, "Jenis:", cmbJenis, "Merk:", txtMerk};
        int ok = JOptionPane.showConfirmDialog(this, fields, "Edit Kendaraan", JOptionPane.OK_CANCEL_OPTION);

        if (ok == JOptionPane.OK_OPTION) {
            try {
                controller.update(id, txtPlat.getText().trim(), (String) cmbJenis.getSelectedItem(), txtMerk.getText().trim());
                JOptionPane.showMessageDialog(this, "Berhasil diupdate!");
                loadData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Hapus baris yang dipilih
    private void hapus() {
        int baris = tabel.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang mau dihapus!");
            return;
        }

        int id   = (int)    modelTabel.getValueAt(baris, 0);
        String plat = (String) modelTabel.getValueAt(baris, 1);

        int ok = JOptionPane.showConfirmDialog(this, "Hapus kendaraan " + plat + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            controller.hapus(id);
            JOptionPane.showMessageDialog(this, "Berhasil dihapus!");
            loadData();
        }
    }
}
