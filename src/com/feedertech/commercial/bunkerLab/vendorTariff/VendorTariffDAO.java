package com.feedertech.commercial.bunkerLab.vendorTariff;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface VendorTariffDAO {

	/*VendorTariffBean addTender(VendorTariffBean tariff, String userId) throws Exception;

	List<VendorTariffBean> getList(int limit, int offset);

	VendorTariffBean getEdit(String tariff);

	VendorTariffBean update(VendorTariffBean tariff, String userId);

	boolean delete(String tariff);*/

	List<VendorTariffBean> getTenderList() throws CustomException;

	VendorTariffBean addTender(VendorTariffBean vendorTariffBean, String userId) throws CustomException;	

	VendorTariffResultBean getTenderCalendar(String code);

	VendorTariffBean updateTenderCalendar(VendorTariffBean vendorTariffBean, String userId) throws CustomException;
	
	boolean deleteTenderCalendar(String tenderCalendarId);

	/*public VendorTariffBean edit(int code) throws CustomException;

	VendorTariffBean update(VendorTariffBean vendorTariffBean, String userId) throws CustomException;*/

}
