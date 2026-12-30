package com.feedertech.master.vesselInsuranceValues;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class VesselInsuranceValuesServiceImpl implements VesselInsuranceValuesService {

	@Autowired
	private VesselInsuranceValuesDAO dao;

	@Override
	public List<VesselInsuranceValuesBean> getList() { return dao.getList(); }

	@Override
	public VesselInsuranceValuesBean insert(VesselInsuranceValuesBean bean) { return dao.insert(bean); }

	@Override
	public VesselInsuranceValuesBean getEdit(String id) { return dao.getEdit(id); }

	@Override
	public VesselInsuranceValuesBean update(VesselInsuranceValuesBean bean) { return dao.update(bean); }

	@Override
	public boolean delete(String id) { return dao.delete(id); }

	@Override
	public List<SelectivityBean> getVesselDropdown() { return dao.getVesselDropdown(); }

	@Override
	public VesselInsuranceValuesBean getByVesselCode(String vesselCode) { return dao.getByVesselCode(vesselCode); }
}
