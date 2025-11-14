/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.entity.SanPhamChiTiet;
import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.core.giamgia.repository.impl.SanPhamChiTietResponceImpl;
import duan1.core.giamgia.response.AddSPRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface ADDSanPhamRepository extends GenericRepository<AddSPRespone>{
      List<AddSPRespone> getAll(String ma);
      
      List<AddSPRespone> getAllPhanTam(String phanTram,String maDotGiamGia);  
    
      List<AddSPRespone> getAllTK(String ma,String timKiem);
}
