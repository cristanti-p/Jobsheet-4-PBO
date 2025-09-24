import java.util.ArrayList;

public class Transaksi {
    private String idTransaksi;
    private ArrayList<Produk> daftarProduk;

    public Transaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
        this.daftarProduk = new ArrayList<>();
    }

    public void tambahProduk(Produk p) {
        daftarProduk.add(p);
    }

    public void tampilkanDetail() {
        System.out.println("=== Transaksi ID: " + idTransaksi + " ===");
        double total = 0;
        for (Produk p : daftarProduk) {
            p.tampilkanInfo();
            total += p.getHarga();
        }
        System.out.println("Total Bayar: Rp" + total);
        System.out.println();
    }
}
