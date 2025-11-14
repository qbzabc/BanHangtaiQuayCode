/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;
import duan1.entity.MauSac;
import duan1.core.giamgia.repository.impl.MauSacRepositoryImpl;
import duan1.core.giamgia.response.responceThuocTinh.MauSacRespone;
import java.util.List;

/**
 *
 * @author Admin
 */

public class MauSacServiceImpl  {
     MauSacRepositoryImpl mauSacRepository;

    public MauSacServiceImpl() {
    mauSacRepository = new MauSacRepositoryImpl();
    }
     
    public List<MauSac> getAllMauSac(){
       return mauSacRepository.getAll();
    }
    
    
  public int XoaMS(String maXoa){
      return mauSacRepository.XoaMS(maXoa);
  }
  public int ThemMS(MauSac maMauSac){
      return mauSacRepository.ThemMS(maMauSac);
  }
  public int SuaMS(MauSac maMauSac){
      return mauSacRepository.SuaMS(maMauSac);
  }
  public List<MauSac> getMa(){
      return mauSacRepository.getMa();
  }
  public List<MauSac> getTen(){
      return mauSacRepository.getTen();
  }
    
    
}

