/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;

import duan1.core.giamgia.repository.base.RowMapper;
import duan1.core.giamgia.response.PhieuGiamGiaKhachHangRepone;
import java.sql.ResultSet;

/**
 *
 * @author Admin
 */
public class PGGKHMapperRepone implements RowMapper<PhieuGiamGiaKhachHangRepone> {

    @Override
    public PhieuGiamGiaKhachHangRepone mapRow(ResultSet res) {
        PhieuGiamGiaKhachHangRepone list = new PhieuGiamGiaKhachHangRepone();
        try {
            list.setMaPGGKH(res.getString("ma_phieu_giam_gia_khach_hang"));
            list.setMaKH(res.getString("ma_khach_hang"));
            list.setTenKH(res.getString("ten_khach_hang"));
            list.setPhanTramGiam(res.getFloat("phan_tram_giam"));
            list.setTrangThai(res.getBoolean("da_ap_ma"));
            list.setCreatedDate(res.getLong("created_date"));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
