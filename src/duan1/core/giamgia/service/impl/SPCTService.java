/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.entity.SanPhamChiTiet;
import duan1.core.giamgia.repository.impl.SanPhamChiTietImpl;
import duan1.core.giamgia.repository.impl.SanPhamChiTietResponceImpl;
import duan1.core.giamgia.response.SPCTResponseImpl;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SPCTService {

    SanPhamChiTietImpl spctImpl;
    SanPhamChiTietResponceImpl ctRe;

    public SPCTService() {
        spctImpl = new SanPhamChiTietImpl();
        ctRe = new SanPhamChiTietResponceImpl();
    }

    public SanPhamChiTiet createSanPhamChiTietFromForm(
            String maSPCT, String idSanPham, String tenSP, String soLuongStr,
            String giaNhapStr, String donGiaStr, String maMauSac, String maKichThuoc,
            String maChatLieu, String maKieuDang, String maHoaTiet) {

        int soLuong;
        try {
            soLuong = soLuongStr.isEmpty() ? 0 : Integer.parseInt(soLuongStr.trim());
            if (soLuong < 0) {
                throw new IllegalArgumentException("Số lượng không được âm");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Số lượng không hợp lệ");
        }

        float giaNhap;
        try {
            giaNhap = giaNhapStr.isEmpty() ? 0.0f : Float.parseFloat(giaNhapStr.trim());
            if (giaNhap < 0) {
                throw new IllegalArgumentException("Giá nhập không được âm");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Giá nhập không hợp lệ");
        }

        float donGia;
        try {
            donGia = donGiaStr.isEmpty() ? 0.0f : Float.parseFloat(donGiaStr.trim());
            if (donGia < 0) {
                throw new IllegalArgumentException("Đơn giá không được âm");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Đơn giá không hợp lệ");
        }

        return new SanPhamChiTiet(maSPCT, idSanPham, tenSP, soLuong, donGia, giaNhap,
                maMauSac, maKichThuoc, maChatLieu, maKieuDang, maHoaTiet);
    }

    public int themSPCT(SanPhamChiTiet spct) {

        if (spct.getMaSPCT() == null || spct.getMaSPCT().trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa nhập mã sản phẩm chi tiết");
        }

        // Lấy danh sách tất cả sản phẩm chi tiết
        List<SPCTResponseImpl> allSanPhamChiTiet = ctRe.getAll();
        boolean found = false; // Biến cờ để kiểm tra mã có tồn tại không
        // Duyệt qua danh sách để tìm mã khớp
        for (SPCTResponseImpl ct : allSanPhamChiTiet) {
            if (ct.getMaSPCT().equalsIgnoreCase(spct.getMaSPCT())) {
                found = true; // Tìm thấy mã, đánh dấu và thoát vòng lặp
                throw new IllegalArgumentException("Mã sản phẩm " + spct.getMaSPCT() + " đã tồn tại");
            }
        }

        if (spct.getIDSanPham() == null || spct.getIDSanPham().trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa sản phẩm để thêm");
        }
        int rowsAffected = spctImpl.themSPCT(spct);
        if (rowsAffected == 0) {
            throw new RuntimeException("Thêm sản phẩm chi tiết thất bại");
        }

        return rowsAffected;
    }

    public int XoaSPCT(String maXoa) {

        if (maXoa == null || maXoa.trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa chọn SPCT để xoá");
        }

        // Lấy danh sách tất cả sản phẩm chi tiết
        List<SPCTResponseImpl> allSanPhamChiTiet = ctRe.getAll();
        boolean found = false; // Biến cờ để kiểm tra mã có tồn tại không
        // Duyệt qua danh sách để tìm mã khớp
        for (SPCTResponseImpl ct : allSanPhamChiTiet) {
            if (ct.getMaSPCT().equalsIgnoreCase(maXoa)) {
                found = true; // Tìm thấy mã, đánh dấu và thoát vòng lặp
                break;
            }
        }
        // Nếu không tìm thấy mã, ném ngoại lệ
        if (!found) {
            throw new IllegalArgumentException("Mã sản phẩm " + maXoa + " không tồn tại");
        }
        
        int rowsAffected = spctImpl.XoaPCT(maXoa);
        if (rowsAffected == 0) {
            throw new RuntimeException("Xoá sản phẩm chi tiết thất bại");
        }

        return rowsAffected;
    }

    public int suaSPCT(SanPhamChiTiet spct) {

        if (spct.getMaSPCT() == null || spct.getMaSPCT().trim().isEmpty()) {
            throw new IllegalArgumentException("Bạn chưa chọn SPCT để Sửa");
        }

        // Lấy danh sách tất cả sản phẩm chi tiết
        List<SPCTResponseImpl> allSanPhamChiTiet = ctRe.getAll();
        boolean found = false; // Biến cờ để kiểm tra mã có tồn tại không
        // Duyệt qua danh sách để tìm mã khớp
        for (SPCTResponseImpl ct : allSanPhamChiTiet) {
            if (ct.getMaSPCT().equalsIgnoreCase(spct.getMaSPCT())) {
                found = true; // Tìm thấy mã, đánh dấu và thoát vòng lặp
                break;
            }
        }
        // Nếu không tìm thấy mã, ném ngoại lệ
        if (!found) {
            throw new IllegalArgumentException("Mã sản phẩm " + spct.getMaSPCT() + " không tồn tại");
        }

        int rowsAffected = spctImpl.SuaSPCT(spct);
        if (rowsAffected == 0) {
            throw new RuntimeException("Sửa sản phẩm chi tiết thất bại");
        }

        return rowsAffected;
    }

}
