/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.hoadon.service.impl;

import duan1.core.hoadon.repository.impl.HoaDonRepositoryImpl;
import duan1.core.hoadon.repository.mapper.mapperEntity.HoaDonMapper;
import duan1.core.hoadon.response.HoaDonResponse;
import duan1.core.hoadon.service.IHoaDonService;
import java.util.Date;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author ADMIN
 */
public class HoaDonServiceImpl implements IHoaDonService {

    private HoaDonRepositoryImpl hoaDonRepository = new HoaDonRepositoryImpl();

    public List<HoaDonResponse> getAll() {
        return hoaDonRepository.getAll();
    }

    public List<HoaDonResponse> searchTheoMaHoacTen(String maCanTim) {
        return hoaDonRepository.searchTheoMaHoacTen(maCanTim);
    }

    public List<HoaDonResponse> searchTheoNgay(String ngayBatDau, String ngayKetThuc) {
        return hoaDonRepository.searchTheoNgay(ngayBatDau, ngayKetThuc);
    }

    @Override
    public List<HoaDonResponse> locTheoTrangThai(String trangThai) {
        return hoaDonRepository.locTheoTrangThai(trangThai);
    }

    @Override
    public List<HoaDonResponse> searchTheoSdt(String sdtCanTim) {
        return hoaDonRepository.serchTheoSdt(sdtCanTim);
    }

    @Override
    public List<HoaDonResponse> phanTrang(int page, int limit) {
        return hoaDonRepository.phanTrang(page, limit);
    }

    public static String convertDateToString(Date date) {
        if (date == null) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(date);
    }

    public boolean checkNull(String str) {
        return str.isEmpty() || str.trim().isEmpty();
    }

    @Override
    public int demTongSoHoaDon() {
        return hoaDonRepository.demTongSohoaDon();
    }

}
