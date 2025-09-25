public class Pesanan {
    private DetailPesanan[] daftarDetail;
    private int jumlahDetail;

    public Pesanan(int maxItem) {
        this.daftarDetail = new DetailPesanan[maxItem];
        this.jumlahDetail = 0;
    }

    public void tambahDetail(DetailPesanan detail) {
        if (jumlahDetail < daftarDetail.length) {
            this.daftarDetail[jumlahDetail] = detail;
            jumlahDetail++;
        }
    }

    public double hitungTotal() {
        double total = 0;
        for (int i = 0; i < jumlahDetail; i++) {
            total += daftarDetail[i].getSubtotal();
        }
        return total;
    }

    public String info() {
        String info = "";
        for (int i = 0; i < jumlahDetail; i++) {
            info += "  - " + daftarDetail[i].info() + "\n";
        }
        info += "--------------------------------------------------\n";
        info += String.format("  TOTAL BAYAR:                   Rp%,10.0f\n", hitungTotal());
        return info;
    }
}