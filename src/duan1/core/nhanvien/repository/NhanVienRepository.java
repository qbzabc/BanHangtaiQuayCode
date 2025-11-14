/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.nhanvien.repository;

import duan1.entity.NhanVien;
import duan1.core.nhanvien.repository.base.GenericRepository;
import duan1.core.nhanvien.response.NhanVienResponse;
import java.util.List;

/**
 *
 * @author nguye
 */
public interface NhanVienRepository extends GenericRepository<NhanVien> {

    List<NhanVien> getAll();

    List<NhanVienResponse> getAllNhanVienResponse();

}
