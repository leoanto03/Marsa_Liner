package com.feedertech.master.insuranceComparison;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface InsuranceComparisonService {

	List<InsuranceComparisonBean> getList();

	InsuranceComparisonBean insert(InsuranceComparisonBean bean);

	InsuranceComparisonBean getEdit(String id);

	InsuranceComparisonBean update(InsuranceComparisonBean bean);

	boolean delete(String id);

	List<SelectivityBean> getVendorDropdown();
}
