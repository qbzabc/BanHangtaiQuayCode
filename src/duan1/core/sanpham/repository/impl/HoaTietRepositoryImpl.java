/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.impl;

import duan1.entity.HoaTiet;
import duan1.core.sanpham.repository.HoaTietRepository;
import duan1.core.sanpham.repository.mapper.mapperReponse.HoaTietMapperRepone;
import duan1.core.sanpham.repository.base.AbstractRepository;
import java.util.List;

/**
 *
 * @author Admin
 */
public class HoaTietRepositoryImpl extends AbstractRepository<HoaTiet> implements HoaTietRepository {

    @Override
    public List<HoaTiet> getAll() {
        String sql = """
                    SELECT id, 
                    [ma_hoa_tiet]
                    ,[ten_hoa_tiet]
                    ,trang_thai
                      FROM [hoaTiet]
                    order by created_date DESC
                    """;
        return query(sql, new HoaTietMapperRepone());
    }

    @Override
    public List<HoaTiet> getAllHD() {
        String sql = """
                    SELECT id, 
                    [ma_hoa_tiet]
                    ,[ten_hoa_tiet]
                    ,trang_thai
                      FROM [hoaTiet]
                     where trang_thai = 0
                    order by ten_hoa_tiet
                    """;
        return query(sql, new HoaTietMapperRepone());
    }

    @Override
    public List<HoaTiet> getAllTrangThai(boolean trangThai) {
        String sql = """
                    SELECT id, 
                    [ma_hoa_tiet]
                    ,[ten_hoa_tiet]
                    ,trang_thai
                      FROM [hoaTiet]
                    Where trang_thai = ?
                    order by created_date DESC
                    """;
        return query(sql, new HoaTietMapperRepone(), trangThai);
    }

    @Override
    public int ThemHT(HoaTiet maHoaTiet) {
        String sql = """
                     insert into hoaTiet(ID,ma_hoa_tiet,ten_hoa_tiet,created_date,trang_thai)
                     values (?,?,?,?,?)
                     """;

        setIdAndStatus(maHoaTiet);
        return update(sql, maHoaTiet.getId(), maHoaTiet.getMaHoaTiet(), maHoaTiet.getTenHoaTiet(), maHoaTiet.getCreatedDate(), maHoaTiet.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1);
    }

    @Override
    public int SuaHT(HoaTiet maSua) {
        String sql = """
                    update hoaTiet
                    set ten_hoa_tiet =?
                    where ma_hoa_tiet =?
                    """;
        return update(sql, maSua.getTenHoaTiet(), maSua.getMaHoaTiet());
    }

    @Override
    public int XoaHT(String maXoa) {
        String Sql = """
                   UPDATE hoaTiet
                   SET trang_thai = 1 - trang_thai
                   WHERE ma_hoa_tiet = ?
            """;
        return update(Sql, maXoa);
    }

    @Override
    public List<HoaTiet> getMa() {
        HoaTietRepositoryImpl ht = new HoaTietRepositoryImpl();
        List<HoaTiet> list = ht.getAll();
        list.forEach(ht1 -> System.out.println(ht1.getMaHoaTiet()));
        return list;
    }

    @Override
    public List<HoaTiet> getTen() {
        HoaTietRepositoryImpl ht = new HoaTietRepositoryImpl();
        List<HoaTiet> list = ht.getAll();
        list.forEach(ht1 -> System.out.println(ht1.getTenHoaTiet()));
        return list;
    }

}
