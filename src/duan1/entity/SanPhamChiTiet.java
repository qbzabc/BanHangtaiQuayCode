/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.entity;

import duan1.entity.base.PrimaryEntity;
import lombok.*;

/**
 *
 * @author vuongdactai
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SanPhamChiTiet extends PrimaryEntity {

    private String maSPCT;
    private String IDSanPham;
    private String tenSanPham;
    private Integer soLuong;
    private double donGia;
    private double giaNhap;
    private String idMauSac;
    private String idKichThuoc;
    private String idChatLieu;
    private String idKieuDang;
    private String idHoaTiet;
}
