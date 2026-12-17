package PraktikumLast;

class Kendaraan {
    protected String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public String informasi() {
        return "Model : " + model;
    }
}

class Mobil extends Kendaraan {
    private String nama;
    private String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public String informasi() {
        return super.informasi()
                + "\nNama  : " + nama
                + "\nJenis : " + jenis;
    }
}

class Pesawat extends Kendaraan {
    private String nama;
    private String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public String informasi() {
        return super.informasi()
                + "\nNama  : " + nama
                + "\nJenis : " + jenis;
    }
}

class KapalLaut extends Kendaraan {
    private String nama;
    private String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public String informasi() {
        return super.informasi()
                + "\nNama  : " + nama
                + "\nJenis : " + jenis;
    }
}

public class Tugas4 {
    public static void main(String[] args) {
        Kendaraan[] daftar = {
            new Mobil("Toyota", "Avanza", "MPV"),
            new Pesawat("Boeing", "Garuda", "Jet"),
            new KapalLaut("Kapal Layar", "KM Bahtera", "Kargo")
        };
        for (Kendaraan k : daftar) {
            System.out.println(k.informasi());
            System.out.println("---");
        }
        // daftar[0].model  -> tidak bisa diakses dari luar kelas turunan
    }
}

