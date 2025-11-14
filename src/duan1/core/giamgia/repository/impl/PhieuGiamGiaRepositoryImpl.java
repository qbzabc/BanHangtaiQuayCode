/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.core.giamgia.repository.PhieuGiamGiaRepository;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.PhieuGiamGiaMapperRespone;
import duan1.core.giamgia.response.PhieuGiamGiaRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class PhieuGiamGiaRepositoryImpl extends AbstractRepository<PhieuGiamGiaRespone> implements PhieuGiamGiaRepository {

    @Override
    public List<PhieuGiamGiaRespone> getAll() {
        String sql = """
            SELECT ID,
                   [ma_phieu_giam_gia]
                  ,[ten_phieu_giam_gia]
                  ,[dieu_kien_nhan_phieu]
                  ,[dieu_kien_kich_hoat]
                  ,[phan_tram_giam]
                  ,[ngay_ket_thuc]
                  ,[ngay_bat_dau]
              FROM [Mystery_Fashion].[dbo].[PhieuGiamGia]
              where trang_thai=0
            """;
        return query(sql, new PhieuGiamGiaMapperRespone());
    }

    @Override
    public int Them(PhieuGiamGiaRespone maGiamGia) {
        String sql = """
             insert into PhieuGiamGia(ID,ma_phieu_giam_gia,ten_phieu_giam_gia,dieu_kien_kich_hoat,dieu_kien_nhan_phieu,phan_tram_giam,ngay_bat_dau,ngay_ket_thuc,created_date,trang_thai)
             values (?,?,?,?,?,?,?,?,?,?)
           """;
        setIdAndStatus(maGiamGia);
        return update(sql, maGiamGia.getId(),
                maGiamGia.getMaPhieuGiamGia(),
                maGiamGia.getTenPhieuGiamGia(),
                maGiamGia.getDieuKienKichHoat(),
                maGiamGia.getDieuKienNhanPhieu(),
                maGiamGia.getPhanTramGiam(),
                maGiamGia.getNgayBatDau(),
                maGiamGia.getNgayKetThuc(),
                maGiamGia.getCreatedDate(),
                maGiamGia.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1);
    }

    @Override
    public int XoaDGG(String maXoa) {
        String sql = """
           update PhieuGiamGia
             set trang_thai=1
             where ma_phieu_giam_gia =? 
           """;
        return update(sql, maXoa);

    }

    @Override
    public int ApDung(String ma) {
        String sql = """
            update PhieuGiamGia
                             set  ngay_bat_dau =  DATEDIFF_BIG(MILLISECOND, '1970-01-01 00:00:00.000', SYSUTCDATETIME())
                             where ma_phieu_giam_gia =?
            """;
        return update(sql, ma);
    }

    @Override
    public int KetThuc(String ma) {
        String sql = """
            update PhieuGiamGia
                             set  ngay_ket_thuc =  DATEDIFF_BIG(MILLISECOND, '1970-01-01 00:00:00.000', SYSUTCDATETIME())
                             where ma_phieu_giam_gia =?
            """;
        return update(sql, ma);
    }

    @Override
    public int SuaDGG(PhieuGiamGiaRespone maSua, String ma) {
        String sql = """
                 update PhieuGiamGia
                 set ten_phieu_giam_gia=?
                     ,dieu_kien_kich_hoat=?
               	  ,dieu_kien_nhan_phieu=?
               	  ,phan_tram_giam=?
               	  ,ngay_bat_dau=?
               	  ,ngay_ket_thuc=?
                 where ma_phieu_giam_gia=?
               """;
        return update(sql, maSua.getTenPhieuGiamGia(),
                maSua.getDieuKienKichHoat(),
                maSua.getDieuKienNhanPhieu(),
                maSua.getPhanTramGiam(),
                maSua.getNgayBatDau(),
                maSua.getNgayKetThuc(),
                ma);
    }

    @Override
    public int update1(String maMoi, String maCu) {
        String sql = """
             update PhieuGiamGiaKhachHang 
             				 set id_phieu_giam_gia = ?
             				 where id_phieu_giam_gia=? AND da_ap_ma=0
             """;
        return update(sql, maMoi, maCu);
    }

    @Override
    public List<PhieuGiamGiaRespone> getAllKHD() {
        String sql = """
                       SELECT ID,
                                        [ma_phieu_giam_gia]
                                       ,[ten_phieu_giam_gia]
                                       ,[dieu_kien_nhan_phieu]
                                       ,[dieu_kien_kich_hoat]
                                       ,[phan_tram_giam]
                                       ,[ngay_ket_thuc]
                                       ,[ngay_bat_dau]
                                   FROM [PhieuGiamGia]
                                   where trang_thai=1
              """;
        return query(sql,  new PhieuGiamGiaMapperRespone());
    }

}
