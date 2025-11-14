/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.thongke.service;

import duan1.core.thongke.response.ThongKeResponse;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface ThongKeNamResponseService {

    List<ThongKeResponse> getAll(long bd, long kt, String timKiem, String sx, int page, int pageSize);

    List<ThongKeResponse> getNam();

    List<ThongKeResponse> timKiemTenSP(long bd, long kt, String tenSP, int page, int pageSize);

    List<ThongKeResponse> getTongDoanhThu(long bd, long kt);

    List<ThongKeResponse> getTongBanGhi(long bd, long kt, String timKiem);

}
