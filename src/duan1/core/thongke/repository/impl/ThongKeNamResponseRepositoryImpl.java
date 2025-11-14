/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.thongke.repository.impl;

import duan1.core.sanpham.repository.base.AbstractRepository;
import java.util.List;
import duan1.core.thongke.repository.ThongKeNamResponseRepository;
import duan1.core.thongke.repository.mapper.NamMapper;
import duan1.core.thongke.repository.mapper.ThongKeNamResponseMapper;
import duan1.core.thongke.repository.mapper.TongBanGhiMapper;
import duan1.core.thongke.repository.mapper.TongDoanhThuMapper;
import duan1.core.thongke.response.ThongKeResponse;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

/**
 *
 * @author vuongdactai
 */
public class ThongKeNamResponseRepositoryImpl extends AbstractRepository<ThongKeResponse> implements ThongKeNamResponseRepository {

    @Override
    public List<ThongKeResponse> getNam() {
        String sql = """
                     SELECT DISTINCT
                         YEAR(DATEADD(SECOND, ngay_thanh_toan / 1000, '1970-01-01')) AS nam
                     FROM
                         hoadon
                     """;
        return query(sql, new NamMapper());
    }

    @Override
    public List<ThongKeResponse> timKiemTenSP(long bd, long kt, String tenSP, int page, int pageSize) {
        String sql = """
                    WITH TongTienHoaDon
                    AS
                    (
                        SELECT
                            hd.id AS id_hoa_don,
                            SUM(
                                hdct.don_gia * (1 - COALESCE(dggct.phan_tram_giam_gia, 0)/100.0) * hdct.so_luong
                            ) AS tong_tien_truoc_pgg
                        FROM hoaDonChiTiet hdct
                        JOIN sanPhamChiTiet spct ON hdct.id_san_pham_chi_tiet = spct.id
                        JOIN hoaDon hd ON hdct.id_hoa_don = hd.id
                        LEFT JOIN dotGiamGiaChiTiet dggct ON dggct.id_san_pham_chi_tiet = spct.id
                        LEFT JOIN dotGiamGia dgg ON dgg.id = dggct.id_dot_giam_gia
                            AND dgg.ngay_bat_dau < hd.ngay_thanh_toan AND hd.ngay_thanh_toan < dgg.ngay_ket_thuc
                        WHERE hd.tinh_trang = 0
                        GROUP BY hd.id
                    )

                    SELECT DISTINCT
                        spct.ten_san_pham,
                        SUM(hdct.so_luong) AS tong_so_luong,
                        SUM(
                            CASE
                                WHEN pgg.phan_tram_giam IS NOT NULL
                                AND COALESCE(tthd.tong_tien_truoc_pgg, 0) >= COALESCE(pgg.dieu_kien_kich_hoat, 0)
                                THEN 
                                    hdct.don_gia * (1 - COALESCE(dggct.phan_tram_giam_gia, 0)/100.0) * hdct.so_luong
                                    * (1 - pgg.phan_tram_giam / 100.0)
                                ELSE 
                                    hdct.don_gia * (1 - COALESCE(dggct.phan_tram_giam_gia, 0)/100.0) * hdct.so_luong
                            END
                        ) AS tong_doanh_thu
                    FROM hoaDonChiTiet hdct
                        JOIN sanPhamChiTiet spct ON hdct.id_san_pham_chi_tiet = spct.id
                        JOIN hoaDon hd ON hdct.id_hoa_don = hd.id
                        LEFT JOIN (
                            SELECT id_san_pham_chi_tiet, id_dot_giam_gia, phan_tram_giam_gia
                            FROM dotGiamGiaChiTiet
                            WHERE id IN (
                                SELECT TOP 1 id
                                FROM dotGiamGiaChiTiet dggct2
                                WHERE dggct2.id_san_pham_chi_tiet = dotGiamGiaChiTiet.id_san_pham_chi_tiet
                                ORDER by created_date DESC
                            )
                        ) dggct ON dggct.id_san_pham_chi_tiet = spct.id
                        LEFT JOIN dotGiamGia dgg ON dgg.id = dggct.id_dot_giam_gia
                            AND dgg.ngay_bat_dau < hd.ngay_thanh_toan AND hd.ngay_thanh_toan < dgg.ngay_ket_thuc
                        LEFT JOIN phieuGiamGia pgg ON pgg.id = hd.id_phieu_giam_gia
                            AND pgg.ngay_bat_dau < hd.ngay_thanh_toan AND hd.ngay_thanh_toan < pgg.ngay_ket_thuc
                        LEFT JOIN TongTienHoaDon tthd ON tthd.id_hoa_don = hd.id
                    WHERE
                        hd.ngay_thanh_toan between ? and ?
                        AND hd.tinh_trang = 0
                        AND (ten_san_pham like ? or ? is null)
                    GROUP BY 
                        spct.ten_san_pham
                    ORDER BY tong_doanh_thu DESC
                    OFFSET ((? - 1) * ?) ROWS
                    FETCH NEXT ? ROWS ONLY
                    """;

        return query(sql, new ThongKeNamResponseMapper(), bd, kt, "%" + tenSP + "%", tenSP, page, pageSize, pageSize);
    }

    @Override
    public List<ThongKeResponse> getAll(long bd, long kt, String timKiem, String sx, int page, int pageSize) {
        String sql = """
                        WITH TongTienHoaDon
                        AS
                        (
                            SELECT
                                hd.id AS id_hoa_don,
                                SUM(
                                    hdct.don_gia * (1 - COALESCE(dggct.phan_tram_giam_gia, 0)/100.0) * hdct.so_luong
                                ) AS tong_tien_truoc_pgg
                            FROM hoaDonChiTiet hdct
                            JOIN sanPhamChiTiet spct ON hdct.id_san_pham_chi_tiet = spct.id
                            JOIN hoaDon hd ON hdct.id_hoa_don = hd.id
                            LEFT JOIN dotGiamGiaChiTiet dggct ON dggct.id_san_pham_chi_tiet = spct.id
                            LEFT JOIN dotGiamGia dgg ON dgg.id = dggct.id_dot_giam_gia
                                AND dgg.ngay_bat_dau < hd.ngay_thanh_toan AND hd.ngay_thanh_toan < dgg.ngay_ket_thuc
                            WHERE hd.tinh_trang = 1
                            GROUP BY hd.id
                        )
                        
                        SELECT DISTINCT
                            spct.ten_san_pham,
                            SUM(hdct.so_luong) AS tong_so_luong,
                            SUM(
                                CASE
                                    WHEN pgg.phan_tram_giam IS NOT NULL
                                    AND COALESCE(tthd.tong_tien_truoc_pgg, 0) >= COALESCE(pgg.dieu_kien_kich_hoat, 0)
                                    THEN 
                                        hdct.don_gia * (1 - COALESCE(dggct.phan_tram_giam_gia, 0)/100.0) * hdct.so_luong
                                        * (1 - pgg.phan_tram_giam / 100.0)
                                    ELSE 
                                        hdct.don_gia * (1 - COALESCE(dggct.phan_tram_giam_gia, 0)/100.0) * hdct.so_luong
                                END
                            ) AS tong_doanh_thu
                        FROM hoaDonChiTiet hdct
                            JOIN sanPhamChiTiet spct ON hdct.id_san_pham_chi_tiet = spct.id
                            JOIN hoaDon hd ON hdct.id_hoa_don = hd.id
                            LEFT JOIN (
                                SELECT id_san_pham_chi_tiet, id_dot_giam_gia, phan_tram_giam_gia
                                FROM dotGiamGiaChiTiet
                                WHERE id IN (
                                    SELECT TOP 1 id
                                    FROM dotGiamGiaChiTiet dggct2
                                    WHERE dggct2.id_san_pham_chi_tiet = dotGiamGiaChiTiet.id_san_pham_chi_tiet
                                    ORDER by created_date DESC
                                )
                            ) dggct ON dggct.id_san_pham_chi_tiet = spct.id
                            LEFT JOIN dotGiamGia dgg ON dgg.id = dggct.id_dot_giam_gia
                                AND dgg.ngay_bat_dau < hd.ngay_thanh_toan AND hd.ngay_thanh_toan < dgg.ngay_ket_thuc
                            LEFT JOIN PhieuGiamGiaKhachHang pggkh ON pggkh.ID = hd.id_phieu_giam_gia_khach_hang
                            LEFT JOIN phieuGiamGia pgg ON pgg.id = pggkh.id_phieu_giam_gia
                                AND pgg.ngay_bat_dau < hd.ngay_thanh_toan AND hd.ngay_thanh_toan < pgg.ngay_ket_thuc
                            LEFT JOIN TongTienHoaDon tthd ON tthd.id_hoa_don = hd.id
                        WHERE
                            hd.ngay_thanh_toan between ? and ?
                            AND ten_san_pham like ?
                            AND hd.tinh_trang = 1
                        GROUP BY 
                            spct.ten_san_pham
                        ORDER BY %s DESC
                        OFFSET ((? - 1) * ?) ROWS
                        FETCH NEXT ? ROWS ONLY""".formatted(sx);

        return query(sql, new ThongKeNamResponseMapper(), bd, kt, "%" + timKiem + "%", page, pageSize, pageSize);

    }

    @Override
    public List<ThongKeResponse> getTongDoangThu(long bd, long kt) {
        String sql = """
                     WITH TongTienHoaDon
                    AS
                    (
                        SELECT
                            hd.id AS id_hoa_don,
                            SUM(
                                hdct.don_gia * (1 - COALESCE(dggct.phan_tram_giam_gia, 0)/100.0) * hdct.so_luong
                            ) AS tong_tien_truoc_pgg
                        FROM hoaDonChiTiet hdct
                        JOIN sanPhamChiTiet spct ON hdct.id_san_pham_chi_tiet = spct.id
                        JOIN hoaDon hd ON hdct.id_hoa_don = hd.id
                        LEFT JOIN dotGiamGiaChiTiet dggct ON dggct.id_san_pham_chi_tiet = spct.id
                        LEFT JOIN dotGiamGia dgg ON dgg.id = dggct.id_dot_giam_gia
                            AND dgg.ngay_bat_dau < hd.ngay_thanh_toan AND hd.ngay_thanh_toan < dgg.ngay_ket_thuc
                        WHERE hd.tinh_trang = 1
                        GROUP BY hd.id
                    )
                    
                    SELECT DISTINCT
                        SUM(
                            CASE
                                WHEN pgg.phan_tram_giam IS NOT NULL
                                AND COALESCE(tthd.tong_tien_truoc_pgg, 0) >= COALESCE(pgg.dieu_kien_kich_hoat, 0)
                                THEN 
                                    hdct.don_gia * (1 - COALESCE(dggct.phan_tram_giam_gia, 0)/100.0) * hdct.so_luong
                                    * (1 - pgg.phan_tram_giam / 100.0)
                                ELSE 
                                    hdct.don_gia * (1 - COALESCE(dggct.phan_tram_giam_gia, 0)/100.0) * hdct.so_luong
                            END
                        ) AS tong_doanh_thu
                    FROM hoaDonChiTiet hdct
                        JOIN sanPhamChiTiet spct ON hdct.id_san_pham_chi_tiet = spct.id
                        JOIN hoaDon hd ON hdct.id_hoa_don = hd.id
                        LEFT JOIN (
                            SELECT id_san_pham_chi_tiet, id_dot_giam_gia, phan_tram_giam_gia
                            FROM dotGiamGiaChiTiet
                            WHERE id IN (
                                SELECT TOP 1 id
                                FROM dotGiamGiaChiTiet dggct2
                                WHERE dggct2.id_san_pham_chi_tiet = dotGiamGiaChiTiet.id_san_pham_chi_tiet
                                ORDER by created_date DESC
                            )
                        ) dggct ON dggct.id_san_pham_chi_tiet = spct.id
                        LEFT JOIN dotGiamGia dgg ON dgg.id = dggct.id_dot_giam_gia
                            AND dgg.ngay_bat_dau < hd.ngay_thanh_toan AND hd.ngay_thanh_toan < dgg.ngay_ket_thuc
                        LEFT JOIN PhieuGiamGiaKhachHang pggkh ON pggkh.ID = hd.id_phieu_giam_gia_khach_hang
                        LEFT JOIN phieuGiamGia pgg ON pgg.id = pggkh.id_phieu_giam_gia
                            AND pgg.ngay_bat_dau < hd.ngay_thanh_toan AND hd.ngay_thanh_toan < pgg.ngay_ket_thuc
                        LEFT JOIN TongTienHoaDon tthd ON tthd.id_hoa_don = hd.id
                    WHERE
                        hd.ngay_thanh_toan between ? AND ?
                        AND hd.tinh_trang = 1
                    ORDER BY tong_doanh_thu DESC;
                     """;

        return query(sql, new TongDoanhThuMapper(), bd, kt);
    }

    @Override
    public List<ThongKeResponse> getTongBanGhi(long bd, long kt, String timKiem) {
        String sql = """
                    SELECT COUNT(DISTINCT spct.id) AS tong_ban_ghi
                    FROM hoaDonChiTiet hdct
                        JOIN sanPhamChiTiet spct ON hdct.id_san_pham_chi_tiet = spct.id
                        JOIN hoaDon hd ON hdct.id_hoa_don = hd.id
                    WHERE
                        hd.ngay_thanh_toan BETWEEN ? AND ?
                        AND (ten_san_pham like ? or ? is null)
                        AND hd.tinh_trang = 1;
                    """;

        return query(sql, new TongBanGhiMapper(), bd, kt, "%" + timKiem + "%", timKiem);
    }

    private static long[] getYear(int year) {
        LocalDateTime startOfYear = LocalDateTime.of(year, 1, 1, 0, 0, 0, 0);
        long startTimestamp = startOfYear.toInstant(ZoneOffset.UTC).toEpochMilli();

        LocalDateTime endOfYear = LocalDateTime.of(year, 12, 31, 23, 59, 59, 999_999_999);
        long endTimestamp = endOfYear.toInstant(ZoneOffset.UTC).toEpochMilli();

        return new long[]{startTimestamp, endTimestamp};
    }

    private static long[] getMonth(int year, int month) {
        LocalDateTime startOfMonth = LocalDateTime.of(year, month, 1, 0, 0, 0, 0);
        long startTimestamp = startOfMonth.toInstant(ZoneOffset.UTC).toEpochMilli();

        LocalDateTime endOfMonth = startOfMonth.plusMonths(1).minusNanos(1);
        long endTimestamp = endOfMonth.toInstant(ZoneOffset.UTC).toEpochMilli();

        return new long[]{startTimestamp, endTimestamp};
    }

    public static void main(String[] args) {
        long[] nam = getYear(2025);
        System.out.println(nam[0]);
        System.out.println(nam[1]);

    }
}
