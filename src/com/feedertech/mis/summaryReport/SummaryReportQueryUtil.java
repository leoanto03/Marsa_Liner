package com.feedertech.mis.summaryReport;


public class SummaryReportQueryUtil {


	public static final String GET_VESSEL_LIST = "select distinct v.vessel_code as id ," + "v.vessel_code || '-' || v.vessel_name as text "
			+ "from vessel_master v, vessel_service_master vsm, sector_master sm, "
			+ "VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and "
			+ "vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and "
			+ "ur.form_code = ? and ur.user_id = ? and v.VESSEL_ACTIVE='Y' and "
			+ "v.vessel_name is not null and v.vessel_code is not null order by text";

	public static final String GET_VOYAGE_LIST = "select " + " distinct v.voyage_id as id,v.voyage_id as text " + "from "
			+ "voyage v,vessel_master ve " + "where " + "v.vessel_id = ve.vessel_code and "
			+ "v.created_date is not null and v.voyage_id is not null  order by v.voyage_id  ";

	public static final String GET_SERVICE_LIST = "select " + "distinct vs.SECTOR_CODE AS id,vs.SECTOR_CODE AS text  "
			+ "from vessel_service_master vs,sector_master s " + "where vs.sector_code=s.sector_code and s.sec_company_code=? "
			+ "order by vs.sector_code";

	public static final String GET_COMPANY_LIST = " select company_code as id, company_name as text from company_master";

	public static final String SELECT_ACCOUNT_HEAD_LIST = "select ACCT_HEAD_CODE as id,ACCT_HEAD_NAME as text from ACCOUNT_HEAD_MASTER order by ACCT_HEAD_NAME";
	public static final String GET_MAIN_REPORT_EXPENSES(SummaryReportBean bean) {
		String sql = "";
		String groupBy = "";
		String whereCond = "";
	  String identity1 = "";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			groupBy = " ,vessel_id ";
			whereCond += " where  vessel_id='" + bean.getVesselCode() + "' ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			groupBy = " ,voyage_no ";
			whereCond += " where voyage_no='" + bean.getVoyageId() + "' ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			groupBy = " ,SECTOR_ID";
			whereCond += " where SECTOR_ID='" + bean.getServiceCode() + "' ";
		} 
		
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+" COMPANY_ID='" + bean.getCompanyCode() + "' ";
		}

		sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, CR usdCredit, DR usdDebit,(DR - CR) as total ," + "AH accoundHead " + groupBy
				+ " from ( select AH,sum(cr) cr, sum(dr) dr,sg " + groupBy + " from vw_operation_expenses() VW ";
		sql += whereCond + " group by ah,sg " + groupBy + ") T1 " + " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE"
				+ "  where  sg  LIKE ANY(ARRAY['50%','60%','80%']) " ;

	  	System.out.println("Expense Query +++++++++++++++++++" + sql);
		return sql;
	}


	public static final String GET_MAIN_REPORT_INCOME(SummaryReportBean bean) {
		String sql = "";
		String groupBy = "";
		String whereCond = "";
String identity1 = "";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			groupBy = " ,vessel_id ";
			whereCond += " where  vessel_id='" + bean.getVesselCode() + "' ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			groupBy = " ,voyage_no ";
			whereCond += " where voyage_no='" + bean.getVoyageId() + "' ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			groupBy = " ,SECTOR_ID";
			whereCond += " where SECTOR_ID='" + bean.getServiceCode() + "' ";
		} 
		
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+" COMPANY_ID='" + bean.getCompanyCode() + "' ";
		}
		sql =    " select AH accountNo, A.ACCT_HEAD_NAME accountName, CR usdCredit, DR usdDebit,  (CR - DR) as total , AH accoundHead "
		+ groupBy + " from ( select AH,sum(cr) cr, sum(dr) dr,sg" + groupBy + " from vw_operation_expenses() VW ";
	  	sql += whereCond + " group by ah,sg " + groupBy + " ) T1  left outer join  Account_head_master A "
       + "  on AH = ACCT_HEAD_CODE  where  sg  LIKE ANY(ARRAY['40%','70%'])";
	  	
	  	System.out.println("Income Query +++++++++++++++++++" + sql);
  
		 return sql;
	}

}
