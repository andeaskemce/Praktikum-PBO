package PaktikumP11;

class Segitiga {
    protected double alas;
    protected double tinggi;

    Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class HitungSegitiga extends Segitiga {
    HitungSegitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    double luas() {
        return alas * tinggi / 2;
    }
}

public class Tugas2 {
    public static void main(String[] args) {
        HitungSegitiga segitiga = new HitungSegitiga(10, 8);

        System.out.println("Luas Segitiga: " + segitiga.luas());
    }
}
