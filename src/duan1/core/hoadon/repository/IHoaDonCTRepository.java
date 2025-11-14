/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.hoadon.repository;

import duan1.entity.HoaDonChiTiet;
import duan1.core.hoadon.repository.base.GenericRepository;
import duan1.core.hoadon.response.HoaDonCTResponse;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public interface IHoaDonCTRepository extends GenericRepository<HoaDonCTResponse>{
    List<HoaDonCTResponse> getHoaDonChiTiet(String maHoaDon);
}
