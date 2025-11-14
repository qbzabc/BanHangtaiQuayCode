/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.mapper.mapperReponse;

import duan1.constant.StatusEntity;
import duan1.core.giamgia.repository.base.RowMapper;
import duan1.core.giamgia.response.responceThuocTinh.HoaDonMoiNhatRespone;
import java.sql.ResultSet;

/**
 *
 * @author Admin
 */
public class HoaDonMoiNhatMapperRepone implements RowMapper<HoaDonMoiNhatRespone>{

    @Override
    public HoaDonMoiNhatRespone mapRow(ResultSet res) {
         HoaDonMoiNhatRespone list= new HoaDonMoiNhatRespone();
         try {
             
             list.setId(res.getString("id_khach_hang"));
             list.setMaHD(res.getString("ma_hoa_don"));
             list.setMaKH(res.getString("ma_khach_hang"));
             list.setTenKH(res.getString("ten_khach_hang"));
             list.setTien(res.getInt("Tien"));
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
