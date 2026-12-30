package com.feedertech.commercial.bunkerRequestDetailedReport;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class BunkerReqDetailReprtServiceImpl implements BunkerReqDetailReprtService {

	@Autowired
	BunkerReqDetailReprtDAO objPurchaseOrderDAO;
	@Override
	public String generateExcelReport(BunkerReqDetailReprtBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.generateExcelReport(objRequestBean, path, number);
	}

}
