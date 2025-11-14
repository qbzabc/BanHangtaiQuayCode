/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;

import duan1.core.giamgia.repository.base.RowMapper;
import duan1.entity.PhieuGiamGiaKhacHang;
import java.sql.ResultSet;

/**
 *
 * @author Admin
 */
public class PGGKHADDMapperRepone implements RowMapper<PhieuGiamGiaKhacHang> {

    @Override
    public PhieuGiamGiaKhacHang mapRow(ResultSet res) {
        PhieuGiamGiaKhacHang list = new PhieuGiamGiaKhacHang();
        try {

            list.setIdPhieuGiamGia(res.getString("id_phieu_giam_gia"));
            list.setIdKhachHang(res.getString("id_khach_hang"));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
