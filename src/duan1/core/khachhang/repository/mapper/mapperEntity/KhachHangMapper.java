/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.khachhang.repository.mapper.mapperEntity;

import duan1.constant.StatusEntity;
import duan1.core.khachhang.repository.base.RowMapper;
import duan1.entity.KhachHang;
import java.sql.ResultSet;
/**
 *
 * @author hathi
 */
public class KhachHangMapper implements RowMapper<KhachHang>{

    @Override
    public KhachHang mapRow(ResultSet res) {
        KhachHang khachHang = new KhachHang();
        
        try{
            khachHang.setId(res.getString("ID"));
            khachHang.setMaKhachHang(res.getString("ma_khach_hang"));
            khachHang.setTenKhachHang(res.getString("ten_khach_hang"));
            khachHang.setSoDienThoai(res.getString("so_dien_thoai"));
            khachHang.setEmail(res.getString("email"));
            khachHang.setGioiTinh(res.getBoolean("gioi_tinh"));
            khachHang.setCreatedDate(res.getLong("created_date"));
          
            int trangThai = res.getInt("trang_thai");
            if (trangThai == 0) {
                khachHang.setStatus(StatusEntity.ACTIVE);
            } else {
                khachHang.setStatus(StatusEntity.INACTIVE);
            }

            return khachHang;
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    
    
}
