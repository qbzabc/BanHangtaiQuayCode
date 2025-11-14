/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.hoadon.service;

import duan1.core.hoadon.response.HoaDonCTResponse;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public interface IHoaDonCTService {
    List<HoaDonCTResponse> getHoaDonChiTiet(String maHoaDon);
}
