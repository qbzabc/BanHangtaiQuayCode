/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.impl;

import duan1.entity.ChatLieu;
import duan1.entity.HoaTiet;
import duan1.core.giamgia.repository.ChatLieuRepository;
import duan1.core.giamgia.repository.mapper.mapperReponse.ChatLieuMapperRepone;
import duan1.core.giamgia.response.responceThuocTinh.ChatLeuRespone;
import duan1.core.giamgia.repository.base.AbstractRepository;
import duan1.core.giamgia.repository.base.RowMapper;
import java.util.List;
import duan1.core.giamgia.repository.mapper.mapperEntity.ChatLieuMapperEntity;

public class ChatLieuRepositoryImpl extends AbstractRepository<ChatLieu> implements ChatLieuRepository {

    @Override
    public List<ChatLieu> getAll() {
        String sql = """
                   SELECT id,
                     [ma_chat_lieu]
                          ,[ten_chat_lieu]
                    FROM [chatLieuVai]
                     WHERE trang_thai =0
                  """;
       return query(sql, new ChatLieuMapperRepone());
    }

    @Override
    public int ThemCL(ChatLieu maChatLieu) {
          String sql = """
                     insert into chatLieuVai(ID,ma_chat_lieu,ten_chat_lieu,created_date,trang_thai)
                     values (?,?,?,?,?)
                     """;

        setIdAndStatus(maChatLieu);
        return update(sql, maChatLieu.getId(), maChatLieu.getMaChatLieu(), maChatLieu.getTenChatLieu(),maChatLieu.getCreatedDate(), maChatLieu.getStatus().toString().equalsIgnoreCase("ACTIVE") ? 0 : 1); 
 
    }


    @Override
    public int XoaCL(String maSua) {
           String  Sql="""
                   UPDATE chatLieuVai
                   SET trang_thai=1
                   WHERE ma_chat_lieu =?
            """;
       
       return update(Sql,maSua);
          }

    @Override
    public int SuaCL(ChatLieu maSua1) {
        String sql = """
                     update chatLieuVai
                     set ten_chat_lieu =?
                     where ma_chat_lieu=?
                     """;
        return update(sql, maSua1.getTenChatLieu(),maSua1.getMaChatLieu());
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
