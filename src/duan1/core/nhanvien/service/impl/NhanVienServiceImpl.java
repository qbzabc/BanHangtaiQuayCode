/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.nhanvien.service.impl;

import duan1.core.nhanvien.repository.impl.NhanVienRepositoryImpl;
import duan1.core.nhanvien.repository.impl.UserRepositoryImpl;
import duan1.entity.NhanVien;
import duan1.core.nhanvien.response.NhanVienResponse;
import duan1.core.nhanvien.response.UserResponse;
import duan1.core.nhanvien.service.NhanVienService;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author nguye
 */
public class NhanVienServiceImpl implements NhanVienService {
    
    private final NhanVienRepositoryImpl nhanVienRepository;
    private UserRepositoryImpl usri;
    
    public NhanVienServiceImpl() {
        nhanVienRepository = new NhanVienRepositoryImpl();
        usri = new UserRepositoryImpl();
    }
    
    public List<UserResponse> getTK(String maNV) {
        return usri.getAllUser(maNV);
    }
    
    public int SuaTK(String TK, String MK, String maNV) {
        return usri.SuaTK(TK, MK, maNV);
    }
    
    @Override
    public List<NhanVienResponse> getAll() {
        return nhanVienRepository.getAllNhanVienResponse();
    }
    
    public boolean createNhanVien(NhanVien nhanVien) {
        if (nhanVien.getMaNhanVien() == null || nhanVien.getMaNhanVien().isEmpty()) {
            System.out.println("Lỗi : Mã nhân viên không được để trống.");
            return false;
        }      
        
        return nhanVienRepository.createNhanVien(nhanVien) > 0;
    }
    
    @Override
    public boolean upDateNhanVien(NhanVien nhanVien) {
        if (nhanVien.getMaNhanVien() == null || nhanVien.getMaNhanVien().isEmpty()) {
            System.out.println("Lỗi : Mã nhân viên không được để trống.");
            return false;
        }
        
        return nhanVienRepository.updateNhanVien(nhanVien) > 0;
    }
    
    public boolean deleteNhanVien(String maNhanVien) {
        if (maNhanVien == null || maNhanVien.isEmpty()) {
            System.out.println("Lỗi : Mã nhân viên không hợp lệ. ");
            return false;
        }
        return nhanVienRepository.deleteNhanVien(maNhanVien) > 0;
    }
    
    public List<NhanVienResponse> searchNhanVien(String timKiem) {
        return nhanVienRepository.searchNhanVien(timKiem);
    }
    
    public List<NhanVienResponse> getLocNhanVien(Boolean locGioiTinh, Integer locTrangThai) {
        return nhanVienRepository.locNhanVien(locGioiTinh, locTrangThai);
    }
    
    public boolean exportNhanVienToExcel(String filePath) {
        List<NhanVienResponse> danhSach = nhanVienRepository.getAllNhanVienResponse();
        
        try ( Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Danh sách nhân viên");
            
            Row header = sheet.createRow(0);
            String[] columns = {"Mã NV", "Tên", "Ngày sinh", "Giới tính", "Địa chỉ", "Email", "SĐT", "Chức vụ", "Trạng thái"};
            for (int i = 0; i < columns.length; i++) {
                header.createCell(i).setCellValue(columns[i]);
            }
            
            int rowNum = 1;
            for (NhanVienResponse nv : danhSach) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(nv.getMaNhanVien());
                row.createCell(1).setCellValue(nv.getTenNhanVien());
                row.createCell(2).setCellValue(nv.getNgaySinh());
                row.createCell(3).setCellValue(nv.isGioiTinh() ? "Nam" : "Nữ");
                row.createCell(4).setCellValue(nv.getDiaChi());
                row.createCell(5).setCellValue(nv.getEmail());
                row.createCell(6).setCellValue(nv.getSdt());
                row.createCell(7).setCellValue(nv.getChucVu().toString());
                row.createCell(8).setCellValue(nv.getTrangThai().toString());
            }
            
            try ( FileOutputStream fileOut = new FileOutputStream(filePath)) {
                workbook.write(fileOut);
            }
            
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
