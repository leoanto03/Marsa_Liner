package com.feedertech.finance.controlscreen.jvtariffcategory;

import java.util.List;

public interface JvTariffCategoryDAO {

	public List getDropDownValue();

	public List<JvTariffCategoryBean> getJvTariffList(int limit, int offset);

	public List<JvTariffCategoryBean> getJvPartner();

	public List getSurcharge();

	public List getSurchargeDefault();

	public List getSurchargeNOTDefault();

	public List getServicePort(String service);

	public String generateJVTariffNo();

	public List<JvTariffCategoryBean> saveJVTariffHeader(JvTariffCategoryBean lJvTariffBean) throws Exception;

	public List<JvTariffCategoryBean> updateJvTariffHeader(JvTariffCategoryBean lJvTariffBean) throws Exception;

	public List<JvTariffCategoryBean> editJVHeader(String jvTariffNo);

	public List<JvTariffCategoryBean> getJvSummary(String jvTariffNo);

	public void deleteJvTariff(String jvTariffNo);

	public List<JvTariffCategoryBean> getCustCategory();
	

	public String OldTariff(String valid_from,String remarks,String pol,String pod,
			String mlo,String quotationno,String sector,String rateType,String jvType,String validfrom,String validtill);
	


	
	String OldTariffBeforsave(String valid_from, String remarks, String pol, String pod, String mlo, String quotationno, String sector,String rateType,String jvType, String validfrom, String validtill);

}
