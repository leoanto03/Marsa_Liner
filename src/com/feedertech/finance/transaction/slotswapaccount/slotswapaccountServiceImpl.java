package com.feedertech.finance.transaction.slotswapaccount;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class slotswapaccountServiceImpl implements slotswapaccountService{
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(slotswapaccountServiceImpl.class);
	
	
	@Autowired
	slotswapaccountDao  slotswapaccountDao;


	@Override
	public slotswapaccountBean SerialCode() {

		return slotswapaccountDao.SerialCode();
	}


	@Override
	public slotswapaccountResultBean selectivity() throws Exception {
	
		return slotswapaccountDao.selectivity();
	}


	@Override
	public slotswapaccountResultBean selectivity1(String newid) throws Exception {
		
		return slotswapaccountDao.selectivity1(newid);
	}


	@Override
	public slotswapaccountResultBean save(slotswapaccountBean save) throws Exception {
		
		return slotswapaccountDao.save(save);
	}


	@Override
	public boolean update(slotswapaccountBean update) throws Exception {
 
		return slotswapaccountDao.update(update);
	}


	@Override
	public List<slotswapaccountBean> getList() {
		
		return slotswapaccountDao.getList();
	}


	@Override
	public int delete(String rowid) throws Exception {
	
		return slotswapaccountDao.delete(rowid);
	}


	@Override
	public slotswapaccountBean edit(int rowid) throws Exception {
		
		return slotswapaccountDao.edit(rowid);
	}


	@Override
	public slotswapaccountResultBean sectorA(String newid) throws Exception {
		
		return slotswapaccountDao.sectorA(newid);
	}


	@Override
	public slotswapaccountResultBean sectorB(String newid) throws Exception {
		
		return slotswapaccountDao.sectorB(newid);
	}


	@Override
	public slotswapaccountResultBean edit1(int rowid) throws Exception {
		
		return slotswapaccountDao.edit1(rowid);
	}
	
	
	
}
