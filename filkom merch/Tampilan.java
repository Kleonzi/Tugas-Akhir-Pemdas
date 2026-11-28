import java.util.ArrayList;

class Tampilan {
    public void tampilkanMenuUtama() {
        System.out.println("\n=== FILKOM MERCH STORE ===");
        System.out.println("1. Lihat Katalog");
        System.out.println("2. Pilih Barang ke Keranjang");
        System.out.println("3. Lihat & Kelola Keranjang");
        System.out.println("4. Checkout & Bayar");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }

    public void tampilkanKatalog(ArrayList<Produk> katalog) {
        System.out.println("\n--------------------------------------------------");
        System.out.printf("%-6s %-22s %-12s %-5s\n", "Kode", "Nama Produk", "Harga", "Stok");
        System.out.println("--------------------------------------------------");

        for (int i = 0; i < katalog.size(); i++) {
            Produk p = katalog.get(i);
            System.out.printf("%-6s %-22s Rp%,-10.0f %-5d\n",
                    p.getKode(),
                    p.getNama(),
                    p.getHarga(),
                    p.getStok());
        }

        System.out.println("--------------------------------------------------");
    }

    public void tampilkanKeranjang(Keranjang keranjang) {
        ArrayList<Produk> daftarProduk = keranjang.getDaftarProduk();
        ArrayList<Integer> daftarJumlah = keranjang.getDaftarJumlah();

        System.out.println("\n--- ISI KERANJANG ---");
        for (int i = 0; i < daftarProduk.size(); i++) {
            Produk p = daftarProduk.get(i);
            int jumlah = daftarJumlah.get(i);
            double subtotal = p.getHarga() * jumlah;

            System.out.printf("%d. %s (%dx) = Rp%,.0f\n",
                    (i + 1),
                    p.getNama(),
                    jumlah,
                    subtotal);
        }
        System.out.printf("Total Belanja: Rp%,.0f\n", keranjang.hitungTotal());
    }

    public void tampilkanStruk(String nama, String nim, Keranjang keranjang, double total, double bayar) {
        double kembalian = bayar - total;

        System.out.println("\n========= STRUK FILKOM MERCH =========");
        System.out.println("Pembeli : " + nama + " (" + nim + ")");
        tampilkanKeranjang(keranjang);
        System.out.println("--------------------------------------");
        System.out.printf("Total   : Rp%,.0f\n", total);
        System.out.printf("Tunai   : Rp%,.0f\n", bayar);
        System.out.printf("Kembali : Rp%,.0f\n", kembalian);
        System.out.println("Status  : LUNAS (Ambil di GKM FILKOM)");
        System.out.println("======================================\n");
        System.out.println("Terima kasih telah berbelanja!");
    }
}