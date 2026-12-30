package com.feedertech.salesmktg.emailBankService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailBankServiceImpl implements EmailBankService {

	@Autowired
	private EmailBankServiceDAO emailServiceDAO;

	@Override
	public List<EmailBankServiceBean> getEmailBankServiceList() throws Exception {
		return emailServiceDAO.getEmailBankServiceList();
	}

	@Override
	public List<EmailBankServiceBean> getEmailBankServiceData(EmailBankServiceBean emailBankServiceBean) throws Exception {
		return emailServiceDAO.getEmailBankServiceData(emailBankServiceBean);
	}

	@Override
	public List<EmailBankServiceBean> getServiceList() throws Exception {
		return emailServiceDAO.getServiceList();
	}

	@Override
	public boolean save(EmailBankServiceBean emailBankServiceBean) throws Exception {
		return emailServiceDAO.save(emailBankServiceBean);
	}

	@Override
	public boolean update(EmailBankServiceBean emailBankServiceBean) throws Exception {
		return emailServiceDAO.update(emailBankServiceBean);
	}

	@Override
	public boolean delete(EmailBankServiceBean emailBankServiceBean) throws Exception {
		return emailServiceDAO.delete(emailBankServiceBean);
	}
	@Override
	public boolean checkduplication(EmailBankServiceBean emailBankServiceBean) throws Exception {
		return emailServiceDAO.checkduplication(emailBankServiceBean);
	}

	@Override
	public List<EmailBankServiceBean> getTDREmailBankServiceList() {
		// TODO Auto-generated method stub
		return emailServiceDAO.getTDREmailBankServiceList();
	}

	@Override
	public List<EmailBankServiceBean> getTDREmailBankServiceData(EmailBankServiceBean emailBankServiceBean) {
		// TODO Auto-generated method stub
		return emailServiceDAO.getTDREmailBankServiceData(emailBankServiceBean);
	}

	@Override
	public boolean savetdr(EmailBankServiceBean emailBankServiceBean) {
		// TODO Auto-generated method stub
		return emailServiceDAO.savetdr(emailBankServiceBean);
	}

	@Override
	public boolean updatetdr(EmailBankServiceBean emailBankServiceBean) {
		// TODO Auto-generated method stub
		return emailServiceDAO.updatetdr(emailBankServiceBean);
	}

	@Override
	public boolean checkduplicationsavetdr(EmailBankServiceBean emailBankServiceBean) {
		// TODO Auto-generated method stub
		return emailServiceDAO.checkduplicationsavetdr(emailBankServiceBean);
	}
	

}
