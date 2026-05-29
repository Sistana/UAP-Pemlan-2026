import java.util.ArrayList;

public class GoDrive {
    private ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();

    public void tambahKendaraan(Kendaraan kendaraan) {
        daftarKendaraan.add(kendaraan);

        System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + kendaraan.getNamaKendaraan()
                + " (" + kendaraan.getKodeKendaraan() + ")");
    }

    public void tampilkanDaftarKendaraan() {
        if (daftarKendaraan.isEmpty()) {
            System.out.println("[INFO] Belum ada kendaraan.");
            return;
        }
        System.out.println("\n=== DAFTAR ARMADA GODRIVE ===");
        for (int i = 0; i < daftarKendaraan.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarKendaraan.get(i).tampilInfo();
        }
    }

    public Kendaraan cariKendaraan(String kode) {
        for (Kendaraan kendaraan : daftarKendaraan) {
            if (kendaraan.getKodeKendaraan().equalsIgnoreCase(kode)) {
                return kendaraan;
            }
        }
        return null;
    }

    public void sewaKendaraan(String kode, int lamaSewa, boolean memberVip)
            throws KendaraanTidakTersedia {

        Kendaraan kendaraan = cariKendaraan(kode);

        if (kendaraan == null || !kendaraan.isTersedia()) {
            throw new KendaraanTidakTersedia(
                    "Kendaraan dengan kode " + kode + " gagal disewa. Alasan: Kendaraan sedang disewa atau tidak ditemukan!"
            );
        }

        if (!kendaraan.isTersedia()) {
            throw new KendaraanTidakTersedia(
                    "Kendaraan " + kendaraan.getNamaKendaraan() + " sedang disewa atau tidak tersedia."
            );
        }

        double biayaAwal = lamaSewa * kendaraan.getHargaSewaPerHari();
        double totalBiaya = kendaraan.hitungBiayaSewa(lamaSewa);
        double tambahan = totalBiaya - biayaAwal;
        double diskon = 0;

        if (memberVip) {
            diskon += totalBiaya * 0.10;
        }

        if (lamaSewa > 7) {
            diskon += totalBiaya * 0.05;
        }

        double totalAkhir = totalBiaya - diskon;

        kendaraan.setTersedia(false);

        System.out.println("\n===== TRANSAKSI SEWA GODRIVE =====");
        System.out.println("Kendaraan berhasil disewa.");
        System.out.println("Unit       : " + kendaraan.getNamaKendaraan()
                + " (" + kendaraan.getKodeKendaraan() + ")");
        System.out.println("Lama Sewa  : " + lamaSewa + " hari");
        System.out.println("Biaya Dasar: Rp" + String.format("%,.0f", biayaAwal));

        if (tambahan > 0) {
            System.out.println("Tambahan   : Rp" + String.format("%,.0f", tambahan));
        }

        if (diskon > 0) {
            System.out.println("Diskon     : Rp" + String.format("%,.0f", diskon));
        }

        System.out.println("----------------------------------");
        System.out.println("TOTAL BAYAR: Rp" + String.format("%,.0f", totalAkhir));
    }

    public void kembalikanKendaraan(String kode) {
        Kendaraan kendaraan = cariKendaraan(kode);

        if (kendaraan == null) {
            System.out.println("[ERROR] Kendaraan dengan kode " + kode + " tidak ditemukan.");
            return;
        }

        if (kendaraan.isTersedia()) {
            System.out.println("[INFO] Kendaraan ini memang sudah tersedia.");
            return;
        }

        kendaraan.setTersedia(true);

        System.out.println("[INFO] Kendaraan " + kendaraan.getNamaKendaraan()
                + " (" + kendaraan.getKodeKendaraan()
                + ") berhasil dikembalikan. Status: Tersedia.");
    }
}