package duan1.core.khachhang.repository.impl;

import duan1.entity.LichSuGiaoDich;
import duan1.core.khachhang.repository.base.AbstractRepository;
import duan1.core.khachhang.repository.LichSuGiaoDichRepository;
import duan1.core.khachhang.repository.mapper.mapperEntity.LichSuGiaoDichMapper;
import duan1.core.khachhang.response.LichSuGiaoDichResponse;
import java.util.List;

public class LichSuGiaoDichRepositoryImpl extends AbstractRepository<LichSuGiaoDichResponse> implements LichSuGiaoDichRepository {

    @Override
    public List<LichSuGiaoDich> getAllLS(String maKH) {
        String sql = """
                    SELECT                     
                     							kh.ma_khach_hang,
                                                 kh.ten_khach_hang,
                                                 CAST(SUM(
                                                     ISNULL(hdct.don_gia, 0) * 
                                                     (1 - ISNULL(giamGia.phan_tram_giam_gia, 0) / 100.0) * 
                                                     ISNULL(hdct.so_luong, 0)
                                                 ) AS FLOAT) AS tong_tien,
                                                 pg.phan_tram_giam,
                                                 CAST(
                                                     SUM(
                                                         ISNULL(hdct.don_gia, 0) * 
                                                         (1 - ISNULL(giamGia.phan_tram_giam_gia, 0) / 100.0) * 
                                                         ISNULL(hdct.so_luong, 0)
                                                     ) * (1 - ISNULL(pg.phan_tram_giam, 0) / 100.0)
                                                     AS FLOAT
                                                 ) AS tong_tien_sau_giam,
                     							  hd.ngay_thanh_toan
                                             FROM hoaDon hd
                                             LEFT JOIN hoaDonChiTiet hdct ON hd.ID = hdct.id_hoa_don
                                             LEFT JOIN sanPhamChiTiet spct ON hdct.id_san_pham_chi_tiet = spct.ID
                                             LEFT JOIN sanPham sp ON spct.id_san_pham = sp.ID
                                             OUTER APPLY (
                                                 SELECT TOP 1 dggct.phan_tram_giam_gia
                                                 FROM dotGiamGiaChiTiet dggct
                                                 JOIN dotGiamGia dgg ON dggct.id_dot_giam_gia = dgg.ID
                                                 WHERE dggct.id_san_pham_chi_tiet = spct.ID
                                                     AND dgg.ngay_bat_dau <= hd.created_date
                                             		AND dgg.ngay_ket_Thuc >= hd.created_date
                                                 ORDER BY dgg.ngay_bat_dau DESC
                                             ) AS giamGia
                                             LEFT JOIN nhanVien nv ON hd.id_nhan_vien = nv.ID 
                                             LEFT JOIN khachHang kh ON hd.id_khach_hang = kh.ID
                                             LEFT JOIN PhieuGiamGiaKhachHang pgk ON hd.id_phieu_giam_gia_khach_hang = pgk.ID
                                             LEFT JOIN PhieuGiamGia pg ON pgk.id_phieu_giam_gia = pg.ID
                                             WHERE kh.ma_khach_hang=? AND hd.trang_thai=0
                                             GROUP BY 
                                             kh.ma_khach_hang,kh.ten_khach_hang, pg.phan_tram_giam, hd.ngay_thanh_toan;  
                     """;
        return query(sql, new LichSuGiaoDichMapper(), maKH);
    }

}
