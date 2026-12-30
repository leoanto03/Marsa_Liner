package com.feedertech.master.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SupportMailServiceImpl implements SupportMailService {

	@Autowired
	SupportMailDAO objSupportMailDAO;
	
	@Override
	public boolean pushToDB()  {
		return objSupportMailDAO.pushToDB();
	}

	@Override
	public boolean getMail(SupportMail supportMail)  {
		return objSupportMailDAO.getMail(supportMail);
	}
	
	@Override
	public List<SupportMailPop> getList(SupportMail supportMail)  {
		return objSupportMailDAO.getList(supportMail);
	}
	
	@Override
	public SupportMailPop getEditList(SupportMailPop supportMail)  {
		return objSupportMailDAO.getEditList(supportMail);
	}

	@Override
	public boolean update(SupportMailPop supportMail) {
		// TODO Auto-generated method stub
		return objSupportMailDAO.update(supportMail);
	}
	
	@Override
	public boolean getExcelExport(SupportMail supportMail)  {
		return objSupportMailDAO.getExcelExport(supportMail);
	}
	
	@Override
	public List<SupportMailPop> getSummaryList(SupportMail supportMail)  {
		return objSupportMailDAO.getSummaryList(supportMail);
	}
}