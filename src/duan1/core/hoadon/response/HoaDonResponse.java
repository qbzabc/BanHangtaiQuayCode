/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.hoadon.response;
import duan1.constant.StatusEntity;
import duan1.entity.base.PrimaryEntity;
import duan1.utils.Helper;
import java.text.DecimalFormat;
import lombok.*;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
/**
 *
 * @author ADMIN
 */
public class HoaDonResponse{
    private String maHoaDon;
    private String maNhanVien;
    private String tenKhachHang;
    private long ngayThanhToan;
    private String soDienThoai;
    private Double tongTien;
    private Integer phanTramGiam;
    private Double tongTienSauGiam;
    private boolean tinhTrang;
    
    public Object[] todataRow() {
        return new Object[]{maHoaDon, maNhanVien, tenKhachHang == null ? "Khách bán lẻ" : tenKhachHang , Helper.convertTimestampToDate(ngayThanhToan),soDienThoai, Helper.formatMoney(tongTien),phanTramGiam + "%",Helper.formatMoney(tongTienSauGiam) ,tinhTrang ? "Đã thanh toán" : "Chưa thanh toán"};
    } 
}
