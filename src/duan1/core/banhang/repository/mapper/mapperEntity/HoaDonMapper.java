/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.repository.mapper.mapperEntity;

import duan1.entity.HoaDon;
import duan1.core.banhang.repository.base.RowMapper;
import duan1.utils.Helper;
import java.sql.ResultSet;

/**
 *
 * @author tuang
 */
public class HoaDonMapper implements RowMapper<HoaDon>{

    @Override
    public HoaDon mapRow(ResultSet res) {
        try {
            HoaDon hoaDon = HoaDon.builder()
                            .maHoaDon(res.getString("ma_hoa_don"))
                            .idNhanVien(res.getString("id_nhan_vien"))
                            .idKhachHang(res.getString("id_khach_hang"))
                            .idPhieuGiamGia(res.getString("id_phieu_giam_gia_khach_hang"))
                            .idHinhThucThanhToan(res.getString("id_hinh_thuc_thanh_toan"))
                            .tinhTrang(res.getBoolean("tinh_trang"))
                            .moTa(res.getString("mo_ta"))
                            .ngayThanhToan(res.getLong("ngay_thanh_toan"))
                            .build();
            Helper.setPrimaryEntityDatabase(hoaDon, res);
            return hoaDon;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
