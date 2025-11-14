/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.core.giamgia.response.PhieuGiamGiaKhachHangRepone;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface PGGKHRepository extends GenericRepository<PhieuGiamGiaKhachHangRepone>{
     List<PhieuGiamGiaKhachHangRepone> getAll();
     
     List<PhieuGiamGiaKhachHangRepone> getAllTimKiem(String ma);
     
     int Xoa();
}
