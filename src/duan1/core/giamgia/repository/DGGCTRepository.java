/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.core.giamgia.response.DGGCTRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface DGGCTRepository extends GenericRepository<DGGCTRespone>{
    
     List<DGGCTRespone> getAll(String ma);
    
    int ThemDGGCT(DotGiamGiaChiTiet maDotGiamGia);
    int SuaDGG(DotGiamGiaChiTiet maSua,String ma);
    int XoaDGG(String maXoa);
}
