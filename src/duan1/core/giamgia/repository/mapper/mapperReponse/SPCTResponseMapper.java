/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;

import duan1.entity.SanPhamChiTiet;
import duan1.core.giamgia.repository.base.RowMapper;
import duan1.core.giamgia.response.SPCTResponseImpl;
import java.sql.*;
import java.sql.SQLException;

/**
 *
 * @author vuongdactai
 */
public class SPCTResponseMapper implements RowMapper<SPCTResponseImpl> {

    @Override
    public SPCTResponseImpl mapRow(ResultSet res) {
        SPCTResponseImpl lists = new SPCTResponseImpl();

        try {
            lists.setID(res.getString("ID"));
            lists.setMaSPCT(res.getString("ma_san_pham_chi_tiet"));
            lists.setTenSanPham(res.getString("ten_san_pham"));
            lists.setDonGia(res.getFloat("don_gia"));
            lists.setGiaNhap(res.getFloat("gia_nhap"));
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
