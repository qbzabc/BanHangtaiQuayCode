/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;
import duan1.entity.HoaTiet;
import duan1.entity.KichThuoc;
import duan1.core.giamgia.repository.HoaTietRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.HoaTietMapperRepone;
import duan1.core.giamgia.response.responceThuocTinh. HoaTietRespone;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.base.RowMapper;
import java.util.List;
/**
 *
 * @author Admin
 */
public class HoaTietRepositoryImpl extends AbstractRepository<HoaTiet> implements HoaTietRepository{

    @Override
    public List<HoaTiet> getAll() {
        String sql ="""
                    SELECT id, 
                    [ma_hoa_tiet]
                          ,[ten_hoa_tiet]
                      FROM [hoaTiet]
                    Where trang_thai=0;
                    """;
        return query(sql, new HoaTietMapperRepone());
         }

    @Override
    public int ThemHT(HoaTiet maHoaTiet) {
     String sql = """
                     insert into hoaTiet(ID,ma_hoa_tiet,ten_hoa_tiet,creatDate,trang_thai)
                     values (?,?,?,?,?)
                     """;

        setIdAndStatus(maHoaTiet);
        return update(sql, maHoaTiet.getId(), maHoaTiet.getMaHoaTiet(), maHoaTiet.getTenHoaTiet(),maHoaTiet.getCreatedDate(), maHoaTiet.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1); 
   }


    @Override
    public int SuaHT(HoaTiet maSua) {
        String sql ="""
                    update hoaTiet
                    set ten_hoa_tiet =?
                    where ma_hoa_tiet =?
                    """;
        return update(sql, maSua.getTenHoaTiet(),maSua.getMaHoaTiet());
         }

    @Override
    public int XoaHT(String maXoa) {
         String  Sql="""
                   UPDATE hoaTiet
                   SET trang_thai=1
                   WHERE ma_hoa_tiet =?
            """;
         return update(Sql,maXoa);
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
