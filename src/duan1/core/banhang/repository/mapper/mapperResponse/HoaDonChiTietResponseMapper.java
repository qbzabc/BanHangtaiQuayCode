
package duan1.core.banhang.repository.mapper.mapperResponse;

import duan1.core.banhang.repository.base.RowMapper;
import duan1.core.banhang.response.HoaDonChiTietResponse;
import java.sql.ResultSet;

public class HoaDonChiTietResponseMapper implements RowMapper<HoaDonChiTietResponse>{

    @Override
    public HoaDonChiTietResponse mapRow(ResultSet res) {
        try {
            HoaDonChiTietResponse hdctr = HoaDonChiTietResponse.builder()
                    .id(res.getString("ID"))
                    .idSanPhamChiTiet(res.getString("id_san_pham_chi_tiet"))
                    .ma(res.getString("ma_hoa_don_chi_tiet"))
                    .ten(res.getString("ten_san_pham"))
                    .soLuong(res.getInt("so_luong"))
                    .donGia(res.getDouble("don_gia"))
                    .build();
            return hdctr;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
