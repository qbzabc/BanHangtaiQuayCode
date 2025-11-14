/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.nhanvien.repository.mapper.mapperEntity;

import duan1.core.nhanvien.response.NhanVienResponse;
import duan1.entity.NhanVien;
import duan1.core.sanpham.repository.base.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author vuongdactai
 */
public class TKMapper implements RowMapper<NhanVienResponse> {

    @Override
    public NhanVienResponse mapRow(ResultSet res) {
        NhanVienResponse nvr = new NhanVienResponse();
        try {
            nvr.setTenDangNhap(res.getString("ten_dang_nhap"));
            nvr.setMatKhau(res.getString("mat_khau"));
            nvr.setMaNhanVien(res.getString("ma_nhan_vien"));

            return nvr;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
