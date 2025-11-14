/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.thongke.repository.mapper;

import duan1.core.sanpham.repository.base.RowMapper;
import duan1.core.thongke.response.ThongKeResponse;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author vuongdactai
 */
public class ThongKeNamResponseMapper implements RowMapper<ThongKeResponse> {

    @Override
    public ThongKeResponse mapRow(ResultSet res) {
        ThongKeResponse list = new ThongKeResponse();
        try {
            list.setTenSPCT(res.getString("ten_san_pham"));
            list.setSoLuong(res.getInt("tong_so_luong"));
            list.setTongTien(res.getDouble("tong_doanh_thu"));

            return list;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
