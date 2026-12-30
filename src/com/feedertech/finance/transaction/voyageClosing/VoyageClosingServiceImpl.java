package com.feedertech.finance.transaction.voyageClosing;

import java.text.ParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Transactional
@Service
public class VoyageClosingServiceImpl implements VoyageClosingService {
	@Autowired
	VoyageClosingDAO voyageClosingDAO;
	@Autowired 
	PortTariffDetailExcelService portTariffDetailExcelService;
	@Autowired
	PortTariffDetailsService portTariffDetailsService;
	
	@Override
	public VoyageClosingResultBean voyageClosingList(String typeId, String year) throws CustomException {
		return voyageClosingDAO.voyageClosingList(typeId,year);
	}


	
	@Override
	public boolean save(VoyageClosing voyageClosing, String userId) throws ParseException {
		return voyageClosingDAO.save(voyageClosing, userId);
	}

}
