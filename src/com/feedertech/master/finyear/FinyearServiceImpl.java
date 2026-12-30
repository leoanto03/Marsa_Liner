package com.feedertech.master.finyear;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FinyearServiceImpl implements FinyearService {

	@Autowired
	FinyearDAO objFinyearDAO;

	@Override
	public List<FinyearBean> getFinyearList(int limit, int offset) throws Exception {
		return objFinyearDAO.getFinyearList(limit, offset);
	}

}
