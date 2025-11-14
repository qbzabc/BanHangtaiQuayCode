package duan1.core.login.repository.impl;

import duan1.core.login.repository.UserRespository;
import duan1.core.login.repository.base.RowMapper;
import duan1.core.login.response.UserResponse;
import duan1.core.login.repository.base.AbstractRepository;
import duan1.core.login.repository.mapper.mapperresponse.UserResponseMapper;
import java.util.List;

public class UserRepositoryImpl extends AbstractRepository<UserResponse> implements UserRespository {

    @Override
    public List<UserResponse> getAllUser() {
        String sql = """
                     SELECT nv.[ID]
                           ,[ten_nhan_vien] 
                           ,[ten_dang_nhap] as username
                           ,[mat_khau] as password
                     	  , cv.ten_chuc_vu
                       FROM [Mystery_Fashion].[dbo].[nhanVien] nv
                       LEFT JOIN chucVu cv on nv.id_chuc_vu = cv.ID
                     where nv.trang_thai = 0
                     """;

        return query(sql, new UserResponseMapper());
    }
}
