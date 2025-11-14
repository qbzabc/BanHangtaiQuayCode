/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.service;

import duan1.entity.SanPham;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface SanPhamService {

    public List<SanPham> getAllSanPhamRI();

    public List<SanPham> getAllByTTSanPhamRI();

    public int ThemSP(SanPham sp);

    public int SuaSP(SanPham sp);

    public int XoaSP(String maXoa);

    public List<SanPham> getAllByAll(String timKiem, boolean trangThai, int page, int pageSize);

    public List<SanPham> getTongBanGhiSP(String timKiem, boolean trangThai);

}
