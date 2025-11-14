/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.core.giamgia.repository.impl.HoaDonGanNhatRepositoryImpl;
import duan1.core.giamgia.response.responceThuocTinh.HoaDonMoiNhatRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public class HDGNServiceImpl {
    HoaDonGanNhatRepositoryImpl hDGNRepository;
    public HDGNServiceImpl(){
        hDGNRepository = new HoaDonGanNhatRepositoryImpl();
    }
    public List<HoaDonMoiNhatRespone> getAll(){
        return hDGNRepository.getAll();
    }
    public List<HoaDonMoiNhatRespone> getAllTK(String ma){
        return hDGNRepository.getAllTK(ma);
    }
}
