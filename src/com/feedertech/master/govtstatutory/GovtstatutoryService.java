package com.feedertech.master.govtstatutory;

import java.util.List;

public interface GovtstatutoryService {

	List<GovtstatutoryBean> getGovtStatutoryList(int limit, int offset) throws Exception;

	public GovtstatutoryResultBean getDepartment();

	public GovtstatutoryResultBean getCountry();

	public GovtstatutoryResultBean getNature();

	public boolean addGovtstatutory(GovtstatutoryBean objGovtstatutoryBean) throws Exception;

	public boolean updateGovtstatutory(GovtstatutoryBean objGovtstatutoryBean) throws Exception;

	public boolean deleteGovtStatutory(String gsId) throws Exception;
}