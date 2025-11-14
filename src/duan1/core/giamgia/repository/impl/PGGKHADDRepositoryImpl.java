/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.core.giamgia.repository.PGGKHRepository;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.entity.PhieuGiamGiaKhacHang;
import duan1.core.giamgia.response.PhieuGiamGiaKhachHangRepone;
import java.util.List;
import duan1.core.giamgia.repository.PGGKGADDRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.PGGKHADDMapperRepone;
import duan1.core.giamgia.repository.mapper.mapperReponse.PGGKHMapperRepone;

/**
 *
 * @author Admin
 */
public class PGGKHADDRepositoryImpl extends AbstractRepository<PhieuGiamGiaKhacHang> implements PGGKGADDRepository {

    @Override
    public int Them(PhieuGiamGiaKhacHang maThem) {
        String sql = """
                         insert into PhieuGiamGiaKhachHang(ID,id_phieu_giam_gia,id_khach_hang,created_date,da_ap_ma,trang_thai)
                         values (?,?,?,?,?,?)
                       """;
        setIdAndStatus(maThem);
        return update(sql, maThem.getId(),
                maThem.getIdPhieuGiamGia(),
                maThem.getIdKhachHang(),
                maThem.getCreatedDate(),
                maThem.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1,
                maThem.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1);
    }

    @Override
    public int Xoa(String maXoa) {
        String sql = """
                     update PhieuGiamGiaKhachHang
                     set trang_thai=1
                     where ma_phieu_giam_gia_khach_hang=?
               """;
        return update(sql, maXoa);
    }

    @Override
    public List<PhieuGiamGiaKhacHang> getAll() {
        String sql = """
                       		select id_phieu_giam_gia,id_khach_hang
                       				from PhieuGiamGiaKhachHang
                       				where trang_thai=0 AND da_ap_ma=0
                       """;
        return query(sql, new PGGKHADDMapperRepone());

    }

}
