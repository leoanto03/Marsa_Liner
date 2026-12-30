package com.feedertech.finance.controlscreen.jvtariffcategory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.controlscreen.jvtariff.JvTariffResultBean;

@Transactional
@Service
public class JvTariffCategoryServiceImpl implements JvTariffCategoryService {

	@Autowired
	JvTariffCategoryDAO objJvTariffDAO;

	@Override
	public List<JvTariffCategoryBean> getJvTariffList(int limit, int offset) {
		return objJvTariffDAO.getJvTariffList(limit, offset);
	}

	@Override
	public List getServicePort(String service) {
		return objJvTariffDAO.getServicePort(service);
	}

	@Override
	public List getSurcharge() {
		return objJvTariffDAO.getSurcharge();
	}

	@Override
	public List<JvTariffCategoryBean> saveJVTariffHeader(JvTariffCategoryBean lJvTariffBean) throws Exception {
		return objJvTariffDAO.saveJVTariffHeader(lJvTariffBean);

	}

	@Override
	public List<JvTariffCategoryBean> getJvSummary(String jvTariffNo) {
		return objJvTariffDAO.getJvSummary(jvTariffNo);
	}

	@Override
	public List<JvTariffCategoryBean> editJvSummary(String jvTariffNo) {
		return objJvTariffDAO.editJVHeader(jvTariffNo);
	}

	@Override
	public List getSurchargeNOTDefault() {
		return objJvTariffDAO.getSurchargeNOTDefault();
	}

	@Override
	public List getSurchargeDefault() {
		return objJvTariffDAO.getSurchargeDefault();
	}

	@Override
	public void deleteJvTariff(String jvTariffNo) {
		objJvTariffDAO.deleteJvTariff(jvTariffNo);

	}

	@Override
	public List<JvTariffCategoryBean> updateJvTariffHeader(JvTariffCategoryBean lJvTariffBean)  throws Exception{
		return objJvTariffDAO.updateJvTariffHeader(lJvTariffBean);
	}

	@Override
	public List<JvTariffCategoryBean> getJvPartner() {
		return objJvTariffDAO.getJvPartner();
	}

	@Override
	public List getDropDownValue() {
		return objJvTariffDAO.getDropDownValue();
	}

	@Override
	public List<JvTariffCategoryBean> getCustCategory() {
		return objJvTariffDAO.getCustCategory();
	}

	@Override
	public JvTariffCategoryResultBean Duplicate(JvTariffCategoryBean quotationBean) {
		JvTariffCategoryResultBean bean=new JvTariffCategoryResultBean();
		try{
		ArrayList tableData = quotationBean.getCharges();
		
		List<CommonUtilityBean> lSelectedCustomer = quotationBean.getSelectedCustomerCategory();
		
		String alert="";
		for (CommonUtilityBean objCommonUtilityBean : lSelectedCustomer) {
			String customer = objCommonUtilityBean.getId();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				JvTariffResultBean portpair = new JvTariffResultBean();
				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;			   
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					
					List<String> lsector =new ArrayList<>();
					try{
						  lsector = (List<String>) objchargesDetails.get("sector");
					 }catch(Exception userex){
						 
					 }
					if(lsector!=null && lsector.size()>0){
				         for (String sSector : lsector) {
				      alert= objJvTariffDAO.OldTariffBeforsave(checkData(String.valueOf(objchargesDetails.get("subValidFrom"))),
									checkData(String.valueOf(objchargesDetails.get("remarks"))),checkData(String.valueOf(objchargesDetails.get("pol"))), 
									checkData(String.valueOf(objchargesDetails.get("pod"))),customer, quotationBean.getJvTariffNo(), 
									sSector, quotationBean.getJvType(), quotationBean.getJvpartner(), 
									checkData((String) objchargesDetails.get("subValidFrom")),checkData(String.valueOf(objchargesDetails.get("subValidTo"))));
		              }
 
				}
		}
	
			}
		}
		bean.setSuccess(true);
		if(alert.equalsIgnoreCase(" From Date is less than from date of overlapping old tariff")){
			bean.setSuccess(false);
			bean.setMessage(alert);
		 }
		else if(alert!=null && !alert.isEmpty()){
			bean.setSuccess(true);
			bean.setMessage(alert);
		}
		}catch(Exception e){
			bean.setSuccess(false);
			bean.setMessage(e.getMessage());
		}
		return bean;

	}
	
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value.trim();
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	@Override
	public JvTariffCategoryResultBean checkDuplicateTariff(JvTariffCategoryBean lQuotationBean) {
		JvTariffCategoryResultBean bean=new JvTariffCategoryResultBean();
		try{
		ArrayList tableData = lQuotationBean.getCharges();
		
		List<CommonUtilityBean> lSelectedCustomer = lQuotationBean.getSelectedCustomerCategory();
		
		String alert="";
		for (CommonUtilityBean objCommonUtilityBean : lSelectedCustomer) {
			String customer = objCommonUtilityBean.getId();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				JvTariffResultBean portpair = new JvTariffResultBean();
				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;			   
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					
					List<String> lsector =new ArrayList<>();
					try{
						  lsector = (List<String>) objchargesDetails.get("sector");
					 }catch(Exception userex){
						 
					 }
					if(lsector!=null && lsector.size()>0){
				         for (String sSector : lsector) {
				      alert= objJvTariffDAO.OldTariff(checkData(String.valueOf(objchargesDetails.get("subValidFrom"))),
									checkData(String.valueOf(objchargesDetails.get("remarks"))),checkData(String.valueOf(objchargesDetails.get("pol"))), 
									checkData(String.valueOf(objchargesDetails.get("pod"))),customer, lQuotationBean.getJvTariffNo(), 
									sSector, lQuotationBean.getJvType(), lQuotationBean.getJvpartner(), 
									checkData((String) objchargesDetails.get("subValidFrom")),checkData(String.valueOf(objchargesDetails.get("subValidTo"))));
		              }
 
				}
		}
	
			}
		}
		bean.setSuccess(true);
		if(alert.equalsIgnoreCase("From Date is less than from date of overlapping old tariff")){
			bean.setSuccess(false);
			bean.setMessage(alert);
		 }
		else if(alert!=null && !alert.isEmpty()){
			bean.setSuccess(true);
			bean.setMessage(alert);
		}
		}catch(Exception e){
			bean.setSuccess(false);
			bean.setMessage(e.getMessage());
		}
		return bean;
	}

}
