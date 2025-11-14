/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.entity.DotGiamGiaChiTiet;
import duan1.core.giamgia.repository.AddSPCTRepositpry;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.AddSPCTMapperRepone;
import duan1.core.giamgia.response.SPCTResponseImpl;
import duan1.core.giamgia.response.SanPhamResponseImpl;
import java.util.List;

/**
 *
 * @author Admin
 */
public class AddSPCTRepositoryImpl extends AbstractRepository<SanPhamResponseImpl> implements AddSPCTRepositpry {

    @Override
    public List<SanPhamResponseImpl> getAddSPCT(String ma) {
        String sql = """
                   						 SELECT spct.ID, spct.ma_san_pham_chi_tiet,
                           spct.ten_san_pham 
                    FROM 
                        dotGiamGia dg
                    CROSS JOIN 
                        sanPhamChiTiet spct
                    JOIN mauSac ms ON ms.ID = spct.id_mau_sac
                    JOIN kichThuoc kt ON kt.ID = spct.id_kich_thuoc
                    JOIN kieuDang kd ON kd.ID = spct.id_kieu_dang
                    JOIN chatLieuVai cl ON cl.ID = spct.id_chat_lieu
                    JOIN hoaTiet ht ON ht.ID = spct.id_hoa_tiet
                    LEFT JOIN dotGiamGiaChiTiet dgct 
                        ON dgct.id_dot_giam_gia = dg.ID 
                        AND dgct.id_san_pham_chi_tiet = spct.ID 
                        AND dgct.trang_thai = 0
                    WHERE 
                        dg.ma_dot_giam_gia = ?
                        AND dg.trang_thai = 0
                        AND spct.trang_thai = 0
                        AND dgct.ID IS NULL
                      ORDER BY spct.created_date DESC;
                     
                   """;
        return query(sql, new AddSPCTMapperRepone(), ma);
    }

    @Override
    public List<SanPhamResponseImpl> timKiemSanPham(String ma,String timKiem) {
             String sql="""
                    						SELECT spct.ID, spct.ma_san_pham_chi_tiet,
                               spct.ten_san_pham 
                        FROM 
                            dotGiamGia dg
                        CROSS JOIN 
                            sanPhamChiTiet spct
                        JOIN mauSac ms ON ms.ID = spct.id_mau_sac
                        JOIN kichThuoc kt ON kt.ID = spct.id_kich_thuoc
                        JOIN kieuDang kd ON kd.ID = spct.id_kieu_dang
                        JOIN chatLieuVai cl ON cl.ID = spct.id_chat_lieu
                        JOIN hoaTiet ht ON ht.ID = spct.id_hoa_tiet
                        WHERE 
                            dg.ma_dot_giam_gia = ? 
                            AND dg.trang_thai = 0           
                            AND spct.trang_thai = 0         
                            AND (  NOT EXISTS (
                                    SELECT 1
                                    FROM dotGiamGiaChiTiet dgct
                                    WHERE dgct.id_dot_giam_gia = dg.ID
                                      AND dgct.id_san_pham_chi_tiet = spct.ID  )
                                OR  EXISTS (
                                    SELECT 1
                                    FROM dotGiamGiaChiTiet dgct
                                    WHERE dgct.id_dot_giam_gia = dg.ID
                                      AND dgct.id_san_pham_chi_tiet = spct.ID
                                      AND dgct.trang_thai = 1  ) )
                            AND (spct.ten_san_pham LIKE ? OR spct.ma_san_pham_chi_tiet LIKE ?)
                        ORDER BY spct.created_date DESC;
                        
                        """;
             return query(sql, new AddSPCTMapperRepone(), ma, "%" + timKiem + "%", "%" + timKiem + "%");
    }

}
