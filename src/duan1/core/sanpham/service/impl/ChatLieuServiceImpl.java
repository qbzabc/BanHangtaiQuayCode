/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.service.impl;

import duan1.entity.ChatLieu;
import duan1.core.sanpham.repository.impl.ChatLieuRepositoryImpl;
import duan1.core.sanpham.service.ChatLieuService;
import java.util.List;

public class ChatLieuServiceImpl implements ChatLieuService {

    ChatLieuRepositoryImpl chatLieuRepository;

    public ChatLieuServiceImpl() {
        chatLieuRepository = new ChatLieuRepositoryImpl();
    }

    @Override
    public List<ChatLieu> getAllChatLieu() {
        return chatLieuRepository.getAll();
    }

    @Override
    public List<ChatLieu> getAllChatLieuHD() {
        return chatLieuRepository.getAllHD();
    }

    @Override

    public List<ChatLieu> getAllChatLieuTrangThai(boolean trangThai) {
        return chatLieuRepository.getAllTrangThai(trangThai);
    }

    @Override
    public int XoaCL(String maSua) {
        return chatLieuRepository.XoaCL(maSua);
    }

    @Override
    public int ThemCL(ChatLieu maChatLieu) {
        return chatLieuRepository.ThemCL(maChatLieu);
    }

    @Override
    public int SuaCL(ChatLieu maChatLieu) {
        return chatLieuRepository.SuaCL(maChatLieu);
    }

    @Override
    public List<ChatLieu> getMa() {
        return chatLieuRepository.getMa();
    }

    @Override
    public List<ChatLieu> getTen() {
        return chatLieuRepository.getTen();
    }
}
