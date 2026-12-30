package com.feedertech.finance.stackdischarge;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Service
public class StackDischargeServiceImpl implements StackDischargeService {
	@Autowired
	StackDischargeDAO StackDischargeDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<StackDischargeBean> SearchList(StackDischargeBean bean) throws Exception {

		String Formcode = "F3597";
		String Exporttype = ".xls";
		String ExportName = "StackDischarge";
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return StackDischargeDAO.SearchList(bean);
	}
	@Override
	public List<StackDischargeBean>  List() throws Exception {
		// TODO Auto-generated method stub
		return StackDischargeDAO.List();
	}
}