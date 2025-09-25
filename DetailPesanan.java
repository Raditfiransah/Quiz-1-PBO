public class DetailPesanan {
    private MenuItem menu;
    private int jumlah;

    public DetailPesanan(MenuItem menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    public void setMenu(MenuItem menu) { this.menu = menu; }
    public MenuItem getMenu() { return menu; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public int getJumlah() { return jumlah; }

    public double getSubtotal() {
        return menu.getHarga() * jumlah;
    }

    public String info() {
        return String.format("%s  x%d  (Subtotal: Rp%,10.0f)", menu.info(), jumlah, getSubtotal());
    }
}