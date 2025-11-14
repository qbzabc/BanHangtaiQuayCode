/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.service.impl;

import duan1.entity.KieuDang;
import duan1.core.sanpham.repository.impl.KieuDangRepositoryImpl;
import duan1.core.sanpham.service.KieuDangService;
import java.util.List;

/**
 *
 * @author Admin
 */
public class KieuDangServiceImpl implements KieuDangService {

    KieuDangRepositoryImpl kieuDangRepository;

    public KieuDangServiceImpl() {
        kieuDangRepository = new KieuDangRepositoryImpl();
    }

    @Override
    public List<KieuDang> getAllKieuDang() {
        return kieuDangRepository.getAll();
    }

    @Override
    public List<KieuDang> getAllKieuDangHD() {
        return kieuDangRepository.getAllHD();
    }

    @Override
    public List<KieuDang> getAllDangByTrangThai(boolean trangThai) {
        return kieuDangRepository.getAllByTrangThai(trangThai);
    }

    @Override
    public int XoaKD(String maXoa) {
        return kieuDangRepository.XoaKD(maXoa);
    }

    @Override
    public int ThemKD(KieuDang maKieuDang) {
        return kieuDangRepository.ThemKD(maKieuDang);
    }

    @Override
    public int SuaKD(KieuDang maKieuDang) {
        return kieuDangRepository.SuaKD(maKieuDang);
    }

    @Override
    public List<KieuDang> getMa() {
        return kieuDangRepository.getMa();
    }

    @Override
    public List<KieuDang> getTen() {
        return kieuDangRepository.getTen();
    }

}
