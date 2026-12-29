// Latihan 4 - Enkapsulasi dan validasi IPK
public class Mahasiswa {
    private String nama;
    private double ipk;

    Mahasiswa(String nama) {
        this.nama = nama;
    }

    double getIpk() {
        return ipk;
    }

    void setIpk(double ipk) {
        if (ipk >= 0 && ipk <= 4.0) {
            this.ipk = ipk;
        } else {
            System.out.println("IPK tidak valid: " + ipk);
        }
    }

    void tampil() {
        System.out.println("IPK " + nama + " = " + getIpk());
    }

    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa("Adji");
        m.setIpk(3.75);
        m.tampil();

        // Kedua nilai ditolak sehingga IPK tetap 3.75.
        m.setIpk(5.2);
        m.setIpk(-1);
        m.tampil();

        m.setIpk(3.9);
        m.tampil();
    }
}
