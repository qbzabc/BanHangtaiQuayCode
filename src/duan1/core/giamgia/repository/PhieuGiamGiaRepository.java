/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.giamgia.repository;

import duan1.core.giamgia.repository.base.GenericRepository;
import duan1.core.giamgia.response.PhieuGiamGiaRespone;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface PhieuGiamGiaRepository extends GenericRepository<PhieuGiamGiaRespone>{
    List<PhieuGiamGiaRespone> getAll();
    List<PhieuGiamGiaRespone> getAllKHD();
    int Them(PhieuGiamGiaRespone maGiamGia);
    int SuaDGG(PhieuGiamGiaRespone maSua,String ma);
    int XoaDGG(String maXoa);
    int ApDung(String ma);
    int KetThuc(String ma);
    int update1(String maMoi , String maCu);
}
