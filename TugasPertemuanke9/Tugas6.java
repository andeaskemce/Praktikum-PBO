package PaktikumP11;

class Produkk {
    String judul;
    String penulis;

    Produkk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produkk {
    int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    void getInfoProduk() {
        System.out.println("Judul Komik: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class Games extends Produkk {
    int waktuMain;

    Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    void getInfoProduk() {
        System.out.println("Judul Games: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Waktu Main: " + waktuMain + " jam");
    }
}

public class Tugas6 {
    public static void main(String[] args) {
        Komik komik = new Komik(120, "Naruto", "Masashi Kishimoto");
        Games games = new Games(5, "Minecraft", "Mojang");

        komik.getInfoProduk();

        System.out.println();

        games.getInfoProduk();
    }
}