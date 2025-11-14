/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.service;

import duan1.entity.HoaTiet;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface HoaTietSerVice {

    public List<HoaTiet> getAllHoaTiet();

    public List<HoaTiet> getAllHoaTietHD();

    public List<HoaTiet> getAllHoaTietTrangThai(boolean trangThai);

    public int XoaHT(String maSua);

    public int ThemHT(HoaTiet maHoaTiet);

    public int SuaHT(HoaTiet maHoaTiet);

    public List<HoaTiet> getMa();

    public List<HoaTiet> getTen();

}
