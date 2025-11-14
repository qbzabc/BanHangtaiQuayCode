package duan1.view.layout.main;

import duan1.constant.GlobalVariablesConstant;
import duan1.constant.Permission;
import duan1.constant.Role;
import duan1.utils.GlobalVariable;
import duan1.view.layout.event.EventMenuSelected;
import duan1.view.layout.form.Form_Home;
import duan1.view.login.main.MainLogin;
import duan1.view.page.NhanVien.Form_NhanVien;
import duan1.view.page.banhang.Form_BanHang;
import duan1.view.page.dotgiamgia.Form_DotGiamGia;
import duan1.view.page.hoadon.Form_Hoadon;
import duan1.view.page.khachhang.Form_KhachHang;
import duan1.view.page.phieugiamgia.Form_PhieuGiamGia;
import duan1.view.page.sanpham.sanpham.Form_SanPham;
import duan1.view.page.thongke.Form_ThongKe;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.swing.JComponent;
import javax.swing.JOptionPane;

public class Main extends javax.swing.JFrame {

    private static final Map<Integer, Permission> MENU_PERMISSION_MAP = new HashMap<>();

    static {
        MENU_PERMISSION_MAP.put(0, Permission.VIEW_HOME);
        MENU_PERMISSION_MAP.put(1, Permission.VIEW_BANHANG);
        MENU_PERMISSION_MAP.put(2, Permission.VIEW_SANPHAM);
        MENU_PERMISSION_MAP.put(3, Permission.VIEW_HOADON);
        MENU_PERMISSION_MAP.put(4, Permission.VIEW_THONGKE);
        MENU_PERMISSION_MAP.put(5, Permission.VIEW_NHANVIEN);
        MENU_PERMISSION_MAP.put(6, Permission.VIEW_KHACHHANG);
        MENU_PERMISSION_MAP.put(7, Permission.VIEW_PHIEUGIAMGIA);
        MENU_PERMISSION_MAP.put(8, Permission.VIEW_DOTGIAMGIA);
        MENU_PERMISSION_MAP.put(13, Permission.EXIT);
    }

    public Main() {
        initComponents();
        setForm(new Form_Home());
        setBackground(new Color(0, 0, 0, 0));
        menu.initMoving(Main.this);
        updateMenuBasedOnPermissions();
        menu.addEventMenuSelected(new EventMenuSelected() {
            @Override
            public void selected(int index) {
                Set<Permission> permissions = (Set<Permission>) GlobalVariable.getGlobalvariables("USER_PERMISSIONS");
                if (permissions == null) {
                    JOptionPane.showMessageDialog(null, "Quyền truy cập chưa được thiết lập");
                    return;
                }
                Permission requiredPermission = MENU_PERMISSION_MAP.get(index);
                if (requiredPermission == null || !permissions.contains(requiredPermission)) {
                    
                    JOptionPane.showMessageDialog(null, "Bạn không có quyền truy cập");
                    return;
                }
                switch (index) {
                    case 0:      
                        setForm(new Form_Home());
                        break;
                    case 1:
                        setForm(new Form_BanHang());
                        break;
                    case 2:
                        setForm(new Form_SanPham());
                        break;
                    case 3:
                        setForm(new Form_Hoadon());
                        break;
                    case 4:
                        setForm(new Form_ThongKe());
                        break;
                    case 5:
                        setForm(new Form_NhanVien());
                        break;
                    case 6:
                        setForm(new Form_KhachHang());
                        break;
                    case 7:
                        setForm(new Form_PhieuGiamGia());
                        break;
                    case 8:
                        setForm(new Form_DotGiamGia());
                        break;
                    case 13:
                        exitApp();
                        break;
                    default:
                        break;
                }
            }
        });
    }

    
    private void updateMenuBasedOnPermissions() {
        Set<Permission> permissions = (Set<Permission>) GlobalVariable.getGlobalvariables("USER_PERMISSIONS");
        if (permissions == null) {
            permissions = new HashSet<>();
            JOptionPane.showMessageDialog(this, "Quyền truy cập chưa được thiết lập, sử dụng quyền mặc định (rỗng)");
            System.out.println("USER_PERMISSIONS is null");

        } else {
            System.out.println("Permissions: " + permissions);
        }
        menu.updateMenuBasedOnPermissions(permissions, MENU_PERMISSION_MAP);
    }

    private void exitApp() {
        this.dispose();
        new MainLogin().setVisible(true);
    }

    private void setForm(JComponent com) {
        main.removeAll();
        main.add(com);
        main.repaint();
        main.revalidate();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new duan1.view.layout.swing.PanelBorder();
        menu = new duan1.view.layout.component.Menu();
        main = new duan1.view.layout.swing.PanelBorder();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setPreferredSize(new java.awt.Dimension(1400, 700));

        panelBorder1.setPreferredSize(new java.awt.Dimension(1400, 800));

        main.setBackground(new java.awt.Color(255, 255, 255));
        main.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(main, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menu, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(main, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1300, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Main().setVisible(true);
            }
        });
    }

    @Override
    public void paintComponents(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        // Bật chế độ khử răng cưa
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        super.paintComponents(g); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private duan1.view.layout.swing.PanelBorder main;
    private duan1.view.layout.component.Menu menu;
    private duan1.view.layout.swing.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
