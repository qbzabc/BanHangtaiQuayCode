/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.hoadon.repository;

import duan1.entity.HoaDon;
import duan1.core.hoadon.repository.base.GenericRepository;
import duan1.core.hoadon.response.HoaDonResponse;
import java.util.Date;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public interface IHoaDonRepository extends GenericRepository<HoaDonResponse>{
    List<HoaDonResponse> getAll();
    List<HoaDonResponse> searchTheoMaHoacTen(String maCanTim);
    List<HoaDonResponse> searchTheoNgay(String ngayBatDau, String ngayKetThuc);
    List<HoaDonResponse> locTheoTrangThai(String trangThai);
    List<HoaDonResponse> serchTheoSdt(String sdtCanTim);
    List<HoaDonResponse> phanTrang(int page, int limit);
    int demTongSohoaDon();
}
