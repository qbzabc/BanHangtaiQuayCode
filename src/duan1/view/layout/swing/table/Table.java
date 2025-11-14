/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.view.layout.swing.table;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import lombok.Getter;
import lombok.Setter;

/**
 *
 * @author tuang
 */
@Setter
@Getter
public class Table extends JTable {

    public Table() {
        setShowHorizontalLines(true);
        setRowHeight(30);
        setShowVerticalLines(false);
        setGridColor(new Color(230, 230, 230));
        getTableHeader().setReorderingAllowed(false);
        setBackground(Color.WHITE);
        setFont(new Font("sansserif", 1, 12));
        getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                TableHeader header = new TableHeader(value + "");

                return header;
            }
        });

        setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component com = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                com.setBackground(Color.WHITE);
                setBorder(noFocusBorder);
                if (isSelected) {
                    com.setForeground(new Color(3, 80, 255));
                    setBackground(new Color(230, 230, 230));
                } else {
                    com.setForeground(new Color(102, 102, 102));
                }
                return com;
            }

        });
    }

}
