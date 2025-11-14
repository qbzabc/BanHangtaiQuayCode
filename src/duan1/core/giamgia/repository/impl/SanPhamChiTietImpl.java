/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.constant.StatusEntity;
import duan1.entity.SanPhamChiTiet;
import duan1.core.giamgia.repository.SanPhamChiTietRepository;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperEntity.SPCTMapper;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SanPhamChiTietImpl extends AbstractRepository<SanPhamChiTiet> implements duan1.core.giamgia.repository.SanPhamChiTietRepository {

    @Override
    public int themSPCT(SanPhamChiTiet spct) {
        String sql = """
                    INSERT INTO [dbo].[sanPhamChiTiet]
                               ([ID]
                               ,[ma_san_pham_chi_tiet]
                               ,[id_san_pham]
                               ,[ten_san_pham]
                               ,[gia_nhap]
                               ,[so_luong]
                               ,[don_gia]
                               ,[id_mau_sac]
                               ,[id_kich_thuoc]
                               ,[id_chat_lieu]
                               ,[id_kieu_dang]
                               ,[id_hoa_tiet]
                               ,[trang_thai])
                         VALUES
                               (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """;

        setIdAndStatus(spct);
        return update(sql,
                spct.getId(), spct.getMaSPCT(), spct.getIDSanPham(), spct.getTenSanPham(), spct.getGiaNhap(), spct.getSoLuong(), spct.getDonGia(),
                spct.getIdMauSac(), spct.getIdKichThuoc(), spct.getIdChatLieu(), spct.getIdKieuDang(), spct.getIdHoaTiet(),
                spct.getStatus().toString().equalsIgnoreCase(StatusEntity.ACTIVE.toString()) ? 0 : 1);
    }

    @Override
    public int XoaPCT(String maXoa) {
        String sql;
        sql = """
              update sanPhamChiTiet
              set trang_thai = 1
              where ma_san_pham_chi_tiet = ?
              """;

        return update(sql, maXoa);
    }

    @Override
    public int SuaSPCT(SanPhamChiTiet spct) {
        String sql = """
                  
                     UPDATE [dbo].[sanPhamChiTiet]
                        SET 
                           [ten_san_pham] = ?
                           ,[gia_nhap] = ?
                           ,[so_luong] = ?
                           ,[don_gia] = ?
                           ,[id_mau_sac] = ?
                           ,[id_kich_thuoc] = ?
                           ,[id_chat_lieu] = ?
                           ,[id_kieu_dang] = ?
                           ,[id_hoa_tiet] = ?
                      WHERE ma_san_pham_chi_tiet = ?
                     """;

        return update(sql, spct.getTenSanPham(), spct.getGiaNhap(), spct.getSoLuong(), spct.getDonGia(),
                spct.getIdMauSac(), spct.getIdKichThuoc(), spct.getIdChatLieu(), spct.getIdKieuDang(), spct.getIdHoaTiet(), spct.getMaSPCT());
    }

    @Override
    public List<SanPhamChiTiet> getSPCT() {
        String sql = """
                     select * from sanphamchitiet
                     where trang_thai = 0
                     """;
        return query(sql, new SPCTMapper());
    }

}
