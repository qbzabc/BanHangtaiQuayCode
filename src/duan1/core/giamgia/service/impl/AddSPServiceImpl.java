/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.impl.AddSPRepositoryImpl;

/**
 *
 * @author Admin
 */
public class AddSPServiceImpl {
    AddSPRepositoryImpl addSP;
  public AddSPServiceImpl(){
      addSP= new AddSPRepositoryImpl();
  }
  
  public int AddSP(DotGiamGiaChiTiet ma){
      return addSP.AddSP(ma);
  }
  
   public int XoaSP(String maDGGCT){
      return addSP.XoaSP(maDGGCT);
  }
  
}
