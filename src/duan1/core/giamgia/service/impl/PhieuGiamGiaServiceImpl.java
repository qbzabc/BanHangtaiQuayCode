/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.core.giamgia.repository.impl.PhieuGiamGiaRepositoryImpl;
import duan1.core.giamgia.response.PhieuGiamGiaRespone;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JOptionPane;
import java.util.stream.Collectors;

/**
 *
 * @author Admin
 */
public class PhieuGiamGiaServiceImpl {

    PhieuGiamGiaRepositoryImpl phieuGiamGiaRepository;

    public PhieuGiamGiaServiceImpl() {
        phieuGiamGiaRepository = new PhieuGiamGiaRepositoryImpl();
    }

    public List<PhieuGiamGiaRespone> getAll() {
        List<PhieuGiamGiaRespone> lisst = phieuGiamGiaRepository.getAll();

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        for (PhieuGiamGiaRespone x : lisst) {
            String formattedStartDate = formatter.format(new Date(x.getNgayBatDau()));
            String formattedEndDate = formatter.format(new Date(x.getNgayKetThuc()));

            x.setNgayBatDauFormatted(formattedStartDate);
            x.setNgayKetThucFormatted(formattedEndDate);
        }

        return lisst;
    }

    public List<PhieuGiamGiaRespone> getAllKHD() {
        return phieuGiamGiaRepository.getAllKHD();
    }

    public int ThemPgg(PhieuGiamGiaRespone ma) {

        Date ngayGioHienTai = new Date();
        long millis = ngayGioHienTai.getTime();

        List<PhieuGiamGiaRespone> list = getAll();

        if (ma.getMaPhieuGiamGia() == null || ma.getMaPhieuGiamGia().trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa nhập mã phiếu giảm giá");
        }
        
        if (!ma.getMaPhieuGiamGia().matches("^(MPGG)\\d{3}$")) {
              throw new IllegalArgumentException("Mã phiếu giảm giá phải đúng định dạng MPGG + 3 số"); 
        }

        if (ma.getTenPhieuGiamGia() == null || ma.getTenPhieuGiamGia().trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa nhập tên phiếu giảm giá");
        }
        if (ma.getDieuKienNhanPhieu() <= 0) {
            throw new IllegalArgumentException("Điều kiện nhận phiếu lớn hơn 0");
        }
        if (ma.getDieuKienKichHoat() <= 0) {
            throw new IllegalArgumentException("Điều kiện kích hoạt lớn hơn 0");
        }
        if (ma.getPhanTramGiam() <= 0 || ma.getPhanTramGiam() > 100) {
            throw new IllegalArgumentException("Phần trăm phải nằm trong khoảng lớn hơn 0 à nhỏ hơn hoặc bằng 100");
        }
        for (PhieuGiamGiaRespone pgg : getAll()) {
            if (pgg.getMaPhieuGiamGia().equalsIgnoreCase(ma.getMaPhieuGiamGia())) {
                throw new IllegalArgumentException("Mã giảm giá " + pgg.getMaPhieuGiamGia() + " đã tồn tại");
            }
        }

        for (PhieuGiamGiaRespone pgg : getAll()) {
            if (ma.getNgayBatDau() <= pgg.getNgayKetThuc()
                    && ma.getNgayKetThuc() >= pgg.getNgayBatDau()
                    && pgg.getTenPhieuGiamGia().equalsIgnoreCase(ma.getTenPhieuGiamGia())) {
                throw new IllegalArgumentException("Tên giảm giá " + pgg.getTenPhieuGiamGia() + " đã tồn tại");
            }
        }
        for (PhieuGiamGiaRespone pgg : getAll()) {
            if (ma.getNgayBatDau() <= pgg.getNgayKetThuc()
                    && ma.getNgayKetThuc() >= pgg.getNgayBatDau()
                    && pgg.getPhanTramGiam().equals(ma.getPhanTramGiam())) {
                throw new IllegalArgumentException("Phần trăm giảm giá " + pgg.getPhanTramGiam() + " đã tồn tại");
            }
        }

        int rowsAffected = phieuGiamGiaRepository.Them(ma);
        if (rowsAffected == 0) {
            throw new RuntimeException("Thêm thất bại");
        }

        return rowsAffected;

    }

    public int XoaDGG(String maXoa) {

        List<PhieuGiamGiaRespone> list = getAll();
        PhieuGiamGiaRespone phieuXoa = list.stream()
                .filter(pgg -> pgg.getMaPhieuGiamGia().equals(maXoa))
                .findFirst()
                .orElse(null);

        if (phieuXoa == null) {
            throw new RuntimeException("Mã phiếu không tồn tại");
        }

        long now = System.currentTimeMillis();

        if (phieuXoa.getNgayKetThuc() < now) {
            throw new RuntimeException("Không thể xóa phiếu vì đã kết thúc");
        }

        if (phieuXoa.getNgayBatDau() <= now && phieuXoa.getNgayKetThuc() >= now) {
            throw new RuntimeException("Không thể xóa phiếu vì đang hoạt động");
        }

        int rowsAffected = phieuGiamGiaRepository.XoaDGG(maXoa);

        if (rowsAffected == 0) {
            throw new RuntimeException("Xoá thất bại");
        }

        return rowsAffected;
    }

    public int XoaDGGSua(String maXoa) {
        return phieuGiamGiaRepository.XoaDGG(maXoa);
    }

    public int ApDung(String ma) {
        long now = System.currentTimeMillis();
        List<PhieuGiamGiaRespone> list = getAll();

        for (PhieuGiamGiaRespone x : list) {
            if (x.getMaPhieuGiamGia().equalsIgnoreCase(ma)) {
                if (x.getNgayKetThuc() < now) {
                    throw new IllegalArgumentException("Không thể áp dụng do phiếu đã kết thúc");
                }
            }
        }

        for (PhieuGiamGiaRespone x : list) {
            if (x.getMaPhieuGiamGia().equalsIgnoreCase(ma)) {
                if (x.getNgayKetThuc() > now && x.getNgayBatDau() < now) {
                    throw new IllegalArgumentException("Phiếu đang hoạt động");
                }
            }
        }

        List<PhieuGiamGiaRespone> chuaHetHan = new ArrayList<>();

        for (PhieuGiamGiaRespone pgg : list) {
            if (pgg.getNgayKetThuc() >= now) {
                chuaHetHan.add(pgg);
            }
        }

        for (PhieuGiamGiaRespone x : chuaHetHan) {
            for (PhieuGiamGiaRespone y : list) {
                if (y.getMaPhieuGiamGia().equalsIgnoreCase(ma)) {
                    if (y.getNgayKetThuc() > x.getNgayKetThuc()) {
                        if (Float.compare(y.getPhanTramGiam(), x.getPhanTramGiam()) == 0) {
                            throw new IllegalArgumentException("Không thể áp dụng do thời gian giao với phiếu khác có cùng phần trăm giảm");
                        }
                    }
                }
            }
        }

        int rowsAffected = phieuGiamGiaRepository.ApDung(ma);

        if (rowsAffected == 0) {
            throw new RuntimeException("Xoá thất bại");
        }

        return rowsAffected;
    }

    public int KetThuc(String ma) {
        long now = System.currentTimeMillis();
        List<PhieuGiamGiaRespone> list = getAll();

        for (PhieuGiamGiaRespone x : list) {
            if (x.getMaPhieuGiamGia().equalsIgnoreCase(ma)) {
                if (x.getNgayKetThuc() < now) {
                    throw new IllegalArgumentException("Không thể kết thúc do phiếu đã kết thúc");
                }
            }
        }

        for (PhieuGiamGiaRespone x : list) {
            if (x.getMaPhieuGiamGia().equalsIgnoreCase(ma)) {
                if (x.getNgayBatDau() > now) {
                    throw new IllegalArgumentException("Không thể kết thúc do phiếu chưa hoạt động");
                }
            }
        }

        int rowsAffected = phieuGiamGiaRepository.KetThuc(ma);

        if (rowsAffected == 0) {
            throw new RuntimeException("Xoá thất bại");
        }

        return rowsAffected;
    }

    public int Sua(PhieuGiamGiaRespone ma, String maSua) {

        List<PhieuGiamGiaRespone> list = getAll();

        PhieuGiamGiaRespone phieuSua = list.stream()
                .filter(pgg -> pgg.getMaPhieuGiamGia().equals(maSua))
                .findFirst()
                .orElse(null);

        if (ma.getTenPhieuGiamGia() == null || ma.getTenPhieuGiamGia().trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa nhập tên phiếu giảm giá");
        }
        if (ma.getDieuKienNhanPhieu() <= 0) {
            throw new IllegalArgumentException("Điều kiện nhận phiếu lớn hơn 0");
        }
        if (ma.getDieuKienKichHoat() <= 0) {
            throw new IllegalArgumentException("Điều kiện kích hoạt lớn hơn 0");
        }
        if (ma.getPhanTramGiam() <= 0 || ma.getPhanTramGiam() > 100) {
            throw new IllegalArgumentException("Phần trăm phải nằm trong khoảng lớn hơn 0 và nhỏ hơn hoặc bằng 100");
        }

        for (PhieuGiamGiaRespone pgg : getAll()) {
            if (pgg.getPhanTramGiam().equals(ma.getPhanTramGiam())
                    && !pgg.getMaPhieuGiamGia().equals(maSua)) {
                if ((ma.getNgayBatDau() >= pgg.getNgayBatDau() && ma.getNgayBatDau() <= pgg.getNgayKetThuc())
                        || (ma.getNgayKetThuc() >= pgg.getNgayBatDau() && ma.getNgayKetThuc() <= pgg.getNgayKetThuc())) {
                    throw new IllegalArgumentException("Phần trăm giảm giá " + ma.getPhanTramGiam() + " đã tồn tại trong khoảng thời gian này");
                }
            }
        }

        int rowsAffected = phieuGiamGiaRepository.SuaDGG(ma, maSua);
        if (rowsAffected == 0) {
            throw new RuntimeException("Sửa thất bại");
        }

        return rowsAffected;
    }

    public int Update1(String maMoi, String maCu) {
        return phieuGiamGiaRepository.update1(maMoi, maCu);
    }

}
