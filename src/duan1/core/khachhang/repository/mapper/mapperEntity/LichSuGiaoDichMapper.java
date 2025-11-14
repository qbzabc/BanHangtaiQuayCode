/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.khachhang.repository.mapper.mapperEntity;

import duan1.entity.LichSuGiaoDich;
import duan1.core.khachhang.repository.base.RowMapper;
import java.sql.ResultSet;
/**
 *
 * @author hathi
 */
public class LichSuGiaoDichMapper implements RowMapper<LichSuGiaoDich>{

    @Override
    public LichSuGiaoDich mapRow(ResultSet res) {
        LichSuGiaoDich ls = new LichSuGiaoDich();
    try{
            ls.setMaKhachHang(res.getString("ma_khach_hang"));
            ls.setTenKhachHang(res.getString("ten_khach_hang"));
            ls.setTongTien(res.getDouble("tong_tien"));
            ls.setPhanTram(res.getFloat("phan_tram_giam"));
            ls.setTongTienSauGiam(res.getDouble("tong_tien_sau_giam"));
            ls.setCreatedDate(res.getLong("ngay_thanh_toan"));

            return ls;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    
    
}
