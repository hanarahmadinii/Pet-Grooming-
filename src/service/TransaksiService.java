package service;

import database.KoneksiDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class TransaksiService {

    public void transaksi() {
        try {
            Scanner input = new Scanner(System.in);
            Connection conn = KoneksiDB.getConnection();

            System.out.println("\n=== TRANSAKSI ===");
            System.out.print("ID Pelanggan : ");
            int idPelanggan = input.nextInt();

            System.out.print("ID Hewan     : ");
            int idHewan = input.nextInt();

            System.out.print("ID Layanan   : ");
            int idLayanan = input.nextInt();

            int harga = 0;
            String kategori = "";

            String q = "SELECT harga, kategori FROM layanan WHERE id_layanan = ?";
            PreparedStatement ps = conn.prepareStatement(q);
            ps.setInt(1, idLayanan);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                harga = rs.getInt("harga");
                kategori = rs.getString("kategori");
            } else {
                System.out.println("❌ Layanan tidak ditemukan!");
                return;
            }

            int total = harga;

            if (kategori.equalsIgnoreCase("hotel")) {
                System.out.print("Jumlah hari menginap: ");
                int hari = input.nextInt();
                total = harga * hari;
            }

            String insert = """
                INSERT INTO transaksi
                (tanggal, total_bayar, id_pelanggan, id_hewan, id_layanan)
                VALUES (CURDATE(), ?, ?, ?, ?)
            """;

            PreparedStatement ins = conn.prepareStatement(insert);
            ins.setInt(1, total);
            ins.setInt(2, idPelanggan);
            ins.setInt(3, idHewan);
            ins.setInt(4, idLayanan);
            ins.executeUpdate();

            System.out.println("✔ Transaksi berhasil | Total Bayar: " + total);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void riwayatTransaksi() {
        try {
            Connection conn = KoneksiDB.getConnection();
            String sql = "SELECT * FROM transaksi";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\nID | Tanggal | Total | Pelanggan | Hewan | Layanan");
            System.out.println("--------------------------------------------------");
            while (rs.next()) {
                System.out.println(
                        rs.getInt("id_transaksi") + " | " +
                        rs.getDate("tanggal") + " | " +
                        rs.getInt("total_bayar") + " | " +
                        rs.getInt("id_pelanggan") + " | " +
                        rs.getInt("id_hewan") + " | " +
                        rs.getInt("id_layanan")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}














