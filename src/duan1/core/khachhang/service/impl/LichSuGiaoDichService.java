
package duan1.core.khachhang.service.impl;

import duan1.entity.LichSuGiaoDich;

import duan1.core.khachhang.repository.impl.LichSuGiaoDichRepositoryImpl;
import java.util.List;


public class LichSuGiaoDichService {
    LichSuGiaoDichRepositoryImpl repo;

    public LichSuGiaoDichService() {
        repo = new LichSuGiaoDichRepositoryImpl();
    }

    public List<LichSuGiaoDich> getAllLS(String maKH) {
        return repo.getAllLS(maKH);
    }

}
