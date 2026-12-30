package com.feedertech.finance.controlscreen.jvtariff;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface JvTariffService {
	public List<JvTariffBean> getJvTariffList(int limit, int offset);

	public List getServicePort(String service);

	public List getSurcharge();

	public List<JvTariffBean> saveJVTariffHeader(JvTariffBean lJvTariffBean) throws Exception;

	public List<JvTariffBean> getJvSummary(String jvTariffNo);

	public List<JvTariffBean> editJvSummary(String jvTariffNo);

	public List getSurchargeNOTDefault();

	public List getSurchargeDefault();

	public void deleteJvTariff(String jvTariffNo);

	public List<JvTariffBean> updateJvTariffHeader(JvTariffBean lJvTariffBean) throws Exception;

	public List<JvTariffBean> getJvPartner();

	public String bulkUploadFile(MultipartFile file);

	public List getDropDownValue();

	public List<JvTariffBean> search(JvTariffBean bean);

	public String jvTariffSubmitExpotExcel(JvTariffBean bean, String path) throws Exception;

	public List<JvTariffBean> getJvTariff(String jvno);
	
	public List<JvTariffBean> selectTariff(JvTariffBean bean) ;
	
	public String updateExtendTariff(JvTariffResultBean lJvTariffResultBean);

	public void verifyFlag(String jvtariffNo, String flag);
	
	public String checkRateExist(JvTariffBean bean);
	
	public String checkRateExistExtendTariff(JvTariffBean bean);
	
	public JvTariffResultBean checkDuplicateTariff(JvTariffBean lQuotationBean);

	public JvTariffResultBean Duplicate(JvTariffBean quotationBean);



}
