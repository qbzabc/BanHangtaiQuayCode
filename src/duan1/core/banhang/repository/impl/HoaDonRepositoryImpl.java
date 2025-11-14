package duan1.core.banhang.repository.impl;

import duan1.constant.GlobalVariablesConstant;
import duan1.entity.HoaDon;
import duan1.core.banhang.repository.HoaDonRepository;
import duan1.core.banhang.repository.base.AbstractRepository;
import duan1.core.banhang.repository.mapper.mapperEntity.HoaDonMapper;
import duan1.core.banhang.repository.mapper.mapperResponse.HoadonResponseMapper;
import duan1.core.banhang.response.HoaDonResponse;
import duan1.utils.GlobalVariable;
import duan1.utils.Helper;
import java.util.List;

public class HoaDonRepositoryImpl extends AbstractRepository<HoaDon> implements HoaDonRepository {

    @Override
    public List<HoaDonResponse> getAllResponse() {
        String sql = """
                            SELECT 
                                hd.ID,
                                hd.[ma_hoa_don],
                                nv.ten_nhan_vien AS nhanVien,
                                hd.[ngay_thanh_toan],
                                hd.[tinh_trang],
                                SUM(hdct.so_luong) AS tongSanPham,
                                hd.[trang_thai],
                                hd.[created_date],
                                hd.[mo_ta]
                            FROM [Mystery_Fashion].[dbo].[hoaDon] hd
                            LEFT JOIN nhanVien nv 
                                ON hd.id_nhan_vien = nv.ID
                            LEFT JOIN hoaDonChiTiet hdct 
                                ON hd.ID = hdct.id_hoa_don
                            where tinh_trang = 0 and hd.trang_thai = 0
                            GROUP BY  
                                hd.ID,
                                hd.[ma_hoa_don],
                                nv.ten_nhan_vien,
                                hd.[ngay_thanh_toan],
                                hd.[tinh_trang],
                                hd.[trang_thai],
                                hd.[created_date],
                                hd.[mo_ta]
                            ORDER BY 
                                hd.[created_date] DESC;
                     """;
        return query(sql, new HoadonResponseMapper());
    }

    @Override
    public int createHoaDon() {
        String sql = """
                       insert into hoaDon(id, trang_thai, created_date, [id_hinh_thuc_thanh_toan],ma_hoa_don, id_nhan_vien, tinh_trang, ngay_thanh_toan) 
                       values (?,?,?,?,?,?,?,?)
                     """;
        HoaDon hoaDon = new HoaDon();
        setIdAndStatus(hoaDon);
        hoaDon.setMaHoaDon(Helper.genenrateCodeHoaDon());
        return update(sql,
                hoaDon.getId(),  
                Helper.getStatus(hoaDon.getStatus()),
                hoaDon.getCreatedDate(),
                "896060F5-C53E-459B-9250-C7F6493A8FBA",
                hoaDon.getMaHoaDon(),
                GlobalVariable.getGlobalvariables(GlobalVariablesConstant.USER_CURRENT_ID),
                0,
                Helper.getCurrentTime()
        );
    }

    @Override
    public int deleteHoaDon(String id) {
        String sql = """
                     delete hoaDon where id = ?
                     """;

        return update(sql, id);
    }

    @Override
    public int updateKhachHang(String id, String idKhachHang) {
        String sql = """
                       update hoaDon set id_khach_hang = ? where id = ?
                     """;

        return update(sql, idKhachHang, id);
    }

    @Override
    public HoaDon getHoaDonById(String id) {
        String sql = """
                     SELECT [ID]
                           ,[ma_hoa_don]
                           ,[id_nhan_vien]
                           ,[id_khach_hang]
                           ,[id_phieu_giam_gia_khach_hang]
                           ,[id_hinh_thuc_thanh_toan]
                           ,[tinh_trang]
                           ,[trang_thai]
                           ,[created_date]
                           ,[mo_ta]
                           ,[ngay_thanh_toan]
                       FROM [Mystery_Fashion].[dbo].[hoaDon]
                       where id = ? and hoadon.trang_thai = 0
                     """;

        return query(sql, new HoaDonMapper(), id).stream().findFirst().orElseGet(() -> {
            return null;
        });
    }

    @Override
    public int updateHoaDon(HoaDon hoaDon) {
        String sql = """
                     UPDATE [Mystery_Fashion].[dbo].[hoaDon]
                     SET 
                         [ma_hoa_don] = ?, 
                         [id_nhan_vien] = ?, 
                         [id_khach_hang] = ?, 
                         [id_phieu_giam_gia_khach_hang] = ?, 
                         [id_hinh_thuc_thanh_toan] = ?, 
                         [tinh_trang] = ?, 
                         [trang_thai] = ?, 
                         [mo_ta] = ?, 
                         [ngay_thanh_toan] = ?
                     WHERE [ID] = ? and hoadon.trang_thai = 0
                     """;

        return update(sql,
                hoaDon.getMaHoaDon(),
                hoaDon.getIdNhanVien(),
                hoaDon.getIdKhachHang(),
                hoaDon.getIdPhieuGiamGia(),
                hoaDon.getIdHinhThucThanhToan(),
                hoaDon.isTinhTrang(),
                Helper.getStatus(hoaDon.getStatus()),
                hoaDon.getMoTa(), 
                hoaDon.getNgayThanhToan(),
                hoaDon.getId()
        );
    }

}
