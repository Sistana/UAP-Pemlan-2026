public class Motor extends Kendaraan {
    private String jenisTransmisi;

    public Motor(String kodeKendaraan, String namaKendaraan, double hargaSewaPerHari, String jenisTransmisi) {
        super(kodeKendaraan, namaKendaraan, hargaSewaPerHari);
        this.jenisTransmisi = jenisTransmisi;
    }

    @Override
    public double hitungBiayaSewa(int lamaSewa) {
        double total = lamaSewa * hargaSewaPerHari;

        if (jenisTransmisi.equalsIgnoreCase("Matik")) {
            total += 10000 * lamaSewa;
        }

        return total;
    }

    @Override
    public void tampilInfo() {
        System.out.printf(
            "[MOTOR] Kode: %-6s | Nama: %-18s | Transmisi: %-10s | Tarif: Rp%,.0f/hari | Status: %s%n",
            kodeKendaraan,
            namaKendaraan,
            jenisTransmisi,
            hargaSewaPerHari,
            tersedia ? "Tersedia" : "Tidak Tersedia"
        );
    }
}