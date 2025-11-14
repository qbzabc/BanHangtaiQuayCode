/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.repository.mapper.mapperEntity;

import duan1.entity.HoaDonChiTiet;
import duan1.core.banhang.repository.base.RowMapper;
import duan1.utils.Helper;
import java.sql.ResultSet;

/**
 *
 * @author tuang
 */
public class HoaDonChiTietMapper implements RowMapper<HoaDonChiTiet> {

    @Override
    public HoaDonChiTiet mapRow(ResultSet res) {
        try {
            HoaDonChiTiet hoaDonChiTiet = HoaDonChiTiet.builder()
                    .maHoaDonChiTiet(res.getString("ma_hoa_don_chi_tiet"))
                    .idHoaDon(res.getString("id_hoa_don"))
                    .idSanPhamChiTiet(res.getString("id_san_pham_chi_tiet"))
                    .donGia(res.getDouble("don_gia"))
                    .soLuong(res.getInt("so_luong"))
                    .build();
            Helper.setPrimaryEntityDatabase(hoaDonChiTiet, res);
            return hoaDonChiTiet;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
