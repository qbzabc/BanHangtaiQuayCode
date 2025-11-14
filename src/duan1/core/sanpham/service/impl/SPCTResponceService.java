/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.service.impl;

import duan1.core.sanpham.repository.impl.SanPhamChiTietResponceImpl;
import duan1.core.sanpham.response.SPCTResponse;
import java.util.List;
import duan1.core.sanpham.service.sanPhamChiTietResponce;

/**
 *
 * @author vuongdactai
 */
public class SPCTResponceService implements sanPhamChiTietResponce {

    SanPhamChiTietResponceImpl chiTietRepositoryImpl;

    public SPCTResponceService() {
        chiTietRepositoryImpl = new SanPhamChiTietResponceImpl();
    }

    @Override
    public List<SPCTResponse> getAllChiTiet() {
        return chiTietRepositoryImpl.getAll();
    }

    @Override
    public List<SPCTResponse> getChiTietByMaSanPham(String idSanPham) {
        return chiTietRepositoryImpl.getChiTietByMaSanPham(idSanPham);
    }

    @Override
    public List<SPCTResponse> getChiTietByAll(String maSanPham, boolean trangThai, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac, int page, int pageSize) {
        return chiTietRepositoryImpl.getChiTietByAll(maSanPham, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac, page, pageSize);
    }

    @Override
    public List<SPCTResponse> getTongBanGhi(String maSanPham, boolean trangThai, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac) {
        return chiTietRepositoryImpl.getTongBanGhi(maSanPham, trangThai, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac);
    }

}
