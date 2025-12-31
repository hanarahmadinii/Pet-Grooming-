package service;

import database.KoneksiDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class PelangganService {

    Scanner input = new Scanner(System.in);

    // ================= INPUT PELANGGAN + HEWAN =================
    public void tambahPelangganDanHewan() {
        try {
            Connection conn = KoneksiDB.getConnection();

            System.out.println("\n=== INPUT PELANGGAN & HEWAN ===");
            System.out.print("Nama Pelanggan : ");
            String nama = input.nextLine();

            System.out.print("No HP          : ");
            String hp = input.nextLine();

            String sqlPelanggan = "INSERT INTO pelanggan (nama, no_hp) VALUES (?, ?)";
            PreparedStatement psP = conn.prepareStatement(sqlPelanggan, PreparedStatement.RETURN_GENERATED_KEYS);
            psP.setString(1, nama);
            psP.setString(2, hp);
            psP.executeUpdate();

            ResultSet rs = psP.getGeneratedKeys();
            int idPelanggan = 0;
            if (rs.next()) idPelanggan = rs.getInt(1);

            System.out.print("Nama Hewan     : ");
            String namaHewan = input.nextLine();

            System.out.print("Jenis Hewan    : ");
            String jenis = input.nextLine();

            String sqlHewan = "INSERT INTO hewan (nama, jenis, id_pelanggan) VALUES (?, ?, ?)";
            PreparedStatement psH = conn.prepareStatement(sqlHewan);
            psH.setString(1, namaHewan);
            psH.setString(2, jenis);
            psH.setInt(3, idPelanggan);
            psH.executeUpdate();

            System.out.println("✅ Pelanggan & Hewan berhasil ditambahkan");

        } catch (Exception e) {
            System.out.println("❌ Gagal input pelanggan & hewan");
            e.printStackTrace();
        }
    }

    public void tampilPelangganDanHewan() {
        try {
            Connection conn = KoneksiDB.getConnection();

            String sql = """
                SELECT p.id_pelanggan, p.nama, p.no_hp, h.nama AS hewan, h.jenis
                FROM pelanggan p
                JOIN hewan h ON p.id_pelanggan = h.id_pelanggan
            """;

            ResultSet rs = conn.createStatement().executeQuery(sql);

            System.out.println("\nID | Nama | No HP | Hewan | Jenis");
            System.out.println("-----------------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id_pelanggan") + " | " +
                        rs.getString("nama") + " | " +
                        rs.getString("no_hp") + " | " +
                        rs.getString("hewan") + " | " +
                        rs.getString("jenis")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ Gagal menampilkan data");
            e.printStackTrace();
        }
    }
}








