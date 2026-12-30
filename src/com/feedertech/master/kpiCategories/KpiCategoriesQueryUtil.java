package com.feedertech.master.kpiCategories;

public class KpiCategoriesQueryUtil {
	public static final String list = "select p.id as Id, p.kpi_cat_code as catcode, p.kpi_cat_name as catname, p.kpi_cat_short_name as catshortname, p.description, CASE WHEN p.status = true THEN 'Active' ELSE 'InActive' END AS liststatus, " + 
			"emc.emp_name as createdby, to_char(p.created_date,'DD/MM/YYYY') as createddate, emm.emp_name as modifiedby, to_char(p.modified_date,'DD/MM/YYYY') as modifieddate " + 
			"from kpi_Categories p " + 
			"left join employee_master emc on emc.emp_id = p.created_by " + 
			"left join employee_master emm on emm.emp_id = p.modified_by " + 
			"order by p.kpi_cat_code desc";
	
	public static final String insert =" insert into kpi_Categories (kpi_cat_code,kpi_cat_name,kpi_cat_short_name,description,status,created_by,created_date)"  
			+" values(?,?,?,?,?,?,now())";
	
	public static final String delete ="delete from kpi_Categories where kpi_cat_code = ?";
	
	public static final String update = "update kpi_Categories set kpi_cat_name=?,kpi_cat_short_name=?,description=?,status=?,"
			+"modified_by=?,modified_date=now()"+" WHERE kpi_cat_code=?";

	public static final String edit = "select p.id as Id, p.kpi_cat_code as catcode, p.kpi_cat_name as catname, p.kpi_cat_short_name as catshortname, p.description, p.status, " + 
			"to_char(p.created_date,'DD/MM/YYYY') as createddate, to_char(p.modified_date,'DD/MM/YYYY') as modifieddate, emc.emp_name as createdby, emm.emp_name as modifiedby " + 
			"from kpi_Categories p " + 
			"left join employee_master emc on emc.emp_id = p.created_by " + 
			"left join employee_master emm on emm.emp_id = p.modified_by " + 
			"where p.kpi_cat_code=?";
	
	public static final String edit_code="SELECT  case when (select max(kpi_cat_code )from kpi_Categories where kpi_cat_code::text~* ?)"  
						+ " is null then '0001' ELSE lpad(cast(cast((SUBSTRING((select max(kpi_cat_code) from kpi_Categories where kpi_cat_code::text~* ?),2))" 
						+ " as int)+ 1 as text),4,'0')  END";
	
	public static final String CHECK_DUPLICATE_NAME = 
		    "SELECT COUNT(*) FROM kpi_categories WHERE LOWER(REGEXP_REPLACE(kpi_cat_name, '\\s+', '', 'g'))= LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g'))";

		public static final String CHECK_DUPLICATE_SHORTNAME = 
		    "SELECT COUNT(*) FROM kpi_categories WHERE LOWER(kpi_cat_short_name) = LOWER(?)";

		public static final String CHECK_DUPLICATE_NAME_EXCLUDE_ID = 
		    "SELECT COUNT(*) FROM kpi_categories WHERE LOWER(REGEXP_REPLACE(kpi_cat_name, '\\s+', '', 'g'))= LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g')) AND kpi_cat_code <> ?";

		public static final String CHECK_DUPLICATE_SHORTNAME_EXCLUDE_ID = 
		    "SELECT COUNT(*) FROM kpi_categories WHERE LOWER(kpi_cat_short_name) = LOWER(?) AND kpi_cat_code <> ?";

	
	


}
