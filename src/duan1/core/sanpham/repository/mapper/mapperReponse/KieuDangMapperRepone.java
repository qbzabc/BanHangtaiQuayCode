/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.mapper.mapperReponse;

import java.sql.ResultSet;
import java.sql.SQLException;
import duan1.entity.KieuDang;
import duan1.core.sanpham.repository.base.RowMapper;
import duan1.constant.StatusEntity;

/**
 *
 * @author Admin
 */
public class KieuDangMapperRepone implements RowMapper<KieuDang> {

    @Override
    public KieuDang mapRow(ResultSet res) {
        KieuDang list = new KieuDang();
        try {
            list.setId(res.getString("id"));
            list.setMaKieuDang(res.getString("ma_kieu_dang"));
            list.setTenKieuDang(res.getString("ten_kieu_dang"));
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
