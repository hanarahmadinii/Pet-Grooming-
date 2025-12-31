package model;

import java.time.LocalDate;

public class Transaksi {
    public LocalDate tanggal;
    public int totalBayar;
    public int idPelanggan;
    public int idHewan;
    public int idLayanan;

    public Transaksi(int totalBayar, int idPelanggan, int idHewan, int idLayanan) {
        this.tanggal = LocalDate.now();
        this.totalBayar = totalBayar;
        this.idPelanggan = idPelanggan;
        this.idHewan = idHewan;
        this.idLayanan = idLayanan;
    }
}




