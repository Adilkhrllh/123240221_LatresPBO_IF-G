package View;

import Controller.SopirController;
import Model.Sopir;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SopirView extends JFrame {

    private String username;
    private SopirController controller = new SopirController();

    // Komponen tabel
    private DefaultTableModel modelTabel = new DefaultTableModel(
        new String[]{"ID", "Nama Sopir", "No SIM", "No HP"}, 0
    ) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private JTable tabel = new JTable(modelTabel);

    // Komponen cari
    private JTextField txtCari = new JTextField(15);

    public SopirView(String username) {
        this.username = username;

        setTitle("Kelola Data Sopir");
        setSize(620, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // PANEL ATAS: judul + cari
        JPanel atas = new JPanel(new BorderLayout());
        JLabel judul = new JLabel("Tabel Data Sopir");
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
            List<Sopir> hasil = controller.cari(txtCari.getText().trim());
            isiTabel(hasil);
        });

        txtCari.addActionListener(e -> {
            List<Sopir> hasil = controller.cari(txtCari.getText().trim());
            isiTabel(hasil);
        });

        btnTambah.addActionListener(e  -> formTambah());
        btnEdit.addActionListener(e    -> formEdit());
        btnHapus.addActionListener(e   -> hapus());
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
    private void isiTabel(List<Sopir> list) {
        modelTabel.setRowCount(0);
        for (Sopir s : list) {
            modelTabel.addRow(new Object[]{s.getId(), s.getNama(), s.getNoSim(), s.getNoHp()});
        }
    }

    // Form dialog Tambah
    private void formTambah() {
        JTextField txtNama  = new JTextField();
        JTextField txtNoSim = new JTextField();
        JTextField txtNoHp  = new JTextField();

        Object[] fields = {"Nama Sopir:", txtNama, "No SIM:", txtNoSim, "No HP:", txtNoHp};
        int ok = JOptionPane.showConfirmDialog(this, fields, "Tambah Sopir", JOptionPane.OK_CANCEL_OPTION);

        if (ok == JOptionPane.OK_OPTION) {
            try {
                controller.tambah(txtNama.getText().trim(), txtNoSim.getText().trim(), txtNoHp.getText().trim());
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

        int    id   = (int)    modelTabel.getValueAt(baris, 0);
        String nama = (String) modelTabel.getValueAt(baris, 1);
        String sim  = (String) modelTabel.getValueAt(baris, 2);
        String hp   = (String) modelTabel.getValueAt(baris, 3);

        JTextField txtNama  = new JTextField(nama); // isi data lama
        JTextField txtNoSim = new JTextField(sim);
        JTextField txtNoHp  = new JTextField(hp);

        Object[] fields = {"Nama Sopir:", txtNama, "No SIM:", txtNoSim, "No HP:", txtNoHp};
        int ok = JOptionPane.showConfirmDialog(this, fields, "Edit Sopir", JOptionPane.OK_CANCEL_OPTION);

        if (ok == JOptionPane.OK_OPTION) {
            try {
                controller.update(id, txtNama.getText().trim(), txtNoSim.getText().trim(), txtNoHp.getText().trim());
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

        int    id   = (int)    modelTabel.getValueAt(baris, 0);
        String nama = (String) modelTabel.getValueAt(baris, 1);

        int ok = JOptionPane.showConfirmDialog(this, "Hapus sopir " + nama + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            controller.hapus(id);
            JOptionPane.showMessageDialog(this, "Berhasil dihapus!");
            loadData();
        }
    }
}
