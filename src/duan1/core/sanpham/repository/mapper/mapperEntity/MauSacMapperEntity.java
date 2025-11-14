/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.mapper.mapperEntity;
import java.sql.ResultSet;
import duan1.entity.MauSac;
import duan1.core.sanpham.repository.base.RowMapper;
import duan1.constant.StatusEntity;
import java.sql.SQLException;
/**
 *
 * @author Admin
 */
public class MauSacMapperEntity implements RowMapper<MauSac>{
    @Override
    public MauSac mapRow(ResultSet res){
        MauSac list = new MauSac();
        try {
            list.setId(res.getString("ID"));
            list.setMaMauSac(res.getString("ma_mau_sac"));
            list.setTenMauSac(res.getString("ten_mau_sac"));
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
