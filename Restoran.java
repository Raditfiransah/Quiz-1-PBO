public class Restoran {
    private String nama;
    private Meja[] daftarMeja;

    public Restoran(String nama, int jumlahMeja) {
        this.nama = nama;
        this.daftarMeja = new Meja[jumlahMeja];
        for (int i = 0; i < jumlahMeja; i++) {
            this.daftarMeja[i] = new Meja(i + 1);
        }
    }

    public void setNama(String nama) { this.nama = nama; }
    public String getNama() { return nama; }
    public Meja[] getDaftarMeja() { return daftarMeja; }

    public void setPesananMeja(int nomorMeja, Pesanan pesanan) {
        if (nomorMeja > 0 && nomorMeja <= daftarMeja.length) {
            daftarMeja[nomorMeja - 1].setPesanan(pesanan);
        }
    }

    public String info() {
        String info = "======= MONITORING RESTORAN " + nama.toUpperCase() + " =======\n\n";
        for (Meja meja : daftarMeja) {
            info += meja.info(); // Memanggil info() dari setiap objek Meja
        }
        return info;
    }
}