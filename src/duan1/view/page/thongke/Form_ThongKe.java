/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package duan1.view.page.thongke;

import duan1.view.layout.swing.chart.ModelChart;
import duan1.core.thongke.response.ThongKeResponse;
import duan1.core.thongke.service.impl.ThongKeNamResponseServiceImpl;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.text.DecimalFormat;
import java.time.Year;
import java.time.ZoneOffset;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.Timer;

/**
 *
 * @author vuongdactai
 */
public class Form_ThongKe extends javax.swing.JPanel {

    ThongKeNamResponseServiceImpl tkns = new ThongKeNamResponseServiceImpl();
    DefaultTableModel dtm = new DefaultTableModel();
    DecimalFormat format = new DecimalFormat("#,###");

    private long[] getYear(int year) {
        LocalDateTime startOfYear = LocalDateTime.of(year, 1, 1, 0, 0, 0, 0);
        long startTimestamp = startOfYear.toInstant(ZoneOffset.UTC).toEpochMilli();

        LocalDateTime endOfYear = LocalDateTime.of(year, 12, 31, 23, 59, 59, 999_999_999);
        long endTimestamp = endOfYear.toInstant(ZoneOffset.UTC).toEpochMilli();

        return new long[]{startTimestamp, endTimestamp};
    }

    private long[] getMonth(int year, int month) {
        LocalDateTime startOfMonth = LocalDateTime.of(year, month, 1, 0, 0, 0, 0);
        long startTimestamp = startOfMonth.toInstant(ZoneOffset.UTC).toEpochMilli();

        LocalDateTime endOfMonth = startOfMonth.plusMonths(1).minusNanos(1);
        long endTimestamp = endOfMonth.toInstant(ZoneOffset.UTC).toEpochMilli();

        return new long[]{startTimestamp, endTimestamp};
    }

    private long[] getDay(int year, int month, int day) {
        LocalDateTime startOfDay = LocalDateTime.of(year, month, day, 0, 0, 0, 0);
        long startTimestamp = startOfDay.toInstant(ZoneOffset.UTC).toEpochMilli();

        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1);
        long endTimestamp = endOfDay.toInstant(ZoneOffset.UTC).toEpochMilli();

        return new long[]{startTimestamp, endTimestamp};
    }

    private int getDayofMonth() {
        int year = Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString());
        int month = Integer.parseInt(cbo_thang.getSelectedItem().toString());
        return LocalDateTime.of(year, month, 1, 0, 0).getMonth().length(Year.isLeap(year));
    }

    private double getTongBanGhiNam(long[] thoiGian) {

        if (cbo_chonNam.getSelectedItem() != null) {
            double tongBanGhi;
            tongBanGhi = tkns.getTongBanGhi(thoiGian[0], thoiGian[1], txt_TKNam.getText()).get(0).getTongBanGhi();
            return tongBanGhi;
        } else {
            return 0;
        }
    }

    private double getTongBanGhiThang(long[] thoiGian) {

        if (cbo_chonNam.getSelectedItem() != null) {
            double tongBanGhi;
            tongBanGhi = tkns.getTongBanGhi(thoiGian[0], thoiGian[1], txt_TKThang.getText()).get(0).getTongBanGhi();
            return tongBanGhi;
        } else {
            return 0;
        }
    }

    private double getTongBanGhiNgay(long[] thoiGian) {

        if (cbo_chonNam.getSelectedItem() != null) {
            double tongBanGhi;
            tongBanGhi = tkns.getTongBanGhi(thoiGian[0], thoiGian[1], txt_TKToday.getText()).get(0).getTongBanGhi();
            return tongBanGhi;
        } else {
            return 0;
        }
    }

    private int pageSize = 10;
    private int page = 1;
    private int maxPage;

    private static long[] getToday() {
        LocalDateTime startOfDay = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0);
        long startTimestamp = startOfDay.toInstant(ZoneOffset.UTC).toEpochMilli();

        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1);
        long endTimestamp = endOfDay.toInstant(ZoneOffset.UTC).toEpochMilli();

        return new long[]{startTimestamp, endTimestamp};
    }

    private long[] today = getToday();

    private void startRealTimeClock() {
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                String formattedTime = now.format(formatter);
                lb_today.setText(formattedTime);
            }
        });
        timer.start();
    }

    /**
     * Creates new form Form_ThongKho
     */
    public Form_ThongKe() {
        initComponents();
        this.loadNam();
        lineChart1.addLegend("Doanh thu", Color.blue, Color.blue);
        chart1.addLegend("Doanh thu", Color.CYAN, Color.blue);
        doanhThuNam();
        doanhThuThang();
        doanhThuToday();
        startRealTimeClock();
        setMaxPage();
        fillTableToday(tkns.getAll(today[0], today[1], txt_TKToday.getText(), chonNgay(), page, pageSize));
    }

    private void setMaxPage() {
        int maxPageToday = 0, maxPageThang = 0, maxPageNam = 0;

        if (maxPageToday <= 0) {
            maxPageToday = 1;
            lb_soTrangToday.setText(page + " / " + maxPageToday);
        } else {
            double tongBanGhi = getTongBanGhiNgay(today);
            maxPageToday = (int) Math.ceil(tongBanGhi / pageSize);
            lb_soTrangToday.setText(page + " / " + maxPageToday);
        }

        if (maxPageThang <= 0) {
            maxPageThang = 1;
            lb_soTrangThang.setText(page + " / " + maxPageThang);
        } else {
            int chonNam = Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString());
            int chonThang = Integer.parseInt(cbo_thang.getSelectedItem().toString());
            long[] thang = getMonth(chonNam, chonThang);
            double tongBanGhiThang = getTongBanGhiThang(thang);
            maxPageThang = (int) Math.ceil(tongBanGhiThang / pageSize);

            lb_soTrangThang.setText(page + " / " + maxPageNam);
        }

        if (maxPageNam <= 0) {
            maxPageNam = 1;
            lb_trangNam.setText(page + " / " + maxPageThang);
        } else {
            long[] nam;
            int chonNamOfThang = Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString());
            nam = getYear(chonNamOfThang);
            double tongBanGhiNam = getTongBanGhiNam(nam);
            maxPageNam = (int) Math.ceil(tongBanGhiNam / pageSize);
            lb_trangNam.setText(page + " / " + maxPageNam);
        }
    }

    private void doanhThuNam() {
        long[] nam;
        nam = getYear(Integer.parseInt(cbo_chonNam.getSelectedItem().toString()));
        lb_tongDoanhThu
                .setText(String.valueOf(format.format(tkns.getTongDoanhThu(nam[0], nam[1]).get(0).getTongTien())));
    }

    private void doanhThuThang() {
        long[] thang = getMonth(Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString()),
                Integer.parseInt(cbo_thang.getSelectedItem().toString()));
        lb_tongDoanhThuThang
                .setText(String.valueOf(format.format(tkns.getTongDoanhThu(thang[0], thang[1]).get(0).getTongTien())));
    }

    private void doanhThuToday() {
        lb_tongDoanhThuToday
                .setText(String.valueOf(format.format(tkns.getTongDoanhThu(today[0], today[1]).get(0).getTongTien())));
    }

    private String chon() {
        String chon = cbo_sapXepNam.getSelectedItem().toString();
        switch (chon) {
            case "Doanh thu":
                return "tong_doanh_thu";
            case "Số lượng":
                return "tong_so_luong";
            default:
                return null;
        }
    }

    private String chonThang() {
        String chon = cbo_sapXepThang.getSelectedItem().toString();
        switch (chon) {
            case "Doanh thu":
                return "tong_doanh_thu";
            case "Số lượng":
                return "tong_so_luong";
            default:
                return null;
        }
    }

    private String chonNgay() {
        String chon = cbo_sapXepNgay.getSelectedItem().toString();
        switch (chon) {
            case "Doanh thu":
                return "tong_doanh_thu";
            case "Số lượng":
                return "tong_so_luong";
            default:
                return null;
        }
    }

    private void loadNam() {
        cbo_chonNam.removeAllItems();
        cbo_NamOfThang.removeAllItems();
        List<ThongKeResponse> nam = tkns.getNam();
        for (ThongKeResponse tk : nam) {
            cbo_chonNam.addItem((tk.getNam()));
            cbo_NamOfThang.addItem((tk.getNam()));
        }
    }

    private void fillTable(List<ThongKeResponse> lists) {
        dtm = (DefaultTableModel) tbl_doanhThuNam.getModel();
        dtm.setRowCount(0);
        for (ThongKeResponse tk : lists) {
            dtm.addRow(new Object[]{
                tk.getTenSPCT(), tk.getSoLuong(), format.format(tk.getTongTien())
            });
        }
    }

    private void fillTableThang(List<ThongKeResponse> lists) {
        dtm = (DefaultTableModel) tbl_doangThuThang.getModel();
        dtm.setRowCount(0);
        for (ThongKeResponse tk : lists) {
            dtm.addRow(new Object[]{
                tk.getTenSPCT(), tk.getSoLuong(), format.format(tk.getTongTien())
            });
        }
    }

    private void fillTableToday(List<ThongKeResponse> lists) {
        dtm = (DefaultTableModel) tbl_doanhThuToday.getModel();
        dtm.setRowCount(0);
        for (ThongKeResponse tk : lists) {
            dtm.addRow(new Object[]{
                tk.getTenSPCT(), tk.getSoLuong(), format.format(tk.getTongTien())
            });
        }
    }

    /**
     * This method is called from within the constructor to initialize the form. WARNING: Do NOT modify this code. The content of this method is always regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        tabbedPanel = new duan1.view.layout.swing.tabbed.MaterialTabbed();
        panel_Nam = new duan1.view.layout.swing.shadow.PanelShadow();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lb_tongDoanhThu = new javax.swing.JLabel();
        scrollPaneWin111 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_doanhThuNam = new duan1.view.layout.swing.table.Table();
        btn_luiTrangNam = new duan1.view.layout.swing.button.MyButton();
        btn_tienTrangNam = new duan1.view.layout.swing.button.MyButton();
        lb_trangNam = new javax.swing.JLabel();
        lineChart1 = new duan1.view.layout.swing.chart.LineChart();
        jPanel3 = new javax.swing.JPanel();
        txt_TKNam = new duan1.view.layout.swing.text.TextTimKiem();
        btn_chiTiet = new duan1.view.layout.swing.button.MyButton();
        cbo_chonNam = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        jLabel1 = new javax.swing.JLabel();
        cbo_sapXepNam = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        panel_Thang = new duan1.view.layout.swing.shadow.PanelShadow();
        jPanel7 = new javax.swing.JPanel();
        lb_soTrangThang = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lb_tongDoanhThuThang = new javax.swing.JLabel();
        scrollPaneWin114 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_doangThuThang = new duan1.view.layout.swing.table.Table();
        btn_tienTrangThang = new duan1.view.layout.swing.button.MyButton();
        btn_luiTrangThang = new duan1.view.layout.swing.button.MyButton();
        chart1 = new duan1.view.layout.swing.chart.Chart();
        jPanel8 = new javax.swing.JPanel();
        txt_TKThang = new duan1.view.layout.swing.text.TextTimKiem();
        cbo_NamOfThang = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        cbo_thang = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        cbo_sapXepThang = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();
        panelShadow1 = new duan1.view.layout.swing.shadow.PanelShadow();
        jPanel9 = new javax.swing.JPanel();
        lb_soTrangToday = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lb_tongDoanhThuToday = new javax.swing.JLabel();
        scrollPaneWin115 = new duan1.view.layout.swing.scrollBar.ScrollPaneWin11();
        tbl_doanhThuToday = new duan1.view.layout.swing.table.Table();
        btn_tienTrangToday = new duan1.view.layout.swing.button.MyButton();
        btn_luiTrangToday = new duan1.view.layout.swing.button.MyButton();
        txt_TKToday = new duan1.view.layout.swing.text.TextTimKiem();
        lb_today = new javax.swing.JLabel();
        cbo_sapXepNgay = new duan1.view.layout.swing.combobox.ComboBoxSuggestion();

        panel_Nam.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Bảng thống kê theo năm"));
        jPanel1.setMinimumSize(new java.awt.Dimension(930, 486));

        jLabel2.setText("Tổng Doanh Thu: ");

        lb_tongDoanhThu.setFont(new java.awt.Font("Helvetica Neue", 1, 16)); // NOI18N

        tbl_doanhThuNam.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Tên sản phẩm", "Số lượng", "Tổng"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneWin111.setViewportView(tbl_doanhThuNam);

        btn_luiTrangNam.setForeground(new java.awt.Color(0, 0, 0));
        btn_luiTrangNam.setText("<");
        btn_luiTrangNam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_luiTrangNamActionPerformed(evt);
            }
        });

        btn_tienTrangNam.setForeground(new java.awt.Color(0, 0, 0));
        btn_tienTrangNam.setText(">");
        btn_tienTrangNam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tienTrangNamActionPerformed(evt);
            }
        });

        lb_trangNam.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lb_trangNam.setText("Trang");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lb_tongDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 443, Short.MAX_VALUE)
                .addComponent(btn_luiTrangNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44)
                .addComponent(lb_trangNam)
                .addGap(48, 48, 48)
                .addComponent(btn_tienTrangNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(scrollPaneWin111, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lineChart1, javax.swing.GroupLayout.DEFAULT_SIZE, 1066, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrollPaneWin111, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lb_trangNam)
                        .addComponent(btn_luiTrangNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_tienTrangNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2)
                    .addComponent(lb_tongDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lineChart1, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        panel_Nam.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 1100, 510));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        txt_TKNam.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txt_TKNamCaretUpdate(evt);
            }
        });

        btn_chiTiet.setForeground(new java.awt.Color(0, 0, 0));
        btn_chiTiet.setText("Chi tiết");
        btn_chiTiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_chiTietActionPerformed(evt);
            }
        });

        cbo_chonNam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_chonNamActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 0, 15)); // NOI18N
        jLabel1.setText("Năm");

        cbo_sapXepNam.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Doanh thu", "Số lượng" }));
        cbo_sapXepNam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_sapXepNamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(txt_TKNam, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(cbo_sapXepNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 306, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(cbo_chonNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(btn_chiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(7, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_TKNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_chiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_chonNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(cbo_sapXepNam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        panel_Nam.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 1100, 80));

        tabbedPanel.addTab("Doanh thu năm", panel_Nam);

        panel_Thang.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder("Bảng thống kê theo tháng"));
        jPanel7.setMinimumSize(new java.awt.Dimension(930, 486));

        lb_soTrangThang.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lb_soTrangThang.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_soTrangThang.setText("trang");

        jLabel5.setText("Tổng Doanh Thu: ");

        lb_tongDoanhThuThang.setFont(new java.awt.Font("Helvetica Neue", 1, 16)); // NOI18N

        tbl_doangThuThang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Tên sản phẩm", "Số lượng", "Tổng"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneWin114.setViewportView(tbl_doangThuThang);

        btn_tienTrangThang.setForeground(new java.awt.Color(0, 0, 0));
        btn_tienTrangThang.setText(">");
        btn_tienTrangThang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tienTrangThangActionPerformed(evt);
            }
        });

        btn_luiTrangThang.setForeground(new java.awt.Color(0, 0, 0));
        btn_luiTrangThang.setText("<");
        btn_luiTrangThang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_luiTrangThangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lb_tongDoanhThuThang, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_luiTrangThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(lb_soTrangThang)
                .addGap(44, 44, 44)
                .addComponent(btn_tienTrangThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(chart1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(scrollPaneWin114, javax.swing.GroupLayout.DEFAULT_SIZE, 1070, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrollPaneWin114, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5)
                        .addComponent(lb_tongDoanhThuThang, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lb_soTrangThang)
                        .addComponent(btn_tienTrangThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_luiTrangThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(chart1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        panel_Thang.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 1100, 510));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        txt_TKThang.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txt_TKThangCaretUpdate(evt);
            }
        });

        cbo_NamOfThang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_NamOfThangActionPerformed(evt);
            }
        });

        cbo_thang.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12" }));
        cbo_thang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_thangActionPerformed(evt);
            }
        });

        cbo_sapXepThang.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Doanh thu", "Số lượng" }));
        cbo_sapXepThang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_sapXepThangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(txt_TKThang, javax.swing.GroupLayout.PREFERRED_SIZE, 221, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(cbo_sapXepThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(273, 273, 273)
                .addComponent(cbo_NamOfThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(cbo_thang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap(7, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_TKThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_NamOfThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_thang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbo_sapXepThang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        panel_Thang.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 1100, 80));

        tabbedPanel.addTab("Doanh thu tháng", panel_Thang);

        panelShadow1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setBorder(javax.swing.BorderFactory.createTitledBorder("Bảng thống kê hôm nay"));
        jPanel9.setMinimumSize(new java.awt.Dimension(930, 486));

        lb_soTrangToday.setFont(new java.awt.Font("Helvetica Neue", 1, 14)); // NOI18N
        lb_soTrangToday.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lb_soTrangToday.setText("trang");

        jLabel6.setText("Tổng Doanh Thu: ");

        lb_tongDoanhThuToday.setFont(new java.awt.Font("Helvetica Neue", 1, 16)); // NOI18N

        tbl_doanhThuToday.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Tên sản phẩm", "Số lượng", "Tổng"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPaneWin115.setViewportView(tbl_doanhThuToday);

        btn_tienTrangToday.setForeground(new java.awt.Color(0, 0, 0));
        btn_tienTrangToday.setText(">");
        btn_tienTrangToday.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tienTrangTodayActionPerformed(evt);
            }
        });

        btn_luiTrangToday.setForeground(new java.awt.Color(0, 0, 0));
        btn_luiTrangToday.setText("<");
        btn_luiTrangToday.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_luiTrangTodayActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(scrollPaneWin115, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10))
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lb_tongDoanhThuToday, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 463, Short.MAX_VALUE)
                .addComponent(btn_luiTrangToday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(lb_soTrangToday)
                .addGap(44, 44, 44)
                .addComponent(btn_tienTrangToday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrollPaneWin115, javax.swing.GroupLayout.PREFERRED_SIZE, 385, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel6)
                        .addComponent(lb_tongDoanhThuToday, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lb_soTrangToday)
                        .addComponent(btn_tienTrangToday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_luiTrangToday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(26, 26, 26))
        );

        panelShadow1.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 1100, 510));

        txt_TKToday.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txt_TKTodayCaretUpdate(evt);
            }
        });
        panelShadow1.add(txt_TKToday, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 30, 221, -1));

        lb_today.setFont(new java.awt.Font("Helvetica Neue", 1, 18)); // NOI18N
        panelShadow1.add(lb_today, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 40, 240, 40));

        cbo_sapXepNgay.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Doanh thu", "Số lượng" }));
        cbo_sapXepNgay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbo_sapXepNgayActionPerformed(evt);
            }
        });
        panelShadow1.add(cbo_sapXepNgay, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 40, -1, -1));

        tabbedPanel.addTab("Hôm nay", panelShadow1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabbedPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1166, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tabbedPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 678, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cbo_sapXepNgayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_sapXepNgayActionPerformed
        // TODO add your handling code here:
        page = 1;
        maxPage = (int) Math.ceil(getTongBanGhiNgay(today) / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_soTrangToday.setText(page + " / " + maxPage);
        } else {
            lb_soTrangToday.setText(page + " / " + maxPage);
            fillTableToday(tkns.getAll(today[0], today[1], txt_TKToday.getText(), chonNgay(), page, pageSize));
        }

    }//GEN-LAST:event_cbo_sapXepNgayActionPerformed

    private void txt_TKTodayCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txt_TKTodayCaretUpdate
        // TODO add your handling code here:
        page = 1;
        maxPage = (int) Math.ceil(getTongBanGhiNgay(today) / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
        }
        lb_soTrangToday.setText(page + " / " + maxPage);
        fillTableToday(tkns.getAll(today[0], today[1], txt_TKToday.getText(), chonNgay(), page, pageSize));

    }//GEN-LAST:event_txt_TKTodayCaretUpdate

    private void btn_luiTrangTodayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_luiTrangTodayActionPerformed
        // TODO add your handling code here:
        double tongBanGhi = getTongBanGhiNgay(today);
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_soTrangToday.setText(page + " / " + maxPage);
        } else {
            if (page <= 1) {
                page = maxPage;
                lb_soTrangToday.setText(page + " / " + maxPage);
                fillTableToday(tkns.getAll(today[0], today[1], txt_TKToday.getText(), chonNgay(), page, pageSize));
            } else {
                page--;
                lb_soTrangToday.setText(page + " / " + maxPage);
                fillTableToday(tkns.getAll(today[0], today[1], txt_TKToday.getText(), chonNgay(), page, pageSize));
            }
        }
    }//GEN-LAST:event_btn_luiTrangTodayActionPerformed

    private void btn_tienTrangTodayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tienTrangTodayActionPerformed
        // TODO add your handling code here:
        double tongBanGhi = getTongBanGhiNgay(today);
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_soTrangToday.setText(page + " / " + maxPage);
        } else {
            if (page >= maxPage) {
                page = 1;
                lb_soTrangToday.setText(page + " / " + maxPage);
                fillTableToday(tkns.getAll(today[0], today[1], txt_TKToday.getText(), chonNgay(), page, pageSize));
            } else {
                page++;
                lb_soTrangToday.setText(page + " / " + maxPage);
                fillTableToday(tkns.getAll(today[0], today[1], txt_TKToday.getText(), chonNgay(), page, pageSize));
            }
        }
    }//GEN-LAST:event_btn_tienTrangTodayActionPerformed

    private void cbo_sapXepThangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_sapXepThangActionPerformed
        // TODO add your handling code here:
        page = 1;
        int chonNam = Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString());
        int chonThang = Integer.parseInt(cbo_thang.getSelectedItem().toString());
        long[] thang = getMonth(chonNam, chonThang);
        double tongBanGhiThang = getTongBanGhiThang(thang);
        maxPage = (int) Math.ceil(tongBanGhiThang / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_soTrangThang.setText(page + " / " + maxPage);
        } else {
            fillTableThang(tkns.getAll(thang[0], thang[1], txt_TKThang.getText(), chonThang(), page, pageSize));
            lb_soTrangThang.setText(page + " / " + maxPage);
        }

    }//GEN-LAST:event_cbo_sapXepThangActionPerformed

    private void cbo_thangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_thangActionPerformed
        // TODO add your handling code here:
        this.page = 1;
        long[] thang = getMonth(Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString()),
                Integer.parseInt(cbo_thang.getSelectedItem().toString()));
        double tongBanGhiThang = getTongBanGhiThang(thang);
        maxPage = (int) Math.ceil(tongBanGhiThang / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_soTrangThang.setText(page + " / " + maxPage);
        } else {
            lb_soTrangThang.setText(page + " / " + maxPage);
        }

        try {
            fillTableThang(tkns.getAll(thang[0], thang[1], txt_TKThang.getText(), chonThang(), page, pageSize));
            chart1.clear();

            for (int i = 1; i <= getDayofMonth(); i++) {
                long[] ngay = getDay(Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString()),
                        Integer.parseInt(cbo_thang.getSelectedItem().toString()), i);
                List<ThongKeResponse> danhSachDoanhThu = tkns.getTongDoanhThu(ngay[0], ngay[1]);
                double tongTien = 0.0;
                if (danhSachDoanhThu != null && !danhSachDoanhThu.isEmpty()) {
                    ThongKeResponse doanhThu = danhSachDoanhThu.get(0); // Lấy bản ghi đầu tiên
                    if (doanhThu != null) {
                        tongTien = doanhThu.getTongTien() != null ? doanhThu.getTongTien() : 0.0;
                    }
                }

                ModelChart data = new ModelChart(String.valueOf(i), new double[]{tongTien});
                chart1.addData(data);
                doanhThuThang();
            }
            chart1.start();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_cbo_thangActionPerformed

    private void cbo_NamOfThangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_NamOfThangActionPerformed
        // TODO add your handling code here:
        this.page = 1;
        long[] thang = getMonth(Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString()),
                Integer.parseInt(cbo_thang.getSelectedItem().toString()));
        double tongBanGhiThang = getTongBanGhiThang(thang);
        maxPage = (int) Math.ceil(tongBanGhiThang / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_soTrangThang.setText(page + " / " + maxPage);
        } else {
            lb_soTrangThang.setText(page + " / " + maxPage);
        }
        try {
            fillTableThang(tkns.getAll(thang[0], thang[1], txt_TKThang.getText(), chonThang(), page, pageSize));
            chart1.clear();

            for (int i = 1; i <= getDayofMonth(); i++) {
                long[] ngay = getDay(Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString()),
                        Integer.parseInt(cbo_thang.getSelectedItem().toString()), i);
                List<ThongKeResponse> danhSachDoanhThu = tkns.getTongDoanhThu(ngay[0], ngay[1]);
                double tongTien = 0.0;
                if (danhSachDoanhThu != null && !danhSachDoanhThu.isEmpty()) {
                    ThongKeResponse doanhThu = danhSachDoanhThu.get(0);
                    if (doanhThu != null) {
                        tongTien = doanhThu.getTongTien() != null ? doanhThu.getTongTien() : 0.0;
                    }
                }

                ModelChart data = new ModelChart(String.valueOf(i), new double[]{tongTien});
                chart1.addData(data);
                doanhThuThang();
            }
            chart1.start();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_cbo_NamOfThangActionPerformed

    private void txt_TKThangCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txt_TKThangCaretUpdate
        // TODO add your handling code here:
        page = 1;
        long[] thang = getMonth(Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString()),
                Integer.parseInt(cbo_thang.getSelectedItem().toString()));
        double tongBanGhiThang = getTongBanGhiThang(thang);
        maxPage = (int) Math.ceil(tongBanGhiThang / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
        }

        lb_soTrangThang.setText(page + " / " + maxPage);
        fillTableThang(tkns.getAll(thang[0], thang[1], txt_TKThang.getText(), chonThang(), page, pageSize));


    }//GEN-LAST:event_txt_TKThangCaretUpdate

    private void btn_luiTrangThangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_luiTrangThangActionPerformed
        // TODO add your handling code here:
        int chonNam = Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString());
        int chonThang = Integer.parseInt(cbo_thang.getSelectedItem().toString());

        long[] thang = getMonth(chonNam, chonThang);
        double tongBanGhi = getTongBanGhiThang(thang);
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_soTrangThang.setText(page + " / " + maxPage);
        } else {
            if (page <= 1) {
                page = maxPage;
                lb_soTrangThang.setText(page + " / " + maxPage);
                fillTableThang(tkns.getAll(thang[0], thang[1], txt_TKThang.getText(), chonThang(), page, pageSize));
            } else {
                page--;
                lb_soTrangThang.setText(page + " / " + maxPage);
                fillTableThang(tkns.getAll(thang[0], thang[1], txt_TKThang.getText(), chonThang(), page, pageSize));
            }
        }
    }//GEN-LAST:event_btn_luiTrangThangActionPerformed

    private void btn_tienTrangThangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tienTrangThangActionPerformed
        // TODO add your handling code here:
        int chonNam = Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString());
        int chonThang = Integer.parseInt(cbo_thang.getSelectedItem().toString());

        long[] thang = getMonth(chonNam, chonThang);
        double tongBanGhi = getTongBanGhiThang(thang);
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_soTrangThang.setText(page + " / " + maxPage);
        } else {
            if (page >= maxPage) {
                page = 1;
                lb_soTrangThang.setText(page + " / " + maxPage);
                fillTableThang(tkns.getAll(thang[0], thang[1], txt_TKThang.getText(), chonThang(), page, pageSize));
            } else {
                page++;
                lb_soTrangThang.setText(page + " / " + maxPage);
                fillTableThang(tkns.getAll(thang[0], thang[1], txt_TKThang.getText(), chonThang(), page, pageSize));
            }
        }
    }//GEN-LAST:event_btn_tienTrangThangActionPerformed

    private void cbo_sapXepNamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_sapXepNamActionPerformed
        // TODO add your handling code here:
        page = 1;
        long[] nam;
        nam = getYear(Integer.parseInt(cbo_chonNam.getSelectedItem().toString()));
        double tongBanGhiNam = getTongBanGhiNam(nam);
        maxPage = (int) Math.ceil(tongBanGhiNam / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_trangNam.setText(page + " / " + maxPage);
        } else {
            lb_trangNam.setText(page + " / " + maxPage);
            fillTable(tkns.getAll(nam[0], nam[1], txt_TKNam.getText(), chon(), page, pageSize));
        }
    }//GEN-LAST:event_cbo_sapXepNamActionPerformed

    private void cbo_chonNamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbo_chonNamActionPerformed
        // TODO add your handling code here:
        page = 1;
        long[] nam;
        nam = getYear(Integer.parseInt(cbo_chonNam.getSelectedItem().toString()));
        double tongBanGhi = getTongBanGhiNam(nam);
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_trangNam.setText(this.page + " / " + maxPage);
        } else {
            lb_trangNam.setText(this.page + " / " + maxPage);
        }
        try {
            fillTable(tkns.getAll(nam[0], nam[1], txt_TKNam.getText(), chon(), page, pageSize));

            lineChart1.clear();

            for (int i = 1; i <= 12; i++) {
                long[] thang = getMonth(Integer.parseInt(cbo_chonNam.getSelectedItem().toString()), i);
                List<ThongKeResponse> danhSachDoanhThu = tkns.getTongDoanhThu(thang[0], thang[1]);
                double tongTien = 0.0;
                if (danhSachDoanhThu != null && !danhSachDoanhThu.isEmpty()) {
                    ThongKeResponse doanhThu = danhSachDoanhThu.get(0);
                    if (doanhThu != null) {
                        tongTien = doanhThu.getTongTien() != null ? doanhThu.getTongTien() : 0.0;
                    }
                }
                ModelChart data = new ModelChart("Tháng " + i, new double[]{tongTien});
                lineChart1.addData(data);
            }
            doanhThuNam();
            lineChart1.start();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Lỗi: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_cbo_chonNamActionPerformed

    private void btn_chiTietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_chiTietActionPerformed
        // TODO add your handling code here:
        page = 1;
        cbo_NamOfThang.setSelectedItem(cbo_chonNam.getSelectedItem());
        tabbedPanel.setSelectedComponent(panel_Thang);
        long[] thang = getMonth(Integer.parseInt(cbo_NamOfThang.getSelectedItem().toString()),
                Integer.parseInt(cbo_thang.getSelectedItem().toString()));
        double tongBanGhiThang = getTongBanGhiThang(thang);
        maxPage = (int) Math.ceil(tongBanGhiThang / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_soTrangThang.setText(page + " / " + maxPage);
        } else {
            lb_soTrangThang.setText(page + " / " + maxPage);
            fillTableThang(tkns.getAll(thang[0], thang[1], txt_TKThang.getText(), chonThang(), page, pageSize));
        }
    }//GEN-LAST:event_btn_chiTietActionPerformed

    private void txt_TKNamCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txt_TKNamCaretUpdate
        // TODO add your handling code here:
        page = 1;
        long[] nam = getYear(Integer.parseInt(cbo_chonNam.getSelectedItem().toString()));
        double tongBanGhi = getTongBanGhiNam(nam);
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
        }

        lb_trangNam.setText(page + " / " + maxPage);
        fillTable(tkns.getAll(nam[0], nam[1], txt_TKNam.getText(), chon(), page, pageSize));
    }//GEN-LAST:event_txt_TKNamCaretUpdate

    private void btn_tienTrangNamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tienTrangNamActionPerformed
        // TODO add your handling code here:
        int chonNam = Integer.parseInt(cbo_chonNam.getSelectedItem().toString());
        long[] nam = getYear(chonNam);
        double tongBanGhi = getTongBanGhiNam(nam);
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_trangNam.setText((page + " / " + maxPage));
        } else {
            if (page >= maxPage) {
                page = 1;
                lb_trangNam.setText((page + " / " + maxPage));
                fillTable(tkns.getAll(nam[0], nam[1], txt_TKNam.getText(), chon(), page, pageSize));
            } else {
                page++;
                lb_trangNam.setText((page + " / " + maxPage));
                fillTable(tkns.getAll(nam[0], nam[1], txt_TKNam.getText(), chon(), page, pageSize));
            }
        }


    }//GEN-LAST:event_btn_tienTrangNamActionPerformed

    private void btn_luiTrangNamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_luiTrangNamActionPerformed
        // TODO add your handling code here:
        int chonNam = Integer.parseInt(cbo_chonNam.getSelectedItem().toString());
        long[] nam = getYear(chonNam);
        double tongBanGhi = getTongBanGhiNam(nam);
        maxPage = (int) Math.ceil(tongBanGhi / pageSize);
        if (maxPage <= 0) {
            maxPage = 1;
            lb_trangNam.setText((page + " / " + maxPage));

        } else {
            if (page <= 1) {
                page = maxPage;
                lb_trangNam.setText((page + " / " + maxPage));
                fillTable(tkns.getAll(nam[0], nam[1], txt_TKNam.getText(), chon(), page, pageSize));
            } else {
                page--;
                lb_trangNam.setText((page + " / " + maxPage));
                fillTable(tkns.getAll(nam[0], nam[1], txt_TKNam.getText(), chon(), page, pageSize));
            }
        }
    }//GEN-LAST:event_btn_luiTrangNamActionPerformed

  


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private duan1.view.layout.swing.button.MyButton btn_chiTiet;
    private duan1.view.layout.swing.button.MyButton btn_luiTrangNam;
    private duan1.view.layout.swing.button.MyButton btn_luiTrangThang;
    private duan1.view.layout.swing.button.MyButton btn_luiTrangToday;
    private duan1.view.layout.swing.button.MyButton btn_tienTrangNam;
    private duan1.view.layout.swing.button.MyButton btn_tienTrangThang;
    private duan1.view.layout.swing.button.MyButton btn_tienTrangToday;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_NamOfThang;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_chonNam;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_sapXepNam;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_sapXepNgay;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_sapXepThang;
    private duan1.view.layout.swing.combobox.ComboBoxSuggestion cbo_thang;
    private duan1.view.layout.swing.chart.Chart chart1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lb_soTrangThang;
    private javax.swing.JLabel lb_soTrangToday;
    private javax.swing.JLabel lb_today;
    private javax.swing.JLabel lb_tongDoanhThu;
    private javax.swing.JLabel lb_tongDoanhThuThang;
    private javax.swing.JLabel lb_tongDoanhThuToday;
    private javax.swing.JLabel lb_trangNam;
    private duan1.view.layout.swing.chart.LineChart lineChart1;
    private duan1.view.layout.swing.shadow.PanelShadow panelShadow1;
    private duan1.view.layout.swing.shadow.PanelShadow panel_Nam;
    private duan1.view.layout.swing.shadow.PanelShadow panel_Thang;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin111;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin114;
    private duan1.view.layout.swing.scrollBar.ScrollPaneWin11 scrollPaneWin115;
    private duan1.view.layout.swing.tabbed.MaterialTabbed tabbedPanel;
    private duan1.view.layout.swing.table.Table tbl_doangThuThang;
    private duan1.view.layout.swing.table.Table tbl_doanhThuNam;
    private duan1.view.layout.swing.table.Table tbl_doanhThuToday;
    private duan1.view.layout.swing.text.TextTimKiem txt_TKNam;
    private duan1.view.layout.swing.text.TextTimKiem txt_TKThang;
    private duan1.view.layout.swing.text.TextTimKiem txt_TKToday;
    // End of variables declaration//GEN-END:variables
}
