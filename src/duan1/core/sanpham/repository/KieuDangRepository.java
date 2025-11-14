/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.repository;

import duan1.core.sanpham.repository.base.GenericRepository;
import duan1.entity.KieuDang;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface KieuDangRepository extends GenericRepository<KieuDang> {

    List<KieuDang> getAll();

    List<KieuDang> getAllHD();

    List<KieuDang> getAllByTrangThai(boolean trangThai);

    int ThemKD(KieuDang maKieuDang);

    int XoaKD(String maSua);

    int SuaKD(KieuDang maXoa);

    List<KieuDang> getMa();

    List<KieuDang> getTen();
}
