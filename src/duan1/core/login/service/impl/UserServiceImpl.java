
package duan1.core.login.service.impl;

import duan1.core.login.repository.UserRespository;
import duan1.core.login.repository.impl.UserRepositoryImpl;
import duan1.core.login.response.UserResponse;
import duan1.core.login.service.UserService;
import java.util.List;

public class UserServiceImpl implements UserService{

    private final UserRespository userRespository;
    
    public UserServiceImpl() {
        this.userRespository = new UserRepositoryImpl();
    }
    
    @Override
    public List<UserResponse> getAll() {
        return userRespository.getAllUser();
    }
    
}
