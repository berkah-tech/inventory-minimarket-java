/**
 * Class Staf: menyimpan data staf yang mencatat barang.
 * Menerapkan Encapsulation (atribut private + getter/setter).
 */
public class Staf {
    private String kodeStaf;
    private String namaStaf;

    public Staf(String kodeStaf, String namaStaf) {
        // Constructor memanggil setter agar validasi terpusat
        this.setKodeStaf(kodeStaf);
        this.setNamaStaf(namaStaf);
    }

    public String getKodeStaf() { return kodeStaf; }

    public void setKodeStaf(String kodeStaf) {
        if (kodeStaf == null || kodeStaf.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode staf tidak boleh kosong!");
        }
        this.kodeStaf = kodeStaf;
    }

    public String getNamaStaf() { return namaStaf; }

    public void setNamaStaf(String namaStaf) {
        if (namaStaf == null || namaStaf.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama staf tidak boleh kosong!");
        }
        this.namaStaf = namaStaf;
    }

    @Override
    public String toString() {
        return kodeStaf + " - " + namaStaf;
    }
}