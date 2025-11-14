
package duan1.core.khachhang.repository.impl;

import duan1.entity.KhachHang;
import duan1.core.khachhang.repository.base.AbstractRepository;
import java.util.List;
import duan1.core.khachhang.repository.KhachHangRepository;
import duan1.core.khachhang.repository.mapper.mapperEntity.KhachHangMapper;

public class KhachHangRepositoryImpl extends AbstractRepository<KhachHang> implements KhachHangRepository {

    @Override
    public List<KhachHang> getAll() {
        String sql = """
                     SELECT 
                          [ID]
                                  ,[ma_khach_hang]
                                  ,[ten_khach_hang]
                                  ,[so_dien_thoai]
                                  ,[email]
                                  ,[gioi_tinh]
                                  ,[trang_thai]
                                  ,[created_date]
                       FROM khachHang
                       ORDER BY created_date DESC; 
                     """;
        return query(sql, new KhachHangMapper());
    }

    @Override
    public int updateKhachHang(KhachHang maSua) {
        String sql = """
                    UPDATE khachHang
                    set 
                        ten_khach_hang =?,so_dien_thoai = ? , email = ?, gioi_tinh = ? , trang_thai = ?
                    where ma_khach_hang=?
                    """;

        return update(sql,
                maSua.getTenKhachHang(),
                maSua.getSoDienThoai(),
                maSua.getEmail(),
                maSua.isGioiTinh(),
                maSua.getStatus().toString().equalsIgnoreCase("active") ? 0 : 1,
                maSua.getMaKhachHang()
        );
    }

    @Override
    public int deleteKhachHang(String maXoa) {
        String sql = """
                     update khachHang
                     set trang_thai = 1 - trang_thai
                     where ma_khach_hang = ?
                     """;

        return update(sql, maXoa);
    }
    
    public List<KhachHang> timKiemKhachHang(String timKiem) {
        String sql = """
                     select ID, ma_khach_hang, ten_khach_hang, so_dien_thoai, email, gioi_tinh, trang_thai, created_date
                     from khachHang
                     where (ten_khach_hang like ? or ma_khach_hang like ? or so_dien_thoai like ?)
                     """;

        return query(sql, new KhachHangMapper(), "%" + timKiem + "%", "%" + timKiem + "%","%" + timKiem + "%" );
    }

    @Override
    public int createKhachHang(KhachHang kH) {
        String sql;
        sql = """
              INSERT INTO [dbo].[khachHang]
                         ([ID]
                         ,[ma_khach_hang]
                         ,[ten_khach_hang]
                         ,[so_dien_thoai]
                         ,[email]
                         ,[gioi_tinh]
                         ,[trang_thai]
                         ,[created_date])
                   VALUES
              	(?,?,?,?,?,?,?,?);
              """;

        setIdAndStatus(kH);
        return update(sql,
                kH.getId(),
                kH.getMaKhachHang(),
                kH.getTenKhachHang(),
                kH.getSoDienThoai(),
                kH.getEmail(),
                kH.isGioiTinh(),
                kH.getStatus().toString().equalsIgnoreCase("Active") ? 0 : 1,
                kH.getCreatedDate()
        );
    }

}
