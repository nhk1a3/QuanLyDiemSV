package com.mycompany.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ChuyenNganhDao {

    public List<Object[]> layThongTinChuyenNganhDeHienThi() {
        List<Object[]> dsChuyenNganh = new ArrayList<>();
        String sql = "SELECT cn.MaChuyenNganh, cn.TenChuyenNganh, k.TenKhoa " +
                     "FROM ChuyenNganh cn " +
                     "JOIN Khoa k ON cn.MaKhoa = k.MaKhoa";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                dsChuyenNganh.add(new Object[]{
                    rs.getString("MaChuyenNganh"),
                    rs.getString("TenChuyenNganh"),
                    rs.getString("TenKhoa")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi tải dữ liệu chuyên ngành: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return dsChuyenNganh;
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

    public boolean themChuyenNganh(ChuyenNganh cn) {
        String sql = "INSERT INTO ChuyenNganh(MaChuyenNganh, TenChuyenNganh, MaKhoa) VALUES(?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cn.getMaChuyenNganh());
            pstmt.setString(2, cn.getTenChuyenNganh());
            pstmt.setString(3, cn.getMaKhoa());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi thêm chuyên ngành: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean suaChuyenNganh(ChuyenNganh cn) {
        String sql = "UPDATE ChuyenNganh SET TenChuyenNganh = ?, MaKhoa = ? WHERE MaChuyenNganh = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, cn.getTenChuyenNganh());
            pstmt.setString(2, cn.getMaKhoa());
            pstmt.setString(3, cn.getMaChuyenNganh());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi cập nhật chuyên ngành: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean xoaChuyenNganh(String maCN) {
        String sql = "DELETE FROM ChuyenNganh WHERE MaChuyenNganh = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, maCN);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                JOptionPane.showMessageDialog(null, "Không thể xóa chuyên ngành này vì đã có sinh viên đăng ký.", "Lỗi Ràng Buộc Dữ Liệu", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi khi xóa chuyên ngành: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }
}
