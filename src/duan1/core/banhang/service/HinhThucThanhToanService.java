/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.banhang.service;

import duan1.entity.HinhThucThanhToan;
import java.util.List;

/**
 *
 * @author tuang
 */
public interface HinhThucThanhToanService {
    List<HinhThucThanhToan> getAll();
    
    HinhThucThanhToan gethtttByID(String id);
}
