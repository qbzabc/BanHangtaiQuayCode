/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.repository;

import duan1.core.sanpham.repository.base.GenericRepository;
import duan1.core.sanpham.response.SPCTResponse;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface SanPhamChiTietReponce extends GenericRepository<SPCTResponse> {

    List<SPCTResponse> getAll();

    List<SPCTResponse> getChiTietByMaSanPham(String maSanPham);

    List<SPCTResponse> getChiTietByThuocTinh(String ma, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac);

    List<SPCTResponse> getChiTietByAll(String maSanPham, boolean trangThai, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac, int page, int pageSize);

    List<SPCTResponse> getTongBanGhi(String maSanPham, boolean trangThai, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac);
}
