/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.repository;

import duan1.entity.SanPham;
import duan1.core.sanpham.repository.base.GenericRepository;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface SanPhamRepository extends GenericRepository<SanPham> {

    List<SanPham> getAll();

    List<SanPham> getAllTrangThai(boolean trangThai);

    int ThemSp(SanPham msp);

    int SuaSP(SanPham msp);

    int XoaSP(String maXoa);

    List<SanPham> getAllByAll(String timKiem, boolean trangThai, int page, int pageSize);

    List<SanPham> getTongBanGhi(String timKiem, boolean trangThai);

}
