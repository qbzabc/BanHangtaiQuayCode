/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.thongke.repository;

import duan1.core.sanpham.repository.base.GenericRepository;
import java.util.List;
import duan1.core.thongke.response.ThongKeResponse;

/**
 *
 * @author vuongdactai
 */
public interface ThongKeNamResponseRepository extends GenericRepository<ThongKeResponse> {


    List<ThongKeResponse> getAll(long bd, long kt,String timKiem, String sx, int page, int pageSize);

    List<ThongKeResponse> getNam();

    List<ThongKeResponse> timKiemTenSP(long bt, long kt, String tenSP, int page, int pageSize);

    List<ThongKeResponse> getTongDoangThu(long bd, long kt);

    List<ThongKeResponse> getTongBanGhi(long bd, long kt, String timKiem);
}
