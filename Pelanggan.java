// Latihan 7 - Menghitung objek dengan atribut static
public class Pelanggan {
    private String nama;
    static int jumlahPelanggan = 0;

    Pelanggan(String nama) {
        this.nama = nama;
        // Semua objek Pelanggan memakai penghitung yang sama.
        jumlahPelanggan++;
    }

    void tampil() {
        System.out.println("Nama pelanggan: " + nama);
    }

    public static void main(String[] args) {
        Pelanggan a = new Pelanggan("Ayu");
        Pelanggan b = new Pelanggan("Bima");
        Pelanggan c = new Pelanggan("Cici");

        a.tampil();
        b.tampil();
        c.tampil();
        System.out.println("Jumlah pelanggan = " + Pelanggan.jumlahPelanggan);
    }
}
