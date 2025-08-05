/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.demo;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class frmqlmonhoc extends javax.swing.JFrame {
     private MonHocDAO monHocDAO;
    private DefaultTableModel tableModel;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(frmqlmonhoc.class.getName());

   
    public frmqlmonhoc() {
        initComponents();
        this.setLocationRelativeTo(null);

        monHocDAO = new MonHocDAO();
        
        setupTable();
        doDuLieuVaoComboBox();
        taiLaiToanBoDuLieu();
        addTableClickListener();
    }
     private void setupTable() {
        String[] columns = {"Mã Môn Học", "Tên Môn Học", "Thuộc Khoa", "Số Tín Chỉ"};
        tableModel = new DefaultTableModel(columns, 0);
        tblMonHoc.setModel(tableModel); 
    }

    private void doDuLieuVaoComboBox() {
        cboKhoa.removeAllItems();
        List<String> dsKhoa = monHocDAO.layDanhSachKhoa();
        for (String khoa : dsKhoa) {
            cboKhoa.addItem(khoa);
        }
    }
    
    private void taiLaiToanBoDuLieu() {
        tableModel.setRowCount(0);
        List<Object[]> ds = monHocDAO.layThongTinMonHocDeHienThi();
        for (Object[] row : ds) {
            tableModel.addRow(row);
        }
    }

    private void addTableClickListener() {
        tblMonHoc.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tblMonHoc.getSelectedRow();
                if (row >= 0) {
                    txtMaMonHoc.setText(tableModel.getValueAt(row, 0).toString());
                    txtTenMonHoc.setText(tableModel.getValueAt(row, 1).toString());
                    
                    String tenKhoa = tableModel.getValueAt(row, 2).toString();
                    for (int i = 0; i < cboKhoa.getItemCount(); i++) {
                        if (cboKhoa.getItemAt(i).startsWith(tenKhoa)) {
                            cboKhoa.setSelectedIndex(i);
                            break;
                        }
                    }
                    txtSoTinChi.setText(tableModel.getValueAt(row, 3).toString());
                    txtMaMonHoc.setEditable(false);
                }
            }
        });
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnthem = new javax.swing.JButton();
        btnxoa = new javax.swing.JButton();
        btnsua = new javax.swing.JButton();
        btnlammoi = new javax.swing.JButton();
        btnthoat = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMonHoc = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtMaMonHoc = new javax.swing.JTextField();
        txtTenMonHoc = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtSoTinChi = new javax.swing.JTextField();
        cboKhoa = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnthem.setText("Thêm");
        btnthem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnthembtnThemActionPerformed(evt);
            }
        });

        btnxoa.setText("Xóa");
        btnxoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnxoabtnXoaActionPerformed(evt);
            }
        });

        btnsua.setText("Sửa");
        btnsua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnsuabtnSuaActionPerformed(evt);
            }
        });

        btnlammoi.setText("Làm Mới");
        btnlammoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlammoibtnLamMoiActionPerformed(evt);
            }
        });

        btnthoat.setText("Thoát");
        btnthoat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnthoatbtnThoatActionPerformed(evt);
            }
        });

        tblMonHoc.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã Môn Học", "Tên Môn Học", "Khoa", "Số Tín Chỉ"
            }
        ));
        jScrollPane1.setViewportView(tblMonHoc);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel3.setText(" QUẢN LÝ MÔN HỌC");

        jLabel1.setText("Mã Môn Học");

        jLabel2.setText("Tên Môn Học");

        jLabel4.setText("Số Tín Chỉ");

        jLabel5.setText("Khoa");

        cboKhoa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addComponent(jLabel5)
                            .addComponent(jLabel4))
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtTenMonHoc)
                            .addComponent(cboKhoa, 0, 149, Short.MAX_VALUE)
                            .addComponent(txtMaMonHoc)
                            .addComponent(txtSoTinChi))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnxoa)
                            .addComponent(btnthem)
                            .addComponent(btnsua)
                            .addComponent(btnlammoi))
                        .addGap(231, 231, 231))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 229, Short.MAX_VALUE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(106, 106, 106)
                        .addComponent(btnthoat))
                    .addComponent(jScrollPane1))
                .addGap(292, 292, 292))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnthoat)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtMaMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtTenMonHoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(21, 21, 21)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(cboKhoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtSoTinChi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnthem)
                        .addGap(18, 18, 18)
                        .addComponent(btnxoa)
                        .addGap(18, 18, 18)
                        .addComponent(btnsua)
                        .addGap(18, 18, 18)
                        .addComponent(btnlammoi)))
                .addContainerGap(543, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnthembtnThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnthembtnThemActionPerformed
        MonHoc mh = layThongTinTuForm();
        if (mh != null) {
            if (monHocDAO.themMonHoc(mh)) {
                JOptionPane.showMessageDialog(this, "Thêm môn học thành công!");
                taiLaiToanBoDuLieu();
                xoaTrangForm();
            }
        }
    }//GEN-LAST:event_btnthembtnThemActionPerformed

    private void btnxoabtnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxoabtnXoaActionPerformed
       
              int row = tblMonHoc.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Bạn phải chọn một môn học để xóa.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Bạn có chắc chắn muốn xóa môn học này không?", "Xác nhận xóa", JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            String maMH = tableModel.getValueAt(row, 0).toString();
            if (monHocDAO.xoaMonHoc(maMH)) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                taiLaiToanBoDuLieu();
                xoaTrangForm();
            }
        }
    }//GEN-LAST:event_btnxoabtnXoaActionPerformed

    private void btnsuabtnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsuabtnSuaActionPerformed
           
        if (tblMonHoc.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Bạn phải chọn một môn học để sửa.", "Lỗi", JOptionPane.WARNING_MESSAGE);
            return;
        }
        MonHoc mh = layThongTinTuForm();
        if (mh != null) {
            if (monHocDAO.suaMonHoc(mh)) {
                JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                taiLaiToanBoDuLieu();
                xoaTrangForm();
            }
        }
    }//GEN-LAST:event_btnsuabtnSuaActionPerformed

    private void btnlammoibtnLamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlammoibtnLamMoiActionPerformed
              xoaTrangForm();
        taiLaiToanBoDuLieu();
    }//GEN-LAST:event_btnlammoibtnLamMoiActionPerformed

    private void btnthoatbtnThoatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnthoatbtnThoatActionPerformed
              Menu menu = new Menu(); 
        menu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnthoatbtnThoatActionPerformed
    private void xoaTrangForm() {
        txtMaMonHoc.setText("");
        txtTenMonHoc.setText("");
        txtSoTinChi.setText("");
        if (cboKhoa.getItemCount() > 0) {
            cboKhoa.setSelectedIndex(0);
        }
        tblMonHoc.clearSelection();
        txtMaMonHoc.setEditable(true);
    }
    
    private MonHoc layThongTinTuForm() {
        try {
            String maMH = txtMaMonHoc.getText().trim();
            String tenMH = txtTenMonHoc.getText().trim();
            
            if (maMH.isEmpty() || tenMH.isEmpty() || txtSoTinChi.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Các trường thông tin không được để trống.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            
            int soTinChi = Integer.parseInt(txtSoTinChi.getText().trim());
            String khoaItem = cboKhoa.getSelectedItem().toString();
            String maKhoa = khoaItem.substring(khoaItem.indexOf("(") + 1, khoaItem.indexOf(")"));
            
            return new MonHoc(maMH, tenMH, soTinChi, maKhoa);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số tín chỉ phải là một con số.", "Lỗi Định Dạng", JOptionPane.ERROR_MESSAGE);
            return null;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Có lỗi xảy ra khi lấy thông tin từ form.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }
    
    public static void main(String args[]) {
   

    
        java.awt.EventQueue.invokeLater(() -> new frmqlmonhoc().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnlammoi;
    private javax.swing.JButton btnsua;
    private javax.swing.JButton btnthem;
    private javax.swing.JButton btnthoat;
    private javax.swing.JButton btnxoa;
    private javax.swing.JComboBox<String> cboKhoa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblMonHoc;
    private javax.swing.JTextField txtMaMonHoc;
    private javax.swing.JTextField txtSoTinChi;
    private javax.swing.JTextField txtTenMonHoc;
    // End of variables declaration//GEN-END:variables
}
