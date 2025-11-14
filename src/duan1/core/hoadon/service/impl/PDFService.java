package duan1.core.hoadon.service.impl;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import javax.swing.*;
import javax.swing.table.TableModel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class PDFService {

    public void exportToPDF(JTable tblHoaDon, JTable tblHoaDonCT) {
        int selectedRow = tblHoaDon.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn hóa đơn cần xuất!");
            return;
        }
        String maHD = tblHoaDon.getValueAt(selectedRow, 0).toString();
        String maNV = tblHoaDon.getValueAt(selectedRow, 1).toString();
        String tenKH = tblHoaDon.getValueAt(selectedRow, 2).toString();
        String ngayMua = tblHoaDon.getValueAt(selectedRow, 3).toString();
        String sdt = tblHoaDon.getValueAt(selectedRow, 4).toString();
        String tongTien = tblHoaDon.getValueAt(selectedRow, 5).toString();
        String giamGia = tblHoaDon.getValueAt(selectedRow, 6).toString();
        String tongTienGiam = tblHoaDon.getValueAt(selectedRow, 7).toString();
        String trangThai = tblHoaDon.getValueAt(selectedRow, 8).toString();

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu file PDF");
        fileChooser.setSelectedFile(new File("HoaDon_" + maHD + ".pdf"));
        int userSelection = fileChooser.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            try {
                Document document = new Document();
                PdfWriter.getInstance(document, new FileOutputStream(fileToSave));
                document.open();

                BaseFont baseFont = BaseFont.createFont("times.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                Font fontTitle = new Font(baseFont, 16, Font.BOLD);
                Font fontContent = new Font(baseFont, 12, Font.NORMAL);
                Font fontBold = new Font(baseFont, 12, Font.BOLD);

                Paragraph title = new Paragraph("HÓA ĐƠN BÁN HÀNG\n\n", fontTitle);
                title.setAlignment(Element.ALIGN_CENTER);
                document.add(title);

                document.add(new Paragraph("Mã hóa đơn: " + maHD, fontContent));
                document.add(new Paragraph("Mã nhân viên: " + maNV, fontContent));
                document.add(new Paragraph("Tên khách hàng: " + tenKH, fontContent));
                document.add(new Paragraph("Ngày mua: " + ngayMua, fontContent));
                document.add(new Paragraph("Số điện thoại: " + sdt, fontContent));
                document.add(new Paragraph("Giảm giá: " + giamGia, fontContent));
                document.add(new Paragraph("Trạng thái: " + trangThai + "\n\n", fontContent));

                PdfPTable table = new PdfPTable(6);
                table.setWidthPercentage(100);

                String[] headers = {"Mã HD Chi Tiết", "tên sản phẩm", "Số lượng", "Giá sản phẩm", "Giá giảm", "Thành tiền"};
                for (String header : headers) {
                    PdfPCell cell = new PdfPCell(new Phrase(header, fontContent));
                    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                    table.addCell(cell);
                }

                TableModel model = tblHoaDonCT.getModel();
                for (int i = 0; i < model.getRowCount(); i++) {
                    for (int j = 0; j < 6; j++) {
                        table.addCell(new Phrase(model.getValueAt(i, j).toString(), fontContent));
                    }
                }
                document.add(table);    
                Paragraph tongTienParagraph = new Paragraph("\nTổng tiền: " + tongTien, fontContent);
                tongTienParagraph.setAlignment(Element.ALIGN_RIGHT);
                document.add(tongTienParagraph);               
                Paragraph tongTienGiamParagraph = new Paragraph("\nTổng tiền sau giảm: " + tongTienGiam, fontBold);
                tongTienGiamParagraph.setAlignment(Element.ALIGN_RIGHT);
                document.add(tongTienGiamParagraph);
                document.close();
                JOptionPane.showMessageDialog(null, "Xuất hóa đơn thành công: " + fileToSave.getAbsolutePath());

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Lỗi khi xuất file PDF!");
            }
        }
    }
}
