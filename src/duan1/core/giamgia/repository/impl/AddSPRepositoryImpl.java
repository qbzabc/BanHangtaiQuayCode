/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.constant.StatusEntity;
import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.AddSPCTRepositpry;
import duan1.core.giamgia.repository.AddSPRepository;
import duan1.core.giamgia.repository.base.AbstractRepository;

/**
 *
 * @author Admin
 */
public class AddSPRepositoryImpl extends AbstractRepository<DotGiamGiaChiTiet> implements AddSPRepository {

    @Override
    public int AddSP(DotGiamGiaChiTiet ma) {
       String sql="""
             insert into dotGiamGiaChiTiet(ID,id_dot_giam_gia,id_san_pham_chi_tiet,phan_tram_giam_gia,trang_thai,created_date)
             values(?,?,?,?,?,?)
             """;
         setIdAndStatus(ma);
       return update(sql, ma.getId(),ma.getIdDotGiamGia(),ma.getIdSanPhamChiTiet(),ma.getPhanTramGiam(),ma.getStatus().toString().equalsIgnoreCase(StatusEntity.ACTIVE.toString()) ? 0 : 1,ma.getCreatedDate());
    }

    @Override
    public int XoaSP(String maDGGCT) {
      String sql="""
                 update dotGiamGiaChiTiet
                 set trang_thai=1
                 where ma_dot_giam_gia_chi_tiet=?
                 """ ;
      return update(sql, maDGGCT);
    }
    
}
