/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.core.giamgia.repository.ADDSanPhamRepository;
import duan1.core.giamgia.repository.impl.PGGKHRepositoryImpl;
import duan1.core.giamgia.response.PhieuGiamGiaKhachHangRepone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class PGGKHServiceImpl {
    PGGKHRepositoryImpl pGGKHRepository;
    
    public PGGKHServiceImpl(){
        pGGKHRepository = new PGGKHRepositoryImpl();
    }
    
    public List<PhieuGiamGiaKhachHangRepone> getAll(){
        return pGGKHRepository.getAll();
    }
    
  
    public List<PhieuGiamGiaKhachHangRepone> getAllTK(String ma){
        return pGGKHRepository.getAllTimKiem(ma);
    }
    
    public int Xoa(){
        return pGGKHRepository.Xoa();
    }
}
