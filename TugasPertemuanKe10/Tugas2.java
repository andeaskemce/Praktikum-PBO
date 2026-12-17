package PraktikumLast;

interface Tampilan {
    void tampilkanData();
}

class DataUniversitas implements Tampilan {
    @Override
    public void tampilkanData() {
        System.out.println("            Data Universitas Cianjur");
        System.out.println("--------------------------------------------------");
        System.out.println("Nama Universitas : Universitas Suryakancana");
        System.out.println("Alamat           : Pasir Gede");
        System.out.println("Telepon          : 08123-3210-3123");
        System.out.println("Provinsi         : Jawa Barat");
        System.out.println("Negara           : Indonesia");
        System.out.println("--------------------------------------------------");
    }
}

public class Tugas2 {
    public static void main(String[] args) {
        Tampilan t = new DataUniversitas();
        t.tampilkanData();
    }
}
