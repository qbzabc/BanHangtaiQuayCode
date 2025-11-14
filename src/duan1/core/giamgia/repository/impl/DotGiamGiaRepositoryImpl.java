/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.entity.DotGiamGia;
import duan1.core.giamgia.repository.DotGiamGiaReoisitory;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.DotGiamGiaMapperRespone;
import java.util.List;

public class DotGiamGiaRepositoryImpl extends AbstractRepository<DotGiamGia> implements DotGiamGiaReoisitory{

    @Override
    public List<DotGiamGia> getAllHD(long hienTai) {
    String sql="""
               SELECT [ID]
                     ,[ma_dot_giam_gia]
                     ,[ten_dot_giam_gia]
                     ,[ngay_bat_dau]
                     ,[ngay_ket_thuc]
                 FROM [dotGiamGia]
                 where trang_thai=0 AND ngay_bat_dau <= ? AND ngay_ket_thuc>= ?
                 ORDER BY ngay_ket_thuc DESC;
               

               """; 
    return query(sql, new DotGiamGiaMapperRespone(),hienTai,hienTai);
    
    }

    @Override
    public int ThemDGG(DotGiamGia maDotGiamGia) {
    String sql="""
                insert into dotGiamGia(ID,ma_dot_giam_gia,ten_dot_giam_gia,ngay_bat_dau,ngay_ket_thuc,trang_thai,created_date)
                 values (?,?,?,?,?,?,?)
               """;  
        setIdAndStatus(maDotGiamGia);
        return update(sql, maDotGiamGia.getId()
                ,maDotGiamGia.getMaDotGiamGia()
                ,maDotGiamGia.getTenDotGiamGia()
                ,maDotGiamGia.getNgayBatDau()
                ,maDotGiamGia.getNgayKetThuc()
                ,maDotGiamGia.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1
                ,maDotGiamGia.getCreatedDate());
    }

    @Override
    public int SuaDGG(DotGiamGia maSua,String ma) {
        String sql ="""
                    update dotGiamGia
                    set ten_dot_giam_gia=?,
                        ngay_bat_dau=?,
                        ngay_ket_thuc=?
                    where ma_dot_giam_gia=?
                    """;
        return update(sql, maSua.getTenDotGiamGia(),maSua.getNgayBatDau(),maSua.getNgayKetThuc(),ma);
    }

    @Override
    public int XoaDGG(String maXoa) {
          String  Sql="""
                   update dotGiamGia
                     set trang_thai=1
                     where ma_dot_giam_gia=?
            """;
       
       return update(Sql,maXoa);}

    @Override
    public List<DotGiamGia> getAllKT(long hientai) {
    String sql="""
               SELECT [ID]
                     ,[ma_dot_giam_gia]
                     ,[ten_dot_giam_gia]
                     ,[ngay_bat_dau]
                     ,[ngay_ket_thuc]
                 FROM [dotGiamGia]
                 where ngay_ket_thuc < ? AND trang_thai=0
                ORDER BY  [ngay_ket_thuc] DESC;

               """; 
    return query(sql, new DotGiamGiaMapperRespone(),hientai);  }

    @Override
    public List<DotGiamGia> getAllCHD(long hientai) {
    String sql="""
               SELECT [ID]
                     ,[ma_dot_giam_gia]
                     ,[ten_dot_giam_gia]
                     ,[ngay_bat_dau]
                     ,[ngay_ket_thuc]
                 FROM [dotGiamGia]
                 where ngay_bat_dau> ? AND trang_thai=0
                ORDER BY  [ngay_ket_thuc] DESC;

               """; 
    return query(sql, new DotGiamGiaMapperRespone(),hientai); }

    @Override
    public List<DotGiamGia> getAll() {
   String sql="""
               SELECT [ID]
                     ,[ma_dot_giam_gia]
                     ,[ten_dot_giam_gia]
                     ,[ngay_bat_dau]
                     ,[ngay_ket_thuc]
                 FROM [dotGiamGia]
              where trang_thai=0 
              ORDER BY  [ngay_ket_thuc] DESC;
               """; 
    return query(sql, new DotGiamGiaMapperRespone());  }

   
    @Override
    public List<DotGiamGia> TimKiemDGG(long ngayBatDau,long ngayKetThuc) {
        String sql="""
               SELECT [ID]
                     ,[ma_dot_giam_gia]
                     ,[ten_dot_giam_gia]
                     ,[ngay_bat_dau]
                     ,[ngay_ket_thuc]
                 FROM [dotGiamGia]
                 where ngay_bat_dau >= ? AND ngay_ket_thuc <= ? 
               """ ;   
    return query(sql, new DotGiamGiaMapperRespone(),ngayBatDau,ngayKetThuc);
    }

    @Override
    public int ApDung(String maDotGiamGia) {
     String sql="""
                 update dotGiamGia
                 set  ngay_bat_dau =  DATEDIFF_BIG(MILLISECOND, '1970-01-01 00:00:00.000', SYSUTCDATETIME())
                 where ma_dot_giam_gia=?
                """;
     return update(sql,maDotGiamGia);
    }

    @Override
    public int KetThuc(String maDotGiamGia) {
   String sql="""
                 update dotGiamGia
                 set ngay_ket_thuc = DATEDIFF_BIG(MILLISECOND, '1970-01-01 00:00:00.000', SYSUTCDATETIME())
                 where ma_dot_giam_gia=?
                """;
     return update(sql,maDotGiamGia);
    }

    @Override
    public List<DotGiamGia> getAll1(String ma) {
     String sql="""
               SELECT [ID]
                     ,[ma_dot_giam_gia]
                     ,[ten_dot_giam_gia]
                     ,[ngay_bat_dau]
                     ,[ngay_ket_thuc]
                 FROM [dotGiamGia]
              where trang_thai=0 AND ma_dot_giam_gia = ?
              ORDER BY  [ngay_ket_thuc] DESC;
               """; 
    return query(sql, new DotGiamGiaMapperRespone() , ma);
    }
  
}
