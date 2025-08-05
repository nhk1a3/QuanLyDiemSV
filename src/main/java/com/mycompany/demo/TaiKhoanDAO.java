package com.mycompany.demo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class TaiKhoanDAO {

    public boolean dangKyTaiKhoan(TaiKhoan tk) {
        String sql = "INSERT INTO TaiKhoan(TenDangNhap, MatKhau) VALUES(?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tk.getTenDangNhap());
            pstmt.setString(2, tk.getMatKhau());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                 JOptionPane.showMessageDialog(null, "Tên đăng nhập này đã được sử dụng. Vui lòng chọn tên khác.", "Lỗi Trùng Lặp", JOptionPane.ERROR_MESSAGE);
            } else {
                 JOptionPane.showMessageDialog(null, "Lỗi khi đăng ký tài khoản: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
            }
            return false;
        }
    }

    public boolean kiemTraDangNhap(String tenDangNhap, String matKhau) {
        String sql = "SELECT COUNT(*) FROM TaiKhoan WHERE TenDangNhap = ? AND MatKhau = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tenDangNhap);
            pstmt.setString(2, matKhau);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi khi kiểm tra đăng nhập: " + e.getMessage(), "Lỗi SQL", JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }
}
