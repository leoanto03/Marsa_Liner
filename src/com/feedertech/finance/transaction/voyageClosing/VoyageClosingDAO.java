package com.feedertech.finance.transaction.voyageClosing;

import java.text.ParseException;

import com.feedertech.common.util.CustomException;


public interface VoyageClosingDAO {
	
	public VoyageClosingResultBean voyageClosingList(String typeId,String year) throws CustomException;

	public boolean save(VoyageClosing VoyageClosing, String userId) throws ParseException;

}
