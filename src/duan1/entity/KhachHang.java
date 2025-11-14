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
@Builder

public class KhachHang extends PrimaryEntity {

    private String maKhachHang;
    private String tenKhachHang;
    private String soDienThoai;
    private String email;
    private boolean gioiTinh;
}
