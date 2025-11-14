/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.response;
import duan1.entity.base.PrimaryEntity;
import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AddSPRespone extends PrimaryEntity{
    private String maDotGiamGiaChiTiet;
     private String maDotGiamGia;
    private String tenDotGiamGia;
    private String tenSanPhamChiTiet;
    private String phanTramGiamGia;
}
