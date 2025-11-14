/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.service.impl;

import duan1.entity.HinhThucThanhToan;
import duan1.core.banhang.repository.HinhThucThanhToanRepository;
import duan1.core.banhang.repository.impl.HinhThucThanhToanRepositoryImpl;
import duan1.core.banhang.service.HinhThucThanhToanService;
import java.util.List;

/**
 *
 * @author tuang
 */
public class HinhThucThanhToanServiceImpl implements HinhThucThanhToanService {

    private final HinhThucThanhToanRepository hinhThucThanhToanRepository;

    public HinhThucThanhToanServiceImpl() {
        this.hinhThucThanhToanRepository = new HinhThucThanhToanRepositoryImpl();
    }

    @Override
    public List<HinhThucThanhToan> getAll() {
                return hinhThucThanhToanRepository.getAll();
    }

    @Override
    public HinhThucThanhToan gethtttByID(String id) {
       return hinhThucThanhToanRepository.getHTTTbyID(id);
    }

    
    
}
