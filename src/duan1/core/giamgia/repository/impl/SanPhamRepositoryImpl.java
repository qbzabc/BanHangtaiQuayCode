/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.entity.SanPham;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperEntity.SanPhamMapper;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SanPhamRepositoryImpl extends AbstractRepository<SanPham> implements duan1.core.giamgia.repository.SanPhamRepository {

    @Override
    public List<SanPham> getAll() {
        String sql = """
                    select id, ma_san_pham, ten_san_pham
                    from sanpham
                     where trang_thai = 0
                    """;
        return query(sql, new SanPhamMapper());
    }

    @Override
    public int ThemSp(SanPham sp) {
        String sql = """
                     insert into sanpham(id, ma_san_pham, ten_san_pham, trang_thai) values
                     (?, ?, ?, ?)
                     """;

        setIdAndStatus(sp);

        return update(sql, sp.getId(), sp.getMaSanPham(), sp.getTenSanPham(), sp.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1);
    }

    @Override
    public int SuaSP(SanPham sp) {
        String sql = """
                     update sanPham 
                     set ten_san_pham = ?
                     where ma_san_pham = ?
                     """;
        return update(sql, sp.getTenSanPham(), sp.getMaSanPham());
    }

    @Override
    public int XoaSP(String maXoa) {
        String sql = """
                     update sanPham
                     set trang_thai = 1
                     where ma_san_pham = ?
                     """;
        return update(sql, maXoa);
    }

    @Override
    public List<SanPham> timKiemSanPham(String timKiem) {
        String sql = """
                     select  id, ma_san_pham, ten_san_pham
                     from sanpham
                     where trang_thai = 0 and (ten_san_pham like ? or ma_san_pham like ?)
                     """;

        return query(sql, new SanPhamMapper(), "%" + timKiem + "%", "%" + timKiem + "%");
    }

}
