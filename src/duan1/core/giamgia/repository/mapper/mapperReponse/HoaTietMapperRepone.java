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
import duan1.entity.MauSac;
import java.util.List;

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
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
