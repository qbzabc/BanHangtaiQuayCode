package duan1.view.page.khachhang;

import duan1.entity.KhachHang;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import duan1.constant.StatusEntity;
import duan1.core.khachhang.service.impl.ExcelService;
import duan1.entity.LichSuGiaoDich;
import javax.swing.JOptionPane;
import duan1.core.khachhang.service.impl.KhachHangService;
import duan1.core.khachhang.service.impl.LichSuGiaoDichService;
import duan1.utils.Helper;

public class Form_KhachHang extends javax.swing.JPanel {

    DefaultTableModel mol = new DefaultTableModel();
    KhachHangService khSer = new KhachHangService();
    LichSuGiaoDichService lsSer = new LichSuGiaoDichService();
    private int index = -1;
    private int pageKH = 1;
    private int limitKH = 5;

    private int pageLS = 1;
    private int limitLS = 5;

    public Form_KhachHang() {
        initComponents();
        this.fillTable(khSer.getAllKhachHang());
    }

    public void fillTable(List<KhachHang> danhSach) {
        mol = (DefaultTableModel) tbl_tTKH.getModel();
        mol.setRowCount(0);
        int start = (pageKH - 1) * limitKH;
        int end = Math.min(start + limitKH, danhSach.size());

        for (int i = start; i < end; i++) {
            KhachHang kH = danhSach.get(i);
            mol.addRow(new Object[]{
                kH.getMaKhachHang(),
                kH.getTenKhachHang(),
                kH.isGioiTinh() ? "Nam" : "Nữ",
                kH.getEmail(),
                kH.getSoDienThoai(),
                kH.getStatus() == StatusEntity.ACTIVE ? "Hoạt động" : "Không hoạt động",});
        }
        lbl_PageKH.setText(String.valueOf(pageKH));
    }

    public void fillTableLS(String maKH) {
        mol = (DefaultTableModel) tbl_lSKH.getModel();
        mol.setRowCount(0);

        List<LichSuGiaoDich> list = lsSer.getAllLS(maKH);
        int start = (pageLS - 1) * limitLS;
        int end = Math.min(start + limitLS, list.size());

        for (int i = start; i < end; i++) {
            LichSuGiaoDich ls = list.get(i);
            mol.addRow(new Object[]{
                ls.getMaKhachHang(),
                ls.getTenKhachHang(),
                ls.getTongTienSauGiam(),
                Helper.formatDateFromLong(ls.getCreatedDate())
            });
        }

        lbl_PageLS.setText(String.valueOf(pageLS));
        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không có lịch sử giao dịch cho khách hàng này!");
        }

    }

    private void showDataLS(int index) {
        txt_maKH.setText(tbl_lSKH.getValueAt(index, 0).toString());
        txt_tenKH.setText(tbl_lSKH.getValueAt(index, 1).toString());
        String tong_tien = tbl_lSKH.getValueAt(index, 2).toString();
        String created_date = tbl_lSKH.getValueAt(index, 3).toString();
    }

    public KhachHang readFrom() {
        String maKhachHang = txt_maKH.getText();
        String tenKhachHang = txt_tenKH.getText();
        boolean gioiTinh = rdo_nam.isSelected();
        String email = txt_email.getText();
        String sDT = txt_sDT.getText();
        StatusEntity trangThai;
        if (rdo_hoatDong.isSelected()) {
            trangThai = StatusEntity.ACTIVE;
        } else {
            trangThai = StatusEntity.INACTIVE;
        }

        KhachHang kh = new KhachHang();
        kh.setMaKhachHang(maKhachHang);
        kh.setTenKhachHang(tenKhachHang);
        kh.setGioiTinh(gioiTinh);
        kh.setEmail(email);
        kh.setSoDienThoai(sDT);
        kh.setStatus(trangThai);

        return kh;
    }

    private void showData(int index) {
        txt_maKH.setText(tbl_tTKH.getValueAt(index, 0).toString());
        txt_tenKH.setText(tbl_tTKH.getValueAt(index, 1).toString());
        String gioiTinh = tbl_tTKH.getValueAt(index, 2).toString();
        txt_email.setText(tbl_tTKH.getValueAt(index, 3).toString());
        txt_sDT.setText(tbl_tTKH.getValueAt(index, 4).toString());
        String trangThai = tbl_tTKH.getValueAt(index, 5).toString();
        if (gioiTinh.equalsIgnoreCase("Nam")) {
            rdo_nam.setSelected(true);
        } else {
            rdo_nu.setSelected(true);
        }
        if (trangThai.equalsIgnoreCase("Hoạt động")) {
            rdo_hoatDong.setSelected(true);
        } else {
            rdo_khongHoatDong.setSelected(true);
        }
    }

    private boolean validateFormKhachHangAdd() {
        String maKH = txt_maKH.getText().trim();
        String tenKH = txt_tenKH.getText().trim();
        String email = txt_email.getText().trim();
        String sdt = txt_sDT.getText().trim();
        boolean isNam = rdo_nam.isSelected();
        boolean isNu = rdo_nu.isSelected();
        boolean isHD = rdo_hoatDong.isSelected();
        boolean isKHD = rdo_khongHoatDong.isSelected();

        if (!maKH.matches("^KH\\d+$")) {
            JOptionPane.showMessageDialog(this, "Mã khách hàng phải bắt đầu bằng 'KH' và theo sau là các chữ số, ví dụ: KH001");
            txt_maKH.requestFocus();
            return false;
        }

        if (maKH.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã khách hàng không được để trống");
            txt_maKH.requestFocus();
            return false;
        }
        List<KhachHang> allKH = khSer.getAllKhachHang();
        for (KhachHang kh : allKH) {
            if (kh.getMaKhachHang().equalsIgnoreCase(maKH)) {
                JOptionPane.showMessageDialog(this, "Mã khách hàng " + maKH + " đã tồn tại");
                txt_maKH.requestFocus();
                return false;
            }
        }

        if (tenKH.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên khách hàng không được để trống");
            txt_tenKH.requestFocus();
            return false;
        }
        if (!tenKH.matches("^[\\p{L} ]+$")) {
            JOptionPane.showMessageDialog(this, "Tên khách hàng không được chứa số hoặc ký tự đặc biệt");
            txt_tenKH.requestFocus();
            return false;
        }

        if (!isNam && !isNu) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn giới tính");
            return false;
        }

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email không được để trống");
            txt_email.requestFocus();
            return false;
        }
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            JOptionPane.showMessageDialog(this, "Email không đúng định dạng");
            txt_email.requestFocus();
            return false;
        }

        if (sdt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Số điện thoại không được để trống");
            txt_sDT.requestFocus();
            return false;
        }
        if (!sdt.matches("^0[35789][0-9]{10}$")) {
            JOptionPane.showMessageDialog(this, "Số điện thoại phải hợp lệ : Bắt đầu từ 0 và có 10 hoặc 11 số");
            txt_sDT.requestFocus();
            return false;
        }
        for (KhachHang kh : allKH) {
            if (kh.getSoDienThoai().equalsIgnoreCase(sdt)) {
                JOptionPane.showMessageDialog(this, "Số điện thoại " + sdt + " đã tồn tại");
                txt_sDT.requestFocus();
                return false;
            }
        }

        if (!isHD && !isKHD) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn trạng thái");
            return false;
        }

        return true;
    }

    private boolean validateFormKhachHangUpdate() {
        String maKH = txt_maKH.getText().trim();
        String tenKH = txt_tenKH.getText().trim();
        String email = txt_email.getText().trim();
        String sdt = txt_sDT.getText().trim();
        boolean isNam = rdo_nam.isSelected();
        boolean isNu = rdo_nu.isSelected();
        boolean isHD = rdo_hoatDong.isSelected();
        boolean isKHD = rdo_khongHoatDong.isSelected();

        if (maKH.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Mã khách hàng không được để trống");
            txt_maKH.requestFocus();
            return false;
        }

        if (tenKH.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên khách hàng không được để trống");
            txt_tenKH.requestFocus();
            return false;
        }
        if (!tenKH.matches("^[\\p{L} ]+$")) {
            JOptionPane.showMessageDialog(this, "Tên khách hàng không được chứa số hoặc ký tự đặc biệt");
            txt_tenKH.requestFocus();
            return false;
        }

        if (!isNam && !isNu) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn giới tính");
            return false;
        }

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Email không được để trống");
            txt_email.requestFocus();
            return false;
        }
        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            JOptionPane.showMessageDialog(this, "Email không đúng định dạng");
            txt_email.requestFocus();
            return false;
        }

        if (sdt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Số điện thoại không được để trống");
            txt_sDT.requestFocus();
            return false;
        }
        if (!sdt.matches("^0[35789][0-9]{8}$")) {
            JOptionPane.showMessageDialog(this, "Số điện thoại phải hợp lệ : Bắt đầu từ 0 và có 10 số");
            txt_sDT.requestFocus();
            return false;
        }

        if (!isHD && !isKHD) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn trạng thái");
            return false;
        }

        return true;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        shadowRenderer1 = new duan1.view.layout.swing.shadow.ShadowRenderer();
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        panelShadow1 = new duan1.view.layout.swing.shadow.PanelShadow();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        cbo_gioiTinh = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txt_maKH = new javax.swing.JTextField();
        txt_tenKH = new javax.swing.JTextField();
        txt_sDT = new javax.swing.JTextField();
        txt_email = new javax.swing.JTextField();
        cbo_trangThai = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        rdo_nam = new duan1.view.layout.swing.radio.RadioButtonCustom();
        rdo_nu = new duan1.view.layout.swing.radio.RadioButtonCustom();
        rdo_hoatDong = new duan1.view.layout.swing.radio.RadioButtonCustom();
        rdo_khongHoatDong = new duan1.view.layout.swing.radio.RadioButtonCustom();
        btn_them = new duan1.view.layout.swing.button.MyButton();
        btn_sua = new duan1.view.layout.swing.button.MyButton();
        btn_xoa = new duan1.view.layout.swing.button.MyButton();
        btn_lamMoi = new duan1.view.layout.swing.button.MyButton();
        btn_xuatDS = new duan1.view.layout.swing.button.MyButton();
        panelShadow2 = new duan1.view.layout.swing.shadow.PanelShadow();
        txt_timKiem = new duan1.view.layout.swing.text.TextTimKiem();
        btn_timKiem = new duan1.view.layout.swing.button.MyButton();
        panelBorder1 = new duan1.view.layout.swing.PanelBorder();
        scrollPaneWin111 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_tTKH = new duan1.view.layout.swing.table.Table();
        scrollPaneWin112 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_lSKH = new duan1.view.layout.swing.table.Table();
        jTextField1 = new javax.swing.JTextField();
        lbl_PageKH = new javax.swing.JLabel();
        lbl_PageLS = new javax.swing.JLabel();
        btn_prevLS = new duan1.view.layout.swing.button.MyButton();
        btn_prevKH1 = new duan1.view.layout.swing.button.MyButton();
        btn_nextLS = new duan1.view.layout.swing.button.MyButton();
        btn_nextKH1 = new duan1.view.layout.swing.button.MyButton();

        setBackground(new java.awt.Color(255, 255, 255));

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel10.setText("Thông tin khách hàng");

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel11.setText("Lịch sử giao dịch");

        jLabel12.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel12.setText("Mã Khách Hàng");

        jLabel13.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel13.setText("Tên Khách Hàng");

        cbo_gioiTinh.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        cbo_gioiTinh.setText("Giới tính");

        jLabel15.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel15.setText("Số điện thoại");

        jLabel17.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel17.setText("Email");

        txt_maKH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_maKHActionPerformed(evt);
            }
        });

        txt_tenKH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_tenKHActionPerformed(evt);
            }
        });

        cbo_trangThai.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        cbo_trangThai.setText("Trạng thái");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 204, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Thông tin khách hàng");

        buttonGroup1.add(rdo_nam);
        rdo_nam.setText("Nam");

        rdo_nu.setBackground(new java.awt.Color(255, 0, 0));
        buttonGroup1.add(rdo_nu);
        rdo_nu.setText("Nữ");

        buttonGroup2.add(rdo_hoatDong);
        rdo_hoatDong.setText("Hoạt động");

        rdo_khongHoatDong.setBackground(new java.awt.Color(255, 0, 0));
        buttonGroup2.add(rdo_khongHoatDong);
        rdo_khongHoatDong.setText("Không hoạt động");

        btn_them.setForeground(new java.awt.Color(0, 0, 0));
        btn_them.setText("Thêm");
        btn_them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_themActionPerformed(evt);
            }
        });

        btn_sua.setForeground(new java.awt.Color(0, 0, 0));
        btn_sua.setText("Sửa");
        btn_sua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_suaActionPerformed(evt);
            }
        });

        btn_xoa.setForeground(new java.awt.Color(0, 0, 0));
        btn_xoa.setText("Chuyển trạng thái");
        btn_xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_xoaActionPerformed(evt);
            }
        });

        btn_lamMoi.setForeground(new java.awt.Color(0, 0, 0));
        btn_lamMoi.setText("Làm mới");
        btn_lamMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_lamMoiActionPerformed(evt);
            }
        });

        btn_xuatDS.setForeground(new java.awt.Color(0, 0, 0));
        btn_xuatDS.setText("Xuất Excel");
        btn_xuatDS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_xuatDSActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelShadow1Layout = new javax.swing.GroupLayout(panelShadow1);
        panelShadow1.setLayout(panelShadow1Layout);
        panelShadow1Layout.setHorizontalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbo_gioiTinh, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(panelShadow1Layout.createSequentialGroup()
                                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_maKH, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txt_tenKH, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(100, 100, 100)
                                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(rdo_nu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(panelShadow1Layout.createSequentialGroup()
                                    .addComponent(rdo_nam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cbo_trangThai, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(btn_them, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(btn_sua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(btn_xoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(btn_lamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGap(0, 25, Short.MAX_VALUE)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rdo_khongHoatDong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow1Layout.createSequentialGroup()
                                    .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(txt_sDT, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGap(71, 71, 71))
                                .addComponent(rdo_hoatDong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(82, 82, 82))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelShadow1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btn_xuatDS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(112, 112, 112))))
        );
        panelShadow1Layout.setVerticalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel3)
                .addGap(26, 26, 26)
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(txt_maKH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17)
                    .addComponent(txt_email, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txt_tenKH, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15)
                    .addComponent(txt_sDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbo_gioiTinh)
                            .addComponent(rdo_nam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(16, 16, 16)
                        .addComponent(rdo_nu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11)
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_them, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btn_sua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btn_xoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btn_lamMoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btn_xuatDS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(21, 21, 21))
                    .addGroup(panelShadow1Layout.createSequentialGroup()
                        .addGroup(panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbo_trangThai)
                            .addComponent(rdo_hoatDong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(rdo_khongHoatDong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(51, 51, 51))))
        );

        btn_timKiem.setForeground(new java.awt.Color(0, 0, 0));
        btn_timKiem.setText("Tìm kiếm");
        btn_timKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_timKiemActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelShadow2Layout = new javax.swing.GroupLayout(panelShadow2);
        panelShadow2.setLayout(panelShadow2Layout);
        panelShadow2Layout.setHorizontalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(btn_timKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(txt_timKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 735, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(56, Short.MAX_VALUE))
        );
        panelShadow2Layout.setVerticalGroup(
            panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow2Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(panelShadow2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_timKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_timKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        tbl_tTKH.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Mã KH", "Tên KH", "Giới tính", "Email", "SĐT", "Trạng thái"
            }
        ));
        tbl_tTKH.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_tTKHMouseClicked(evt);
            }
        });
        scrollPaneWin111.setViewportView(tbl_tTKH);

        tbl_lSKH.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mã KH", "Tên KH", "Tổng tiền", "Ngày tạo"
            }
        ));
        tbl_lSKH.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_lSKHMouseClicked(evt);
            }
        });
        scrollPaneWin112.setViewportView(tbl_lSKH);

        jTextField1.setText("jTextField1");

        lbl_PageKH.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        lbl_PageKH.setText("1");

        lbl_PageLS.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        lbl_PageLS.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_PageLS.setText("1");

        btn_prevLS.setForeground(new java.awt.Color(0, 0, 0));
        btn_prevLS.setText("<");
        btn_prevLS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_prevLSActionPerformed(evt);
            }
        });

        btn_prevKH1.setForeground(new java.awt.Color(0, 0, 0));
        btn_prevKH1.setText("<");
        btn_prevKH1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_prevKH1ActionPerformed(evt);
            }
        });

        btn_nextLS.setForeground(new java.awt.Color(0, 0, 0));
        btn_nextLS.setText(">");
        btn_nextLS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_nextLSActionPerformed(evt);
            }
        });

        btn_nextKH1.setForeground(new java.awt.Color(0, 0, 0));
        btn_nextKH1.setText(">");
        btn_nextKH1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_nextKH1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(266, 266, 266)
                .addComponent(btn_prevKH1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lbl_PageKH)
                .addGap(18, 18, 18)
                .addComponent(btn_nextKH1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_prevLS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_PageLS, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_nextLS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 684, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrollPaneWin112, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollPaneWin111, javax.swing.GroupLayout.DEFAULT_SIZE, 195, Short.MAX_VALUE)
                    .addComponent(scrollPaneWin112, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbl_PageLS)
                        .addComponent(btn_prevLS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_nextLS, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lbl_PageKH)
                        .addComponent(btn_prevKH1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_nextKH1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(panelShadow2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(101, 101, 101))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(33, 33, 33))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(48, 48, 48)
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(253, 253, 253))))
            .addGroup(layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(68, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelShadow2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addGap(5, 5, 5)
                .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txt_maKHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_maKHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_maKHActionPerformed

    private void tbl_tTKHMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_tTKHMouseClicked
        index = tbl_tTKH.getSelectedRow();
        this.showData(index);

        int selectedRow = tbl_tTKH.getSelectedRow();
        if (selectedRow >= 0) {
            String maKH = tbl_tTKH.getValueAt(selectedRow, 0).toString();

            showData(selectedRow);

            fillTableLS(maKH);
        }

    }//GEN-LAST:event_tbl_tTKHMouseClicked

    private void txt_tenKHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_tenKHActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_tenKHActionPerformed


    private void tbl_lSKHMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_lSKHMouseClicked
        index = tbl_lSKH.getSelectedRow();
        this.showDataLS(index);
    }//GEN-LAST:event_tbl_lSKHMouseClicked

    private void btn_themActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_themActionPerformed
        if (!validateFormKhachHangAdd()) {
            return; // Dừng nếu form không hợp lệ
        }
        if (khSer.createKhachHang(readFrom()) > 0) {
            fillTable(khSer.getAllKhachHang());
            JOptionPane.showMessageDialog(this, "Thành công");
        } else {
            JOptionPane.showMessageDialog(this, "Thất bại");
        }
        resetKH();
    }//GEN-LAST:event_btn_themActionPerformed

    private void btn_suaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_suaActionPerformed
        if (!validateFormKhachHangUpdate()) {
            return;
        }
        if (khSer.updateKhachHang(readFrom()) > 0) {
            fillTable(khSer.getAllKhachHang());
            JOptionPane.showMessageDialog(this, "Thành công");
        } else {
            JOptionPane.showMessageDialog(this, "Thất bại");
        };
        resetKH();
    }//GEN-LAST:event_btn_suaActionPerformed

    private void btn_xoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_xoaActionPerformed
        index = tbl_tTKH.getSelectedRow();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Mời chọn 1 ô");
            return;
        }
        String maXoa = tbl_tTKH.getValueAt(index, 0).toString();

        if (JOptionPane.showConfirmDialog(this, "Xác nhận", "Bạn có chắc muốn xoá không", JOptionPane.YES_OPTION) == 0) {
            try {
                khSer.deleteKhachHang(maXoa);
                JOptionPane.showMessageDialog(this, "xoá thành công");

                fillTable(khSer.getAllKhachHang());
                resetKH();
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Đã huỷ việc xoá");
        }
    }//GEN-LAST:event_btn_xoaActionPerformed

    private void btn_lamMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_lamMoiActionPerformed
        resetKH();
        fillTable(khSer.getAllKhachHang());
    }//GEN-LAST:event_btn_lamMoiActionPerformed

    private void btn_xuatDSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_xuatDSActionPerformed
        ExcelService exelService = new ExcelService();
        exelService.exportToExcel(tbl_tTKH, tbl_lSKH);
    }//GEN-LAST:event_btn_xuatDSActionPerformed

    private void btn_timKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_timKiemActionPerformed
        String timKiem = txt_timKiem.getText();
        fillTable(khSer.timKiem(timKiem));
    }//GEN-LAST:event_btn_timKiemActionPerformed

    private void btn_prevKH1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_prevKH1ActionPerformed
        if (pageKH > 1) {
            pageKH--;
            fillTable(khSer.getAllKhachHang());
        }
    }//GEN-LAST:event_btn_prevKH1ActionPerformed

    private void btn_nextKH1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nextKH1ActionPerformed

        int totalItems = khSer.getAllKhachHang().size();
        int maxPage = (int) Math.ceil((double) totalItems / limitKH);
        if (pageKH < maxPage) {
            pageKH++;
            fillTable(khSer.getAllKhachHang());
        }
    }//GEN-LAST:event_btn_nextKH1ActionPerformed

    private void btn_prevLSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_prevLSActionPerformed
        if (pageLS > 1) {
            pageLS--;
            fillTableLS(txt_maKH.getText());
        }
    }//GEN-LAST:event_btn_prevLSActionPerformed

    private void btn_nextLSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nextLSActionPerformed
        int totalItems = lsSer.getAllLS(txt_maKH.getText()).size();
        int maxPage = (int) Math.ceil((double) totalItems / limitLS);
        if (pageLS < maxPage) {
            pageLS++;
            fillTableLS(txt_maKH.getText());
        }

    }//GEN-LAST:event_btn_nextLSActionPerformed

    private void resetKH() {
        txt_maKH.setText("");
        txt_tenKH.setText("");
        txt_email.setText("");
        txt_sDT.setText("");
        rdo_nam.setSelected(true);
        rdo_nu.setSelected(false);
        rdo_hoatDong.setSelected(true);
        rdo_khongHoatDong.setSelected(false);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private duan1.view.layout.swing.button.MyButton btn_lamMoi;
    private duan1.view.layout.swing.button.MyButton btn_nextKH1;
    private duan1.view.layout.swing.button.MyButton btn_nextLS;
    private duan1.view.layout.swing.button.MyButton btn_prevKH1;
    private duan1.view.layout.swing.button.MyButton btn_prevLS;
    private duan1.view.layout.swing.button.MyButton btn_sua;
    private duan1.view.layout.swing.button.MyButton btn_them;
    private duan1.view.layout.swing.button.MyButton btn_timKiem;
    private duan1.view.layout.swing.button.MyButton btn_xoa;
    private duan1.view.layout.swing.button.MyButton btn_xuatDS;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.JLabel cbo_gioiTinh;
    private javax.swing.JLabel cbo_trangThai;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lbl_PageKH;
    private javax.swing.JLabel lbl_PageLS;
    private duan1.view.layout.swing.PanelBorder panelBorder1;
    private duan1.view.layout.swing.shadow.PanelShadow panelShadow1;
    private duan1.view.layout.swing.shadow.PanelShadow panelShadow2;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_hoatDong;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_khongHoatDong;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_nam;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_nu;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin111;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin112;
    private duan1.view.layout.swing.shadow.ShadowRenderer shadowRenderer1;
    private duan1.view.layout.swing.table.Table tbl_lSKH;
    private duan1.view.layout.swing.table.Table tbl_tTKH;
    private javax.swing.JTextField txt_email;
    private javax.swing.JTextField txt_maKH;
    private javax.swing.JTextField txt_sDT;
    private javax.swing.JTextField txt_tenKH;
    private duan1.view.layout.swing.text.TextTimKiem txt_timKiem;
    // End of variables declaration//GEN-END:variables
}
