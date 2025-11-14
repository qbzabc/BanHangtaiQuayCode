/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.repository;

import duan1.core.sanpham.repository.base.GenericRepository;
import duan1.entity.MauSac;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface MauSacRepository extends GenericRepository<MauSac> {

    List<MauSac> getAll();

    List<MauSac> getAllHD();

    List<MauSac> getAllByTrangThai(boolean trangThai);

    int ThemMS(MauSac maMauSac);

    int XoaMS(String maXoa);

    int SuaMS(MauSac maSua);

    List<MauSac> getMa();

    List<MauSac> getTen();

}
