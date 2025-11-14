/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.base.GenericRepository;

/**
 *
 * @author Admin
 */
public interface AddSPRepository extends GenericRepository<DotGiamGiaChiTiet>{
    int AddSP(DotGiamGiaChiTiet ma);
    int XoaSP(String maDGGCT);
  
}
