/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.core.giamgia.response.SPCTResponseImpl;
import duan1.core.giamgia.response.SanPhamResponseImpl;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface AddSPCTRepositpry extends GenericRepository<SanPhamResponseImpl>{
      List<SanPhamResponseImpl> getAddSPCT(String ma);
        List<SanPhamResponseImpl> timKiemSanPham(String ma ,String timKiem);
}
