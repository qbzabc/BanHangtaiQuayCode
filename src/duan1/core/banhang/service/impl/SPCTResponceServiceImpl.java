/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.banhang.service.impl;

import duan1.core.banhang.repository.impl.SPCTResponseRepositoryImpl;
import duan1.core.banhang.response.SPCTResponse;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public class SPCTResponceServiceImpl {

    SPCTResponseRepositoryImpl chiTietRepositoryImpl;

    public SPCTResponceServiceImpl() {
        chiTietRepositoryImpl = new SPCTResponseRepositoryImpl();
    }

    public List<SPCTResponse> getAllChiTiet() {
        return chiTietRepositoryImpl.getAll();
    }

    public List<SPCTResponse> search(String search) {
        return chiTietRepositoryImpl.getAll(search);
    }

    public SPCTResponse getSPCTResponseById(String id) {
        return chiTietRepositoryImpl.getSPCTById(id);
    }
}
