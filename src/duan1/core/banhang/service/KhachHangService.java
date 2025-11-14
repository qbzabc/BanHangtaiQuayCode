
package duan1.core.banhang.service;

import duan1.entity.KhachHang;
import java.util.List;


public interface KhachHangService {
    List<KhachHang> getAll();
    
    KhachHang createKhachHang(KhachHang khachHang);
    
    KhachHang getByID(String id);
}
