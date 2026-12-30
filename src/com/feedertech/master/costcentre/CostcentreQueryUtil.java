package com.feedertech.master.costcentre;

public class CostcentreQueryUtil {

	public static String sCompanyDropDown = "select company_code as company,company_name as id,company_name as text from company_master";

	public static String sTypeDropDown = "select type_id as type,type_name as id,type_name as text from type_master";

	public static String sProjectDropDown = "select project_id as project,project_name as id,project_name as text from project_master";

	public static String sAddCostCentre = "INSERT INTO  cost_centre(cost_code, cost_centre_name, company_code, cost_type, project_id, created_by, created_date ) VALUES ('CC'||nextval('cost_code_seq'::regclass), ?, ?, ?, ?, ?, now())";

	public static String sGetCostCentreValues = "SELECT cost_code as cCode, cost_centre_name as ccName, cost_type as type, company_code as company, project_id as project from cost_centre";

}
