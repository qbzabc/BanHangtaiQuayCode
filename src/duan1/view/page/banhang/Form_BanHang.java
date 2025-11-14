package duan1.view.page.banhang;

import duan1.constant.GlobalVariablesConstant;
import duan1.core.banhang.repository.PhieuGiamGiaRepository;
import duan1.core.banhang.response.HoaDonResponse;
import duan1.core.banhang.response.PhieuGiamGiaResponse;
import duan1.core.banhang.response.SPCTResponse;
import duan1.core.banhang.service.HoaDonChiTietService;
import duan1.core.banhang.service.HoaDonService;
import duan1.core.banhang.service.KhachHangService;
import duan1.core.banhang.service.PhieuGiamGiaService;
import duan1.core.banhang.service.impl.HinhThucThanhToanServiceImpl;
import duan1.core.banhang.service.impl.HoaDonChiTietServiceImpl;
import duan1.core.banhang.service.impl.HoaDonServiceImpl;
import duan1.core.banhang.service.impl.KhachHangServiceImpl;
import duan1.core.banhang.service.impl.PhieuGiamGiaServiceImpl;
import duan1.core.banhang.service.impl.SPCTResponceServiceImpl;
import duan1.entity.HinhThucThanhToan;
import duan1.entity.HoaDon;
import duan1.entity.KhachHang;
import duan1.utils.GlobalVariable;
import duan1.utils.Helper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import lombok.extern.slf4j.Slf4j;

/**
 *
 * @author tuang
 */
@Slf4j
public class Form_BanHang extends javax.swing.JPanel {

    private final HinhThucThanhToanServiceImpl hinhThucThanhToanService;
    private final HoaDonService hoaDonService;
    private final SPCTResponceServiceImpl sPCTResponceServiceImpl;
    private final HoaDonChiTietService hoaDonChiTietService;
    private final KhachHangService khachHangService;
    private final PhieuGiamGiaService phieuGiamGiaService;
    // list
    Map<Integer, String> idHoaDons = new HashMap<>();
    Map<Integer, String> idsGioHangs = new HashMap<>();
    Map<Integer, String> idSanPhams = new HashMap<>();
    Map<String, String> idHinhThucThanhToan = new HashMap<>();

    // model
    private DefaultTableModel dtmHoaDon;
    private DefaultTableModel dtmGioHang;
    private DefaultTableModel dtmSPCT;

    //common
    private int lastIdHoaDon = 0;

    public String idKhacHang = null;
    public String idPhieuGiamGia = null;
    public double thanhTien = 0;

    public Form_BanHang() {
        initComponents();

        this.hinhThucThanhToanService = new HinhThucThanhToanServiceImpl();
        this.hoaDonService = new HoaDonServiceImpl();
        this.sPCTResponceServiceImpl = new SPCTResponceServiceImpl();
        this.hoaDonChiTietService = new HoaDonChiTietServiceImpl();
        this.khachHangService = new KhachHangServiceImpl();
        this.phieuGiamGiaService = new PhieuGiamGiaServiceImpl();

        init();
        loadData();
    }

    private void init() {
        tblGioHang.setRowHeight(25);
        tblHoaDon.setRowHeight(25);
        tblSanPham.setRowHeight(25);

        dtmHoaDon = (DefaultTableModel) tblHoaDon.getModel();
        dtmGioHang = (DefaultTableModel) tblGioHang.getModel();
        dtmSPCT = (DefaultTableModel) tblSanPham.getModel();

        // fill table
        fillHoaDon(hoaDonService.getAllResponse());
        fillSanPhamChiTiet(sPCTResponceServiceImpl.getAllChiTiet());

        txtTenKhachhangInfo.setText("Khách bán lẻ");
    }

    private void loadData() {
        // combobox
        hinhThucThanhToanService.getAll().forEach((element) -> {
            cbbHTTT.addItem(element.getTenHinhThucThanhToan());
            idHinhThucThanhToan.put(element.getTenHinhThucThanhToan(), element.getId());
        });
    }

    private void fillHoaDon() {
        fillHoaDon(hoaDonService.getAllResponse());
    }

    private void fillHoaDon(List<HoaDonResponse> hoadons) {
        dtmHoaDon.setRowCount(0);
        hoadons.forEach((t) -> {
            dtmHoaDon.addRow(t.toRowData());
            idHoaDons.put(dtmHoaDon.getRowCount() - 1, t.getId());
        });
    }

    private void fillGioHang(String idHoaDon) {
        dtmGioHang.setRowCount(0);
        hoaDonChiTietService.findHDCTResponseByID(idHoaDon).forEach(
                hdct -> {
                    dtmGioHang.addRow(new Object[]{
                hdct.getMa(),
                hdct.getTen(),
                hdct.getSoLuong(),
                Helper.formatMoneyVND(hdct.getDonGia()),
                hdct.getGiamGia() + "%",
                Helper.formatMoneyVND(hdct.getDonGiaGiam()),
                Helper.formatMoneyVND(hdct.getThanhTien())});
                    idsGioHangs.put(dtmGioHang.getRowCount() - 1, hdct.getId());
                }
        );
    }

    private void fillSanPhamChiTiet() {
        fillSanPhamChiTiet(sPCTResponceServiceImpl.getAllChiTiet());
    }

    private void fillSanPhamChiTiet(List<SPCTResponse> sPCTResponses) {
        dtmSPCT.setRowCount(0);
        idSanPhams.clear();
        sPCTResponses.forEach(sanPham
                -> {
            dtmSPCT.addRow(
                    new Object[]{
                        sanPham.getMaSPCT(),
                        sanPham.getTenSanPham(),
                        sanPham.getKichThuoc(),
                        sanPham.getMauSac(),
                        sanPham.getChatLieu(),
                        sanPham.getKieuDang(),
                        sanPham.getHoaTiet(),
                        sanPham.getSoLuong(),
                        Helper.formatMoneyVND(sanPham.getDonGia())
                    }
            );
            idSanPhams.put(dtmSPCT.getRowCount() - 1, sanPham.getId());
        });
    }

    private void fillThongTinHoaDon(int index) {
        lblMaHoaDon.setText(tblHoaDon.getValueAt(index, 0).toString());
        lblNgayTao.setText(tblHoaDon.getValueAt(index, 1).toString());
        lblNhanVien.setText(GlobalVariable.getGlobalvariables(GlobalVariablesConstant.USER_CURRENT_NAME).toString());

        String idHoaDon = idHoaDons.get(index);
        HoaDon hoaDon = hoaDonService.getHoaDonById(idHoaDon);

        if (hoaDon.getIdKhachHang() != null) {
            KhachHang khachHang = khachHangService.getByID(hoaDon.getIdKhachHang());
            if (khachHang != null) {
                idKhacHang = khachHang.getId();
                txtTenKhachhangInfo.setText(khachHang.getTenKhachHang());
                txtmaKhachHangInfo.setText(khachHang.getMaKhachHang());
                lblTenKhachHang.setText(txtTenKhachhangInfo.getText());
            }
        } else {
            idKhacHang = null;
            txtTenKhachhangInfo.setText("Khách bán lẻ");
            txtmaKhachHangInfo.setText("");
            lblTenKhachHang.setText(txtTenKhachhangInfo.getText());
        }

        double sum = 0;

        for (int i = 0; i < tblGioHang.getRowCount(); i++) {
            sum += Helper.convertFormatMoneyToDouble(tblGioHang.getValueAt(i, 6).toString());
        }
        lblTongTien.setText(Helper.formatMoneyVND(sum));

        if (hoaDon.getIdHinhThucThanhToan() != null) {
            HinhThucThanhToan httt = hinhThucThanhToanService.gethtttByID(hoaDon.getIdHinhThucThanhToan());
            cbbHTTT.setSelectedItem(httt.getTenHinhThucThanhToan());
        } else {
            cbbHTTT.setSelectedItem("Tiền mặt");
        }

        if (hoaDon.getIdPhieuGiamGia() != null) {
            PhieuGiamGiaResponse pggr = phieuGiamGiaService.getPhieuGiamGiaResponseById(hoaDon.getIdPhieuGiamGia());

            if (pggr != null) {
                lblPhieuGiamGia.setText(pggr.getPhanTramGiam() + "%");
                Double tongTienSauGiam = sum - sum * (pggr.getPhanTramGiam() / 100);
                txtTienSauGiam.setText(Helper.formatMoneyVND(tongTienSauGiam));
            }
        } else {
            lblPhieuGiamGia.setText("");
            txtTienSauGiam.setText("");
        }

        txtTienKhachTra.setText("");
        txtTienThua.setText("");

        lblTongTatCa.setText("Tổng : " + (txtTienSauGiam.getText().trim().length() != 0 ? txtTienSauGiam.getText().trim() : lblTongTien.getText()));
    }

    // swing
    private int nhapSoLuongInput(String message) {
        String input = JOptionPane.showInputDialog(this, message);
        if (input == null) {
            return -1;
        }
        if (checkBlank(input)) {
            return -1;
        }

        int inputInt = Integer.valueOf(input);

        return checkSoLuongHopLe(inputInt) ? inputInt : -1;
    }

    private void thongBao(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    private void clearSelectionTable() {
        tblGioHang.clearSelection();
        tblHoaDon.clearSelection();
        tblSanPham.clearSelection();
    }

    // common
    private int updateIdHoaDon(int row) {
        return lastIdHoaDon = row;
    }

    private String getLastIdHoaDon() {
        return idHoaDons.get(lastIdHoaDon);
    }

    private boolean checkSoLuongHopLe(int soLuong) {
        return soLuong > 0;
    }

    private boolean checkBlank(String s) {
        return s.isBlank();
    }

    private void fillAllTable() {
        fillGioHang(getLastIdHoaDon());
        fillHoaDon();
        fillSanPhamChiTiet();
    }

    public void setInfoKhachHang(String id, String ma, String ten) {
        int row = tblHoaDon.getSelectedRow();

        if (row == -1) {
            return;
        }
        txtTenKhachhangInfo.setText(ten);
        txtmaKhachHangInfo.setText(ma);
        this.idKhacHang = id;
        lblTenKhachHang.setText(ten);

        hoaDonService.updateKhachHang(idHoaDons.get(tblHoaDon.getSelectedRow()), id);

        fillThongTinHoaDon(row);
    }

    private int checkHoaDonIsSelected() {
        int row = tblHoaDon.getSelectedRow();
        return row;
    }

    public void setIdPhieuGiamGia(String idPhieu) {
        int row = checkHoaDonIsSelected();

        if (row == -1) {
            return;
        }

        if (idPhieu == null) {
            lblPhieuGiamGia.setText("");
            txtTienSauGiam.setText("");
            HoaDon hoaDon = hoaDonService.getHoaDonById(idHoaDons.get(row));
            
            if(hoaDon.getIdPhieuGiamGia() != null) {
                PhieuGiamGiaResponse pggr = phieuGiamGiaService.getPhieuGiamGiaResponseById(hoaDon.getId());
                pggr.setDaApMa(false); 
                phieuGiamGiaService.updatePGGKH(pggr);
            }
            
            hoaDon.setIdPhieuGiamGia(null);
            hoaDonService.updateHoaDon(hoaDon);
            lblTongTatCa.setText("Tổng : " + (txtTienSauGiam.getText().trim().length() != 0 ? txtTienSauGiam.getText().trim() : lblTongTien.getText()));
            return;
        }

        this.idPhieuGiamGia = idPhieu;

        PhieuGiamGiaResponse pggr = phieuGiamGiaService.getPhieuGiamGiaResponseById(idPhieuGiamGia);

        pggr.setDaApMa(true); 
        phieuGiamGiaService.updatePGGKH(pggr);
        
        double sum = Helper.convertFormatMoneyToDouble(lblTongTien.getText());

        if (pggr != null) {
            lblPhieuGiamGia.setText(pggr.getPhanTramGiam() + "%");
            Double tongTienSauGiam = sum - sum * (pggr.getPhanTramGiam() / 100);
            txtTienSauGiam.setText(Helper.formatMoneyVND(tongTienSauGiam));
            lblTongTatCa.setText("Tổng : " + (txtTienSauGiam.getText().trim().length() != 0 ? txtTienSauGiam.getText().trim() : lblTongTien.getText()));
        }

        HoaDon hoaDon = hoaDonService.getHoaDonById(idHoaDons.get(row));

        hoaDon.setIdPhieuGiamGia(pggr.getId());

        hoaDonService.updateHoaDon(hoaDon);
    }

    public void addHoaDonChiTietQR(String idSPCT, int soLuong) {
        int rowHoaDon = checkHoaDonIsSelected();

        if (rowHoaDon == -1) {
            return;
        }

        SPCTResponse sPCTResponse = sPCTResponceServiceImpl.getSPCTResponseById(idSPCT);

        int soLuongTrongCuaHang = sPCTResponse.getSoLuong();
        if (soLuong > soLuongTrongCuaHang) {
            thongBao("Số lượng vừa nhập vượt quá số lượng trong cửa hàng");
            clearSelectionTable();
            return;
        }

        if (rowHoaDon == -1) {
            thongBao("Cần chọn hóa đơn");
            clearSelectionTable();
            return;
        }

        String idHoaDon = idHoaDons.get(rowHoaDon);
        System.out.println(idSPCT);
        int res = hoaDonChiTietService.modifyHDCT(idHoaDon, idSPCT, soLuong);

        if (res > 0) {
            thongBao("Thêm vào giỏ hàng thành công");
        } else {
            thongBao("Thêm vào giỏ hàng thất bại");
        }
        fillAllTable();
    }

    private void clearTable() {
        dtmGioHang.setRowCount(0);
        fillHoaDon();
        fillSanPhamChiTiet();
    }

    private void setTrong() {
        txtmaKhachHangInfo.setText("");
        txtTenKhachhangInfo.setText("Khách bán lẻ");
        lblMaHoaDon.setText("");
        lblNgayTao.setText("");
        lblNhanVien.setText("");
        lblTenKhachHang.setText("");
        lblTongTien.setText("0");
        lblPhieuGiamGia.setText("");
        txtTienKhachTra.setText("");
        txtTienSauGiam.setText("");
        txtTienThua.setText("");
        textArea1.setText("");
        lblTongTatCa.setText("Tổng :");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        scrollPaneWin111 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tblHoaDon = new duan1.view.layout.swing.table.Table();
        btnQuetQR = new duan1.view.layout.swing.button.MyButton();
        btnTaoMoiHoaDon = new duan1.view.layout.swing.button.MyButton();
        btnXoaHoaDon = new duan1.view.layout.swing.button.MyButton();
        jPanel3 = new javax.swing.JPanel();
        scrollPaneWin112 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tblGioHang = new duan1.view.layout.swing.table.Table();
        btnXoaGioHang = new duan1.view.layout.swing.button.MyButton();
        jPanel4 = new javax.swing.JPanel();
        scrollPaneWin113 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tblSanPham = new duan1.view.layout.swing.table.Table();
        txtTimKiem = new duan1.view.layout.swing.text.TextTimKiem();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtmaKhachHangInfo = new javax.swing.JTextField();
        txtTenKhachhangInfo = new javax.swing.JTextField();
        btnChonKhanhHang = new duan1.view.layout.swing.button.MyButton();
        jPanel7 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        cbbHTTT = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        lblTongTatCa = new javax.swing.JLabel();
        txtAreaScroll = new duan1.view.layout.swing.textArea.TextAreaScroll();
        textArea1 = new duan1.view.layout.swing.textArea.TextArea();
        jPanel8 = new javax.swing.JPanel();
        lblMaHoaDon = new javax.swing.JLabel();
        lblNgayTao = new javax.swing.JLabel();
        lblNhanVien = new javax.swing.JLabel();
        lblTenKhachHang = new javax.swing.JLabel();
        lblTongTien = new javax.swing.JLabel();
        btnThanhToan = new duan1.view.layout.swing.button.MyButton();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtTienKhachTra = new javax.swing.JTextField();
        txtTienThua = new javax.swing.JLabel();
        btnChonPGG = new duan1.view.layout.swing.button.MyButton();
        lblPhieuGiamGia = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txtTienSauGiam = new javax.swing.JLabel();

        jPanel1.setPreferredSize(new java.awt.Dimension(1015, 710));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Hóa Đơn Chờ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        tblHoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Mã HD", "Ngày Tạo", "Nhân Viên", "Tổng sản phẩm", "Trạng thái"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblHoaDon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblHoaDonMouseClicked(evt);
            }
        });
        scrollPaneWin111.setViewportView(tblHoaDon);
        if (tblHoaDon.getColumnModel().getColumnCount() > 0) {
            tblHoaDon.getColumnModel().getColumn(0).setMaxWidth(100);
            tblHoaDon.getColumnModel().getColumn(1).setMinWidth(50);
            tblHoaDon.getColumnModel().getColumn(1).setPreferredWidth(50);
        }

        btnQuetQR.setForeground(new java.awt.Color(0, 0, 0));
        btnQuetQR.setText("Quét mã QR");
        btnQuetQR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuetQRActionPerformed(evt);
            }
        });

        btnTaoMoiHoaDon.setForeground(new java.awt.Color(0, 0, 0));
        btnTaoMoiHoaDon.setText("Tạo mới hóa đơn");
        btnTaoMoiHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTaoMoiHoaDonActionPerformed(evt);
            }
        });

        btnXoaHoaDon.setForeground(new java.awt.Color(0, 0, 0));
        btnXoaHoaDon.setText("Xóa");
        btnXoaHoaDon.setPreferredSize(new java.awt.Dimension(70, 24));
        btnXoaHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaHoaDonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPaneWin111, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(btnQuetQR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(btnTaoMoiHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnXoaHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnQuetQR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnTaoMoiHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnXoaHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(scrollPaneWin111, javax.swing.GroupLayout.DEFAULT_SIZE, 174, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Giỏ Hàng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        tblGioHang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã", "Tên", "Số lượng", "Đơn giá", "Giảm giá", "Đơn giá giảm", "Thành tiền"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblGioHang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblGioHangMouseClicked(evt);
            }
        });
        scrollPaneWin112.setViewportView(tblGioHang);
        if (tblGioHang.getColumnModel().getColumnCount() > 0) {
            tblGioHang.getColumnModel().getColumn(1).setMinWidth(300);
            tblGioHang.getColumnModel().getColumn(1).setMaxWidth(300);
            tblGioHang.getColumnModel().getColumn(4).setMinWidth(50);
        }

        btnXoaGioHang.setForeground(new java.awt.Color(0, 0, 0));
        btnXoaGioHang.setText("Xóa");
        btnXoaGioHang.setPreferredSize(new java.awt.Dimension(70, 24));
        btnXoaGioHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaGioHangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPaneWin112, javax.swing.GroupLayout.DEFAULT_SIZE, 823, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnXoaGioHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnXoaGioHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrollPaneWin112, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Sản Phẩm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        tblSanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Mã", "Tên", "Kích thước", "Màu sắc", "Chất liệu", "Kiểu dáng", "Họa tiết", "Số lượng", "Đơn giá"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblSanPham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblSanPhamMouseClicked(evt);
            }
        });
        scrollPaneWin113.setViewportView(tblSanPham);
        if (tblSanPham.getColumnModel().getColumnCount() > 0) {
            tblSanPham.getColumnModel().getColumn(1).setMinWidth(200);
        }

        txtTimKiem.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtTimKiemCaretUpdate(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollPaneWin113, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 381, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrollPaneWin113, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Tại quầy", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel5.setPreferredSize(new java.awt.Dimension(300, 657));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin khách hàng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel2.setText("Mã KH :");

        jLabel3.setText("Họ tên KH : ");

        txtmaKhachHangInfo.setEditable(false);
        txtmaKhachHangInfo.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N

        txtTenKhachhangInfo.setEditable(false);
        txtTenKhachhangInfo.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N

        btnChonKhanhHang.setForeground(new java.awt.Color(0, 0, 0));
        btnChonKhanhHang.setText("Chọn");
        btnChonKhanhHang.setPreferredSize(new java.awt.Dimension(80, 24));
        btnChonKhanhHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChonKhanhHangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 82, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtmaKhachHangInfo)
                    .addComponent(txtTenKhachhangInfo))
                .addGap(10, 10, 10))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnChonKhanhHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(btnChonKhanhHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtmaKhachHangInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtTenKhachhangInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin hóa đơn", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N

        jLabel1.setText("Mã hóa đơn :");

        jLabel4.setText("Ngày Tạo :");

        jLabel5.setText("Nhân viên :");

        jLabel6.setText("Tên khách hàng :");

        jLabel7.setText("Tổng tiền :");

        jLabel8.setText("Hình thức thanh toán :");

        cbbHTTT.setEditable(false);
        cbbHTTT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbbHTTTActionPerformed(evt);
            }
        });

        jLabel9.setText("Phiếu giảm giá");

        jLabel10.setText("Tiền khách trả :");

        lblTongTatCa.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTongTatCa.setText("Tổng : ");

        txtAreaScroll.setBackground(new java.awt.Color(255, 255, 255));
        txtAreaScroll.setLabelText("Chú thích");

        textArea1.setColumns(20);
        textArea1.setRows(5);
        txtAreaScroll.setViewportView(textArea1);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        lblMaHoaDon.setText(" ");

        lblNgayTao.setText(" ");

        lblNhanVien.setText(" ");

        lblTenKhachHang.setText(" ");

        lblTongTien.setText("0");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMaHoaDon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNgayTao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNhanVien, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTenKhachHang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTongTien, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addComponent(lblMaHoaDon)
                .addGap(15, 15, 15)
                .addComponent(lblNgayTao, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(lblNhanVien)
                .addGap(15, 15, 15)
                .addComponent(lblTenKhachHang)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTongTien))
        );

        btnThanhToan.setForeground(new java.awt.Color(0, 0, 0));
        btnThanhToan.setText("Thanh Toán");
        btnThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThanhToanActionPerformed(evt);
            }
        });

        jLabel13.setText("Tiền sau giảm giá");

        txtTienKhachTra.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtTienKhachTraCaretUpdate(evt);
            }
        });

        txtTienThua.setText("0");

        btnChonPGG.setForeground(new java.awt.Color(0, 0, 0));
        btnChonPGG.setText("chọn");
        btnChonPGG.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChonPGGActionPerformed(evt);
            }
        });

        lblPhieuGiamGia.setText(" ");

        jLabel14.setText("Tiền thừa");

        txtTienSauGiam.setText(" ");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6)
                            .addComponent(jLabel5)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(txtAreaScroll, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cbbHTTT, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel13))
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addGap(27, 27, 27)
                                        .addComponent(lblPhieuGiamGia, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnChonPGG, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtTienKhachTra)
                                            .addGroup(jPanel7Layout.createSequentialGroup()
                                                .addComponent(txtTienSauGiam, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(0, 29, Short.MAX_VALUE))))))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addGap(66, 66, 66)
                                .addComponent(txtTienThua, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(109, 109, 109))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                        .addComponent(lblTongTatCa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(15, 15, 15)
                        .addComponent(jLabel4)
                        .addGap(15, 15, 15)
                        .addComponent(jLabel5)
                        .addGap(15, 15, 15)
                        .addComponent(jLabel6)
                        .addGap(15, 15, 15)
                        .addComponent(jLabel7))
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(cbbHTTT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9)
                            .addComponent(lblPhieuGiamGia))
                        .addGap(25, 25, 25))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(btnChonPGG, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)))
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtTienKhachTra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txtTienSauGiam))
                .addGap(5, 5, 5)
                .addComponent(jLabel12)
                .addGap(10, 10, 10)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(txtTienThua))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtAreaScroll, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTongTatCa, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnThanhToan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 670, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 1151, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 10, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 680, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnQuetQRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuetQRActionPerformed
        int row = checkHoaDonIsSelected();
        if (row == -1) {
            thongBao("Cần chọn hóa đơn");
            return;
        }
        new QuetQRCode(this).setVisible(true);
    }//GEN-LAST:event_btnQuetQRActionPerformed

    private void btnTaoMoiHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTaoMoiHoaDonActionPerformed
        if (hoaDonService.createHoaDon() > 0) {
            JOptionPane.showMessageDialog(this, "Tạo hóa đơn thành công");
        } else {
            JOptionPane.showMessageDialog(this, "Tạo hóa đơn thất bại");
        }

        fillHoaDon();
    }//GEN-LAST:event_btnTaoMoiHoaDonActionPerformed

    private void tblHoaDonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblHoaDonMouseClicked
        int row = tblHoaDon.getSelectedRow();

        updateIdHoaDon(row);

        if (row == -1) {
            return;
        }

        int clickCount = evt.getClickCount();
        if (clickCount == 1) {
            fillGioHang(idHoaDons.get(row));
        }

        fillThongTinHoaDon(row);
    }//GEN-LAST:event_tblHoaDonMouseClicked

    private void tblGioHangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblGioHangMouseClicked
        int row = tblGioHang.getSelectedRow();

        if (row == -1) {
            return;
        }

        int clickCount = evt.getClickCount();
        if (clickCount == 1) {

        } else if (clickCount == 2) {
            int soLuong = nhapSoLuongInput("Mời nhập số lượng sản phẩm " + tblGioHang.getValueAt(row, 1) + " càn thay đổi");

            if (soLuong == -1) {
                thongBao("Số lượng nhập không hợp lệ");
                return;
            }

            int res = hoaDonChiTietService.updateSoluongHDCT(idsGioHangs.get(row), soLuong);

            if (res > 0) {
                thongBao("Cập nhật số lượng thành công");
            } else {
                thongBao("Cập nhật số lượng thất bại");
            }
            fillAllTable();
        }
    }//GEN-LAST:event_tblGioHangMouseClicked

    private void tblSanPhamOneClick(int row) {
    }

    private void tblSanPhamMouseDoubleClick(int row) {
        int soLuong = nhapSoLuongInput("Mời nhập số lượng sản phẩm " + tblSanPham.getValueAt(row, 1));
        if (soLuong == -1) {
            return;
        }

        int soLuongTrongCuaHang = Integer.valueOf(tblSanPham.getValueAt(row, 7).toString());
        if (soLuong > soLuongTrongCuaHang) {
            thongBao("Số lượng vừa nhập vượt quá số lượng trong cửa hàng");
            clearSelectionTable();
            return;
        }

        int rowHoaDon = tblHoaDon.getSelectedRow();
        if (rowHoaDon == -1) {
            thongBao("Cần chọn hóa đơn");
            clearSelectionTable();
            return;
        }

        String idHoaDon = idHoaDons.get(rowHoaDon);
        String idSPCT = idSanPhams.get(row);
        System.out.println(idSPCT);
        int res = hoaDonChiTietService.modifyHDCT(idHoaDon, idSPCT, soLuong);

        if (res > 0) {
            thongBao("Thêm vào giỏ hàng thành công");
        } else {
            thongBao("Thêm vào giỏ hàng thất bại");
        }
        fillAllTable();
    }

    private void tblSanPhamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblSanPhamMouseClicked
        int row = tblSanPham.getSelectedRow();

        int clickCount = evt.getClickCount();
        if (clickCount == 1) {
            tblSanPhamOneClick(row);
        } else if (clickCount == 2) {
            tblSanPhamMouseDoubleClick(row);
        }
    }//GEN-LAST:event_tblSanPhamMouseClicked

    private void btnXoaGioHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaGioHangActionPerformed
        int row = tblGioHang.getSelectedRow();

        if (row == -1) {
            thongBao("Cần chọn sản phảm");
            return;
        }

        int res = hoaDonChiTietService.deleteHDCT(idsGioHangs.get(row), Integer.valueOf(tblGioHang.getValueAt(row, 2).toString()));

        if (res > 0) {
            thongBao("Xóa thành công");
        } else {
            thongBao("Xóa thật bại");
        }

        fillAllTable();
    }//GEN-LAST:event_btnXoaGioHangActionPerformed

    private void btnXoaHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaHoaDonActionPerformed
        int row = tblHoaDon.getSelectedRow();

        if (row == -1) {
            thongBao("Cần chọn hóa đơn !!!");
            return;
        }

        int res = hoaDonService.deleteHoaDon(idHoaDons.get(row));

        if (res > 0) {
            thongBao("Xóa thành công");
        } else {
            thongBao("Xóa thật bại");
        }

        fillAllTable();
    }//GEN-LAST:event_btnXoaHoaDonActionPerformed

    private void btnChonKhanhHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChonKhanhHangActionPerformed

        new KhachHangView(this).setVisible(true);

    }//GEN-LAST:event_btnChonKhanhHangActionPerformed

    private void txtTienKhachTraCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtTienKhachTraCaretUpdate
        int row = checkHoaDonIsSelected();

        if (row == -1) {
            return;
        }

        String tienKhachTraStr = txtTienKhachTra.getText().trim();
        if (tienKhachTraStr.length() == 0) {
            return;
        }

        double tongTien = txtTienSauGiam.getText().trim().length() != 0
                ? Helper.convertFormatMoneyToDouble(txtTienSauGiam.getText())
                : Helper.convertFormatMoneyToDouble(lblTongTien.getText());

        double tienKhachTra = Helper.convertFormatMoneyToDouble(tienKhachTraStr);

        if (tienKhachTra < tongTien) {
            txtTienThua.setText(0 + "");
            return;
        }

        double tienThua = tienKhachTra - tongTien;
        txtTienThua.setText(Helper.formatMoneyVND(tienThua) + "");
    }//GEN-LAST:event_txtTienKhachTraCaretUpdate

    private void cbbHTTTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbbHTTTActionPerformed

    }//GEN-LAST:event_cbbHTTTActionPerformed

    private void btnThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThanhToanActionPerformed
        int row = checkHoaDonIsSelected();
        if (row == -1) {
            thongBao("Cần chọn hoá đơn");
            return;
        }

        int isThanhToan = JOptionPane.showConfirmDialog(this, "Bạn chắc chắn muốn thanh toán !!!");

        if (isThanhToan != 0) {
            return;
        }

        if (lblPhieuGiamGia.getText().trim().length() != 0) {
            if (Helper.convertFormatMoneyToDouble(txtTienKhachTra.getText()) < Helper.convertFormatMoneyToDouble(txtTienSauGiam.getText())) {
                thongBao("Tiền khách trả thiếu");
                return;
            }
        } else {
            if ((txtTienKhachTra.getText().trim()).length() == 0) {
                thongBao("Chưa trả tiền");
                return;
            }
            else if (Helper.convertFormatMoneyToDouble(txtTienKhachTra.getText()) < Helper.convertFormatMoneyToDouble(lblTongTien.getText())) {
                thongBao("Tiền khách trả thiếu");
                return;
            }

        }

        HoaDon hoaDon = hoaDonService.getHoaDonById(idHoaDons.get(row));

//        if (hoaDon.getIdPhieuGiamGia() != null) {
//            PhieuGiamGiaResponse pgg = phieuGiamGiaService.getPhieuGiamGiaResponseById(hoaDon.getIdPhieuGiamGia());
//
//            phieuGiamGiaService.updatePGGKH(pgg);
//        }

        hoaDon.setTinhTrang(true);

        hoaDon.setIdHinhThucThanhToan(idHinhThucThanhToan.get(cbbHTTT.getSelectedItem()));

        int res = hoaDonService.updateHoaDon(hoaDon);
        if (res > 0) {
            thongBao("Thanh toán thành công");
            clearTable();;
            this.setTrong();

        } else {
            thongBao("Thanh toán thất bại");
        }


    }//GEN-LAST:event_btnThanhToanActionPerformed

    private void txtTimKiemCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtTimKiemCaretUpdate
        String search = txtTimKiem.getText();
        System.out.println(search);
        fillSanPhamChiTiet(sPCTResponceServiceImpl.search(search));
    }//GEN-LAST:event_txtTimKiemCaretUpdate

    private void btnChonPGGActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChonPGGActionPerformed
        if (idKhacHang == null) {
            thongBao("Không có phiểu giảm giá cho khách bán hàng");
            return;
        }

        this.thanhTien = Helper.convertFormatMoneyToDouble(lblTongTien.getText() + "");

        new ThemPhieuGiamGiaView(this).setVisible(true);
    }//GEN-LAST:event_btnChonPGGActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private duan1.view.layout.swing.button.MyButton btnChonKhanhHang;
    private duan1.view.layout.swing.button.MyButton btnChonPGG;
    private duan1.view.layout.swing.button.MyButton btnQuetQR;
    private duan1.view.layout.swing.button.MyButton btnTaoMoiHoaDon;
    private duan1.view.layout.swing.button.MyButton btnThanhToan;
    private duan1.view.layout.swing.button.MyButton btnXoaGioHang;
    private duan1.view.layout.swing.button.MyButton btnXoaHoaDon;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbbHTTT;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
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
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JLabel lblMaHoaDon;
    private javax.swing.JLabel lblNgayTao;
    private javax.swing.JLabel lblNhanVien;
    private javax.swing.JLabel lblPhieuGiamGia;
    private javax.swing.JLabel lblTenKhachHang;
    private javax.swing.JLabel lblTongTatCa;
    private javax.swing.JLabel lblTongTien;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin111;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin112;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin113;
    private duan1.view.layout.swing.table.Table tblGioHang;
    private duan1.view.layout.swing.table.Table tblHoaDon;
    private duan1.view.layout.swing.table.Table tblSanPham;
    private duan1.view.layout.swing.textArea.TextArea textArea1;
    private duan1.view.layout.swing.textArea.TextAreaScroll txtAreaScroll;
    private javax.swing.JTextField txtTenKhachhangInfo;
    private javax.swing.JTextField txtTienKhachTra;
    private javax.swing.JLabel txtTienSauGiam;
    private javax.swing.JLabel txtTienThua;
    private duan1.view.layout.swing.text.TextTimKiem txtTimKiem;
    private javax.swing.JTextField txtmaKhachHangInfo;
    // End of variables declaration//GEN-END:variables
}
