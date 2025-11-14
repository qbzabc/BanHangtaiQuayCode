package duan1.core.banhang.repository.impl;

import duan1.entity.HoaDonChiTiet;
import duan1.core.banhang.repository.HoaDonChiTietRepository;
import duan1.core.banhang.repository.base.AbstractRepository;
import duan1.core.banhang.repository.mapper.mapperEntity.HoaDonChiTietMapper;
import duan1.core.banhang.repository.mapper.mapperResponse.HoaDonChiTietResponseMapper;
import duan1.core.banhang.response.HoaDonChiTietResponse;
import duan1.utils.Helper;
import java.util.List;

public class HoaDonChiTietRepositoryImpl extends AbstractRepository<HoaDonChiTiet> implements HoaDonChiTietRepository {

    @Override
    public List<HoaDonChiTietResponse> findAllHDCTByID(String idHoaDon) {
        String sql = """
                            SELECT                         
                        	hdct.ID,
                                hdct.id_san_pham_chi_tiet,
                               hdct.ma_hoa_don_chi_tiet,
                               spct.ten_san_pham,
                               hdct.so_luong,
                               hdct.don_gia
                          FROM [Mystery_Fashion].[dbo].[hoaDonChiTiet] hdct
                        LEFT JOIN sanPhamChiTiet spct on spct.ID = hdct.id_san_pham_chi_tiet
                        WHERE id_hoa_don = ?
                     order by hdct.created_date DESC
                     """;

        return query(sql, new HoaDonChiTietResponseMapper(), idHoaDon);
    }
    
    

    @Override
    public int createHDCT(String idHoaDon, String idSPCT, int soLuong, double donGia) {
        String sql = """
                     INSERT INTO [Mystery_Fashion].[dbo].[hoaDonChiTiet] (
                         [ID],
                         [trang_thai],
                         [created_date],
                         [id_hoa_don],
                         [id_san_pham_chi_tiet],
                         [so_luong],
                         [don_gia],
                         [ma_hoa_don_chi_tiet]
                     ) VALUES (?, ?, ?, ?, ?, ?, ?, ?);
                     """;
        HoaDonChiTiet hoaDonChiTiet = new HoaDonChiTiet();
        setIdAndStatus(hoaDonChiTiet);
        return update(sql,
                hoaDonChiTiet.getId(),
                Helper.getStatus(hoaDonChiTiet.getStatus()),
                hoaDonChiTiet.getCreatedDate(),
                idHoaDon,
                idSPCT,
                soLuong,
                donGia,
                Helper.genenrateCodeHoaDonChiTiet()
        );
    }

    @Override
    public HoaDonChiTiet getHoaDonChiTietByHoaDonAndSPCT(String idHoaDon, String idSPCT) {
        String sql = """
                     SELECT [ID]
                           ,[id_hoa_don]
                           ,[id_san_pham_chi_tiet]
                           ,[so_luong]
                           ,[don_gia]
                           ,[trang_thai]
                           ,[created_date]
                           ,[ma_hoa_don_chi_tiet]
                       FROM [Mystery_Fashion].[dbo].[hoaDonChiTiet]
                       WHERE id_hoa_don = ? and id_san_pham_chi_tiet = ?
                     """;

        return query(sql, new HoaDonChiTietMapper(), idHoaDon, idSPCT).stream().findFirst().orElseGet(
                () -> {
                    return null;
                }
        );
    }

    @Override
    public int updateHoaDonChiTiet(HoaDonChiTiet hoaDonChiTiet) {
        String sql = """
                     update hoaDonChiTiet set so_luong = ? where id = ?
                     """;

        return update(sql, hoaDonChiTiet.getSoLuong(), hoaDonChiTiet.getId());
    }

    @Override
    public HoaDonChiTiet getHoaDonChiTietById(String id) {
        String sql = """
                     SELECT ID
                           ,[id_hoa_don]
                           ,[id_san_pham_chi_tiet]
                           ,[so_luong]
                           ,[don_gia]
                           ,[trang_thai]
                           ,[created_date]
                           ,[ma_hoa_don_chi_tiet]
                       FROM [Mystery_Fashion].[dbo].[hoaDonChiTiet]
                       where id = ?
                     """;

        return query(sql, new HoaDonChiTietMapper(), id).stream().findFirst().orElseGet(
                () -> {
                    return null;
                }
        );
    }

    @Override
    public int deleteHDCT(String id) {
        String sql = """
                     delete hoaDonChiTiet where ID = ? 
                     """;
        
        return update(sql, id);
    }

    @Override
    public List<HoaDonChiTiet> findAllHDCTByIdHD(String idHoaDon) {
        String sql = """
                     """;
        
        return query(sql, new HoaDonChiTietMapper(), idHoaDon);
    }

}
