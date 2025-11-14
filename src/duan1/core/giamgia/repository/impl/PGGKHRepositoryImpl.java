/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.core.giamgia.repository.PGGKHRepository;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.PGGKHMapperRepone;
import duan1.core.giamgia.response.PhieuGiamGiaKhachHangRepone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class PGGKHRepositoryImpl extends AbstractRepository<PhieuGiamGiaKhachHangRepone> implements PGGKHRepository {

    @Override
    public List<PhieuGiamGiaKhachHangRepone> getAll() {
        String sql = """
                select a.ma_phieu_giam_gia_khach_hang,c.ma_khach_hang,c.ten_khach_hang,b.phan_tram_giam,a.da_ap_ma,a.created_date
                from PhieuGiamGiaKhachHang a
                join PhieuGiamGia b on a.id_phieu_giam_gia=b.ID
                join khachHang c on c.ID=a.id_khach_hang
                where a.trang_thai=0 
              """;
        return query(sql, new PGGKHMapperRepone());
    }

    @Override
    public List<PhieuGiamGiaKhachHangRepone> getAllTimKiem(String ma) {
        String sql = """
                     select a.ma_phieu_giam_gia_khach_hang,c.ma_khach_hang,c.ten_khach_hang,b.phan_tram_giam,a.da_ap_ma,a.created_date
                                    from PhieuGiamGiaKhachHang a
                                    join PhieuGiamGia b on a.id_phieu_giam_gia=b.ID
                                    join khachHang c on c.ID=a.id_khach_hang
                                    where a.trang_thai=0 
                                    AND ( c.ma_khach_hang LIKE ?
                                       or c.ten_khach_hang LIKE ?
                                       or b.phan_tram_giam LIKE ?  )
                    """;
        return query(sql, new PGGKHMapperRepone(), "%" + ma + "%", "%" + ma + "%", "%" + ma + "%");
    }

    @Override
    public int Xoa() {
        String sql = """
                        UPDATE a
                             set a.trang_thai=1    
                         	from PhieuGiamGiaKhachHang a
                         	join PhieuGiamGia b on a.id_phieu_giam_gia = b.ID
                         	where a.trang_thai=0 
                                AND a.da_ap_ma=0 
                                AND b.ngay_ket_thuc < DATEDIFF_BIG(MILLISECOND, '1970-01-01 00:00:00.000', SYSUTCDATETIME())  """;
        return update(sql);
    }

}
