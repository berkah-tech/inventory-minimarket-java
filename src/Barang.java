/**
 * Class Barang: data barang inventori minimarket.
 * - Encapsulation : semua atribut private, akses via getter/setter + validasi
 * - Overloading   : method tambahStok() dan tambahStok(int jumlah)
 */
public class Barang {
    private String kodeBarang;
    private String jenisBarang;
    private double hargaBeli;
    private double hargaJual;
    private int jumlahStok;
    private double diskon;      // dalam persen (0 - 100)
    private Staf stafPencatat;  // staf yang mencatat barang ini

    public Barang(String kodeBarang, String jenisBarang, double hargaBeli,
                  double hargaJual, int jumlahStok, double diskon, Staf stafPencatat) {
        this.setKodeBarang(kodeBarang);
        this.setJenisBarang(jenisBarang);
        this.setHargaBeli(hargaBeli);
        this.setHargaJual(hargaJual);
        this.setJumlahStok(jumlahStok);
        this.setDiskon(diskon);
        this.setStafPencatat(stafPencatat);
    }

    // ===== Getter & Setter (dengan validasi) =====
    public String getKodeBarang() { return kodeBarang; }
    public void setKodeBarang(String kodeBarang) {
        if (kodeBarang == null || kodeBarang.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode barang tidak boleh kosong!");
        }
        this.kodeBarang = kodeBarang;
    }

    public String getJenisBarang() { return jenisBarang; }
    public void setJenisBarang(String jenisBarang) {
        if (jenisBarang == null || jenisBarang.trim().isEmpty()) {
            throw new IllegalArgumentException("Jenis barang tidak boleh kosong!");
        }
        this.jenisBarang = jenisBarang;
    }

    public double getHargaBeli() { return hargaBeli; }
    public void setHargaBeli(double hargaBeli) {
        if (hargaBeli < 0) {
            throw new IllegalArgumentException("Harga beli tidak boleh negatif!");
        }
        this.hargaBeli = hargaBeli;
    }

    public double getHargaJual() { return hargaJual; }
    public void setHargaJual(double hargaJual) {
        if (hargaJual < 0) {
            throw new IllegalArgumentException("Harga jual tidak boleh negatif!");
        }
        this.hargaJual = hargaJual;
    }

    public int getJumlahStok() { return jumlahStok; }
    public void setJumlahStok(int jumlahStok) {
        if (jumlahStok < 0) {
            throw new IllegalArgumentException("Jumlah stok tidak boleh negatif!");
        }
        this.jumlahStok = jumlahStok;
    }

    public double getDiskon() { return diskon; }
    public void setDiskon(double diskon) {
        if (diskon < 0 || diskon > 100) {
            throw new IllegalArgumentException("Diskon harus di antara 0 - 100 persen!");
        }
        this.diskon = diskon;
    }

    public Staf getStafPencatat() { return stafPencatat; }
    public void setStafPencatat(Staf stafPencatat) {
        if (stafPencatat == null) {
            throw new IllegalArgumentException("Staf pencatat tidak boleh kosong!");
        }
        this.stafPencatat = stafPencatat;
    }

    // ===== Method Overloading =====
    // Overload 1: tanpa parameter -> stok bertambah 1
    public void tambahStok() {
        this.jumlahStok++;
    }

    // Overload 2: dengan parameter -> stok bertambah sebanyak jumlah
    public void tambahStok(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah penambahan stok harus lebih dari 0!");
        }
        this.jumlahStok += jumlah;
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah <= 0 || jumlah > this.jumlahStok) {
            return false; // stok tidak cukup
        }
        this.jumlahStok -= jumlah;
        return true;
    }

    public boolean isStokKosong() {
        return this.jumlahStok == 0;
    }

    public double getHargaSetelahDiskon() {
        return hargaJual - (hargaJual * diskon / 100);
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-18s | Beli: Rp%,10.0f | Jual: Rp%,10.0f | Stok: %3d | Diskon: %4.1f%% | Pencatat: %s",
                kodeBarang, jenisBarang, hargaBeli, hargaJual, jumlahStok, diskon, stafPencatat.getNamaStaf());
    }
}