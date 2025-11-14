/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package duan1.core.khachhang.repository.base;

import java.sql.ResultSet;
/**
 *
 * @author tuang
 */
public interface RowMapper<T> {
    <T> T mapRow(ResultSet res);
}
