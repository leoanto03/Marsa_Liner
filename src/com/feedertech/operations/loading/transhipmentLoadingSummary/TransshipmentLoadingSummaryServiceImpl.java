package com.feedertech.operations.loading.transhipmentLoadingSummary;

import java.io.FileWriter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransshipmentLoadingSummaryServiceImpl implements TranshipmentLoadingSummaryService {

	@Autowired
	TransshipmentLoadingSummaryDao objTransshipmentLoadingSummaryDao;

	@Override
	public TransshipmentLoadingSummaryResultBean getvessel() {
		return objTransshipmentLoadingSummaryDao.getVessel();
	}

	@Override
	public TransshipmentLoadingSummaryResultBean getvoyage(String vessel) {
		return objTransshipmentLoadingSummaryDao.getvoyage(vessel);
	}

	@Override
	public TransshipmentLoadingSummaryResultBean getPort() {
		return objTransshipmentLoadingSummaryDao.getPort();
	}

	@Override
	public TransshipmentLoadingSummaryResultBean getCustomer() {
		return objTransshipmentLoadingSummaryDao.getCustomer();
	}

	@Override
	public String getDpwEdiTxtFile(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path) {
		return objTransshipmentLoadingSummaryDao.getDpwEdiTxtFile(objTranshipmentLoadingSummaryDTO, path);
	}

	@Override
	public String getDischargeTxtFile(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path) {
		return objTransshipmentLoadingSummaryDao.getDischargeTxtFile(objTranshipmentLoadingSummaryDTO, path);
	}

	@Override
	public String exportCSV(TranshipmentLoadingSummaryDTO objTranshipmentLoadingSummaryDTO, String path) {

		try {
			path = path + "/" + "TranshipmentLoading.csv";
			FileWriter writer = new FileWriter(path);

			objTransshipmentLoadingSummaryDao.exportCSV(objTranshipmentLoadingSummaryDTO, writer);

			writer.flush();
			writer.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return path;

	}
}
