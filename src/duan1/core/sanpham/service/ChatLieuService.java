/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.service;

import duan1.entity.ChatLieu;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface ChatLieuService {

    public List<ChatLieu> getAllChatLieu();

    public List<ChatLieu> getAllChatLieuHD();

    public List<ChatLieu> getAllChatLieuTrangThai(boolean trangThai);

    public int XoaCL(String maSua);

    public int ThemCL(ChatLieu maChatLieu);

    public int SuaCL(ChatLieu maChatLieu);

    public List<ChatLieu> getMa();

    public List<ChatLieu> getTen();

}
