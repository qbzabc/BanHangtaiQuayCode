/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.hoadon.repository.mapper.mapperEntity;

import duan1.entity.HoaDonChiTiet;

import duan1.core.hoadon.repository.base.RowMapper;
import duan1.core.hoadon.response.HoaDonCTResponse;
import java.sql.ResultSet;

/**
 *
 * @author ADMIN
 */
public class HoaDonCTMapper implements RowMapper<HoaDonCTResponse>{

    @Override
    public HoaDonCTResponse mapRow(ResultSet res) {
        HoaDonCTResponse hoaDonCT = new HoaDonCTResponse();
        try {
            hoaDonCT.setMaHoaDonCT(res.getString("ma_hoa_don_chi_tiet"));
            hoaDonCT.setTenSanpham(res.getString("ten_san_pham"));
            hoaDonCT.setSoLuongMua(res.getInt("so_luong"));
            hoaDonCT.setGiaSanPham(res.getDouble("don_gia"));
            hoaDonCT.setGiaGiam(res.getDouble("phan_tram_giam_gia"));
            hoaDonCT.setDonGiaGiam(res.getFloat("don_gia_giam"));
            hoaDonCT.setThanhTien(res.getDouble("thanh_tien"));
            return hoaDonCT;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }  
}
