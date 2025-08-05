package com.mycompany.demo;

public class MonHoc {
    private String maMonHoc;
    private String tenMonHoc;
    private int soTinChi;
    private String maKhoa;

    public MonHoc(String maMonHoc, String tenMonHoc, int soTinChi, String maKhoa) {
        this.maMonHoc = maMonHoc;
        this.tenMonHoc = tenMonHoc;
        this.soTinChi = soTinChi;
        this.maKhoa = maKhoa;
    }

    public MonHoc() {}

    public String getMaMonHoc() { return maMonHoc; }
    public String getTenMonHoc() { return tenMonHoc; }
    public int getSoTinChi() { return soTinChi; }
    public String getMaKhoa() { return maKhoa; }

    public void setMaMonHoc(String maMonHoc) { this.maMonHoc = maMonHoc; }
    public void setTenMonHoc(String tenMonHoc) { this.tenMonHoc = tenMonHoc; }
    public void setSoTinChi(int soTinChi) { this.soTinChi = soTinChi; }
    public void setMaKhoa(String maKhoa) { this.maKhoa = maKhoa; }
}
