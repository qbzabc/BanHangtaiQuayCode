/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.hoadon.response;

import duan1.entity.base.PrimaryEntity;
import duan1.utils.Helper;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author ADMIN
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class HoaDonCTResponse{
    private String maHoaDonCT;
    private String tenSanpham;
    private int soLuongMua;
    private Double giaSanPham;
    private Double giaGiam;
    private Float donGiaGiam;
    private Double thanhTien;
    
    public Object[] todataRow(){
        return new Object[]{maHoaDonCT,tenSanpham,soLuongMua,Helper.formatMoney(giaSanPham) ,giaGiam + "%", Helper.formatMoney(donGiaGiam),Helper.formatMoney(thanhTien)};
    }
}
