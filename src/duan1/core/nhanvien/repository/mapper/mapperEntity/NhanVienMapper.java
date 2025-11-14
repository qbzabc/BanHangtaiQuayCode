/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.nhanvien.repository.mapper.mapperEntity;

import duan1.constant.Role;
import duan1.constant.StatusEntity;
import duan1.entity.NhanVien;
import duan1.core.nhanvien.repository.base.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author nguye
 */
public class NhanVienMapper implements RowMapper<NhanVien> {

    @Override
    public NhanVien mapRow(ResultSet res) {
        NhanVien nhanVien = new NhanVien();

        try {
            nhanVien.setId(res.getString("ID"));
            nhanVien.setMaNhanVien(res.getString("ma_nhan_vien"));
            nhanVien.setNgaySinh(res.getString("ngay_sinh"));
            nhanVien.setGioiTinh(res.getBoolean("gioi_tinh"));
            nhanVien.setDiaChi(res.getString("dia_chi"));
            nhanVien.setEmail(res.getString("email"));
            nhanVien.setSoDienThoai(res.getString("so_dien_thoai"));

            String tenChucVu = res.getString("ten_chuc_vu");
            if (tenChucVu.equals("ADMIN")) {
                nhanVien.setChucVu(Role.ADMIN);
            } else {
                nhanVien.setChucVu(Role.STAFF);
            }

            nhanVien.setTenDangNhap(res.getString("ten_dang_nhap"));
            nhanVien.setMatKhau(res.getString("mat_khau"));

            int trangThai = res.getInt("trang_thai");
            if (trangThai == 0) {
                nhanVien.setStatus(StatusEntity.ACTIVE);
            } else {
                nhanVien.setStatus(StatusEntity.INACTIVE);
            }

            return nhanVien;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
