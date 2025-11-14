/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.entity.SanPhamChiTiet;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface SanPhamChiTietRepository {

    List<SanPhamChiTiet> getSPCT();

    int themSPCT(SanPhamChiTiet spct);

    int SuaSPCT(SanPhamChiTiet spct);

    int XoaPCT(String maXoa);
}
