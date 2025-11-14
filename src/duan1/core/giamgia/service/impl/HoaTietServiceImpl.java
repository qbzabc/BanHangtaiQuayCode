/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;
import duan1.entity.HoaTiet;
import duan1.entity.KichThuoc;
import duan1.core.giamgia.repository.impl.HoaTietRepositoryImpl;
import duan1.core.giamgia.response.responceThuocTinh.HoaTietRespone;
import java.util.List;
/**
 *
 * @author Admin
 */
public class HoaTietServiceImpl {
    HoaTietRepositoryImpl hoaTietRepository;

    public HoaTietServiceImpl() {
        hoaTietRepository=new HoaTietRepositoryImpl();
    }
    public List<HoaTiet> getAllHoaTiet(){
        return hoaTietRepository.getAll();
    }
     public int XoaHT(String maSua){
        return hoaTietRepository.XoaHT(maSua);
    }
     public int ThemHT(HoaTiet maHoaTiet){
         return hoaTietRepository.ThemHT(maHoaTiet);
     }
     public int SuaHT(HoaTiet maHoaTiet){
         return hoaTietRepository.SuaHT(maHoaTiet);
     }
      public  List<HoaTiet> getMa(){
          return hoaTietRepository.getMa();
      }
      public  List<HoaTiet> getTen(){
          return hoaTietRepository.getTen();
      }
}
