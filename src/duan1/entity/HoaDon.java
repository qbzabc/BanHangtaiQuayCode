/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.entity;

import duan1.entity.base.PrimaryEntity;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class HoaDon extends PrimaryEntity {

    private String maHoaDon;
    private String idNhanVien;
    private String idKhachHang;
    private String idPhieuGiamGia;
    private String idHinhThucThanhToan;
    private long ngayThanhToan;
    private int tongTien;
    private int tongTienSauGiam;
    private boolean tinhTrang;
    private String moTa;

}
