package duan1.core.banhang.repository.impl;

import duan1.entity.HinhThucThanhToan;
import duan1.core.banhang.repository.HinhThucThanhToanRepository;
import duan1.core.banhang.repository.base.AbstractRepository;
import duan1.core.banhang.repository.mapper.mapperEntity.HinhThiucThanhToanMapper;
import java.util.List;

public class HinhThucThanhToanRepositoryImpl extends AbstractRepository<HinhThucThanhToan> implements HinhThucThanhToanRepository {

    @Override
    public List<HinhThucThanhToan> getAll() {
        String sql = """
                     SELECT
                            [ID]
                           ,[ma_hinh_thuc_thanh_toan]
                           ,[ten_hinh_thuc_thanh_toan]
                           ,[trang_thai]
                       FROM [Mystery_Fashion].[dbo].[hinhThucThanhToan]
                     where hinhThucThanhToan.trang_thai = 0
                     """;

        return query(sql, new HinhThiucThanhToanMapper());
    }

    @Override
    public HinhThucThanhToan getHTTTbyID(String id) {
        String sql = """
                                          SELECT
                                                 [ID]
                                                ,[ma_hinh_thuc_thanh_toan]
                                                ,[ten_hinh_thuc_thanh_toan]
                                                ,[trang_thai]
                                            FROM [Mystery_Fashion].[dbo].[hinhThucThanhToan]
                                            where ID = ? and hinhThucThanhToan.trang_thai = 0
                                            
                     """;
        
        return query(sql, new HinhThiucThanhToanMapper(), id).stream().findFirst().orElseGet(() -> {
            return null;
        });
    }

}
