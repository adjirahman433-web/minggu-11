// Latihan 3 - Luas, keliling, dan pemeriksaan sisi
public class PersegiPanjang {
    private int panjang;
    private int lebar;

    PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int luas() {
        return panjang * lebar;
    }

    int keliling() {
        return 2 * (panjang + lebar);
    }

    boolean persegi() {
        return panjang == lebar;
    }

    void tampil() {
        System.out.println("Ukuran   = " + panjang + " x " + lebar);
        System.out.println("Luas     = " + luas());
        System.out.println("Keliling = " + keliling());
        System.out.println("Persegi? " + persegi());
    }

    public static void main(String[] args) {
        PersegiPanjang p1 = new PersegiPanjang(8, 5);
        PersegiPanjang p2 = new PersegiPanjang(6, 6);
        p1.tampil();
        System.out.println();
        p2.tampil();
    }
}
