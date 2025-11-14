/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.impl;

import duan1.entity.KichThuoc;
import duan1.core.sanpham.repository.KichThuocRepository;
import duan1.core.sanpham.repository.mapper.mapperReponse.KichThuocMapperRepone;
import duan1.core.sanpham.repository.base.AbstractRepository;
import java.util.List;

/**
 *
 * @author Admin
 */
public class KichThuocRepositoryImpl extends AbstractRepository<KichThuoc> implements KichThuocRepository {

    @Override
    public List<KichThuoc> getAll() {
        String sql = """
                    SELECT id,
                    [ma_kich_thuoc]
                    ,[ten_kich_thuoc]
                    ,trang_thai
                     FROM [kichThuoc]
                    order by created_date DESC
                    """;
        return query(sql, new KichThuocMapperRepone());
    }

    @Override
    public List<KichThuoc> getAllByTrangThai(boolean trangThai) {
        String sql = """
                    SELECT id,
                    [ma_kich_thuoc]
                    ,[ten_kich_thuoc]
                     ,trang_thai
                      FROM [kichThuoc]
                    Where trang_thai = ?
                    order by created_date DESC
                    """;
        return query(sql, new KichThuocMapperRepone(), trangThai);
    }

    @Override
    public int ThemKT(KichThuoc maKichThuoc) {
        String sql = """
                     insert into kichThuoc(ID,ma_kich_thuoc,ten_kich_thuoc,created_date,trang_thai)
                     values (?,?,?,?,?)
                     """;

        setIdAndStatus(maKichThuoc);
        return update(sql, maKichThuoc.getId(), maKichThuoc.getMaKichThuoc(), maKichThuoc.getTenKichThuoc(), maKichThuoc.getCreatedDate(), maKichThuoc.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1);
    }

    @Override
    public int XoaKT(String maXoa) {
        String sql = """
                           UPDATE kichThuoc
                           SET trang_thai = 1 - trang_thai
                           WHERE ma_kich_thuoc = ?                        
                        """;

        return update(sql, maXoa);
    }

    @Override
    public int SuaKT(KichThuoc maSua) {
        String sql = """
                    update kichThuoc
                    set ten_kich_thuoc = ?
                    where ma_kich_thuoc= ?
                    """;

        return update(sql, maSua.getTenKichThuoc(), maSua.getMaKichThuoc());
    }

    @Override
    public List<KichThuoc> getMa() {
        KichThuocRepositoryImpl kt = new KichThuocRepositoryImpl();
        List<KichThuoc> list = kt.getAll();
        list.forEach(kt1 -> System.out.println(kt1.getMaKichThuoc()));
        return list;
    }

    @Override
    public List<KichThuoc> getTen() {
        KichThuocRepositoryImpl kt = new KichThuocRepositoryImpl();
        List<KichThuoc> list = kt.getAll();
        list.forEach(kt1 -> System.out.println(kt1.getTenKichThuoc()));
        return list;
    }

    @Override
    public List<KichThuoc> getAllHD() {
        String sql = """
                    SELECT id,
                    [ma_kich_thuoc]
                    ,[ten_kich_thuoc]
                     ,trang_thai
                    FROM [kichThuoc]
                    Where trang_thai = 0
                    order by ten_kich_thuoc
                    """;
        return query(sql, new KichThuocMapperRepone());
    }

}
