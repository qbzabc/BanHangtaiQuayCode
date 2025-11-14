
package duan1.core.banhang.service.impl;

import duan1.core.banhang.repository.HoaDonChiTietRepository;
import duan1.core.banhang.repository.HoaDonRepository;
import duan1.core.banhang.repository.SPCTResponseRepository;
import duan1.core.banhang.repository.impl.HoaDonChiTietRepositoryImpl;
import duan1.core.banhang.repository.impl.HoaDonRepositoryImpl;
import duan1.core.banhang.repository.impl.SPCTResponseRepositoryImpl;
import duan1.core.banhang.response.HoaDonChiTietResponse;
import duan1.core.banhang.response.HoaDonResponse;
import duan1.core.banhang.response.SPCTResponse;
import duan1.core.banhang.service.HoaDonService;
import duan1.entity.HoaDon;
import java.util.List;


public class HoaDonServiceImpl implements HoaDonService{

    private final HoaDonRepository hoaDonRepository;
    
    private final HoaDonChiTietRepository hoaDonChiTietRepository;
        
    private final SPCTResponseRepository sPCTResponseRepository;
    
    public HoaDonServiceImpl() {
        this.hoaDonRepository = new HoaDonRepositoryImpl();
        this.hoaDonChiTietRepository = new HoaDonChiTietRepositoryImpl();
        this.sPCTResponseRepository = new SPCTResponseRepositoryImpl();
    }
    
    @Override
    public List<HoaDonResponse> getAllResponse() {
        return hoaDonRepository.getAllResponse();
    }

    @Override
    public int createHoaDon() {
        return hoaDonRepository.createHoaDon();
    }

    @Override
    public int deleteHoaDon(String id) {
        
        List<HoaDonChiTietResponse> hoaDonChiTiets = hoaDonChiTietRepository.findAllHDCTByID(id);
        
        hoaDonChiTiets.forEach(hdct -> {
                    SPCTResponse sPCTResponse = sPCTResponseRepository.getSPCTbyIDHDCT(hdct.getId());
        
                    sPCTResponse.setSoLuong(sPCTResponse.getSoLuong() + hdct.getSoLuong());

                    sPCTResponseRepository.updateSPCT(sPCTResponse);
                    
                    hoaDonChiTietRepository.deleteHDCT(hdct.getId());
        });
        
        return hoaDonRepository.deleteHoaDon(id);
    }

    @Override
    public int updateKhachHang(String id, String idKhachHang) {
        return hoaDonRepository.updateKhachHang(id, idKhachHang);
    }

    @Override
    public HoaDon getHoaDonById(String id) {
        return hoaDonRepository.getHoaDonById(id);
    }

    @Override
    public int updateHoaDon(HoaDon hoaDon) {
        return hoaDonRepository.updateHoaDon(hoaDon);
    }
    
}
