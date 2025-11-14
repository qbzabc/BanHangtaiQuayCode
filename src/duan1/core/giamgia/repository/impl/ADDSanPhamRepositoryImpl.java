/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.core.giamgia.repository.ADDSanPhamRepository;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.AddSanPhamMapperRepome;
import duan1.core.giamgia.response.AddSPRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class ADDSanPhamRepositoryImpl extends AbstractRepository<AddSPRespone> implements ADDSanPhamRepository{

    @Override
    public List<AddSPRespone> getAll(String ma) {
        String sql="""
                   select a.ma_dot_giam_gia_chi_tiet,c.ma_dot_giam_gia,c.ten_dot_giam_gia,b.ten_san_pham,a.phan_tram_giam_gia
                   from dotGiamGiaChiTiet a
                   join sanPhamChiTiet b on a.id_san_pham_chi_tiet=b.ID
                   join dotGiamGia c on c.ID=a.id_dot_giam_gia
                   join mauSac d on d.ID=b.id_mau_sac
                   join kichThuoc e on e.ID=b.id_kich_thuoc
                   join kieuDang f on f.ID=b.id_kieu_dang
                   join chatLieuVai g on g.ID=b.id_chat_lieu
                   join hoaTiet h on h.ID=b.id_hoa_tiet
                   where c.ma_dot_giam_gia = ? AND a.trang_thai=0
                  ORDER BY a.created_date DESC;
                   
                   """;
        return query(sql,new AddSanPhamMapperRepome(),ma);
    }


    @Override
    public List<AddSPRespone> getAllPhanTam(String phanTram,String maDotGiamGia) {
       String sql="""
                   select a.ma_dot_giam_gia_chi_tiet,c.ma_dot_giam_gia,c.ten_dot_giam_gia,b.ten_san_pham,a.phan_tram_giam_gia
                   from dotGiamGiaChiTiet a
                   join sanPhamChiTiet b on a.id_san_pham_chi_tiet=b.ID
                   join dotGiamGia c on c.ID=a.id_dot_giam_gia
                   join mauSac d on d.ID=b.id_mau_sac
                   join kichThuoc e on e.ID=b.id_kich_thuoc
                   join kieuDang f on f.ID=b.id_kieu_dang
                   join chatLieuVai g on g.ID=b.id_chat_lieu
                   join hoaTiet h on h.ID=b.id_hoa_tiet
                   where a.phan_tram_giam_gia = ? AND c.ma_dot_giam_gia=? AND a.trang_thai=0
                   ORDER BY a.created_date DESC;
                   
                   """;
    return query(sql, new AddSanPhamMapperRepome(), phanTram,maDotGiamGia);
    
}

    @Override
    public List<AddSPRespone> getAllTK(String ma,String timKiem) {
     String sql="""
                      select    a.ma_dot_giam_gia_chi_tiet, c.ma_dot_giam_gia,c.ten_dot_giam_gia,b.ten_san_pham,a.phan_tram_giam_gia
                                   from dotGiamGiaChiTiet a
                                   join sanPhamChiTiet b on a.id_san_pham_chi_tiet=b.ID
                                   join dotGiamGia c on c.ID=a.id_dot_giam_gia
                                   join mauSac d on d.ID=b.id_mau_sac
                                   join kichThuoc e on e.ID=b.id_kich_thuoc
                                   join kieuDang f on f.ID=b.id_kieu_dang
                                   join chatLieuVai g on g.ID=b.id_chat_lieu
                                   join hoaTiet h on h.ID=b.id_hoa_tiet
                                   where c.ma_dot_giam_gia = ?
                                   AND ( c.ten_dot_giam_gia LIKE ? 
                                        or c.ma_dot_giam_gia LIKE ?
                                        or b.ten_san_pham LIKE ?
                                        or a.phan_tram_giam_gia LIKE ? )
                 ORDER BY a.created_date DESC;
                                
                """;
     return query(sql, new AddSanPhamMapperRepome(), ma,"%" + timKiem + "%","%" + timKiem + "%","%" + timKiem + "%","%" + timKiem + "%");
    }
}
