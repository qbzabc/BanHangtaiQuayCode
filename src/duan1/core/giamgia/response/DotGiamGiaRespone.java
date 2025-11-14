/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.response;
import lombok.*;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DotGiamGiaRespone {   
    private String maDotGiamGia;
    private String tenDotGiamGia;
    private long ngayBatDau;
    private long ngayKetThuc;
    private String ngayBatDauFormatted; 
    private String ngayKetThucFormatted; 
}
