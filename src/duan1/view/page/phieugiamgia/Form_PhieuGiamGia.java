/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package duan1.view.page.phieugiamgia;

import duan1.entity.PhieuGiamGiaKhacHang;
import duan1.core.giamgia.response.PhieuGiamGiaKhachHangRepone;
import duan1.core.giamgia.response.PhieuGiamGiaRespone;
import duan1.core.giamgia.response.responceThuocTinh.HoaDonMoiNhatRespone;
import duan1.core.giamgia.service.impl.HDGNServiceImpl;
import duan1.core.giamgia.service.impl.PGGKHADDServiceImpl;
import duan1.core.giamgia.service.impl.PGGKHServiceImpl;
import duan1.core.giamgia.service.impl.PhieuGiamGiaServiceImpl;
import java.text.ParseException;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import javax.swing.JOptionPane;

/**
 *
 * @author Admin
 */
public class Form_PhieuGiamGia extends javax.swing.JPanel {

    private int index = -1;
    DefaultTableModel dtm = new DefaultTableModel();
    PhieuGiamGiaServiceImpl pggs = new PhieuGiamGiaServiceImpl();
    PGGKHServiceImpl repo = new PGGKHServiceImpl();
    HDGNServiceImpl hds = new HDGNServiceImpl();
    PGGKHADDServiceImpl add = new PGGKHADDServiceImpl();

    public Form_PhieuGiamGia() {
        initComponents();
        cbo_trangThai.removeAllItems();
        cbo_tinhTrang.removeAllItems();
        cbo_trangThai.addItem("Full");
        cbo_trangThai.addItem("Chưa HĐ");
        cbo_trangThai.addItem("Đang HĐ");
        cbo_trangThai.addItem("Đã KT");
        cbo_tinhTrang.addItem("Full");
        cbo_tinhTrang.addItem("Đã áp");
        cbo_tinhTrang.addItem("Chưa áp");
        this.fillPhieuGiamGia(pggs.getAll());
        this.AddCbo_trangThai();
        repo.Xoa();
        this.fillPGGKH(repo.getAll());
        this.AddCbo_PGGKH();
        this.fillHD(hds.getAll());
    }

    private void AddCbo_trangThai() {
        cbo_trangThai.addActionListener(e -> {
            String selectedValue = (String) cbo_trangThai.getSelectedItem();

            if (selectedValue != null) {

                switch (selectedValue.trim()) {
                    case "Đang HĐ":
                        this.PhieuHD();
                        break;
                    case "Chưa HĐ":
                        this.PhieuCHD();
                        break;
                    case "Đã KT":
                        this.PhieuKT();
                        break;
                    case "Full":
                        this.fillPhieuGiamGia(pggs.getAll());
                        break;

                }
            }
        });
    }

    private void AddCbo_PGGKH() {
        cbo_tinhTrang.addActionListener(e -> {
            String selectedValue = (String) cbo_tinhTrang.getSelectedItem();

            if (selectedValue != null) {
                switch (selectedValue.trim()) {
                    case "Đã áp":
                        fillPGGKH(getDaAp(repo.getAll()));
                        break;
                    case "Chưa áp":
                        fillPGGKH(getChuaAp(repo.getAll()));
                        break;
                    case "Full":
                        fillPGGKH(repo.getAll());
                        break;
                }
            }
        });
    }

    private void xuLyTinhTRang() {
        String selectedValue = (String) cbo_tinhTrang.getSelectedItem();

        if (selectedValue != null) {
            String value = selectedValue.trim();

            if (value.equals("Đã áp")) {
                fillPGGKH(getDaAp(repo.getAll()));
            } else if (value.equals("Chưa áp")) {
                fillPGGKH(getChuaAp(repo.getAll()));
            } else if (value.equals("Full")) {
                fillPGGKH(repo.getAll());
            }
        }
    }

    private void xuLyTrangThai() {
        String selectedValue = (String) cbo_trangThai.getSelectedItem();

        if (selectedValue != null) {
            String value = selectedValue.trim();

            if (value.equals("Đang HĐ")) {
                this.PhieuHD();
            } else if (value.equals("Chưa HĐ")) {
                this.PhieuCHD();
            } else if (value.equals("Đã KT")) {
                this.PhieuKT();
            } else if (value.equals("Full")) {
                this.fillPhieuGiamGia(pggs.getAll());
            }
        }
    }

    private void fillHD(List<HoaDonMoiNhatRespone> list) {
        dtm = (DefaultTableModel) tbl_KH.getModel();
        dtm.setRowCount(0);
        for (HoaDonMoiNhatRespone x : list) {
            dtm.addRow(new Object[]{
                x.getMaKH(), x.getTenKH(), x.getTien()
            });
        }
    }

    private void fillPhieuGiamGia(List<PhieuGiamGiaRespone> list) {
        dtm = (DefaultTableModel) tbl_phieuGiamGia.getModel();
        dtm.setRowCount(0);
        for (PhieuGiamGiaRespone x : list) {
            dtm.addRow(new Object[]{
                x.getMaPhieuGiamGia(), x.getTenPhieuGiamGia(), x.getDieuKienKichHoat(), x.getDieuKienNhanPhieu(), x.getPhanTramGiam(), x.getNgayBatDauFormatted(), x.getNgayKetThucFormatted()
            });
        }
    }

    private void fillPGGKH(List<PhieuGiamGiaKhachHangRepone> list) {
        dtm = (DefaultTableModel) tbl_PGGKH.getModel();
        dtm.setRowCount(0);
        for (PhieuGiamGiaKhachHangRepone x : list) {
            dtm.addRow(new Object[]{
                x.getMaPGGKH(), x.getMaKH(), x.getTenKH(), x.getPhanTramGiam(), x.getTrangThai() ? "Đã áp" : "Chưa áp"
            });
        }
    }

    private List<PhieuGiamGiaKhachHangRepone> getDaAp(List<PhieuGiamGiaKhachHangRepone> list) {
        return list.stream()
                .filter(PhieuGiamGiaKhachHangRepone::getTrangThai)
                .collect(Collectors.toList());
    }

    private List<PhieuGiamGiaKhachHangRepone> getChuaAp(List<PhieuGiamGiaKhachHangRepone> list) {
        return list.stream()
                .filter(pgg -> !pgg.getTrangThai())
                .collect(Collectors.toList());
    }

    public void PhieuHD() {
        List<PhieuGiamGiaRespone> list = pggs.getAll();
        List<PhieuGiamGiaRespone> HD = list.stream()
                .filter(pgg -> {
                    long now = System.currentTimeMillis();
                    return pgg.getNgayBatDau() <= now && pgg.getNgayKetThuc() >= now;
                })
                .collect(Collectors.toList());
        this.fillPhieuGiamGia(HD);
    }

    public List<PhieuGiamGiaRespone> PhieuHDPT(int x) {
        List<PhieuGiamGiaRespone> list = pggs.getAll();
        List<PhieuGiamGiaRespone> HD = list.stream()
                .filter(pgg -> {
                    long now = System.currentTimeMillis();
                    boolean conHieuLuc = pgg.getNgayBatDau() <= now && pgg.getNgayKetThuc() >= now;
                    boolean hopLeTheoGia = x >= pgg.getDieuKienNhanPhieu();
                    return conHieuLuc && hopLeTheoGia;
                })
                .collect(Collectors.toList());

        return HD;
    }

    private void addCbo_PhanTram() {
        int tien = Integer.parseInt(txt_HDGN.getText().trim());
        cbo_ptg.removeAllItems();
        List<PhieuGiamGiaRespone> ketQua = this.PhieuHDPT(tien);
        for (PhieuGiamGiaRespone x : ketQua) {
            cbo_ptg.addItem(x.getPhanTramGiam());
        }

    }

    public void PhieuKT() {
        List<PhieuGiamGiaRespone> list = pggs.getAll();
        List<PhieuGiamGiaRespone> KT = list.stream()
                .filter(pgg -> {
                    long now = System.currentTimeMillis();
                    return pgg.getNgayKetThuc() < now;
                })
                .collect(Collectors.toList());
        this.fillPhieuGiamGia(KT);
    }

    public void PhieuCHD() {
        List<PhieuGiamGiaRespone> list = pggs.getAll();
        List<PhieuGiamGiaRespone> DKT = list.stream()
                .filter(pgg -> {
                    long now = System.currentTimeMillis();
                    return pgg.getNgayBatDau() > now;
                })
                .collect(Collectors.toList());
        this.fillPhieuGiamGia(DKT);
    }

    private void showDataDotGiamGia(int index) {
        txt_maPGG.setText(tbl_phieuGiamGia.getValueAt(index, 0).toString());
        txt_tenPGG.setText(tbl_phieuGiamGia.getValueAt(index, 1).toString());
        txt_Dkkh.setText(tbl_phieuGiamGia.getValueAt(index, 2).toString());
        txt_dieuKienNhanPhieu.setText(tbl_phieuGiamGia.getValueAt(index, 3).toString());
        txt_phanTram_giam.setText(tbl_phieuGiamGia.getValueAt(index, 4).toString());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {

            Date startDate = (tbl_phieuGiamGia.getValueAt(index, 5) instanceof Date)
                    ? (Date) tbl_phieuGiamGia.getValueAt(index, 5)
                    : sdf.parse(tbl_phieuGiamGia.getValueAt(index, 5).toString());
            cbo_ngayBatDau.setDate(startDate);

            Date endDate = (tbl_phieuGiamGia.getValueAt(index, 6) instanceof Date)
                    ? (Date) tbl_phieuGiamGia.getValueAt(index, 6)
                    : sdf.parse(tbl_phieuGiamGia.getValueAt(index, 6).toString());
            cbo_ngayKetThuc.setDate(endDate);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showDataHD(int index) {
        txt_maKH.setText(tbl_KH.getValueAt(index, 0).toString());
        txt_TenKH.setText(tbl_KH.getValueAt(index, 1).toString());
        txt_HDGN.setText(tbl_KH.getValueAt(index, 2).toString());
    }

    private PhieuGiamGiaRespone readFormPGG() {

        String ma = txt_maPGG.getText().trim();
        String ten = txt_tenPGG.getText().trim();
        String dKKH = txt_Dkkh.getText().toString();
        String dKNP = txt_dieuKienNhanPhieu.getText().toString();
        String phanTram = txt_phanTram_giam.getText().toString();

        if (dKKH.isBlank()) {
            throw new IllegalArgumentException("Điều kiện kích hoạt không bỏ trống");
        }
        if (dKNP.isBlank()) {
            throw new IllegalArgumentException("Điều kiện kích hoạt không bỏ trống");
        }
        if (phanTram.isBlank()) {
            throw new IllegalArgumentException("Điều kiện kích hoạt không bỏ trống");
        }

        Integer dieuKienKichHoat, dieuKienNhanPhieu;
        Float phanTramFloat;

        try {
            dieuKienKichHoat = Integer.parseInt(dKKH);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Điều kiện kích hoạt phải là số nguyên");
        }

        try {
            dieuKienNhanPhieu = Integer.parseInt(dKNP);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Điều kiện nhận phiếu phải là số nguyên");
        }

        try {
            phanTramFloat = Float.parseFloat(phanTram);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Phần trăm giảm phải là số thực");
        }

        Date ngayBatDauDate = cbo_ngayBatDau.getDate();
        Date ngayKetThucDate = cbo_ngayKetThuc.getDate();

        if (ngayBatDauDate == null || ngayKetThucDate == null) {
            throw new IllegalArgumentException("Vui lòng chọn đầy đủ ngày bắt đầu và ngày kết thúc");
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm");
        long ngayBatDauLong = 0L;
        long ngayKetThucLong = 0L;

        ngayBatDauLong = ngayBatDauDate.getTime();
        ngayKetThucLong = ngayKetThucDate.getTime();

        if (ngayBatDauLong < System.currentTimeMillis()) {
            throw new IllegalArgumentException("Ngày bắt đầu phải lớn hơn thời điểm hiện tại");
        }

        if (ngayKetThucLong <= ngayBatDauLong) {
            throw new IllegalArgumentException("Ngày kết thúc phải sau ngày bắt đầu");
        }

        return new PhieuGiamGiaRespone(ma, ten, dieuKienKichHoat, dieuKienNhanPhieu, phanTramFloat, ngayBatDauLong, ngayKetThucLong, null, null);
    }

    private String getMaKH(String maKH) {
        List<HoaDonMoiNhatRespone> list = hds.getAll();
        for (HoaDonMoiNhatRespone x : list) {
            if (x.getMaKH().equalsIgnoreCase(maKH)) {
                return x.getId();
            }
        }
        return null;
    }

    private String getPhanTram(Float phanTram) {
        long now = System.currentTimeMillis();
        List<PhieuGiamGiaRespone> list = pggs.getAll();

        for (PhieuGiamGiaRespone x : list) {
            boolean conHieuLuc = x.getNgayBatDau() <= now && x.getNgayKetThuc() >= now;
            if (phanTram != null && phanTram.equals(x.getPhanTramGiam()) && conHieuLuc) {
                return x.getId();
            }
        }
        return null;
    }

    private PhieuGiamGiaKhacHang readForm() {

        String maKH = getMaKH(txt_maKH.getText().trim());
        Float selected = (Float) cbo_ptg.getSelectedItem();
        String id = getPhanTram(selected);
        return new PhieuGiamGiaKhacHang(id, maKH);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scrollPaneWin113 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        jInternalFrame1 = new javax.swing.JInternalFrame();
        jTabbedPane4 = new javax.swing.JTabbedPane();
        jTabbedPane6 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        panelShadow2 = new duan1.view.layout.swing.shadow.PanelShadow();
        jLabel1 = new javax.swing.JLabel();
        txt_maPGG = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txt_tenPGG = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txt_phanTram_giam = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cbo_ngayBatDau = new com.toedter.calendar.JDateChooser();
        jLabel6 = new javax.swing.JLabel();
        txt_Dkkh = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        scrollPaneWin114 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_KH = new duan1.view.layout.swing.table.Table();
        txt_maKH = new javax.swing.JTextField();
        txt_TenKH = new javax.swing.JTextField();
        txt_HDGN = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        cbo_ptg = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        myButton5 = new duan1.view.layout.swing.button.MyButton();
        myButton9 = new duan1.view.layout.swing.button.MyButton();
        textTimKiem2 = new duan1.view.layout.swing.text.TextTimKiem();
        jPanel3 = new javax.swing.JPanel();
        myButton1 = new duan1.view.layout.swing.button.MyButton();
        myButton2 = new duan1.view.layout.swing.button.MyButton();
        myButton3 = new duan1.view.layout.swing.button.MyButton();
        btn_AD = new duan1.view.layout.swing.button.MyButton();
        myButton7 = new duan1.view.layout.swing.button.MyButton();
        jLabel7 = new javax.swing.JLabel();
        cbo_ngayKetThuc = new com.toedter.calendar.JDateChooser();
        txt_dieuKienNhanPhieu = new javax.swing.JTextField();
        scrollPaneWin111 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_phieuGiamGia = new duan1.view.layout.swing.table.Table();
        jLabel8 = new javax.swing.JLabel();
        textTimKiem1 = new duan1.view.layout.swing.text.TextTimKiem();
        myButton4 = new duan1.view.layout.swing.button.MyButton();
        scrollPaneWin112 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_PGGKH = new duan1.view.layout.swing.table.Table();
        jLabel14 = new javax.swing.JLabel();
        cbo_trangThai = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        myButton8 = new duan1.view.layout.swing.button.MyButton();
        cbo_tinhTrang = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();

        jInternalFrame1.setVisible(true);

        javax.swing.GroupLayout jInternalFrame1Layout = new javax.swing.GroupLayout(jInternalFrame1.getContentPane());
        jInternalFrame1.getContentPane().setLayout(jInternalFrame1Layout);
        jInternalFrame1Layout.setHorizontalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 4, Short.MAX_VALUE)
        );

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel1.setText("Phiếu Giảm Giá");

        jLabel2.setText("Mã phiếu giảm giá");

        jLabel3.setText("Tên phiếu giảm giá");

        jLabel4.setText("Phần trăm giảm");

        jLabel5.setText("Thời gian");

        cbo_ngayBatDau.setDateFormatString("yyyy-MM-dd HH:mm");

        jLabel6.setText("Điều kiện kích hoạt");

        jLabel9.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel9.setText("Khách Hàng");

        jLabel10.setText("Mã Khách Hàng");

        jLabel11.setText("Tên Khách Hàng");

        jLabel12.setText("Hoá Đơn Gần Nhất");

        tbl_KH.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã KH", "Tên KH", "Hoá Đơn Gần Nhất"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbl_KH.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_KHMouseClicked(evt);
            }
        });
        scrollPaneWin114.setViewportView(tbl_KH);

        txt_maKH.setEditable(false);

        txt_TenKH.setEditable(false);

        txt_HDGN.setEditable(false);

        jLabel13.setText("Thoả mãn");

        cbo_ptg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_ptgActionPerformed(evt);
            }
        });

        myButton5.setText("Áp Dụng");
        myButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton5ActionPerformed(evt);
            }
        });

        myButton9.setText("Tìm Kiếm");
        myButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton9ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPaneWin114, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel9)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel11))
                                .addGap(28, 28, 28)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txt_maKH)
                                    .addComponent(txt_TenKH, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel12)
                                    .addComponent(jLabel13))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbo_ptg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_HDGN, javax.swing.GroupLayout.DEFAULT_SIZE, 139, Short.MAX_VALUE))))
                        .addGap(0, 61, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(myButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(myButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(31, 31, 31)
                        .addComponent(textTimKiem2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel10)
                            .addComponent(txt_maKH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(txt_TenKH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txt_HDGN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(23, 23, 23)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(cbo_ptg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(myButton5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(myButton9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(textTimKiem2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addComponent(scrollPaneWin114, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        myButton1.setText("Thêm");
        myButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton1ActionPerformed(evt);
            }
        });

        myButton2.setText("Xoá");
        myButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton2ActionPerformed(evt);
            }
        });

        myButton3.setText("Sửa");
        myButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton3ActionPerformed(evt);
            }
        });

        btn_AD.setText("Áp dụng");
        btn_AD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ADActionPerformed(evt);
            }
        });

        myButton7.setText("Kết thúc");
        myButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton7ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(50, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_AD, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(myButton7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(myButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 77, Short.MAX_VALUE)
                    .addComponent(myButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(myButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(28, 28, 28))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(myButton1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_AD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(myButton2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(myButton3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(myButton7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32))))
        );

        jLabel7.setText("Điệu kiện nhận phiếu");

        cbo_ngayKetThuc.setDateFormatString("yyyy-MM-dd HH:mm");

        tbl_phieuGiamGia.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã", "Tên", "Điều kiện kich hoạt", "Điệu kiên nhận phiếu", "Phần trăm ", "Ngày bắt đầu", "Ngày kết thúc"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbl_phieuGiamGia.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_phieuGiamGiaMouseClicked(evt);
            }
        });
        scrollPaneWin111.setViewportView(tbl_phieuGiamGia);

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel8.setText("Phiếu Giảm Giá Khách Hàng");

        myButton4.setText("Tìm Kiến");
        myButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton4ActionPerformed(evt);
            }
        });

        tbl_PGGKH.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã giảm giá KH", "Mã khách hàng", "Tên khách hàng", "Phần trăm giảm", "Trạng thái"
            }
        ));
        scrollPaneWin112.setViewportView(tbl_PGGKH);

        jLabel14.setText("Trạng thái");

        myButton8.setText("Xoá");
        myButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton8ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelShadow2Layout = new javax.swing.GroupLayout(panelShadow2);
        panelShadow2.setLayout(panelShadow2Layout);
        panelShadow2Layout.setHorizontalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow2Layout.createSequentialGroup()
                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addGroup(panelShadow2Layout.createSequentialGroup()
                                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelShadow2Layout.createSequentialGroup()
                                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel2)
                                            .addComponent(jLabel3))
                                        .addGap(31, 31, 31))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow2Layout.createSequentialGroup()
                                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(42, 42, 42)))
                                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txt_maPGG)
                                    .addComponent(txt_tenPGG)
                                    .addComponent(txt_Dkkh, javax.swing.GroupLayout.DEFAULT_SIZE, 137, Short.MAX_VALUE))
                                .addGap(40, 40, 40)
                                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel7))
                                .addGap(31, 31, 31)
                                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(panelShadow2Layout.createSequentialGroup()
                                        .addComponent(cbo_ngayBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cbo_ngayKetThuc, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(panelShadow2Layout.createSequentialGroup()
                                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(panelShadow2Layout.createSequentialGroup()
                                                .addComponent(txt_dieuKienNhanPhieu, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(28, 28, 28)
                                                .addComponent(jLabel14))
                                            .addComponent(txt_phanTram_giam, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addComponent(cbo_trangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(18, 18, 18)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelShadow2Layout.createSequentialGroup()
                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(scrollPaneWin111, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(panelShadow2Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addGap(14, 14, 14)
                                .addComponent(cbo_tinhTrang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(myButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(textTimKiem1, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(myButton4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 97, Short.MAX_VALUE))
                            .addComponent(scrollPaneWin112, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32))))
        );
        panelShadow2Layout.setVerticalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow2Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18))
                    .addGroup(panelShadow2Layout.createSequentialGroup()
                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(panelShadow2Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(18, 18, 18)
                                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txt_maPGG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel7))
                                .addGap(18, 18, 18)
                                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel3)
                                    .addComponent(txt_tenPGG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4))
                                .addGap(9, 9, 9))
                            .addGroup(panelShadow2Layout.createSequentialGroup()
                                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txt_dieuKienNhanPhieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel14))
                                .addGap(8, 8, 8)
                                .addComponent(txt_phanTram_giam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10))
                            .addGroup(panelShadow2Layout.createSequentialGroup()
                                .addComponent(cbo_trangThai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)))
                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel5)
                            .addGroup(panelShadow2Layout.createSequentialGroup()
                                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(cbo_ngayBatDau, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(cbo_ngayKetThuc, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel6))
                                    .addComponent(txt_Dkkh, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))))
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelShadow2Layout.createSequentialGroup()
                        .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelShadow2Layout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addComponent(jLabel8))
                            .addGroup(panelShadow2Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(textTimKiem1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(myButton4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(myButton8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbo_tinhTrang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(scrollPaneWin112, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tbl_phieuGiamGiaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_phieuGiamGiaMouseClicked
        // TODO add your handling code here:
        int index = tbl_phieuGiamGia.getSelectedRow();
        this.showDataDotGiamGia(index);
    }//GEN-LAST:event_tbl_phieuGiamGiaMouseClicked

    private void myButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton1ActionPerformed
        // TODO add your handling code here:
        try {
            PhieuGiamGiaRespone pgg = readFormPGG();
            pggs.ThemPgg(pgg);
            JOptionPane.showMessageDialog(this, "Thêm mớithành công!");
            this.xuLyTrangThai();

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_myButton1ActionPerformed

    private void myButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton2ActionPerformed
        // TODO add your handling code here:
        int index = tbl_phieuGiamGia.getSelectedRow();
        String ma = tbl_phieuGiamGia.getValueAt(index, 0).toString();
        int chon;
        chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xoá");
        if (chon == 0) {
            try {
                pggs.XoaDGG(ma);
                JOptionPane.showMessageDialog(this, "Xoá thành công");
                this.xuLyTrangThai();
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Bạn không xoá");
        }

    }//GEN-LAST:event_myButton2ActionPerformed
    private PhieuGiamGiaRespone readFormPGGSua() {
        String ma = txt_maPGG.getText().trim();
        String ten = txt_tenPGG.getText().trim();
        String dKKH = txt_Dkkh.getText().toString();
        String dKNP = txt_dieuKienNhanPhieu.getText().toString();
        String phanTram = txt_phanTram_giam.getText().toString();
        if (dKKH.isBlank()) {
            throw new IllegalArgumentException("Điều kiện kích hoạt không bỏ trống");
        }
        if (dKNP.isBlank()) {
            throw new IllegalArgumentException("Điều kiện kích hoạt không bỏ trống");
        }
        if (phanTram.isBlank()) {
            throw new IllegalArgumentException("Điều kiện kích hoạt không bỏ trống");
        }
        Integer dieuKienKichHoat, dieuKienNhanPhieu;
        Float phanTramFloat;

        try {
            dieuKienKichHoat = Integer.parseInt(dKKH);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Điều kiện kích hoạt phải là số nguyên");
        }

        try {
            dieuKienNhanPhieu = Integer.parseInt(dKNP);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Điều kiện nhận phiếu phải là số nguyên");
        }

        try {
            phanTramFloat = Float.parseFloat(phanTram);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Phần trăm giảm phải là số thực");
        }
        Date ngayBatDauDate = cbo_ngayBatDau.getDate();
        Date ngayKetThucDate = cbo_ngayKetThuc.getDate();
        if (ngayBatDauDate == null || ngayKetThucDate == null) {
            throw new IllegalArgumentException("Vui lòng chọn đầy đủ ngày bắt đầu và ngày kết thúc");
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm");
        long ngayBatDauLong = 0L;
        long ngayKetThucLong = 0L;
        ngayBatDauLong = ngayBatDauDate.getTime();
        ngayKetThucLong = ngayKetThucDate.getTime();
        if (ngayKetThucLong < System.currentTimeMillis()) {
            throw new IllegalArgumentException("Đã kết thúc : KHÔNG SỬA");
        }
        if (ngayKetThucLong <= ngayBatDauLong) {
            throw new IllegalArgumentException("Ngày kết thúc phải sau ngày bắt đầu");
        }

        return new PhieuGiamGiaRespone(ma, ten, dieuKienKichHoat, dieuKienNhanPhieu, phanTramFloat, ngayBatDauLong, ngayKetThucLong, null, null);
    }

    private PhieuGiamGiaRespone readFormPGGSuaDHD() {
        String ma = txt_maPGG.getText().trim();
        String ten = txt_tenPGG.getText().trim();
        String dKKH = txt_Dkkh.getText().toString();
        String dKNP = txt_dieuKienNhanPhieu.getText().toString();
        String phanTram = txt_phanTram_giam.getText().toString();
        if (dKKH.isBlank()) {
            throw new IllegalArgumentException("Điều kiện kích hoạt không bỏ trống");
        }
        if (dKNP.isBlank()) {
            throw new IllegalArgumentException("Điều kiện kích hoạt không bỏ trống");
        }
        if (phanTram.isBlank()) {
            throw new IllegalArgumentException("Điều kiện kích hoạt không bỏ trống");
        }
        Integer dieuKienKichHoat, dieuKienNhanPhieu;
        Float phanTramFloat;

        try {
            dieuKienKichHoat = Integer.parseInt(dKKH);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Điều kiện kích hoạt phải là số nguyên");
        }

        try {
            dieuKienNhanPhieu = Integer.parseInt(dKNP);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Điều kiện nhận phiếu phải là số nguyên");
        }

        try {
            phanTramFloat = Float.parseFloat(phanTram);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Phần trăm giảm phải là số thực");
        }
        Date ngayBatDauDate = cbo_ngayBatDau.getDate();
        Date ngayKetThucDate = cbo_ngayKetThuc.getDate();
        if (ngayBatDauDate == null || ngayKetThucDate == null) {
            throw new IllegalArgumentException("Vui lòng chọn đầy đủ ngày bắt đầu và ngày kết thúc");
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        long ngayBatDauLong = 0L;
        long ngayKetThucLong = 0L;
        ngayBatDauLong = ngayBatDauDate.getTime();
        ngayKetThucLong = ngayKetThucDate.getTime();

        if (ngayKetThucLong <= ngayBatDauLong) {
            throw new IllegalArgumentException("Ngày kết thúc phải sau ngày bắt đầu");
        }

        int index = tbl_phieuGiamGia.getSelectedRow();
        String oldNgayBD = tbl_phieuGiamGia.getValueAt(index, 5).toString();
        String ngayBatDauMoi = sdf.format(cbo_ngayBatDau.getDate());
        if (!ngayBatDauMoi.equalsIgnoreCase(oldNgayBD)) {
            throw new IllegalArgumentException("Không được sửa ngày bắt đầu");
        }
        return new PhieuGiamGiaRespone(ma, ten, dieuKienKichHoat, dieuKienNhanPhieu, phanTramFloat, ngayBatDauLong, ngayKetThucLong, null, null);
    }

    private String getMaPGGMoi(String maMoi) {
        List<PhieuGiamGiaRespone> list = pggs.getAll();
        for (PhieuGiamGiaRespone x : list) {
            if (x.getMaPhieuGiamGia().equalsIgnoreCase(maMoi)) {
                System.out.println(x.getId());
                return x.getId();
            }
        }
        return null;
    }

    private String getMaPGGCu(String maCu) {
        List<PhieuGiamGiaRespone> list = pggs.getAllKHD();
        for (PhieuGiamGiaRespone x : list) {
            if (x.getMaPhieuGiamGia().equalsIgnoreCase(maCu)) {
                System.out.println(x.getId());
                return x.getId();
            }
        }
        return null;
    }


    private void myButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton3ActionPerformed
        // TODO add your handling code here:
        int index = tbl_phieuGiamGia.getSelectedRow();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phiếu để sửa");
            return;
        }

        try {
            PhieuGiamGiaRespone pgg = readFormPGGSua();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
            String ngayBatDau1 = tbl_phieuGiamGia.getValueAt(index, 5).toString();
            String ngayKetThuc1 = tbl_phieuGiamGia.getValueAt(index, 6).toString();

            Date ngayBatDau2 = sdf.parse(ngayBatDau1);
            Date ngayKetThuc2 = sdf.parse(ngayKetThuc1);

            long ngayBatDau = 0L;
            long ngayKetThuc = 0L;

            ngayBatDau = ngayBatDau2.getTime();
            ngayKetThuc = ngayKetThuc2.getTime();

            Date ngayGioHienTai = new Date();
            long now = ngayGioHienTai.getTime();

            String ma = tbl_phieuGiamGia.getValueAt(index, 0).toString();

            if (ngayBatDau <= now && ngayKetThuc >= now) {
                int xacNhan = JOptionPane.showConfirmDialog(this,
                        "Phiếu đang hoạt động. Bạn có chắc chắn muốn sửa?",
                        "Xác nhận", JOptionPane.YES_NO_OPTION);
                if (xacNhan == JOptionPane.YES_OPTION) {
                    PhieuGiamGiaRespone pgg1 = readFormPGGSuaDHD();
                    pggs.XoaDGGSua(ma);
                    pggs.ThemPgg(pgg1);
                    String maMoi = getMaPGGMoi(tbl_phieuGiamGia.getValueAt(index, 0).toString());
                    String maCu = getMaPGGCu(tbl_phieuGiamGia.getValueAt(index, 0).toString());
                    pggs.Update1(maMoi, maCu);
                    JOptionPane.showMessageDialog(this, "Sửa phiếu đang hoạt động thành công!");
                    this.xuLyTrangThai();
                }
            } else {
                pggs.Sua(pgg, ma);
                JOptionPane.showMessageDialog(this, "Sửa phiếu thành công!");
                this.xuLyTrangThai();
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (ParseException ex) {
            Logger.getLogger(Form_PhieuGiamGia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_myButton3ActionPerformed

    private void btn_ADActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ADActionPerformed
        // TODO add your handling code here:
        int index = tbl_phieuGiamGia.getSelectedRow();
        String ma = tbl_phieuGiamGia.getValueAt(index, 0).toString();

        try {
            pggs.ApDung(ma);
            JOptionPane.showMessageDialog(this, "Áp Dụng thành công");
            this.xuLyTrangThai();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btn_ADActionPerformed

    private void tbl_KHMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_KHMouseClicked
        // TODO add your handling code here:
        int index = tbl_KH.getSelectedRow();
        this.showDataHD(index);
        this.addCbo_PhanTram();
    }//GEN-LAST:event_tbl_KHMouseClicked

    private void myButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton5ActionPerformed
        // TODO add your handling code here:    
        try {
            PhieuGiamGiaKhacHang pgg = readForm();
            add.Them(pgg);
            JOptionPane.showMessageDialog(this, "Thêm mớithành công!");
            this.xuLyTinhTRang();

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_myButton5ActionPerformed

    private void myButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton4ActionPerformed
        // TODO add your handling code here:
        String ma = textTimKiem1.getText().toString();
        this.fillPGGKH(repo.getAllTK(ma));
    }//GEN-LAST:event_myButton4ActionPerformed

    private void myButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton8ActionPerformed
        // TODO add your handling code here:
        int index = tbl_PGGKH.getSelectedRow();
        String trangThai = tbl_PGGKH.getValueAt(index, 4).toString();
        if (trangThai.equalsIgnoreCase("Đã áp")) {
            JOptionPane.showMessageDialog(this, "Đã áp không thể xoá");
        } else {
            int chon;
            chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xoá");
            if (chon == 0) {
                String ma = tbl_PGGKH.getValueAt(index, 0).toString();
                add.Xoa(ma);
                JOptionPane.showMessageDialog(this, "Xoá thành công");
                this.xuLyTinhTRang();
            } else {
                JOptionPane.showMessageDialog(this, "Bạn không xoá");

            }
        }

    }//GEN-LAST:event_myButton8ActionPerformed

    private void myButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton7ActionPerformed
        // TODO add your handling code here:
        int index = tbl_phieuGiamGia.getSelectedRow();
        String ma = tbl_phieuGiamGia.getValueAt(index, 0).toString();

        try {
            pggs.KetThuc(ma);
            JOptionPane.showMessageDialog(this, "Kết Thúc thành công");
            repo.Xoa();
            this.fillPGGKH(repo.getAll());
            this.xuLyTrangThai();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_myButton7ActionPerformed

    private void myButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton9ActionPerformed
        // TODO add your handling code here:
        String ma = textTimKiem2.getText().toString();
        this.fillHD(hds.getAllTK(ma));
    }//GEN-LAST:event_myButton9ActionPerformed

    private void cbo_ptgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_ptgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_ptgActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private duan1.view.layout.swing.button.MyButton btn_AD;
    private com.toedter.calendar.JDateChooser cbo_ngayBatDau;
    private com.toedter.calendar.JDateChooser cbo_ngayKetThuc;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_ptg;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_tinhTrang;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_trangThai;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTabbedPane jTabbedPane4;
    private javax.swing.JTabbedPane jTabbedPane6;
    private duan1.view.layout.swing.button.MyButton myButton1;
    private duan1.view.layout.swing.button.MyButton myButton2;
    private duan1.view.layout.swing.button.MyButton myButton3;
    private duan1.view.layout.swing.button.MyButton myButton4;
    private duan1.view.layout.swing.button.MyButton myButton5;
    private duan1.view.layout.swing.button.MyButton myButton7;
    private duan1.view.layout.swing.button.MyButton myButton8;
    private duan1.view.layout.swing.button.MyButton myButton9;
    private duan1.view.layout.swing.shadow.PanelShadow panelShadow2;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin111;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin112;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin113;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin114;
    private duan1.view.layout.swing.table.Table tbl_KH;
    private duan1.view.layout.swing.table.Table tbl_PGGKH;
    private duan1.view.layout.swing.table.Table tbl_phieuGiamGia;
    private duan1.view.layout.swing.text.TextTimKiem textTimKiem1;
    private duan1.view.layout.swing.text.TextTimKiem textTimKiem2;
    private javax.swing.JTextField txt_Dkkh;
    private javax.swing.JTextField txt_HDGN;
    private javax.swing.JTextField txt_TenKH;
    private javax.swing.JTextField txt_dieuKienNhanPhieu;
    private javax.swing.JTextField txt_maKH;
    private javax.swing.JTextField txt_maPGG;
    private javax.swing.JTextField txt_phanTram_giam;
    private javax.swing.JTextField txt_tenPGG;
    // End of variables declaration//GEN-END:variables
}
