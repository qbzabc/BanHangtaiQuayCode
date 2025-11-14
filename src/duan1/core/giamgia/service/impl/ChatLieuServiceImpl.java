/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.service.impl;
import duan1.entity.ChatLieu;
import duan1.entity.HoaTiet;
import duan1.core.giamgia.repository.impl.ChatLieuRepositoryImpl;
import duan1.core.giamgia.response.responceThuocTinh.ChatLeuRespone;
import java.util.List;

public class ChatLieuServiceImpl {
    ChatLieuRepositoryImpl chatLieuRepository;

    public ChatLieuServiceImpl() {
        chatLieuRepository = new ChatLieuRepositoryImpl();
    }
    
    public List<ChatLieu> getAllChatLieu(){
        return chatLieuRepository.getAll();
    }
    
    public int XoaCL(String maSua){
        return chatLieuRepository.XoaCL(maSua);
    }
    public int ThemCL(ChatLieu maChatLieu){
        return chatLieuRepository.ThemCL(maChatLieu);
    }
    public int SuaCL(ChatLieu maChatLieu){
        return chatLieuRepository.SuaCL(maChatLieu);
    }
    public  List<ChatLieu> getMa(){
          return chatLieuRepository.getMa();
      }
     public  List<ChatLieu> getTen(){
          return chatLieuRepository.getTen();
      }
}
