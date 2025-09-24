import java.util.ArrayList;

class Pelanggan {
    private String nama;
    private ArrayList<Transaksi> daftarTransaksi = new ArrayList<>();

    public Pelanggan(String nama) {
        this.nama = nama;
    }

    public void tambahTransaksi(Transaksi t) {
        daftarTransaksi.add(t);
    }

    public void tampilkanRiwayat() {
        System.out.println("Riwayat Transaksi Pelanggan: " + nama);
        if (daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
        } else {
            for (Transaksi t : daftarTransaksi) {
                t.tampilkanDetail();
            }
        }
    }
}