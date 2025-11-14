/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author vuongdactai
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SPCTResponse {

    private String id;
    private String maSPCT;
    private String tenSanPham;
    private Double donGia;
    private Float GiaNhap;
    private Integer soLuong;
    private String mauSac;
    private String kichThuoc;
    private String chatLieu;
    private String kieuDang;
    private String hoaTiet;

}
