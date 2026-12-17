package PraktikumLast;

class Kendaraan {
    protected String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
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

public class Tugas5 {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("Toyota", "Avanza", "MPV");
        System.out.println("Model awal   : " + mobil.getModel());

        mobil.setModel("Innova");
        System.out.println("Model baru   : " + mobil.getModel());
        System.out.println(mobil.informasi());
    }
}

