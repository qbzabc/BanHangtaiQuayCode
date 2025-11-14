/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.repository.impl;

import duan1.core.banhang.repository.DotGiamGiaChiTietRepositry;
import duan1.core.banhang.repository.base.AbstractRepository;
import duan1.core.banhang.repository.mapper.mapperEntity.DotGiamGiaChiTietMapper;
import duan1.entity.DotGiamGiaChiTiet;
import java.util.List;

/**
 *
 * @author tuang
 */
public class DotGiamGiaChiTietRepositoryImpl extends AbstractRepository<DotGiamGiaChiTiet> implements DotGiamGiaChiTietRepositry{

    @Override
    public DotGiamGiaChiTiet getDGGCTByIDSPCT(String idSPCT) {
        String sql = """
                     SELECT dggct.ID
                     	  , dggct.created_date
                     	  , dgg.trang_thai
                     	  , dgg.ID as dggID
                           ,[id_dot_giam_gia]
                           ,[id_san_pham_chi_tiet]
                           ,[phan_tram_giam_gia]
                       FROM [Mystery_Fashion].[dbo].[dotGiamGiaChiTiet] dggct
                       LEFT JOIN dotGiamGia dgg on dggct.id_dot_giam_gia = dgg.ID
                       WHERE dggct.id_san_pham_chi_tiet = ?
                       and (dgg.id is null or (DATEDIFF_BIG(MILLISECOND, '1970-01-01 00:00:00.000', SYSUTCDATETIME()) between dgg.ngay_bat_dau and dgg.ngay_ket_Thuc))
                       and dgg.trang_thai = 0
                       ORDER BY dggct.created_date DESC
                     """;
        
        return query(sql, new DotGiamGiaChiTietMapper(), idSPCT).stream().findFirst().orElseGet(
                () -> {
                    return null;
                }
        );
    }
    
}
