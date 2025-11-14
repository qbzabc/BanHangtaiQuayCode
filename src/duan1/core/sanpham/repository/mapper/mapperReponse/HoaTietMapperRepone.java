/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.mapper.mapperReponse;

import duan1.constant.StatusEntity;
import java.sql.ResultSet;
import duan1.entity.HoaTiet;
import duan1.core.sanpham.repository.base.RowMapper;
import java.sql.SQLException;

/**
 *
 * @author Admin
 */
public class HoaTietMapperRepone implements RowMapper<HoaTiet> {
    
    @Override
    public HoaTiet mapRow(ResultSet res) {
        HoaTiet list = new HoaTiet();
        try {
            list.setId(res.getString("id"));
            list.setMaHoaTiet(res.getString("ma_hoa_tiet"));
            list.setTenHoaTiet(res.getString("ten_hoa_tiet"));
            int trangThai = res.getInt("trang_thai");
            if (trangThai == 0) {
                list.setStatus(StatusEntity.ACTIVE);
            } else {
                list.setStatus(StatusEntity.INACTIVE);
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
