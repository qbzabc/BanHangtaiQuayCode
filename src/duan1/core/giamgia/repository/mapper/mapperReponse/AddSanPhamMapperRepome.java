/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;
import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.base.RowMapper;
import duan1.core.giamgia.response.AddSPRespone;
import duan1.core.giamgia.response.DGGCTRespone;
import java.sql.ResultSet;

public class AddSanPhamMapperRepome implements RowMapper<AddSPRespone>{

    @Override
    public AddSPRespone mapRow(ResultSet res) {
    AddSPRespone list = new AddSPRespone();
        try {
            list.setMaDotGiamGiaChiTiet(res.getString("ma_dot_giam_gia_chi_tiet"));
            list.setMaDotGiamGia(res.getString("ma_dot_giam_gia"));
            list.setTenDotGiamGia(res.getString("ten_dot_giam_gia"));
            list.setTenSanPhamChiTiet(res.getString("ten_san_pham"));
            list.setPhanTramGiamGia(res.getString("phan_tram_giam_gia"));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
