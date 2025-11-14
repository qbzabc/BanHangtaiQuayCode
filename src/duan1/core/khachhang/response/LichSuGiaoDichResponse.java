package duan1.core.khachhang.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LichSuGiaoDichResponse {

    private String maKhachHang;
    private String tenKhachHang;
    private double tongTien;
    private long created_date;
}
