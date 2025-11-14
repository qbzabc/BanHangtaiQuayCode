/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.core.giamgia.repository.impl.ADDSanPhamRepositoryImpl;
import duan1.core.giamgia.response.AddSPRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class AddSanPhamServiceImpl {
     ADDSanPhamRepositoryImpl addSpRepository;
    
    public AddSanPhamServiceImpl(){
        addSpRepository= new ADDSanPhamRepositoryImpl();
    }
      public List<AddSPRespone> getAllAddSP(String ma){
        return addSpRepository.getAll(ma);
    }
       public List<AddSPRespone> getAllPhanTram(String phanTram,String maDotGiamGia){
        return addSpRepository.getAllPhanTam(phanTram,maDotGiamGia);
    }
        public List<AddSPRespone> getAllTK(String ma,String timKiem){
        return addSpRepository.getAllTK(ma,timKiem);
    }
}
