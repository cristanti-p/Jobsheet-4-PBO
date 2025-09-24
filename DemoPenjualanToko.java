public class DemoPenjualanToko {
    public static void main(String[] args) {
        // Membuat produk
        Produk p1 = new Produk("Buku Tulis", 5000);
        Produk p2 = new Produk("Pensil", 3000);
        Produk p3 = new Produk("Penghapus", 2000);

        // Membuat transaksi pertama
        Transaksi t1 = new Transaksi("T001");
        t1.tambahProduk(p1);
        t1.tambahProduk(p2);

        // Membuat transaksi kedua
        Transaksi t2 = new Transaksi("T002");
        t2.tambahProduk(p2);
        t2.tambahProduk(p3);

        // Membuat pelanggan
        Pelanggan pelanggan = new Pelanggan("Andi");
        pelanggan.tambahTransaksi(t1);
        pelanggan.tambahTransaksi(t2);

        // Menampilkan riwayat transaksi pelanggan
        pelanggan.tampilkanRiwayat();
    }
}
