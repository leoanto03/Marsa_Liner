package com.feedertech.finance.tracking;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class ListServiceImpl implements ListService{
	@Autowired
	ListDao ListDao;

	@Override
	public List<ListBean> getList(ListBean invoicelist) throws Exception {
		
		return ListDao.getList(invoicelist);
    }
	@Override
	public List<ListBean> gllist(ListBean invoicelist) throws Exception {
		
		return ListDao.gllist(invoicelist);
    }
	
	@Override
	public List<ListBean> gllist1(ListBean invoicelist) throws Exception {
		
		return ListDao.gllist1(invoicelist);
    }
}

