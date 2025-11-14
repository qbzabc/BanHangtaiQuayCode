/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.impl;

import duan1.core.sanpham.repository.mapper.mapperReponse.TongBanGhiSPCTMapper;
import duan1.core.sanpham.repository.base.AbstractRepository;
import duan1.core.sanpham.repository.mapper.mapperReponse.SPCTResponseMapper;
import duan1.core.sanpham.response.SPCTResponse;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SanPhamChiTietResponceImpl extends AbstractRepository<SPCTResponse> implements duan1.core.sanpham.repository.SanPhamChiTietReponce {

    @Override
    public List<SPCTResponse> getAll() {
        String sql = """
                     select
                     sp.id,ct.ma_san_pham_chi_tiet, ct.ten_san_pham, ct.gia_nhap, ct.don_gia, ct.so_luong, ms.ten_mau_sac, kt.ten_kich_thuoc, cl.ten_chat_lieu, kd.ten_kieu_dang, ht.ten_hoa_tiet, ct.trang_thai,ct.created_date
                     from sanPhamChiTiet ct
                     join mauSac ms on ms.id = ct.id_mau_sac
                     join kichThuoc kt on kt.id = ct.id_kich_thuoc
                     join chatLieuVai cl on cl.id = ct.id_chat_lieu
                     join kieuDang kd on kd.id = ct.id_kieu_dang
                     join hoaTiet ht on ht.id = ct.id_hoa_tiet
                     join sanpham sp on sp.id = ct.id_san_pham
                     order by ct.created_date  DESC
                     """;
        return query(sql, new SPCTResponseMapper());
    }

    @Override
    public List<SPCTResponse> getChiTietByMaSanPham(String maSanPham) {
        String sql = """
                    select
                    ct.ma_san_pham_chi_tiet, ct.ten_san_pham, ct.gia_nhap, ct.don_gia, ct.so_luong, ms.ten_mau_sac, kt.ten_kich_thuoc, cl.ten_chat_lieu, kd.ten_kieu_dang, ht.ten_hoa_tiet, ct.trang_thai,ct.created_date
                    from sanPhamChiTiet ct
                    join mauSac ms on ms.id = ct.id_mau_sac
                    join kichThuoc kt on kt.id = ct.id_kich_thuoc
                    join chatLieuVai cl on cl.id = ct.id_chat_lieu
                    join kieuDang kd on kd.id = ct.id_kieu_dang
                    join hoaTiet ht on ht.id = ct.id_hoa_tiet
                     join sanpham sp on sp.id = ct.id_san_pham
                     where (sp.ma_san_pham = ? or ? is null)
                     order by ct.created_date  DESC
                     """;
        return query(sql, new SPCTResponseMapper(), maSanPham, maSanPham);
    }

    @Override
    public List<SPCTResponse> getChiTietByThuocTinh(String ma, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac) {
        String sql = """
                    select
                        ct.ma_san_pham_chi_tiet, ct.ten_san_pham, ct.gia_nhap, ct.don_gia, ct.so_luong, ms.ten_mau_sac, kt.ten_kich_thuoc, cl.ten_chat_lieu, kd.ten_kieu_dang, ht.ten_hoa_tiet, ct.trang_thai, ct.created_date
                    from sanPhamChiTiet ct
                    join mauSac ms on ms.id = ct.id_mau_sac
                    join kichThuoc kt on kt.id = ct.id_kich_thuoc
                    join chatLieuVai cl on cl.id = ct.id_chat_lieu
                    join kieuDang kd on kd.id = ct.id_kieu_dang
                    join hoaTiet ht on ht.id = ct.id_hoa_tiet
                    join sanpham sp on sp.id = ct.id_san_pham
                    where
                        (sp.ma_san_pham like ? or ? is null) AND ct.trang_thai = 0 
                        AND (ct.id_hoa_tiet like ? or ? is null)
                        AND (ct.id_kieu_dang like ? or ? is null)
                        AND (ct.id_chat_lieu like ? or ? is null)
                        AND (ct.id_kich_thuoc like ? or ? is null)
                        AND (ct.id_mau_sac like ? or ? is null)
                     order by ct.created_date  DESC
                     """;

        return query(sql, new SPCTResponseMapper(), "%" + ma + "%", ma,
                "%" + hoaTiet + "%", hoaTiet,
                "%" + kieuDang + "%", kieuDang,
                "%" + chatLieu + "%", chatLieu,
                "%" + kichThuoc + "%", kichThuoc,
                "%" + mauSac + "%", mauSac
        );
    }

    @Override
    public List<SPCTResponse> getChiTietByAll(String maSanPham, boolean trangThai, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac, int page, int pageSize) {
        String sql = """
                    select
                        ct.ma_san_pham_chi_tiet, ct.ten_san_pham, ct.gia_nhap, ct.don_gia, ct.so_luong, ms.ten_mau_sac, kt.ten_kich_thuoc, cl.ten_chat_lieu, kd.ten_kieu_dang, ht.ten_hoa_tiet, ct.trang_thai, ct.created_date
                    from sanPhamChiTiet ct
                    join mauSac ms on ms.id = ct.id_mau_sac
                    join kichThuoc kt on kt.id = ct.id_kich_thuoc
                    join chatLieuVai cl on cl.id = ct.id_chat_lieu
                    join kieuDang kd on kd.id = ct.id_kieu_dang
                    join hoaTiet ht on ht.id = ct.id_hoa_tiet
                    join sanpham sp on sp.id = ct.id_san_pham
                    where
                        (sp.ma_san_pham like ? or ? is null) AND ct.trang_thai = ?
                        AND (ct.id_hoa_tiet like ? or ? is null)
                        AND (ct.id_kieu_dang like ? or ? is null)
                        AND (ct.id_chat_lieu like ? or ? is null)
                        AND (ct.id_kich_thuoc like ? or ? is null)
                        AND (ct.id_mau_sac like ? or ? is null)
                    order by ct.created_date  DESC
                    OFFSET ((? - 1) * ?) ROWS
                    FETCH NEXT ? ROWS ONLY
                     """;
        return query(sql, new SPCTResponseMapper(), "%" + maSanPham + "%", maSanPham,
                trangThai,
                "%" + hoaTiet + "%", hoaTiet,
                "%" + kieuDang + "%", kieuDang,
                "%" + chatLieu + "%", chatLieu,
                "%" + kichThuoc + "%", kichThuoc,
                "%" + mauSac + "%", mauSac,
                page, pageSize, pageSize
        );
    }

    @Override
    public List<SPCTResponse> getTongBanGhi(String maSanPham, boolean trangThai, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac) {

        String sql = """
                    select
                        count(id) as tong_ban_ghi
                    from sanPhamChiTiet
                    where
                        (id_san_pham like ? or ? is null) AND trang_thai = ?
                        AND (id_hoa_tiet like ? or ? is null)
                        AND (id_kieu_dang like ? or ? is null)
                        AND (id_chat_lieu like ? or ? is null)
                        AND (id_kich_thuoc like ? or ? is null)
                        AND (id_mau_sac like ? or ? is null)
                     """;
        return query(sql, new TongBanGhiSPCTMapper(), "%" + maSanPham + "%", maSanPham,
                trangThai,
                "%" + hoaTiet + "%", hoaTiet,
                "%" + kieuDang + "%", kieuDang,
                "%" + chatLieu + "%", chatLieu,
                "%" + kichThuoc + "%", kichThuoc,
                "%" + mauSac + "%", mauSac
        );
    }

}
