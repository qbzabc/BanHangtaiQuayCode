/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package duan1.core.giamgia.repository.base;

import duan1.config.DBConnect;
import duan1.entity.base.PrimaryEntity;
import duan1.utils.Helper;
import java.util.List;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author tuang
 */
public class AbstractRepository<T> implements GenericRepository<T> {

    public void setParamater(PreparedStatement query, Object... parameters) {
        try {
            for (int i = 0; i < parameters.length; i++) {
                Object parameter = parameters[i];

                if (parameter == null) {
                    query.setObject(i + 1, null);
                } else if (parameter instanceof Integer) {
                    query.setInt(i + 1, (int) parameter);
                } else if (parameter instanceof String) {
                    query.setString(i + 1, (String) parameter);
                } else if (parameter instanceof Boolean) {
                    query.setBoolean(i + 1, (boolean) parameter);
                } else if (parameter instanceof Double) {
                    query.setDouble(i + 1, (double) parameter);
                } else if (parameter instanceof Float) {
                    query.setFloat(i + 1, (float) parameter);
                } else if (parameter instanceof Character) {
                    query.setString(i + 1, parameter.toString());
                } else if (parameter instanceof Long) {
                    query.setLong(i + 1, (long) parameter);
                } else {
                    query.setObject(i + 1, parameter); // Xử lý các kiểu khác
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return;
        }
    }

    @Override
    public <T> List<T> query(String sql, RowMapper<T> rowMapper, Object... parameters) {
        List<T> list = new ArrayList<>();
        Connection connection = DBConnect.getConnection();
        PreparedStatement query = null;
        ResultSet res = null;
        try {
            query = connection.prepareCall(sql);
            setParamater(query, parameters);
            res = query.executeQuery();
            while (res.next()) {
                list.add(rowMapper.mapRow(res));
            }
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
                if (query != null) {
                    query.close();
                }
                if (res != null) {
                    res.close();
                }
            } catch (SQLException e) {
            }
        }
    }

    @Override
    public int update(String sql, Object... parameters) {
        Connection connection = DBConnect.getConnection();
        PreparedStatement query = null;
        try {
            query = connection.prepareCall(sql);
            setParamater(query, parameters);
            return query.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
                if (query != null) {
                    query.close();
                }
            } catch (SQLException e) {
            }
        }
    }

    @Override
    public void setIdAndStatus(PrimaryEntity primaryEntity) {
        primaryEntity.setId(Helper.createUUID());
        primaryEntity.setStatus(Helper.setDefaultStatus());
        primaryEntity.setCreatedDate(Helper.getCurrentTime());
    }

}
