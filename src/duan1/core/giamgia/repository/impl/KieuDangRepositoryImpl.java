/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;
import duan1.entity.KieuDang;
import duan1.entity.MauSac;
import duan1.core.giamgia.repository.KieuDangRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.KieuDangMapperRepone;
import duan1.core.giamgia.response.responceThuocTinh.KieuDangRespone;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.base.RowMapper;
import java.util.List;
/**
 *
 * @author Admin
 */
public class KieuDangRepositoryImpl extends AbstractRepository<KieuDang> implements KieuDangRepository{

    @Override
    public List<KieuDang> getAll() {
        String sql ="""
                    SELECT id,
                    [ma_kieu_dang]
                          ,[ten_kieu_dang]
                         
                      FROM [kieuDang]
                    Where trang_thai=0;
                    """;
        return query(sql, new KieuDangMapperRepone());
    }

    @Override
    public int ThemKD(KieuDang maKieuDang) {
       String sql = """
                     insert into kieuDang(ID,ma_kieu_dang,ten_kieu_dang,creatDate,trang_thai)
                     values (?,?,?,?,?)
                     """;

        setIdAndStatus(maKieuDang);
        return update(sql, maKieuDang.getId(), maKieuDang.getMaKieuDang(), maKieuDang.getTenKieuDang(),maKieuDang.getCreatedDate(), maKieuDang.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1); 
    }

    @Override
    public int SuaKD(KieuDang maSua) {
        String sql ="""
                    update kieuDang
                    set ten_kieu_dang =?
                    where ma_kieu_dang =?
                    """;
        return update(sql, maSua.getTenKieuDang(),maSua.getMaKieuDang());
    }

    @Override
    public int XoaKD(String maXoa) {
        String  Sql="""
                   UPDATE kieuDang
                   SET trang_thai=1
                   WHERE ma_kieu_dang =?
            """;
        return update(Sql, maXoa);
     }

    @Override
    public List<KieuDang> getMa() {
      KieuDangRepositoryImpl kd = new KieuDangRepositoryImpl();
        List<KieuDang> list = kd.getAll();    
            list.forEach(kd1 -> System.out.println(kd1.getMaKieuDang()));
        return list;
    }

    @Override
    public List<KieuDang> getTen() {
         KieuDangRepositoryImpl kd = new KieuDangRepositoryImpl();
        List<KieuDang> list = kd.getAll();    
            list.forEach(kd1 -> System.out.println(kd1.getTenKieuDang()));
        return list;   }


    
}
