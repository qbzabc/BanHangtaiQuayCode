/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.core.giamgia.response.PhieuGiamGiaKhachHangRepone;
import duan1.entity.PhieuGiamGiaKhacHang;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface PGGKGADDRepository extends GenericRepository<PhieuGiamGiaKhacHang>{
    List<PhieuGiamGiaKhacHang> getAll();
    int Them(PhieuGiamGiaKhacHang maThem);
    int Xoa(String maXoa);
}
