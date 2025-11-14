/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.impl;

import duan1.entity.ChatLieu;
import duan1.core.sanpham.repository.ChatLieuRepository;
import duan1.core.sanpham.repository.mapper.mapperReponse.ChatLieuMapperRepone;
import duan1.core.sanpham.repository.base.AbstractRepository;
import java.util.List;

public class ChatLieuRepositoryImpl extends AbstractRepository<ChatLieu> implements ChatLieuRepository {

    @Override
    public List<ChatLieu> getAll() {
        String sql = """
                   SELECT id,
                     [ma_chat_lieu]
                     ,[ten_chat_lieu]
                     ,trang_thai
                    FROM [chatLieuVai]
                     order by created_date DESC
                  """;
        return query(sql, new ChatLieuMapperRepone());
    }

    @Override
    public List<ChatLieu> getAllHD() {
        String sql = """
                   SELECT id,
                     [ma_chat_lieu]
                     ,[ten_chat_lieu]
                     ,trang_thai
                    FROM [chatLieuVai]
                     where trang_thai = 0 
                     order by ten_chat_lieu
                  """;
        return query(sql, new ChatLieuMapperRepone());
    }

    @Override
    public List<ChatLieu> getAllTrangThai(boolean trangThai) {
        String sql = """
                   SELECT id,
                     [ma_chat_lieu]
                     ,[ten_chat_lieu]
                     ,trang_thai
                    FROM [chatLieuVai]
                     where trang_thai = ?
                     order by created_date DESC
                  """;
        return query(sql, new ChatLieuMapperRepone(), trangThai);
    }

    @Override
    public int ThemCL(ChatLieu maChatLieu) {
        String sql = """
                     insert into chatLieuVai(ID,ma_chat_lieu,ten_chat_lieu,created_date,trang_thai)
                     values (?,?,?,?,?)
                     """;

        setIdAndStatus(maChatLieu);
        return update(sql, maChatLieu.getId(), maChatLieu.getMaChatLieu(), maChatLieu.getTenChatLieu(), maChatLieu.getCreatedDate(), maChatLieu.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1);

    }

    @Override
    public int XoaCL(String maSua) {
        String Sql = """
                   UPDATE chatLieuVai
                   SET trang_thai = 1 - trang_thai
                   WHERE ma_chat_lieu = ?
            """;

        return update(Sql, maSua);
    }

    @Override
    public int SuaCL(ChatLieu maSua1) {
        String sql = """
                     update chatLieuVai
                     set ten_chat_lieu =?
                     where ma_chat_lieu=?
                     """;
        return update(sql, maSua1.getTenChatLieu(), maSua1.getMaChatLieu());
    }

    @Override
    public List<ChatLieu> getMa() {
        ChatLieuRepositoryImpl cl = new ChatLieuRepositoryImpl();
        List<ChatLieu> list = cl.getAll();
        list.forEach(cl1 -> System.out.println(cl1.getMaChatLieu()));
        return list;
    }

    @Override
    public List<ChatLieu> getTen() {
        ChatLieuRepositoryImpl cl = new ChatLieuRepositoryImpl();
        List<ChatLieu> list = cl.getAll();
        list.forEach(cl1 -> System.out.println(cl1.getTenChatLieu()));
        return list;
    }

}
