/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;

import duan1.core.giamgia.repository.base.RowMapper;
import duan1.core.giamgia.response.PhieuGiamGiaRespone;
import java.sql.ResultSet;

/**
 *
 * @author Admin
 */
public class PhieuGiamGiaMapperRespone implements RowMapper<PhieuGiamGiaRespone>{

    @Override
    public PhieuGiamGiaRespone mapRow(ResultSet res) {
    PhieuGiamGiaRespone list = new PhieuGiamGiaRespone();
        try {
            list.setId(res.getString("ID"));
            list.setMaPhieuGiamGia(res.getString("ma_phieu_giam_gia"));
            list.setTenPhieuGiamGia(res.getString("ten_phieu_giam_gia"));
            list.setDieuKienKichHoat(res.getInt("dieu_kien_kich_hoat"));
            list.setDieuKienNhanPhieu(res.getInt("dieu_kien_nhan_phieu"));
            list.setPhanTramGiam(res.getFloat("phan_tram_giam"));
            list.setNgayBatDau(res.getLong("ngay_bat_dau"));
            list.setNgayKetThuc(res.getLong("ngay_ket_thuc"));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
