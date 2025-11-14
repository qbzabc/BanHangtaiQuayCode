/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.repository.mapper.mapperResponse;

import duan1.entity.SanPhamChiTiet;
import duan1.core.banhang.repository.base.RowMapper;
import duan1.core.banhang.response.SPCTResponse;
import java.sql.*;
import java.sql.SQLException;

/**
 *
 * @author vuongdactai
 */
public class SPCTResponseMapper implements RowMapper<SPCTResponse> {

    @Override
    public SPCTResponse mapRow(ResultSet res) {
        SPCTResponse lists = new SPCTResponse();

        try {
            lists.setId(res.getString("ID"));
            lists.setMaSPCT(res.getString("ma_san_pham_chi_tiet"));
            lists.setTenSanPham(res.getString("ten_san_pham"));
            lists.setGiaNhap(res.getFloat("gia_nhap"));
            lists.setDonGia(res.getDouble("don_gia"));
            lists.setSoLuong(res.getInt("so_luong"));
            lists.setMauSac(res.getString("ten_mau_sac"));
            lists.setKichThuoc(res.getString("ten_kich_thuoc"));
            lists.setChatLieu(res.getString("ten_chat_lieu"));
            lists.setKieuDang(res.getString("ten_kieu_dang"));
            lists.setHoaTiet(res.getString("ten_hoa_tiet"));

            return lists;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
