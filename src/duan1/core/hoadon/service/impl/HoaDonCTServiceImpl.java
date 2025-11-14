/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.hoadon.service.impl;

import duan1.entity.HoaDonChiTiet;
import duan1.core.hoadon.repository.impl.HoaDonCTRepositoryImlp;
import duan1.core.hoadon.response.HoaDonCTResponse;
import duan1.core.hoadon.service.IHoaDonCTService;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class HoaDonCTServiceImpl implements IHoaDonCTService {

    HoaDonCTRepositoryImlp hoaDonCTRepo = new HoaDonCTRepositoryImlp();
    @Override
    public List<HoaDonCTResponse> getHoaDonChiTiet(String maHoaDon) {
        return hoaDonCTRepo.getHoaDonChiTiet(maHoaDon);
    }
    public static int convertTrangThai(String trangThai) {
        switch (trangThai.toLowerCase()) {
            case "khách bán lẻ":
                return 2;     
            case "đã thanh toán":
                return 1;
                case "chưa thanh toán":
                return 0;
            case "tất cả":
                return -1;
            default:
                throw new IllegalArgumentException("Trạng thái không hợp lệ: " + trangThai);
        }
    }
}
