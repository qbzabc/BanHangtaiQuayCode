/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.entity.SanPham;
import duan1.core.giamgia.repository.impl.SanPhamRepositoryImpl;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SanPhamService {

    SanPhamRepositoryImpl sanPhamRe;

    public SanPhamService() {
        sanPhamRe = new SanPhamRepositoryImpl();
    }

    public List<SanPham> getAllSanPhamRI() {
        return sanPhamRe.getAll();
    }

    public int ThemSP(SanPham sp) {
        if (sp.getMaSanPham() == null || sp.getMaSanPham().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã sản phẩm không được để trống");
        }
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

    public int XoaSP(String maXoa) {
        int rowsAffected = sanPhamRe.XoaSP(maXoa);
        if (rowsAffected == 0) {
            throw new RuntimeException("Xoá sản phẩm thất bại");
        }
        return rowsAffected;
    }

    public List<SanPham> timKiem(String timKiem) {
        return sanPhamRe.timKiemSanPham(timKiem);

    }
}
