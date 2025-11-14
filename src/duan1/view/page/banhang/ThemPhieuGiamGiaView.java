/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package duan1.view.page.banhang;

import duan1.core.banhang.response.PhieuGiamGiaResponse;
import duan1.core.banhang.service.PhieuGiamGiaService;
import duan1.core.banhang.service.impl.PhieuGiamGiaServiceImpl;
import duan1.utils.Helper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author tuang
 */
public class ThemPhieuGiamGiaView extends javax.swing.JFrame {

    private final PhieuGiamGiaService phieuGiamGiaService;

    private Form_BanHang banHangPage;

    private String idKhachHang;

    private double thanhTien;

    private DefaultTableModel dtm;

    private Map<Integer, String> idPhieuGiamGias;

    /**
     * Creates new form ThemPhieuGiamGiaView
     */
    public ThemPhieuGiamGiaView(Form_BanHang banHangPage) {
        initComponents();
        this.banHangPage = banHangPage;
        this.idKhachHang = banHangPage.idKhacHang;
        this.phieuGiamGiaService = new PhieuGiamGiaServiceImpl();
        this.dtm = (DefaultTableModel) tblPGG.getModel();
        this.thanhTien = banHangPage.thanhTien;

        this.idPhieuGiamGias = new HashMap<>();
        filltable();
    }

    private void filltable() {
        filltable(phieuGiamGiaService.getAllBuIdKhachHang(idKhachHang));
    }

    private void filltable(List<PhieuGiamGiaResponse> list) {
        dtm.setRowCount(0);
        list.forEach(
                phieuGiamGia -> {
                    dtm.addRow(new Object[]{
                phieuGiamGia.getMa(),
                phieuGiamGia.getTen(),
                Helper.formatDate(phieuGiamGia.getNgayBatDau()),
                Helper.formatDate(phieuGiamGia.getNgayKetThuc()),
                phieuGiamGia.getPhanTramGiam() + "%",
                phieuGiamGia.getDieuKienKichHoat(),
                phieuGiamGia.getDieuKienKichHoat() <= this.thanhTien ? "Áp mã" : "Không"
            });
                    idPhieuGiamGias.put(dtm.getRowCount() - 1, phieuGiamGia.getId());
                }
        );
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new duan1.view.layout.swing.PanelBorder();
        txtSearch = new duan1.view.layout.swing.text.TextTimKiem();
        scrollPaneWin111 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tblPGG = new duan1.view.layout.swing.table.Table();
        btnChon = new duan1.view.layout.swing.button.MyButton();
        btn_boChon = new duan1.view.layout.swing.button.MyButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        txtSearch.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtSearchCaretUpdate(evt);
            }
        });

        tblPGG.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã", "Tên Phiếu", "Bắt đầu", "Kết thúc", "Giảm giá", "Đơn giá tối thiểu", "Áp dụng"
            }
        ));
        scrollPaneWin111.setViewportView(tblPGG);
        if (tblPGG.getColumnModel().getColumnCount() > 0) {
            tblPGG.getColumnModel().getColumn(0).setMinWidth(70);
            tblPGG.getColumnModel().getColumn(0).setMaxWidth(70);
            tblPGG.getColumnModel().getColumn(6).setMaxWidth(70);
        }

        btnChon.setForeground(new java.awt.Color(0, 0, 0));
        btnChon.setText("Chọn");
        btnChon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChonActionPerformed(evt);
            }
        });

        btn_boChon.setText("Bỏ Chọn");
        btn_boChon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_boChonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollPaneWin111, javax.swing.GroupLayout.DEFAULT_SIZE, 793, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnChon, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 324, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_boChon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(71, 71, 71)))
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_boChon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnChon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnChonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChonActionPerformed
        int row = tblPGG.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Cần chọn phiếu");
            return;
        }

        if (this.thanhTien < Double.valueOf(tblPGG.getValueAt(row, 5) + "")) {
            JOptionPane.showMessageDialog(this, "Mã không đủ điều kiện để áp dụng. Cần mua thêm " + (Double.valueOf(tblPGG.getValueAt(row, 5) + "") - this.thanhTien));
            return;
        }

        banHangPage.setIdPhieuGiamGia(idPhieuGiamGias.get(row));

        this.dispose();
    }//GEN-LAST:event_btnChonActionPerformed

    private void txtSearchCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtSearchCaretUpdate

        String search = txtSearch.getText();

        filltable(phieuGiamGiaService.search(this.idKhachHang, search));

    }//GEN-LAST:event_txtSearchCaretUpdate

    private void btn_boChonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_boChonActionPerformed
        // TODO add your handling code here:
        banHangPage.setIdPhieuGiamGia(null);

        this.dispose();
    }//GEN-LAST:event_btn_boChonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private duan1.view.layout.swing.button.MyButton btnChon;
    private duan1.view.layout.swing.button.MyButton btn_boChon;
    private duan1.view.layout.swing.PanelBorder panelBorder1;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin111;
    private duan1.view.layout.swing.table.Table tblPGG;
    private duan1.view.layout.swing.text.TextTimKiem txtSearch;
    // End of variables declaration//GEN-END:variables
}
