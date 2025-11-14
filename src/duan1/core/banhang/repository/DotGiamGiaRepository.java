/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.banhang.repository;

import duan1.entity.DotGiamGia;
import java.util.List;

/**
 *
 * @author tuang
 */
public interface DotGiamGiaRepository {
    
    List<DotGiamGia> getDotGiamGiaByIDSPCT(String idSPCT);
        
}
