
package duan1.core.khachhang.service.impl;

import duan1.entity.LichSuGiaoDich;

import duan1.core.khachhang.repository.impl.LichSuGiaoDichRepositoryImpl;
import java.util.List;


public class LichSuGiaoDichServiceImpl {
    
  private final LichSuGiaoDichRepositoryImpl lichSuGiaoDichRepository;
   
    public LichSuGiaoDichServiceImpl(){
        lichSuGiaoDichRepository = new LichSuGiaoDichRepositoryImpl();
    }
    
    public List<LichSuGiaoDich> getAll(String maKH){
        return lichSuGiaoDichRepository.getAllLS(maKH);
    }
}
