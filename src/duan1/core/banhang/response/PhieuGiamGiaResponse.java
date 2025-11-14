
package duan1.core.banhang.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PhieuGiamGiaResponse {
    
    private String id;
    private String ma;
    private String ten;
    private long ngayBatDau;
    private long ngayKetThuc;
    private float phanTramGiam;
    private double dieuKienKichHoat;
    private boolean daApMa;
    
}
