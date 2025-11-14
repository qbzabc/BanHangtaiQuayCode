/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.mapper.mapperReponse;

import duan1.constant.StatusEntity;
import java.sql.ResultSet;
import duan1.entity.KichThuoc;
import duan1.core.sanpham.repository.base.RowMapper;
import java.sql.SQLException;

/**
 *
 * @author Admin
 */
public class KichThuocMapperRepone implements RowMapper<KichThuoc> {

    @Override
    public KichThuoc mapRow(ResultSet res) {
        KichThuoc list = new KichThuoc();
        try {
            list.setId(res.getString("id"));
            list.setMaKichThuoc(res.getString("ma_kich_thuoc"));
            list.setTenKichThuoc(res.getString("ten_kich_thuoc"));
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
