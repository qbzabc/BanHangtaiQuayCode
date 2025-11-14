package duan1.core.banhang.repository.impl;

import duan1.entity.SanPhamChiTiet;
import duan1.core.banhang.repository.SPCTResponseRepository;
import duan1.core.banhang.repository.base.AbstractRepository;
import duan1.core.banhang.repository.mapper.mapperResponse.SPCTResponseMapper;
import duan1.core.banhang.response.SPCTResponse;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SPCTResponseRepositoryImpl extends AbstractRepository<SPCTResponse> implements SPCTResponseRepository {

    @Override
    public List<SPCTResponse> getAll() {
        return getAll(null);
    }
    
        @Override
        public List<SPCTResponse> getAll(String search) {
        String sql = """
                     select
                     ct.ID,
                     ct.ma_san_pham_chi_tiet, ct.ten_san_pham, ct.gia_nhap, ct.don_gia, ct.so_luong, ms.ten_mau_sac, kt.ten_kich_thuoc, cl.ten_chat_lieu, kd.ten_kieu_dang, ht.ten_hoa_tiet
                     from sanPhamChiTiet ct
                     join mauSac ms on ms.id = ct.id_mau_sac
                     join kichThuoc kt on kt.id = ct.id_kich_thuoc
                     join chatLieuVai cl on cl.id = ct.id_chat_lieu
                     join kieuDang kd on kd.id = ct.id_kieu_dang
                     join hoaTiet ht on ht.id = ct.id_hoa_tiet
                     join sanpham sp on sp.id = ct.id_san_pham
                     where ct.trang_thai = 0 and sp.trang_thai = 0 
                     and ((? is null) or ct.ten_san_pham like ?) 
                     order by ct.created_date DESC;
                     """;
        return query(sql, new SPCTResponseMapper(), search, "%" + search + "%");
    }

    @Override
    public SPCTResponse getSPCTById(String id) {
        String sql = """
                    select
                    ct.ID,
                    ct.ma_san_pham_chi_tiet, ct.ten_san_pham, ct.gia_nhap, ct.don_gia, ct.so_luong, ms.ten_mau_sac, kt.ten_kich_thuoc, cl.ten_chat_lieu, kd.ten_kieu_dang, ht.ten_hoa_tiet
                    from sanPhamChiTiet ct
                    left join mauSac ms on ms.id = ct.id_mau_sac
                    left join kichThuoc kt on kt.id = ct.id_kich_thuoc
                    left join chatLieuVai cl on cl.id = ct.id_chat_lieu
                    left join kieuDang kd on kd.id = ct.id_kieu_dang
                    left join hoaTiet ht on ht.id = ct.id_hoa_tiet
                    left join sanpham sp on sp.id = ct.id_san_pham
                    where ct.trang_thai = 0 and sp.trang_thai = 0 and ct.ID = ?
                     """;

        return query(sql, new SPCTResponseMapper(), id).stream().findFirst().orElseGet(
                () -> {
                    return null;
                }
        );

    }

    @Override
    public int updateSPCT(SPCTResponse spctr) {
        String sql = """
                     update [dbo].[sanPhamChiTiet] set so_luong = ?, don_gia = ? where ID = ?
                     """;

        return update(sql,
                spctr.getSoLuong(),
                spctr.getDonGia(),
                spctr.getId()
        );
    }

    @Override
    public SPCTResponse getSPCTbyIDHDCT(String idHDCT) {
        String sql = """
                     SELECT
                         ct.ID,
                         ct.ma_san_pham_chi_tiet,
                         ct.ten_san_pham,
                         ct.gia_nhap,
                         ct.don_gia,
                         ct.so_luong,
                         ms.ten_mau_sac,
                         kt.ten_kich_thuoc,
                         cl.ten_chat_lieu,
                         kd.ten_kieu_dang,
                         ht.ten_hoa_tiet
                     FROM sanPhamChiTiet ct
                     LEFT JOIN hoaDonChiTiet hdct 
                         ON hdct.id_san_pham_chi_tiet = ct.ID
                     LEFT JOIN mauSac ms 
                         ON ms.id = ct.id_mau_sac
                     LEFT JOIN kichThuoc kt 
                         ON kt.id = ct.id_kich_thuoc
                     LEFT JOIN chatLieuVai cl 
                         ON cl.id = ct.id_chat_lieu
                     LEFT JOIN kieuDang kd 
                         ON kd.id = ct.id_kieu_dang
                     LEFT JOIN hoaTiet ht 
                         ON ht.id = ct.id_hoa_tiet
                     LEFT JOIN sanPham sp 
                         ON sp.id = ct.id_san_pham
                     WHERE 
                     ct.trang_thai = 0 
                       AND sp.trang_thai = 0 
                       AND hdct.ID = ?;
                     """;

        return query(sql, new SPCTResponseMapper(), idHDCT).stream().findFirst().orElseGet(
                () -> {
                    return null;
                }
        );
    }

}
