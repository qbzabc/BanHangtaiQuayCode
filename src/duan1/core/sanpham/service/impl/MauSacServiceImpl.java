/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.service.impl;

import duan1.entity.MauSac;
import duan1.core.sanpham.repository.impl.MauSacRepositoryImpl;
import duan1.core.sanpham.service.MauSacService;
import java.util.List;

/**
 *
 * @author Admin
 */
public class MauSacServiceImpl implements MauSacService {

    MauSacRepositoryImpl mauSacRepository;

    public MauSacServiceImpl() {
        mauSacRepository = new MauSacRepositoryImpl();
    }

    @Override
    public List<MauSac> getAllMauSac() {
        return mauSacRepository.getAll();
    }

    @Override
    public List<MauSac> getAllMauSacHD() {
        return mauSacRepository.getAllHD();
    }

    @Override
    public List<MauSac> getAllMauSacByTrangThai(boolean trangThai) {
        return mauSacRepository.getAllByTrangThai(trangThai);
    }

    @Override
    public int XoaMS(String maXoa) {
        return mauSacRepository.XoaMS(maXoa);
    }

    @Override

    public int ThemMS(MauSac maMauSac) {
        return mauSacRepository.ThemMS(maMauSac);
    }

    @Override
    public int SuaMS(MauSac maMauSac) {
        return mauSacRepository.SuaMS(maMauSac);
    }

    @Override
    public List<MauSac> getMa() {
        return mauSacRepository.getMa();
    }

    @Override
    public List<MauSac> getTen() {
        return mauSacRepository.getTen();
    }

}
