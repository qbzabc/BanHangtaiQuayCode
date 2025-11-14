/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.nhanvien.repository;

import duan1.constant.Role;
import duan1.entity.ChucVu;
import duan1.core.nhanvien.repository.base.GenericRepository;
import java.util.List;

/**
 *
 * @author nguye
 */
public interface ChucVuRepository extends GenericRepository<ChucVu>{
    
    List<ChucVu> getAll();
    
    String findIdByName(Role role);
    
}
