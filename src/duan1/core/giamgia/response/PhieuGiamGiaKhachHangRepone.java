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
public class PhieuGiamGiaKhachHangRepone extends PrimaryEntity {
    private String maPGGKH;
    private String maKH;
    private String tenKH;
    private Float phanTramGiam;
    private Boolean trangThai;
}
