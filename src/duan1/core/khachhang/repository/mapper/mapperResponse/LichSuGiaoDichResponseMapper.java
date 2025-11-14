/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.khachhang.repository.mapper.mapperResponse;

import duan1.core.khachhang.repository.base.RowMapper;
import duan1.core.khachhang.response.LichSuGiaoDichResponse;
import java.sql.ResultSet;

/**
 *
 * @author hathi
 */
public class LichSuGiaoDichResponseMapper implements RowMapper<LichSuGiaoDichResponse>{

    @Override
    public LichSuGiaoDichResponse mapRow(ResultSet res) {
    LichSuGiaoDichResponse ls = new LichSuGiaoDichResponse();
    
     try{
            ls.setMaKhachHang(res.getString("ma_khach_hang"));
            ls.setTenKhachHang(res.getString("ten_khach_hang"));
            ls.setTongTien(res.getDouble("tong_tien"));
            ls.setCreated_date(res.getLong("created_date"));
            return ls;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    
}
