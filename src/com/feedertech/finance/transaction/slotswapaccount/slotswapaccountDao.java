package com.feedertech.finance.transaction.slotswapaccount;

import java.util.List;

public interface slotswapaccountDao {
	
	public slotswapaccountBean SerialCode();
	
	public slotswapaccountResultBean selectivity() throws Exception;	
	
	public slotswapaccountResultBean selectivity1(String newid) throws Exception;
	
	public slotswapaccountResultBean sectorA(String newid) throws Exception;
	
	public slotswapaccountResultBean sectorB(String newid) throws Exception;
	
	public slotswapaccountResultBean save(slotswapaccountBean save) throws Exception;
	
	public boolean update(slotswapaccountBean update) throws Exception;
	
	public List<slotswapaccountBean> getList();
	
	public int delete(String rowid) throws Exception;
	
	public slotswapaccountBean edit(int rowid) throws Exception;
	
	public slotswapaccountResultBean edit1(int rowid) throws Exception;																																																																															

}
