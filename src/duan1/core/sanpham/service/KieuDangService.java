/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.service;

import duan1.entity.KieuDang;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface KieuDangService {

    public List<KieuDang> getAllKieuDang();

    public List<KieuDang> getAllKieuDangHD();

    public List<KieuDang> getAllDangByTrangThai(boolean trangThai);

    public int XoaKD(String maXoa);

    public int ThemKD(KieuDang maKieuDang);

    public int SuaKD(KieuDang maKieuDang);

    public List<KieuDang> getMa();

    public List<KieuDang> getTen();
}
