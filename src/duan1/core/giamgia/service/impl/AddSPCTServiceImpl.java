/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;

import duan1.core.giamgia.repository.impl.AddSPCTRepositoryImpl;
import duan1.core.giamgia.response.SanPhamResponseImpl;
import java.util.List;

/**
 *
 * @author Admin
 */
public class AddSPCTServiceImpl {
    AddSPCTRepositoryImpl addSPCT;
    
    public AddSPCTServiceImpl(){
        addSPCT= new AddSPCTRepositoryImpl();
    }

    public List<SanPhamResponseImpl> getAddSPCT(String ma) {
        return addSPCT.getAddSPCT(ma);
    }
      public List<SanPhamResponseImpl> getTKSPCT(String ma,String timKiem) {
        return addSPCT.timKiemSanPham(ma, timKiem);
    }

}


