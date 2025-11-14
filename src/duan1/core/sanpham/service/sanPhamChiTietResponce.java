/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.service;

import duan1.core.sanpham.response.SPCTResponse;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface sanPhamChiTietResponce {

    List<SPCTResponse> getAllChiTiet();

    List<SPCTResponse> getChiTietByMaSanPham(String idSanPham);

    List<SPCTResponse> getChiTietByAll(String maSanPham, boolean trangThai, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac, int page, int pageSize);

    List<SPCTResponse> getTongBanGhi(String maSanPham, boolean trangThai, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac);
}
