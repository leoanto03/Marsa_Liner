package com.feedertech.finance.transaction.voyageClosing;

import java.text.ParseException;

import com.feedertech.common.util.CustomException;


public interface VoyageClosingService {

	public VoyageClosingResultBean voyageClosingList(String typeId, String year) throws CustomException;

	public boolean save(VoyageClosing voyageClosing, String userId) throws ParseException;

}
