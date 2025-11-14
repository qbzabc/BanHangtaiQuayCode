
package duan1.core.banhang.repository;

import duan1.entity.HoaDon;
import duan1.core.banhang.response.HoaDonResponse;
import java.util.List;

public interface HoaDonRepository {
    
    List<HoaDonResponse> getAllResponse();
    
    HoaDon getHoaDonById(String id);
    
    int createHoaDon();
    
    int updateHoaDon(HoaDon hoaDon);
    
    int updateKhachHang(String id,String idKhachHang);
    
    int deleteHoaDon(String id);
}
