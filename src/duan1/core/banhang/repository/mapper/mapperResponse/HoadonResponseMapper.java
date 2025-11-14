/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.repository.mapper.mapperResponse;

import duan1.constant.TrangThaiThanhToan;
import duan1.core.banhang.repository.base.RowMapper;
import duan1.core.banhang.response.HoaDonResponse;
import duan1.utils.Helper;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author tuang
 */
public class HoadonResponseMapper implements RowMapper<HoaDonResponse> {

    @Override
    public HoaDonResponse mapRow(ResultSet res) {
        try {
            return HoaDonResponse.builder()
                    .id(res.getString("ID"))
                    .ma(res.getString("ma_hoa_don"))
                    .nhanVien(res.getString("nhanVien"))
                    .ngayTao(Helper.formatDate(res.getLong("ngay_thanh_toan")))
                    .tongSanPham(res.getInt("tongSanPham"))
                    .tinhTrang(res.getBoolean("tinh_trang") ? TrangThaiThanhToan.DA_THANH_TOAN : TrangThaiThanhToan.CHUA_THANH_TOAN)
                    .build();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
