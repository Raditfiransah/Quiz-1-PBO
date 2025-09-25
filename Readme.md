# UML Sistem Pemesanan Restoran Digital

## Deskripsi
Dokumen ini dibuat untuk memodelkan proses pemesanan pada restoran dalam bentuk diagram UML. Model ini berfungsi sebagai representasi visual hubungan antar entitas dalam sistem, sehingga memudahkan pemahaman alur bisnis sebelum dilakukan implementasi ke dalam kode program maupun basis data.

## Tujuan
Pembuatan UML ini memiliki beberapa tujuan utama:
1. **Visualisasi Relasi Entitas**  
   Menunjukkan hubungan antar entitas seperti *Restoran*, *Meja*, *Pesanan*, *DetailPesanan*, dan *MenuItem* secara jelas dan terstruktur.
   
2. **Penegasan Konsep "Has-A"**  
   Menggunakan relasi *aggregation* dan *composition* untuk membedakan entitas yang dapat berdiri sendiri dengan entitas yang keberadaannya bergantung pada entitas lain.
   
3. **Analisis Kebutuhan Sistem**  
   Memberikan gambaran yang lebih mudah dipahami oleh developer maupun stakeholder, serta mengurangi risiko salah tafsir dalam pengembangan sistem.

4. **Efisiensi Pengembangan**  
   Menjadi blueprint dalam pembangunan sistem digital, sehingga proses implementasi dapat dilakukan secara lebih konsisten, terstruktur, dan mudah dikembangkan.

## Relasi Antar Entitas
- **Restoran ◇── Meja** (*aggregation*)  
  Restoran memiliki banyak meja, namun meja tetap dapat eksis meskipun restoran tidak ada.  

- **Restoran ◇── MenuItem** (*aggregation*)  
  Restoran memiliki daftar menu, namun menu item tetap dapat ada secara independen.  

- **Meja ⬤── Pesanan** (*composition*)  
  Meja dapat memiliki pesanan, dan pesanan akan hilang apabila meja dihapus.  

- **Pesanan ⬤── DetailPesanan** (*composition*)  
  Pesanan terdiri dari banyak detail pesanan, dan detail tersebut akan hilang jika pesanan dihapus.  

- **DetailPesanan ── MenuItem** (*association*)  
  Detail pesanan merujuk pada menu item yang dipilih, tetapi menu item tetap eksis meskipun detail pesanan dihapus.

## Kesimpulan
Model UML Sistem Pemesanan Restoran Digital ini membantu menggambarkan alur utama pemesanan pada restoran, mulai dari penyediaan meja dan daftar menu hingga pencatatan pesanan beserta detailnya. Dengan adanya model ini, proses implementasi sistem dapat dilakukan secara lebih terarah, jelas, dan sesuai dengan kebutuhan bisnis restoran.
