/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package duan1.view.page.dotgiamgia;

import duan1.entity.DotGiamGia;
import duan1.entity.DotGiamGiaChiTiet;
import duan1.entity.MauSac;
import duan1.entity.SanPham;
import duan1.entity.SanPhamChiTiet;
import duan1.core.giamgia.repository.SanPhamChiTietReponce;
import duan1.core.giamgia.response.AddSPRespone;
import duan1.core.giamgia.response.DGGCTRespone;
import duan1.core.giamgia.response.DotGiamGiaRespone;
import duan1.core.giamgia.response.SPCTResponseImpl;
import duan1.core.giamgia.response.SanPhamResponseImpl;
import duan1.core.giamgia.service.impl.AddSPCTServiceImpl;
import duan1.core.giamgia.service.impl.AddSPServiceImpl;
import duan1.core.giamgia.service.impl.AddSanPhamServiceImpl;
import duan1.core.giamgia.service.impl.DGGCTServiceImpl;
import duan1.core.giamgia.service.impl.DotGiamGiaServiceImpl;
import duan1.core.giamgia.service.impl.SPCTResponceService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Admin
 */
public class Form_DotGiamGia extends javax.swing.JPanel {

    private int index = -1;
    DefaultTableModel dtm = new DefaultTableModel();
    DotGiamGiaServiceImpl dggs = new DotGiamGiaServiceImpl();
    DGGCTServiceImpl dggcts = new DGGCTServiceImpl();
    AddSanPhamServiceImpl adds = new AddSanPhamServiceImpl();
    AddSPCTServiceImpl spct = new AddSPCTServiceImpl();
    AddSPServiceImpl adSP = new AddSPServiceImpl();
    SPCTResponceService spcts = new SPCTResponceService();

    /**
     * Creates new form Form_DotGiamGia
     */
    public Form_DotGiamGia() {
        initComponents();
        cbo_tinhTrang.removeAllItems();
        cbo_tinhTrang.addItem("Full");
        cbo_tinhTrang.addItem("Chưa HĐ");
        cbo_tinhTrang.addItem("Đang HĐ");
        cbo_tinhTrang.addItem("Đã KT");
        this.fillTableDotGiamGia(dggs.getAllDotGiamGia());
        AddCbo_trangThai();
        this.cboPhanTram();
    }

    public long GETDATE() {
        Date ngayGioHienTai = new Date();
        long millis = ngayGioHienTai.getTime();
        return millis;

    }

    private void cboPhanTram() {
        String maDotGiamGia = txt_maJpane2.getText().trim();
        String selected = (String) cbo_phanTram.getSelectedItem();
        List<AddSPRespone> ketQua = new ArrayList<>();
        for (AddSPRespone x : adds.getAllPhanTram(selected, maDotGiamGia)) {
            if (x.getPhanTramGiamGia().equals(selected)) {
                ketQua.add(x);
            }
        }
        fillAddSP(ketQua);
    }

    private void AddCbo_trangThai() {
        cbo_tinhTrang.addActionListener(e -> {
            String selectedValue = (String) cbo_tinhTrang.getSelectedItem();

            if (selectedValue != null) {

                switch (selectedValue.trim()) {
                    case "Đang HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaHD(this.GETDATE()));
                        break;
                    case "Chưa HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaCHD(this.GETDATE()));
                        break;
                    case "Đã KT":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaKT(this.GETDATE()));
                        break;
                    case "Full":
                        fillTableDotGiamGia(dggs.getAllDotGiamGia());
//                        this.Test();
                        break;

                }
            }
        });
    }

    private void fillTableDotGiamGia(List<DotGiamGia> list) {
        dtm = (DefaultTableModel) tbl_dotGiamGia.getModel();
        dtm.setRowCount(0);

        for (DotGiamGia x : list) {

            dtm.addRow(new Object[]{
                x.getMaDotGiamGia(), x.getTenDotGiamGia(), x.getNgayBatDauFormatted(), x.getNgayKetThucFormatted()
            });
        }
    }

    int page = 1;
    int limit = 10;

    public int Pages() {
        int index = tbl_dotGiamGia.getSelectedRow();
        int index2 = tbl_dotGiamGiaChiTiet.getSelectedRow();
        String maDotGiamGia = "";
        if (index2 == -1 && index != -1) {
            maDotGiamGia = tbl_dotGiamGia.getValueAt(index, 0).toString();
        } else if (index == -1 && index2 != -1) {
            maDotGiamGia = tbl_dotGiamGiaChiTiet.getValueAt(index2, 0).toString();
        }
        if (maDotGiamGia.equals("")) {
            return 0;
        }
        List<SanPhamResponseImpl> list = spct.getAddSPCT(maDotGiamGia);
        return (int) Math.ceil((double) list.size() / limit);
    }

    private void fillSPCT(List<SanPhamResponseImpl> list) {
        dtm = (DefaultTableModel) tbl_themSp.getModel();
        dtm.setRowCount(0);
        int start = (page - 1) * limit;
        int end = Math.min(start + limit, list.size());
        for (int i = start; i < end; i++) {
            SanPhamResponseImpl x = list.get(i);
            dtm.addRow(new Object[]{false, x.getMaSanPham(), x.getTenSanPham()});
        }

        txt_phanTrang.setText("Trang " + page + "/" + Pages());

//        for (SanPhamResponseImpl x : list) {
//            dtm.addRow(new Object[]{
//                false, x.getMaSanPham(), x.getTenSanPham()
//            });
//        }
    }

    private long getNgayBatDau(String maDGG) {
        List<DotGiamGia> dggList = dggs.getAllDotGiamGia();
        for (DotGiamGia x : dggList) {
            if (x.getMaDotGiamGia().equalsIgnoreCase(maDGG)) {
                return x.getNgayBatDau();
            }
        }
        return 0;
    }

    private long getNgayKetThuc(String maDGG) {
        List<DotGiamGia> dggList = dggs.getAllDotGiamGia();
        for (DotGiamGia x : dggList) {
            if (x.getMaDotGiamGia().equalsIgnoreCase(maDGG)) {
                return x.getNgayKetThuc();
            }
        }
        return 0;
    }

    private void check(int index) {
        try {

            String ma = tbl_dotGiamGia.getValueAt(index, 0).toString();
            long ngayBatDau = this.getNgayBatDau(ma);
            long ngayKetThuc = this.getNgayKetThuc(ma);
            long ngayGioHienTai = this.GETDATE();

            if (ngayKetThuc < ngayGioHienTai) {
                // Đã hết hạn          
                btn_suaDGGCT.setEnabled(false);
                btn_themDGGCT.setEnabled(false);
                btn_themSP.setEnabled(false);
                btn_xoaDGGCT.setEnabled(false);
                btn_xoaSP.setEnabled(false);
            } else if (ngayBatDau < ngayGioHienTai && ngayKetThuc > ngayGioHienTai) {
                // Đang trong thời gian
                txt_ngayBatDau.setEnabled(true);
                btn_update.setEnabled(true);
                btn_delete.setEnabled(true);
                btn_add.setEnabled(true);
                btn_apDung.setEnabled(true);
                btn_suaDGGCT.setEnabled(false);
                btn_themDGGCT.setEnabled(true);
                btn_themSP.setEnabled(true);
                btn_xoaDGGCT.setEnabled(true);
                btn_xoaSP.setEnabled(true);
                btb_ketThuc.setEnabled(true);
            } else if (ngayBatDau > ngayGioHienTai && ngayKetThuc > ngayGioHienTai) {
                // Sắp diễn ra
                btn_add.setEnabled(true);
                btn_update.setEnabled(true);
                btn_delete.setEnabled(true);
                btn_apDung.setEnabled(true);
                btn_suaDGGCT.setEnabled(true);
                btn_themDGGCT.setEnabled(true);
                btn_themSP.setEnabled(true);
                btn_xoaDGGCT.setEnabled(true);
                btn_xoaSP.setEnabled(true);
                btb_ketThuc.setEnabled(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showDataDotGiamGia(int index) {
        txt_maDotGiamGia.setText(tbl_dotGiamGia.getValueAt(index, 0).toString());
        txt_tenDotGiamGia.setText(tbl_dotGiamGia.getValueAt(index, 1).toString());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        try {
            Date startDate = (tbl_dotGiamGia.getValueAt(index, 2) instanceof Date)
                    ? (Date) tbl_dotGiamGia.getValueAt(index, 2)
                    : sdf.parse(tbl_dotGiamGia.getValueAt(index, 2).toString());
            txt_ngayBatDau.setDate(startDate);
            Date endDate = (tbl_dotGiamGia.getValueAt(index, 3) instanceof Date)
                    ? (Date) tbl_dotGiamGia.getValueAt(index, 3)
                    : sdf.parse(tbl_dotGiamGia.getValueAt(index, 3).toString());
            txt_ngayKetThuc.setDate(endDate);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showDataDGGCT(int index) {
        txt_maDotGiamGia2.setText(tbl_dotGiamGiaChiTiet.getValueAt(index, 0).toString());
        txt_tenDGG.setText(tbl_dotGiamGiaChiTiet.getValueAt(index, 1).toString());
        txt_phanTramGiam.setText(tbl_dotGiamGiaChiTiet.getValueAt(index, 2).toString());
    }

    private void fillTableDGGCT(List<DGGCTRespone> list) {
        dtm = (DefaultTableModel) tbl_dotGiamGiaChiTiet.getModel();
        dtm.setRowCount(0);
        for (DGGCTRespone x : list) {
            dtm.addRow(new Object[]{
                x.getMaDotGiamGia(), x.getTenDotGiamGia(), x.getPhanTramGiam()
            });
        }
    }

    private DotGiamGia readNgay() {
        Date ngayBatDauDate = txt_ngayBatDau.getDate();
        long millis = ngayBatDauDate.getTime();
        System.out.println(millis);
        return new DotGiamGia();
    }

    private DotGiamGia readFormDGG() {
        String ma = txt_maDotGiamGia.getText().trim();
        String ten = txt_tenDotGiamGia.getText().trim();
        Date ngayBatDauDate = txt_ngayBatDau.getDate();
        Date ngayKetThucDate = txt_ngayKetThuc.getDate();

        if (ngayBatDauDate == null || ngayKetThucDate == null) {
            throw new IllegalArgumentException("Vui lòng chọn đầy đủ ngày bắt đầu và ngày kết thúc.");
        }

        Date now = new Date();

        if (ngayBatDauDate.before(now)) {
            throw new IllegalArgumentException("Ngày bắt đầu phải lớn hơn hoặc bằng ngày hiện tại.");
        }

        if (ngayKetThucDate.before(ngayBatDauDate)) {
            throw new IllegalArgumentException("Ngày kết thúc phải lớn hơn hoặc bằng ngày bắt đầu.");

        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm");
        long ngayBatDauLong = 0L;
        long ngayKetThucLong = 0L;

        ngayBatDauLong = ngayBatDauDate.getTime();
        ngayKetThucLong = ngayKetThucDate.getTime();

        return new DotGiamGia(ma, ten, ngayBatDauLong, ngayKetThucLong, null, null);
    }

    private Date removeTime(Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    private String getMaDGG(String maDGG) {
        List<DotGiamGia> dggList = dggs.getAllDotGiamGia();
        for (DotGiamGia x : dggList) {
            if (x.getMaDotGiamGia().equalsIgnoreCase(maDGG)) {
                return x.getId();
            }
        }
        return null;
    }

    private String getMaSP(String maSP) {
        List<SPCTResponseImpl> sp = spcts.getAllChiTiet();
        for (SPCTResponseImpl x : sp) {
            if (x.getMaSPCT().equalsIgnoreCase(maSP)) {
                return x.getID();
            }
        }
        return null;
    }

    public List<DotGiamGiaChiTiet> readFormAdd() {
        List<DotGiamGiaChiTiet> selectedItems = new ArrayList<>();

        for (int i = 0; i < tbl_themSp.getRowCount(); i++) {
            Boolean isChecked = (Boolean) tbl_themSp.getValueAt(i, 0);
            if (isChecked != null && isChecked) {
                // Nếu checkbox được tích, lấy dữ liệu từ hàng này
                String maDGG = getMaDGG(txt_maJpane2.getText().trim());
                String maSP = getMaSP(tbl_themSp.getValueAt(i, 1).toString());
                Float phanTramGiam = Float.parseFloat(cbo_phanTram.getSelectedItem().toString());

                DotGiamGiaChiTiet item = new DotGiamGiaChiTiet(maDGG, maSP, phanTramGiam);
                selectedItems.add(item);
            }
        }

        // Trả về danh sách các đối tượng đã được tích checkbox
        return selectedItems;
    }

    private DotGiamGiaChiTiet readFormDGGCT() {
        String maDGG = getMaDGG(txt_maDotGiamGia2.getText().trim());
        String tenDGG = txt_tenDGG.getText().trim();
        String inputPhanTram = txt_phanTramGiam.getText().trim();

        if (inputPhanTram.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Phần trăm giảm giá không được để trống");
            return null;
        }

        float phanTramFloat;
        try {
            phanTramFloat = Float.parseFloat(inputPhanTram);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Phần trăm giảm giá phải là số hợp lệ");
            return null;
        }

        return new DotGiamGiaChiTiet(maDGG, tenDGG, phanTramFloat);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        abc = new duan1.view.layout.swing.tabbed.MaterialTabbed();
        jPanel1 = new javax.swing.JPanel();
        tab1 = new duan1.view.layout.swing.shadow.PanelShadow();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_maDotGiamGia = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txt_tenDotGiamGia = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        btn_delete = new duan1.view.layout.swing.button.MyButton();
        btn_update = new duan1.view.layout.swing.button.MyButton();
        btn_add = new duan1.view.layout.swing.button.MyButton();
        btn_apDung = new duan1.view.layout.swing.button.MyButton();
        btb_ketThuc = new duan1.view.layout.swing.button.MyButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        cbo_tinhTrang = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        jPanel6 = new javax.swing.JPanel();
        myButton1 = new duan1.view.layout.swing.button.MyButton();
        cbo_TKngayBatDau1 = new com.toedter.calendar.JDateChooser();
        cbo_TKngayKetThuc = new com.toedter.calendar.JDateChooser();
        jLabel10 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txt_maDotGiamGia2 = new javax.swing.JTextField();
        txt_phanTramGiam = new javax.swing.JTextField();
        scrollPaneWin111 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_dotGiamGiaChiTiet = new duan1.view.layout.swing.table.Table();
        scrollPaneWin112 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_dotGiamGia = new duan1.view.layout.swing.table.Table();
        jPanel10 = new javax.swing.JPanel();
        btn_themDGGCT = new duan1.view.layout.swing.button.MyButton();
        btn_suaDGGCT = new duan1.view.layout.swing.button.MyButton();
        btn_xoaDGGCT = new duan1.view.layout.swing.button.MyButton();
        jLabel9 = new javax.swing.JLabel();
        txt_tenDGG = new javax.swing.JTextField();
        txt_ngayBatDau = new com.toedter.calendar.JDateChooser();
        txt_ngayKetThuc = new com.toedter.calendar.JDateChooser();
        tab3 = new javax.swing.JPanel();
        tab2 = new duan1.view.layout.swing.shadow.PanelShadow();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txt_maJpane2 = new javax.swing.JTextField();
        cbo_phanTram = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        scrollPaneWin114 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_hienThi = new duan1.view.layout.swing.table.Table();
        jPanel7 = new javax.swing.JPanel();
        btn_themSP = new duan1.view.layout.swing.button.MyButton();
        scrollPaneWin115 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_themSp = new duan1.view.layout.swing.table.Table();
        myButton3 = new duan1.view.layout.swing.button.MyButton();
        textTimKiem1 = new duan1.view.layout.swing.text.TextTimKiem();
        jLabel15 = new javax.swing.JLabel();
        btn_trc = new duan1.view.layout.swing.button.MyButton();
        txt_phanTrang = new javax.swing.JLabel();
        myButton5 = new duan1.view.layout.swing.button.MyButton();
        btn_xoaSP = new duan1.view.layout.swing.button.MyButton();
        myButton6 = new duan1.view.layout.swing.button.MyButton();
        textTimKiem2 = new duan1.view.layout.swing.text.TextTimKiem();

        jButton1.setText("jButton1");

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel1.setText("Thêm Đợt Giảm Giá");

        jLabel2.setText("Tên đợt giảm giá");

        txt_maDotGiamGia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_maDotGiamGiaActionPerformed(evt);
            }
        });

        jLabel3.setText("Mã đợt giảm giá");

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        btn_delete.setText("Xoá");
        btn_delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_deleteActionPerformed(evt);
            }
        });

        btn_update.setText("Sửa");
        btn_update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_updateActionPerformed(evt);
            }
        });

        btn_add.setText("Thêm");
        btn_add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_addActionPerformed(evt);
            }
        });

        btn_apDung.setText("Áp dụng");
        btn_apDung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_apDungActionPerformed(evt);
            }
        });

        btb_ketThuc.setText("Kết thúc");
        btb_ketThuc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btb_ketThucActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_add, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btn_update, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_delete, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(28, 28, 28)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btb_ketThuc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_apDung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_add, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_apDung, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addComponent(btn_update, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_delete, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btb_ketThuc, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        jLabel4.setText("Ngày bắt đầu");

        jLabel5.setText("Ngày kết thúc");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1013, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel6.setText("Tình trạng");

        myButton1.setText("Tìm Kiếm");
        myButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton1ActionPerformed(evt);
            }
        });

        cbo_TKngayBatDau1.setDateFormatString("yyyy-MM-dd");

        cbo_TKngayKetThuc.setDateFormatString("yyyy-MM-dd");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addComponent(cbo_TKngayBatDau1, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbo_TKngayKetThuc, javax.swing.GroupLayout.DEFAULT_SIZE, 126, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(myButton1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cbo_TKngayBatDau1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(myButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cbo_TKngayKetThuc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        jLabel10.setText("Thêm Đợt Giảm Giá Chi Tiết");

        jLabel14.setText("Mã đợt giảm giá");

        jLabel17.setText("Phần trăm giảm");

        txt_maDotGiamGia2.setEditable(false);

        tbl_dotGiamGiaChiTiet.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã đợt giảm giá", "Tên đợt giảm giá", "Phần trăm giảm"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbl_dotGiamGiaChiTiet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_dotGiamGiaChiTietMouseClicked(evt);
            }
        });
        scrollPaneWin111.setViewportView(tbl_dotGiamGiaChiTiet);

        tbl_dotGiamGia.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã đợt giảm giá", "Tên đợt giảm giá", "Ngày bắt đầu", "Ngày kết thúc"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbl_dotGiamGia.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_dotGiamGiaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                tbl_dotGiamGiaMouseEntered(evt);
            }
        });
        scrollPaneWin112.setViewportView(tbl_dotGiamGia);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));

        btn_themDGGCT.setText("Thêm");
        btn_themDGGCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_themDGGCTActionPerformed(evt);
            }
        });

        btn_suaDGGCT.setText("Sửa");
        btn_suaDGGCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_suaDGGCTActionPerformed(evt);
            }
        });

        btn_xoaDGGCT.setText("Xoá");
        btn_xoaDGGCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_xoaDGGCTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btn_xoaDGGCT, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_themDGGCT, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(btn_suaDGGCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn_suaDGGCT, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(btn_themDGGCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                        .addComponent(btn_xoaDGGCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        jLabel9.setText("Tên đợt giảm giá");

        txt_tenDGG.setEditable(false);

        txt_ngayBatDau.setDateFormatString("yyyy-MM-dd HH:mm");

        txt_ngayKetThuc.setDateFormatString("yyyy-MM-dd HH-mm");

        javax.swing.GroupLayout tab1Layout = new javax.swing.GroupLayout(tab1);
        tab1.setLayout(tab1Layout);
        tab1Layout.setHorizontalGroup(
            tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tab1Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(jLabel1))
                    .addGroup(tab1Layout.createSequentialGroup()
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(tab1Layout.createSequentialGroup()
                                    .addComponent(jLabel3)
                                    .addGap(18, 18, 18)
                                    .addComponent(txt_maDotGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(tab1Layout.createSequentialGroup()
                                    .addComponent(jLabel2)
                                    .addGap(18, 18, 18)
                                    .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(cbo_tinhTrang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_tenDotGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, 237, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(jLabel6))
                        .addGap(70, 70, 70)
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(tab1Layout.createSequentialGroup()
                                .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5))
                                .addGap(40, 40, 40)
                                .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txt_ngayBatDau, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE)
                                    .addComponent(txt_ngayKetThuc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57))
            .addGroup(tab1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(117, Short.MAX_VALUE))
            .addGroup(tab1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tab1Layout.createSequentialGroup()
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(tab1Layout.createSequentialGroup()
                                .addComponent(jLabel17)
                                .addGap(60, 60, 60)
                                .addComponent(txt_phanTramGiam, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel10)
                                .addGroup(tab1Layout.createSequentialGroup()
                                    .addComponent(jLabel14)
                                    .addGap(59, 59, 59)
                                    .addComponent(txt_maDotGiamGia2, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(33, 33, 33)
                        .addComponent(jLabel9)
                        .addGap(18, 18, 18)
                        .addComponent(txt_tenDGG, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(tab1Layout.createSequentialGroup()
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 1066, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(scrollPaneWin112, javax.swing.GroupLayout.PREFERRED_SIZE, 1066, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        tab1Layout.setVerticalGroup(
            tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(tab1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel3)
                                .addComponent(txt_maDotGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel4))
                            .addComponent(txt_ngayBatDau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel2)
                                .addComponent(txt_tenDotGiamGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel5))
                            .addComponent(txt_ngayKetThuc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(16, 16, 16)
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(cbo_tinhTrang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(scrollPaneWin112, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tab1Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(txt_tenDGG, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(tab1Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(jLabel10)
                        .addGap(16, 16, 16)
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(txt_maDotGiamGia2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(28, 28, 28)
                        .addGroup(tab1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel17)
                            .addComponent(txt_phanTramGiam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(tab1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(13, 13, 13)
                .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tab1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tab1, javax.swing.GroupLayout.PREFERRED_SIZE, 628, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        abc.addTab("Đợt Giảm Giá", jPanel1);

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel8.setText("Add Sản Phẩm");

        jLabel12.setText("Mã đợt giảm giá");

        jLabel16.setText("Phần trăm giảm");

        cbo_phanTram.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_phanTramActionPerformed(evt);
            }
        });

        tbl_hienThi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "", "Mã đợt giảm giá", "Tên đợt giảm giá", "Tên sản phẩm", "Phần trăm giảm"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneWin114.setViewportView(tbl_hienThi);
        if (tbl_hienThi.getColumnModel().getColumnCount() > 0) {
            tbl_hienThi.getColumnModel().getColumn(0).setMinWidth(40);
            tbl_hienThi.getColumnModel().getColumn(0).setPreferredWidth(10);
            tbl_hienThi.getColumnModel().getColumn(0).setMaxWidth(40);
            tbl_hienThi.getColumnModel().getColumn(1).setPreferredWidth(20);
            tbl_hienThi.getColumnModel().getColumn(2).setPreferredWidth(50);
            tbl_hienThi.getColumnModel().getColumn(3).setPreferredWidth(300);
            tbl_hienThi.getColumnModel().getColumn(4).setPreferredWidth(10);
        }

        btn_themSP.setText("Thêm");
        btn_themSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_themSPActionPerformed(evt);
            }
        });

        tbl_themSp.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                { new Boolean(false), null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "", "Mã", "Tên"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneWin115.setViewportView(tbl_themSp);
        if (tbl_themSp.getColumnModel().getColumnCount() > 0) {
            tbl_themSp.getColumnModel().getColumn(0).setResizable(false);
            tbl_themSp.getColumnModel().getColumn(0).setPreferredWidth(15);
            tbl_themSp.getColumnModel().getColumn(1).setPreferredWidth(70);
            tbl_themSp.getColumnModel().getColumn(2).setPreferredWidth(350);
        }

        myButton3.setText("Search");
        myButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton3ActionPerformed(evt);
            }
        });

        btn_trc.setText("<");
        btn_trc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_trcActionPerformed(evt);
            }
        });

        myButton5.setText(">");
        myButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(btn_trc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_phanTrang, javax.swing.GroupLayout.DEFAULT_SIZE, 91, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(myButton5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(63, 63, 63)))
                .addComponent(btn_themSP, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(85, 85, 85)
                .addComponent(myButton3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(textTimKiem1, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
            .addComponent(scrollPaneWin115, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(myButton3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_themSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(textTimKiem1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(btn_trc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(txt_phanTrang, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(myButton5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrollPaneWin115, javax.swing.GroupLayout.DEFAULT_SIZE, 216, Short.MAX_VALUE))
        );

        btn_xoaSP.setText("Xoá");
        btn_xoaSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_xoaSPActionPerformed(evt);
            }
        });

        myButton6.setText("Search");
        myButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton6ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout tab2Layout = new javax.swing.GroupLayout(tab2);
        tab2.setLayout(tab2Layout);
        tab2Layout.setHorizontalGroup(
            tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab2Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tab2Layout.createSequentialGroup()
                        .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(tab2Layout.createSequentialGroup()
                                .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(tab2Layout.createSequentialGroup()
                                        .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, tab2Layout.createSequentialGroup()
                                                .addGap(192, 192, 192)
                                                .addComponent(jLabel7))
                                            .addGroup(tab2Layout.createSequentialGroup()
                                                .addGap(4, 4, 4)
                                                .addComponent(jLabel12)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jLabel11)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(txt_maJpane2, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(20, 20, 20))
                                    .addGroup(tab2Layout.createSequentialGroup()
                                        .addComponent(myButton6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                .addComponent(jLabel13))
                            .addGroup(tab2Layout.createSequentialGroup()
                                .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(tab2Layout.createSequentialGroup()
                                        .addGap(101, 101, 101)
                                        .addComponent(textTimKiem2, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(tab2Layout.createSequentialGroup()
                                        .addComponent(jLabel16)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(cbo_phanTram, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(btn_xoaSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(18, 18, 18)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(tab2Layout.createSequentialGroup()
                        .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(tab2Layout.createSequentialGroup()
                                .addGap(5, 5, 5)
                                .addComponent(jLabel8))
                            .addComponent(scrollPaneWin114, javax.swing.GroupLayout.PREFERRED_SIZE, 1072, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(36, Short.MAX_VALUE))))
        );
        tab2Layout.setVerticalGroup(
            tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tab2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel8)
                .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tab2Layout.createSequentialGroup()
                        .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(tab2Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(jLabel11)
                                .addGap(3, 3, 3)
                                .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel12)
                                    .addComponent(txt_maJpane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(tab2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel7)))
                        .addGap(37, 37, 37)
                        .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel16)
                            .addComponent(cbo_phanTram, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(tab2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(tab2Layout.createSequentialGroup()
                                .addGap(66, 66, 66)
                                .addComponent(btn_xoaSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(tab2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(myButton6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(textTimKiem2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE))))
                    .addGroup(tab2Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(scrollPaneWin114, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(40, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tab3Layout = new javax.swing.GroupLayout(tab3);
        tab3.setLayout(tab3Layout);
        tab3Layout.setHorizontalGroup(
            tab3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tab2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tab3Layout.setVerticalGroup(
            tab3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab3Layout.createSequentialGroup()
                .addComponent(tab2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        abc.addTab("Add Sản Phẩm", tab3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(abc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(abc, javax.swing.GroupLayout.PREFERRED_SIZE, 711, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btn_xoaDGGCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_xoaDGGCTActionPerformed
        // TODO add your handling code here:
        int index = tbl_dotGiamGiaChiTiet.getSelectedRow();
        String ma = txt_maDotGiamGia2.getText().toString();
        String phanTramGiam = tbl_dotGiamGiaChiTiet.getValueAt(index, 2).toString();
        int chon;
        chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xoá");
        if (chon == 0) {
            dggcts.XoaDGGCT(phanTramGiam);
            JOptionPane.showMessageDialog(this, "Xoá thành công");
            this.fillTableDGGCT(dggcts.getAllDGGCT(ma));
        } else {
            JOptionPane.showMessageDialog(this, "Bạn không xoá");
        }
    }//GEN-LAST:event_btn_xoaDGGCTActionPerformed

    private void btn_suaDGGCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_suaDGGCTActionPerformed
        // TODO add your handling code here:

        int index = tbl_dotGiamGiaChiTiet.getSelectedRow();
        String ma = txt_maDotGiamGia2.getText().toString();
        String phanTramGiam = tbl_dotGiamGiaChiTiet.getValueAt(index, 2).toString();
        DotGiamGiaChiTiet dggct = readFormDGGCT();
        try {
            dggcts.SuaDGGCT(readFormDGGCT(), phanTramGiam);
            JOptionPane.showMessageDialog(this, "Sửa thành công");
            this.fillTableDGGCT(dggcts.getAllDGGCT(ma));
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btn_suaDGGCTActionPerformed

    private void btn_themDGGCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_themDGGCTActionPerformed
        // TODO add your handling code here:
        String ma = txt_maDotGiamGia2.getText().toString();
        DotGiamGiaChiTiet dggct = readFormDGGCT();
        try {
            dggcts.ThemDGG(dggct);
            JOptionPane.showMessageDialog(this, "Thêm mớithành công!");
            this.fillTableDGGCT(dggcts.getAllDGGCT(ma));
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btn_themDGGCTActionPerformed

    private void tbl_dotGiamGiaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_dotGiamGiaMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_tbl_dotGiamGiaMouseEntered

    private void tbl_dotGiamGiaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_dotGiamGiaMouseClicked
        // TODO add your handling code here:

        int index = tbl_dotGiamGia.getSelectedRow();
        int click = evt.getClickCount();
        if (click == 1) {
            this.showDataDotGiamGia(index);
            this.check(index);
        } else if (click == 2) {
            String maDGG = getMaDGG(txt_maDotGiamGia2.getText().trim());
            String ma = tbl_dotGiamGia.getValueAt(index, 0).toString();
            List<DGGCTRespone> list = dggcts.getAllDGGCT(ma);
            this.fillTableDGGCT(list);
            txt_maDotGiamGia2.setText(tbl_dotGiamGia.getValueAt(index, 0).toString());
            txt_tenDGG.setText(tbl_dotGiamGia.getValueAt(index, 1).toString());
        } else if (click == 3) {
            cbo_phanTram.removeAllItems();
            txt_maJpane2.setText(tbl_dotGiamGia.getValueAt(index, 0).toString());
            String maDotGiamGia = tbl_dotGiamGia.getValueAt(index, 0).toString();
            abc.setSelectedComponent(tab3);

            List<AddSPRespone> list = adds.getAllAddSP(maDotGiamGia);
            fillAddSP(list);

            List<DGGCTRespone> lise = dggcts.getAllDGGCT(maDotGiamGia);
            for (DGGCTRespone dggct : lise) {
                cbo_phanTram.addItem(dggct.getPhanTramGiam());

                List<SanPhamResponseImpl> li = spct.getAddSPCT(maDotGiamGia);
                this.fillSPCT(li);
            }
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không có sản phẩn nào");
            }

        }
    }//GEN-LAST:event_tbl_dotGiamGiaMouseClicked

    private void tbl_dotGiamGiaChiTietMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_dotGiamGiaChiTietMouseClicked
        // TODO add your handling code here:
        int index = tbl_dotGiamGiaChiTiet.getSelectedRow();
        int click = evt.getClickCount();
        if (click == 1) {
            this.showDataDGGCT(index);
        } else if (click == 2) {
            cbo_phanTram.removeAllItems();
            txt_maJpane2.setText(tbl_dotGiamGiaChiTiet.getValueAt(index, 0).toString());
            String maDotGiamGia = tbl_dotGiamGiaChiTiet.getValueAt(index, 0).toString();
            String phanTram = tbl_dotGiamGiaChiTiet.getValueAt(index, 2).toString();
            abc.setSelectedComponent(tab3);
            List<AddSPRespone> list = adds.getAllPhanTram(phanTram, maDotGiamGia);
            fillAddSP(list);
            List<DGGCTRespone> lise = dggcts.getAllDGGCT(maDotGiamGia);
            List<SanPhamResponseImpl> li = spct.getAddSPCT(maDotGiamGia);
            this.fillSPCT(li);
            for (DGGCTRespone dggct : lise) {
                cbo_phanTram.addItem(dggct.getPhanTramGiam());
            }
            cbo_phanTram.setSelectedItem(phanTram);
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không có sản phẩn nào");
            }

        }
    }//GEN-LAST:event_tbl_dotGiamGiaChiTietMouseClicked

    private void myButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton1ActionPerformed
        // TODO add your handling code here:
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd ");
        Date ngayBatDauDate = cbo_TKngayBatDau1.getDate();
        Date ngayKetThucDate = cbo_TKngayKetThuc.getDate();
        long ngayBatDauLong = 0L;
        long ngayKetThucLong = 0L;
        // Chuyển đổi ngày giờ thành kiểu long
        ngayBatDauLong = ngayBatDauDate.getTime();
        ngayKetThucLong = ngayKetThucDate.getTime();
        fillTableDotGiamGia(dggs.TimKiemDGG(ngayBatDauLong, ngayKetThucLong));
    }//GEN-LAST:event_myButton1ActionPerformed

    private void btn_addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_addActionPerformed
        // TODO add your handling code here:

        try {
            DotGiamGia dgg = readFormDGG();
            dggs.ThemDGG(dgg);
            JOptionPane.showMessageDialog(this, "Thêm mớithành công!");
            String selectedValue = (String) cbo_tinhTrang.getSelectedItem();

            if (selectedValue != null) {

                switch (selectedValue.trim()) {
                    case "Đang HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaHD(this.GETDATE()));
                        break;
                    case "Chưa HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaCHD(this.GETDATE()));
                        break;
                    case "Đã KT":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaKT(this.GETDATE()));
                        break;
                    case "Full":
                        fillTableDotGiamGia(dggs.getAllDotGiamGia());
                        break;

                }
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btn_addActionPerformed

    private void btn_updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_updateActionPerformed
        // TODO add your handling code here:

        int index = tbl_dotGiamGia.getSelectedRow();
        String ma = tbl_dotGiamGia.getValueAt(index, 0).toString();
        try {
            DotGiamGia dgg = readFormDGG();
            dggs.SuaDGG(dgg, ma);
            JOptionPane.showMessageDialog(this, "Sửa mớithành công!");
            String selectedValue = (String) cbo_tinhTrang.getSelectedItem();

            if (selectedValue != null) {

                switch (selectedValue.trim()) {
                    case "Đang HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaHD(this.GETDATE()));
                        break;
                    case "Chưa HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaCHD(this.GETDATE()));
                        break;
                    case "Đã KT":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaKT(this.GETDATE()));
                        break;
                    case "Full":
                        fillTableDotGiamGia(dggs.getAllDotGiamGia());
                        break;

                }
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_updateActionPerformed

    private void btn_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_deleteActionPerformed
        // TODO add your handling code here:
        int index = tbl_dotGiamGia.getSelectedRow();
        String ma = tbl_dotGiamGia.getValueAt(index, 0).toString();
        int chon;
        chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xoá");
        if (chon == 0) {
            try {
                dggs.XoaDGG(ma);
                JOptionPane.showMessageDialog(this, "Xoá thành công");
                //            this.fillTableDotGiamGia(dggs.getAllDotGiamGia());
                String selectedValue = (String) cbo_tinhTrang.getSelectedItem();

                if (selectedValue != null) {

                    switch (selectedValue.trim()) {
                        case "Đang HĐ":
                            fillTableDotGiamGia(dggs.getAllDotGiamGiaHD(this.GETDATE()));
                            break;
                        case "Chưa HĐ":
                            fillTableDotGiamGia(dggs.getAllDotGiamGiaCHD(this.GETDATE()));
                            break;
                        case "Đã KT":
                            fillTableDotGiamGia(dggs.getAllDotGiamGiaKT(this.GETDATE()));
                            break;
                        case "Full":
                            fillTableDotGiamGia(dggs.getAllDotGiamGia());
                            break;

                    }
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Bạn không xoá");
        }
    }//GEN-LAST:event_btn_deleteActionPerformed

    private void txt_maDotGiamGiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_maDotGiamGiaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_maDotGiamGiaActionPerformed
    private DotGiamGia readFormDGG1() {
        int index = tbl_dotGiamGia.getSelectedRow();
        String ma = tbl_dotGiamGia.getValueAt(index, 0).toString();
        long ngayBatDau = this.GETDATE();
        long ngayKetThuc = this.getNgayKetThuc(ma);
        return new DotGiamGia(ma, null, ngayBatDau, ngayKetThuc, null, null);
    }

    private DotGiamGia readFormDGG2() {
        int index = tbl_dotGiamGia.getSelectedRow();
        String ma = tbl_dotGiamGia.getValueAt(index, 0).toString();
        long ngayBatDau = this.getNgayBatDau(ma);
        long ngayKetThuc = this.GETDATE();
        return new DotGiamGia(ma, null, ngayBatDau, ngayKetThuc, null, null);
    }


    private void btn_apDungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_apDungActionPerformed
        int index = tbl_dotGiamGia.getSelectedRow();
        String ma = tbl_dotGiamGia.getValueAt(index, 0).toString();
        try {
            dggs.ApDung(ma);
            JOptionPane.showMessageDialog(this, "Áp dụng thành công!");
            String selectedValue = (String) cbo_tinhTrang.getSelectedItem();

            if (selectedValue != null) {

                switch (selectedValue.trim()) {
                    case "Đang HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaHD(this.GETDATE()));
                        break;
                    case "Chưa HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaCHD(this.GETDATE()));
                        break;
                    case "Đã KT":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaKT(this.GETDATE()));
                        break;
                    case "Full":
                        fillTableDotGiamGia(dggs.getAllDotGiamGia());
                        break;

                }
            }

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_apDungActionPerformed

    private void btn_themSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_themSPActionPerformed
        // TODO add your handling code here:
        String maDotGiamGia = txt_maJpane2.getText().toString();
        List<DotGiamGiaChiTiet> selectedItems = readFormAdd();
        if (selectedItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có sản phẩm nào được chọn để thêm!");
            return;
        }
        for (DotGiamGiaChiTiet item : selectedItems) {
            adSP.AddSP(item);
        }
        JOptionPane.showMessageDialog(this, "Đã thêm " + selectedItems.size() + " sản phẩm!");
        String phanTramGiam = cbo_phanTram.getSelectedItem().toString();
        List<AddSPRespone> list = adds.getAllPhanTram(phanTramGiam, maDotGiamGia);
        fillAddSP(list);

        List<SanPhamResponseImpl> li = spct.getAddSPCT(maDotGiamGia);
        this.fillSPCT(li);
    }//GEN-LAST:event_btn_themSPActionPerformed

    private void myButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton3ActionPerformed
        String ma = txt_maJpane2.getText().toString();
        String timKiem = textTimKiem1.getText().toString();
        this.fillSPCT(spct.getTKSPCT(ma, timKiem));

    }//GEN-LAST:event_myButton3ActionPerformed
    private String getIDDGGCT(String tenDGGCT) {
        String ma = txt_maJpane2.getText().toString();
        List<AddSPRespone> li = adds.getAllAddSP(ma);
        for (AddSPRespone x : li) {
            if (x.getTenSanPhamChiTiet().equalsIgnoreCase(tenDGGCT)) {
                return x.getMaDotGiamGiaChiTiet();
            }
        }
        return null;
    }

    private List<AddSPRespone> MDGGCT() {
        List<AddSPRespone> selectedItems = new ArrayList<>();
        for (int i = 0; i < tbl_hienThi.getRowCount(); i++) {
            Boolean isChecked = (Boolean) tbl_hienThi.getValueAt(i, 0);
            if (isChecked != null && isChecked) {
                String maDGGCT = getIDDGGCT(tbl_hienThi.getValueAt(i, 3).toString());
                AddSPRespone item = new AddSPRespone(maDGGCT, maDGGCT, maDGGCT, maDGGCT, maDGGCT);
                selectedItems.add(item);
            }
        }
        for (AddSPRespone item : selectedItems) {
            System.out.println(item.getMaDotGiamGiaChiTiet());
        }
        return selectedItems;
    }

    private void btn_xoaSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_xoaSPActionPerformed
        // TODO add your handling code here:
        // Lấy danh sách các đối tượng từ bảng thông qua phương thức readFormAdd()
        String maDotGiamGia = txt_maJpane2.getText().toString();
        List<AddSPRespone> selectedItems = MDGGCT();
        if (selectedItems.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có sản phẩm nào được chọn để thêm!");
            return;
        }
        for (AddSPRespone item : selectedItems) {
            adSP.XoaSP(item.getTenSanPhamChiTiet());
        }
        JOptionPane.showMessageDialog(this, "Đã xoá " + selectedItems.size() + " sản phẩm!");
        List<AddSPRespone> list = adds.getAllAddSP(maDotGiamGia);
        fillAddSP(list);

        List<SanPhamResponseImpl> li = spct.getAddSPCT(maDotGiamGia);
        this.fillSPCT(li);
    }//GEN-LAST:event_btn_xoaSPActionPerformed

    private void myButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton6ActionPerformed
        // TODO add your handling code here:
        String ma = txt_maJpane2.getText().toString();
        String timKiem = textTimKiem2.getText().toString();
        this.fillAddSP(adds.getAllTK(ma, timKiem));
    }//GEN-LAST:event_myButton6ActionPerformed

    private void btb_ketThucActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btb_ketThucActionPerformed
        // TODO add your handling code here:

        int index = tbl_dotGiamGia.getSelectedRow();
        String ma = tbl_dotGiamGia.getValueAt(index, 0).toString();
        try {
            dggs.KetThuc(ma);
            JOptionPane.showMessageDialog(this, "Kết thúc thành công!");
            String selectedValue = (String) cbo_tinhTrang.getSelectedItem();

            if (selectedValue != null) {

                switch (selectedValue.trim()) {
                    case "Đang HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaHD(this.GETDATE()));
                        break;
                    case "Chưa HĐ":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaCHD(this.GETDATE()));
                        break;
                    case "Đã KT":
                        fillTableDotGiamGia(dggs.getAllDotGiamGiaKT(this.GETDATE()));
                        break;
                    case "Full":
                        fillTableDotGiamGia(dggs.getAllDotGiamGia());
                        break;

                }
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btb_ketThucActionPerformed

    private void cbo_phanTramActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_phanTramActionPerformed
        // TODO add your handling code here:
        String phanTram = cbo_phanTram.getSelectedItem() != null ? cbo_phanTram.getSelectedItem().toString() : "";
//        String phanTram = cbo_phanTram.getSelectedItem().toString();
        String maDotGiamGia = txt_maJpane2.getText().toString();
        List<AddSPRespone> list = adds.getAllPhanTram(phanTram, maDotGiamGia);
        fillAddSP(list);

    }//GEN-LAST:event_cbo_phanTramActionPerformed

    private void btn_trcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_trcActionPerformed
        // TODO add your handling code here:
        if (page > 1) {
            page--;
        } else {
            String maDotGiamGia = txt_maJpane2.getText().trim();
            int total = spct.getAddSPCT(maDotGiamGia).size();
            page = (int) Math.ceil((double) total / limit);
        }

        String maDotGiamGia = txt_maJpane2.getText().trim();
        List<SanPhamResponseImpl> li = spct.getAddSPCT(maDotGiamGia);
        this.fillSPCT(li);
    }//GEN-LAST:event_btn_trcActionPerformed

    private void myButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton5ActionPerformed
        // TODO add your handling code here:
        if (page < Pages()) {
            page++; 
        } else {
            page = 1;
        }
        String maDotGiamGia = txt_maJpane2.getText().toString();  
        List<SanPhamResponseImpl> li = spct.getAddSPCT(maDotGiamGia);  
        this.fillSPCT(li);
    }//GEN-LAST:event_myButton5ActionPerformed

    private void fillAddSP(List<AddSPRespone> list) {
        dtm = (DefaultTableModel) tbl_hienThi.getModel();
        dtm.setRowCount(0);
        for (AddSPRespone x : list) {
            dtm.addRow(new Object[]{
                false, x.getMaDotGiamGia(), x.getTenDotGiamGia(), x.getTenSanPhamChiTiet(), x.getPhanTramGiamGia()
            });
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private duan1.view.layout.swing.tabbed.MaterialTabbed abc;
    private duan1.view.layout.swing.button.MyButton btb_ketThuc;
    private duan1.view.layout.swing.button.MyButton btn_add;
    private duan1.view.layout.swing.button.MyButton btn_apDung;
    private duan1.view.layout.swing.button.MyButton btn_delete;
    private duan1.view.layout.swing.button.MyButton btn_suaDGGCT;
    private duan1.view.layout.swing.button.MyButton btn_themDGGCT;
    private duan1.view.layout.swing.button.MyButton btn_themSP;
    private duan1.view.layout.swing.button.MyButton btn_trc;
    private duan1.view.layout.swing.button.MyButton btn_update;
    private duan1.view.layout.swing.button.MyButton btn_xoaDGGCT;
    private duan1.view.layout.swing.button.MyButton btn_xoaSP;
    private com.toedter.calendar.JDateChooser cbo_TKngayBatDau1;
    private com.toedter.calendar.JDateChooser cbo_TKngayKetThuc;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_phanTram;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_tinhTrang;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private duan1.view.layout.swing.button.MyButton myButton1;
    private duan1.view.layout.swing.button.MyButton myButton3;
    private duan1.view.layout.swing.button.MyButton myButton5;
    private duan1.view.layout.swing.button.MyButton myButton6;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin111;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin112;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin114;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin115;
    private duan1.view.layout.swing.shadow.PanelShadow tab1;
    private duan1.view.layout.swing.shadow.PanelShadow tab2;
    private javax.swing.JPanel tab3;
    private duan1.view.layout.swing.table.Table tbl_dotGiamGia;
    private duan1.view.layout.swing.table.Table tbl_dotGiamGiaChiTiet;
    private duan1.view.layout.swing.table.Table tbl_hienThi;
    private duan1.view.layout.swing.table.Table tbl_themSp;
    private duan1.view.layout.swing.text.TextTimKiem textTimKiem1;
    private duan1.view.layout.swing.text.TextTimKiem textTimKiem2;
    private javax.swing.JTextField txt_maDotGiamGia;
    private javax.swing.JTextField txt_maDotGiamGia2;
    private javax.swing.JTextField txt_maJpane2;
    private com.toedter.calendar.JDateChooser txt_ngayBatDau;
    private com.toedter.calendar.JDateChooser txt_ngayKetThuc;
    private javax.swing.JTextField txt_phanTramGiam;
    private javax.swing.JLabel txt_phanTrang;
    private javax.swing.JTextField txt_tenDGG;
    private javax.swing.JTextField txt_tenDotGiamGia;
    // End of variables declaration//GEN-END:variables
}
