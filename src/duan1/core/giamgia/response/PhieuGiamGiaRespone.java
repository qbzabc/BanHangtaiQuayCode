/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.response;

import duan1.entity.base.PrimaryEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PhieuGiamGiaRespone extends PrimaryEntity {
    private String maPhieuGiamGia;
    private String tenPhieuGiamGia;
    private Integer dieuKienKichHoat;
    private Integer dieuKienNhanPhieu;
    private Float phanTramGiam;
    private Long ngayBatDau;
    private Long ngayKetThuc;
    private String ngayBatDauFormatted;
    private String ngayKetThucFormatted;

}
