/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.repository;

import duan1.core.sanpham.repository.base.GenericRepository;
import duan1.entity.ChatLieu;
import java.util.List;

/**
 *
 * @author Admin
 */
public interface ChatLieuRepository extends GenericRepository<ChatLieu> {

    List<ChatLieu> getAll();

    List<ChatLieu> getAllHD();

    List<ChatLieu> getAllTrangThai(boolean trangThai);

    int ThemCL(ChatLieu maChatLieu);

    int SuaCL(ChatLieu maSua1);

    int XoaCL(String maSua);

    List<ChatLieu> getMa();

    List<ChatLieu> getTen();

}
