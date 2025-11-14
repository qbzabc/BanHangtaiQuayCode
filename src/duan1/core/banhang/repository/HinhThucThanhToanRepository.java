
package duan1.core.banhang.repository;

import duan1.entity.HinhThucThanhToan;
import java.util.List;

public interface HinhThucThanhToanRepository {
    List<HinhThucThanhToan> getAll();
    
    HinhThucThanhToan getHTTTbyID(String id);
}
