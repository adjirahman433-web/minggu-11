// Latihan 2 - Luas dan keliling lingkaran
public class Lingkaran {
    private double jariJari;

    Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    double luas() {
        return Math.PI * jariJari * jariJari;
    }

    double keliling() {
        return 2 * Math.PI * jariJari;
    }

    public static void main(String[] args) {
        double r = 7;
        Lingkaran lingkaran = new Lingkaran(r);
        System.out.println("Jari-jari = " + r + " cm");
        System.out.printf("Luas      = %.2f cm^2%n", lingkaran.luas());
        System.out.printf("Keliling  = %.2f cm%n", lingkaran.keliling());
    }
}
