/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.HoaDonMoiNhatMapperRepone;
import duan1.core.giamgia.response.responceThuocTinh.HoaDonMoiNhatRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface HoaDonGanNhatRepository extends GenericRepository<HoaDonMoiNhatRespone>{
    List<HoaDonMoiNhatRespone> getAll();
    
    List<HoaDonMoiNhatRespone> getAllTK(String ma);
}
