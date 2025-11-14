package duan1.core.nhanvien.repository.impl;

import duan1.core.nhanvien.repository.UserRespository;
import duan1.core.nhanvien.repository.base.AbstractRepository;
import duan1.core.nhanvien.repository.mapper.mapperResponse.UserResponseMapper;
import duan1.core.nhanvien.response.UserResponse;
import java.util.List;

public class UserRepositoryImpl extends AbstractRepository<UserResponse> implements UserRespository {

    @Override
    public List<UserResponse> getAllUser(String maNV) {

        String sql = """
                     SELECT nv.[ID]
                           ,[ten_nhan_vien] 
                           ,[ten_dang_nhap] as username
                           ,[mat_khau] as password
                     	  , cv.ten_chuc_vu
                       FROM [Mystery_Fashion].[dbo].[nhanVien] nv
                       LEFT JOIN chucVu cv on nv.id_chuc_vu = cv.ID
                     where ma_nhan_vien =  ?
                     """;

        return query(sql, new UserResponseMapper(), maNV);
    }

    @Override
    public int SuaTK(String TK, String MK, String maNV) {
        String sql="""
                   update nhanvien
                   set ten_dang_nhap = ?, mat_khau = ?
                   where ma_nhan_vien = ?
                   """;
        
        return update(sql,TK, MK, maNV);
    }

}
