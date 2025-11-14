/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.mapper.mapperEntity;

import duan1.constant.StatusEntity;
import duan1.entity.SanPham;
import duan1.core.sanpham.repository.base.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author vuongdactai
 */
public class SanPhamMapper implements RowMapper<SanPham> {
    
    @Override
    public SanPham mapRow(ResultSet res) {
        SanPham lists = new SanPham();
        
        try {
            lists.setId(res.getString("id"));
            lists.setMaSanPham(res.getString("ma_san_pham"));
            lists.setTenSanPham(res.getString("ten_san_pham"));
            int trangThai = res.getInt("trang_thai");
            if (trangThai == 0) {
                lists.setStatus(StatusEntity.ACTIVE);
            } else {
                lists.setStatus(StatusEntity.INACTIVE);
            }
            
            return lists;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
        
    }
}
