/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.login.service;

import duan1.core.login.response.UserResponse;
import java.util.List;

public interface UserService {
    
    List<UserResponse> getAll();
    
}
