/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.sanpham.repository.mapper.mapperReponse;

import java.sql.ResultSet;
import java.sql.SQLException;
import duan1.entity.ChatLieu;
import duan1.core.sanpham.repository.base.RowMapper;
import duan1.constant.StatusEntity;
import duan1.entity.ChatLieu;
import java.util.List;

public class ChatLieuMapperRepone implements RowMapper<ChatLieu> {

    @Override
    public ChatLieu mapRow(ResultSet res) {
        ChatLieu list = new ChatLieu();
        try {
            list.setId(res.getString("id"));
            list.setMaChatLieu(res.getString("ma_chat_lieu"));
            list.setTenChatLieu(res.getString("ten_chat_lieu"));
            int trangThai = res.getInt("trang_thai");
            if (trangThai == 0) {
                list.setStatus(StatusEntity.ACTIVE);
            }else{
                list.setStatus(StatusEntity.INACTIVE);
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
