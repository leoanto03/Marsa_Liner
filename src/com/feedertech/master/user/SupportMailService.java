package com.feedertech.master.user;

import java.util.List;


public interface SupportMailService {
	
	public boolean pushToDB();
	
	public boolean getMail(SupportMail supportMail);
	
	public List<SupportMailPop> getList(SupportMail supportMail);
	
	public SupportMailPop getEditList(SupportMailPop supportMail);
	
	public boolean update(SupportMailPop supportMail);
	
	public List<SupportMailPop> getSummaryList(SupportMail supportMail);
	
	public boolean getExcelExport(SupportMail supportMail);

	
}