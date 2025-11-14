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
public class PhieuGiamGiaKhacHang extends PrimaryEntity{
    private String idPhieuGiamGia;
    private String idKhachHang;
}
