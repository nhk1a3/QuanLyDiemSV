package com.mycompany.demo;

public class ChuyenNganh {
    private String maChuyenNganh;
    private String tenChuyenNganh;
    private String maKhoa;

    public ChuyenNganh(String maChuyenNganh, String tenChuyenNganh, String maKhoa) {
        this.maChuyenNganh = maChuyenNganh;
        this.tenChuyenNganh = tenChuyenNganh;
        this.maKhoa = maKhoa;
    }

    public ChuyenNganh() {
    }

    public String getMaChuyenNganh() { return maChuyenNganh; }
    public String getTenChuyenNganh() { return tenChuyenNganh; }
    public String getMaKhoa() { return maKhoa; }

    public void setMaChuyenNganh(String maChuyenNganh) { this.maChuyenNganh = maChuyenNganh; }
    public void setTenChuyenNganh(String tenChuyenNganh) { this.tenChuyenNganh = tenChuyenNganh; }
    public void setMaKhoa(String maKhoa) { this.maKhoa = maKhoa; }
}
