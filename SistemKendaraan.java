package sistemkendaraan;

class Kendaraan {
    String merk;
    int tahun;

    Kendaraan(String merk, int tahun) {
        this.merk = merk;
        this.tahun = tahun;
    }

    void info_kendaraan() {
        System.out.println("Merk: " + merk);
        System.out.println("Tahun: " + tahun);
    }
}

class Mobil extends Kendaraan {
    int jumlah_pintu;

    Mobil(String merk, int tahun, int jumlah_pintu) {
        super(merk, tahun);
        this.jumlah_pintu = jumlah_pintu;
    }

    void bunyi() {
        System.out.println("Mobil berbunyi: Broom Broom");
    }
}

class Motor extends Kendaraan {
    String tipe_motor;

    Motor(String merk, int tahun, String tipe_motor) {
        super(merk, tahun);
        this.tipe_motor = tipe_motor;
    }

    void bunyi() {
        System.out.println("Motor berbunyi: Ngeeeng");
    }
}

public class SistemKendaraan {

    public static void main(String[] args) {

        System.out.println("=== Data Mobil ===");

        Mobil mobil = new Mobil("Toyota", 2022, 4);
        mobil.info_kendaraan();
        System.out.println("Jumlah Pintu: " + mobil.jumlah_pintu);
        mobil.bunyi();

        System.out.println();

        System.out.println("=== Data Motor ===");

        Motor motor = new Motor("Honda", 2021, "Sport");
        motor.info_kendaraan();
        System.out.println("Tipe Motor: " + motor.tipe_motor);
        motor.bunyi();
    }
}