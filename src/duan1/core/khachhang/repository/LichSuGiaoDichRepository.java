
package duan1.core.khachhang.repository;
import duan1.entity.LichSuGiaoDich;
import duan1.core.khachhang.repository.base.GenericRepository;
import duan1.core.khachhang.response.LichSuGiaoDichResponse;
import java.util.List;

public interface LichSuGiaoDichRepository extends GenericRepository<LichSuGiaoDichResponse>{
    List<LichSuGiaoDich> getAllLS(String maKH);
}
