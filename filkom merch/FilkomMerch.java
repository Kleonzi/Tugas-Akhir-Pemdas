import java.util.ArrayList;
import java.util.Scanner;

public class FilkomMerch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        new Produk();
        Keranjang keranjang = new Keranjang();
        Tampilan tampilan = new Tampilan();

        int menu;
        do {
            tampilan.tampilkanMenuUtama();
            menu = Integer.parseInt(input.nextLine());

            switch (menu) {
                case 1:
                    tampilan.tampilkanKatalog(Produk.getKatalog());
                    break;

                case 2:
                    while (true) {
                        tampilan.tampilkanKatalog(Produk.getKatalog());
                        System.out.print("Masukkan Kode Produk (atau ketik 0 untuk selesai): ");
                        String kode = input.nextLine();

                        if (kode.equals("0")) {
                            System.out.println("Selesai memilih barang.");
                            break;
                        }

                        Produk produkDipilih = Produk.cariProduk(kode);
                        if (produkDipilih == null) {
                            System.out.println("Produk tidak ditemukan. Silakan masukkan kode yang benar!");
                            continue;
                        }

                        System.out.print("Jumlah beli: ");
                        int jumlahBeli = Integer.parseInt(input.nextLine());

                        if (jumlahBeli > 0 && jumlahBeli <= produkDipilih.getStok()) {
                            keranjang.tambahProduk(produkDipilih, jumlahBeli);
                            System.out.println("Berhasil ditambahkan ke keranjang!");
                        } else {
                            System.out.println("Jumlah tidak valid atau stok kurang.");
                        }
                    }
                    break;

                case 3:
                    if (keranjang.isEmpty()) {
                        System.out.println("Keranjang masih kosong.");
                    } else {
                        tampilan.tampilkanKeranjang(keranjang);
                        System.out.print("Ketik nomor item untuk dihapus (atau 0 untuk kembali): ");
                        int nomorHapus = Integer.parseInt(input.nextLine());

                        if (nomorHapus != 0) {
                            boolean terhapus = keranjang.hapusProduk(nomorHapus);
                            if (terhapus) {
                                System.out.println("Item berhasil dihapus dari keranjang.");
                            } else {
                                System.out.println("Nomor item tidak valid.");
                            }
                        }
                    }
                    break;

                case 4:
                    if (keranjang.isEmpty()) {
                        System.out.println("Keranjang masih kosong.");
                    } else {
                        System.out.print("Nama Pembeli: ");
                        String nama = input.nextLine();

                        System.out.print("NIM         : ");
                        String nim = input.nextLine();

                        double totalBayar = keranjang.hitungTotal();
                        double uangBayar = 0;

                        while (uangBayar < totalBayar) {
                            System.out.printf("Total Bayar: Rp%,.0f\n", totalBayar);
                            System.out.print("Masukkan uang pembayaran (Rp): ");
                            uangBayar = Double.parseDouble(input.nextLine());

                            if (uangBayar < totalBayar) {
                                System.out.println("Uang pembayaran kurang! Silakan masukkan nominal yang cukup.\n");
                            }
                        }

                        ArrayList<Produk> produkDibeli = keranjang.getDaftarProduk();
                        ArrayList<Integer> jumlahDibeli = keranjang.getDaftarJumlah();
                        for (int i = 0; i < produkDibeli.size(); i++) {
                            produkDibeli.get(i).kurangiStok(jumlahDibeli.get(i));
                        }

                        // Cetak struk dan akhiri program
                        tampilan.tampilkanStruk(nama, nim, keranjang, totalBayar, uangBayar);
                        keranjang.kosongkan();
                        menu = 0;
                    }
                    break;

                case 0:
                    System.out.println("Terima kasih telah berbelanja!");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
                    break;
            }
        } while (menu != 0);
    }
}