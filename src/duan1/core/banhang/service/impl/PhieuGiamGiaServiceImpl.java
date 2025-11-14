package duan1.core.banhang.service.impl;

import duan1.core.banhang.repository.PhieuGiamGiaRepository;
import duan1.core.banhang.repository.impl.PhieuGiamGiaRepositoryImpl;
import duan1.core.banhang.response.PhieuGiamGiaResponse;
import duan1.core.banhang.service.PhieuGiamGiaService;
import duan1.core.banhang.response.PhieuGiamGiaResponse;
import java.util.List;

public class PhieuGiamGiaServiceImpl implements PhieuGiamGiaService {

    private final PhieuGiamGiaRepository phieuGiamGiaRepository;

    public PhieuGiamGiaServiceImpl() {
        this.phieuGiamGiaRepository = new PhieuGiamGiaRepositoryImpl();
    }

    @Override
    public List<PhieuGiamGiaResponse> getAllBuIdKhachHang(String idKhachHang) {
        return phieuGiamGiaRepository.getAllByIdKhachHang(idKhachHang);
    }

    @Override
    public PhieuGiamGiaResponse getPhieuGiamGiaResponseById(String id) {
        return phieuGiamGiaRepository.getPhieuGiamGiaById(id);
    }

    @Override
    public List<PhieuGiamGiaResponse> search(String idKhachHang, String search) {
        return phieuGiamGiaRepository.search(idKhachHang, search);
    }

    @Override
    public int updatePGGKH(PhieuGiamGiaResponse phieuGiamGiaResponse) {
        return phieuGiamGiaRepository.updatePGG(phieuGiamGiaResponse);
    }

    

}
