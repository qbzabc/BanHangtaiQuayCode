/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package duan1.view.page.sanpham.sanpham;

import duan1.constant.Permission;
import duan1.entity.SanPhamChiTiet;
import duan1.core.sanpham.response.SPCTResponse;
import duan1.core.sanpham.service.impl.SPCTResponceService;
import duan1.core.sanpham.service.impl.SPCTServiceImpl;
import duan1.core.sanpham.service.impl.SanPhamServiceImpl;
import duan1.entity.ChatLieu;
import duan1.entity.HoaTiet;
import duan1.entity.KichThuoc;
import duan1.entity.KieuDang;
import duan1.entity.SanPham;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import duan1.entity.MauSac;
import duan1.core.sanpham.service.impl.ChatLieuServiceImpl;
import duan1.core.sanpham.service.impl.HoaTietServiceImpl;
import duan1.core.sanpham.service.impl.KichThuocServiceImpl;
import duan1.core.sanpham.service.impl.KieuDangServiceImpl;
import duan1.core.sanpham.service.impl.MauSacServiceImpl;
import duan1.utils.GlobalVariable;
import duan1.utils.Helper;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;
import java.util.Set;
import javax.swing.JOptionPane;

/**
 *
 * @author vuongdactai
 */
public class Form_SanPham extends javax.swing.JPanel {

    DefaultTableModel dtm = new DefaultTableModel();
    SanPhamServiceImpl spSer = new SanPhamServiceImpl();
    SPCTResponceService spctRSer = new SPCTResponceService();
    SPCTServiceImpl spctSer = new SPCTServiceImpl();
    MauSacServiceImpl mss = new MauSacServiceImpl();
    KichThuocServiceImpl kts = new KichThuocServiceImpl();
    KieuDangServiceImpl kds = new KieuDangServiceImpl();
    ChatLieuServiceImpl cls = new ChatLieuServiceImpl();
    HoaTietServiceImpl hts = new HoaTietServiceImpl();
    DecimalFormat format = new DecimalFormat("#,###");

    private int page = 1;
    private int pageSize = 10;
    private int maxPage;

    private double tongBanghi() {
        String hoaTiet = getMaHoaTiet(cbo_TkHoaTiet.getSelectedItem().toString());
        String kieuDang = getMaKieuDang(cbo_TkKieuDang.getSelectedItem().toString());
        String chatLieu = getMaChatLieu(cbo_TkChatLieu.getSelectedItem().toString());
        String kichThuoc = getMaKichThuoc(cbo_TkKichThuoc.getSelectedItem().toString());
        String mauSac = getMaMauSac(cbo_TkMauSac.getSelectedItem().toString());
        String tenSP = cbo_tenSP.getSelectedItem().toString();
        String maSP = getMaSP(tenSP);
        boolean trangThai = rdo_ngungSPCT.isSelected();

        return spctRSer.getTongBanGhi(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac).get(0).getTongBanGhi();
    }

    private double getTongBanGhiSP() {
        String timKiem = txt_TimKiem.getText();
        boolean trangThai = rdo_ngungSP.isSelected();
        return spSer.getTongBanGhiSP(timKiem, trangThai).get(0).getTongBanGhi();
    }

    private void fillSP() {
        page = 1;
        String timKiem = txt_TimKiem.getText();
        boolean trangThai = rdo_ngungSP.isSelected();

        double tongBanGhi = getTongBanGhiSP();
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);

        if (maxPage <= 0) {
            maxPage = 1;
        }
        lb_soTrangSP.setText(page + " / " + maxPage);
        fillData(spSer.getAllByAll(timKiem, trangThai, page, pageSize));
    }

    private void fillCT() {

        String hoaTiet = getMaHoaTiet(cbo_TkHoaTiet.getSelectedItem().toString());
        String kieuDang = getMaKieuDang(cbo_TkKieuDang.getSelectedItem().toString());
        String chatLieu = getMaChatLieu(cbo_TkChatLieu.getSelectedItem().toString());
        String kichThuoc = getMaKichThuoc(cbo_TkKichThuoc.getSelectedItem().toString());
        String mauSac = getMaMauSac(cbo_TkMauSac.getSelectedItem().toString());
        String tenSP = cbo_tenSP.getSelectedItem().toString();
        String maSP = getMaSP(tenSP);
        boolean trangThai = rdo_ngungSPCT.isSelected();

        double tongBanGhi = tongBanghi();
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
        }
        lb_soTrang.setText(page + " / " + maxPage);
        fillDataChiTiet(spctRSer.getChiTietByAll(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));
    }

    /**
     * Creates new form Form_SanPham
     */
    public Form_SanPham() {
        initComponents();
        this.loadTenSP();
        this.fillSP();
        this.fillCT();
        this.loadThuocTinh();
        cbo_ChonThuocTinh.addActionListener(e -> {
            String selectedValue = (String) cbo_ChonThuocTinh.getSelectedItem();

            if (selectedValue != null) {

                switch (selectedValue.trim()) {
                    case "Màu sắc":
                        fillTableMauSac(mss.getAllMauSac());
                        break;
                    case "Chất liệu":
                        fillTableChatLieu(cls.getAllChatLieu());
                        break;
                    case "Hoạ tiết":
                        fillTableHoaTiet(hts.getAllHoaTiet());
                        break;
                    case "Kiểu dáng":
                        fillTableKieuDang(kds.getAllKieuDang());
                        break;
                    case "Kích thước":
                        fillTableKichThuoc(kts.getAllKichThuoc());
                        break;

                }
            }
        });
        updateButtonsBasedOnPermissions();
    }

    private void updateButtonsBasedOnPermissions() {
        Set<Permission> permissions = (Set<Permission>) GlobalVariable.getGlobalvariables("USER_PERMISSIONS");
        btn_Them.setEnabled(permissions.contains(Permission.ADD_SANPHAM));
        btn_Them.setToolTipText(permissions.contains(Permission.ADD_SANPHAM) ? "" : "Bạn không có quyền thêm sản phẩm");
        btn_Sua.setEnabled(permissions.contains(Permission.EDIT_SANPHAM));
        btn_Sua.setToolTipText(permissions.contains(Permission.EDIT_SANPHAM) ? "" : "Bạn không có quyền sửa sản phẩm");
        btn_Xoa.setEnabled(permissions.contains(Permission.DELETE_SANPHAM));
        btn_Xoa.setToolTipText(permissions.contains(Permission.DELETE_SANPHAM) ? "" : "Bạn không có quyền xóa sản phẩm sản phẩm chi tiết");
        btn_ThemCTSP.setEnabled(permissions.contains(Permission.ADD_SANPHAM));
        btn_ThemCTSP.setToolTipText(permissions.contains(Permission.ADD_SANPHAM) ? "" : "Bạn không có quyền thêm sản phẩm chi tiết");
        btn_SuaCTSP.setEnabled(permissions.contains(Permission.EDIT_SANPHAM));
        btn_SuaCTSP.setToolTipText(permissions.contains(Permission.EDIT_SANPHAM) ? "" : "Bạn không có quyền sửa sản phẩm chi tiết");
        btn_XoaCTSP.setEnabled(permissions.contains(Permission.DELETE_SANPHAM));
        btn_XoaCTSP.setToolTipText(permissions.contains(Permission.DELETE_SANPHAM) ? "" : "Bạn không có quyền xóa sản phẩm chi tiết");
        btn_ThemThuocTinh.setEnabled(permissions.contains(Permission.ADD_SANPHAM));
        btn_ThemThuocTinh.setToolTipText(permissions.contains(Permission.ADD_SANPHAM) ? "" : "Bạn không có quyền thêm thuộc tính");
        btn_SuaThuocTinh.setEnabled(permissions.contains(Permission.EDIT_SANPHAM));
        btn_SuaThuocTinh.setToolTipText(permissions.contains(Permission.EDIT_SANPHAM) ? "" : "Bạn không có quyền sửa thuộc tính");
        btn_XoaThuocTinh.setEnabled(permissions.contains(Permission.DELETE_SANPHAM));
        btn_XoaThuocTinh.setToolTipText(permissions.contains(Permission.DELETE_SANPHAM) ? "" : "Bạn không có quyền xóa thuộc tính");
    }

    private void removeAllThuocTinh() {
        cbo_ChatLieu.removeAllItems();
        cbo_HoaTiet.removeAllItems();
        cbo_KieuDang.removeAllItems();
        cbo_MauSac.removeAllItems();
        cbo_KichThuoc.removeAllItems();
        cbo_TkChatLieu.removeAllItems();
        cbo_TkHoaTiet.removeAllItems();
        cbo_TkKichThuoc.removeAllItems();
        cbo_TkKieuDang.removeAllItems();
        cbo_TkMauSac.removeAllItems();
        cbo_TkChatLieu.addItem("Chất liệu");
        cbo_TkHoaTiet.addItem("Hoạ tiết");
        cbo_TkKichThuoc.addItem("Kích thước");
        cbo_TkKieuDang.addItem("Kiểu dáng");
        cbo_TkMauSac.addItem("Màu sắc");

    }

    private void loadThuocTinh() {
        removeAllThuocTinh();
        List<MauSac> msList = mss.getAllMauSacHD();
        for (MauSac ms : msList) {

            cbo_MauSac.addItem(ms.getTenMauSac());
            cbo_TkMauSac.addItem(ms.getTenMauSac());
        }

        List<KichThuoc> ktList = kts.getAllKichThuocHD();
        for (KichThuoc kt : ktList) {
            cbo_KichThuoc.addItem(kt.getTenKichThuoc());
            cbo_TkKichThuoc.addItem(kt.getTenKichThuoc());
        }

        List<KieuDang> kdList = kds.getAllKieuDang();
        for (KieuDang kd : kdList) {
            cbo_KieuDang.addItem(kd.getTenKieuDang());
            cbo_TkKieuDang.addItem(kd.getTenKieuDang());
        }

        List<ChatLieu> clList = cls.getAllChatLieuHD();
        for (ChatLieu cl : clList) {
            cbo_ChatLieu.addItem(cl.getTenChatLieu());
            cbo_TkChatLieu.addItem(cl.getTenChatLieu());
        }

        List<HoaTiet> htList = hts.getAllHoaTietHD();
        for (HoaTiet ht : htList) {
            cbo_HoaTiet.addItem(ht.getTenHoaTiet());
            cbo_TkHoaTiet.addItem(ht.getTenHoaTiet());
        }

    }

    private String getMaMauSac(String tenMauSac) {
        List<MauSac> msList = mss.getAllMauSac();
        for (MauSac ms : msList) {
            if (ms.getTenMauSac().equalsIgnoreCase(tenMauSac)) {
                return ms.getId();
            }
        }
        return null;
    }

    private String getMaKichThuoc(String tenKichThuoc) {
        List<KichThuoc> ktList = kts.getAllKichThuoc();
        for (KichThuoc kt : ktList) {
            if (kt.getTenKichThuoc().equalsIgnoreCase(tenKichThuoc)) {
                return kt.getId();
            }
        }
        return null;
    }

    private String getMaHoaTiet(String tenHoaTiet) {
        List<HoaTiet> htList = hts.getAllHoaTiet();
        for (HoaTiet ht : htList) {
            if (ht.getTenHoaTiet().equalsIgnoreCase(tenHoaTiet)) {
                return ht.getId();
            }
        }
        return null;
    }

    private String getMaChatLieu(String tenChatLieuVai) {
        List<ChatLieu> clList = cls.getAllChatLieu();
        for (ChatLieu cl : clList) {
            if (cl.getTenChatLieu().equalsIgnoreCase(tenChatLieuVai)) {
                return cl.getId();
            }
        }
        return null;
    }

    private String getMaKieuDang(String tenKieuDang) {
        List<KieuDang> kdList = kds.getAllKieuDang();
        for (KieuDang kd : kdList) {
            if (kd.getTenKieuDang().equalsIgnoreCase(tenKieuDang)) {
                return kd.getId();
            }
        }
        return null;
    }

    private void loadTenSP() {
        ActionListener[] listeners = cbo_tenSP.getActionListeners();

        for (ActionListener listener : listeners) {
            cbo_tenSP.removeActionListener(listener);
        }

        cbo_tenSP.removeAllItems();
        cbo_tenSP.addItem("Tên sản phẩm");

        List<SanPham> SPList = spSer.getAllByTTSanPhamRI();

        if (SPList != null && !SPList.isEmpty()) {
            for (SanPham sp : SPList) {
                cbo_tenSP.addItem(sp.getTenSanPham());
            }
        } else {
            cbo_tenSP.addItem("Không có sản phẩm");
        }

        for (ActionListener listener : listeners) {
            cbo_tenSP.addActionListener(listener);
        }

        if (cbo_tenSP.getItemCount() > 0) {
            cbo_tenSP.setSelectedIndex(0);
        }
    }

    private void getTenSPCT() {
        StringBuilder tenSPCT = new StringBuilder();

        Object tenSP = cbo_tenSP.getSelectedItem();
        Object mauSac = cbo_MauSac.getSelectedItem();
        Object kichThuoc = cbo_KichThuoc.getSelectedItem();
        Object kieuDang = cbo_KieuDang.getSelectedItem();
        Object chatLieu = cbo_ChatLieu.getSelectedItem();
        Object hoaTiet = cbo_HoaTiet.getSelectedItem();

        tenSPCT.append(tenSP != null ? tenSP.toString() : "");
        tenSPCT.append(" ");
        tenSPCT.append(mauSac != null ? mauSac.toString() : "");
        tenSPCT.append(" ");
        tenSPCT.append(kichThuoc != null ? kichThuoc.toString() : "");
        tenSPCT.append(" ");
        tenSPCT.append(kieuDang != null ? kieuDang.toString() : "");
        tenSPCT.append(" ");
        tenSPCT.append(chatLieu != null ? chatLieu.toString() : "");
        tenSPCT.append(" ");
        tenSPCT.append(hoaTiet != null ? hoaTiet.toString() : "");

        txt_tenSPCT.setText(tenSPCT.toString());
    }

    private String getMaSP(String TenSP) {
        List<SanPham> SPList = spSer.getAllSanPhamRI();
        for (SanPham sp : SPList) {
            if (TenSP.equalsIgnoreCase(sp.getTenSanPham())) {
                return sp.getMaSanPham();
            }
        }
        return null;
    }

    private void fillData(List<SanPham> lists) {
        dtm = (DefaultTableModel) tbl_SanPham.getModel();
        dtm.setRowCount(0);
        for (SanPham sp : lists) {
            dtm.addRow(new Object[]{
                sp.getMaSanPham(), sp.getTenSanPham(), sp.getStatus().toString().equalsIgnoreCase("ACTIVE") ? "Hoạt động" : "Ngưng hoạt động"
            });
        }

    }

    private void fillDataChiTiet(List<SPCTResponse> lists) {
        dtm = (DefaultTableModel) tbl_SPCT.getModel();
        dtm.setRowCount(0);
        for (SPCTResponse spct : lists) {
            dtm.addRow(new Object[]{
                spct.getMaSPCT(), spct.getTenSanPham(), format.format(spct.getGiaNhap()), format.format(spct.getDonGia()), spct.getSoLuong(), spct.getMauSac(),
                spct.getKichThuoc(), spct.getChatLieu(), spct.getKieuDang(), spct.getHoaTiet(), spct.getStatus().toString().equalsIgnoreCase("ACTIVE") ? "Hoạt động" : "Ngưng hoạt động"
            });
        }

    }

    private void showData(int index) {
        txt_maSanPham.setText(tbl_SanPham.getValueAt(index, 0).toString());
        txt_tenSanPham.setText(tbl_SanPham.getValueAt(index, 1).toString());
        if (tbl_SanPham.getValueAt(index, 2).toString().equalsIgnoreCase("hoạt động")) {
            rdo_hoatDongSP.setSelected(true);
        } else {
            rdo_ngungSP.setSelected(true);
        }
    }

    private MauSac readFormMauSac() {
        String tenMauSac;
        String maMauSac;
        maMauSac = txt_MaThuocTinh.getText().trim();
        tenMauSac = txt_TenThuocTinh.getText().trim();

        if (maMauSac.isBlank()) {
            JOptionPane.showMessageDialog(this, "Mã trống.");
            txt_MaThuocTinh.requestFocus();
            return null;
        }
        if (tenMauSac.isBlank()) {
            JOptionPane.showMessageDialog(this, "Tên trống.");
            txt_TenThuocTinh.requestFocus();
            return null;
        }

        if (!maMauSac.matches("^(MS)\\d{3}$")) {
            JOptionPane.showMessageDialog(this, "Mã  phải có dạng MS + 3 số");
            txt_MaThuocTinh.requestFocus();
            return null;
        }

        return new MauSac(maMauSac, tenMauSac);
    }

    private KichThuoc readFormKichThuoc() {
        String tenKichThuoc;
        String maKichThuoc;
        maKichThuoc = txt_MaThuocTinh.getText().trim();
        tenKichThuoc = txt_TenThuocTinh.getText().trim();

        if (maKichThuoc.isBlank()) {
            JOptionPane.showMessageDialog(this, "Mã trống.");
            txt_MaThuocTinh.requestFocus();
            return null;
        }

        if (tenKichThuoc.isBlank()) {
            JOptionPane.showMessageDialog(this, "Tên trống.");
            txt_TenThuocTinh.requestFocus();
            return null;
        }

        if (!maKichThuoc.matches("^(MKTQ||MKTA)\\d{3}$")) {
            JOptionPane.showMessageDialog(this, "Mã  phải có dạng MKTQ hoặc MKTA + 3 số");
            txt_MaThuocTinh.requestFocus();
            return null;
        }

        return new KichThuoc(maKichThuoc, tenKichThuoc);
    }

    private KieuDang readFormKieuDang() {
        String tenKieuDang;
        String maKieuDang;
        maKieuDang = txt_MaThuocTinh.getText().trim();
        tenKieuDang = txt_TenThuocTinh.getText().trim();

        if (maKieuDang.isBlank()) {
            JOptionPane.showMessageDialog(this, "Mã trống.");
            txt_MaThuocTinh.requestFocus();
            return null;
        }

        if (tenKieuDang.isBlank()) {
            JOptionPane.showMessageDialog(this, "Tên trống.");
            txt_TenThuocTinh.requestFocus();
            return null;
        }
        if (!maKieuDang.matches("^(MKDA||MKDQ)\\d{3}$")) {
            JOptionPane.showMessageDialog(this, "Mã phải có dạng MKDA hoặc MKDQ + 3 số");
            txt_MaThuocTinh.requestFocus();
            return null;
        }

        return new KieuDang(maKieuDang, tenKieuDang);
    }

    private ChatLieu readFormChatLieu() {
        String tenChatLieu;
        String maChatLieu;
        maChatLieu = txt_MaThuocTinh.getText().trim();
        tenChatLieu = txt_TenThuocTinh.getText().trim();

        if (maChatLieu.isBlank()) {
            JOptionPane.showMessageDialog(this, "Mã trống.");
            txt_MaThuocTinh.requestFocus();
            return null;
        }

        if (tenChatLieu.isBlank()) {
            JOptionPane.showMessageDialog(this, "Tên trống.");
            txt_TenThuocTinh.requestFocus();
            return null;
        }

        if (!maChatLieu.matches("^(CLV)\\d{3}$")) {
            JOptionPane.showMessageDialog(this, "Mã phải có dạng CLV + 3 số");
            txt_MaThuocTinh.requestFocus();
            return null;
        }

        return new ChatLieu(maChatLieu, tenChatLieu);
    }

    private HoaTiet readFormHoaTiet() {
        String tenHoaTiet;
        String maHoaTiet;
        maHoaTiet = txt_MaThuocTinh.getText().trim();
        tenHoaTiet = txt_TenThuocTinh.getText().trim();

        if (maHoaTiet.isBlank()) {
            JOptionPane.showMessageDialog(this, "Mã trống.");
            txt_MaThuocTinh.requestFocus();
            return null;
        }

        if (tenHoaTiet.isBlank()) {
            JOptionPane.showMessageDialog(this, "Tên trống.");
            txt_TenThuocTinh.requestFocus();
            return null;
        }

        if (!maHoaTiet.matches("^(MHT)\\d{3}$")) {
            JOptionPane.showMessageDialog(this, "Mã phải có dạng MHT + 3 số");
            txt_MaThuocTinh.requestFocus();
            return null;
        }

        return new HoaTiet(maHoaTiet, tenHoaTiet);
    }

    private void fillTableMauSac(List<MauSac> list) {
        dtm = (DefaultTableModel) tbl_ThuocTinh.getModel();
        dtm.setRowCount(0);
        for (MauSac x : list) {
            dtm.addRow(new Object[]{
                x.getMaMauSac(), x.getTenMauSac(), x.getStatus().toString().equalsIgnoreCase("ACTIVE") ? "Hoạt động" : "Ngưng hoạt động"
            });
        }
    }

    private void fillTableHoaTiet(List<HoaTiet> list) {
        dtm = (DefaultTableModel) tbl_ThuocTinh.getModel();
        dtm.setRowCount(0);
        for (HoaTiet x : list) {
            dtm.addRow(new Object[]{
                x.getMaHoaTiet(), x.getTenHoaTiet(), x.getStatus().toString().equalsIgnoreCase("ACTIVE") ? "Hoạt động" : "Ngưng hoạt động"
            });
        }
    }

    private void fillTableKichThuoc(List<KichThuoc> list) {
        dtm = (DefaultTableModel) tbl_ThuocTinh.getModel();
        dtm.setRowCount(0);
        for (KichThuoc x : list) {
            dtm.addRow(new Object[]{
                x.getMaKichThuoc(), x.getTenKichThuoc(), x.getStatus().toString().equalsIgnoreCase("ACTIVE") ? "Hoạt động" : "Ngưng hoạt động"
            });
        }
    }

    private void fillTableKieuDang(List<KieuDang> list) {
        dtm = (DefaultTableModel) tbl_ThuocTinh.getModel();
        dtm.setRowCount(0);
        for (KieuDang x : list) {
            dtm.addRow(new Object[]{
                x.getMaKieuDang(), x.getTenKieuDang(), x.getStatus().toString().equalsIgnoreCase("ACTIVE") ? "Hoạt động" : "Ngưng hoạt động"
            });
        }
    }

    private void fillTableChatLieu(List<ChatLieu> list) {
        dtm = (DefaultTableModel) tbl_ThuocTinh.getModel();
        dtm.setRowCount(0);
        for (ChatLieu x : list) {
            dtm.addRow(new Object[]{
                x.getMaChatLieu(), x.getTenChatLieu(), x.getStatus().toString().equalsIgnoreCase("ACTIVE") ? "Hoạt động" : "Ngưng hoạt động"
            });
        }
    }

    private void showDataThuocTinh(int index) {
        txt_MaThuocTinh.setText(tbl_ThuocTinh.getValueAt(index, 0).toString());
        txt_TenThuocTinh.setText(tbl_ThuocTinh.getValueAt(index, 1).toString());
        if (tbl_ThuocTinh.getValueAt(index, 2).toString().equalsIgnoreCase("hoạt động")) {
            rdo_hoatDongThuocTinh.setSelected(true);
        } else {
            rdo_ngungThuocTinh.setSelected(true);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form. WARNING: Do NOT modify this code. The content of this method is always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        shadowRenderer1 = new duan1.view.layout.swing.shadow.ShadowRenderer();
        shadowRenderer2 = new duan1.view.layout.swing.shadow.ShadowRenderer();
        shadowRenderer3 = new duan1.view.layout.swing.shadow.ShadowRenderer();
        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        tabbedPane = new duan1.view.layout.swing.tabbed.MaterialTabbed();
        panel_SanPham = new duan1.view.layout.swing.shadow.PanelShadow();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txt_maSanPham = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txt_tenSanPham = new javax.swing.JTextField();
        rdo_hoatDongSP = new duan1.view.layout.swing.radio.RadioButtonCustom();
        rdo_ngungSP = new duan1.view.layout.swing.radio.RadioButtonCustom();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btn_Them = new duan1.view.layout.swing.button.MyButton();
        btn_Sua = new duan1.view.layout.swing.button.MyButton();
        btn_Xoa = new duan1.view.layout.swing.button.MyButton();
        txt_TimKiem = new duan1.view.layout.swing.text.TextTimKiem();
        scrollPaneWin111 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_SanPham = new duan1.view.layout.swing.table.Table();
        btn_tienSP = new duan1.view.layout.swing.button.MyButton();
        lb_soTrangSP = new javax.swing.JLabel();
        btn_luiSP = new duan1.view.layout.swing.button.MyButton();
        panel_ChiTietSP = new duan1.view.layout.swing.shadow.PanelShadow();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        scrollPaneWin112 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_SPCT = new duan1.view.layout.swing.table.Table();
        jLabel6 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txt_SL = new javax.swing.JTextField();
        txt_MaSPCT = new javax.swing.JTextField();
        txt_DonGia = new javax.swing.JTextField();
        txt_GiaNhap = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        btn_XoaCTSP = new duan1.view.layout.swing.button.MyButton();
        btn_SuaCTSP = new duan1.view.layout.swing.button.MyButton();
        btn_ThemCTSP = new duan1.view.layout.swing.button.MyButton();
        cbo_tenSP = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        cbo_ChatLieu = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        cbo_KichThuoc = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        jLabel13 = new javax.swing.JLabel();
        cbo_KieuDang = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        cbo_HoaTiet = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        jLabel11 = new javax.swing.JLabel();
        cbo_MauSac = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        jLabel16 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        rdo_hoatDongSPCT = new duan1.view.layout.swing.radio.RadioButtonCustom();
        rdo_ngungSPCT = new duan1.view.layout.swing.radio.RadioButtonCustom();
        cbo_TkHoaTiet = new javax.swing.JComboBox<>();
        cbo_TkKieuDang = new javax.swing.JComboBox<>();
        cbo_TkChatLieu = new javax.swing.JComboBox<>();
        cbo_TkKichThuoc = new javax.swing.JComboBox<>();
        cbo_TkMauSac = new javax.swing.JComboBox<>();
        btn_TimKiemCTSP = new duan1.view.layout.swing.button.MyButton();
        btn_tien = new duan1.view.layout.swing.button.MyButton();
        btn_lui = new duan1.view.layout.swing.button.MyButton();
        lb_soTrang = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_tenSPCT = new javax.swing.JTextArea();
        panel_ThuocTinh = new duan1.view.layout.swing.shadow.PanelShadow();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        btn_ThemThuocTinh = new duan1.view.layout.swing.button.MyButton();
        btn_SuaThuocTinh = new duan1.view.layout.swing.button.MyButton();
        btn_XoaThuocTinh = new duan1.view.layout.swing.button.MyButton();
        scrollPaneWin113 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_ThuocTinh = new duan1.view.layout.swing.table.Table();
        jLabel22 = new javax.swing.JLabel();
        cbo_ChonThuocTinh = new javax.swing.JComboBox<>();
        txt_MaThuocTinh = new javax.swing.JTextField();
        txt_TenThuocTinh = new javax.swing.JTextField();
        rdo_hoatDongThuocTinh = new duan1.view.layout.swing.radio.RadioButtonCustom();
        rdo_ngungThuocTinh = new duan1.view.layout.swing.radio.RadioButtonCustom();
        jLabel5 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(244, 244, 244));
        setPreferredSize(new java.awt.Dimension(1066, 657));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("Mã Sản Phẩm");

        txt_maSanPham.setEditable(false);

        jLabel2.setText("Tên Sản Phẩm");

        rdo_hoatDongSP.setBackground(new java.awt.Color(102, 255, 255));
        buttonGroup1.add(rdo_hoatDongSP);
        rdo_hoatDongSP.setText("Hoạt Động");
        rdo_hoatDongSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_hoatDongSPActionPerformed(evt);
            }
        });

        rdo_ngungSP.setBackground(new java.awt.Color(255, 0, 51));
        buttonGroup1.add(rdo_ngungSP);
        rdo_ngungSP.setText("Ngưng hoạt động");
        rdo_ngungSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_ngungSPActionPerformed(evt);
            }
        });

        jLabel4.setText("Trạng thái");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(291, 291, 291)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(rdo_hoatDongSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(rdo_ngungSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(119, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(txt_maSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(85, 85, 85)
                .addComponent(jLabel2)
                .addGap(37, 37, 37)
                .addComponent(txt_tenSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(108, 108, 108))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txt_maSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txt_tenSanPham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdo_hoatDongSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rdo_ngungSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        btn_Them.setForeground(new java.awt.Color(0, 0, 0));
        btn_Them.setText("Thêm");
        btn_Them.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ThemActionPerformed(evt);
            }
        });

        btn_Sua.setForeground(new java.awt.Color(0, 0, 0));
        btn_Sua.setText("Cập nhập");
        btn_Sua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SuaActionPerformed(evt);
            }
        });

        btn_Xoa.setForeground(new java.awt.Color(0, 0, 0));
        btn_Xoa.setText("Chuyển đổi");
        btn_Xoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_XoaActionPerformed(evt);
            }
        });

        txt_TimKiem.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txt_TimKiemCaretUpdate(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_Them, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68)
                .addComponent(btn_Sua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69)
                .addComponent(btn_Xoa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 286, Short.MAX_VALUE)
                .addComponent(txt_TimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel4Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btn_Sua, btn_Them, btn_Xoa});

        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_Them, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_Sua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_Xoa, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_TimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel4Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btn_Sua, btn_Them, btn_Xoa});

        tbl_SanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã sản phẩm", "Tên sản phẩm", "Hoạt động"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbl_SanPham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_SanPhamMouseClicked(evt);
            }
        });
        scrollPaneWin111.setViewportView(tbl_SanPham);

        btn_tienSP.setForeground(new java.awt.Color(0, 0, 0));
        btn_tienSP.setText(">");
        btn_tienSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tienSPActionPerformed(evt);
            }
        });

        lb_soTrangSP.setFont(new java.awt.Font("Helvetica Neue", 1, 15)); // NOI18N
        lb_soTrangSP.setText("Trang");

        btn_luiSP.setForeground(new java.awt.Color(0, 0, 0));
        btn_luiSP.setText("<");
        btn_luiSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_luiSPActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel_SanPhamLayout = new javax.swing.GroupLayout(panel_SanPham);
        panel_SanPham.setLayout(panel_SanPhamLayout);
        panel_SanPhamLayout.setHorizontalGroup(
            panel_SanPhamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_SanPhamLayout.createSequentialGroup()
                .addGroup(panel_SanPhamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_SanPhamLayout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panel_SanPhamLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addGroup(panel_SanPhamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 1046, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(0, 125, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_SanPhamLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_luiSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(lb_soTrangSP)
                .addGap(30, 30, 30)
                .addComponent(btn_tienSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(72, 72, 72))
        );
        panel_SanPhamLayout.setVerticalGroup(
            panel_SanPhamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_SanPhamLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panel_SanPhamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_tienSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_luiSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_soTrangSP))
                .addGap(23, 23, 23))
        );

        tabbedPane.addTab("Sản Phẩm", panel_SanPham);

        jLabel7.setText("Mã SPCT");

        jLabel8.setText("Tên sản phẩm");

        jLabel9.setText("Số lượng");

        tbl_SPCT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã Sản phẩm CT", "Tên sản phẩm", "Giá nhập", "Đơn giá", "Số lượng", "Màu sắc", "Kích thước", "Chất liệu", "Kiểu dáng", "Hoạ tiết", "Hoạt động"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbl_SPCT.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_SPCTMouseClicked(evt);
            }
        });
        scrollPaneWin112.setViewportView(tbl_SPCT);
        if (tbl_SPCT.getColumnModel().getColumnCount() > 0) {
            tbl_SPCT.getColumnModel().getColumn(0).setPreferredWidth(180);
            tbl_SPCT.getColumnModel().getColumn(0).setMaxWidth(200);
        }

        jLabel6.setText("Giá nhập");

        jLabel10.setText("Đơn giá");

        txt_MaSPCT.setEditable(false);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        btn_XoaCTSP.setForeground(new java.awt.Color(0, 0, 0));
        btn_XoaCTSP.setText("Chuyển đổi");
        btn_XoaCTSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_XoaCTSPActionPerformed(evt);
            }
        });

        btn_SuaCTSP.setForeground(new java.awt.Color(0, 0, 0));
        btn_SuaCTSP.setText("Cập nhập");
        btn_SuaCTSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SuaCTSPActionPerformed(evt);
            }
        });

        btn_ThemCTSP.setForeground(new java.awt.Color(0, 0, 0));
        btn_ThemCTSP.setText("Thêm");
        btn_ThemCTSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ThemCTSPActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(41, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(btn_ThemCTSP, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_SuaCTSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btn_XoaCTSP, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel1Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btn_SuaCTSP, btn_ThemCTSP, btn_XoaCTSP});

        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_ThemCTSP, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_SuaCTSP, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_XoaCTSP, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        cbo_tenSP.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tên sản phẩm" }));
        cbo_tenSP.setToolTipText("");
        cbo_tenSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_tenSPActionPerformed(evt);
            }
        });

        jLabel3.setText("Tên SPCT");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        jLabel15.setText("Kiểu dáng");

        cbo_ChatLieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_ChatLieuActionPerformed(evt);
            }
        });

        cbo_KichThuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_KichThuocActionPerformed(evt);
            }
        });

        jLabel13.setText("Kích thước");

        cbo_KieuDang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_KieuDangActionPerformed(evt);
            }
        });

        cbo_HoaTiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_HoaTietActionPerformed(evt);
            }
        });

        jLabel11.setText("Màu sắc");

        cbo_MauSac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_MauSacActionPerformed(evt);
            }
        });

        jLabel16.setText("Hoạ tiết");

        jLabel14.setText("Chất liệu");

        rdo_hoatDongSPCT.setBackground(new java.awt.Color(0, 255, 255));
        buttonGroup2.add(rdo_hoatDongSPCT);
        rdo_hoatDongSPCT.setText("Hoạt động");
        rdo_hoatDongSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_hoatDongSPCTActionPerformed(evt);
            }
        });

        rdo_ngungSPCT.setBackground(new java.awt.Color(255, 51, 51));
        buttonGroup2.add(rdo_ngungSPCT);
        rdo_ngungSPCT.setText("Ngừng hoạt động");
        rdo_ngungSPCT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_ngungSPCTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(rdo_hoatDongSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(rdo_ngungSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(jLabel16)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbo_HoaTiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(jLabel14)
                            .addGap(33, 33, 33)
                            .addComponent(cbo_ChatLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(jLabel15)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbo_KieuDang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(jLabel13)
                            .addGap(18, 18, 18)
                            .addComponent(cbo_KichThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel5Layout.createSequentialGroup()
                            .addComponent(jLabel11)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbo_MauSac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbo_MauSac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(cbo_KichThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbo_KieuDang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbo_ChatLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbo_HoaTiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdo_hoatDongSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rdo_ngungSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        cbo_TkHoaTiet.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hoạ tiết" }));

        cbo_TkKieuDang.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Kiểu dáng" }));

        cbo_TkChatLieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chất liệu" }));

        cbo_TkKichThuoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Kích thước" }));

        cbo_TkMauSac.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Màu sắc" }));

        btn_TimKiemCTSP.setForeground(new java.awt.Color(0, 0, 0));
        btn_TimKiemCTSP.setText("Tìm kiếm");
        btn_TimKiemCTSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_TimKiemCTSPActionPerformed(evt);
            }
        });

        btn_tien.setForeground(new java.awt.Color(0, 0, 0));
        btn_tien.setText(">");
        btn_tien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tienActionPerformed(evt);
            }
        });

        btn_lui.setForeground(new java.awt.Color(0, 0, 0));
        btn_lui.setText("<");
        btn_lui.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_luiActionPerformed(evt);
            }
        });

        lb_soTrang.setFont(new java.awt.Font("Helvetica Neue", 1, 15)); // NOI18N
        lb_soTrang.setText("Trang");

        txt_tenSPCT.setEditable(false);
        txt_tenSPCT.setColumns(20);
        txt_tenSPCT.setLineWrap(true);
        txt_tenSPCT.setRows(5);
        txt_tenSPCT.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txt_tenSPCT);

        javax.swing.GroupLayout panel_ChiTietSPLayout = new javax.swing.GroupLayout(panel_ChiTietSP);
        panel_ChiTietSP.setLayout(panel_ChiTietSPLayout);
        panel_ChiTietSPLayout.setHorizontalGroup(
            panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_ChiTietSPLayout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_ChiTietSPLayout.createSequentialGroup()
                        .addComponent(cbo_TkHoaTiet, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(cbo_TkKieuDang, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(cbo_TkChatLieu, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(cbo_TkKichThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(cbo_TkMauSac, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(btn_TimKiemCTSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(138, 138, 138))
                    .addGroup(panel_ChiTietSPLayout.createSequentialGroup()
                        .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel7)
                            .addComponent(jLabel9)
                            .addComponent(jLabel6)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_DonGia, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)
                            .addComponent(txt_GiaNhap, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)
                            .addComponent(txt_MaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_SL, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbo_tenSP, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panel_ChiTietSPLayout.createSequentialGroup()
                                .addGap(70, 70, 70)
                                .addComponent(jLabel8))
                            .addGroup(panel_ChiTietSPLayout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(48, 48, 48))))
            .addGroup(panel_ChiTietSPLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(scrollPaneWin112, javax.swing.GroupLayout.PREFERRED_SIZE, 1073, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 111, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_ChiTietSPLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_lui, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(lb_soTrang)
                .addGap(30, 30, 30)
                .addComponent(btn_tien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55))
        );

        panel_ChiTietSPLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {jLabel10, jLabel6, jLabel7, jLabel8, jLabel9});

        panel_ChiTietSPLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {txt_DonGia, txt_GiaNhap, txt_MaSPCT, txt_SL});

        panel_ChiTietSPLayout.setVerticalGroup(
            panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_ChiTietSPLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panel_ChiTietSPLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_MaSPCT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(18, 18, 18)
                        .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(txt_SL, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(15, 15, 15)
                        .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_GiaNhap, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(15, 15, 15)
                        .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txt_DonGia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_ChiTietSPLayout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(2, 2, 2)
                        .addComponent(cbo_tenSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbo_TkHoaTiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_TkKieuDang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_TkChatLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_TkKichThuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_TkMauSac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panel_ChiTietSPLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(btn_TimKiemCTSP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(scrollPaneWin112, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel_ChiTietSPLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_tien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_lui, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lb_soTrang))
                .addContainerGap(34, Short.MAX_VALUE))
        );

        tabbedPane.addTab("Chi tiết sản phẩm", panel_ChiTietSP);

        jLabel19.setText("Mã thuộc tính");

        jLabel20.setText("Tên thuộc tính");

        btn_ThemThuocTinh.setForeground(new java.awt.Color(0, 0, 0));
        btn_ThemThuocTinh.setText("Thêm");
        btn_ThemThuocTinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ThemThuocTinhActionPerformed(evt);
            }
        });

        btn_SuaThuocTinh.setForeground(new java.awt.Color(0, 0, 0));
        btn_SuaThuocTinh.setText("Cập nhập");
        btn_SuaThuocTinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SuaThuocTinhActionPerformed(evt);
            }
        });

        btn_XoaThuocTinh.setForeground(new java.awt.Color(0, 0, 0));
        btn_XoaThuocTinh.setText("Chuyển đổi");
        btn_XoaThuocTinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_XoaThuocTinhActionPerformed(evt);
            }
        });

        tbl_ThuocTinh.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Mã thuộc tính", "Tên thuộc tính", "Hoạt động"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tbl_ThuocTinh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_ThuocTinhMouseClicked(evt);
            }
        });
        scrollPaneWin113.setViewportView(tbl_ThuocTinh);

        jLabel22.setFont(new java.awt.Font("Helvetica Neue", 1, 16)); // NOI18N
        jLabel22.setText("Kiểu thuộc tính");

        cbo_ChonThuocTinh.setFont(new java.awt.Font("Helvetica Neue", 1, 16)); // NOI18N
        cbo_ChonThuocTinh.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Chọn thuộc tính", "Kích thước", "Màu sắc", "Chất liệu", "Kiểu dáng", "Hoạ tiết" }));
        cbo_ChonThuocTinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_ChonThuocTinhActionPerformed(evt);
            }
        });

        txt_MaThuocTinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_MaThuocTinhActionPerformed(evt);
            }
        });

        rdo_hoatDongThuocTinh.setBackground(new java.awt.Color(102, 255, 255));
        buttonGroup3.add(rdo_hoatDongThuocTinh);
        rdo_hoatDongThuocTinh.setSelected(true);
        rdo_hoatDongThuocTinh.setText("Hoạt Động");
        rdo_hoatDongThuocTinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_hoatDongThuocTinhActionPerformed(evt);
            }
        });

        rdo_ngungThuocTinh.setBackground(new java.awt.Color(255, 0, 51));
        buttonGroup3.add(rdo_ngungThuocTinh);
        rdo_ngungThuocTinh.setText("Ngưng hoạt động");
        rdo_ngungThuocTinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdo_ngungThuocTinhActionPerformed(evt);
            }
        });

        jLabel5.setText("Trạng thái");

        javax.swing.GroupLayout panel_ThuocTinhLayout = new javax.swing.GroupLayout(panel_ThuocTinh);
        panel_ThuocTinh.setLayout(panel_ThuocTinhLayout);
        panel_ThuocTinhLayout.setHorizontalGroup(
            panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_ThuocTinhLayout.createSequentialGroup()
                .addGroup(panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_ThuocTinhLayout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(scrollPaneWin113, javax.swing.GroupLayout.PREFERRED_SIZE, 1042, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panel_ThuocTinhLayout.createSequentialGroup()
                        .addGap(226, 226, 226)
                        .addGroup(panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panel_ThuocTinhLayout.createSequentialGroup()
                                .addGap(53, 53, 53)
                                .addComponent(jLabel22)
                                .addGap(33, 33, 33)
                                .addComponent(cbo_ChonThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel_ThuocTinhLayout.createSequentialGroup()
                                .addComponent(jLabel20)
                                .addGap(30, 30, 30)
                                .addComponent(txt_TenThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panel_ThuocTinhLayout.createSequentialGroup()
                                .addComponent(jLabel19)
                                .addGap(33, 33, 33)
                                .addComponent(txt_MaThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_ThuocTinhLayout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(18, 18, 18)
                                .addComponent(rdo_hoatDongThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(34, 34, 34)
                                .addComponent(rdo_ngungThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(16, 16, 16)))
                        .addGap(132, 132, 132)
                        .addGroup(panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btn_XoaThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_SuaThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btn_ThemThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(128, Short.MAX_VALUE))
        );

        panel_ThuocTinhLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {btn_SuaThuocTinh, btn_ThemThuocTinh, btn_XoaThuocTinh});

        panel_ThuocTinhLayout.setVerticalGroup(
            panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_ThuocTinhLayout.createSequentialGroup()
                .addGroup(panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_ThuocTinhLayout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addComponent(btn_ThemThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addComponent(btn_SuaThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panel_ThuocTinhLayout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel22)
                            .addComponent(cbo_ChonThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19)
                            .addComponent(txt_MaThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel20)
                            .addComponent(txt_TenThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(33, 33, 33)
                .addGroup(panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel_ThuocTinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(rdo_hoatDongThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(rdo_ngungThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel5))
                    .addComponent(btn_XoaThuocTinh, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(scrollPaneWin113, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(81, Short.MAX_VALUE))
        );

        panel_ThuocTinhLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {btn_SuaThuocTinh, btn_ThemThuocTinh, btn_XoaThuocTinh});

        tabbedPane.addTab("Thuộc tính", panel_ThuocTinh);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabbedPane, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabbedPane, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tbl_SanPhamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_SanPhamMouseClicked
        // TODO add your handling code here:
        int index = tbl_SanPham.getSelectedRow();
        if (index == -1) {
            return;
        }
        if (evt.getClickCount() == 1) {
            showData(index);
        } else if (evt.getClickCount() == 2) {

            String maSanPham = tbl_SanPham.getValueAt(index, 0).toString();
            String tenSanPham = tbl_SanPham.getValueAt(index, 1).toString();

            tabbedPane.setSelectedComponent(panel_ChiTietSP);

            List<SPCTResponse> spctList = spctRSer.getChiTietByMaSanPham(maSanPham);
            page = 1;

            String hoaTiet = getMaHoaTiet(cbo_TkHoaTiet.getSelectedItem().toString());
            String kieuDang = getMaKieuDang(cbo_TkKieuDang.getSelectedItem().toString());
            String chatLieu = getMaChatLieu(cbo_TkChatLieu.getSelectedItem().toString());
            String kichThuoc = getMaKichThuoc(cbo_TkKichThuoc.getSelectedItem().toString());
            String mauSac = getMaMauSac(cbo_TkMauSac.getSelectedItem().toString());
            boolean trangThai = rdo_ngungSPCT.isSelected();
            cbo_tenSP.setSelectedItem(tenSanPham);

            double tongBanGhiSPCT = tongBanghi();
            maxPage = (int) Math.ceil(tongBanGhiSPCT / pageSize);
            if (maxPage <= 0) {
                maxPage = 1;
            }
            lb_soTrang.setText(page + " / " + maxPage);
            fillDataChiTiet(spctRSer.getChiTietByAll(maSanPham, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));

            if (spctList.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không có chi tiết sản phẩm nào cho " + maSanPham, "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            }

        }
    }//GEN-LAST:event_tbl_SanPhamMouseClicked

    private void tbl_SPCTMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_SPCTMouseClicked
        // TODO add your handling code here:
        int index = tbl_SPCT.getSelectedRow();
        String maSPCT = tbl_SPCT.getValueAt(index, 0).toString();
        txt_MaSPCT.setText(maSPCT);
        txt_tenSPCT.setText(tbl_SPCT.getValueAt(index, 1).toString());
        txt_GiaNhap.setText(String.valueOf(Helper.parseFormattedCurrency(tbl_SPCT.getValueAt(index, 2).toString())));
        txt_DonGia.setText(String.valueOf(Helper.parseFormattedCurrency(tbl_SPCT.getValueAt(index, 3).toString())));
        txt_SL.setText(tbl_SPCT.getValueAt(index, 4).toString());
        cbo_MauSac.setSelectedItem(tbl_SPCT.getValueAt(index, 5).toString());
        cbo_KichThuoc.setSelectedItem(tbl_SPCT.getValueAt(index, 6).toString());
        cbo_ChatLieu.setSelectedItem(tbl_SPCT.getValueAt(index, 7).toString());
        cbo_KieuDang.setSelectedItem(tbl_SPCT.getValueAt(index, 8).toString());
        cbo_HoaTiet.setSelectedItem(tbl_SPCT.getValueAt(index, 9).toString());
        String trangThai = tbl_SPCT.getValueAt(index, 10).toString();
        if (trangThai.equalsIgnoreCase("hoạt động")) {
            rdo_hoatDongSPCT.setSelected(true);
        } else {
            rdo_ngungSPCT.setSelected(true);
        }
    }//GEN-LAST:event_tbl_SPCTMouseClicked

    private SanPham getFormSanPham() {

        String ten = txt_tenSanPham.getText().trim();
        if (ten.isEmpty()) {
            txt_tenSanPham.requestFocus();
        }

        SanPham sp = new SanPham();
        sp.setTenSanPham(txt_tenSanPham.getText());

        return sp;
    }


    private void btn_ThemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ThemActionPerformed
        // TODO add your handling code here:
        SanPham sp = getFormSanPham();
        try {
            spSer.ThemSP(sp);
            JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!");
            fillSP();
            resetSP();

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        loadTenSP();

    }//GEN-LAST:event_btn_ThemActionPerformed

    private void btn_SuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SuaActionPerformed
        // TODO add your handling code here:
        SanPham sp = getFormSanPham();
        int index = tbl_SanPham.getSelectedRow();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Mời chọn 1 ô");
            return;
        }
        try {
            spSer.SuaSP(sp);
            JOptionPane.showMessageDialog(this, "Sửa thành công", "Lỗi", JOptionPane.ERROR_MESSAGE);
            fillSP();
            resetSP();

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "lỗi", JOptionPane.ERROR_MESSAGE);
        }
        loadTenSP();
    }//GEN-LAST:event_btn_SuaActionPerformed

    private void btn_XoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_XoaActionPerformed
        // TODO add your handling code here:
        int index = tbl_SanPham.getSelectedRow();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Mời chọn 1 ô");
            return;
        }
        String maXoa = tbl_SanPham.getValueAt(index, 0).toString();

        if (JOptionPane.showConfirmDialog(this, "Xác nhận", "Bạn có chắc muốn xoá không", JOptionPane.YES_OPTION) == 0) {
            try {
                spSer.XoaSP(maXoa);
                JOptionPane.showMessageDialog(this, "xoá thành công");
                fillSP();
                resetSP();

            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Đã huỷ việc xoá");
        }

        loadTenSP();
    }//GEN-LAST:event_btn_XoaActionPerformed

    private void btn_TimKiemCTSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_TimKiemCTSPActionPerformed
        page = 1;

        String hoaTiet = getMaHoaTiet(cbo_TkHoaTiet.getSelectedItem().toString());
        String kieuDang = getMaKieuDang(cbo_TkKieuDang.getSelectedItem().toString());
        String chatLieu = getMaChatLieu(cbo_TkChatLieu.getSelectedItem().toString());
        String kichThuoc = getMaKichThuoc(cbo_TkKichThuoc.getSelectedItem().toString());
        String mauSac = getMaMauSac(cbo_TkMauSac.getSelectedItem().toString());
        String tenSP = cbo_tenSP.getSelectedItem().toString();
        String maSP = getMaSP(tenSP);
        boolean trangThai = rdo_ngungSPCT.isSelected();

        double tongBanGhi = tongBanghi();
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
        }
        lb_soTrang.setText(page + " / " + maxPage);
        fillDataChiTiet(spctRSer.getChiTietByAll(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));
    }//GEN-LAST:event_btn_TimKiemCTSPActionPerformed

    private void cbo_tenSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_tenSPActionPerformed
        // TODO add your handling code here:
        getTenSPCT();
        page = 1;
        String hoaTiet = getMaHoaTiet(cbo_TkHoaTiet.getSelectedItem().toString());
        String kieuDang = getMaKieuDang(cbo_TkKieuDang.getSelectedItem().toString());
        String chatLieu = getMaChatLieu(cbo_TkChatLieu.getSelectedItem().toString());
        String kichThuoc = getMaKichThuoc(cbo_TkKichThuoc.getSelectedItem().toString());
        String mauSac = getMaMauSac(cbo_TkMauSac.getSelectedItem().toString());
        String tenSP = cbo_tenSP.getSelectedItem().toString();
        String maSP = getMaSP(tenSP);
        boolean trangThai = rdo_ngungSPCT.isSelected();

        double tongBanGhi = tongBanghi();
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
        }
        lb_soTrang.setText(page + " / " + maxPage);
        fillDataChiTiet(spctRSer.getChiTietByAll(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));
    }//GEN-LAST:event_cbo_tenSPActionPerformed

    private String getIdSP(String TenSP) {
        List<SanPham> SPList = spSer.getAllSanPhamRI();
        for (SanPham sp : SPList) {
            if (TenSP.equalsIgnoreCase(sp.getTenSanPham())) {
                return sp.getId();
            }
        }
        return null;
    }

    private SanPhamChiTiet getFormSPCT() {
        SanPhamChiTiet spct = new SanPhamChiTiet();

        String maSPCT = Helper.genenrateCodeSanPhamChiTiet();

        String tenSPCT = txt_tenSPCT.getText().trim();

        String tenSP = cbo_tenSP.getSelectedItem().toString();

        String idSP = getIdSP(tenSP);
        spct.setIDSanPham(idSP);

        String soLuong = txt_SL.getText().trim();
        if (soLuong.isBlank()) {
            JOptionPane.showMessageDialog(this, "Số lượng không được để trống");
            txt_SL.requestFocus();
            return null;
        }

        int sl;
        try {
            sl = Integer.parseInt(soLuong);
            if (sl < 0) {
                JOptionPane.showMessageDialog(this, "Số lượng không được nhỏ hơn không");
                txt_SL.requestFocus();
                return null;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ");
            txt_SL.requestFocus();
            return null;
        }

        String giaNhap = txt_GiaNhap.getText().trim();
        if (giaNhap.isBlank()) {
            JOptionPane.showMessageDialog(this, "Giá nhập không được để trống");
            txt_GiaNhap.requestFocus();
            return null;
        }

        float gn;
        try {
            gn = Float.parseFloat(giaNhap);
            if (gn < 0) {
                JOptionPane.showMessageDialog(this, "Giá nhập không được nhỏ hơn không");
                txt_GiaNhap.requestFocus();
                return null;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Giá nhập không hợp lệ");
            txt_GiaNhap.requestFocus();
            return null;
        }

        String donGia = txt_DonGia.getText().trim();
        if (donGia.isBlank()) {
            JOptionPane.showMessageDialog(this, "Đơn giá không được để trống");
            txt_DonGia.requestFocus();
            return null;
        }

        float dg;
        try {
            dg = Float.parseFloat(donGia);
            if (dg < 0) {
                JOptionPane.showMessageDialog(this, "Đơn giá không được nhỏ hơn không");
                txt_DonGia.requestFocus();
                return null;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Đơn giá không hợp lệ");
            txt_DonGia.requestFocus();
            return null;
        }

        spct.setMaSPCT(maSPCT);
        spct.setTenSanPham(tenSPCT);
        spct.setSoLuong(sl);
        spct.setGiaNhap(gn);
        spct.setDonGia(dg);

        if (cbo_MauSac.getSelectedItem() != null) {
            spct.setIdMauSac(getMaMauSac(cbo_MauSac.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn màu sắc");
            cbo_MauSac.requestFocus();
            return null;
        }

        if (cbo_KichThuoc.getSelectedItem() != null) {
            spct.setIdKichThuoc(getMaKichThuoc(cbo_KichThuoc.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn kích thước");
            cbo_KichThuoc.requestFocus();
            return null;
        }

        if (cbo_KieuDang.getSelectedItem() != null) {
            spct.setIdKieuDang(getMaKieuDang(cbo_KieuDang.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn kiểu dáng");
            cbo_KieuDang.requestFocus();
            return null;
        }

        if (cbo_ChatLieu.getSelectedItem() != null) {
            spct.setIdChatLieu(getMaChatLieu(cbo_ChatLieu.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn chất liệu");
            cbo_ChatLieu.requestFocus();
            return null;
        }

        if (cbo_HoaTiet.getSelectedItem() != null) {
            spct.setIdHoaTiet(getMaHoaTiet(cbo_HoaTiet.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn họa tiết");
            cbo_HoaTiet.requestFocus();
            return null;
        }

        return spct;

    }

    private SanPhamChiTiet getFormSPCTUpdate() {
        SanPhamChiTiet spct = new SanPhamChiTiet();

        String maSPCT = txt_MaSPCT.getText().trim();

        String tenSPCT = txt_tenSPCT.getText().trim();

        String tenSP = cbo_tenSP.getSelectedItem().toString();

        String idSP = getIdSP(tenSP);
        spct.setIDSanPham(idSP);

        String soLuong = txt_SL.getText().trim();
        if (soLuong.isBlank()) {
            JOptionPane.showMessageDialog(this, "Số lượng không được để trống");
            txt_SL.requestFocus();
            return null;
        }

        int sl;
        try {
            sl = Integer.parseInt(soLuong);
            if (sl < 0) {
                JOptionPane.showMessageDialog(this, "Số lượng không được nhỏ hơn không");
                txt_SL.requestFocus();
                return null;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ");
            txt_SL.requestFocus();
            return null;
        }

        String giaNhap = txt_GiaNhap.getText().trim();
        if (giaNhap.isBlank()) {
            JOptionPane.showMessageDialog(this, "Giá nhập không được để trống");
            txt_GiaNhap.requestFocus();
            return null;
        }

        float gn;
        try {
            gn = Float.parseFloat(giaNhap);
            if (gn < 0) {
                JOptionPane.showMessageDialog(this, "Giá nhập không được nhỏ hơn không");
                txt_GiaNhap.requestFocus();
                return null;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Giá nhập không hợp lệ");
            txt_GiaNhap.requestFocus();
            return null;
        }

        String donGia = txt_DonGia.getText().trim();
        if (donGia.isBlank()) {
            JOptionPane.showMessageDialog(this, "Đơn giá không được để trống");
            txt_DonGia.requestFocus();
            return null;
        }

        float dg;
        try {
            dg = Float.parseFloat(donGia);
            if (dg < 0) {
                JOptionPane.showMessageDialog(this, "Đơn giá không được nhỏ hơn không");
                txt_DonGia.requestFocus();
                return null;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Đơn giá không hợp lệ");
            txt_DonGia.requestFocus();
            return null;
        }

        spct.setMaSPCT(maSPCT);
        spct.setTenSanPham(tenSPCT);
        spct.setSoLuong(sl);
        spct.setGiaNhap(gn);
        spct.setDonGia(dg);

        if (cbo_MauSac.getSelectedItem() != null) {
            spct.setIdMauSac(getMaMauSac(cbo_MauSac.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn màu sắc");
            cbo_MauSac.requestFocus();
            return null;
        }

        if (cbo_KichThuoc.getSelectedItem() != null) {
            spct.setIdKichThuoc(getMaKichThuoc(cbo_KichThuoc.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn kích thước");
            cbo_KichThuoc.requestFocus();
            return null;
        }

        if (cbo_KieuDang.getSelectedItem() != null) {
            spct.setIdKieuDang(getMaKieuDang(cbo_KieuDang.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn kiểu dáng");
            cbo_KieuDang.requestFocus();
            return null;
        }

        if (cbo_ChatLieu.getSelectedItem() != null) {
            spct.setIdChatLieu(getMaChatLieu(cbo_ChatLieu.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn chất liệu");
            cbo_ChatLieu.requestFocus();
            return null;
        }

        if (cbo_HoaTiet.getSelectedItem() != null) {
            spct.setIdHoaTiet(getMaHoaTiet(cbo_HoaTiet.getSelectedItem().toString()));
        } else {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn họa tiết");
            cbo_HoaTiet.requestFocus();
            return null;
        }

        return spct;

    }

    private void btn_ThemCTSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ThemCTSPActionPerformed
        // TODO add your handling code here:
        SanPhamChiTiet spct = getFormSPCT();
        if (spct == null) {
            return;
        }

        try {
            spctSer.themSPCT(spct);
            JOptionPane.showMessageDialog(this, "Thêm sản phẩm chi tiết thành công!");
            this.fillCT();
            resetSPCT();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi hệ thống: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_ThemCTSPActionPerformed

    private void btn_SuaCTSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SuaCTSPActionPerformed
        // TODO add your handling code here:

        int index = tbl_SPCT.getSelectedRow();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Mời bạn chọn 1 sản phẩm chi tiết để sửa");
            return;
        }
        SanPhamChiTiet spct = getFormSPCTUpdate();
        if (spct == null) {
            return;
        }

        try {
            spctSer.suaSPCT(spct);
            JOptionPane.showMessageDialog(this, "Sửa sản phẩm chi tiết thành công!");
            this.fillCT();
            resetSPCT();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi hệ thống: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btn_SuaCTSPActionPerformed

    private void btn_XoaCTSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_XoaCTSPActionPerformed
        // TODO add your handling code here:
        int index = tbl_SPCT.getSelectedRow();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Mời bạn chọn 1 sản phẩm chi tiết để Xoáq");
            return;
        }
        String maXoa = txt_MaSPCT.getText().trim();

        if (JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xoá không", "Xác nhận", JOptionPane.YES_OPTION) == 0) {
            try {
                spctSer.XoaSPCT(maXoa);
                JOptionPane.showMessageDialog(this, "Xoá sản phẩm chi tiết thành công!");
                this.fillCT();
                resetSPCT();
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Đã huỷ xoá");
        }
    }//GEN-LAST:event_btn_XoaCTSPActionPerformed

    private void txt_MaThuocTinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_MaThuocTinhActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_MaThuocTinhActionPerformed

    private void btn_ThemThuocTinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ThemThuocTinhActionPerformed
        // TODO add your handling code here:
        String thuocTinh = cbo_ChonThuocTinh.getSelectedItem().toString();

        if (thuocTinh.equalsIgnoreCase("Kiểu dáng")) {
            if (this.readFormKieuDang() != null) {
                String ma = txt_MaThuocTinh.getText().trim();
                String ten = txt_TenThuocTinh.getText().trim();
                boolean ma_lap = false;
                boolean ten_lap = false;
                for (KieuDang kd : kds.getMa()) {
                    if (kd.getMaKieuDang().equals(ma)) {
                        ma_lap = true;
                        break;
                    }
                }
                for (KieuDang kd : kds.getTen()) {
                    if (kd.getTenKieuDang().equals(ten)) {
                        ten_lap = true;
                        break;
                    }
                }
                if (ma_lap) {
                    JOptionPane.showMessageDialog(this, "Mã kiểu dáng đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else if (ten_lap) {
                    JOptionPane.showMessageDialog(this, "Tên kiểu dáng đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else {

                    kds.ThemKD(this.readFormKieuDang());
                    JOptionPane.showMessageDialog(this, "Thêm thành công");
                    this.fillTableKieuDang(kds.getAllKieuDang());
                }
            }

        } else if (thuocTinh.equalsIgnoreCase("Chất liệu")) {
            if (this.readFormChatLieu() != null) {
                String ma = txt_MaThuocTinh.getText().trim();
                String ten = txt_TenThuocTinh.getText().trim();
                boolean ten_lap = false;
                boolean ma_lap = false;
                for (ChatLieu cl : cls.getMa()) {
                    if (cl.getMaChatLieu().equals(ma)) {
                        ma_lap = true;
                        break;
                    }
                }
                for (ChatLieu cl : cls.getTen()) {
                    if (cl.getTenChatLieu().equals(ten)) {
                        ten_lap = true;
                        break;
                    }
                }
                if (ma_lap) {
                    JOptionPane.showMessageDialog(this, "Mã chất liệu đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else if (ten_lap) {
                    JOptionPane.showMessageDialog(this, "Tên chất liệu đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else {
                    cls.ThemCL(this.readFormChatLieu());
                    JOptionPane.showMessageDialog(this, "Thêm thành công");
                    this.fillTableChatLieu(cls.getAllChatLieu());
                }
            }

        } else if (thuocTinh.equalsIgnoreCase("Hoạ tiết")) {
            if (this.readFormHoaTiet() != null) {
                String ma = txt_MaThuocTinh.getText().trim();
                String ten = txt_TenThuocTinh.getText().trim();
                boolean ten_lap = false;
                boolean ma_lap = false;
                for (HoaTiet ht : hts.getMa()) {
                    if (ht.getMaHoaTiet().equals(ma)) {
                        ma_lap = true;
                        break;
                    }
                }
                for (HoaTiet ht : hts.getTen()) {
                    if (ht.getTenHoaTiet().equals(ten)) {
                        ten_lap = true;
                        break;
                    }
                }
                if (ma_lap) {
                    JOptionPane.showMessageDialog(this, "Mã hoạ tiết đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else if (ten_lap) {
                    JOptionPane.showMessageDialog(this, "Tên hoạ tiết đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else {
                    hts.ThemHT(this.readFormHoaTiet());
                    JOptionPane.showMessageDialog(this, "Thêm thành công");
                    this.fillTableHoaTiet(hts.getAllHoaTietTrangThai(rdo_ngungThuocTinh.isSelected()));
                }
            }

        } else if (thuocTinh.equalsIgnoreCase("Màu sắc")) {

            if (this.readFormMauSac() != null) {
                String maMauSac = txt_MaThuocTinh.getText().trim();
                String ten = txt_TenThuocTinh.getText().trim();
                boolean ten_lap = false;
                boolean ma_lap = false;
                for (MauSac ms : mss.getMa()) {
                    if (ms.getMaMauSac().equals(maMauSac)) {
                        ma_lap = true;
                        break;
                    }
                }
                for (MauSac ms : mss.getTen()) {
                    if (ms.getTenMauSac().equals(ten)) {
                        ten_lap = true;
                        break;
                    }
                }
                if (ma_lap) {
                    JOptionPane.showMessageDialog(this, "Mã màu sắc đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else if (ten_lap) {
                    JOptionPane.showMessageDialog(this, "Tên màu sắc đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else {
                    mss.ThemMS(this.readFormMauSac());
                    JOptionPane.showMessageDialog(this, "Thêm thành công");
                    this.fillTableMauSac(mss.getAllMauSac());
                }
            }

        } else if (thuocTinh.equalsIgnoreCase("Kích thước")) {
            if (this.readFormKichThuoc() != null) {
                String ma = txt_MaThuocTinh.getText().trim();
                String ten = txt_TenThuocTinh.getText().trim();
                boolean ten_lap = false;
                boolean ma_lap = false;
                for (KichThuoc kt : kts.getMa()) {
                    if (kt.getMaKichThuoc().equals(ma)) {
                        ma_lap = true;
                        break;
                    }
                }
                for (KichThuoc kt : kts.getTen()) {
                    if (kt.getTenKichThuoc().equals(ten)) {
                        ten_lap = true;
                        break;
                    }
                }
                if (ma_lap) {
                    JOptionPane.showMessageDialog(this, "Mã kích thước đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else if (ten_lap) {
                    JOptionPane.showMessageDialog(this, "Tên kích thước đã tồn tại, vui lòng nhập mã khác.");
                    return;
                } else {
                    kts.ThemKT(this.readFormKichThuoc());
                    JOptionPane.showMessageDialog(this, "Thêm thành công");
                    this.fillTableKichThuoc(kts.getAllKichThuoc());
                }

            }

        } else {
            JOptionPane.showMessageDialog(this, "Bạn không thêm");
        }
        resetThuocTinh();
        loadThuocTinh();

    }//GEN-LAST:event_btn_ThemThuocTinhActionPerformed

    private void btn_SuaThuocTinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SuaThuocTinhActionPerformed
        // TODO add your handling code here:
        String thuocTinh = cbo_ChonThuocTinh.getSelectedItem().toString();

        if (thuocTinh.equalsIgnoreCase("Kiểu dáng")) {
            if (this.readFormKieuDang() != null) {
                kds.SuaKD(this.readFormKieuDang());
                JOptionPane.showMessageDialog(this, "Sửa thành công");
                this.fillTableKieuDang(kds.getAllKieuDang());
            }
        } else if (thuocTinh.equalsIgnoreCase("Chất liệu")) {
            if (this.readFormChatLieu() != null) {
                cls.SuaCL(this.readFormChatLieu());
                JOptionPane.showMessageDialog(this, "Sửa thành công");
                this.fillTableChatLieu(cls.getAllChatLieu());
            }
        } else if (thuocTinh.equalsIgnoreCase("Hoạ tiết")) {
            if (this.readFormHoaTiet() != null) {
                hts.SuaHT(this.readFormHoaTiet());
                JOptionPane.showMessageDialog(this, "Sửa thành công");
                this.fillTableHoaTiet(hts.getAllHoaTiet());
            }
        } else if (thuocTinh.equalsIgnoreCase("Màu sắc")) {
            if (this.readFormMauSac() != null) {
                mss.SuaMS(this.readFormMauSac());
                JOptionPane.showMessageDialog(this, "Sửa thành công");
                this.fillTableMauSac(mss.getAllMauSac());
            }
        } else if (thuocTinh.equalsIgnoreCase("Kích thước")) {
            if (this.readFormKichThuoc() != null) {
                kts.SuaKT(this.readFormKichThuoc());
                JOptionPane.showMessageDialog(this, "Sửa thành công");
                this.fillTableKichThuoc(kts.getAllKichThuoc());
            }

        } else {
            JOptionPane.showMessageDialog(this, "Bạn không sửa");
        }
        resetThuocTinh();
        loadThuocTinh();

    }//GEN-LAST:event_btn_SuaThuocTinhActionPerformed

    private void btn_XoaThuocTinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_XoaThuocTinhActionPerformed
        // TODO add your handling code here:
        int index = tbl_ThuocTinh.getSelectedRow();
        String ma = tbl_ThuocTinh.getValueAt(index, 0).toString();
        String thuocTinh = cbo_ChonThuocTinh.getSelectedItem().toString();

        if (thuocTinh.equalsIgnoreCase("Kiểu dáng")) {
            int chon;
            chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xoá");
            if (chon == 0) {
                kds.XoaKD(ma);
                JOptionPane.showMessageDialog(this, "Xoá thành công");
                this.fillTableKieuDang(kds.getAllDangByTrangThai(rdo_ngungThuocTinh.isSelected()));
            } else {
                JOptionPane.showMessageDialog(this, "Bạn không xoá");
            }

        } else if (thuocTinh.equalsIgnoreCase("Chất liệu")) {
            int chon;
            chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xoá");
            if (chon == 0) {
                cls.XoaCL(ma);
                JOptionPane.showMessageDialog(this, "Xoá thành công");
                this.fillTableChatLieu(cls.getAllChatLieuTrangThai(rdo_ngungThuocTinh.isSelected()));
            } else {
                JOptionPane.showMessageDialog(this, "Bạn không xoá");
            }

        } else if (thuocTinh.equalsIgnoreCase("Hoạ tiết")) {
            int chon;
            chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xoá");
            if (chon == 0) {
                hts.XoaHT(ma);
                JOptionPane.showMessageDialog(this, "Xoá thành công");
                this.fillTableHoaTiet(hts.getAllHoaTietTrangThai(rdo_ngungThuocTinh.isSelected()));
            } else {
                JOptionPane.showMessageDialog(this, "Bạn không xoá");
            }

        } else if (thuocTinh.equalsIgnoreCase("Màu sắc")) {
            int chon;
            chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xoá");

            if (chon == 0) {
                mss.XoaMS(ma);
                JOptionPane.showMessageDialog(this, "Xoá thành công");
                this.fillTableMauSac(mss.getAllMauSacByTrangThai(rdo_ngungThuocTinh.isSelected()));
            } else {
                JOptionPane.showMessageDialog(this, "Bạn không xoá");
            }

        } else if (thuocTinh.equalsIgnoreCase("Kích thước")) {
            int chon;
            chon = JOptionPane.showConfirmDialog(this, "Bạn có muốn xoá");
            if (chon == 0) {
                kts.XoaKT(ma);
                JOptionPane.showMessageDialog(this, "Xoá thành công");
                this.fillTableKichThuoc(kts.getAllKichThuocByTrangThai(rdo_ngungThuocTinh.isSelected()));
            } else {
                JOptionPane.showMessageDialog(this, "Bạn không xoá");
            }

        } else {
            JOptionPane.showMessageDialog(this, "Bạn không xoá");
        }
        resetThuocTinh();
        loadThuocTinh();
    }//GEN-LAST:event_btn_XoaThuocTinhActionPerformed

    private void tbl_ThuocTinhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_ThuocTinhMouseClicked
        // TODO add your handling code here:
        int index = tbl_ThuocTinh.getSelectedRow();
        int click = evt.getClickCount();
        if (click == 1) {
            this.showDataThuocTinh(index);
        } else {

        }
    }//GEN-LAST:event_tbl_ThuocTinhMouseClicked

    private void cbo_MauSacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_MauSacActionPerformed
        // TODO add your handling code here:
        getTenSPCT();
    }//GEN-LAST:event_cbo_MauSacActionPerformed

    private void rdo_hoatDongSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_hoatDongSPActionPerformed
        // TODO add your handling code here:
        fillSP();
    }//GEN-LAST:event_rdo_hoatDongSPActionPerformed

    private void rdo_ngungSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_ngungSPActionPerformed
        // TODO add your handling code here:
        fillSP();
    }//GEN-LAST:event_rdo_ngungSPActionPerformed

    private void rdo_hoatDongThuocTinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_hoatDongThuocTinhActionPerformed
        // TODO add your handling code here:
        String selectedValue = cbo_ChonThuocTinh.getSelectedItem().toString();
        boolean trangThai = rdo_ngungThuocTinh.isSelected();
        switch (selectedValue.trim()) {
            case "Màu sắc":
                fillTableMauSac(mss.getAllMauSacByTrangThai(trangThai));
                break;
            case "Chất liệu":
                fillTableChatLieu(cls.getAllChatLieuTrangThai(trangThai));
                break;
            case "Hoạ tiết":
                fillTableHoaTiet(hts.getAllHoaTietTrangThai(trangThai));
                break;
            case "Kiểu dáng":
                fillTableKieuDang(kds.getAllDangByTrangThai(trangThai));
                break;
            case "Kích thước":
                fillTableKichThuoc(kts.getAllKichThuocByTrangThai(trangThai));
                break;
        }

    }//GEN-LAST:event_rdo_hoatDongThuocTinhActionPerformed

    private void rdo_ngungThuocTinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_ngungThuocTinhActionPerformed
        // TODO add your handling code here:
        String selectedValue = cbo_ChonThuocTinh.getSelectedItem().toString();
        boolean trangThai = rdo_ngungThuocTinh.isSelected();
        switch (selectedValue.trim()) {
            case "Màu sắc":
                fillTableMauSac(mss.getAllMauSacByTrangThai(trangThai));
                break;
            case "Chất liệu":
                fillTableChatLieu(cls.getAllChatLieuTrangThai(trangThai));
                break;
            case "Hoạ tiết":
                fillTableHoaTiet(hts.getAllHoaTietTrangThai(trangThai));
                break;
            case "Kiểu dáng":
                fillTableKieuDang(kds.getAllDangByTrangThai(trangThai));
                break;
            case "Kích thước":
                fillTableKichThuoc(kts.getAllKichThuocByTrangThai(trangThai));
                break;
        }

    }//GEN-LAST:event_rdo_ngungThuocTinhActionPerformed

    private void rdo_hoatDongSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_hoatDongSPCTActionPerformed
        // TODO add your handling code here:
        page = 1;

        String hoaTiet = getMaHoaTiet(cbo_TkHoaTiet.getSelectedItem().toString());
        String kieuDang = getMaKieuDang(cbo_TkKieuDang.getSelectedItem().toString());
        String chatLieu = getMaChatLieu(cbo_TkChatLieu.getSelectedItem().toString());
        String kichThuoc = getMaKichThuoc(cbo_TkKichThuoc.getSelectedItem().toString());
        String mauSac = getMaMauSac(cbo_TkMauSac.getSelectedItem().toString());
        String tenSP = cbo_tenSP.getSelectedItem().toString();
        String maSP = getMaSP(tenSP);
        boolean trangThai = rdo_ngungSPCT.isSelected();

        double tongBanGhi = tongBanghi();
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
        }
        lb_soTrang.setText(page + " / " + maxPage);
        fillDataChiTiet(spctRSer.getChiTietByAll(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));
    }//GEN-LAST:event_rdo_hoatDongSPCTActionPerformed

    private void rdo_ngungSPCTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdo_ngungSPCTActionPerformed
        // TODO add your handling code here:
        page = 1;

        String hoaTiet = getMaHoaTiet(cbo_TkHoaTiet.getSelectedItem().toString());
        String kieuDang = getMaKieuDang(cbo_TkKieuDang.getSelectedItem().toString());
        String chatLieu = getMaChatLieu(cbo_TkChatLieu.getSelectedItem().toString());
        String kichThuoc = getMaKichThuoc(cbo_TkKichThuoc.getSelectedItem().toString());
        String mauSac = getMaMauSac(cbo_TkMauSac.getSelectedItem().toString());
        String tenSP = cbo_tenSP.getSelectedItem().toString();
        String maSP = getMaSP(tenSP);
        boolean trangThai = rdo_ngungSPCT.isSelected();

        double tongBanGhi = tongBanghi();
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
        }
        lb_soTrang.setText(page + " / " + maxPage);
        fillDataChiTiet(spctRSer.getChiTietByAll(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));
    }//GEN-LAST:event_rdo_ngungSPCTActionPerformed

    private void cbo_ChonThuocTinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_ChonThuocTinhActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbo_ChonThuocTinhActionPerformed

    private void txt_TimKiemCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txt_TimKiemCaretUpdate
        // TODO add your handling code here:
        page = 1;
        fillSP();
    }//GEN-LAST:event_txt_TimKiemCaretUpdate

    private void btn_tienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tienActionPerformed
        // TODO add your handling code here:  
        String hoaTiet = getMaHoaTiet(cbo_TkHoaTiet.getSelectedItem().toString());
        String kieuDang = getMaKieuDang(cbo_TkKieuDang.getSelectedItem().toString());
        String chatLieu = getMaChatLieu(cbo_TkChatLieu.getSelectedItem().toString());
        String kichThuoc = getMaKichThuoc(cbo_TkKichThuoc.getSelectedItem().toString());
        String mauSac = getMaMauSac(cbo_TkMauSac.getSelectedItem().toString());
        String tenSP = cbo_tenSP.getSelectedItem().toString();
        String maSP = getMaSP(tenSP);
        boolean trangThai = rdo_ngungSPCT.isSelected();
        maxPage = (int) Math.ceil(tongBanghi() / pageSize);

        if (maxPage <= 0) {
            maxPage = 1;
        }
        if (page >= maxPage) {
            page = 1;
            lb_soTrang.setText(page + " / " + maxPage);
            fillDataChiTiet(spctRSer.getChiTietByAll(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));
        } else {
            page++;
            lb_soTrang.setText(page + " / " + maxPage);
            fillDataChiTiet(spctRSer.getChiTietByAll(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));
        }

        System.out.println(maxPage);
    }//GEN-LAST:event_btn_tienActionPerformed

    private void btn_luiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_luiActionPerformed
        // TODO add your handling code here:
        String hoaTiet = getMaHoaTiet(cbo_TkHoaTiet.getSelectedItem().toString());
        String kieuDang = getMaKieuDang(cbo_TkKieuDang.getSelectedItem().toString());
        String chatLieu = getMaChatLieu(cbo_TkChatLieu.getSelectedItem().toString());
        String kichThuoc = getMaKichThuoc(cbo_TkKichThuoc.getSelectedItem().toString());
        String mauSac = getMaMauSac(cbo_TkMauSac.getSelectedItem().toString());
        String tenSP = cbo_tenSP.getSelectedItem().toString();
        String maSP = getMaSP(tenSP);
        boolean trangThai = rdo_ngungSPCT.isSelected();
        maxPage = (int) Math.ceil(tongBanghi() / pageSize);

        if (maxPage <= 0) {
            maxPage = 1;
        }

        if (page <= 1) {
            page = maxPage;
            lb_soTrang.setText(page + " / " + maxPage);
            fillDataChiTiet(spctRSer.getChiTietByAll(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));
        } else {
            page--;
            lb_soTrang.setText(page + " / " + maxPage);
            fillDataChiTiet(spctRSer.getChiTietByAll(maSP, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize));
        }
    }//GEN-LAST:event_btn_luiActionPerformed

    private void btn_tienSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tienSPActionPerformed
        // TODO add your handling code here:
        String timKiem = txt_TimKiem.getText();
        boolean trangThai = rdo_ngungSP.isSelected();

        maxPage = (int) Math.ceil(getTongBanGhiSP() / pageSize);

        if (maxPage <= 0) {
            maxPage = 1;
        }

        if (page >= maxPage) {
            page = 1;
            lb_soTrangSP.setText(page + " / " + maxPage);
            fillData(spSer.getAllByAll(timKiem, trangThai, page, pageSize));
        } else {
            page++;
            lb_soTrangSP.setText(page + " / " + maxPage);
            fillData(spSer.getAllByAll(timKiem, trangThai, page, pageSize));
        }

    }//GEN-LAST:event_btn_tienSPActionPerformed

    private void btn_luiSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_luiSPActionPerformed
        // TODO add your handling code here:
        String timKiem = txt_TimKiem.getText();
        boolean trangThai = rdo_ngungSP.isSelected();
        maxPage = (int) Math.ceil(getTongBanGhiSP() / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
        }

        if (page <= 1) {
            page = maxPage;
            lb_soTrangSP.setText(page + " / " + maxPage);
            fillData(spSer.getAllByAll(timKiem, trangThai, page, pageSize));
        } else {
            page--;
            lb_soTrangSP.setText(page + " / " + maxPage);
            fillData(spSer.getAllByAll(timKiem, trangThai, page, pageSize));
        }

        System.out.println(maxPage);
    }//GEN-LAST:event_btn_luiSPActionPerformed

    private void cbo_KichThuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_KichThuocActionPerformed
        // TODO add your handling code here:
        getTenSPCT();
    }//GEN-LAST:event_cbo_KichThuocActionPerformed

    private void cbo_KieuDangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_KieuDangActionPerformed
        // TODO add your handling code here:
        getTenSPCT();
    }//GEN-LAST:event_cbo_KieuDangActionPerformed

    private void cbo_ChatLieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_ChatLieuActionPerformed
        // TODO add your handling code here:
        getTenSPCT();
    }//GEN-LAST:event_cbo_ChatLieuActionPerformed

    private void cbo_HoaTietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_HoaTietActionPerformed
        // TODO add your handling code here:
        getTenSPCT();
    }//GEN-LAST:event_cbo_HoaTietActionPerformed

    private void resetThuocTinh() {
        txt_MaThuocTinh.setText("");
        txt_TenThuocTinh.setText("");
    }

    private void resetSP() {
        txt_maSanPham.setText("");
        txt_tenSanPham.setText("");
    }

    private void resetSPCT() {
        txt_MaSPCT.setText("");
        txt_tenSPCT.setText("");
        txt_SL.setText("");
        txt_GiaNhap.setText("");
        txt_DonGia.setText("");
        cbo_MauSac.setSelectedIndex(0);
        cbo_KichThuoc.setSelectedIndex(0);
        cbo_ChatLieu.setSelectedIndex(0);
        cbo_KieuDang.setSelectedIndex(0);
        cbo_HoaTiet.setSelectedIndex(0);
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private duan1.view.layout.swing.button.MyButton btn_Sua;
    private duan1.view.layout.swing.button.MyButton btn_SuaCTSP;
    private duan1.view.layout.swing.button.MyButton btn_SuaThuocTinh;
    private duan1.view.layout.swing.button.MyButton btn_Them;
    private duan1.view.layout.swing.button.MyButton btn_ThemCTSP;
    private duan1.view.layout.swing.button.MyButton btn_ThemThuocTinh;
    private duan1.view.layout.swing.button.MyButton btn_TimKiemCTSP;
    private duan1.view.layout.swing.button.MyButton btn_Xoa;
    private duan1.view.layout.swing.button.MyButton btn_XoaCTSP;
    private duan1.view.layout.swing.button.MyButton btn_XoaThuocTinh;
    private duan1.view.layout.swing.button.MyButton btn_lui;
    private duan1.view.layout.swing.button.MyButton btn_luiSP;
    private duan1.view.layout.swing.button.MyButton btn_tien;
    private duan1.view.layout.swing.button.MyButton btn_tienSP;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_ChatLieu;
    private javax.swing.JComboBox<String> cbo_ChonThuocTinh;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_HoaTiet;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_KichThuoc;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_KieuDang;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_MauSac;
    private javax.swing.JComboBox<String> cbo_TkChatLieu;
    private javax.swing.JComboBox<String> cbo_TkHoaTiet;
    private javax.swing.JComboBox<String> cbo_TkKichThuoc;
    private javax.swing.JComboBox<String> cbo_TkKieuDang;
    private javax.swing.JComboBox<String> cbo_TkMauSac;
    private javax.swing.JComboBox<String> cbo_tenSP;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lb_soTrang;
    private javax.swing.JLabel lb_soTrangSP;
    private duan1.view.layout.swing.shadow.PanelShadow panel_ChiTietSP;
    private duan1.view.layout.swing.shadow.PanelShadow panel_SanPham;
    private duan1.view.layout.swing.shadow.PanelShadow panel_ThuocTinh;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_hoatDongSP;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_hoatDongSPCT;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_hoatDongThuocTinh;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_ngungSP;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_ngungSPCT;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdo_ngungThuocTinh;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin111;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin112;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin113;
    private duan1.view.layout.swing.shadow.ShadowRenderer shadowRenderer1;
    private duan1.view.layout.swing.shadow.ShadowRenderer shadowRenderer2;
    private duan1.view.layout.swing.shadow.ShadowRenderer shadowRenderer3;
    private duan1.view.layout.swing.tabbed.MaterialTabbed tabbedPane;
    private duan1.view.layout.swing.table.Table tbl_SPCT;
    private duan1.view.layout.swing.table.Table tbl_SanPham;
    private duan1.view.layout.swing.table.Table tbl_ThuocTinh;
    private javax.swing.JTextField txt_DonGia;
    private javax.swing.JTextField txt_GiaNhap;
    private javax.swing.JTextField txt_MaSPCT;
    private javax.swing.JTextField txt_MaThuocTinh;
    private javax.swing.JTextField txt_SL;
    private javax.swing.JTextField txt_TenThuocTinh;
    private duan1.view.layout.swing.text.TextTimKiem txt_TimKiem;
    private javax.swing.JTextField txt_maSanPham;
    private javax.swing.JTextArea txt_tenSPCT;
    private javax.swing.JTextField txt_tenSanPham;
    // End of variables declaration//GEN-END:variables
}
