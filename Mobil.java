public class Mobil extends Kendaraan {
    private int jumlahKursi;

    public Mobil(String kodeKendaraan, String namaKendaraan, double hargaSewaPerHari, int jumlahKursi) {
        super(kodeKendaraan, namaKendaraan, hargaSewaPerHari);
        this.jumlahKursi = jumlahKursi;
    }

    @Override
    public double hitungBiayaSewa(int lamaSewa) {
        double total = lamaSewa * hargaSewaPerHari;

        if (jumlahKursi > 5) {
            total += 50000;
        }

        return total;
    }

    @Override
    public void tampilInfo() {
        System.out.printf(
            "[MOBIL] Kode: %-6s | Nama: %-18s | Kursi: %-2d | Tarif: Rp%,.0f/hari | Status: %s%n",
            kodeKendaraan,
            namaKendaraan,
            jumlahKursi,
            hargaSewaPerHari,
            tersedia ? "Tersedia" : "Tidak Tersedia"
        );
    }
}