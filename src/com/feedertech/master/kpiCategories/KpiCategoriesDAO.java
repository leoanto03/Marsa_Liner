package com.feedertech.master.kpiCategories;

import java.util.List;

public interface KpiCategoriesDAO {

	public List<KpiCategoriesBean> getList();

	public KpiCategoriesBean getEdit(String id);

	public KpiCategoriesBean insert(KpiCategoriesBean bean);

	public KpiCategoriesBean update(KpiCategoriesBean obean);

	public boolean delete(String id);





}
