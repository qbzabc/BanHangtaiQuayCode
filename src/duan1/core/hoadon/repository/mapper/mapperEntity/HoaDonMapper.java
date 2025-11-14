/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.hoadon.repository.mapper.mapperEntity;

import duan1.constant.StatusEntity;
import duan1.entity.HoaDon;
import duan1.core.hoadon.repository.base.RowMapper;
import duan1.core.hoadon.response.HoaDonResponse;
import duan1.utils.Helper;
import java.sql.ResultSet;

/**
 *
 * @author ADMIN
 */
public class HoaDonMapper implements RowMapper<HoaDonResponse>{
    @Override
    public HoaDonResponse mapRow(ResultSet res) {
        HoaDonResponse hoaDonReponse = new HoaDonResponse();
        try {
            hoaDonReponse.setMaHoaDon(res.getString("ma_hoa_don"));
            hoaDonReponse.setMaNhanVien(res.getString("ma_nhan_vien"));
            hoaDonReponse.setTenKhachHang(res.getString("ten_khach_hang"));
            hoaDonReponse.setNgayThanhToan(res.getLong("ngay_thanh_toan"));
            hoaDonReponse.setSoDienThoai(res.getString("so_dien_thoai"));
            hoaDonReponse.setTongTien(res.getDouble("tong_tien"));
            hoaDonReponse.setPhanTramGiam(res.getInt("phan_tram_giam"));
            hoaDonReponse.setTongTienSauGiam(res.getDouble("tong_tien_sau_giam"));
            hoaDonReponse.setTinhTrang(res.getBoolean("tinh_trang"));
            return hoaDonReponse;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    } 
}
