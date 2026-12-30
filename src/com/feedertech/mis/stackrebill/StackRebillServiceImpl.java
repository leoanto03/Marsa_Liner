package com.feedertech.mis.stackrebill;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;
@Service
public class StackRebillServiceImpl implements StackRebillService{
	@Autowired
	StackRebillDao StackRebillDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<StackRebillBean> getList(StackRebillBean list) throws CustomException {
		String Formcode = "F3603";
		String Exporttype = ".xls";
		String ExportName = "StackRebillReport";

		try {

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return StackRebillDao.getList(list);
	}
	
	@Override
	public List<StackRebillBean> getPendingList(StackRebillBean list) throws CustomException {
		// TODO Auto-generated method stub
		return StackRebillDao.getPendingList(list);
	}
	@Override
	public boolean saveremarks(StackRebillResultBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return StackRebillDao.saveremarks(objSOACustomerBean, request, response);
	}
	
}
