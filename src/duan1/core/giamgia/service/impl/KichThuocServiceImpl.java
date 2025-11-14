/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.entity.KichThuoc;
import duan1.entity.KieuDang;
import duan1.entity.MauSac;
import duan1.core.giamgia.repository.impl.KichThuocRepositoryImpl;
import duan1.core.giamgia.response.responceThuocTinh.KichThuocRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class KichThuocServiceImpl {

    KichThuocRepositoryImpl kichThuocRepository;

    public KichThuocServiceImpl() {
        kichThuocRepository = new KichThuocRepositoryImpl();
    }

    public List<KichThuoc> getAllKichThuoc() {
        return kichThuocRepository.getAll();
    }

    public int XoaKT(String maXoa) {
        return kichThuocRepository.XoaKT(maXoa);
    }

    public int ThemKT(KichThuoc maKichThuoc) {
        return kichThuocRepository.ThemKT(maKichThuoc);
    }

    public int SuaKT(KichThuoc maKichThuoc) {
        return kichThuocRepository.SuaKT(maKichThuoc);
    }

    public List<KichThuoc> getMa() {
        return kichThuocRepository.getMa();
    }

    public List<KichThuoc> getTen() {
        return kichThuocRepository.getTen();
    }
}
