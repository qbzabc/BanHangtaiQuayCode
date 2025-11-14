/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.hoadon.repository.impl;

import duan1.config.DBConnect;
import duan1.entity.HoaDon;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.sql.ResultSet;
import java.util.List;
import duan1.core.hoadon.repository.IHoaDonRepository;
import duan1.core.hoadon.repository.base.AbstractRepository;
import duan1.core.hoadon.repository.base.RowMapper;
import duan1.core.hoadon.repository.mapper.mapperEntity.HoaDonMapper;
import duan1.core.hoadon.response.HoaDonResponse;
import duan1.core.hoadon.service.impl.HoaDonCTServiceImpl;
import java.sql.SQLException;

/**
 *
 * @author ADMIN
 */
public class HoaDonRepositoryImpl extends AbstractRepository<HoaDonResponse> implements IHoaDonRepository {

    @Override
    public List<HoaDonResponse> getAll() {
        String sql = """
                       SELECT 
                            hd.ma_hoa_don,
                            nv.ma_nhan_vien,
                            kh.ten_khach_hang,
                            hd.ngay_thanh_toan,
                            kh.so_dien_thoai,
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
                            hd.tinh_trang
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
                        GROUP BY 
                            hd.ma_hoa_don, nv.ma_nhan_vien, kh.ten_khach_hang, hd.ngay_thanh_toan, 
                            kh.so_dien_thoai, pg.phan_tram_giam, hd.tinh_trang
                       ORDER BY hd.ngay_thanh_toan DESC;
                     """;

        return query(sql, new HoaDonMapper());
    }

    @Override
    public List<HoaDonResponse> searchTheoMaHoacTen(String maCanTim) {
        String sql = """
                      SELECT 
                            hd.ma_hoa_don,
                            nv.ma_nhan_vien,
                            kh.ten_khach_hang,
                            hd.ngay_thanh_toan,
                            kh.so_dien_thoai,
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
                            hd.tinh_trang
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
                        WHERE hd.ma_hoa_don LIKE ? OR sp.ten_san_pham LIKE ?
                        GROUP BY 
                            hd.ma_hoa_don, nv.ma_nhan_vien, kh.ten_khach_hang, hd.ngay_thanh_toan, 
                            kh.so_dien_thoai, pg.phan_tram_giam, hd.tinh_trang 
                     ORDER BY hd.ngay_thanh_toan DESC;
                         
                     """;

        return query(sql, new HoaDonMapper(), "%" + maCanTim.trim() + "%", "%" + maCanTim.trim() + "%");
    }

    @Override
    public List<HoaDonResponse> searchTheoNgay(String ngayBatDau, String ngayKetThuc) {
        String sql = """
                     SELECT 
                        hd.ma_hoa_don,
                        nv.ma_nhan_vien,
                        kh.ten_khach_hang,
                        hd.ngay_thanh_toan,
                        kh.so_dien_thoai,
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
                        hd.tinh_trang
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
                    WHERE hd.ngay_thanh_toan BETWEEN ? AND ?
                    GROUP BY 
                        hd.ma_hoa_don, nv.ma_nhan_vien, kh.ten_khach_hang, hd.ngay_thanh_toan, 
                        kh.so_dien_thoai, pg.phan_tram_giam, hd.tinh_trang
                     ORDER BY hd.ngay_thanh_toan DESC;
                     """;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            long startMillis = sdf.parse(ngayBatDau).getTime();
            long endMillis = sdf.parse(ngayKetThuc).getTime() + (24 * 60 * 60 * 1000 - 1);
            return query(sql, new HoaDonMapper(), startMillis, endMillis);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public List<HoaDonResponse> locTheoTrangThai(String trangThai) {
        int trangThaiInt = HoaDonCTServiceImpl.convertTrangThai(trangThai);
        String sql;
        Object[] params;

        if (trangThaiInt == -1) {
            sql = """
                  SELECT 
                        hd.ma_hoa_don,
                        nv.ma_nhan_vien,
                        kh.ten_khach_hang,
                        hd.ngay_thanh_toan,
                        kh.so_dien_thoai,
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
                        hd.tinh_trang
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
                    GROUP BY 
                        hd.ma_hoa_don, nv.ma_nhan_vien, kh.ten_khach_hang, hd.ngay_thanh_toan, 
                        kh.so_dien_thoai, pg.phan_tram_giam, hd.tinh_trang  
                       ORDER BY hd.ngay_thanh_toan DESC;
                  """;
            params = null;
        } else if (trangThaiInt == 0 || trangThaiInt == 1) {
            sql = """
                SELECT 
                    hd.ma_hoa_don,
                    nv.ma_nhan_vien,
                    kh.ten_khach_hang,
                    hd.ngay_thanh_toan,
                    kh.so_dien_thoai,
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
                    hd.tinh_trang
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
                WHERE hd.tinh_trang = ?
                GROUP BY 
                    hd.ma_hoa_don, nv.ma_nhan_vien, kh.ten_khach_hang, hd.ngay_thanh_toan, 
                    kh.so_dien_thoai, pg.phan_tram_giam, hd.tinh_trang
                  ORDER BY hd.ngay_thanh_toan DESC;
        """;
            params = new Object[]{trangThaiInt};
        } else {
            sql = """
                    SELECT 
                        hd.ma_hoa_don,
                        nv.ma_nhan_vien,
                        kh.ten_khach_hang,
                        hd.ngay_thanh_toan,
                        kh.so_dien_thoai,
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
                        hd.tinh_trang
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
                    WHERE kh.ten_khach_hang IS NULL
                    GROUP BY 
                        hd.ma_hoa_don, nv.ma_nhan_vien, kh.ten_khach_hang, hd.ngay_thanh_toan, 
                        kh.so_dien_thoai, pg.phan_tram_giam, hd.tinh_trang
                  ORDER BY hd.ngay_thanh_toan DESC;
        """;
            params = null;
        }
        return query(sql, new HoaDonMapper(), params);
    }

    @Override
    public List<HoaDonResponse> serchTheoSdt(String sdtCanTim) {
        String sql = """                     
                   SELECT 
                        hd.ma_hoa_don,
                        nv.ma_nhan_vien,
                        kh.ten_khach_hang,
                        hd.ngay_thanh_toan,
                        kh.so_dien_thoai,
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
                        hd.tinh_trang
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
                    WHERE kh.so_dien_thoai LIKE ?
                    GROUP BY 
                        hd.ma_hoa_don, nv.ma_nhan_vien, kh.ten_khach_hang, hd.ngay_thanh_toan, 
                        kh.so_dien_thoai, pg.phan_tram_giam, hd.tinh_trang
                     ORDER BY hd.ngay_thanh_toan DESC;
                     """;
        return query(sql, new HoaDonMapper(), "%" + sdtCanTim + "%");
    }

    @Override
    public List<HoaDonResponse> phanTrang(int page, int limit) {
        int offset = (page - 1) * limit;
        String sql = """
                     SELECT 
                        hd.ma_hoa_don,
                        nv.ma_nhan_vien,
                        kh.ten_khach_hang,
                        hd.ngay_thanh_toan,
                        kh.so_dien_thoai,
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
                        hd.tinh_trang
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
                    GROUP BY 
                            hd.ma_hoa_don, nv.ma_nhan_vien, kh.ten_khach_hang, hd.ngay_thanh_toan, 
                            kh.so_dien_thoai, pg.phan_tram_giam, hd.tinh_trang
                        ORDER BY hd.ngay_thanh_toan DESC, hd.ma_hoa_don
                        OFFSET ? ROWS FETCH NEXT ? ROWS ONLY;  
                     """;
        return query(sql, new HoaDonMapper(), offset, limit);
    }
 

    @Override
    public int demTongSohoaDon() {
            String sql = "SELECT COUNT(*) FROM hoaDon";
       List<Integer> ketQua = query(sql, new RowMapper<Integer>() {
        @Override
        public Integer mapRow(ResultSet rs) {
            try {
                return rs.getInt(1);
            } catch (SQLException e) {
                e.printStackTrace();
                return 0;
            }
        }
    });
    return ketQua.isEmpty() ? 0 : ketQua.get(0);
    }
}   
