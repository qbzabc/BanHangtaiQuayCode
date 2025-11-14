/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;
import duan1.entity.KieuDang;
import duan1.entity.MauSac;
import duan1.core.giamgia.repository.impl.KieuDangRepositoryImpl;
import duan1.core.giamgia.response.responceThuocTinh.KieuDangRespone;
import java.util.List;
/**
 *
 * @author Admin
 */
public class KieuDangServiceImpl {
    KieuDangRepositoryImpl kieuDangRepository;

    public KieuDangServiceImpl() {
        kieuDangRepository = new KieuDangRepositoryImpl();
    }
    public List<KieuDang> getAllKieuDang(){
        return kieuDangRepository.getAll();
    }
    public int XoaKD(String maXoa){
        return kieuDangRepository.XoaKD(maXoa);
    }
      public int ThemKD(KieuDang maKieuDang ){
      return kieuDangRepository.ThemKD(maKieuDang);
  }
      public int SuaKD(KieuDang maKieuDang){
          return kieuDangRepository.SuaKD(maKieuDang);
      }
      
      public  List<KieuDang> getMa(){
          return kieuDangRepository.getMa();
      }
      public  List<KieuDang> getTen(){
          return kieuDangRepository.getTen();
      }
      




}
