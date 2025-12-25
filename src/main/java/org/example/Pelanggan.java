package org.example;

import java.time.LocalDate;

public class Pelanggan {
    private String id;
    private String nama;
    private String golongan;
    private int pemakaian;
    private double totalTagihan;
    private LocalDate tanggal;

    public Pelanggan(String id, String nama, String golongan, int pemakaian, LocalDate tanggal) {
        this.setId(id);
        this.setNama(nama);
        this.setGolongan(golongan);
        this.setPemakaian(pemakaian);
        this.setTanggal(tanggal);
        this.setTotalTagihan(hitungTagihan(golongan, pemakaian));
    }

    public static double hitungTagihan(String gol, int kwh) {
        double tarif = gol.equals("R1") ? 1352 : (gol.equals("R2") ? 1444 : 1699);
        return tarif * kwh;
    }



    public String toCSV() {
        return getId() + "," + getNama() + "," + getGolongan() + "," + getPemakaian() + "," + getTotalTagihan() + "," + getTanggal();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getGolongan() {
        return golongan;
    }

    public void setGolongan(String golongan) {
        this.golongan = golongan;
    }

    public int getPemakaian() {
        return pemakaian;
    }

    public void setPemakaian(int pemakaian) {
        this.pemakaian = pemakaian;
    }

    public double getTotalTagihan() {
        return totalTagihan;
    }

    public void setTotalTagihan(double totalTagihan) {
        this.totalTagihan = totalTagihan;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }
}