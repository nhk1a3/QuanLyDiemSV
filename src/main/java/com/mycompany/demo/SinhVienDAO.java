package com.mycompany.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import java.sql.Date;

public class SinhVienDAO {

    public List<SinhVien> layTatCaSinhVien() {
        List<SinhVien> dsSinhVien = new ArrayList<>();
        String sql = "SELECT * FROM SinhVien";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                SinhVien sv = new SinhVien(
                    rs.getString("MaSV"),
                    rs.getString("HoTen"),
                    rs.getDate("NgaySinh"),
                    rs.getString("GioiTinh"),
                    rs.getString("Email"),
                    rs.getString("SoDienThoai"),
                    rs.getString("DiaChi"),
                    rs.getString("MaChuyenNganh")
                );
                dsSinhVien.add(sv);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi tải dữ liệu sinh viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return dsSinhVien;
    }

    public List<String> layDanhSachChuyenNganh() {
        List<String> dsChuyenNganh = new ArrayList<>();
        String sql = "SELECT MaChuyenNganh, TenChuyenNganh FROM ChuyenNganh";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                dsChuyenNganh.add(rs.getString("TenChuyenNganh") + " (" + rs.getString("MaChuyenNganh") + ")");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi tải danh sách chuyên ngành: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return dsChuyenNganh;
    }

    public boolean themSinhVien(SinhVien sv) {
        String sql = "INSERT INTO SinhVien(MaSV, HoTen, NgaySinh, GioiTinh, Email, SoDienThoai, DiaChi, MaChuyenNganh) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, sv.getMaSV());
            pstmt.setString(2, sv.getHoTen());
            pstmt.setDate(3, new Date(sv.getNgaySinh().getTime()));
            pstmt.setString(4, sv.getGioiTinh());
            pstmt.setString(5, sv.getEmail());
            pstmt.setString(6, sv.getSoDienThoai());
            pstmt.setString(7, sv.getDiaChi());
            pstmt.setString(8, sv.getMaChuyenNganh());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi thêm sinh viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean suaSinhVien(SinhVien sv) {
        String sql = "UPDATE SinhVien SET HoTen = ?, NgaySinh = ?, GioiTinh = ?, Email = ?, SoDienThoai = ?, DiaChi = ?, MaChuyenNganh = ? WHERE MaSV = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, sv.getHoTen());
            pstmt.setDate(2, new Date(sv.getNgaySinh().getTime()));
            pstmt.setString(3, sv.getGioiTinh());
            pstmt.setString(4, sv.getEmail());
            pstmt.setString(5, sv.getSoDienThoai());
            pstmt.setString(6, sv.getDiaChi());
            pstmt.setString(7, sv.getMaChuyenNganh());
            pstmt.setString(8, sv.getMaSV());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi cập nhật sinh viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean xoaSinhVien(String maSV) {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            String sqlDeleteDiem = "DELETE FROM BangDiem WHERE MaSV = ?";
            try (PreparedStatement pstmtDiem = conn.prepareStatement(sqlDeleteDiem)) {
                pstmtDiem.setString(1, maSV);
                pstmtDiem.executeUpdate();
            }

            String sqlDeleteSV = "DELETE FROM SinhVien WHERE MaSV = ?";
            try (PreparedStatement pstmtSV = conn.prepareStatement(sqlDeleteSV)) {
                pstmtSV.setString(1, maSV);
                int result = pstmtSV.executeUpdate();
                conn.commit();
                return result > 0;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi xóa sinh viên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
