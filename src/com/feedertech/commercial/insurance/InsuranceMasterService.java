package com.feedertech.commercial.insurance;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.model.SelectivityBean;

public interface InsuranceMasterService {

	public List<InsuranceMasterBean> getInsuranceMasterList();

	public List<InsuranceMasterBean> getInsuranceMaster(String vesselCode);

	public boolean deleteInsuranceMaster(Long insuranceMasterId);

	public InsuranceMasterResultBean saveInsuranceMaster(InsuranceMasterBean objInsuranceMasterBean) throws Exception;

	public List<BrokerBean> getBrokerList();

	public List<ClubBean> getClubList();

	public List<InsurerBean> getInsurerList();

	public List<SpcaReportBean> getVesselList();

	List<InsuranceMasterOtBean> getInsuranceMasterOtList();

	InsuranceMasterOtBean getInsuranceMasterOt(Long insuranceMasterId);

	public Long saveInsuranceMasterOt(InsuranceMasterOtBean objInsuranceMasterOtBean);

	public boolean deleteInsuranceMasterOt(Long insuranceMasterId);

	public void excelExport(InsuranceMasterResultBean insuranceMasterResultBean, String path) throws Exception;

	public InsuranceMasterResultBean getInsuranceTypesList(InsuranceMasterReportBean reportBean);
	
	public boolean addInsurerOrBroker(String code,String type);

	/**
	 * @return
	 */
	List<SelectivityBean> getVesselListMinimal();

	public List<SelectivityBean> getFinancialYearList();

	public List<SelectivityBean> getClaimVesselList();

	public String uploadFile(MultipartFile file);
	
	public String uploadClassFile(MultipartFile file);
	
	public String uploadPIFile(MultipartFile file);

	public String uploadCharterCLFile(MultipartFile file);

	public String uploadExcelForLoh(MultipartFile file);
}
