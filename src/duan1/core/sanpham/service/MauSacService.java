/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.service;

import duan1.entity.MauSac;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface MauSacService {

    public List<MauSac> getAllMauSac();

    public List<MauSac> getAllMauSacHD();

    public List<MauSac> getAllMauSacByTrangThai(boolean trangThai);

    public int XoaMS(String maXoa);

    public int ThemMS(MauSac maMauSac);

    public int SuaMS(MauSac maMauSac);

    public List<MauSac> getMa();

    public List<MauSac> getTen();
}
