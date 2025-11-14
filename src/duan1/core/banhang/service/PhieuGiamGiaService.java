package duan1.core.banhang.service;

import duan1.core.banhang.response.PhieuGiamGiaResponse;
import java.util.List;

public interface PhieuGiamGiaService {

    List<PhieuGiamGiaResponse> getAllBuIdKhachHang(String idKhachHang);

    List<PhieuGiamGiaResponse> search(String idKhachHang,String search);

    PhieuGiamGiaResponse getPhieuGiamGiaResponseById(String id);
    
     int updatePGGKH(PhieuGiamGiaResponse phieuGiamGiaResponse);
}
