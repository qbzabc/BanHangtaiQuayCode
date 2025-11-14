package duan1.core.nhanvien.repository;

import duan1.core.nhanvien.repository.base.GenericRepository;
import duan1.core.nhanvien.response.UserResponse;
import java.util.List;

public interface UserRespository extends GenericRepository<UserResponse> {

    List<UserResponse> getAllUser(String maNV);

    int SuaTK(String TK, String MK, String maNV);
}
