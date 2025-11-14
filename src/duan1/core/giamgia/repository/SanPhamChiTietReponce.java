/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.entity.SanPhamChiTiet;
import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.core.giamgia.response.SPCTResponseImpl;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface SanPhamChiTietReponce extends GenericRepository<SPCTResponseImpl> {

    List<SPCTResponseImpl> getAll();

    List<SPCTResponseImpl> getChiTietByMaSanPham(String maSanPham);

    List<SPCTResponseImpl> getChiTietByThuocTinh(String ma, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac);


}
