public abstract class Kendaraan {
    protected String kodeKendaraan;
    protected String namaKendaraan;
    protected double hargaSewaPerHari;
    protected boolean tersedia;

    public Kendaraan(String kodeKendaraan, String namaKendaraan, double hargaSewaPerHari) {
        this.kodeKendaraan = kodeKendaraan;
        this.namaKendaraan = namaKendaraan;
        this.hargaSewaPerHari = hargaSewaPerHari;
        this.tersedia = true; 
    }

    public String getKodeKendaraan() {
        return kodeKendaraan;
    }

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public double getHargaSewaPerHari() {
        return hargaSewaPerHari;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public abstract double hitungBiayaSewa(int lamaSewa);

    public abstract void tampilInfo();
    
}
