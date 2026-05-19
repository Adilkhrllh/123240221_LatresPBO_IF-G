package Controller;

import DAO.KendaraanDAO;
import Model.Kendaraan;
import java.util.List;

// Controller = yang ngatur logika kendaraan
public class KendaraanController {

    private KendaraanDAO dao = new KendaraanDAO();

    public List<Kendaraan> getAll() {
        return dao.getAll();
    }

    public List<Kendaraan> cari(String keyword) {
        if (keyword.isEmpty()) return dao.getAll(); // kalau kosong, tampilkan semua
        return dao.cari(keyword);
    }

    public boolean tambah(String plat, String jenis, String merk) throws Exception {
        if (plat.isEmpty() || jenis.isEmpty() || merk.isEmpty())
            throw new Exception("Semua field harus diisi!");
        return dao.tambah(plat, jenis, merk);
    }

    public boolean update(int id, String plat, String jenis, String merk) throws Exception {
        if (plat.isEmpty() || jenis.isEmpty() || merk.isEmpty())
            throw new Exception("Semua field harus diisi!");
        return dao.update(id, plat, jenis, merk);
    }

    public boolean hapus(int id) {
        return dao.hapus(id);
    }
}
