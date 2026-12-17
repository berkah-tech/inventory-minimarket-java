public class Main {
    public static void main(String[] args) {
        Inventori inventori = new Inventori();

        // --- Simulasi pencatatan data staf ---
        System.out.println(">> Mencatat data staf");
        Staf staf1 = new Staf("S001", "Budi Santoso");
        Staf staf2 = new Staf("S002", "Siti Aminah");
        inventori.tambahStaf(staf1);
        inventori.tambahStaf(staf2);

        // --- Simulasi pencatatan data barang ---
        System.out.println("\n>> Mencatat data barang");
        inventori.tambahBarang(new Barang("BRG001", "Beras 5kg",      55000, 62000, 40, 5,  staf1));
        inventori.tambahBarang(new Barang("BRG002", "Minyak Goreng 1L", 14000, 17000, 25, 0, staf1));
        inventori.tambahBarang(new Barang("BRG003", "Gula Pasir 1kg", 13000, 16000, 0,  0,  staf2)); // stok 0
        inventori.tambahBarang(new Barang("BRG004", "Susu UHT 1L",    16000, 19500, 12, 10, staf2));
        inventori.tambahBarang(new Barang("BRG005", "Mie Instan",      2800,  3500, 0,  0,  staf1)); // stok 0

        inventori.tampilkanSemuaStaf();
        inventori.tampilkanSemuaBarang();

        // --- Soal 2: tampilkan barang stok 0 ---
        inventori.tampilkanBarangStokKosong();

        // --- Demo Method Overloading: restock barang yang kosong ---
        System.out.println("\n>> Restock barang (demo overloading tambahStok)");
        Barang gula = new Barang("BRG006", "Teh Celup", 7000, 9000, 0, 0, staf1);
        inventori.tambahBarang(gula);
        gula.tambahStok();     // +1
        gula.tambahStok(20);   // +20
        System.out.println("Stok Teh Celup sekarang: " + gula.getJumlahStok()); // 21

        // --- Demo validasi Encapsulation ---
        System.out.println("\n>> Demo validasi (stok negatif)");
        try {
            gula.setJumlahStok(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}