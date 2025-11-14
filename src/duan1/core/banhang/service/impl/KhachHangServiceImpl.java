
package duan1.core.banhang.service.impl;

import duan1.entity.KhachHang;
import duan1.core.banhang.repository.KhachHangRepository;
import duan1.core.banhang.repository.impl.KhachHangRepositoryImpl;
import duan1.core.banhang.service.KhachHangService;
import java.util.List;


public class KhachHangServiceImpl implements KhachHangService {

    private final KhachHangRepository khachHangRepository;
    
    public KhachHangServiceImpl() {
        this.khachHangRepository = new KhachHangRepositoryImpl();
    }
    
    @Override
    public List<KhachHang> getAll() {
        return khachHangRepository.getAll();
    }

    @Override
    public KhachHang createKhachHang(KhachHang khachHang) {
        return khachHangRepository.createKhachHang(khachHang);
    }

    @Override
    public KhachHang getByID(String id) {
        return khachHangRepository.getKhachHangById(id);
    }
    
}
