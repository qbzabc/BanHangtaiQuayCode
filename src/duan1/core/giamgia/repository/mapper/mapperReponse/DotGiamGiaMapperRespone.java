/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;
import java.sql.ResultSet;
import java.sql.SQLException;
import duan1.entity.HoaTiet;
import duan1.core.giamgia.repository.base.RowMapper;
import duan1.constant.StatusEntity;
import duan1.entity.DotGiamGia;
import java.util.List;
public class DotGiamGiaMapperRespone implements RowMapper<DotGiamGia>{

    @Override
    public DotGiamGia  mapRow(ResultSet res) {
        DotGiamGia list = new DotGiamGia();
        try {
            list.setId(res.getString("ID"));
            list.setMaDotGiamGia(res.getString("ma_dot_giam_gia"));
            list.setTenDotGiamGia(res.getString("ten_dot_giam_gia"));
            list.setNgayBatDau(res.getLong("ngay_bat_dau"));
            list.setNgayKetThuc(res.getLong("ngay_ket_thuc"));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
