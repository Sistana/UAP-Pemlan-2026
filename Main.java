import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GoDrive sistem = new GoDrive();

        boolean jalan = true;

        while (jalan) {
            System.out.println("\n====== MENU GO DRIVE RENTAL SYSTEM ======");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Daftar Armada");
            System.out.println("3. Sewa Kendaraan");
            System.out.println("4. Kembalikan Kendaraan");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan;

            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Pilihan harus berupa angka.");
                continue;
            }

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
                    String jenis = input.nextLine();

                    System.out.print("Masukkan kode kendaraan: ");
                    String kode = input.nextLine();

                    System.out.print("Masukkan nama kendaraan: ");
                    String nama = input.nextLine();

                    System.out.print("Masukkan harga sewa per hari: ");
                    double harga;

                    try {
                        harga = Double.parseDouble(input.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Harga harus berupa angka.");
                        break;
                    }

                    if (jenis.equalsIgnoreCase("mobil")) {
                        System.out.print("Masukkan jumlah kursi: ");
                        int kursi;

                        try {
                            kursi = Integer.parseInt(input.nextLine());
                        } catch (NumberFormatException e) {
                            System.out.println("[ERROR] Jumlah kursi harus berupa angka.");
                            break;
                        }

                        sistem.tambahKendaraan(new Mobil(kode, nama, harga, kursi));

                    } else if (jenis.equalsIgnoreCase("motor")) {
                        System.out.print("Masukkan jenis transmisi: ");
                        String transmisi = input.nextLine();

                        sistem.tambahKendaraan(new Motor(kode, nama, harga, transmisi));

                    } else {
                        System.out.println("[ERROR] Jenis kendaraan hanya boleh mobil atau motor.");
                    }
                    break;

                case 2:
                    sistem.tampilkanDaftarKendaraan();
                    break;

                case 3:
                    System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
                    String kodeSewa = input.nextLine();

                    System.out.print("Masukkan durasi sewa dalam hari: ");
                    int lamaSewa;

                    try {
                        lamaSewa = Integer.parseInt(input.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("[ERROR] Lama sewa harus berupa angka.");
                        break;
                    }

                    if (lamaSewa <= 0) {
                        System.out.println("[ERROR] Lama sewa harus lebih dari 0.");
                        break;
                    }

                    System.out.print("Apakah Anda member VIP? (y/n): ");
                    String jawabVip = input.nextLine();
                    boolean memberVip = jawabVip.equalsIgnoreCase("y");

                    try {
                        sistem.sewaKendaraan(kodeSewa, lamaSewa, memberVip);
                    } catch (KendaraanTidakTersedia e) {
                        e.printStackTrace();
                    }
                    break;

                case 4:
                    System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
                    String kodeKembali = input.nextLine();

                    sistem.kembalikanKendaraan(kodeKembali);
                    break;

                case 5:
                    jalan = false;
                    System.out.println("Terima kasih telah menggunakan sistem GoDrive.");
                    break;

                default:
                    System.out.println("[ERROR] Menu tidak tersedia.");
            }
        }

        input.close();
    }
}