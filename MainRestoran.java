public class MainRestoran {
    public static void main(String[] args) {
        MenuItem nasiGoreng = new MenuItem("Nasi Goreng Spesial", 25000);
        MenuItem sateAyam = new MenuItem("Sate Ayam", 20000);
        MenuItem esTeh = new MenuItem("Es Teh Manis", 5000);

        Restoran restoran = new Restoran("Gemini Food", 5);

        Pesanan pesananMeja3 = new Pesanan(10);
        pesananMeja3.tambahDetail(new DetailPesanan(nasiGoreng, 2));
        pesananMeja3.tambahDetail(new DetailPesanan(sateAyam, 1));
        pesananMeja3.tambahDetail(new DetailPesanan(esTeh, 3));

        restoran.setPesananMeja(3, pesananMeja3);

        System.out.println(restoran.info());
    }
}