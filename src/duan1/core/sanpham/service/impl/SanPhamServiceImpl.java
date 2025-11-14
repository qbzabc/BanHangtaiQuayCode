/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.service.impl;

import duan1.entity.SanPham;
import duan1.core.sanpham.repository.impl.SanPhamRepositoryImpl;
import duan1.core.sanpham.service.SanPhamService;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SanPhamServiceImpl implements SanPhamService {

    SanPhamRepositoryImpl sanPhamRe;

    public SanPhamServiceImpl() {
        sanPhamRe = new SanPhamRepositoryImpl();
    }

    @Override
    public List<SanPham> getAllSanPhamRI() {
        return sanPhamRe.getAll();
    }

    @Override
    public List<SanPham> getAllByTTSanPhamRI() {
        return sanPhamRe.getAllByTrangThai();
    }

    @Override
    public int ThemSP(SanPham sp) {

        if (sp.getTenSanPham() == null || sp.getTenSanPham().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống");
        }

        List<SanPham> allSanPham = getAllSanPhamRI();
        for (SanPham sptt : allSanPham) {
            if (sptt.getMaSanPham().equalsIgnoreCase(sp.getMaSanPham())) {
                throw new IllegalArgumentException("Mã sản phẩm " + sp.getMaSanPham() + " đã tồn tại");
            }
        }
        for (SanPham sptt : allSanPham) {
            if (sptt.getTenSanPham().equalsIgnoreCase(sp.getTenSanPham())) {
                throw new IllegalArgumentException("Tên sản phẩm " + sp.getTenSanPham() + " đã tồn tại");
            }
        }

        // Thêm sản phẩm và trả về số dòng bị ảnh hưởng
        int rowsAffected = sanPhamRe.ThemSp(sp);
        if (rowsAffected == 0) {
            throw new RuntimeException("Thêm sản phẩm thất bại");
        }

        return rowsAffected;
    }

    @Override
    public int SuaSP(SanPham sp) {
        if (sp.getTenSanPham() == null || sp.getTenSanPham().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống");
        }

        List<SanPham> allSanPham = getAllSanPhamRI();
        for (SanPham sptt : allSanPham) {
            if (sptt.getTenSanPham().equalsIgnoreCase(sp.getTenSanPham())) {
                throw new IllegalArgumentException("Tên sản phẩm " + sp.getTenSanPham() + " đã tồn tại");
            }
        }

        int rowsAffected = sanPhamRe.SuaSP(sp);
        if (rowsAffected == 0) {
            throw new RuntimeException("Sửa sản phẩm thất bại");
        }

        return rowsAffected;
    }

    @Override
    public int XoaSP(String maXoa) {
        int rowsAffected = sanPhamRe.XoaSP(maXoa);
        if (rowsAffected == 0) {
            throw new RuntimeException("Xoá sản phẩm thất bại");
        }
        return rowsAffected;
    }

    @Override
    public List<SanPham> getAllByAll(String timKiem, boolean trangThai, int page, int pageSize) {
        return sanPhamRe.getAllByAll(timKiem, trangThai, page, pageSize);
    }

    @Override
    public List<SanPham> getTongBanGhiSP(String timKiem, boolean trangThai) {
        return sanPhamRe.getTongBanGhi(timKiem, trangThai);
    }

}
