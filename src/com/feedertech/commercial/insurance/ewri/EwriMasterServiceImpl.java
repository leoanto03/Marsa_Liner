package com.feedertech.commercial.insurance.ewri;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.EWApproval.EWApproval;
import com.feedertech.commercial.insurance.BrokerBean;
import com.feedertech.commercial.insurance.ClubBean;
import com.feedertech.commercial.insurance.InsuranceMasterReportBean;
import com.feedertech.commercial.insurance.InsurerBean;
import com.feedertech.commercial.spca.spcareport.SpcaReportBean;
import com.feedertech.common.util.CommonUtil;

@Service
public class EwriMasterServiceImpl implements EwriMasterService {

	@Autowired
	EwriMasterDao insuranceMasterDao;

	@Override
	public List<EWApproval> getInsuranceMasterList() {
		return insuranceMasterDao.getInsuranceMasterList();
	}


//	@Override
//	public List<EWApproval> getInsuranceMaster(String vesselCode) {
//		return  insuranceMasterDao.getInsuranceMaster(vesselCode);
//	}


	@Override
	@Transactional
	public EwriMasterResultBean saveInsuranceMaster(EwriMasterBean objInsuranceMasterBean) throws Exception {
		EwriMasterResultBean insuranceMasterResultBean = new EwriMasterResultBean();
		Long insuranceMasterId = objInsuranceMasterBean.getInsuranceMasterId();
		if (insuranceMasterId==null || insuranceMasterId == NumberUtils.LONG_ZERO) {
			insuranceMasterId = insuranceMasterDao.saveInsuranceMaster(objInsuranceMasterBean);
		}
		if (insuranceMasterId > NumberUtils.LONG_ZERO) {
			boolean isSuccess = false;
			boolean isSaved = false;
			boolean isUpdated = false;
			if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_EW_CODE)) {
				if (objInsuranceMasterBean.getInsuranceTypeHMBean().getInsuranceTypeId() == NumberUtils.LONG_ZERO) {
					isSuccess = insuranceMasterDao.saveInsuranceTypeHM(objInsuranceMasterBean , insuranceMasterId);
				} else {
					isSuccess = insuranceMasterDao.updateInsuranceTypeHM(objInsuranceMasterBean);
				}
//				if (isSuccess) {
//					objInsuranceMasterBean.setInsuranceTypeHMBean(insuranceMasterDao.getInsuranceTypeHM(insuranceMasterId));
//				}
			} 

			if (isSuccess) {
				objInsuranceMasterBean.setInsuranceMasterId(insuranceMasterId);
				insuranceMasterResultBean.setEwriMasterBean(objInsuranceMasterBean);
				insuranceMasterResultBean.setSuccess(isSuccess);
			}
		}
		return insuranceMasterResultBean;
	}


	@Override
	public EwriMasterResultBean checkOverlap(EwriMasterBean objInsuranceMasterBean) throws Exception {
		EwriMasterResultBean insuranceMasterResultBean = new EwriMasterResultBean();
		Long insuranceMasterId = objInsuranceMasterBean.getInsuranceMasterId();
		if (insuranceMasterId==null || insuranceMasterId == NumberUtils.LONG_ZERO) {
			insuranceMasterId = insuranceMasterDao.saveInsuranceMaster(objInsuranceMasterBean);
		}
		if (insuranceMasterId > NumberUtils.LONG_ZERO) {
			boolean isSuccess = false;
			if (objInsuranceMasterBean.getInsuranceTypeCode().equalsIgnoreCase(CommonUtil.INS_TYPE_EW_CODE)) {
				isSuccess = insuranceMasterDao.checkOverlap(objInsuranceMasterBean , insuranceMasterId);
			}
			insuranceMasterResultBean.setSuccess(isSuccess);
		}else{
			insuranceMasterResultBean.setSuccess(true);
		}
		return insuranceMasterResultBean;
	}
	
	@Override
	@Transactional
	public boolean deleteInsuranceMaster(Long insuranceMasterId) {
		insuranceMasterDao.deleteInsuranceMaster(insuranceMasterId);
		return true;
	}

	@Override
	public List<SpcaReportBean> getVesselList() {
		return insuranceMasterDao.getVesselList();
	}

//	@Override
//	public List<SelectivityBean> getVesselListMinimal() {
//		return insuranceMasterDao.getVesselListMinimal();
//	}

	@Override
	public List<BrokerBean> getBrokerList() {
		return insuranceMasterDao.getBrokerList();
	}

	@Override
	public List<ClubBean> getClubList() {
		return insuranceMasterDao.getClubList();
	}

	@Override
	public List<InsurerBean> getInsurerList() {
		return insuranceMasterDao.getInsurerList();
	}

//	@Override
//	public List<SelectivityBean> getFinancialYearList() {
//		return insuranceMasterDao.getFinancialYearList();
//	}

	@Override
	public EwriMasterResultBean getInsuranceTypesList(InsuranceMasterReportBean reportBean) {
		return insuranceMasterDao.getInsuranceTypesList(reportBean);
	}

	@Override
	public boolean addInsurerOrBroker(String code, String type) {
		return insuranceMasterDao.addInsurerOrBroker(code, type);
	}

//	@Override
//	public List<SelectivityBean> getClaimVesselList() {
//		return insuranceMasterDao.getClaimVesselList();
//	}

	public static Object getKeyFromValue(Map hm, Object value) {
		for (Object o : hm.keySet()) {
			if (hm.get(o).equals(value)) {
				return o;
			}
		}
		return "";
	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	public long DATEDIFF(String date1, String date2) {
		long MILLISECS_PER_DAY = 24 * 60 * 60 * 1000;
		long days = 0l;
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		Date dateIni = null;
		Date dateFin = null;
		try {
			dateIni = format.parse(date1);
			dateFin = format.parse(date2);
			days = (dateFin.getTime() - dateIni.getTime()) / MILLISECS_PER_DAY;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return days;
	}

	public static double round(double value, int places) {
		if (places < 0)
			throw new IllegalArgumentException();

		long factor = (long) Math.pow(10, places);
		value = value * factor;
		long tmp = Math.round(value);
		return (double) tmp / factor;
	}

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}
	
	@Override
	public EwriMasterResultBean getFromToDate(String voyageCode){
		return insuranceMasterDao.getFromToDate(voyageCode);
	}
	
	@Override
	public EwriMasterResultBean edit(String ewTypeId){
		return insuranceMasterDao.edit(ewTypeId);
	}
	
}
