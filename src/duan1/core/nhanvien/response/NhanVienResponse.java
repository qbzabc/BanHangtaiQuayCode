/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.nhanvien.response;

import duan1.constant.Role;
import duan1.constant.StatusEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author nguye
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class NhanVienResponse {

    private String maNhanVien;
    private String tenNhanVien;
    private String ngaySinh;
    private boolean gioiTinh;
    private String diaChi;
    private String email;
    private String sdt;
    private Role chucVu;
    private String tenDangNhap;
    private String matKhau;
    private StatusEntity trangThai;

    public Object[] toRowData() {
        return new Object[]{
            this.maNhanVien, this.tenNhanVien, this.ngaySinh, this.gioiTinh ? "Nữ" : "Nam", this.diaChi, this.email, this.sdt,
            this.chucVu == Role.ADMIN ? "Quản Lý" : "Nhân Viên",
            this.trangThai == StatusEntity.ACTIVE ? "Hoạt động" : "Không hoạt động"
        };
    }
}
