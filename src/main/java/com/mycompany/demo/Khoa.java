package com.mycompany.demo;

public class Khoa {
    private String maKhoa;
    private String tenKhoa;
    private String dienThoai;
    private String diaChi;

    public Khoa(String maKhoa, String tenKhoa, String dienThoai, String diaChi) {
        this.maKhoa = maKhoa;
        this.tenKhoa = tenKhoa;
        this.dienThoai = dienThoai;
        this.diaChi = diaChi;
    }

    public Khoa() {
    }

    public String getMaKhoa() { return maKhoa; }
    public String getTenKhoa() { return tenKhoa; }
    public String getDienThoai() { return dienThoai; }
    public String getDiaChi() { return diaChi; }

    public void setMaKhoa(String maKhoa) { this.maKhoa = maKhoa; }
    public void setTenKhoa(String tenKhoa) { this.tenKhoa = tenKhoa; }
    public void setDienThoai(String dienThoai) { this.dienThoai = dienThoai; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
}
