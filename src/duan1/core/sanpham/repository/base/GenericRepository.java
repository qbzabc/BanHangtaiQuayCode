/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.sanpham.repository.base;


import duan1.entity.base.PrimaryEntity;
import java.util.List;

/**
 *
 * @author tuang
 * @param <T>
 */
public interface GenericRepository<T> {

    <T> List<T> query(String sql, RowMapper<T> rowMapper, Object... parameters);

    int update(String sql, Object... parameters);
    
    void setIdAndStatus(PrimaryEntity primeEntity);
}
