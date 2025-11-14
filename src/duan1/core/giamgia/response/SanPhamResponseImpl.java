/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.response;
import duan1.entity.base.PrimaryEntity;
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SanPhamResponseImpl extends PrimaryEntity{
   
    private String maSanPham;
    private String tenSanPham;
}
