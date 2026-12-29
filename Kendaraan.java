// Latihan 6 - Method toString() dan umur(tahunIni)
public class Kendaraan {
    private String merek;
    private int tahunProduksi;

    Kendaraan(String merek, int tahunProduksi) {
        this.merek = merek;
        this.tahunProduksi = tahunProduksi;
    }

    @Override
    public String toString() {
        return merek + " (produksi " + tahunProduksi + ")";
    }

    int umur(int tahunIni) {
        return tahunIni - tahunProduksi;
    }

    public static void main(String[] args) {
        Kendaraan mobil = new Kendaraan("Toyota Avanza", 2020);
        int tahunIni = 2026;

        // println memanggil toString() secara otomatis.
        System.out.println(mobil);
        System.out.println("Umur pada tahun " + tahunIni + " = " + mobil.umur(tahunIni) + " tahun");
    }
}
