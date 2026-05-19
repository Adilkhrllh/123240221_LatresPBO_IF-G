 package Controller;

import DAO.SopirDAO;
import Model.Sopir;
import java.util.List;

// Controller = yang ngatur logika sopir
public class SopirController {

    private SopirDAO dao = new SopirDAO();

    public List<Sopir> getAll() {
        return dao.getAll();
    }

    public List<Sopir> cari(String keyword) {
        if (keyword.isEmpty()) return dao.getAll();
        return dao.cari(keyword);
    }

    public boolean tambah(String nama, String noSim, String noHp) throws Exception {
        if (nama.isEmpty() || noSim.isEmpty() || noHp.isEmpty())
            throw new Exception("Semua field harus diisi!");
        return dao.tambah(nama, noSim, noHp);
    }

    public boolean update(int id, String nama, String noSim, String noHp) throws Exception {
        if (nama.isEmpty() || noSim.isEmpty() || noHp.isEmpty())
            throw new Exception("Semua field harus diisi!");
        return dao.update(id, nama, noSim, noHp);
    }

    public boolean hapus(int id) {
        return dao.hapus(id);
    }
}
