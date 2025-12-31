package main;

import service.PelangganService;
import service.LayananService;
import service.TransaksiService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        PelangganService pelangganService = new PelangganService();
        LayananService layananService = new LayananService();
        TransaksiService transaksiService = new TransaksiService();

        System.out.println("===================================");
        System.out.println("       SISTEM PET GROOMING          ");
        System.out.println("===================================");
        System.out.print("Login sebagai (admin/kasir): ");
        String role = input.nextLine();

        int pilih;

        // ================= ADMIN =================
        if (role.equalsIgnoreCase("admin")) {
            do {
                System.out.println("\nLOGIN : ADMIN");
                System.out.println("1. Input Pelanggan & Hewan");
                System.out.println("2. Lihat Pelanggan & Hewan");
                System.out.println("3. Tambah Layanan");
                System.out.println("4. Lihat Layanan");
                System.out.println("5. Ubah Layanan");
                System.out.println("6. Hapus Layanan");
                System.out.println("0. Keluar");
                System.out.print("Pilih : ");
                pilih = input.nextInt();
                input.nextLine();

                switch (pilih) {
                    case 1 -> pelangganService.tambahPelangganDanHewan();
                    case 2 -> pelangganService.tampilPelangganDanHewan();
                    case 3 -> layananService.tambah();
                    case 4 -> layananService.tampil();
                    case 5 -> layananService.ubah();
                    case 6 -> layananService.hapus();
                    case 0 -> System.out.println("Keluar...");
                    default -> System.out.println("Menu tidak valid!");
                }

            } while (pilih != 0);
        }

        // ================= KASIR =================
        else if (role.equalsIgnoreCase("kasir")) {
            do {
                System.out.println("\nLOGIN : KASIR");
                System.out.println("1. Lihat Pelanggan & Hewan");
                System.out.println("2. Lihat Layanan");
                System.out.println("3. Transaksi");
                System.out.println("4. Riwayat Transaksi");
                System.out.println("0. Keluar");
                System.out.print("Pilih : ");
                pilih = input.nextInt();
                input.nextLine();

                switch (pilih) {
                    case 1 -> pelangganService.tampilPelangganDanHewan();
                    case 2 -> layananService.tampil();
                    case 3 -> transaksiService.transaksi();       // ✅ PET HOTEL ADA MTK
                    case 4 -> transaksiService.riwayatTransaksi();
                    case 0 -> System.out.println("Keluar...");
                    default -> System.out.println("Menu tidak valid!");
                }

            } while (pilih != 0);
        }

        else {
            System.out.println("Role tidak dikenali!");
        }

        input.close();
    }
}

























