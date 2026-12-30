package com.feedertech.master.boundWiseSetup;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class BoundWiseSetupServiceImpl implements BoundWiseSetupService {

    @Autowired
    private BoundWiseSetupDao boundwiseSetupDAO;

	@Override
	public BoundWiseSetupResultBean add(BoundWiseSetupBean boundwisebean) {
		// TODO Auto-generated method stub
		return boundwiseSetupDAO.add(boundwisebean);
	}
	
	@Override
    public List<BoundWiseSetupBean> getList(int limit, int offset) throws Exception {
        // Fetch the list of agents from the DAO
        return boundwiseSetupDAO.list(limit, offset);
    }
    
    
    
    
}
