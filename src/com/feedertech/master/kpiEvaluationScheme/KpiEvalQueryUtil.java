package com.feedertech.master.kpiEvaluationScheme;

public class KpiEvalQueryUtil {

	public static final String GET_DROPDOWN_KPICATEGORIES = "SELECT kpi_cat_code as id ,kpi_cat_name as text FROM kpi_categories WHERE status = TRUE";

	public static final String list = "select es_code as esCode, entity, evaluation_frequency as efreq, scheme_name as schemeName, " +
			"to_char(hdr.valid_from,'dd/MM/yyyy') as validFrom, to_char(hdr.valid_till,'dd/MM/yyyy') as validTill, " +
			"em.emp_name as createdBy, to_char(hdr.created_date,'dd/MM/yyyy') as createdDate " +
			"from evaluation_scheme_hdr hdr " + 
			"left join employee_master em on hdr.created_by = em.emp_id " +
			"order by es_code desc";

	public static final String EDIT_DTL = "select false as select, dtl.kpi_cat_code as kpiCategories, " +
	        "dtl.percentage as percentage from evaluation_scheme_dtl dtl where es_hdr_code=?";

	// Generate next ES code (header)
	public static String GET_NEXT_ES_CODE = 
	    "SELECT CASE WHEN (SELECT MAX(es_code) FROM evaluation_scheme_hdr WHERE es_code::text ~* ?) " +
	    "IS NULL THEN '0001' ELSE LPAD(CAST(CAST(SUBSTRING((SELECT MAX(es_code) FROM evaluation_scheme_hdr WHERE es_code::text ~* ?),3) AS INT) + 1 AS TEXT),4,'0') END";

	// Generate next ESD code (detail)
	public static String GET_NEXT_ES_DTL_CODE = 
			"SELECT CASE WHEN (SELECT MAX(es_dtl_code) FROM evaluation_scheme_dtl WHERE es_dtl_code::text ~* ?) " +
				    "IS NULL THEN '0001' ELSE LPAD(CAST(CAST(SUBSTRING((SELECT MAX(es_dtl_code) FROM evaluation_scheme_dtl WHERE es_dtl_code::text ~* ?),4) AS INT) + 1 AS TEXT),4,'0') END";

	// Insert into header table (timestamps)
	public static String INSERT_EVAL_HDR = "INSERT INTO evaluation_scheme_hdr " +
	    "(es_code, entity, evaluation_frequency, scheme_name, valid_from, valid_till, created_by, created_date) " +
	    "VALUES (?, ?, ?, ?, to_timestamp(?, 'DD/MM/YYYY'), to_timestamp(?, 'DD/MM/YYYY'), ?, now())";

	// Insert into detail table (percentage as int)
	public static String INSERT_EVAL_DTL = "insert into evaluation_scheme_dtl (es_dtl_code,es_hdr_code,kpi_cat_code,percentage) values(?,?,?,CAST(? AS INTEGER))";


	
	public static String edit = "select hdr.es_code as esCode, hdr.entity, hdr.evaluation_frequency as efreq, " +
	        "hdr.scheme_name as schemeName, to_char(hdr.valid_from, 'dd/MM/yyyy') as validFrom, " + 
	        "to_char(hdr.valid_till, 'dd/MM/yyyy') as validTill " + 
	        "from evaluation_scheme_hdr hdr where es_code=?";

	public static String sql="SELECT COUNT(*) FROM kpi_categories WHERE LOWER(kpi_cat_code) = LOWER(?)";

	public static String delete_hdr="delete from evaluation_scheme_hdr where es_code =?";

	public static String delete_dtl="delete from evaluation_scheme_dtl where es_hdr_code =?";

	public static final String update="update evaluation_scheme_hdr set  entity=?,evaluation_frequency=?,scheme_name=?,valid_from=to_timestamp(?,'dd/mm/yyyy hh24:mi'),valid_till=to_timestamp(?,'dd/mm/yyyy hh24:mi'),modified_by=?,modified_date=now()  where es_code=?";

	public static final String INSERT_KpiCDetails = "INSERT INTO evaluation_scheme_dtl (es_hdr_code, es_dtl_code, kpi_cat_code,percentage,created_by,created_date) values (?,?,?,?,?,now()) returning es_dtl_code";

	public static final String UPDATE_DTLTABLE = "UPDATE evaluation_scheme_dtl SET percentage=?, modified_by=?, modified_date=now() WHERE es_dtl_code=? and  es_hdr_code=? returning kpi_cat_code";
			

	public static final String Delete_List = "delete from evaluation_scheme_dtl where es_hdr_code=?";

	public static final String Eval_list = "select hdr.es_code as esCode,hdr.entity,hdr.evaluation_frequency as efreq,hdr.scheme_name as schemeName,to_char(hdr.valid_from, 'dd/MM/yyyy') as validFrom,to_char(hdr.valid_till, 'dd/MM/yyyy') as validTill,       \r\n" + 
			"			 dtl.es_dtl_code as kpiDtlCode, kc.kpi_cat_name as kpiCategories ,dtl.percentage as percentage,um1.user_name as createdBy,to_char(hdr.created_date,'dd/MM/yyyy') as createdDate,um2.user_name as modifiedBy,to_char(hdr.modified_date,'dd/MM/yyyy') as modifiedDate          \r\n" + 
			"			  from evaluation_scheme_hdr hdr join evaluation_scheme_dtl dtl on hdr.es_code=dtl.es_hdr_code        \r\n" + 
			"			  left join user_master um1 on hdr.created_by=um1.user_Id left join user_master um2 on um2.user_Id=hdr.modified_by left join kpi_categories kc on kc.kpi_cat_code=dtl.kpi_cat_code where hdr.es_code=?\r\n" + 
			"";


	
	
	

	public static String del1(String kpiDtlCode) {
	    if (kpiDtlCode == null || kpiDtlCode.trim().isEmpty()) {
	        // Make sure we delete all details if list is empty
	        return "delete from evaluation_scheme_dtl where es_hdr_code=?";
	    } else {
	        return "delete from evaluation_scheme_dtl where es_hdr_code=? and es_dtl_code not in (" + kpiDtlCode + ")";
	    }
	}

	
	public static final String CHECK_DUPLICATE_SCHEME_NAME="SELECT COUNT(*) FROM evaluation_scheme_hdr WHERE LOWER(REGEXP_REPLACE(scheme_name, '\\s+', '', 'g'))= LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g'));\r\n";
	public static final String CHECK_DUPLICATE_SCHEME_NAME_UPDATE="SELECT COUNT(*) FROM evaluation_scheme_hdr WHERE LOWER(REGEXP_REPLACE(scheme_name, '\\s+', '', 'g'))= LOWER(REGEXP_REPLACE(?, '\\s+', '', 'g')) AND es_code <> ?;\r\n";


}
