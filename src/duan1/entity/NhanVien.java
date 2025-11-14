/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.entity;

import duan1.constant.Role;
import duan1.entity.base.PrimaryEntity;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class NhanVien extends PrimaryEntity {

    private String maNhanVien;
    private String tenNhanVien;
    private String ngaySinh;
    private Boolean gioiTinh;
    private String diaChi;
    private String email;
    private String soDienThoai;
    private String idChucVu;
    private String tenDangNhap;
    private String matKhau;
    private Role chucVu;

}
