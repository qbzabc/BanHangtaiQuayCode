/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.mapper.mapperEntity;

import duan1.entity.SanPham;
import duan1.core.sanpham.repository.base.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author vuongdactai
 */
public class TongBanGhiSPMapper implements RowMapper<SanPham> {

    @Override
    public SanPham mapRow(ResultSet res) {
        SanPham list = new SanPham();

        try {
            list.setTongBanGhi(res.getDouble("tong_ban_ghi"));

            return list;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

    }

}
