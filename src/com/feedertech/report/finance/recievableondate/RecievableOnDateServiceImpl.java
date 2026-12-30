package com.feedertech.report.finance.recievableondate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.Mlo;

@Service
public class RecievableOnDateServiceImpl implements RecievableOnDateService {

	@Autowired
	RecievableOnDateDAO receivableOnDateDao;

	@Override
	public List<Mlo> getSlotList() {
		List<Mlo> slotList = receivableOnDateDao.getSlotList();
		return slotList;
	}

	@Override
	public List<String> getReceivableReport(String slotId, String mlo, String year) {
		List<String> reportList = receivableOnDateDao.getReceivableReport(slotId, mlo, year);
		return reportList;
	}
}
