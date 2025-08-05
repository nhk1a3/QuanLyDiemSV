package com.mycompany.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class KhoaDAO {

    public List<Khoa> layTatCaKhoa() {
        List<Khoa> dsKhoa = new ArrayList<>();
        String sql = "SELECT * FROM Khoa";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Khoa khoa = new Khoa(
                    rs.getString("MaKhoa"),
                    rs.getString("TenKhoa"),
                    rs.getString("DienThoai"),
                    rs.getString("DiaChi")
                );
                dsKhoa.add(khoa);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi tải dữ liệu Khoa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return dsKhoa;
    }

    public boolean themKhoa(Khoa khoa) {
        String sql = "INSERT INTO Khoa(MaKhoa, TenKhoa, DienThoai, DiaChi) VALUES(?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, khoa.getMaKhoa());
            pstmt.setString(2, khoa.getTenKhoa());
            pstmt.setString(3, khoa.getDienThoai());
            pstmt.setString(4, khoa.getDiaChi());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi thêm khoa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean suaKhoa(Khoa khoa) {
        String sql = "UPDATE Khoa SET TenKhoa = ?, DienThoai = ?, DiaChi = ? WHERE MaKhoa = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, khoa.getTenKhoa());
            pstmt.setString(2, khoa.getDienThoai());
            pstmt.setString(3, khoa.getDiaChi());
            pstmt.setString(4, khoa.getMaKhoa());
            
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi cập nhật khoa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean xoaKhoa(String maKhoa) {
        String sql = "DELETE FROM Khoa WHERE MaKhoa = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, maKhoa);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                 JOptionPane.showMessageDialog(null, "Không thể xóa khoa này vì đã có chuyên ngành hoặc môn học thuộc về nó.", "Lỗi Ràng Buộc Dữ Liệu", JOptionPane.ERROR_MESSAGE);
            } else {
                 JOptionPane.showMessageDialog(null, "Lỗi khi xóa khoa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }
}
