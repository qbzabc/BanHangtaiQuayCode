
package duan1.core.khachhang.repository;

import duan1.core.khachhang.repository.base.GenericRepository;
import java.util.List;
import duan1.entity.KhachHang;

/**
 *
 * @author hathi
 */
public interface KhachHangRepository extends GenericRepository<KhachHang>{
    List<KhachHang> getAll();
    
    int createKhachHang (KhachHang maKhachHang);
    int updateKhachHang (KhachHang maSua);
    int deleteKhachHang (String maXoa);
    List<KhachHang> timKiemKhachHang(String timKiem);
}
