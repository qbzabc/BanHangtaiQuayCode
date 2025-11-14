package duan1.core.banhang.repository;

import duan1.core.banhang.repository.base.GenericRepository;
import duan1.core.banhang.response.SPCTResponse;
import java.util.List;

/**
 *
 * @author vuongdactai
 */
public interface SPCTResponseRepository extends GenericRepository<SPCTResponse> {

    List<SPCTResponse> getAll();

    List<SPCTResponse> getAll(String search);

    SPCTResponse getSPCTById(String id);

    int updateSPCT(SPCTResponse spctr);

    SPCTResponse getSPCTbyIDHDCT(String idHDCT);
}
