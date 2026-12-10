package PaktikumP11;

class Hewann {
    String nama;

    void makan() {
        System.out.println(nama + " sedang makan");
    }
}

class Kucing extends Hewann {
    String display() {
        return nama;
    }
}

public class Tugas4 {
    public static void main(String[] args) {
        Kucing kucing = new Kucing();

        kucing.nama = "Kucing";

        System.out.println(kucing.display());
        kucing.makan();
    }
}