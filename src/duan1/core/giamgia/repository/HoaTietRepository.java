/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;
import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.entity.HoaTiet;
import duan1.entity.KieuDang;
import java.util.List;
/**
 *
 * @author Admin
 */
public interface HoaTietRepository extends GenericRepository<HoaTiet>{
    
    List<HoaTiet> getAll();
    int ThemHT(HoaTiet maHoaTiet);
    int SuaHT(HoaTiet maSua);
    int XoaHT(String maXoa);
    List <HoaTiet> getMa();
    List<HoaTiet> getTen();
}
