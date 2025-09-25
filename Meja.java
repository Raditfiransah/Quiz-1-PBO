public class Meja {
    private int nomorMeja;
    private Pesanan pesanan;

    public Meja(int nomorMeja) {
        this.nomorMeja = nomorMeja;
        this.pesanan = null;
    }

    public void setNomorMeja(int nomorMeja) { this.nomorMeja = nomorMeja; }
    public int getNomorMeja() { return nomorMeja; }
    public void setPesanan(Pesanan pesanan) { this.pesanan = pesanan; }
    public Pesanan getPesanan() { return pesanan; }

    public String info() {
        String info = "================ MEJA " + nomorMeja + " ================\n";
        if (pesanan != null) {
            info += "Status: Terisi\n";
            info += "Detail Pesanan:\n";
            info += pesanan.info(); // Memanggil info() dari objek Pesanan
        } else {
            info += "Status: Kosong\n";
        }
        info += "========================================\n";
        return info;
    }
}