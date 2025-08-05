package com.mycompany.demo;

public class Diem {
    private String hoTen;
    private String maSV;
    private String maMonHoc;
    private String tenMonHoc;
    private String tenKhoa;
    private String tenChuyenNganh;
    private float diemSo;

    public Diem(String hoTen, String maSV, String maMonHoc, String tenMonHoc, String tenKhoa, String tenChuyenNganh, float diemSo) {
        this.hoTen = hoTen;
        this.maSV = maSV;
        this.maMonHoc = maMonHoc;
        this.tenMonHoc = tenMonHoc;
        this.tenKhoa = tenKhoa;
        this.tenChuyenNganh = tenChuyenNganh;
        this.diemSo = diemSo;
    }

    public String getHoTen() { return hoTen; }
    public String getMaSV() { return maSV; }
    public String getMaMonHoc() { return maMonHoc; }
    public String getTenMonHoc() { return tenMonHoc; }
    public String getTenKhoa() { return tenKhoa; }
    public String getTenChuyenNganh() { return tenChuyenNganh; }
    public float getDiemSo() { return diemSo; }
}
