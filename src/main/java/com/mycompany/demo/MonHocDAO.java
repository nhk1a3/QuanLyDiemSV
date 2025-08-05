package com.mycompany.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class MonHocDAO {

    public List<Object[]> layThongTinMonHocDeHienThi() {
        List<Object[]> dsMonHoc = new ArrayList<>();
        String sql = "SELECT mh.MaMonHoc, mh.TenMonHoc, k.TenKhoa, mh.SoTinChi " +
                     "FROM MonHoc mh " +
                     "JOIN Khoa k ON mh.MaKhoa = k.MaKhoa";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                dsMonHoc.add(new Object[]{
                    rs.getString("MaMonHoc"),
                    rs.getString("TenMonHoc"),
                    rs.getString("TenKhoa"),
                    rs.getInt("SoTinChi")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi tải dữ liệu môn học: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return dsMonHoc;
    }

    public List<String> layDanhSachKhoa() {
        List<String> dsKhoa = new ArrayList<>();
        String sql = "SELECT MaKhoa, TenKhoa FROM Khoa";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                dsKhoa.add(rs.getString("TenKhoa") + " (" + rs.getString("MaKhoa") + ")");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi tải danh sách khoa: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return dsKhoa;
    }

    public boolean themMonHoc(MonHoc mh) {
        String sql = "INSERT INTO MonHoc(MaMonHoc, TenMonHoc, SoTinChi, MaKhoa) VALUES(?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, mh.getMaMonHoc());
            pstmt.setString(2, mh.getTenMonHoc());
            pstmt.setInt(3, mh.getSoTinChi());
            pstmt.setString(4, mh.getMaKhoa());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi thêm môn học: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean suaMonHoc(MonHoc mh) {
        String sql = "UPDATE MonHoc SET TenMonHoc = ?, SoTinChi = ?, MaKhoa = ? WHERE MaMonHoc = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, mh.getTenMonHoc());
            pstmt.setInt(2, mh.getSoTinChi());
            pstmt.setString(3, mh.getMaKhoa());
            pstmt.setString(4, mh.getMaMonHoc());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi cập nhật môn học: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean xoaMonHoc(String maMH) {
        String sql = "DELETE FROM MonHoc WHERE MaMonHoc = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, maMH);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                JOptionPane.showMessageDialog(null, "Không thể xóa môn học này vì đã có điểm của sinh viên.", "Lỗi Ràng Buộc Dữ Liệu", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi khi xóa môn học: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }
}
