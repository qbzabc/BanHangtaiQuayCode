/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;


import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.base.RowMapper;
import duan1.core.giamgia.response.DGGCTRespone;
import duan1.core.giamgia.response.DotGiamGiaRespone;
import java.sql.ResultSet;

/**
 *
 * @author Admin
 */
public class DGGCTMapperRespone implements RowMapper<DGGCTRespone>{

    @Override
    public DGGCTRespone mapRow(ResultSet res) {
    DGGCTRespone list = new DGGCTRespone();
        try {
            list.setMaDotGiamGia(res.getString("ma_dot_giam_gia"));
            list.setTenDotGiamGia(res.getString("ten_dot_giam_gia"));            
            list.setPhanTramGiam(res.getString("phan_tram_giam_gia"));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
