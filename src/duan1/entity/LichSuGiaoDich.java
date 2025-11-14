
package duan1.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import duan1.constant.StatusEntity;
import java.util.List;
import duan1.entity.base.PrimaryEntity;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString

public class LichSuGiaoDich extends PrimaryEntity{
    private String maKhachHang;
    private String tenKhachHang;
    private double tongTien;
    private float phanTram;
    private double tongTienSauGiam;
}
