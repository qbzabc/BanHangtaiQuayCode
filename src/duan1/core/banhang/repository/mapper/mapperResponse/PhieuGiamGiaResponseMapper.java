
package duan1.core.banhang.repository.mapper.mapperResponse;

import duan1.constant.TrangThaiThanhToan;
import duan1.core.banhang.repository.base.RowMapper;
import duan1.core.banhang.response.HoaDonResponse;
import duan1.core.banhang.response.PhieuGiamGiaResponse;
import duan1.utils.Helper;
import java.sql.ResultSet;

public class PhieuGiamGiaResponseMapper implements RowMapper<PhieuGiamGiaResponse>{

    @Override
    public PhieuGiamGiaResponse mapRow(ResultSet res) {
        try {
            return PhieuGiamGiaResponse.builder()
                    .id(res.getString("ID"))
                    .ma(res.getString("ma_phieu_giam_gia"))
                    .ten(res.getString("ten_phieu_giam_gia"))
                    .ngayBatDau(res.getLong("ngay_bat_dau"))
                    .ngayKetThuc(res.getLong("ngay_ket_thuc"))
                    .phanTramGiam(res.getFloat("phan_tram_giam"))
                    .dieuKienKichHoat(res.getDouble("dieu_kien_kich_hoat"))
                    .daApMa(res.getBoolean("da_ap_ma"))
                    .build();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
