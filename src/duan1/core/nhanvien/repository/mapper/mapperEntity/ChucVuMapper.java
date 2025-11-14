/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.nhanvien.repository.mapper.mapperEntity;

import duan1.entity.ChucVu;
import duan1.core.nhanvien.repository.base.RowMapper;
import duan1.utils.Helper;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author nguye
 */
public class ChucVuMapper implements RowMapper<ChucVu> {

    @Override
    public ChucVu mapRow(ResultSet res) {
        ChucVu chucVu = new ChucVu();

        try {
            chucVu.setId(res.getString("ID"));
            chucVu.setMaChucVu(res.getString("ma_chuc_vu"));
            chucVu.setTenChucVu(res.getString("ten_chuc_vu"));
            chucVu.setStatus(Helper.getStatus(res.getInt("trang_thai")));
            return chucVu;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
