package com.feedertech.danaos.migratedlpo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class migratedlpoServiceImpl implements migratedlpoService {

	@Autowired
	migratedlpoDAO objmigratedlpoDAO;

	@Override
	public List<migratedlpoBean> getmigratedlpoList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objmigratedlpoDAO.getmigratedlpoList(limit, offset);

	}

	@Override
	public migratedlpoBean viewData(String lpoNo) throws CustomException {
		// TODO Auto-generated method stub
		return objmigratedlpoDAO.viewData(lpoNo);
	}

	@Override
	public migratedlpoBean getLpoList(String lpoNO) {
		// TODO Auto-generated method stub
		return objmigratedlpoDAO.getLpoList(lpoNO);
	}

}
