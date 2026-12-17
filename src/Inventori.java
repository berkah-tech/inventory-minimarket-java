import java.util.ArrayList;

/**
 * Class Inventori: mengelola data barang dan data staf
 * menggunakan ArrayList (Soal 1).
 */
public class Inventori {
    private ArrayList<Barang> daftarBarang = new ArrayList<>();
    private ArrayList<Staf> daftarStaf = new ArrayList<>();

    // ===== Pencatatan Staf =====
    public void tambahStaf(Staf staf) {
        daftarStaf.add(staf);
        System.out.println("[OK] Staf dicatat   : " + staf);
    }

    public Staf cariStaf(String kodeStaf) {
        for (Staf s : daftarStaf) {
            if (s.getKodeStaf().equalsIgnoreCase(kodeStaf)) {
                return s;
            }
        }
        return null;
    }

    // ===== Pencatatan Barang =====
    public void tambahBarang(Barang barang) {
        daftarBarang.add(barang);
        System.out.println("[OK] Barang dicatat : " + barang.getKodeBarang()
                + " - " + barang.getJenisBarang()
                + " (oleh " + barang.getStafPencatat().getNamaStaf() + ")");
    }

    public void tampilkanSemuaStaf() {
        System.out.println("\n=== DAFTAR STAF ===");
        if (daftarStaf.isEmpty()) {
            System.out.println("Belum ada data staf.");
            return;
        }
        for (Staf s : daftarStaf) {
            System.out.println(s);
        }
    }

    public void tampilkanSemuaBarang() {
        System.out.println("\n=== DAFTAR SEMUA BARANG ===");
        if (daftarBarang.isEmpty()) {
            System.out.println("Belum ada data barang.");
            return;
        }
        for (Barang b : daftarBarang) {
            System.out.println(b);
        }
    }

    // ===== Soal 2: tampilkan barang dengan stok 0 =====
    public void tampilkanBarangStokKosong() {
        System.out.println("\n=== DAFTAR BARANG DENGAN STOK 0 ===");
        boolean adaKosong = false;
        for (Barang b : daftarBarang) {
            if (b.isStokKosong()) {
                System.out.println(b);
                adaKosong = true;
            }
        }
        if (!adaKosong) {
            System.out.println("Tidak ada barang dengan stok 0.");
        }
    }
}
