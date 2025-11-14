
package duan1.core.banhang.service;

import duan1.core.banhang.response.HoaDonResponse;
import duan1.entity.HoaDon;
import java.util.List;

public interface HoaDonService {
    List<HoaDonResponse> getAllResponse();
    
    HoaDon getHoaDonById(String id);
    
    int updateHoaDon(HoaDon hoaDon);
    
    int createHoaDon();
    
    int deleteHoaDon(String id);
    
    int updateKhachHang(String id,String idKhachHang);
}
