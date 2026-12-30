package com.feedertech.master.govtstatutory;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GovtstatutoryServiceImpl implements GovtstatutoryService {

	@Autowired
	GovtstatutoryDAO objGovtstatutoryDAO;

	@Override
	public List<GovtstatutoryBean> getGovtStatutoryList(int limit, int offset) throws Exception {
		return objGovtstatutoryDAO.getGovtStatutoryList(limit, offset);
	}

	@Override
	public GovtstatutoryResultBean getDepartment() {
		return objGovtstatutoryDAO.getDepartment();
	}

	@Override
	public GovtstatutoryResultBean getCountry() {
		return objGovtstatutoryDAO.getCountry();
	}

	@Override
	public GovtstatutoryResultBean getNature() {
		return objGovtstatutoryDAO.getNature();
	}

	@Override
	public boolean addGovtstatutory(GovtstatutoryBean objGovtstatutoryBean) throws Exception {
		return objGovtstatutoryDAO.addGovtstatutory(objGovtstatutoryBean);
	}

	@Override
	public boolean updateGovtstatutory(GovtstatutoryBean objGovtstatutoryBean) throws Exception {
		return objGovtstatutoryDAO.updateGovtstatutory(objGovtstatutoryBean);
	}

	@Override
	public boolean deleteGovtStatutory(String gsId) throws Exception {
		return objGovtstatutoryDAO.deleteGovtStatutory(gsId);
	}

}
