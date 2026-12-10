package PaktikumP11;

class Hewan {
    void tampil() {
        System.out.println("Macam-macam hewan:");
    }
}

class HewanDuaKaki extends Hewan {
    void tampil() {
        System.out.println("- hewan berkaki dua");
    }
}

class HewanEnamKaki extends Hewan {
    void tampil() {
        System.out.println("- hewan berkaki enam");
    }
}

class HewanEmpatKaki extends Hewan {
    void tampil() {
        System.out.println("- hewan berkaki empat");
    }
}

class HewanDelapanKaki extends Hewan {
    void tampil() {
        System.out.println("- hewan berkaki delapan");
    }
}

public class Tugas1 {
    public static void main(String[] args) {
        Hewan hewan = new Hewan();
        HewanDuaKaki dua = new HewanDuaKaki();
        HewanEnamKaki enam = new HewanEnamKaki();
        HewanEmpatKaki empat = new HewanEmpatKaki();
        HewanDelapanKaki delapan = new HewanDelapanKaki();

        hewan.tampil();
        dua.tampil();
        enam.tampil();
        empat.tampil();
        delapan.tampil();

        System.out.println("Contoh hewan:");
        System.out.println("- hewan berkaki dua: kangguru, ayam, bebek, dll");
        System.out.println("- hewan berkaki enam: capung, nyamuk, kupu-kupu, dll");
        System.out.println("- hewan berkaki empat: kucing, anjing, kuda, dll");
        System.out.println("- hewan berkaki delapan: kepiting, belalang, laba-laba, dll");
    }
}
