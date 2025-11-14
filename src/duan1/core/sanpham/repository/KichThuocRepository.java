/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.repository;

import duan1.core.sanpham.repository.base.GenericRepository;
import duan1.entity.KichThuoc;

import java.util.List;

/**
 *
 * @author Admin
 */
public interface KichThuocRepository extends GenericRepository<KichThuoc> {

    List<KichThuoc> getAll();

    List<KichThuoc> getAllHD();

    List<KichThuoc> getAllByTrangThai(boolean trangThai);

    int ThemKT(KichThuoc maKichThuoc);

    int SuaKT(KichThuoc maSua);

    int XoaKT(String maXoa);

    List<KichThuoc> getMa();

    List<KichThuoc> getTen();
}
