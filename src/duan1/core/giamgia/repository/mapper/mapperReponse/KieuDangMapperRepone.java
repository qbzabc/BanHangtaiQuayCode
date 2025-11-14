/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;
import java.sql.ResultSet;
import java.sql.SQLException;
import duan1.entity.KieuDang;
import duan1.core.giamgia.repository.base.RowMapper;
import duan1.constant.StatusEntity;
import duan1.entity.MauSac;
import java.util.List;
/**
 *
 * @author Admin
 */
public class KieuDangMapperRepone implements RowMapper<KieuDang>{
     @Override
    public KieuDang mapRow(ResultSet res){
        KieuDang list = new KieuDang();
        try {
                            list.setId(res.getString("id"));
            list.setMaKieuDang(res.getString("ma_kieu_dang"));
            list.setTenKieuDang(res.getString("ten_kieu_dang"));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
