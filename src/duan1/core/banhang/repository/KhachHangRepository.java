/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.banhang.repository;

import duan1.entity.KhachHang;
import duan1.core.banhang.repository.base.GenericRepository;
import java.util.List;

/**
 *
 * @author tuang
 */
public interface KhachHangRepository extends GenericRepository<KhachHang>{
    
    List<KhachHang> getAll();
    
    KhachHang getKhachHangById(String id);
    
    KhachHang createKhachHang(KhachHang khachHang);
}
