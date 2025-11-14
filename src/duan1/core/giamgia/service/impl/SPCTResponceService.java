/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.entity.SanPhamChiTiet;
import duan1.core.giamgia.repository.impl.SanPhamChiTietResponceImpl;
import duan1.core.giamgia.response.SPCTResponseImpl;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SPCTResponceService {

    SanPhamChiTietResponceImpl chiTietRepositoryImpl;

    public SPCTResponceService() {
        chiTietRepositoryImpl = new SanPhamChiTietResponceImpl();
    }

    public List<SPCTResponseImpl> getAllChiTiet() {
        return chiTietRepositoryImpl.getAll();
    }

 
    public List<SPCTResponseImpl> getChiTietByMaSanPham(String idSanPham) {

        return chiTietRepositoryImpl.getChiTietByMaSanPham(idSanPham);
    }

    public List<SPCTResponseImpl> getChiTietByThuocTinh(String ma, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac) {
        return chiTietRepositoryImpl.getChiTietByThuocTinh(ma, hoaTiet, kieuDang, chatLieu, kichThuoc, mauSac);
    }

    



}
