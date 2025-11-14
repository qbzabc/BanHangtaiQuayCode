package duan1.core.banhang.repository.base;

import duan1.entity.base.PrimaryEntity;
import java.util.List;

public interface GenericRepository<T> {

    <T> List<T> query(String sql, RowMapper<T> rowMapper, Object... parameters);

    int update(String sql, Object... parameters);
    
    void setIdAndStatus(PrimaryEntity primeEntity);
}
