package com.feedertech.salesmktg.emailBankService;

import java.util.List;

public interface EmailBankServiceDAO {

	public List<EmailBankServiceBean> getEmailBankServiceList() throws Exception;

	public List<EmailBankServiceBean> getEmailBankServiceData(EmailBankServiceBean emailBankServiceBean) throws Exception;

	public List<EmailBankServiceBean> getServiceList() throws Exception;

	public boolean save(EmailBankServiceBean emailBankServiceBean) throws Exception;

	public boolean update(EmailBankServiceBean emailBankServiceBean) throws Exception;

	public boolean delete(EmailBankServiceBean emailBankServiceBean) throws Exception;
	public boolean checkduplication(EmailBankServiceBean emailBankServiceBean) throws Exception;

	public List<EmailBankServiceBean> getTDREmailBankServiceList();

	public List<EmailBankServiceBean> getTDREmailBankServiceData(EmailBankServiceBean emailBankServiceBean);

	public boolean savetdr(EmailBankServiceBean emailBankServiceBean);

	public boolean updatetdr(EmailBankServiceBean emailBankServiceBean);

	public boolean checkduplicationsavetdr(EmailBankServiceBean emailBankServiceBean);

}
