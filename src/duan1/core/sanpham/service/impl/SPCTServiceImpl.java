/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.service.impl;

import duan1.entity.SanPhamChiTiet;
import duan1.core.sanpham.repository.impl.SanPhamChiTietImpl;
import duan1.core.sanpham.repository.impl.SanPhamChiTietResponceImpl;
import duan1.core.sanpham.response.SPCTResponse;
import duan1.core.sanpham.service.SPCTService;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SPCTServiceImpl implements SPCTService {

    SanPhamChiTietImpl spctImpl;
    SanPhamChiTietResponceImpl ctRe;

    public SPCTServiceImpl() {
        spctImpl = new SanPhamChiTietImpl();
        ctRe = new SanPhamChiTietResponceImpl();
    }

    @Override
    public int themSPCT(SanPhamChiTiet spct) {
        if (spct.getIDSanPham() == null || spct.getIDSanPham().trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa chọn sản phẩm để thêm");
        }

        if (spct.getTenSanPham() == null || spct.getTenSanPham().isBlank()) {
            throw new IllegalArgumentException("Bạn chưa nhập tên sản phẩm chi tiết");
        }

        List<SanPhamChiTiet> allSanPhamChiTiet = spctImpl.getSPCT();
        for (SanPhamChiTiet ct : allSanPhamChiTiet) {
            if (ct.getMaSPCT().equalsIgnoreCase(spct.getMaSPCT())) {
                throw new IllegalArgumentException("Mã sản phẩm " + spct.getMaSPCT() + " đã tồn tại");
            }
        }

        for (SanPhamChiTiet ct : allSanPhamChiTiet) {
            if (ct.getTenSanPham().equalsIgnoreCase(spct.getTenSanPham())) {
                throw new IllegalArgumentException("Tên sản phâm \"" + spct.getTenSanPham() + "\" đã tồn tại");
            }
        }

        int rowsAffected = spctImpl.themSPCT(spct);
        if (rowsAffected == 0) {
            throw new RuntimeException("Thêm sản phẩm chi tiết thất bại");
        }

        return rowsAffected;
    }

    @Override
    public int XoaSPCT(String maXoa) {

        if (maXoa == null || maXoa.trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa chọn SPCT để xoá");
        }

        List<SPCTResponse> allSanPhamChiTiet = ctRe.getAll();

        boolean found = false;
        for (SPCTResponse ct : allSanPhamChiTiet) {
            if (ct.getMaSPCT().equalsIgnoreCase(maXoa)) {
                found = true;
                break;
            }
        }

        if (!found) {
            throw new IllegalArgumentException("Mã sản phẩm " + maXoa + " không tồn tại");
        }

        int rowsAffected = spctImpl.XoaPCT(maXoa);
        if (rowsAffected == 0) {
            throw new RuntimeException("Xoá sản phẩm chi tiết thất bại");
        }

        return rowsAffected;
    }

    @Override
    public int suaSPCT(SanPhamChiTiet spct) {

        int rowsAffected = spctImpl.SuaSPCT(spct);
        if (rowsAffected == 0) {
            throw new RuntimeException("Sửa sản phẩm chi tiết thất bại");
        }

        return rowsAffected;
    }

}
