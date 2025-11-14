package duan1.core.banhang.repository.impl;

import duan1.core.banhang.repository.base.AbstractRepository;
import duan1.entity.PhieuGiamGia;
import duan1.core.banhang.repository.PhieuGiamGiaRepository;
import duan1.core.banhang.repository.mapper.mapperResponse.PhieuGiamGiaResponseMapper;
import duan1.core.banhang.response.PhieuGiamGiaResponse;
import java.util.List;

public class PhieuGiamGiaRepositoryImpl extends AbstractRepository<PhieuGiamGia> implements PhieuGiamGiaRepository {

    @Override
    public List<PhieuGiamGiaResponse> getAllByIdKhachHang(String idKhachHang) {
        return search(idKhachHang, null);
    }

    @Override
    public PhieuGiamGiaResponse getPhieuGiamGiaById(String id) {
        String sql = """
                     SELECT 
                                              pggkh.id,
                                              pgg.ma_phieu_giam_gia,
                                              pgg.ten_phieu_giam_gia,
                                              pgg.ngay_bat_dau,
                                              pgg.ngay_ket_thuc,
                                              pgg.phan_tram_giam,
                                              pgg.dieu_kien_kich_hoat,
                                              pggkh.da_ap_ma
                                          FROM 
                                              [Mystery_Fashion].[dbo].[PhieuGiamGiaKhachHang] pggkh
                                          LEFT JOIN 
                                              PhieuGiamGia pgg 
                                              ON pgg.ID = pggkh.id_phieu_giam_gia
                     WHERE 
                       da_ap_ma = 0 
                         AND pggkh.id = ? and pggkh.trang_thai = 0 and pgg.trang_thai = 0
                     """;

        return query(sql, new PhieuGiamGiaResponseMapper(), id).stream().findFirst().orElseGet(
                () -> {
                    return null;
                }
        );
    }

    @Override
    public List<PhieuGiamGiaResponse> search(String idKhachHang, String search) {
        String sql = """
                     SELECT 
                     	pggkh.id
                     	,pgg.ma_phieu_giam_gia
                     	,pgg.ten_phieu_giam_gia
                     	,pgg.ngay_bat_dau
                     	,pgg.ngay_ket_thuc
                     	,pgg.phan_tram_giam
                     	,pgg.dieu_kien_kich_hoat
                        ,pggkh.da_ap_ma
                       FROM [Mystery_Fashion].[dbo].[PhieuGiamGiaKhachHang] pggkh
                       LEFT JOIN PhieuGiamGia pgg on pgg.ID = pggkh.id_phieu_giam_gia
                       WHERE da_ap_ma = 0 and id_khach_hang = ?
                       and DATEDIFF_BIG(MILLISECOND, '1970-01-01 00:00:00.000', SYSUTCDATETIME()) between pgg.ngay_bat_dau and pgg.ngay_ket_thuc
                       and ((? is null or pgg.ten_phieu_giam_gia like ?)
                       or (? is null or pgg.ma_phieu_giam_gia like ?))
                       and pggkh.trang_thai = 0 and pgg.trang_thai = 0
                     """;

        return query(sql, new PhieuGiamGiaResponseMapper(), idKhachHang,
                search, "%" + search + "%", search, "%" + search + "%"
        );
    }

    @Override
    public int updatePGG(PhieuGiamGiaResponse phieuGiamGiaResponse) {
        String sql = """
                      update PhieuGiamGiaKhachHang                     
                      set da_ap_ma=?
                      where ID=?
                    """;
        return update(sql, phieuGiamGiaResponse.isDaApMa(),phieuGiamGiaResponse.getId());

    }

}
