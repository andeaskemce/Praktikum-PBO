package PaktikumP11;

class Kubus {
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class Tugas3 {
    public static void main(String[] args) {
        Kubus kubus = new Kubus(5);

        System.out.println("Volume Kubus: " + kubus.hitungVolume());
    }
}