package duan1.view.layout.component;

import duan1.constant.GlobalVariablesConstant;
import duan1.constant.Permission;
import duan1.constant.Role;
import duan1.utils.GlobalVariable;
import duan1.view.layout.event.EventMenuSelected;
import duan1.view.layout.model.Model_Menu;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.Map;
import java.util.Set;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;

public class Menu extends javax.swing.JPanel {

    private EventMenuSelected event;

    public void addEventMenuSelected(EventMenuSelected event) {
        this.event = event;
        listMenu1.addEventMenuSelected(event);
    }
    private JComponent[] menuItems;

    public Menu() {
        initComponents();
        setOpaque(false);
        listMenu1.setOpaque(false);
        init();
        menuItems = new JComponent[14];
        menuItems[0] = new JButton("Trang chủ");
        menuItems[1] = new JButton("Bán hàng");
        menuItems[2] = new JButton("Sản phẩm");
        menuItems[3] = new JButton("Hóa đơn");
        menuItems[4] = new JButton("Thống kê");
        menuItems[5] = new JButton("Nhân viên");
        menuItems[6] = new JButton("Khách hàng");
        menuItems[7] = new JButton("Phiếu giảm giá");
        menuItems[8] = new JButton("Đợt giảm giá");
        menuItems[13] = new JButton("Thoát");

        // Thêm các menuItems vào panel
        for (JComponent item : menuItems) {
            if (item != null) {
                add(item);
            }
        }
    }

    private void init() {
        listMenu1.addItem(new Model_Menu("1", "Trang Chủ", Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("2", "Bán Hàng", Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("3", "Sản Phẩm", Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("4", "Hóa Đơn", Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("5", "Thống Kê", Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("6", "Nhân Viên", Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("7", "Khách Hàng", Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("8", "Phiếu Giảm Giá", Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("9", "Đợt Giảm Giá", Model_Menu.MenuType.MENU));
        listMenu1.addItem(new Model_Menu("", "", Model_Menu.MenuType.EMPTY));
        listMenu1.addItem(new Model_Menu("", "", Model_Menu.MenuType.EMPTY));
        listMenu1.addItem(new Model_Menu("", "", Model_Menu.MenuType.EMPTY));
        listMenu1.addItem(new Model_Menu("", "", Model_Menu.MenuType.EMPTY));

        listMenu1.addItem(new Model_Menu("10", "Thoát", Model_Menu.MenuType.MENU));

        String nameUserCurrent = GlobalVariable.getGlobalvariables(GlobalVariablesConstant.USER_CURRENT_NAME) != null ? GlobalVariable.getGlobalvariables(GlobalVariablesConstant.USER_CURRENT_NAME).toString() : "";
        listMenu1.addItem(new Model_Menu("", nameUserCurrent, Model_Menu.MenuType.TITLE));
        String roleUserCurrent = (GlobalVariable.getGlobalvariables(GlobalVariablesConstant.USER_CURRENT_ROLE) == Role.ADMIN ? "Quản lý" : "Nhân viên");
        listMenu1.addItem(new Model_Menu("", "Chức vụ : " + roleUserCurrent, Model_Menu.MenuType.TITLE));
    }

    public void updateMenuBasedOnPermissions(Set<Permission> permissions, Map<Integer, Permission> permissionMap) {
        for (int i = 0; i < menuItems.length; i++) {
            if (menuItems[i] != null) {
                Permission requiredPermission = permissionMap.get(i);
                boolean isEnabled = requiredPermission != null && permissions != null && permissions.contains(requiredPermission);
                menuItems[i].setEnabled(isEnabled);
                menuItems[i].setToolTipText(isEnabled ? "" : "Bạn không có quyền truy cập");
                menuItems[i].setForeground(isEnabled ? Color.BLACK : Color.GRAY);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMoving = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        listMenu1 = new duan1.view.layout.swing.ListMenu<>();

        panelMoving.setOpaque(false);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/duan1/view/layout/icon/logo.png"))); // NOI18N

        javax.swing.GroupLayout panelMovingLayout = new javax.swing.GroupLayout(panelMoving);
        panelMoving.setLayout(panelMovingLayout);
        panelMovingLayout.setHorizontalGroup(
            panelMovingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelMovingLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelMovingLayout.setVerticalGroup(
            panelMovingLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMovingLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelMoving, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(listMenu1, javax.swing.GroupLayout.DEFAULT_SIZE, 0, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panelMoving, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(listMenu1, javax.swing.GroupLayout.DEFAULT_SIZE, 537, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    @Override
    protected void paintChildren(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        GradientPaint gp = new GradientPaint(0, 0, Color.decode("#00B4DB"), 0, getHeight(), Color.decode("#0083B0"));
        g2.setPaint(gp);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
        g2.fillRect(getWidth() - 20, 0, getWidth(), getHeight());
        super.paintChildren(g);
    }

    private int x;
    private int y;

    public void initMoving(JFrame frame) {
        panelMoving.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                x = e.getX();
                y = e.getY();
            }

        });

        panelMoving.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                frame.setLocation(e.getXOnScreen() - x, e.getYOnScreen() - y);
            }

        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel2;
    private duan1.view.layout.swing.ListMenu<String> listMenu1;
    private javax.swing.JPanel panelMoving;
    // End of variables declaration//GEN-END:variables

}
