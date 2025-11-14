/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.service.impl;

import duan1.entity.HoaTiet;
import duan1.core.sanpham.repository.impl.HoaTietRepositoryImpl;
import duan1.core.sanpham.service.HoaTietSerVice;
import java.util.List;

/**
 *
 * @author Admin
 */
public class HoaTietServiceImpl implements HoaTietSerVice {

    HoaTietRepositoryImpl hoaTietRepository;

    public HoaTietServiceImpl() {
        hoaTietRepository = new HoaTietRepositoryImpl();
    }

    @Override
    public List<HoaTiet> getAllHoaTiet() {
        return hoaTietRepository.getAll();
    }

    @Override
    public List<HoaTiet> getAllHoaTietHD() {
        return hoaTietRepository.getAllHD();
    }

    @Override
    public List<HoaTiet> getAllHoaTietTrangThai(boolean trangThai) {
        return hoaTietRepository.getAllTrangThai(trangThai);
    }

    @Override
    public int XoaHT(String maSua) {
        return hoaTietRepository.XoaHT(maSua);
    }

    @Override
    public int ThemHT(HoaTiet maHoaTiet) {
        return hoaTietRepository.ThemHT(maHoaTiet);
    }

    @Override

    public int SuaHT(HoaTiet maHoaTiet) {
        return hoaTietRepository.SuaHT(maHoaTiet);
    }

    public List<HoaTiet> getMa() {
        return hoaTietRepository.getMa();
    }

    @Override
    public List<HoaTiet> getTen() {
        return hoaTietRepository.getTen();
    }
}
