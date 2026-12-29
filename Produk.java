// Latihan 5 - Array objek dan pengurangan stok
public class Produk {
    private String nama;
    private int stok;

    Produk(String nama, int stok) {
        this.nama = nama;
        this.stok = stok;
    }

    boolean kurangiStok(int jumlah) {
        if (jumlah <= 0 || jumlah > stok) {
            return false;
        }
        stok -= jumlah;
        return true;
    }

    void tampil() {
        System.out.println(nama + " = " + stok + " buah");
    }

    public static void main(String[] args) {
        Produk[] daftar = new Produk[3];
        daftar[0] = new Produk("Susu", 20);
        daftar[1] = new Produk("Roti", 15);
        daftar[2] = new Produk("Teh", 30);

        System.out.println("Stok awal");
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampil();
        }

        System.out.println("Kurangi 5 Susu  berhasil? " + daftar[0].kurangiStok(5));
        System.out.println("Kurangi 20 Roti berhasil? " + daftar[1].kurangiStok(20));
        System.out.println("Kurangi 10 Teh  berhasil? " + daftar[2].kurangiStok(10));

        System.out.println("Stok akhir");
        for (int i = 0; i < daftar.length; i++) {
            daftar[i].tampil();
        }
    }
}
