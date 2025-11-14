/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.banhang.service;

import duan1.core.banhang.response.HoaDonChiTietResponse;
import duan1.core.banhang.response.SPCTResponse;
import java.util.List;

/**
 *
 * @author tuang
 */
public interface HoaDonChiTietService {
    List<HoaDonChiTietResponse> findHDCTResponseByID(String id);
    
    int modifyHDCT(String idHoaDon,String idSPCT,int soLuong);
    
    int updateSoluongHDCT(String idHDCT,int soLuong);
    
    int deleteHDCT(String id,int soLuong);
}
