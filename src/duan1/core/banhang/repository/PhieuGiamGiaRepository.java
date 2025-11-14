package duan1.core.banhang.repository;

import duan1.core.banhang.repository.base.GenericRepository;
import duan1.core.banhang.response.PhieuGiamGiaResponse;
import duan1.entity.PhieuGiamGia;
import java.util.List;

public interface PhieuGiamGiaRepository extends GenericRepository<PhieuGiamGia> {

    List<PhieuGiamGiaResponse> getAllByIdKhachHang(String idKhachHang);

    List<PhieuGiamGiaResponse> search(String idKhachHang,String search);

    PhieuGiamGiaResponse getPhieuGiamGiaById(String id);
    
    int updatePGG(PhieuGiamGiaResponse phieuGiamGiaResponse);
}
