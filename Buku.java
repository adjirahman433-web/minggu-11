// Latihan 1 - Constructor dan method tampil()
public class Buku {
    private String judul;
    private String penulis;
    private int harga;

    Buku(String judul, String penulis, int harga) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = harga;
    }

    void tampil() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.println("Harga   : Rp" + harga);
    }

    public static void main(String[] args) {
        Buku buku = new Buku("Laskar Pelangi", "Andrea Hirata", 85000);
        buku.tampil();
    }
}
