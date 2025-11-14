package duan1.core.banhang.repository;

import duan1.entity.HoaDonChiTiet;
import duan1.core.banhang.repository.base.GenericRepository;
import duan1.core.banhang.response.HoaDonChiTietResponse;
import java.util.List;

public interface HoaDonChiTietRepository extends GenericRepository<HoaDonChiTiet>{
    
    List<HoaDonChiTietResponse> findAllHDCTByID(String idHoaDon);
    
    int createHDCT(String idHoaDon,String idSPCT,int soLuong,double donGia);
    
    HoaDonChiTiet getHoaDonChiTietByHoaDonAndSPCT(String idHoaDon,String idSPCT);
    
    int updateHoaDonChiTiet(HoaDonChiTiet hoaDonChiTiet); 
    
    HoaDonChiTiet getHoaDonChiTietById(String id);
    
    int deleteHDCT(String id);
    
    List<HoaDonChiTiet> findAllHDCTByIdHD(String idHoaDon);
}
