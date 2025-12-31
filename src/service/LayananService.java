package service;

import database.KoneksiDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class LayananService implements CrudService {

    Scanner input = new Scanner(System.in);

    // ================= CREATE =================
    @Override
    public void tambah() {
        inputLayanan();
    }

    // METHOD ASLI (TETAP DIPAKAI)
    public void inputLayanan() {
        try {
            Connection conn = KoneksiDB.getConnection();

            System.out.println("\n=== INPUT LAYANAN ===");
            System.out.print("Nama Layanan : ");
            String nama = input.nextLine();

            System.out.print("Harga        : ");
            int harga = input.nextInt();
            input.nextLine();

            System.out.print("Kategori (grooming/hotel/tambahan): ");
            String kategori = input.nextLine();

            String sql = "INSERT INTO layanan (nama_layanan, harga, kategori) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setInt(2, harga);
            ps.setString(3, kategori);
            ps.executeUpdate();

            System.out.println("✔ Layanan berhasil ditambahkan");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= READ =================
    @Override
    public void tampil() {
        tampilLayanan();
    }

    // METHOD ASLI
    public void tampilLayanan() {
        try {
            Connection conn = KoneksiDB.getConnection();
            String sql = "SELECT * FROM layanan";
            ResultSet rs = conn.createStatement().executeQuery(sql);

            ArrayList<String> list = new ArrayList<>();

            System.out.println("\nID | Nama | Harga | Kategori");
            System.out.println("--------------------------------");
            while (rs.next()) {
                list.add(
                    rs.getInt("id_layanan") + " | " +
                    rs.getString("nama_layanan") + " | " +
                    rs.getInt("harga") + " | " +
                    rs.getString("kategori")
                );
            }

            for (String s : list) {
                System.out.println(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPDATE =================
    @Override
    public void ubah() {
        try {
            Connection conn = KoneksiDB.getConnection();

            System.out.print("ID Layanan : ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Nama Baru : ");
            String nama = input.nextLine();

            System.out.print("Harga Baru : ");
            int harga = input.nextInt();
            input.nextLine();

            System.out.print("Kategori Baru : ");
            String kategori = input.nextLine();

            String sql = """
                UPDATE layanan
                SET nama_layanan = ?, harga = ?, kategori = ?
                WHERE id_layanan = ?
            """;

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, nama);
            ps.setInt(2, harga);
            ps.setString(3, kategori);
            ps.setInt(4, id);
            ps.executeUpdate();

            System.out.println("✔ Layanan berhasil diubah");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= DELETE =================
    @Override
    public void hapus() {
        try {
            Connection conn = KoneksiDB.getConnection();

            System.out.print("ID Layanan : ");
            int id = input.nextInt();

            String sql = "DELETE FROM layanan WHERE id_layanan = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("✔ Layanan berhasil dihapus");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}






