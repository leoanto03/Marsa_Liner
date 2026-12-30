package com.feedertech.finance.controlscreen.jvtariffcategory;

import java.util.List;

public interface JvTariffCategoryService {
	public List<JvTariffCategoryBean> getJvTariffList(int limit, int offset);

	public List getServicePort(String service);

	public List getSurcharge();

	public List<JvTariffCategoryBean> saveJVTariffHeader(JvTariffCategoryBean lJvTariffBean) throws Exception;

	public List<JvTariffCategoryBean> getJvSummary(String jvTariffNo);

	public List<JvTariffCategoryBean> editJvSummary(String jvTariffNo);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteJvTariff(String jvTariffNo);

	public List<JvTariffCategoryBean> updateJvTariffHeader(JvTariffCategoryBean lJvTariffBean)  throws Exception;

	public List<JvTariffCategoryBean> getJvPartner();

	public List getDropDownValue();

	public List<JvTariffCategoryBean> getCustCategory();
	
	public JvTariffCategoryResultBean checkDuplicateTariff(JvTariffCategoryBean lQuotationBean);

	public JvTariffCategoryResultBean Duplicate(JvTariffCategoryBean quotationBean);
}
