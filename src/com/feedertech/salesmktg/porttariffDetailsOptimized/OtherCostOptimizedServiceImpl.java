package com.feedertech.salesmktg.porttariffDetailsOptimized;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class OtherCostOptimizedServiceImpl implements OtherCostOptimizedService {
	
	@Autowired
	OtherCostOptimizedDAO objOtherCostDAO;
	
	@Override
	public List<OtherCostOptimizedBean> otherCostCalcOptimized(String vessel, String voyage) {
		return objOtherCostDAO.otherCostCalcOptimized(vessel,voyage);

	}

}
