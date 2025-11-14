/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.impl;

import duan1.entity.MauSac;
import duan1.core.sanpham.repository.MauSacRepository;
import duan1.core.sanpham.repository.mapper.mapperReponse.MauSacMapperRespone;
import duan1.core.sanpham.repository.base.AbstractRepository;
import java.util.List;

/**
 *
 * @author Admin
 */
public class MauSacRepositoryImpl extends AbstractRepository<MauSac> implements MauSacRepository {

    @Override

    public List<MauSac> getAll() {
        String sql = """
             SELECT id,
                     [ma_mau_sac]
                   ,[ten_mau_sac]
                   ,trang_thai
               FROM [mauSac]
               order by created_date DESC
             """;
        return query(sql, new MauSacMapperRespone());
    }

    @Override
    public int ThemMS(MauSac maMauSac) {
        String sql = """
                     insert into mauSac(ID,ma_mau_sac,ten_mau_sac,created_date,trang_thai)
                     values (?,?,?,?,?)
                     """;

        setIdAndStatus(maMauSac);
        return update(sql, maMauSac.getId(), maMauSac.getMaMauSac(), maMauSac.getTenMauSac(), maMauSac.getCreatedDate(), maMauSac.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1);
    }

    @Override
    public int SuaMS(MauSac maSua) {
        String sql = """
                    update mauSac
                    set ten_mau_sac = ?
                    where ma_mau_sac = ? AND trang_thai =0
                    """;
        return update(sql, maSua.getTenMauSac(), maSua.getMaMauSac());
    }

    @Override
    public int XoaMS(String maXoa) {
        String Sql = """
                   UPDATE mauSac
                   SET trang_thai = 1 - trang_thai
                   WHERE ma_mau_sac = ?
            """;
        return update(Sql, maXoa);
    }

    @Override
    public List<MauSac> getMa() {
        MauSacRepositoryImpl ms = new MauSacRepositoryImpl();
        List<MauSac> list = ms.getAll();
        list.forEach(ms1 -> System.out.println(ms1.getMaMauSac()));
        return list;
    }

    @Override
    public List<MauSac> getTen() {
        MauSacRepositoryImpl ms = new MauSacRepositoryImpl();
        List<MauSac> list = ms.getAll();
        list.forEach(ms1 -> System.out.println(ms1.getTenMauSac()));
        return list;
    }

    @Override
    public List<MauSac> getAllHD() {
        String sql = """
             SELECT id,
                     [ma_mau_sac]
                   ,[ten_mau_sac]
                     ,trang_thai
               FROM [mauSac]
               Where trang_thai = 0
               order by ten_mau_sac
             """;
        return query(sql, new MauSacMapperRespone());
    }

    @Override
    public List<MauSac> getAllByTrangThai(boolean trangThai) {
        String sql = """
             SELECT id,
                     [ma_mau_sac]
                   ,[ten_mau_sac]
                     ,trang_thai
               FROM [mauSac]
               Where trang_thai = ?
               order by created_date DESC
             """;
        return query(sql, new MauSacMapperRespone(), trangThai);
    }

}
