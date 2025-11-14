/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.mapper.mapperEntity;

import duan1.constant.StatusEntity;
import duan1.entity.SanPhamChiTiet;
import duan1.core.sanpham.repository.base.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author vuongdactai
 */
public class SPCTMapper implements RowMapper<SanPhamChiTiet> {

    @Override
    public SanPhamChiTiet mapRow(ResultSet res) {
        SanPhamChiTiet listsSPCT = new SanPhamChiTiet();

        try {
            listsSPCT.setId(res.getString("id"));
            listsSPCT.setMaSPCT(res.getString("ma_san_pham_chi_tiet"));
            listsSPCT.setTenSanPham(res.getString("ten_san_pham"));
            int trangThai = res.getInt("trang_thai");
            if (trangThai == 0) {
                listsSPCT.setStatus(StatusEntity.ACTIVE);
            } else {
                listsSPCT.setStatus(StatusEntity.INACTIVE);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
        return listsSPCT;
    }

}
