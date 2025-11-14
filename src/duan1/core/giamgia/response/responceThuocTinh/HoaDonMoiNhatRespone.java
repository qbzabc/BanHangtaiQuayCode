/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.response.responceThuocTinh;
import duan1.entity.base.PrimaryEntity;
import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class HoaDonMoiNhatRespone extends PrimaryEntity{
    private String maHD;
    private String maKH;
    private String tenKH;
    private Integer tien;
}
