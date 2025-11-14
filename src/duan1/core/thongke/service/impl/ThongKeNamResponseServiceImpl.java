/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.thongke.service.impl;

import duan1.core.thongke.repository.impl.ThongKeNamResponseRepositoryImpl;
import duan1.core.thongke.response.ThongKeResponse;
import duan1.core.thongke.service.ThongKeNamResponseService;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class ThongKeNamResponseServiceImpl implements ThongKeNamResponseService {

    ThongKeNamResponseRepositoryImpl tknsr;

    public ThongKeNamResponseServiceImpl() {
        tknsr = new ThongKeNamResponseRepositoryImpl();
    }


    @Override
    public List<ThongKeResponse> getNam() {
        return tknsr.getNam();
    }

    @Override
    public List<ThongKeResponse> timKiemTenSP(long bd, long kt, String tenSP, int page, int pageSize) {
        return tknsr.timKiemTenSP(bd, kt, tenSP, page, pageSize);
    }

    @Override
    public List<ThongKeResponse> getAll(long bd, long kt, String timKiem, String sx, int page, int pageSize) {
        return tknsr.getAll(bd, kt, timKiem, sx, page, pageSize);
    }

    @Override
    public List<ThongKeResponse> getTongDoanhThu(long bd, long kt) {
        return tknsr.getTongDoangThu(bd, kt);
    }

    @Override
    public List<ThongKeResponse> getTongBanGhi(long bd, long kt, String timKiem) {
        return tknsr.getTongBanGhi(bd, kt, timKiem);
    }

}
