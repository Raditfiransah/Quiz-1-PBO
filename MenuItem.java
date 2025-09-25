public class MenuItem {
    private String nama;
    private double harga;

    public MenuItem(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public void setNama(String nama) { this.nama = nama; }
    public String getNama() { return nama; }
    public void setHarga(double harga) { this.harga = harga; }
    public double getHarga() { return harga; }

    public String info() {
        return String.format("%-20s Rp%,10.0f", nama, harga);
    }
}