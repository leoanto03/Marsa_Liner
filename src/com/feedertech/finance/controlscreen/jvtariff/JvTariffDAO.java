package com.feedertech.finance.controlscreen.jvtariff;

import java.util.List;
import java.util.Map;

public interface JvTariffDAO {

	public List getDropDownValue();

	public List<JvTariffBean> getJvTariffList(int limit, int offset);

	public List<JvTariffBean> getJvPartner();

	public List getSurcharge();

	public List getSurchargeDefault();

	public List getSurchargeNOTDefault();

	public List getServicePort(String service);
	
	public String updateExtendTariff(JvTariffResultBean lJvTariffResultBean);

	public String generateJVTariffNo();

	public List<JvTariffBean> saveJVTariffHeader(JvTariffBean lJvTariffBean) throws Exception;

	public List<JvTariffBean> updateJvTariffHeader(JvTariffBean lJvTariffBean)  throws Exception;

	public List<JvTariffBean> editJVHeader(String jvTariffNo);

	public List<JvTariffBean> getJvSummary(String jvTariffNo);

	public void deleteJvTariff(String jvTariffNo);

	public String getcheckServiceisexists(String servicename);

	public String getcheckmloisexists(String mlo);

	public String getcheckpolpodisexists(String portname);

	public String checkJvType(String jvtype);

	public List<JvTariffBean> search(JvTariffBean bean);

	public List<Map<String, Object>> generateExcelData(JvTariffBean bean);

	public List<JvTariffBean> getJvTariff(String jvno);
	
	public List<JvTariffBean> selectTariff(JvTariffBean bean) ;

	public void verifyFlag(String jvtariffNo, String flag);
	public String checkSubslot(String mlo);
	
	
	public String checkRateExist(JvTariffBean bean);
	
	public String checkRateExistExtendTariff(JvTariffBean bean);
	

	public String OldTariff(String valid_from,String remarks,String pol,String pod,
			String mlo,String quotationno,String sector,String rateType,String jvType,String slot,String subslot,String validfrom,String validtill);
	


	
	String OldTariffBeforsave(String valid_from, String remarks, String pol, String pod, String mlo, String quotationno, String sector,String rateType,String jvType, String slot, String subslot,String validfrom, String validtill);

	String OldTariffBeforsaveOneOff(String valid_from, String remarks, String pol, String pod, String mlo, String quotationno, String sector,String rateType,String jvType,String slot, String suslot, String validfrom, String validtill,String vessel,String voyage);


}
