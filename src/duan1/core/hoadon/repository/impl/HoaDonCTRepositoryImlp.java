/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.hoadon.repository.impl;

import duan1.entity.HoaDonChiTiet;
import java.util.List;

import duan1.core.hoadon.repository.IHoaDonCTRepository;
import duan1.core.hoadon.repository.base.AbstractRepository;
import duan1.core.hoadon.repository.mapper.mapperEntity.HoaDonCTMapper;
import duan1.core.hoadon.response.HoaDonCTResponse;

/**
 *
 * @author ADMIN
 */
public class HoaDonCTRepositoryImlp extends AbstractRepository<HoaDonCTResponse> implements IHoaDonCTRepository {

    @Override
    public List<HoaDonCTResponse> getHoaDonChiTiet(String maHoaDOn) {
        String sql = """
                   SELECT 
                        hdct.ma_hoa_don_chi_tiet,
                        sp.ten_san_pham,
                        hdct.so_luong,          
                        hdct.don_gia,
                        ISNULL(giamGia.phan_tram_giam_gia, 0) AS phan_tram_giam_gia,
                        CAST(
                            hdct.don_gia * (1 - ISNULL(giamGia.phan_tram_giam_gia, 0) / 100.0)
                        AS FLOAT) AS don_gia_giam,

                        CAST(
                            hdct.don_gia * (1 - ISNULL(giamGia.phan_tram_giam_gia, 0) / 100.0) * hdct.so_luong
                        AS FLOAT) AS thanh_tien
                    FROM hoaDonChiTiet hdct
                    JOIN sanPhamChiTiet spct ON hdct.id_san_pham_chi_tiet = spct.id
                    JOIN sanPham sp ON spct.id_san_pham = sp.id
                    JOIN hoaDon hd ON hdct.id_hoa_don = hd.ID
                    OUTER APPLY (
                        SELECT TOP 1 dggct.phan_tram_giam_gia
                        FROM dotGiamGiaChiTiet dggct
                        JOIN dotGiamGia dgg ON dggct.id_dot_giam_gia = dgg.id
                        WHERE dggct.id_san_pham_chi_tiet = spct.id
                         AND dgg.ngay_bat_dau <= hdct.created_date
                         AND dgg.ngay_ket_Thuc >= hdct.created_date
                        ORDER BY dgg.ngay_bat_dau DESC
                    ) AS giamGia
                     
                     WHERE hd.ma_hoa_don = ?
                     """;  
        return query(sql, new HoaDonCTMapper(), maHoaDOn);
    }
}
