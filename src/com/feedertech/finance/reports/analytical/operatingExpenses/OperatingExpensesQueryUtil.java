package com.feedertech.finance.reports.analytical.operatingExpenses;

import org.springframework.security.core.context.SecurityContextHolder;

import com.feedertech.master.user.UserDetail;

public class OperatingExpensesQueryUtil {

	public static final String GET_VESSEL_LIST = "select distinct v.vessel_code as id ," + "v.vessel_code || '-' || v.vessel_name as text "
			+ "from vessel_master v, vessel_service_master vsm, sector_master sm, "
			+ "VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and "
			+ "vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and "
			+ "ur.form_code = ? and ur.user_id = ? and v.VESSEL_ACTIVE='Y' and "
			+ "v.vessel_name is not null and v.vessel_code is not null order by text";
	
	public static final String GET_VESSEL_LIST_SIN = "select distinct v.vessel_code as id ," + "v.vessel_code || '-' || v.vessel_name as text "
			+ "from vessel_master v, vessel_service_master vsm, sector_master sm, "
			+ "VIEW_USER_RIGHTS_FOR_LIST ur  where vsm.vessel_code = v.vessel_code and "
			+ "vsm.sector_code = sm.sector_code and sm.sec_company_code = ur.company_code and "
			+ "ur.form_code = ? and ur.user_id = ? and v.VESSEL_ACTIVE='Y' and  v.vessel_code in (select distinct  vessel_id  From voyage where  sector_id in('CIX','GALEX') or  mktg_flag like '%SIN%') "
			+ " and v.vessel_name is not null and v.vessel_code is not null order by text ";
	
	public static final String GET_VESSEL_LIST_SIN_1 = " select distinct v.vessel_code as id , v.vessel_code || '-' || v.vessel_name as text "
	 + " from vessel_master v where  v.vessel_code in (select distinct  vessel_id  From voyage where  sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS') or  mktg_flag like '%SIN%') "
	+ " and v.vessel_name is not null and v.vessel_code is not null order by text ";

	
	//public static final String GET_VESSEL_LIST_SIN =  "select distinct  voyage_id  From voyage where  sector_id in('CIX','GALEX') or  mktg_flag like '%SIN%'";

	public static final String GET_VOYAGE_LIST = "select  distinct v.voyage_id as id,v.voyage_id as text   from "
			+" voyage v,vessel_master ve,VIEW_USER_RIGHTS_FOR_LIST ur    where   v.vessel_id = ve.vessel_code  and v.company_wise = ur.company_code "
			+" and ur.form_code = ? "
			+" and ur.user_id = ? and v.created_date is not null and v.voyage_id is not null "
			+ " and (to_char(v.sch_start_date,'YYYY') in (select to_char(now(),'YYYY') union select to_char(date_trunc('year', now() - '1 year'::interval),'YYYY') union select to_char(date_trunc('year', now() - '3 year'::interval),'YYYY')) "
			+ " or "
			+ " to_char(v.sch_end_date ,'YYYY') in  (select to_char(now(),'YYYY') union select to_char(date_trunc('year', now() - '1 year'::interval),'YYYY') union select to_char(date_trunc('year', now() - '3 year'::interval),'YYYY')))"
			+ " order by v.voyage_id ";
	
	public static final String GET_VOYAGE_LIST_SIN = "select  distinct v.voyage_id as id,v.voyage_id as text   from "
			+" voyage v,vessel_master ve,VIEW_USER_RIGHTS_FOR_LIST ur    where   v.vessel_id = ve.vessel_code  and v.company_wise = ur.company_code "
			+" and ur.form_code = ? "
			+" and ur.user_id = ? and v.voyage_id in (select distinct  voyage_id  From voyage where  sector_id in('CIX','GALEX') or  mktg_flag like '%SIN%') and v.created_date is not null and v.voyage_id is not null  order by v.voyage_id ";
	
	public static final String GET_VOYAGE_LIST_SIN_1 = "select  distinct v.voyage_id as id,v.voyage_id as text   from "
			+" voyage v where v.voyage_id in (select distinct  voyage_id  From voyage where  sector_id in('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS') or  mktg_flag like '%SIN%') and v.created_date is not null and v.voyage_id is not null  order by v.voyage_id ";
	
	
	public static final String GET_THIRD_VOYAGE_LIST = "select distinct voyage_code as id,voyage_code as text from general_ledger where voyage_code not in (select voyage_id from voyage) and trim(voyage_code) is not null and voyage_code<>''  order by voyage_code";
	
	
	public static final String GET_THIRD_VOYAGE_LIST_SIN = "select distinct voyage_code as id,voyage_code as text from general_ledger where voyage_code not in (select voyage_id from voyage) and voyage_code in (select distinct  voyage_id  From voyage where  sector_id in('CIX','GALEX') or  mktg_flag like '%SIN%') and trim(voyage_code) is not null and voyage_code<>''  order by voyage_code";

	public static final String GET_THIRD_VOYAGE_LIST_SIN_1 = "select distinct voyage_code as id,voyage_code as text from general_ledger where voyage_code not in (select voyage_id from voyage) and voyage_code in (select distinct  voyage_id  From voyage where  sector_id in('CIX','GALEX') or  mktg_flag like '%SIN%') and trim(voyage_code) is not null and voyage_code<>''  order by voyage_code";


	public static final String GET_SERVICE_LIST = "select   distinct vs.SECTOR_CODE AS id,vs.SECTOR_CODE AS text " 
			 +" from vessel_service_master vs,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur "
		  +" where vs.sector_code=s.sector_code and s.sec_company_code = ur.company_code and ur.form_code = ? "
		+" and ur.user_id = ? "
					 +" order by vs.sector_code ";
	
	public static final String GET_SERVICE_LIST_SIN = "select   distinct vs.SECTOR_CODE AS id,vs.SECTOR_CODE AS text " 
			 +" from vessel_service_master vs,sector_master s,VIEW_USER_RIGHTS_FOR_LIST ur "
		  +" where vs.sector_code=s.sector_code and s.sec_company_code = ur.company_code and ur.form_code = ? "
		+" and ur.user_id = ?  and vs.SECTOR_CODE in (select distinct  sector_id  From voyage where  sector_id in('CIX','GALEX') or  mktg_flag like '%SIN%') "
					 +" order by vs.sector_code ";
	
	public static final String GET_SERVICE_LIST_SIN_1 = "select   distinct vs.SECTOR_CODE AS id,vs.SECTOR_CODE AS text " 
			 +" from vessel_service_master vs where vs.SECTOR_CODE in (select distinct  sector_id  From voyage where  sector_id in('CIX','GALEX') or  mktg_flag like '%SIN%') "
					 +" order by vs.sector_code ";

	public static final String GET_COMPANY_LIST = " select company_code as id, company_name as text from company_master";

	public static final String SELECT_ACCOUNT_HEAD_LIST = "select ACCT_HEAD_CODE as id,ACCT_HEAD_CODE || ' - ' || ACCT_HEAD_NAME as text from ACCOUNT_HEAD_MASTER order by ACCT_HEAD_NAME";

	public static final String SELECT_GRP_LIST = "select GROUP_HEAD_ID ||'0' as id,GROUP_HEAD_NAME as text from GROUP_HEAD_MASTER where group_head_id not in(1,2,3,9) ";

	public static final String SELECT_GRP_LIST_FOR_DUBAI = "select GROUP_HEAD_ID ||'0' as id,GROUP_HEAD_NAME as text from GROUP_HEAD_MASTER where group_head_id not in(3,9) ";

	public static final String GET_VOYAGE_LIST_LAST_FIVE = "select voyage_id as voyageId from view_prev_next_voyage where   voyage_id<=? order by voyage_id desc limit 5";

	public static final String GET_MAIN_REPORT(OperatingExpensesBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String sql = "";
		String groupBy = "";
		String whereCond = "";
		String identity = "";String identity1 = "";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			groupBy = " ,vessel_id ";
			whereCond += " where  vessel_id IN ('" + bean.getVesselCode() + "') ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			groupBy = " ,voyage_no ";
			whereCond += " where voyage_no IN ('" + bean.getVoyageId() + "') ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			groupBy = " ,SECTOR_ID";
			whereCond += " where SECTOR_ID IN ('" + bean.getServiceCode() + "' )";
		} 
		
		 if (bean.getThirdpartyvoyageId()  != null && !bean.getThirdpartyvoyageId() .isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy = " ,voyage_no";
			whereCond +=identity1+ " voyage_no IN ('" + bean.getThirdpartyvoyageId() + "' )";
		} 
		
		
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			//groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+" COMPANY_ID in(" + bean.getCompanyCode() + ")";
		}/*else if(!userDetails.getUserId().equals("M001")){
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+ "COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' ) ";
		}*/
	
		if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,sg ";
			whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
		}
		if (bean.getPol()!= null && !bean.getPol().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			//whereCond += identity1+" pol in(" + bean.getPol() + ")";
			whereCond += identity1+" ((pol in(" + bean.getPol() + ") and null_or_empty(polseq)=true) or (pol in(" + bean.getPol() + ") and polSeq in(" + bean.getPolSeq() + ")))";
		}else if(bean.getPolSeq()!=null && !bean.getPolSeq().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			
			String[] polArr = bean.getPolSeq().split("-");
			whereCond += identity1+" pol in('" + polArr[1] + "')";
			whereCond += identity1+" polSeq in(" + polArr[0] + ")";

		}
		
		
		if (bean.getPod() != null && !bean.getPod().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pod in(" + bean.getPod() + ")";
		} else if(bean.getPodSeq()!=null && !bean.getPodSeq().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			
			String[] podArr = bean.getPodSeq().split("-");
			whereCond += identity1+" pod in('" + podArr[1] + "')";
			whereCond += identity1+" podSeq in(" + podArr[0] + ")";
		}
		
		String compCode = userDetails.getCompanyCode();
		String compaCode = "compCode";
		sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead,COALESCE(creditAed,0) creditAed, COALESCE(debitAed) debitAed,COALESCE((debitAed - creditAed),0) balanceAed  " + groupBy
				+ " from ( select AH,sum(cr) cr, sum(dr) dr ,sum(localcredit) creditAed,sum(localdebit) debitAed " + groupBy + " from vw_operation_expenses('" + bean.getVoyageId() + "') VW ";
		sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
		if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
			identity = " where ";
			sql += identity + " AH='" + bean.getAccountCode() + "'";
		}
		
		sql += " order by sg,accountno";
		System.out.println(sql);
		return sql;
	}
	
	public static final String GET_MAIN_REPORT_PENDING_WPR(OperatingExpensesBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String sql = "";
		String groupBy = "";
		String whereCond = "";
		String identity = "";String identity1 = "";
		String subAcct[]={};
		
		
		
		if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			groupBy = " ,voyage_no ";
			
		}
		
		
	     if(!userDetails.getUserId().equals("M001")){
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			//groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+ "COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' ) ";
		}
	
		if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
			
			groupBy+= " ,sg ";
			
		}
		
	
		
		if(bean.getType().equalsIgnoreCase("Revenue")){
		   sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((CR - DR),0) balance ," + "AH accoundHead " + groupBy
				+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_voyage_sg('"+bean.getVoyageId() +"',ARRAY["+ bean.getGroupCode() +"]) VW ";
		   
		   identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+ " ah not in ('40000017') ";
		
		}
		else if(bean.getType().equalsIgnoreCase("RevenueJv")){
			   sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((CR - DR),0) balance ," + "AH accoundHead " + groupBy
					+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_voyage_sg('"+bean.getVoyageId() +"',ARRAY["+ bean.getGroupCode() +"]) VW ";
			   
			   identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				whereCond += identity1+ " ah in ('40000017') ";
			
			}
		else if(bean.getType().equalsIgnoreCase("Cost")){
			   sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE(( DR - CR),0) balance ," + "AH accoundHead " + groupBy
					+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_voyage_sg('"+bean.getVoyageId() +"',ARRAY["+ bean.getGroupCode() +"]) VW ";
			   
			 
			   identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				whereCond += identity1+ " ah not in ('50070007') ";
			
			}
		
		else if(bean.getType().equalsIgnoreCase("CostJv")){
			   sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE(( DR - CR),0) balance ," + "AH accoundHead " + groupBy
					+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_voyage_sg('"+bean.getVoyageId() +"',ARRAY["+ bean.getGroupCode() +"]) VW ";
			   
			   identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				whereCond += identity1+ " ah in ('50070007') ";
			
			}
		sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
		
		
		System.out.println(sql);
		return sql;
	}

	public static final String GET_SUB_REPORT(OperatingExpensesBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String accountCode = "";
		if (bean.getAccountNo().indexOf(",") == -1) {
			accountCode = "'" + bean.getAccountNo() + "'";
		} else {
			accountCode = bean.getAccountNo();
		}
		String sql = "select AH accountNo,a.acct_head_name as accountName, to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName,COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit,coalesce(localcredit, 0) creditAed,coalesce(localdebit, 0) debitAed,vessel_id vesselCode,voyage_no voyageId,pol as polport,pod as podport,podSeq,polSeq,case when null_or_empty(polSeq)  then pol else  polSeq || '-' || pol end as pol,case  when null_or_empty(podSeq)  then pod else  podSeq || '-' || pod end as pod from vw_operation_expenses('" + bean.getVoyageId() + "') IE "
				+ "left outer join  Account_head_master A on AH = ACCT_HEAD_CODE " + "where AH in (" + accountCode + ")";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			sql += " and  vessel_id IN ('" + bean.getVesselCode() + "') ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			sql += " and voyage_no IN ('" + bean.getVoyageId() + "') ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			sql += " and SECTOR_ID IN ('" + bean.getServiceCode() + "') ";
		}
		
		 if (bean.getThirdpartyvoyageId()  != null && !bean.getThirdpartyvoyageId() .isEmpty()) {
			 sql += " and  voyage_no IN ('" + bean.getThirdpartyvoyageId() + "' )";
		} 
		 
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
			sql += " and VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			sql += " and VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}if (bean.getPol()!= null && !bean.getPol().isEmpty()) {
			//sql += " and pol in(" + bean.getPol() + ") and polSeq in(" + bean.getPolSeq() + ")";
			sql += " and ((pol in(" + bean.getPol() + ") and null_or_empty(polseq)=true) or (pol in(" + bean.getPol() + ") and polSeq in(" + bean.getPolSeq() + ")))";
		}/*else if(bean.getPolSeq()!=null && !bean.getPolSeq().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			
			String[] polArr = bean.getPolSeq().split("-");
			whereCond += identity1+" pol in('" + polArr[1] + "')";
			whereCond += identity1+" polSeq in(" + polArr[0] + ")";

		}*/
		if (bean.getPod() != null && !bean.getPod().isEmpty()) {
			sql += " and pod in(" + bean.getPod() + ") ";
		}
		
		
		if (bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()) {
			sql += " and COMPANY_ID in (" + bean.getCompanyCode() + ") ";
		}
		/*else if(!userDetails.getUserId().equals("M001")){
		//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
			sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
		}*/
		sql += "order by AH, voucher_no";
		System.out.println("GET_SUB_REPORT--"+sql);
		return sql;
	}
	
	public static final String GET_VOYAGES(OperatingExpensesBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String sql = " SELECT vessel_name vessel,voyage.voyage_id as voyage_no,sector_id,to_char(t.completiondate,'YYYY-MM-DD') AS completion_date,to_char(t.commencedate,'YYYY-MM-DD') commencedate, to_char(t.completiondate, 'YYYY'::text) AS year,emptyteus,ladenteus,totalteus "+
	            " FROM "
	            + "  voyage left join voyage_completion_detail_new t  on t.voyage=voyage.voyage_id"
				+" inner join sector_master on sector_code=sector_id "
				+" inner join vessel_master on vessel_code= voyage.vessel_id "
	            + " left join ( "
	            +" select sum(COALESCE(M20, 0)+ 2 *(COALESCE(M40, 0) + COALESCE(M45, 0))) emptyteus,"
		+" sum((COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)+oog_slot_loss ) + 2*(COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )) as ladenteus,"
		+" sum((COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)+oog_slot_loss ) "
		+" + 2*(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0)"
				+" + COALESCE(IMCO_40,0) )) totalteus,voyage_id  from  loading_summary where approved_dt is not null and subslot ='BA1000' group by voyage_id) ls on ls.voyage_id=voyage.voyage_id where 1=1";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			sql += " and  voyage.vessel_id IN ('" + bean.getVesselCode() + "') ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			sql += " and voyage.voyage_id IN ('" + bean.getVoyageId() + "') ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			sql += " and sector_id IN ('" + bean.getServiceCode() + "') ";
		}
		if(bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()){
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				sql += " and voyage.voyage_id IN (select distinct voyage_no from vw_operation_expenses()  where VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')"
						+ "and VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') and COMPANY_ID='" + bean.getCompanyCode() + "')";
			}
			else if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				
				sql += " and voyage.voyage_id IN (select distinct voyage_no from vw_operation_expenses()  where VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')"
						+ " and COMPANY_ID in (" + bean.getCompanyCode() + ")";
				
			}
			else if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				sql += " and voyage.voyage_id IN (select distinct voyage_no from vw_operation_expenses()  where  "
						+ " VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') and COMPANY_ID='" + bean.getCompanyCode() + "')";
			}
		}else if(!userDetails.getUserId().equals("M001")){
			bean.setCompanyCode(userDetails.getCompanyCode());
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				sql += " and voyage.voyage_id IN (select distinct voyage_no from vw_operation_expenses()  where VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')"
						+ "and VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') and COMPANY_ID='" + bean.getCompanyCode() + "')";
			}
			else if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				
				sql += " and voyage.voyage_id IN (select distinct voyage_no from vw_operation_expenses()  where VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')"
						+ " and COMPANY_ID in (" + bean.getCompanyCode() + ")";
				
			}
			else if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				sql += " and voyage.voyage_id IN (select distinct voyage_no from vw_operation_expenses()  where  "
						+ " VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') and COMPANY_ID=(" + bean.getCompanyCode() + "))";
			}
		}
	 
		 
		
		
		sql+=" order by sector_id";
		System.out.println(sql);
		
		return sql;
	}
	
	public static final String GET_SUBACCOUNTCODE(OperatingExpensesBean bean,String type) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String sql = "";
		String groupBy = "";
		String whereCond = "";
		String identity = "";String identity1 = "";
		 
	  
		if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {			
			whereCond += identity1 + " and subgroup_acct_code  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
		}
	 
		
		String compCode = userDetails.getCompanyCode();
		String compaCode = "compCode";
		 sql = "select distinct ah,acct_head_name,sg,sub_group_acct_name from monthly_performance_report,sub_group_acct_master,"+
				  "  account_head_master where ah= acct_head_code"+
		          " and sub_group_acct_code=sg  "+whereCond+" order by  sg	"; 
		 
		 sql =  "select subgroup_acct_code sg,sub_group_acct_name,acct_head_code ah,acct_head_name from account_head_master,"+
		 "sub_group_acct_master where sub_group_acct_master.sub_group_acct_code=subgroup_acct_code  "+
		 "and acct_head_code not in (select ah from monthly_perf_acct_map) "+
		 whereCond+" order by  subgroup_acct_code ";
 	
		 sql="select sub_group_acct_name sg,sub_group_acct_name,acct_head_code ah,acct_head_name from monthly_perf_acct_map,account_head_master "+
		   " where ah=acct_head_code  and type_acct='"+type+"'"+
	      " order by  slno"; 

		
		System.out.println(sql);
		return sql;
	}
	
	
	 

	public static final String GET_MONTHLY_REPORT(OperatingExpensesBean bean) {
	 

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String sql = "";
		String groupBy = "";
		String whereCond = "";
		String identity = "";String identity1 = "";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			groupBy = " ,vessel_id ";
			whereCond += " where  vessel_id IN ('" + bean.getVesselCode() + "') ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			groupBy = " ,voyage_no ";
			whereCond += " where voyage_no IN ('" + bean.getVoyageId() + "') ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			groupBy = " ,SECTOR_ID";
			whereCond += " where SECTOR_ID IN ('" + bean.getServiceCode() + "' )";
		} else {
			whereCond += " where  voyage_no IN (select voyage_id from voyage) ";
			
		}
		
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+" COMPANY_ID='" + bean.getCompanyCode() + "' ";
		}else if(!userDetails.getUserId().equals("M001")){
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+ "COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' ) ";
		}
	
		/*if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,sg ";
			whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
		}*/
		if (bean.getPol()!= null && !bean.getPol().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pol in(" + bean.getPol() + ")";
		}else if(bean.getPolSeq()!=null && !bean.getPolSeq().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			
			String[] polArr = bean.getPolSeq().split("-");
			whereCond += identity1+" pol in('" + polArr[1] + "')";
			whereCond += identity1+" polSeq in(" + polArr[0] + ")";

		}
		if (bean.getPod() != null && !bean.getPod().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pod in(" + bean.getPod() + ")";
		}else if(bean.getPodSeq()!=null && !bean.getPodSeq().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			
			String[] podArr = bean.getPodSeq().split("-");
			whereCond += identity1+" pod in('" + podArr[1] + "')";
			whereCond += identity1+" podSeq in(" + podArr[0] + ")";
		}
		
		identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
		whereCond += identity1+" ah in(select ah from monthly_perf_acct_map)";	
		String compCode = userDetails.getCompanyCode();
		String compaCode = "compCode";
		sql = "select  voyage,substring(AH ,0,5) sg,AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
				+ " from ( select voyage_no voyage,AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses() VW ";
		sql += whereCond +  " group by voyage,ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
		if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
			identity = " where ";
			sql += identity + " AH='" + bean.getAccountCode() + "'";
		}
		
		System.out.println(sql);
		return sql;
	
		 
	}
	
	
	public static final String GET_EMPTY_VOYAGE(OperatingExpensesBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String sql = "";
		String groupBy = "";
		String whereCond = "";
		String identity = "";String identity1 = "";
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
		whereCond += " where  (voyage_no ='-' or voyage_no is null or voyage_no='' or voyage_no"
				+ " in (select distinct voyage_no from vw_operation_expenses()  where VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') and  VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') "
				+ "and voyage_no not in (select voyage_id from voyage)))";
	 
		}
		 
		
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+" COMPANY_ID='" + bean.getCompanyCode() + "' ";
		}else if(!userDetails.getUserId().equals("M001")){
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+ "COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' ) ";
		}
	/*
		if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,sg ";
			whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
		}*/
		if (bean.getPol()!= null && !bean.getPol().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pol in(" + bean.getPol() + ")";
		}
		if (bean.getPod() != null && !bean.getPod().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pod in(" + bean.getPod() + ")";
		}
		identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
		whereCond += identity1+" ah in(select ah from monthly_perf_acct_map)";	
		String compCode = userDetails.getCompanyCode();
		String compaCode = "compCode";
		sql = "select substring(AH ,0,5) sg,AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
				+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses() VW ";
		sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
		if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
			identity = " where ";
			sql += identity + " AH='" + bean.getAccountCode() + "'";
		}
		
		System.out.println(sql);
		return sql;
	}
	
	
	public static final String GET_MONTHLY_REPORT_NON(OperatingExpensesBean bean) {
		 

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String sql = "";
		String groupBy = "";
		String whereCond = "";
		String identity = "";String identity1 = "";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			groupBy = " ,vessel_id ";
			whereCond += " where  vessel_id IN ('" + bean.getVesselCode() + "') ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			groupBy = " ,voyage_no ";
			whereCond += " where voyage_no IN ('" + bean.getVoyageId() + "') ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			groupBy = " ,SECTOR_ID";
			whereCond += " where SECTOR_ID IN ('" + bean.getServiceCode() + "' )";
		}  
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty() && bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,monthyeardata ";
			whereCond += identity1+" VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') "; 		 
			whereCond +=  " and VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}else{
	
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,monthyeardata ";
			whereCond += identity1+" VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,monthyeardata ";
			whereCond += identity1+" VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}
		
		}
		if (bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+" COMPANY_ID in (" + bean.getCompanyCode() + ")";
		}else if(!userDetails.getUserId().equals("M001")){
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+ "COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' ) ";
		}
	 
		if (bean.getPol()!= null && !bean.getPol().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pol in(" + bean.getPol() + ")";
		}
		if (bean.getPod() != null && !bean.getPod().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pod in(" + bean.getPod() + ")";
		}
		identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
		whereCond += identity1+" ah in(select ah from monthly_perf_acct_map where type_acct='NON-OPERATING INVOICE_EXP REPORT')";	
		String compCode = userDetails.getCompanyCode();
		String compaCode = "compCode";
		sql = "select  substring(AH ,0,5) sg,AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
				+ " from ( select  AH,sum(cr) cr, sum(dr) dr " + groupBy + " from (select *,to_char(VOUCHER_DT,'YYYY-MM') monthyeardata from vw_operation_expenses()) VW ";
		sql += whereCond +  " group by  ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
		if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
			identity = " where ";
			sql += identity + " AH='" + bean.getAccountCode() + "'";
		}
		
		System.out.println(sql);
		return sql;
	
		 
	}

	public static String GET_CUSTOMER_TEUS_LIST(String allVoyageId) {
		String teusList="select mlo as mloCode,mlo_short_name as mloName,voyage_id as voyageId,sum(no_of_teus) as teus from loading_summary   "
+" inner join mlo_master m on m.mlo_code=mlo where mlo in (select distinct mlo  from loading_summary l   where voyage_id in("+allVoyageId+"))  "
+" and voyage_id in("+allVoyageId+ ")   "
+" group by voyage_id,mlo_short_name,mlo  order by voyageId desc,teus desc";
		return teusList;
	}

	public static String GET_NO_OF_TEUS_LIST(String allVoyageId) {
		String teusList="select  voyage_id as voyageId,sum(no_of_teus) as teus from loading_summary   "
+" inner join mlo_master m on m.mlo_code=mlo where mlo in (select distinct mlo  from loading_summary l   where voyage_id in("+allVoyageId+"))  "
+" and voyage_id in("+allVoyageId+ ")   "
+" group by voyage_id order by voyage_id desc";
		return teusList;
	}

	public static String GET_CUSTOMER_LIST(String allVoyageId,String voyageId) {
		String teusList="with a as(select distinct mlo_short_name,mlo  from loading_summary l   "
+"  inner join mlo_master m on m.mlo_code=l.mlo    "
+"   where voyage_id in("+allVoyageId+ "))   "
+"  ,b as (    "
+"  select distinct  mlo as mloCode,mlo_short_name as mloName,voyage_id as voyageId,sum(no_of_teus) as teus from loading_summary   "   
+"  inner join mlo_master m on m.mlo_code=mlo where mlo in (select distinct mlo  from loading_summary l   where voyage_id in('"+voyageId+"'))    " 
+"  and voyage_id =?      "
+"  group by voyage_id,mlo_short_name,mlo  order by voyageId desc,teus desc)   "

+"  select distinct a.mlo_short_name as mloName,coalesce(b.teus,0)::numeric as teus from a left join b on mlo=mloCode order by teus desc";
						return teusList;
	}

	public static String GET_MAIN_REPORT_New(OperatingExpensesBean bean,String allVoyageId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String sql = "";
		String groupBy = "";
		String whereCond = "";
		String identity = "";String identity1 = "";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			groupBy = " ,vessel_id ";
			whereCond += " where  vessel_id IN ('" + bean.getVesselCode() + "') ";
		} else if (allVoyageId != null && !allVoyageId.isEmpty()) {
			groupBy = " ,voyage_no ";
			whereCond += " where voyage_no IN ("+allVoyageId+") ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			groupBy = " ,SECTOR_ID";
			whereCond += " where SECTOR_ID IN ('" + bean.getServiceCode() + "' )";
		} 
		
		 if (bean.getThirdpartyvoyageId()  != null && !bean.getThirdpartyvoyageId() .isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy = " ,voyage_no";
			whereCond +=identity1+ " voyage_no IN ("+allVoyageId+")";
		} 
		
		
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+" COMPANY_ID='" + bean.getCompanyCode() + "' ";
		}else if(!userDetails.getUserId().equals("M001")){
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+ "COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' ) ";
		}
	
		if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,sg ";
			whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
		}
		if (bean.getPol()!= null && !bean.getPol().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pol in(" + bean.getPol() + ")";
		}
		if (bean.getPod() != null && !bean.getPod().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pod in(" + bean.getPod() + ")";
		}
		
		String compCode = userDetails.getCompanyCode();
		String compaCode = "compCode";
		sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
				+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses() VW ";
		sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
		if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
			identity = " where ";
			sql += identity + " AH='" + bean.getAccountCode() + "'";
		}
		
		System.out.println(sql);
		return sql;
	}
	
	
	public static final String GET_MAIN_REPORT_EXPORT(OperatingExpensesBean bean,String allVoyageId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String sql = "";
		String groupBy = "";
		String whereCond = "";
		String identity = "";String identity1 = "";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			groupBy = " ,vessel_id ";
			whereCond += " where  vessel_id IN ('" + bean.getVesselCode() + "') ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			groupBy = " ,voyage_no ";
			whereCond += " where voyage_no IN (" + bean.getVoyageId() + ") ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			groupBy = " ,SECTOR_ID";
			whereCond += " where SECTOR_ID IN ('" + bean.getServiceCode() + "' )";
		} 
		
		 if (bean.getThirdpartyvoyageId()  != null && !bean.getThirdpartyvoyageId() .isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy = " ,voyage_no";
			whereCond +=identity1+ " voyage_no IN (" + bean.getThirdpartyvoyageId() + ")";
		} 
		
		
		if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" VOUCHER_DT::date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy') ";
		}
		if (bean.getCompanyCode() != null && !bean.getCompanyCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+" COMPANY_ID='" + bean.getCompanyCode() + "' ";
		}else if(!userDetails.getUserId().equals("M001")){
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,COMPANY_ID ";
			whereCond += identity1+ "COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' ) ";
		}
	
		if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			groupBy+= " ,sg ";
			whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
		}
		if (bean.getPol()!= null && !bean.getPol().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pol in(" + bean.getPol() + ")";
		}
		if (bean.getPod() != null && !bean.getPod().isEmpty()) {
			identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
			whereCond += identity1+" pod in(" + bean.getPod() + ")";
		}
		
		String compCode = userDetails.getCompanyCode();
		String compaCode = "compCode";
		sql = "select AH accountNo,voyage_no as voyageId, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
				+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses() VW ";
		sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
		if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
			identity = " where ";
			sql += identity + " AH='" + bean.getAccountCode() + "'";
		}
		
		System.out.println(sql);
		return sql;
	}
}
