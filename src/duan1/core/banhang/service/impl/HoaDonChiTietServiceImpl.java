package duan1.core.banhang.service.impl;

import duan1.core.banhang.repository.DotGiamGiaChiTietRepositry;
import duan1.entity.HoaDonChiTiet;
import duan1.core.banhang.repository.HoaDonChiTietRepository;
import duan1.core.banhang.repository.SPCTResponseRepository;
import duan1.core.banhang.repository.impl.DotGiamGiaChiTietRepositoryImpl;
import duan1.core.banhang.repository.impl.HoaDonChiTietRepositoryImpl;
import duan1.core.banhang.repository.impl.SPCTResponseRepositoryImpl;
import duan1.core.banhang.response.HoaDonChiTietResponse;
import duan1.core.banhang.response.SPCTResponse;
import duan1.core.banhang.service.HoaDonChiTietService;
import duan1.entity.DotGiamGiaChiTiet;
import java.util.List;

public class HoaDonChiTietServiceImpl implements HoaDonChiTietService {

    private final HoaDonChiTietRepository hoaDonChiTietRepository;
    
    private final DotGiamGiaChiTietRepositry dotGiamGiaChiTietRepositry;

    private final SPCTResponseRepository sPCTResponseRepository;

    public HoaDonChiTietServiceImpl() {
        this.hoaDonChiTietRepository = new HoaDonChiTietRepositoryImpl();
        this.sPCTResponseRepository = new SPCTResponseRepositoryImpl();
        this.dotGiamGiaChiTietRepositry = new DotGiamGiaChiTietRepositoryImpl();
    }

    @Override
    public List<HoaDonChiTietResponse> findHDCTResponseByID(String id) {
        List<HoaDonChiTietResponse> hoadons = hoaDonChiTietRepository.findAllHDCTByID(id);
        
        hoadons.forEach(hoadon -> {
            DotGiamGiaChiTiet dggct = dotGiamGiaChiTietRepositry.getDGGCTByIDSPCT(hoadon.getIdSanPhamChiTiet());
            
            if(dggct != null) {
                hoadon.setGiamGia(dggct.getPhanTramGiam());
                hoadon.setDonGiaGiam(hoadon.getDonGia() - (hoadon.getDonGia() * dggct.getPhanTramGiam() / 100));
                hoadon.setThanhTien(hoadon.getDonGiaGiam() * hoadon.getSoLuong());
            } else {
                hoadon.setDonGiaGiam(hoadon.getDonGia());
                hoadon.setThanhTien(hoadon.getDonGiaGiam() * hoadon.getSoLuong());
            }
        });
        
        return hoadons;
    }

    @Override
    public int modifyHDCT(String idHoaDon, String idSPCT, int soLuong) {

        HoaDonChiTiet existsHDCT = hoaDonChiTietRepository.getHoaDonChiTietByHoaDonAndSPCT(idHoaDon, idSPCT);

        SPCTResponse sPCTResponse = sPCTResponseRepository.getSPCTById(idSPCT);

        sPCTResponse.setSoLuong(sPCTResponse.getSoLuong() - soLuong);

        sPCTResponseRepository.updateSPCT(sPCTResponse);

        if (existsHDCT != null) {

            existsHDCT.setSoLuong(soLuong + existsHDCT.getSoLuong());

            return hoaDonChiTietRepository.updateHoaDonChiTiet(existsHDCT);
        }

        return hoaDonChiTietRepository.createHDCT(idHoaDon, idSPCT, soLuong, sPCTResponse.getDonGia());
    }

    @Override
    public int updateSoluongHDCT(String idHDCT, int soLuong) {

        HoaDonChiTiet existsHDCT = hoaDonChiTietRepository.getHoaDonChiTietById(idHDCT);

        if (existsHDCT != null) {

            SPCTResponse sPCTResponse = sPCTResponseRepository.getSPCTById(existsHDCT.getIdSanPhamChiTiet());

            sPCTResponse.setSoLuong(sPCTResponse.getSoLuong() + existsHDCT.getSoLuong() - soLuong);

            sPCTResponseRepository.updateSPCT(sPCTResponse);
            
            existsHDCT.setSoLuong(soLuong);
            
            return hoaDonChiTietRepository.updateHoaDonChiTiet(existsHDCT);
        }
        
        return 0;
    }

    @Override
    public int deleteHDCT(String id, int soLuong) {
        
        SPCTResponse sPCTResponse = sPCTResponseRepository.getSPCTbyIDHDCT(id);
        
        sPCTResponse.setSoLuong(sPCTResponse.getSoLuong() + soLuong);
        
        sPCTResponseRepository.updateSPCT(sPCTResponse);
        
        return hoaDonChiTietRepository.deleteHDCT(id);
    }

}
