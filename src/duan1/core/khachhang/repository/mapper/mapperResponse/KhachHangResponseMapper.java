/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.khachhang.repository.mapper.mapperResponse;

import duan1.constant.StatusEntity;
import duan1.core.khachhang.repository.base.RowMapper;
import duan1.core.khachhang.response.KhachHangResponse;
import java.sql.ResultSet;
/**
 *
 * @author hathi
 */
public class KhachHangResponseMapper implements RowMapper<KhachHangResponse>{

    @Override
    public KhachHangResponse mapRow(ResultSet res) {
        KhachHangResponse khachHang = new KhachHangResponse();
        
        try{
            khachHang.setMaKhachHang(res.getString("ma_khach_hang"));
            khachHang.setTenKhachHang(res.getString("ten_khach_hang"));
            khachHang.setSoDienThoai(res.getString("so_dien_thoai"));
            khachHang.setEmail(res.getString("email"));
            khachHang.setGioiTinh(res.getBoolean("gioi_tinh"));
            khachHang.setCreated_date(res.getLong("created_date"));
            
            int trangThai = res.getInt("trang_thai");
            if(trangThai == 0){
                khachHang.setTrangThai(StatusEntity.ACTIVE);
            }else{
                khachHang.setTrangThai(StatusEntity.INACTIVE);
            }
            return khachHang;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    
}
