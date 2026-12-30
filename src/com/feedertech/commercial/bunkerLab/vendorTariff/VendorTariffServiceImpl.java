package com.feedertech.commercial.bunkerLab.vendorTariff;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class VendorTariffServiceImpl implements VendorTariffService{
	
	@Autowired
	VendorTariffDAO vendorTariffDAO;

	/*@Override
	public VendorTariffBean add(VendorTariffBean tariff, String userId) throws Exception {
		// TODO Auto-generated method stub
		return vendorTariffDAO.addTender(tariff, userId);
	}

	@Override
	public List<VendorTariffBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		return vendorTariffDAO.getList(limit,offset);
	}

	@Override
	public VendorTariffBean getEdit(String tariff) {
		// TODO Auto-generated method stub
		return vendorTariffDAO.getEdit(tariff);
	}

	@Override
	public VendorTariffBean update(VendorTariffBean tariff,String userId) {
		// TODO Auto-generated method stub
		return vendorTariffDAO.update(tariff, userId);
	}

	@Override
	public boolean delete(String tariff) {
		// TODO Auto-generated method stub
		return vendorTariffDAO.delete(tariff);
	}*/

	@Override
	public List<VendorTariffBean> getTenderList() throws CustomException {
		// TODO Auto-generated method stub
		return vendorTariffDAO.getTenderList();
	}

	@Override
	public VendorTariffBean addTender(VendorTariffBean vendorTariffBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return vendorTariffDAO.addTender(vendorTariffBean,userId);
	}

	/*@Override
	public VendorTariffResultBean getTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return vendorTariffDAO.getTenderCalendar(tenderCalendarId);
	}*/

	@Override
	public VendorTariffBean updateTenderCalendar(VendorTariffBean vendorTariffBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return vendorTariffDAO.updateTenderCalendar(vendorTariffBean,userId);
	}

	@Override
	public boolean deleteTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return vendorTariffDAO.deleteTenderCalendar(tenderCalendarId);
	}

	@Override
	public VendorTariffResultBean getTenderCalendar(String code) {
		// TODO Auto-generated method stub
		return vendorTariffDAO.getTenderCalendar(code);
	}

	/*@Override
	public VendorTariffBean edit(int code) throws Exception {
		// TODO Auto-generated method stub
		return vendorTariffDAO.edit(code);
	}

	@Override
	public VendorTariffBean update(VendorTariffBean vendorTariffBean, String userId) throws Exception {
		// TODO Auto-generated method stub
		return vendorTariffDAO.update(vendorTariffBean,userId);
	}*/
}
