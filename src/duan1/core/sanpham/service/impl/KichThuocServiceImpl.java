/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.service.impl;

import duan1.entity.KichThuoc;
import duan1.core.sanpham.repository.impl.KichThuocRepositoryImpl;
import duan1.core.sanpham.service.KichThuocService;
import java.util.List;

/**
 *
 * @author Admin
 */
public class KichThuocServiceImpl implements KichThuocService {

    KichThuocRepositoryImpl kichThuocRepository;

    public KichThuocServiceImpl() {
        kichThuocRepository = new KichThuocRepositoryImpl();
    }

    @Override
    public List<KichThuoc> getAllKichThuoc() {
        return kichThuocRepository.getAll();
    }

    @Override
    public List<KichThuoc> getAllKichThuocHD() {
        return kichThuocRepository.getAllHD();
    }

    @Override
    public List<KichThuoc> getAllKichThuocByTrangThai(boolean trangThai) {
        return kichThuocRepository.getAllByTrangThai(trangThai);
    }

    @Override
    public int XoaKT(String maXoa) {
        return kichThuocRepository.XoaKT(maXoa);
    }

    @Override
    public int ThemKT(KichThuoc maKichThuoc) {
        return kichThuocRepository.ThemKT(maKichThuoc);
    }

    @Override
    public int SuaKT(KichThuoc maKichThuoc) {
        return kichThuocRepository.SuaKT(maKichThuoc);
    }

    @Override
    public List<KichThuoc> getMa() {
        return kichThuocRepository.getMa();
    }

    @Override
    public List<KichThuoc> getTen() {
        return kichThuocRepository.getTen();
    }
}
