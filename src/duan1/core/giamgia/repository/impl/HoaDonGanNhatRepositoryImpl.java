/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.core.giamgia.repository.HoaDonGanNhatRepository;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.HoaDonMoiNhatMapperRepone;
import duan1.core.giamgia.response.responceThuocTinh.HoaDonMoiNhatRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class HoaDonGanNhatRepositoryImpl extends AbstractRepository<HoaDonMoiNhatRespone> implements HoaDonGanNhatRepository{

    @Override
    public List<HoaDonMoiNhatRespone> getAll() {
   String sql="""
WITH HoaDonMoiNhat AS (
                                                                          SELECT 
                                                                              a.ID AS id_hoa_don,
                                                                              a.ma_hoa_don,
                                                                              a.id_khach_hang,
                                                                              c.ma_khach_hang,
                                                                              c.ten_khach_hang,
                                                                              a.created_date,
                                                                              a.id_phieu_giam_gia_khach_hang,
                                                                              ROW_NUMBER() OVER (PARTITION BY a.id_khach_hang ORDER BY a.created_date DESC) AS rn
                                                                          FROM 
                                                                              hoaDon a
                                                                          JOIN 
                                                                              khachHang c ON a.id_khach_hang = c.ID
                                                                      ),
                                                                      GiamGiaChiTiet AS (
                                                                          SELECT 
                                                                              dggct.id_san_pham_chi_tiet,
                                                                              dggct.phan_tram_giam_gia,
                                                                              dgg.ngay_bat_dau,
                                                                              dgg.ngay_ket_thuc
                                                                          FROM 
                                                                              dotGiamGiaChiTiet dggct
                                                                          JOIN 
                                                                              dotGiamGia dgg ON dggct.id_dot_giam_gia = dgg.ID
                                                                      ),
                                                                      HoaDonSauGiamGia AS (
                                                                          SELECT 									   
                                                                              h.id_khach_hang,  
                                                                              h.ma_hoa_don,
                                                                              h.ma_khach_hang,
                                                                              h.ten_khach_hang,
                                                                              SUM(
                                                                                  ISNULL(b.don_gia, 0) * 
                                                                                  (1 - ISNULL(giamGia.phan_tram_giam_gia, 0) / 100.0) * 
                                                                                  ISNULL(b.so_luong, 0)
                                                                              ) AS TienSauGiamDot,
                                                                              ISNULL(pg.phan_tram_giam, 0) AS phan_tram_giam_phieu,
                                                                              h.id_hoa_don
                                                                          FROM 
                                                                              HoaDonMoiNhat h
                                                                          JOIN 
                                                                              hoaDonChiTiet b ON b.id_hoa_don = h.id_hoa_don
                                                                          LEFT JOIN 
                                                                              sanPhamChiTiet spct ON b.id_san_pham_chi_tiet = spct.ID
                                                                          OUTER APPLY (
                                                                              SELECT TOP 1 gg.phan_tram_giam_gia
                                                                              FROM GiamGiaChiTiet gg
                                                                              WHERE gg.id_san_pham_chi_tiet = spct.ID
                                                                                AND gg.ngay_bat_dau <= h.created_date
                                                                                AND gg.ngay_ket_thuc >= h.created_date
                                                                              ORDER BY gg.ngay_bat_dau DESC
                                                                          ) AS giamGia
                                                                          LEFT JOIN PhieuGiamGiaKhachHang pgk ON h.id_phieu_giam_gia_khach_hang = pgk.ID
                                                                          LEFT JOIN PhieuGiamGia pg ON pgk.id_phieu_giam_gia = pg.ID
                                                                          WHERE 
                                                                              h.rn = 1 
                                                                          GROUP BY 
                                                                              h.ma_hoa_don, h.ma_khach_hang, h.ten_khach_hang, h.id_khach_hang, h.id_hoa_don, pg.phan_tram_giam
                                                                      )
                                                                      SELECT 								       
                                                                          id_khach_hang,
                                                                          ma_hoa_don,
                                                                          ma_khach_hang,
                                                                          ten_khach_hang,
                                                                          TienSauGiamDot,
                                                                          phan_tram_giam_phieu,
                                                                          CAST(TienSauGiamDot * (1 - phan_tram_giam_phieu / 100.0) AS FLOAT) AS Tien
                                                                      FROM 
                                                                          HoaDonSauGiamGia
                                                                      ORDER BY 
                                                                          Tien DESC;
              """; 
        return query(sql, new HoaDonMoiNhatMapperRepone());
    }

    @Override
    public List<HoaDonMoiNhatRespone> getAllTK(String ma) {
  String sql ="""
WITH HoaDonMoiNhat AS (
                                                          SELECT 
                                                              a.ID AS id_hoa_don,
                                                              a.ma_hoa_don,
                                                              a.id_khach_hang,
                                                              c.ma_khach_hang,
                                                              c.ten_khach_hang,
                                                              a.created_date,
                                                              a.id_phieu_giam_gia_khach_hang,
                                                              ROW_NUMBER() OVER (PARTITION BY a.id_khach_hang ORDER BY a.created_date DESC) AS rn
                                                          FROM 
                                                              hoaDon a
                                                          JOIN 
                                                              khachHang c ON a.id_khach_hang = c.ID
                                                      ),
                                                      GiamGiaChiTiet AS (
                                                          SELECT 
                                                              dggct.id_san_pham_chi_tiet,
                                                              dggct.phan_tram_giam_gia,
                                                              dgg.ngay_bat_dau,
                                                              dgg.ngay_ket_thuc
                                                          FROM 
                                                              dotGiamGiaChiTiet dggct
                                                          JOIN 
                                                              dotGiamGia dgg ON dggct.id_dot_giam_gia = dgg.ID
                                                      ),
                                                      HoaDonSauGiamGia AS (
                                                          SELECT 									   
                                                              h.id_khach_hang,  
                                                              h.ma_hoa_don,
                                                              h.ma_khach_hang,
                                                              h.ten_khach_hang,
                                                              SUM(
                                                                  ISNULL(b.don_gia, 0) * 
                                                                  (1 - ISNULL(giamGia.phan_tram_giam_gia, 0) / 100.0) * 
                                                                  ISNULL(b.so_luong, 0)
                                                              ) AS TienSauGiamDot,
                                                              ISNULL(pg.phan_tram_giam, 0) AS phan_tram_giam_phieu,
                                                              h.id_hoa_don
                                                          FROM 
                                                              HoaDonMoiNhat h
                                                          JOIN 
                                                              hoaDonChiTiet b ON b.id_hoa_don = h.id_hoa_don
                                                          LEFT JOIN 
                                                              sanPhamChiTiet spct ON b.id_san_pham_chi_tiet = spct.ID
                                                          OUTER APPLY (
                                                              SELECT TOP 1 gg.phan_tram_giam_gia
                                                              FROM GiamGiaChiTiet gg
                                                              WHERE gg.id_san_pham_chi_tiet = spct.ID
                                                                AND gg.ngay_bat_dau <= h.created_date
                                                                AND gg.ngay_ket_thuc >= h.created_date
                                                              ORDER BY gg.ngay_bat_dau DESC
                                                          ) AS giamGia
                                                          LEFT JOIN PhieuGiamGiaKhachHang pgk ON h.id_phieu_giam_gia_khach_hang = pgk.ID
                                                          LEFT JOIN PhieuGiamGia pg ON pgk.id_phieu_giam_gia = pg.ID
                                                          WHERE 
                                                              h.rn = 1 
                                                          GROUP BY 
                                                              h.ma_hoa_don, h.ma_khach_hang, h.ten_khach_hang, h.id_khach_hang, h.id_hoa_don, pg.phan_tram_giam
                                                      )
                                                      SELECT 								       
                                                          id_khach_hang,
                                                          ma_hoa_don,
                                                          ma_khach_hang,
                                                          ten_khach_hang,
                                                          TienSauGiamDot,
                                                          phan_tram_giam_phieu,
                                                          CAST(TienSauGiamDot * (1 - phan_tram_giam_phieu / 100.0) AS FLOAT) AS Tien
                                                      FROM 
                                                          HoaDonSauGiamGia
                   								   WHERE (ma_khach_hang LIKE ? or ten_khach_hang LIKE ? )
                                                      ORDER BY 
                                                          Tien DESC;
              
              """;
  return query(sql, new HoaDonMoiNhatMapperRepone(), "%" + ma + "%" , "%" + ma + "%" );
    }
    
}
