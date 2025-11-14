
package duan1.core.khachhang.service.impl;
import duan1.core.khachhang.repository.impl.KhachHangRepositoryImpl;
import java.util.List;
import duan1.entity.KhachHang;

public class KhachHangServiceImpl{

    private final KhachHangRepositoryImpl khachHangRepository;
    
    public KhachHangServiceImpl(){
        khachHangRepository = new KhachHangRepositoryImpl();
    }

    public List<KhachHang> getAllKhachHang() {
        return khachHangRepository.getAll();
    }
    
       public int deleteKhachHang(String maXoa) {
        return khachHangRepository.deleteKhachHang(maXoa);
    }

    public int createKhachHang(KhachHang maKhachHang) {
        return khachHangRepository.createKhachHang(maKhachHang);
    }

    public int UpdateKhachHang(KhachHang maKhachHang) {
        return khachHangRepository.updateKhachHang(maKhachHang);
    }

    
}
