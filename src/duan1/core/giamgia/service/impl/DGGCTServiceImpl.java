/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.impl.DGGCTRepositoryImpl;
import duan1.core.giamgia.response.DGGCTRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class DGGCTServiceImpl {

    DGGCTRepositoryImpl dGGCTRepository;

    public DGGCTServiceImpl() {
        dGGCTRepository = new DGGCTRepositoryImpl();
    }

    public List<DGGCTRespone> getAllDGGCT(String ma) {
        return dGGCTRepository.getAll(ma);
    }

    public int ThemDGG(DotGiamGiaChiTiet maThem) {
        Float giam = maThem.getPhanTramGiam();

        if (giam < 0 || giam > 100) {
            throw new IllegalArgumentException("Phần trăm giảm giá phải nằm trong khoảng 0 đến 100");
        }
           int rowsAffected = dGGCTRepository.ThemDGGCT(maThem);
        if (rowsAffected == 0) {
            throw new RuntimeException("Thêm đợt giảm giá chi tiết thất bại thất bại");
        }

        return rowsAffected;
    }

    public int SuaDGGCT(DotGiamGiaChiTiet maSua, String ma) {
               Float giam = maSua.getPhanTramGiam();

        if (giam < 0 || giam > 100) {
            throw new IllegalArgumentException("Phần trăm giảm giá phải nằm trong khoảng 0 đến 100");
        }
           int rowsAffected = dGGCTRepository.SuaDGG(maSua,ma);
        if (rowsAffected == 0) {
            throw new RuntimeException("Sửa đợt giảm giá chi tiết thất bại thất bại");
        }

        return rowsAffected;
    }

    public int XoaDGGCT(String maXoa) {
        return dGGCTRepository.XoaDGG(maXoa);
    }

}
