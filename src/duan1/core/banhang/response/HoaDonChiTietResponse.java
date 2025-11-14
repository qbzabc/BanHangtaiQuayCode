
package duan1.core.banhang.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class HoaDonChiTietResponse {
    
    private String id;
    String idSanPhamChiTiet;
    private String ma;
    private String ten;
    private int soLuong;
    private double donGia;
    private float giamGia;
    private double donGiaGiam;
    private double thanhTien;
    
}
