/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.SPCTResponseMapper;
import duan1.core.giamgia.response.SPCTResponseImpl;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SanPhamChiTietResponceImpl extends AbstractRepository<SPCTResponseImpl> implements duan1.core.giamgia.repository.SanPhamChiTietReponce {

    @Override
    public List<SPCTResponseImpl> getAll() {
        String sql = """
                     select ct.ID,
                     ct.ma_san_pham_chi_tiet, ct.ten_san_pham, ct.gia_nhap, ct.don_gia, ct.so_luong, ms.ten_mau_sac, kt.ten_kich_thuoc, cl.ten_chat_lieu, kd.ten_kieu_dang, ht.ten_hoa_tiet
                     from sanPhamChiTiet ct
                     join mauSac ms on ms.id = ct.id_mau_sac
                     join kichThuoc kt on kt.id = ct.id_kich_thuoc
                     join chatLieuVai cl on cl.id = ct.id_chat_lieu
                     join kieuDang kd on kd.id = ct.id_kieu_dang
                     join hoaTiet ht on ht.id = ct.id_hoa_tiet
                     join sanpham sp on sp.id = ct.id_san_pham
                     where ct.trang_thai = 0 and sp.trang_thai = 0
                     """;
        return query(sql, new SPCTResponseMapper());
    }

    @Override
    public List<SPCTResponseImpl> getChiTietByMaSanPham(String maSanPham) {
        String sql = """
                    select
                    ct.ma_san_pham_chi_tiet, ct.ten_san_pham, ct.gia_nhap, ct.don_gia, ct.so_luong, ms.ten_mau_sac, kt.ten_kich_thuoc, cl.ten_chat_lieu, kd.ten_kieu_dang, ht.ten_hoa_tiet
                    from sanPhamChiTiet ct
                    join mauSac ms on ms.id = ct.id_mau_sac
                    join kichThuoc kt on kt.id = ct.id_kich_thuoc
                    join chatLieuVai cl on cl.id = ct.id_chat_lieu
                    join kieuDang kd on kd.id = ct.id_kieu_dang
                    join hoaTiet ht on ht.id = ct.id_hoa_tiet
                     join sanpham sp on sp.id = ct.id_san_pham
                     where (sp.ma_san_pham = ? or ? is null) and ct.trang_thai = 0 
                     order by ma_san_pham_chi_tiet
                     """;
        return query(sql, new SPCTResponseMapper(), maSanPham, maSanPham);
    }

    @Override
    public List<SPCTResponseImpl> getChiTietByThuocTinh(String ma, String hoaTiet, String kieuDang, String chatLieu, String kichThuoc, String mauSac) {
        String sql = """
                    select
                        ct.ma_san_pham_chi_tiet, ct.ten_san_pham, ct.gia_nhap, ct.don_gia, ct.so_luong, ms.ten_mau_sac, kt.ten_kich_thuoc, cl.ten_chat_lieu, kd.ten_kieu_dang, ht.ten_hoa_tiet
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
                    order by ma_san_pham_chi_tiet
                     """;

        return query(sql, new SPCTResponseMapper(), "%" + ma + "%", ma,
                "%" + hoaTiet + "%", hoaTiet, // Cho id_hoa_tiet
                "%" + kieuDang + "%", kieuDang, // Cho id_kieu_dang
                "%" + chatLieu + "%", chatLieu, // Cho id_chat_lieu
                "%" + kichThuoc + "%", kichThuoc, // Cho id_kich_thuoc
                "%" + mauSac + "%", mauSac // Cho id_mau_sac
        );
    }


}
