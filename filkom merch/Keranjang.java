import java.util.ArrayList;

class Keranjang {
    private ArrayList<Produk> daftarProduk;
    private ArrayList<Integer> daftarJumlah;

    public Keranjang() {
        daftarProduk = new ArrayList<Produk>();
        daftarJumlah = new ArrayList<Integer>();
    }

    public void tambahProduk(Produk produk, int jumlah) {
        daftarProduk.add(produk);
        daftarJumlah.add(jumlah);
    }

    public boolean hapusProduk(int nomorUrut) {
        int indeks = nomorUrut - 1;
        if (indeks >= 0 && indeks < daftarProduk.size()) {
            daftarProduk.remove(indeks);
            daftarJumlah.remove(indeks);
            return true;
        } else {
            return false;
        }
    }

    public ArrayList<Produk> getDaftarProduk() {
        return daftarProduk;
    }

    public ArrayList<Integer> getDaftarJumlah() {
        return daftarJumlah;
    }

    public double hitungTotal() {
        double total = 0;
        for (int i = 0; i < daftarProduk.size(); i++) {
            Produk produk = daftarProduk.get(i);
            int jumlah = daftarJumlah.get(i);
            total = total + (produk.getHarga() * jumlah);
        }
        return total;
    }

    public void kosongkan() {
        daftarProduk.clear();
        daftarJumlah.clear();
    }

    public boolean isEmpty() {
        return daftarProduk.isEmpty();
    }
}