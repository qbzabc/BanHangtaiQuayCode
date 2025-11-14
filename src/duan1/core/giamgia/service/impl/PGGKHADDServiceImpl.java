/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.core.giamgia.repository.impl.PGGKHADDRepositoryImpl;
import duan1.entity.PhieuGiamGiaKhacHang;
import duan1.core.giamgia.response.PhieuGiamGiaKhachHangRepone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class PGGKHADDServiceImpl {
    
    PGGKHADDRepositoryImpl pggkhRepo;
    
    public PGGKHADDServiceImpl() {
        pggkhRepo = new PGGKHADDRepositoryImpl();
    }
    
    public List<PhieuGiamGiaKhacHang> getAll() {
        return pggkhRepo.getAll();
    }

    public static void main(String[] args) {
        PGGKHADDServiceImpl nv = new PGGKHADDServiceImpl();
        nv.getAll().forEach(nv1 -> System.out.println(nv1.getIdKhachHang()));
    }
    
    public int Them(PhieuGiamGiaKhacHang maThem) {
        List<PhieuGiamGiaKhacHang> list = getAll();
        
        if(maThem.getIdPhieuGiamGia()  == null || maThem.getIdPhieuGiamGia().trim().isEmpty()){
            throw new IllegalArgumentException("Không thoả mã điều kiện nào");
        }
        
        for(PhieuGiamGiaKhacHang pgg :list){
            if(pgg.getIdKhachHang().equalsIgnoreCase(maThem.getIdKhachHang())){
                if(pgg.getIdPhieuGiamGia().equalsIgnoreCase(maThem.getIdPhieuGiamGia())){
                    throw new IllegalArgumentException("Phiếu giảm giá đã tồn tại");
                }
            }
        }
        
        int rowsAffected = pggkhRepo.Them(maThem);
        if (rowsAffected == 0) {
            throw new RuntimeException("Thêm thất bại");
        }
        
        return rowsAffected;        
    }
    
    public int Xoa(String maXoa) {
        return pggkhRepo.Xoa(maXoa);
    }
}
