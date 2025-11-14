/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.DGGCTRepository;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.DGGCTMapperRespone;
import duan1.core.giamgia.response.DGGCTRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class DGGCTRepositoryImpl extends AbstractRepository<DGGCTRespone> implements DGGCTRepository{

    @Override
    public List<DGGCTRespone> getAll(String ma) {
       String sql="""
                    select  b.ma_dot_giam_gia,b.ten_dot_giam_gia,a.phan_tram_giam_gia
                    from dotGiamGiaChiTiet a
                    join dotGiamGia b on a.id_dot_giam_gia=b.ID
                    where  b.ma_dot_giam_gia = ? AND  a.trang_thai=0
                    group by b.ma_dot_giam_gia,b.ten_dot_giam_gia,a.phan_tram_giam_gia    
                    
                 
                  """;
       return query(sql, new DGGCTMapperRespone(),ma);
    }

    @Override
    public int ThemDGGCT(DotGiamGiaChiTiet maDotGiamGia) {
       String sql="""
                  insert into dotGiamGiaChiTiet (ID,id_dot_giam_gia,phan_tram_giam_gia,created_date,trang_thai)
                    values (?,?,?,?,?)
                  """;
        setIdAndStatus(maDotGiamGia);
       return update(sql,
                   maDotGiamGia.getId()
                  ,maDotGiamGia.getIdDotGiamGia()
                  ,maDotGiamGia.getPhanTramGiam()
                  ,maDotGiamGia.getCreatedDate()
                  ,maDotGiamGia.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1);
    }

    @Override
    public int SuaDGG(DotGiamGiaChiTiet maSua,String ma) {
    String sql="""
               update dotGiamGiaChiTiet
               set phan_tram_giam_gia=?
               where phan_tram_giam_gia=?
               
               """;
    return update(sql, maSua.getPhanTramGiam(), ma);
    }

    @Override
    public int XoaDGG(String maXoa) {
        String sql="""
                  update dotGiamGiaChiTiet
                  set trang_thai=1
                  where phan_tram_giam_gia=?
                  """;
        return update(sql,maXoa );
         }
    
}
