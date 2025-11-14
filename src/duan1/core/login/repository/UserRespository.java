
package duan1.core.login.repository;

import duan1.core.login.repository.base.GenericRepository;
import duan1.core.login.response.UserResponse;
import java.util.List;

public interface UserRespository extends GenericRepository<UserResponse>{ 
    
    List<UserResponse> getAllUser();
    
}
