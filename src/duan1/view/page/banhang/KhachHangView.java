package duan1.view.page.banhang;

import duan1.entity.KhachHang;
import duan1.core.banhang.service.KhachHangService;
import duan1.core.banhang.service.impl.KhachHangServiceImpl;
import duan1.utils.Helper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class KhachHangView extends javax.swing.JFrame {

    private final KhachHangService khachHangService;

    private DefaultTableModel dtm;

    private Form_BanHang banHangPage;

    private Map<Integer, String> idKhachHangs = new HashMap<>();

    public KhachHangView(Form_BanHang banHangPage) {
        initComponents();
        this.khachHangService = new KhachHangServiceImpl();
        this.banHangPage = banHangPage;
        dtm = (DefaultTableModel) tblKhachHang.getModel();

        fillKhachHang();
        init();
    }

    // init properties
    private void init() {

    }

    private void fillKhachHang() {
        fillKhachHang(khachHangService.getAll());
    }

    private void fillKhachHang(List<KhachHang> khachHangs) {
        dtm.setRowCount(0);
        khachHangs.forEach((khachHang) -> {
            dtm.addRow(new Object[]{
                khachHang.getMaKhachHang(),
                khachHang.getTenKhachHang(),
                khachHang.isGioiTinh() ? "Nam" : "Nữ",
                khachHang.getSoDienThoai(),
                khachHang.getEmail()
            });
            idKhachHangs.put(dtm.getRowCount() - 1, khachHang.getId());
        });
    }

    private KhachHang readForm() {
        if ((txtTenKhachHang.getText().trim()).isBlank()) {
            JOptionPane.showMessageDialog(this, "Tên trống.");
            txtTenKhachHang.requestFocus();
            return null;
        }

        if (!txtTenKhachHang.getText().trim().matches("^[\\p{L} ]+$")) {
            JOptionPane.showMessageDialog(this, "Tên không hợp lệ. Không được chứa số hoặc ký tự đặc biệt.");
            txtTenKhachHang.requestFocus();
            return null;
        }

        if ((txtSoDienThoai.getText().trim()).isBlank()) {
            JOptionPane.showMessageDialog(this, "Số điện thoại trống.");
            txtSoDienThoai.requestFocus();
            return null;
        }

        if (!(txtSoDienThoai.getText().trim()).matches("^0[35789][0-9]{8}$")) {
            JOptionPane.showMessageDialog(this, "Số điện thoại phải hợp lệ : Bắt đầu từ 0 và có 10 hoặc 11 số");
            txtSoDienThoai.requestFocus();
            return null;
        }

        if ((txtEmail.getText().trim()).isBlank()) {
            JOptionPane.showMessageDialog(this, "Email trống.");
            txtEmail.requestFocus();
            return null;
        }

        if (!(txtEmail.getText().trim()).matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) {
            JOptionPane.showMessageDialog(this, "Email phải có định dạng đúng và là địa chỉ Gmail (ví dụ: ten@gmail.com)");
            txtEmail.requestFocus();
            return null;
        }
        return KhachHang.builder()
                .maKhachHang(Helper.genenrateCodeKhachHang())
                .tenKhachHang(txtTenKhachHang.getText())
                .soDienThoai(txtSoDienThoai.getText())
                .email(txtEmail.getText())
                .gioiTinh(rdoNam.isSelected())
                .build();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDesktopPane1 = new javax.swing.JDesktopPane();
        buttonGroup1 = new javax.swing.ButtonGroup();
        materialTabbed1 = new duan1.view.layout.swing.tabbed.MaterialTabbed();
        panelBorder1 = new duan1.view.layout.swing.PanelBorder();
        textTimKiem1 = new duan1.view.layout.swing.text.TextTimKiem();
        scrollPaneWin111 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tblKhachHang = new duan1.view.layout.swing.table.Table();
        btnChon = new duan1.view.layout.swing.button.MyButton();
        panelBorder3 = new duan1.view.layout.swing.PanelBorder();
        panelShadow1 = new duan1.view.layout.swing.shadow.PanelShadow();
        panelBorder2 = new duan1.view.layout.swing.PanelBorder();
        jLabel1 = new javax.swing.JLabel();
        txtTenKhachHang = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtSoDienThoai = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        rdoNam = new duan1.view.layout.swing.radio.RadioButtonCustom();
        rdoNu = new duan1.view.layout.swing.radio.RadioButtonCustom();
        myButton1 = new duan1.view.layout.swing.button.MyButton();

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        tblKhachHang.setModel(new javax.swing.table.DefaultTableModel(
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
                "Mã", "Tên", "Giới tính", "Số điện thoại", "Email"
            }
        ));
        tblKhachHang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblKhachHangMouseClicked(evt);
            }
        });
        scrollPaneWin111.setViewportView(tblKhachHang);
        if (tblKhachHang.getColumnModel().getColumnCount() > 0) {
            tblKhachHang.getColumnModel().getColumn(0).setMinWidth(80);
            tblKhachHang.getColumnModel().getColumn(0).setMaxWidth(80);
            tblKhachHang.getColumnModel().getColumn(2).setMinWidth(70);
            tblKhachHang.getColumnModel().getColumn(2).setMaxWidth(70);
            tblKhachHang.getColumnModel().getColumn(3).setMinWidth(120);
            tblKhachHang.getColumnModel().getColumn(3).setMaxWidth(120);
        }

        btnChon.setForeground(new java.awt.Color(0, 0, 0));
        btnChon.setText("Chọn");
        btnChon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnChonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(textTimKiem1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnChon, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(textTimKiem1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                .addComponent(btnChon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        materialTabbed1.addTab("Danh sách khách hàng", panelBorder1);

        panelBorder3.setBackground(new java.awt.Color(255, 255, 255));

        panelBorder2.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setText("Tên khách hàng");

        jLabel2.setText("Số điện thoại");

        jLabel3.setText("Email");

        jLabel4.setText("Giới tính ");

        buttonGroup1.add(rdoNam);
        rdoNam.setText("Nam");

        buttonGroup1.add(rdoNu);
        rdoNu.setText("Nữ");

        myButton1.setForeground(new java.awt.Color(0, 0, 0));
        myButton1.setText("Thêm");
        myButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                myButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBorder2Layout = new javax.swing.GroupLayout(panelBorder2);
        panelBorder2.setLayout(panelBorder2Layout);
        panelBorder2Layout.setHorizontalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTenKhachHang)
                    .addComponent(txtSoDienThoai)
                    .addComponent(txtEmail)
                    .addGroup(panelBorder2Layout.createSequentialGroup()
                        .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2)
                            .addGroup(panelBorder2Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(29, 29, 29)
                                .addComponent(rdoNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(rdoNu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 94, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(myButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelBorder2Layout.setVerticalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTenKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(rdoNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rdoNu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSoDienThoai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 73, Short.MAX_VALUE)
                .addComponent(myButton1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43))
        );

        javax.swing.GroupLayout panelShadow1Layout = new javax.swing.GroupLayout(panelShadow1);
        panelShadow1.setLayout(panelShadow1Layout);
        panelShadow1Layout.setHorizontalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelBorder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelShadow1Layout.setVerticalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelBorder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout panelBorder3Layout = new javax.swing.GroupLayout(panelBorder3);
        panelBorder3.setLayout(panelBorder3Layout);
        panelBorder3Layout.setHorizontalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder3Layout.createSequentialGroup()
                .addGap(124, 124, 124)
                .addComponent(panelShadow1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(134, Short.MAX_VALUE))
        );
        panelBorder3Layout.setVerticalGroup(
            panelBorder3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelShadow1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        materialTabbed1.addTab("Thiết lập thông tin khách hàng", panelBorder3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(materialTabbed1, javax.swing.GroupLayout.PREFERRED_SIZE, 573, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(materialTabbed1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnChonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnChonActionPerformed
        int row = tblKhachHang.getSelectedRow();

        if (row == -1) {
            return;
        }

        banHangPage.setInfoKhachHang(
                idKhachHangs.get(row),
                tblKhachHang.getValueAt(row, 0).toString(),
                tblKhachHang.getValueAt(row, 1).toString()
        );

        this.dispose();
    }//GEN-LAST:event_btnChonActionPerformed

    private void tblKhachHangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblKhachHangMouseClicked
        if (evt.getClickCount() == 2) {
            int row = tblKhachHang.getSelectedRow();

            if (row == -1) {
                return;
            }

            banHangPage.setInfoKhachHang(
                    idKhachHangs.get(row),
                    tblKhachHang.getValueAt(row, 1).toString(),
                    tblKhachHang.getValueAt(row, 2).toString()
            );

            this.dispose();
        }
    }//GEN-LAST:event_tblKhachHangMouseClicked

    private void myButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_myButton1ActionPerformed

        KhachHang khachHang = readForm();

        KhachHang khachHangSuccess = khachHangService.createKhachHang(khachHang);

        if (khachHangSuccess != null) {
            banHangPage.setInfoKhachHang(
                    khachHangSuccess.getId(),
                    khachHang.getMaKhachHang(),
                    khachHang.getTenKhachHang()
            );

            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Thêm khách hàng thất bại");
        }

    }//GEN-LAST:event_myButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private duan1.view.layout.swing.button.MyButton btnChon;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private duan1.view.layout.swing.tabbed.MaterialTabbed materialTabbed1;
    private duan1.view.layout.swing.button.MyButton myButton1;
    private duan1.view.layout.swing.PanelBorder panelBorder1;
    private duan1.view.layout.swing.PanelBorder panelBorder2;
    private duan1.view.layout.swing.PanelBorder panelBorder3;
    private duan1.view.layout.swing.shadow.PanelShadow panelShadow1;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdoNam;
    private duan1.view.layout.swing.radio.RadioButtonCustom rdoNu;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin111;
    private duan1.view.layout.swing.table.Table tblKhachHang;
    private duan1.view.layout.swing.text.TextTimKiem textTimKiem1;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtSoDienThoai;
    private javax.swing.JTextField txtTenKhachHang;
    // End of variables declaration//GEN-END:variables
}
