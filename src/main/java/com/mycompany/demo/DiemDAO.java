package com.mycompany.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DiemDAO {

    public List<Diem> getAllDiemInfo() {
        List<Diem> diemList = new ArrayList<>();
        String sql = "SELECT sv.HoTen, bd.MaSV, bd.MaMonHoc, mh.TenMonHoc, k.TenKhoa, cn.TenChuyenNganh, bd.DiemSo " +
                     "FROM BangDiem bd " +
                     "JOIN SinhVien sv ON bd.MaSV = sv.MaSV " +
                     "JOIN MonHoc mh ON bd.MaMonHoc = mh.MaMonHoc " +
                     "JOIN ChuyenNganh cn ON sv.MaChuyenNganh = cn.MaChuyenNganh " +
                     "JOIN Khoa k ON mh.MaKhoa = k.MaKhoa";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String hoTen = rs.getString("HoTen");
                String maSV = rs.getString("MaSV");
                String maMonHoc = rs.getString("MaMonHoc");
                String tenMonHoc = rs.getString("TenMonHoc");
                String tenKhoa = rs.getString("TenKhoa");
                String tenChuyenNganh = rs.getString("TenChuyenNganh");
                float diemSo = rs.getFloat("DiemSo");

                Diem diem = new Diem(hoTen, maSV, maMonHoc, tenMonHoc, tenKhoa, tenChuyenNganh, diemSo);
                diemList.add(diem);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi khi tải dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return diemList;
    }

    public boolean themDiem(String maSV, String maMonHoc, float diemSo) {
        String sql = "INSERT INTO BangDiem (MaSV, MaMonHoc, DiemSo) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, maSV);
            pstmt.setString(2, maMonHoc);
            pstmt.setFloat(3, diemSo);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                JOptionPane.showMessageDialog(null, "Lỗi: Sinh viên này đã có điểm của môn học này.", "Lỗi Trùng Dữ Liệu", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi khi thêm điểm: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }

    public boolean suaDiem(String maSV, String maMonHoc, float diemSo) {
        String sql = "UPDATE BangDiem SET DiemSo = ? WHERE MaSV = ? AND MaMonHoc = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setFloat(1, diemSo);
            pstmt.setString(2, maSV);
            pstmt.setString(3, maMonHoc);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi cập nhật điểm: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean xoaDiem(String maSV, String maMonHoc) {
        String sql = "DELETE FROM BangDiem WHERE MaSV = ? AND MaMonHoc = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, maSV);
            pstmt.setString(2, maMonHoc);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi xóa điểm: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public List<Diem> timDiemTheoMaSV(String maSVTamThoi) {
        List<Diem> danhSachDiem = new ArrayList<>();
        String sql = "SELECT sv.HoTen, bd.MaSV, bd.MaMonHoc, mh.TenMonHoc, k.TenKhoa, cn.TenChuyenNganh, bd.DiemSo " +
                     "FROM BangDiem bd " +
                     "JOIN SinhVien sv ON bd.MaSV = sv.MaSV " +
                     "JOIN MonHoc mh ON bd.MaMonHoc = mh.MaMonHoc " +
                     "JOIN ChuyenNganh cn ON sv.MaChuyenNganh = cn.MaChuyenNganh " +
                     "JOIN Khoa k ON cn.MaKhoa = k.MaKhoa " +
                     "WHERE sv.MaSV LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + maSVTamThoi + "%");

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    String hoTen = rs.getString("HoTen");
                    String maSV = rs.getString("MaSV");
                    String maMonHoc = rs.getString("MaMonHoc");
                    String tenMonHoc = rs.getString("TenMonHoc");
                    String tenKhoa = rs.getString("TenKhoa");
                    String tenChuyenNganh = rs.getString("TenChuyenNganh");
                    float diemSo = rs.getFloat("DiemSo");

                    Diem diem = new Diem(hoTen, maSV, maMonHoc, tenMonHoc, tenKhoa, tenChuyenNganh, diemSo);
                    danhSachDiem.add(diem);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi khi tìm kiếm dữ liệu: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
        }
        return danhSachDiem;
    }

    public List<Diem> layTatCaThongTinDiem() {
        List<Diem> danhSachDiem = new ArrayList<>();
        String sql = "SELECT sv.HoTen, bd.MaSV, bd.MaMonHoc, mh.TenMonHoc, k.TenKhoa, cn.TenChuyenNganh, bd.DiemSo " +
                     "FROM BangDiem bd " +
                     "JOIN SinhVien sv ON bd.MaSV = sv.MaSV " +
                     "JOIN MonHoc mh ON bd.MaMonHoc = mh.MaMonHoc " +
                     "JOIN ChuyenNganh cn ON sv.MaChuyenNganh = cn.MaChuyenNganh " +
                     "JOIN Khoa k ON cn.MaKhoa = k.MaKhoa";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                String hoTen = rs.getString("HoTen");
                String maSV = rs.getString("MaSV");
                String maMonHoc = rs.getString("MaMonHoc");
                String tenMonHoc = rs.getString("TenMonHoc");
                String tenKhoa = rs.getString("TenKhoa");
                String tenChuyenNganh = rs.getString("TenChuyenNganh");
                float diemSo = rs.getFloat("DiemSo");

                Diem diem = new Diem(hoTen, maSV, maMonHoc, tenMonHoc, tenKhoa, tenChuyenNganh, diemSo);
                danhSachDiem.add(diem);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi khi tải dữ liệu: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
        }
        return danhSachDiem;
    }
}
