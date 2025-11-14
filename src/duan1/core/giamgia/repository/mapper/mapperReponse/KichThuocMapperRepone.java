/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;

import java.sql.ResultSet;
import java.sql.SQLException;
import duan1.entity.KichThuoc;
import duan1.core.giamgia.repository.base.RowMapper;
import duan1.constant.StatusEntity;
import duan1.entity.MauSac;
import java.util.List;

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
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
