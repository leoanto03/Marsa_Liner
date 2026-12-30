package com.feedertech.master.insuranceComparison;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class InsuranceComparisonServiceImpl implements InsuranceComparisonService {

	@Autowired
	private InsuranceComparisonDAO dao;

	@Override
	public List<InsuranceComparisonBean> getList() { return dao.getList(); }

	@Override
	public InsuranceComparisonBean insert(InsuranceComparisonBean bean) { return dao.insert(bean); }

	@Override
	public InsuranceComparisonBean getEdit(String id) { return dao.getEdit(id); }

	@Override
	public InsuranceComparisonBean update(InsuranceComparisonBean bean) { return dao.update(bean); }

	@Override
	public boolean delete(String id) { return dao.delete(id); }

	@Override
	public List<SelectivityBean> getVendorDropdown() { return dao.getVendorDropdown(); }
}
