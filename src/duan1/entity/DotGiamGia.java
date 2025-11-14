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
public class DotGiamGia extends PrimaryEntity {

    private String maDotGiamGia;
    private String tenDotGiamGia;
    private long ngayBatDau;
    private long ngayKetThuc;
    private String ngayBatDauFormatted;
    private String ngayKetThucFormatted;

}
