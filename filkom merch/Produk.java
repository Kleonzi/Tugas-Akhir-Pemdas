import java.util.ArrayList;

class Produk {
    private String kode;
    private String nama;
    private double harga;
    private int stok;

    private static ArrayList<Produk> katalog = new ArrayList<Produk>();

    public Produk() {
        katalog.add(new Produk("FM01", "Workshirt FILKOM", 145000, 15));
        katalog.add(new Produk("FM02", "Hoodie FILKOM", 185000, 10));
        katalog.add(new Produk("FM03", "Lanyard FILKOM", 25000, 40));
        katalog.add(new Produk("FM04", "Tote Bag FILKOM", 45000, 25));
        katalog.add(new Produk("FM05", "Sticker Pack IT", 15000, 50));
    }

    // Constructor berparameter untuk membuat objek satuan produk
    public Produk(String kode, String nama, double harga, int stok) {
        this.kode = kode;
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void kurangiStok(int jumlah) {
        this.stok = this.stok - jumlah;
    }

    public static ArrayList<Produk> getKatalog() {
        return katalog;
    }

    public static Produk cariProduk(String kodeDicari) {
        for (int i = 0; i < katalog.size(); i++) {
            Produk produkSaatIni = katalog.get(i);
            if (produkSaatIni.getKode().equalsIgnoreCase(kodeDicari)) {
                return produkSaatIni;
            }
        }
        return null;
    }
}