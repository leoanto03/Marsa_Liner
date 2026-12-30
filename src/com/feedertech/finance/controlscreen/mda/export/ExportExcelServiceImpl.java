package com.feedertech.finance.controlscreen.mda.export;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.finance.controlscreen.mda.MDAAccountingDtlBean;

@Transactional
@Service
public class ExportExcelServiceImpl implements ExportExcelService{
	
	@Autowired
	ExportExcelDAO exportDAO;

	@Override
	public boolean exportAMF(List<MDAAccountingDtlBean> lAgencyMonitoringList, String amfFilesPath) {
		// TODO Auto-generated method stub
		return exportDAO.exportAMF(lAgencyMonitoringList,amfFilesPath);
	}

}
