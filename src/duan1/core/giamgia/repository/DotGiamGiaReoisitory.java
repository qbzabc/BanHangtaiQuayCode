/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;
import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.entity.DotGiamGia;

import java.util.List;

public interface DotGiamGiaReoisitory extends GenericRepository<DotGiamGia>{
    List<DotGiamGia> getAllHD(long hienTai);
    List<DotGiamGia> getAllKT(long hientai);   
    List<DotGiamGia> getAllCHD(long hientai); 
    List<DotGiamGia> getAll();
    int ThemDGG(DotGiamGia maDotGiamGia);
    int SuaDGG(DotGiamGia maSua,String ma);
    int XoaDGG(String maXoa);
    int ApDung(String maDotGiamGia);
    int KetThuc(String maDotGiamGia);
    List <DotGiamGia> TimKiemDGG(long ngayBatDau,long ngayKetThuc);
    List<DotGiamGia> getAll1(String ma);
 
  
}
