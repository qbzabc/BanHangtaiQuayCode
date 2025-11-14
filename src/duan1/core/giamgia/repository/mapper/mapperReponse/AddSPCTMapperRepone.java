/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;

import duan1.entity.SanPham;
import duan1.core.giamgia.repository.base.RowMapper;
import duan1.core.giamgia.response.SanPhamResponseImpl;
import java.sql.ResultSet;

/**
 *
 * @author Admin
 */
public class AddSPCTMapperRepone implements RowMapper<SanPhamResponseImpl>{

    @Override
    public SanPhamResponseImpl mapRow(ResultSet res) {
    SanPhamResponseImpl list= new SanPhamResponseImpl();
        try {
            list.setId(res.getString("ID"));
            list.setMaSanPham(res.getString("ma_san_pham_chi_tiet"));
            list.setTenSanPham(res.getString("ten_san_pham"));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
