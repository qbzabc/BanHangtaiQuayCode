/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.impl;

import duan1.entity.SanPham;
import duan1.core.sanpham.repository.base.AbstractRepository;
import duan1.core.sanpham.repository.mapper.mapperEntity.SanPhamMapper;
import java.util.List;
import duan1.core.sanpham.repository.SanPhamRepository;
import duan1.core.sanpham.repository.mapper.mapperEntity.TongBanGhiSPMapper;
import duan1.utils.Helper;

/**
 *
 * @author vuongdactai
 */
public class SanPhamRepositoryImpl extends AbstractRepository<SanPham> implements SanPhamRepository {

    @Override
    public List<SanPham> getAll() {
        String sql = """
                    select id, ma_san_pham, ten_san_pham, trang_thai
                    from sanpham
                    order by created_date DESC
                    """;
        return query(sql, new SanPhamMapper());
    }

    public List<SanPham> getAllByTrangThai() {
        String sql = """
                    select id, ma_san_pham, ten_san_pham, trang_thai
                    from sanpham
                    where trang_thai = 0
                    order by created_date DESC
                    """;
        return query(sql, new SanPhamMapper());
    }

    @Override
    public List<SanPham> getAllTrangThai(boolean trangThai) {
        String sql = """
                    select id, ma_san_pham, ten_san_pham, trang_thai
                    from sanpham
                    where trang_thai = ?
                    order by created_date  DESC
                    """;
        return query(sql, new SanPhamMapper(), trangThai);
    }

    @Override
    public int ThemSp(SanPham sp) {
        String sql = """
                     insert into sanpham(id, ma_san_pham, ten_san_pham, trang_thai, created_date) values
                     (?, ?, ?, ?, ?)
                     """;

        setIdAndStatus(sp);
        String maSP = Helper.genenrateCodeSanPham();
        return update(sql, sp.getId(), maSP, sp.getTenSanPham(), sp.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1, sp.getCreatedDate());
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
        String sqlGetStatus = """
                         select id, ma_san_pham, ten_san_pham, trang_thai
                         from sanpham 
                         where ma_san_pham = ?
                         """;
        List<SanPham> result = query(sqlGetStatus, new SanPhamMapper(), maXoa);

        if (result.isEmpty()) {
            throw new RuntimeException("Không tìm thấy sản phẩm với mã " + maXoa);
        }
        int currentStatus = result.get(0).getStatus().toString().equalsIgnoreCase("active") ? 0 : 1;
        int newStatus = (currentStatus == 0) ? 1 : 0;

        String sqlSanPham = """
                        update sanpham
                        set trang_thai = ?
                        where ma_san_pham = ?
                        """;
        int rowsAffectedSanPham = update(sqlSanPham, newStatus, maXoa);

        String sqlSanPhamChiTiet = """
                               update sanphamchitiet
                               set trang_thai = ?
                               where id_san_pham = (
                                   select id 
                                   from sanpham 
                                   where ma_san_pham = ?
                               )
                               """;
        int rowsAffectedSanPhamChiTiet = update(sqlSanPhamChiTiet, newStatus, maXoa);

        if (rowsAffectedSanPham == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm để cập nhật");
        }

        return rowsAffectedSanPham;
    }

    @Override
    public List<SanPham> getAllByAll(String timKiem, boolean trangThai, int page, int pageSize) {
        String sql = """
                    select  id, ma_san_pham, ten_san_pham,trang_thai
                    from sanpham
                    where (ten_san_pham COLLATE SQL_Latin1_General_CP1_CI_AI like ? or ma_san_pham COLLATE SQL_Latin1_General_CP1_CI_AI like ?) and trang_thai = ?
                    order by created_date  DESC
                    OFFSET ((? - 1) * ?) ROWS
                    FETCH NEXT ? ROWS ONLY
                     """;

        return query(sql, new SanPhamMapper(), "%" + timKiem + "%", "%" + timKiem + "%", trangThai, page, pageSize, pageSize);
    }

    @Override
    public List<SanPham> getTongBanGhi(String timKiem, boolean trangThai) {
        String sql = """
                    select count(id) as tong_ban_ghi
                    from sanPham
                    where (ten_san_pham COLLATE SQL_Latin1_General_CP1_CI_AI like ? or ma_san_pham COLLATE SQL_Latin1_General_CP1_CI_AI like ?) and trang_thai = ?
                    """;
        return query(sql, new TongBanGhiSPMapper(), "%" + timKiem + "%", "%" + timKiem + "%", trangThai);
    }

}
