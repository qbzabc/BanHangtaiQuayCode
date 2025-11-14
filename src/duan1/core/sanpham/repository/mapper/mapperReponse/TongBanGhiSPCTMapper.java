/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.mapper.mapperReponse;

import duan1.core.sanpham.repository.base.RowMapper;
import duan1.core.sanpham.response.SPCTResponse;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author vuongdactai
 */
public class TongBanGhiSPCTMapper implements RowMapper<SPCTResponse> {

    @Override
    public SPCTResponse mapRow(ResultSet res) {
        SPCTResponse list = new SPCTResponse();
        try {
            list.setTongBanGhi(res.getDouble("tong_ban_ghi"));
            return list;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
