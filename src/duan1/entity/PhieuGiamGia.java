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
public class PhieuGiamGia extends PrimaryEntity{
    private String maPhieuGiamGia;
    private String tenPhieuGiamGia;
    private float phanTramGiam;
    private long ngayBatDau;
    private long ngayKetThuc;
    private int dieuKienNhanPhieu;
    private int dieuKienKichHoat;
    
}
