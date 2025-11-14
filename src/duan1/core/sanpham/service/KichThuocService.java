/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.service;

import duan1.entity.KichThuoc;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface KichThuocService {

    public List<KichThuoc> getAllKichThuoc();

    public List<KichThuoc> getAllKichThuocHD();

    public List<KichThuoc> getAllKichThuocByTrangThai(boolean trangThai);

    public int XoaKT(String maXoa);

    public int ThemKT(KichThuoc maKichThuoc);

    public int SuaKT(KichThuoc maKichThuoc);

    public List<KichThuoc> getMa();

    public List<KichThuoc> getTen();

}
