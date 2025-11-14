/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.nhanvien.repository.impl;

import duan1.constant.Role;
import duan1.core.nhanvien.repository.mapper.mapperEntity.ChucVuMapper;
import duan1.entity.ChucVu;
import duan1.core.nhanvien.repository.ChucVuRepository;
import duan1.core.nhanvien.repository.base.AbstractRepository;
import java.util.List;

/**
 *
 * @author nguye
 */
public class ChucVuRepositoryImpl extends  AbstractRepository<ChucVu> implements ChucVuRepository{

    @Override
    public List<ChucVu> getAll() {
        String sql = """
                     SELECT [ID]
                           ,[ma_chuc_vu]
                           ,[ten_chuc_vu]
                           ,[trang_thai]
                       FROM [Mystery_Fashion].[dbo].[chucVu]
                     """;
        return query(sql, new ChucVuMapper());
    }

    @Override
    public String findIdByName(Role role) {
        String sql = """
                        select [ID]
                            ,[ma_chuc_vu]
                            ,[ten_chuc_vu]
                            ,[trang_thai]
                       	from chucVu where ten_chuc_vu like ?
                     """;
        
        List<ChucVu> chucVus = query(sql, new ChucVuMapper(), "%" + role.toString() + "%");
        return !chucVus.isEmpty() ? chucVus.get(0).getId() : null;
    }
 
}
