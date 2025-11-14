/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.entity;

import duan1.entity.base.PrimaryEntity;
import lombok.*;
import java.math.BigInteger;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class HoaDonChiTiet extends PrimaryEntity {

    private String maHoaDonChiTiet;
    private String idHoaDon;
    private String idSanPhamChiTiet;
    private int soLuong;
    private double donGia;

}
