/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.nhanvien.repository.mapper.mapperResponse;

import duan1.constant.Role;
import duan1.constant.StatusEntity;
import duan1.core.nhanvien.repository.base.RowMapper;
import duan1.core.nhanvien.response.NhanVienResponse;
import java.sql.ResultSet;

/**
 *
 * @author nguye
 */
public class NhanVienResponseMapper implements RowMapper<NhanVienResponse>{

    @Override
    public NhanVienResponse mapRow(ResultSet res) {
        NhanVienResponse nhanVien = new NhanVienResponse();
        try {
            nhanVien.setMaNhanVien(res.getString("ma_nhan_vien"));
            nhanVien.setTenNhanVien(res.getString("ten_nhan_vien"));
            nhanVien.setNgaySinh(res.getString("ngay_sinh"));
            nhanVien.setGioiTinh(res.getBoolean("gioi_tinh"));
            nhanVien.setDiaChi(res.getString("dia_chi"));
            nhanVien.setEmail(res.getString("email"));
            nhanVien.setSdt(res.getString("so_dien_thoai"));
            String tenChucVu = res.getString("ten_chuc_vu");
            if (tenChucVu.equals("ADMIN")) {
                nhanVien.setChucVu(Role.ADMIN);
            }
            else{
                nhanVien.setChucVu(Role.STAFF);
            }
            int trangThai  = res.getInt("trang_thai");
            if (trangThai == 0) {
                nhanVien.setTrangThai(StatusEntity.ACTIVE);
            } else {
                nhanVien.setTrangThai(StatusEntity.INACTIVE);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return nhanVien;
    }
}
