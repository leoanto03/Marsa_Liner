package com.feedertech.commercial.bunkerSupplier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BunkerSupplierServiceImpl implements BunkerSupplierService {
	
	@Autowired
	BunkerSupplierDAO bunkerDao;

	@Override
	public BunkerSupplierListBean getList() {
		// TODO Auto-generated method stub
		return bunkerDao.getList();
	}

}
