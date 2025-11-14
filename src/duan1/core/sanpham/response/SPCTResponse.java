/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.response;

import duan1.entity.base.PrimaryEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author vuongdactai
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SPCTResponse extends PrimaryEntity {

    private String maSPCT;
    private String tenSanPham;
    private double donGia;
    private double GiaNhap;
    private Integer soLuong;
    private String mauSac;
    private String kichThuoc;
    private String chatLieu;
    private String kieuDang;
    private String hoaTiet;
    private Double tongBanGhi;
}
