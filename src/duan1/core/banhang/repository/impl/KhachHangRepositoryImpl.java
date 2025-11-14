/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.repository.impl;

import duan1.entity.KhachHang;
import duan1.core.banhang.repository.KhachHangRepository;
import duan1.core.banhang.repository.base.AbstractRepository;
import duan1.core.banhang.repository.mapper.mapperEntity.KhachHangMapper;
import duan1.utils.Helper;
import java.util.List;

/**
 *
 * @author tuang
 */
public class KhachHangRepositoryImpl extends AbstractRepository<KhachHang> implements KhachHangRepository {

    @Override
    public List<KhachHang> getAll() {
        String sql = """
                     SELECT [ID]
                           ,[ma_khach_hang]
                           ,[ten_khach_hang]
                           ,[so_dien_thoai]
                           ,[email]
                           ,[gioi_tinh]
                           ,[trang_thai]
                           ,[created_date]
                       FROM [Mystery_Fashion].[dbo].[khachHang]
                       where  khachhang.trang_thai = 0
                       ORDER BY created_date DESC
                        
                     """;

        return query(sql, new KhachHangMapper());
    }

    @Override
    public KhachHang createKhachHang(KhachHang khachHang) {
        String sql = """
                     INSERT INTO [Mystery_Fashion].[dbo].[khachHang] (
                         [ID],
                         [trang_thai],
                         [created_date],
                         [ma_khach_hang],
                         [ten_khach_hang],
                         [so_dien_thoai],
                         [email],
                         [gioi_tinh]
                     ) VALUES (?, ?, ?, ?, ?, ?, ?, ?);
                     """;
        setIdAndStatus(khachHang);
        return update(sql,
                khachHang.getId(),
                Helper.getStatus(khachHang.getStatus()),
                khachHang.getCreatedDate(),
                khachHang.getMaKhachHang(),
                khachHang.getTenKhachHang(),
                khachHang.getSoDienThoai(),
                khachHang.getEmail(),
                khachHang.isGioiTinh()
        ) > 0 ? khachHang : null;
    }

    @Override
    public KhachHang getKhachHangById(String id) {
        String sql = """
                     SELECT [ID]
                           ,[ma_khach_hang]
                           ,[ten_khach_hang]
                           ,[so_dien_thoai]
                           ,[email]
                           ,[gioi_tinh]
                           ,[trang_thai]
                           ,[created_date]
                       FROM [Mystery_Fashion].[dbo].[khachHang]
                       where id = ? and khachhang.trang_thai = 0
                     """;

        return query(sql, new KhachHangMapper(), id).stream().findFirst().orElseGet(() -> {
            return null;
        });
    }

}
