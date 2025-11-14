/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.nhanvien.repository.impl;

import duan1.entity.NhanVien;
import duan1.core.nhanvien.repository.base.AbstractRepository;
import duan1.core.nhanvien.repository.NhanVienRepository;
import duan1.core.nhanvien.repository.mapper.mapperEntity.NhanVienMapper;
import duan1.core.nhanvien.repository.mapper.mapperEntity.TKMapper;
import duan1.core.nhanvien.repository.mapper.mapperResponse.NhanVienResponseMapper;
import duan1.core.nhanvien.response.NhanVienResponse;
import duan1.utils.Helper;
import java.util.List;

/**
 *
 * @author nguye
 */
public class NhanVienRepositoryImpl extends AbstractRepository<NhanVien> implements NhanVienRepository {

    private final ChucVuRepositoryImpl ChucVuRepositoryImpl = new ChucVuRepositoryImpl();

    @Override
    public List<NhanVien> getAll() {
        String sql = """
                  SELECT  
                         [ma_nhan_vien]
                        ,[ten_nhan_vien]
                        ,[ngay_sinh]
                        ,[gioi_tinh]
                        ,[dia_chi]
                        ,[email]
                        ,[so_dien_thoai]
                        ,cv.ten_chuc_vu
                        ,nv.[trang_thai]
                    FROM [dbo].[nhanVien] nv
                    JOIN chucVu cv on cv.ID = nv.id_chuc_vu
                    ORDER BY created_date DESC
                  """;
        return query(sql, new NhanVienMapper());
    }

    @Override
    public List<NhanVienResponse> getAllNhanVienResponse() {
        String sql = """
                      SELECT
                        [ma_nhan_vien]
                       ,[ten_nhan_vien]
                       ,[ngay_sinh]
                       ,[gioi_tinh]
                       ,[dia_chi]
                       ,[email]
                       ,[so_dien_thoai]
                       ,cv.ten_chuc_vu
                       ,nv.[trang_thai]
                        FROM [dbo].[nhanVien] nv
                        join chucVu cv on cv.ID = nv.id_chuc_vu
                     ORDER BY created_date DESC
                     """;

        return query(sql, new NhanVienResponseMapper());
    }

    public int createNhanVien(NhanVien nhanVien) {
        String sql = """
                     INSERT INTO nhanVien ([ID], [trang_thai], [created_date], ma_nhan_vien, ten_nhan_vien, ngay_sinh, gioi_tinh, dia_chi, email, so_dien_thoai, id_chuc_vu)
                     VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);
                     """;
        setIdAndStatus(nhanVien);
        String idChucVu = ChucVuRepositoryImpl.findIdByName(nhanVien.getChucVu());
        return update(sql,
                nhanVien.getId(),
                Helper.getStatus(nhanVien.getStatus()),
                Helper.getCurrentTime(),
                nhanVien.getMaNhanVien(),
                nhanVien.getTenNhanVien(),
                nhanVien.getNgaySinh(),
                nhanVien.getGioiTinh(),
                nhanVien.getDiaChi(),
                nhanVien.getEmail(),
                nhanVien.getSoDienThoai(),
                idChucVu
        );
    }

    public int updateNhanVien(NhanVien nhanVien) {
        String sql = """
                    UPDATE nhanVien
                    SET  ten_nhan_vien = ?, ngay_sinh = ?, gioi_tinh = ?, dia_chi = ?, email = ?, so_dien_thoai = ?, id_chuc_vu = ?
                    WHERE ma_nhan_vien = ?;
                    """;
        return update(sql,
                nhanVien.getTenNhanVien(),
                nhanVien.getNgaySinh(),
                nhanVien.getGioiTinh(),
                nhanVien.getDiaChi(),
                nhanVien.getEmail(),
                nhanVien.getSoDienThoai(),
                ChucVuRepositoryImpl.findIdByName(nhanVien.getChucVu()),
                nhanVien.getMaNhanVien()
        );
    }

    public int deleteNhanVien(String maNhanVien) {
        String sql = """
                    update nhanVien
                    set trang_thai = 1 - trang_thai
                    where ma_nhan_vien = ?
                     """;
        return update(sql, maNhanVien);
    }

    public List<NhanVienResponse> searchNhanVien(String timKiem) {
        String sql = """
                     select ma_nhan_vien, ten_nhan_vien, ngay_sinh, gioi_tinh, dia_chi, email,so_dien_thoai,cv.ten_chuc_vu,nv.trang_thai
                      from nhanVien nv
                      join chucVu cv on cv.ID = nv.id_chuc_vu 
                      where (ten_nhan_vien like ? or ma_nhan_vien like ? or so_dien_thoai like ? or dia_chi like ?)
                     ORDER BY created_date DESC
                     """;

        return query(sql, new NhanVienResponseMapper(), "%" + timKiem + "%", "%" + timKiem + "%", "%" + timKiem + "%", "%" + timKiem + "%");
    }

    public List<NhanVienResponse> locNhanVien(Boolean locGioiTinh, Integer locTrangThai) {
        String sql = """
                    select ma_nhan_vien,ten_nhan_vien, ngay_sinh, gioi_tinh, dia_chi, email,so_dien_thoai,cv.ten_chuc_vu,nv.trang_thai
                    from nhanVien nv
                    join chucVu cv on cv.ID = nv.id_chuc_vu 
                    WHERE (gioi_tinh = ? or ? is null) and (nv.trang_thai = ? or ? is null)
                     ORDER BY created_date
                     """;
        return query(sql, new NhanVienResponseMapper(),
                locGioiTinh != null ? (locGioiTinh ? 1 : 0) : locGioiTinh , locGioiTinh, locTrangThai, locTrangThai);

    }

}
