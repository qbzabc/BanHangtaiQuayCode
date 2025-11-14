/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.entity.DotGiamGia;
import duan1.core.giamgia.repository.impl.DotGiamGiaRepositoryImpl;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;

/**
 *
 * @author Admin
 */
public class DotGiamGiaServiceImpl {

    DotGiamGiaRepositoryImpl dotGiamGiaRepository;

    public DotGiamGiaServiceImpl() {
        dotGiamGiaRepository = new DotGiamGiaRepositoryImpl();
    }

    public List<DotGiamGia> getAllMa(String ma) {
        return dotGiamGiaRepository.getAll1(ma);
    }

    public List<DotGiamGia> getAllDotGiamGia() {
        List<DotGiamGia> dotGiamGias = dotGiamGiaRepository.getAll();

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        for (DotGiamGia dotGiamGia : dotGiamGias) {
            String formattedStartDate = formatter.format(new Date(dotGiamGia.getNgayBatDau()));
            String formattedEndDate = formatter.format(new Date(dotGiamGia.getNgayKetThuc()));

            dotGiamGia.setNgayBatDauFormatted(formattedStartDate);
            dotGiamGia.setNgayKetThucFormatted(formattedEndDate);
        }

        return dotGiamGias;
    }

    public List<DotGiamGia> getAllDotGiamGiaHD(long hienTai) {
        List<DotGiamGia> dotGiamGias = dotGiamGiaRepository.getAllHD(hienTai);

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        for (DotGiamGia dotGiamGia : dotGiamGias) {
            String formattedStartDate = formatter.format(new Date(dotGiamGia.getNgayBatDau()));
            String formattedEndDate = formatter.format(new Date(dotGiamGia.getNgayKetThuc()));

            dotGiamGia.setNgayBatDauFormatted(formattedStartDate);
            dotGiamGia.setNgayKetThucFormatted(formattedEndDate);
        }

        return dotGiamGias;
    }

    public List<DotGiamGia> getAllDotGiamGiaCHD(long hienTai) {
        List<DotGiamGia> dotGiamGias = dotGiamGiaRepository.getAllCHD(hienTai);

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        for (DotGiamGia dotGiamGia : dotGiamGias) {
            String formattedStartDate = formatter.format(new Date(dotGiamGia.getNgayBatDau()));
            String formattedEndDate = formatter.format(new Date(dotGiamGia.getNgayKetThuc()));

            dotGiamGia.setNgayBatDauFormatted(formattedStartDate);
            dotGiamGia.setNgayKetThucFormatted(formattedEndDate);
        }

        return dotGiamGias;
    }

    public List<DotGiamGia> getAllDotGiamGiaKT(long hienTai) {
        List<DotGiamGia> dotGiamGias = dotGiamGiaRepository.getAllKT(hienTai);

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        for (DotGiamGia dotGiamGia : dotGiamGias) {
            String formattedStartDate = formatter.format(new Date(dotGiamGia.getNgayBatDau()));
            String formattedEndDate = formatter.format(new Date(dotGiamGia.getNgayKetThuc()));

            dotGiamGia.setNgayBatDauFormatted(formattedStartDate);
            dotGiamGia.setNgayKetThucFormatted(formattedEndDate);
        }

        return dotGiamGias;
    }

    public int ThemDGG(DotGiamGia maDotGiamGia) {

        if (maDotGiamGia.getMaDotGiamGia() == null || maDotGiamGia.getMaDotGiamGia().trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa nhập mã sản phẩm chi tiết");
        }

        if (maDotGiamGia.getTenDotGiamGia() == null || maDotGiamGia.getTenDotGiamGia().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên đợt giảm giá không được để trống");
        }
        
         if (!maDotGiamGia.getMaDotGiamGia().matches("^(MDGG)\\d{3}$")) {
              throw new IllegalArgumentException("Mã đợt giảm giá phải đúng định dạng MDGG + 3 số"); 
        }

        List<DotGiamGia> list = getAllDotGiamGia();

        boolean ma_lap = false;
        boolean ten_lap = false;
        boolean ngay_bat_dau_lap = false;
        boolean ngay_ket_thuc_lap = false;
        boolean ngay_bat_dau_lap1 = false;
        for (DotGiamGia dgg : getAllDotGiamGia()) {
            if (dgg.getMaDotGiamGia().equalsIgnoreCase(maDotGiamGia.getMaDotGiamGia())) {
                ma_lap = true;
                throw new IllegalArgumentException("Mã đợt giảm giá " + dgg.getMaDotGiamGia() + " đã tồn tại");
            }
        }
        for (DotGiamGia dgg : getAllDotGiamGia()) {
            if (dgg.getTenDotGiamGia().equalsIgnoreCase(maDotGiamGia.getTenDotGiamGia())) {
                ten_lap = true;
                throw new IllegalArgumentException("Tên đợt giảm giá " + dgg.getTenDotGiamGia() + " đã tồn tại");
            }
        }
        for (DotGiamGia dgg : getAllDotGiamGia()) {
            if (dgg.getNgayBatDau() <= maDotGiamGia.getNgayBatDau() && maDotGiamGia.getNgayBatDau() <= dgg.getNgayKetThuc()) {
                ngay_bat_dau_lap = true;
                throw new IllegalArgumentException("Ngày bắt đầu này đã nằm trong đợt giảm giá bắt đầu từ :" + dgg.getNgayBatDauFormatted() + " đến " + dgg.getNgayKetThucFormatted());
            }
        }

        for (DotGiamGia dgg : getAllDotGiamGia()) {
            if (dgg.getNgayBatDau() >= maDotGiamGia.getNgayBatDau() && maDotGiamGia.getNgayKetThuc() >= dgg.getNgayKetThuc()) {
                ngay_bat_dau_lap1 = true;
                throw new IllegalArgumentException("Ngày bắt đầu và ngày kết thúc này đã bao quát đợt giảm giá bắt đầu từ:" + dgg.getNgayBatDauFormatted() + " đến " + dgg.getNgayKetThucFormatted());
            }
        }

        for (DotGiamGia dgg : getAllDotGiamGia()) {
            if (dgg.getNgayBatDau() <= maDotGiamGia.getNgayKetThuc() && maDotGiamGia.getNgayKetThuc() <= dgg.getNgayKetThuc()) {
                ngay_ket_thuc_lap = true;
                throw new IllegalArgumentException("Ngày kết thúc này đã nằm trong đợt giảm giá bắt đầu từ :" + dgg.getNgayBatDauFormatted() + " đến " + dgg.getNgayKetThucFormatted());
            }
        }
        int rowsAffected = dotGiamGiaRepository.ThemDGG(maDotGiamGia);
        if (rowsAffected == 0) {
            throw new RuntimeException("Thêm thất bại");
        }

        return rowsAffected;

    }

    public int XoaDGG(String maDotGiamGia) {

        Date ngayGioHienTai = new Date();
        long millis = ngayGioHienTai.getTime();

        List<DotGiamGia> list = getAllMa(maDotGiamGia);
        boolean found = false;
        boolean a = false;
        for (DotGiamGia dgg : getAllMa(maDotGiamGia)) {
            if (dgg.getNgayKetThuc() <= millis) {
                found = true;
            }
        }
        if (found) {
            throw new IllegalArgumentException("Không thể xoá do đợt đã kết thúc");
        }
        for (DotGiamGia dgg : getAllMa(maDotGiamGia)) {
            if (dgg.getNgayBatDau() <= millis && millis <= dgg.getNgayKetThuc()) {
                a = true;
            }
        }
        if (a) {
            throw new IllegalArgumentException("Không thể xoá do đang trong đợt hoạt động");
        }

        int rowsAffected = dotGiamGiaRepository.XoaDGG(maDotGiamGia);
        if (rowsAffected == 0) {
            throw new RuntimeException("Xoá thất bại");
        }

        return rowsAffected;
    }

    public int SuaDGG(DotGiamGia maDotGiamGia, String ma) {

        List<DotGiamGia> list1 = getAllMa(ma);
        Date ngayGioHienTai = new Date();
        long millis = ngayGioHienTai.getTime();

        if (maDotGiamGia.getTenDotGiamGia() == null || maDotGiamGia.getTenDotGiamGia().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên đợt giảm giá không được để trống");
        }

        List<DotGiamGia> list = getAllDotGiamGia();
        boolean giao = false;
        boolean ngay_bat_dau_lap1 = false;
        boolean ngay_bat_dau_sua = false;

        for (DotGiamGia dggs : getAllMa(ma)) {
            if (maDotGiamGia.getNgayBatDau() != dggs.getNgayBatDau() && dggs.getNgayBatDau() <= millis && millis <= dggs.getNgayKetThuc()) {
                ngay_bat_dau_sua = true;
            }
        }
        if (ngay_bat_dau_sua) {
            throw new IllegalArgumentException("Không thể sửa do đang được áp dụng");
        }

        for (DotGiamGia dgg : getAllMa(ma)) {
            if (millis > dgg.getNgayKetThuc()) {
                ngay_bat_dau_lap1 = true;
                throw new IllegalArgumentException("Không thể sửa do đã kết thúc");
            }
        }

        for (DotGiamGia other : list) {
            if (other.getMaDotGiamGia().equalsIgnoreCase(ma)) {
                continue;
            }
            boolean isGiao = (maDotGiamGia.getNgayBatDau() <= other.getNgayKetThuc())
                    && (maDotGiamGia.getNgayKetThuc() >= other.getNgayBatDau());
            if (isGiao) {
                throw new IllegalArgumentException("Không thể sửa vì thời gian sửa giao hoặc bao quát với đợt khác");
            }
        }

        int rowsAffected = dotGiamGiaRepository.SuaDGG(maDotGiamGia, ma);
        if (rowsAffected == 0) {
            throw new RuntimeException("Sửa thất bại");
        }

        return rowsAffected;
    }

    public List<DotGiamGia> TimKiemDGG(long ngayBatDau, long ngayKetThuc) {
        List<DotGiamGia> dotGiamGias = dotGiamGiaRepository.TimKiemDGG(ngayBatDau, ngayKetThuc);

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        for (DotGiamGia dotGiamGia : dotGiamGias) {
            String formattedStartDate = formatter.format(new Date(dotGiamGia.getNgayBatDau()));
            String formattedEndDate = formatter.format(new Date(dotGiamGia.getNgayKetThuc()));

            dotGiamGia.setNgayBatDauFormatted(formattedStartDate);
            dotGiamGia.setNgayKetThucFormatted(formattedEndDate);
        }

        return dotGiamGias;
    }

    public int ApDung(String maDotGiamGia) {
        Date ngayGioHienTai = new Date();
        long millis = ngayGioHienTai.getTime();
        List<DotGiamGia> list = getAllDotGiamGia();
        boolean found = false;
        boolean a = false;
        boolean b = false;

        for (DotGiamGia dgg : getAllDotGiamGia()) {
            if (dgg.getNgayBatDau() <= millis && millis <= dgg.getNgayKetThuc()) {
                found = true;
            }
        }
        if (found) {
            throw new IllegalArgumentException("Không thể áp dụng do dang có đợt hoạt động");
        }
        for (DotGiamGia dgg : getAllMa(maDotGiamGia)) {
            if (dgg.getNgayBatDau() <= millis && millis >= dgg.getNgayKetThuc()) {
                a = true;
            }
        }
        if (a) {
            throw new IllegalArgumentException("Không thể áp dụng do đợt giảm giá đã kết thúc");
        }

        for (DotGiamGia dgg : getAllDotGiamGia()) {
            for (DotGiamGia dggs : getAllMa(maDotGiamGia)) {
                if (dgg.getNgayBatDau() > millis) {
                    if (dgg.getNgayKetThuc() < dggs.getNgayKetThuc()) {
                        if (dggs.getNgayBatDau() > millis) {
                            throw new IllegalArgumentException("Không thể áp dụng do đã bao quá đợt giảm giá khác");
                        }
                    }
                }
            }
        }

//        for (DotGiamGia dgg : getAllDotGiamGia()) {
//            for (DotGiamGia dggs : getAllMa(maDotGiamGia)) {
//                if (dgg.getNgayBatDau() <= millis && dggs.getNgayKetThuc() >= dgg.getNgayKetThuc()) {
//                    b = true;
//                }
//            }
//        }
//        if (b) {
//            throw new IllegalArgumentException("Không thể áp dụng do đã bao quá đợt giảm giá khác");
//        }
        int rowsAffected = dotGiamGiaRepository.ApDung(maDotGiamGia);
        if (rowsAffected == 0) {
            throw new RuntimeException("Áp dụng thất bại");
        }

        return rowsAffected;
    }

    public int KetThuc(String maDotGiamGia) {
        Date ngayGioHienTai = new Date();
        long millis = ngayGioHienTai.getTime();
        List<DotGiamGia> list = getAllDotGiamGia();
        boolean found = false;
        boolean a = false;
        boolean b = false;
        for (DotGiamGia dgg : getAllMa(maDotGiamGia)) {
            if (dgg.getNgayBatDau() <= millis && millis >= dgg.getNgayKetThuc()) {
                found = true;
            }
        }
        if (found) {
            throw new IllegalArgumentException("Không thể kết thúc do đợt đã kết thúc");
        }
        for (DotGiamGia dgg : getAllMa(maDotGiamGia)) {
            if (dgg.getNgayBatDau() >= millis && millis <= dgg.getNgayKetThuc()) {
                a = true;
            }
        }
        if (a) {
            throw new IllegalArgumentException("Không thể kết thúc do đợt giảm giá đã kết thúc chưa hoạt động");
        }

        int rowsAffected = dotGiamGiaRepository.KetThuc(maDotGiamGia);
        if (rowsAffected == 0) {
            throw new RuntimeException("Áp dụng thất bại");
        }

        return rowsAffected;
    }
}
