
package duan1.core.khachhang.service.impl;

import duan1.entity.KhachHang;
import duan1.core.khachhang.repository.impl.KhachHangRepositoryImpl;
import java.util.List;


public class KhachHangService {
    KhachHangRepositoryImpl repo;

    public KhachHangService() {
        repo = new KhachHangRepositoryImpl();
    }

    public List<KhachHang> getAllKhachHang() {
        return repo.getAll();
    }
    

    public int createKhachHang(KhachHang kh) {
        int rowsAffected = repo.createKhachHang(kh);
        if (rowsAffected == 0) {
            throw new RuntimeException("Thêm khách hàng thất bại");
        }

        return rowsAffected;
    }

    public int updateKhachHang(KhachHang kh) {
        int rowsAffected = repo.updateKhachHang(kh);
        if (rowsAffected == 0) {
            throw new RuntimeException("Sửa khách hàng thất bại");
        }

        return rowsAffected;
    }

    public int deleteKhachHang(String maXoa) {
        int rowsAffected = repo.deleteKhachHang(maXoa);
        if (rowsAffected == 0) {
            throw new RuntimeException("Xoá khách hàng thất bại");
        }
        return rowsAffected;
    }

    public List<KhachHang> timKiem(String timKiem) {
        return repo.timKiemKhachHang(timKiem);
    }
}
