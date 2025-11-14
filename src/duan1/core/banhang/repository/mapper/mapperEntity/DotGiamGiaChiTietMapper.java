/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.repository.mapper.mapperEntity;

import duan1.core.banhang.repository.base.RowMapper;
import duan1.entity.DotGiamGiaChiTiet;
import duan1.utils.Helper;
import java.sql.ResultSet;

/**
 *
 * @author tuang
 */
public class DotGiamGiaChiTietMapper implements RowMapper<DotGiamGiaChiTiet> {

    @Override
    public DotGiamGiaChiTiet mapRow(ResultSet res) {
        try {
            DotGiamGiaChiTiet dggct = DotGiamGiaChiTiet.builder()
                    .idDotGiamGia(res.getString("id_dot_giam_gia"))
                    .idSanPhamChiTiet(res.getString("id_san_pham_chi_tiet"))
                    .phanTramGiam(res.getFloat("phan_tram_giam_gia"))
                    .build();
            Helper.setPrimaryEntityDatabase(dggct, res);
            return dggct;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
