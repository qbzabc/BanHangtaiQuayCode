/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.repository.mapper.mapperEntity;

import duan1.entity.KhachHang;
import duan1.core.banhang.repository.base.RowMapper;
import duan1.utils.Helper;
import java.sql.ResultSet;
import lombok.Builder;

/**
 *
 * @author tuang
 */
public class KhachHangMapper implements RowMapper<KhachHang>{

    @Override
    public KhachHang mapRow(ResultSet res) {
        try {
            KhachHang khachHang = KhachHang.builder()
                    .maKhachHang(res.getString("ma_khach_hang"))
                    .tenKhachHang(res.getString("ten_khach_hang"))
                    .soDienThoai(res.getString("so_dien_thoai"))
                    .email(res.getString("email"))
                    .gioiTinh(res.getBoolean("gioi_tinh"))
                    .build();
            
            Helper.setPrimaryEntityDatabase(khachHang, res);
            return khachHang;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
