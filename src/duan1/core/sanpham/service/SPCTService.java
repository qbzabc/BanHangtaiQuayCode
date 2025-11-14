/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.service;

import duan1.entity.SanPhamChiTiet;

/**
 *
 * @author vuongdactai
 */
public interface SPCTService {


    public int themSPCT(SanPhamChiTiet spct);

    public int XoaSPCT(String maXoa);

    public int suaSPCT(SanPhamChiTiet spct);

}
