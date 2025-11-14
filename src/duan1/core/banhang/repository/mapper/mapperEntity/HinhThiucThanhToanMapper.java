/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.repository.mapper.mapperEntity;

import duan1.entity.HinhThucThanhToan;
import duan1.core.banhang.repository.base.RowMapper;
import duan1.utils.Helper;
import java.sql.ResultSet;

/**
 *
 * @author tuang
 */
public class HinhThiucThanhToanMapper implements RowMapper<HinhThucThanhToan> {

    @Override
    public HinhThucThanhToan mapRow(ResultSet res) {
        try {
            HinhThucThanhToan hinhThucThanhToan = HinhThucThanhToan.builder()
                    .maHinhThucThanhToan(res.getString("ma_hinh_thuc_thanh_toan"))
                    .tenHinhThucThanhToan(res.getString("ten_hinh_thuc_thanh_toan"))
                    .build();
            hinhThucThanhToan.setId(res.getString("ID"));
            hinhThucThanhToan.setStatus(Helper.getStatus(res.getInt("trang_thai")));
            return hinhThucThanhToan;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
