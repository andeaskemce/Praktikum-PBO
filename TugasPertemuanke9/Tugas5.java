package PaktikumP11;

class Produk {
    String judul;
    String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Judul Komik: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class Games extends Produk {
    Games(String judul, String penulis) {
        super(judul, penulis);
    }

    void getInfoProduk() {
        System.out.println("Judul Games: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

public class Tugas5 {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games games = new Games("Minecraft", "Mojang");

        komik.getInfoProduk();

        System.out.println();

        games.getInfoProduk();
    }
}