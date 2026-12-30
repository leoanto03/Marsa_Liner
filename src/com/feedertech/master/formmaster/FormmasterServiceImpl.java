package com.feedertech.master.formmaster;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FormmasterServiceImpl implements FormmasterService {

	@Autowired
	FormmasterDAO objFormmasterDAO;

	@Override
	public List<FormmasterBean> getFormmasterList(int limit, int offset) throws Exception {
		return objFormmasterDAO.getFormmasterList(limit, offset);
	}

}
