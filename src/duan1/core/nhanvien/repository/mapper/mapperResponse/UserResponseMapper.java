/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.nhanvien.repository.mapper.mapperResponse;


import duan1.core.nhanvien.repository.base.RowMapper;
import duan1.core.nhanvien.response.UserResponse;
import duan1.utils.Helper;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author tuang
 */
public class UserResponseMapper implements RowMapper<UserResponse> {

    @Override
    public UserResponse mapRow(ResultSet res) {
        try {
            return UserResponse.builder()
                    .id(res.getString("ID"))
                    .name(res.getString("ten_nhan_vien"))
                    .username(res.getString("username"))
                    .password(res.getString("password"))
                    .role(Helper.toRole(res.getString("ten_chuc_vu")))
                    .build();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

}
