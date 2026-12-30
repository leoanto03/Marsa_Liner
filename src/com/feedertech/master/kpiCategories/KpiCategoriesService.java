package com.feedertech.master.kpiCategories;

import java.util.List;

public interface KpiCategoriesService {

	public List<KpiCategoriesBean> getList();

	public KpiCategoriesBean getEdit(String id);

	public KpiCategoriesBean insert(KpiCategoriesBean bean);

	public KpiCategoriesBean update(KpiCategoriesBean bean);


	public boolean delete(String id);
	public boolean ExportExcel(String KPICategories, KpiCategoriesBean kpBean) throws Exception;



}
