
package duan1.core.khachhang.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import duan1.constant.StatusEntity;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class KhachHangResponse {

    private String maKhachHang;
    private String tenKhachHang;
    private String soDienThoai;
    private String email;
    private boolean gioiTinh;
    private StatusEntity trangThai;
    private long created_date;

}
