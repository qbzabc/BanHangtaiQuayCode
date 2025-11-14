
package duan1.core.banhang.response;

import duan1.constant.TrangThaiThanhToan;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class HoaDonResponse {
    
    private String id;
    private String ma;
    private String ngayTao;
    private String nhanVien;
    private int tongSanPham;
    private TrangThaiThanhToan tinhTrang;
    
    public Object[] toRowData() {
        return new Object[] {
            ma,
            ngayTao,
            nhanVien,
            tongSanPham,
            tinhTrang == TrangThaiThanhToan.DA_THANH_TOAN ? "Đã thanh toán" : "Chưa thanh toán"
        };
    }
}
