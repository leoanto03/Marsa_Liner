package com.feedertech.mis.unfinisedvoyage;

import org.springframework.security.core.context.SecurityContextHolder;

import com.feedertech.finance.reports.analytical.operatingExpenses.OperatingExpensesBean;
import com.feedertech.master.user.UserDetail;

public class UnfinishedvoyageQueryUtil {
	
	//public static String revenuequery="	select ?::date-sailing_dt::date+1 as noofdays,* from vw_get_unfinished_voyages_rev_and_cost(?)";
	
	
	public static String revenuequery="select * from vw_get_unfinished_voyages_rev(?)";
	
	public static String revenuevoyage="select  string_agg(distinct voyage_id,',') as voyage from vw_get_unfinished_voyages_rev(?)";
	
	public static String revenuevoyagecomp="select  string_agg(distinct voyage_id,',') as voyage from vw_get_unfinished_voyages_cost_comp(?)";
	
	public static String revenuecost ="select * from vw_get_unfinished_voyages_cost(?)";
	
	public static String revenuecostvoyageget ="select distinct voyage_id from vw_get_unfinished_voyages_cost(?)";

	public static String costvoyage ="select string_agg(distinct voyage_id,',') as voyage from vw_get_unfinished_voyages_cost_uf_exp(?)";
	
	public static String revenuecostsheet2="select * from vw_get_unfinished_voyages_second_cost(?)";
	
	public static String revenuecostsheet3="select * from vw_get_unfinished_voyages_second_cost_invoice(?)";
	
	public static String revenuecostsheet3sum="select * from vw_get_unfinished_voyages_second_cost_invoice_sum(?) v left join voyage vm on vm.voyage_id=v.voyage where vm.company_wise=?";

	
	public static String revenuecostsheetchire="select * from vw_get_unfinished_voyages_cost_charter(?) v left join voyage vm on vm.voyage_id=v.voyage_id where vm.company_wise=?";
	
	//public static String revenuecostsheetvlsfo="select * from vw_get_unfinished_voyages_cost_vlsfo(?)";
	
	public static String revenuecostsheetvlsfo="select * from vw_get_unfinished_voyages_cost(?, 'BT012') v left join voyage vm on vm.voyage_id=v.voyageno where vm.company_wise=? order by voyageno";


	public static String saverevenuecostsheetvlsfo="select vessel_code as vesselCode,voyageno as voyage_id,robconsusd,sector as sector,closingrobq,closingrobusd,purchaseqty,purchaseusd,robconsquan,closingbukq,closingbukusd,qty1,qty2,qty3,qty4,usd1,usd2,usd3,usd4,vesseloptr from vw_get_unfinished_voyages_cost(?, 'BT012') v left join voyage vm on vm.voyage_id=v.voyageno where vm.company_wise=? order by voyageno";

	public static String savedrevenuecostsheetvlsfo="select vesselCode,voyage_id,robconsusd,sector as sector from robvoyagecostbunker_store where closedate=? and company=? and bunker_type='BT012'";

	//public static String revenuecostsheetlsmgo="select * from vw_get_unfinished_voyages_cost_lsmgo(?)";
	
	public static String revenuecostsheetlsmgo="select * from vw_get_unfinished_voyages_cost(?,'BT010') v left join voyage vm on vm.voyage_id=v.voyageno where vm.company_wise=? order by voyageno";

	public static String saverevenuecostsheetlsmgo="select vessel_code as vesselCode,voyageno as voyage_id,robconsusd,sector as sector,closingrobq,closingrobusd,purchaseqty,purchaseusd,robconsquan,closingbukq,closingbukusd,qty1,qty2,qty3,qty4,usd1,usd2,usd3,usd4,vesseloptr from vw_get_unfinished_voyages_cost(?, 'BT010') v left join voyage vm on vm.voyage_id=v.voyageno where vm.company_wise=? order by voyageno";

	public static String savedrevenuecostsheetlsmgo="select vesselCode,voyage_id,robconsusd,sector as sector from robvoyagecostbunker_store where closedate=? and company=? and bunker_type='BT010'";

	//public static String revenuecostsheetmgo="select * from vw_get_unfinished_voyages_cost_mgo(?)";
	
	public static String revenuecostsheetmgo="select * from vw_get_unfinished_voyages_cost(?,'BT002' ) v left join voyage vm on vm.voyage_id=v.voyageno where vm.company_wise=? order by voyageno";

	public static String saverevenuecostsheetmgo="select vessel_code as vesselCode,voyageno as voyage_id,robconsusd,sector as sector,closingrobq,closingrobusd,purchaseqty,purchaseusd,robconsquan,closingbukq,closingbukusd,qty1,qty2,qty3,qty4,usd1,usd2,usd3,usd4,vesseloptr from vw_get_unfinished_voyages_cost(?, 'BT002') v left join voyage vm on vm.voyage_id=v.voyageno where vm.company_wise=? order by voyageno";

	public static String savedrevenuecostsheetmgo="select vesselCode,voyage_id,robconsusd,sector as sector from robvoyagecostbunker_store where closedate=? and company=? and bunker_type='BT002'";

	//public static String revenuecostsheetlsfo="select * from vw_get_unfinished_voyages_cost_lsfo(?)";
	
	public static String revenuecostsheetlsfo="select * from vw_get_unfinished_voyages_cost(?,'BT001' ) v left join voyage vm on vm.voyage_id=v.voyageno where vm.company_wise=? order by voyageno";

	public static String saverevenuecostsheetlsfo="select vessel_code as vesselCode,voyageno as voyage_id,robconsusd,sector as sector,closingrobq,closingrobusd,purchaseqty,purchaseusd,robconsquan,closingbukq,closingbukusd,qty1,qty2,qty3,qty4,usd1,usd2,usd3,usd4,vesseloptr from vw_get_unfinished_voyages_cost(?, 'BT001') v left join voyage vm on vm.voyage_id=v.voyageno where vm.company_wise=? order by voyageno";

	public static String savedrevenuecostsheetlsfo="select vesselCode,voyage_id,robconsusd,sector as sector from robvoyagecostbunker_store where closedate=? and company=? and bunker_type='BT001'";

	public static String revenuecostsheetinsu="select * from vw_get_unfinished_voyages_cost_insurance(?) v left join voyage vm on vm.voyage_id=v.voyage_id where vm.company_wise=?";

	public static String revenuecostsheetrob=" select * from vw_get_unfinished_voyages_cost_rob(?,?) v left join voyage vm on vm.voyage_id=v.voyage_id where vm.company_wise=?";
	
	public static String stroerevenuecostsheetrob="select vessel_id as vesselCode,voyage_id,sector as sector,charter_cost,insurance_cost,port_cost,agency_cost,slotcost,sharejv,bunker_cy,activityname,commencedate,completiondate,total_cost,vesseloptr from vw_get_unfinished_voyages_cost_rob(?,?) where company=?";

	public static String savedrevenuecostsheetrob="select vessel_id as vesselCode,voyage_id,sector as sector,charter_cost,insurance_cost,port_cost,agency_cost,slotcost,sharejv,bunker_cy,activityname,commencedate,completiondate,total_cost from robvoyagecostdata_store where closedate=? and company=?";

	public static String viewrevenuecostsheetrob=" select * from vw_get_unfinished_voyages_cost_rob(?,?) where company=?";
	
	public static String savedviewrevenuecostsheetrob=" select * from robvoyagecostdata_store where closedate=? and company=?";
	
	public static String revenuecostsheetswap="select * from vw_get_unfinished_voyages_cost_swap(?) v left join voyage vm on vm.voyage_id=v.voyage_id where vm.company_wise=?";

	public static String revenuecostsheetdf=""
			+ "select v.voyage_id,v.vesseloptr,v.sector,v.shortname,v.invoicedt,v.dfamount,v.commencedate,v.completiondate,v.cmdays,v.totaldays,v.cmrevenue,v.cmrevenueaccrual,v.invoice_no from vw_get_unfinished_voyages_cost_dfrob(?) v left join voyage vm on vm.voyage_id=v.voyage_id where vm.company_wise=? group by vm.company_wise,v.voyage_id,v.vesseloptr,v.sector,v.shortname,v.invoicedt,v.dfamount,v.commencedate,v.completiondate,v.cmdays,v.totaldays,v.cmrevenue,v.cmrevenueaccrual,vm.sector_id,v.invoice_no order by v.voyage_id";

	public static String revenuecostsheetslot="select * from vw_get_unfinished_voyages_cost_slotrob(?) v left join voyage vm on vm.voyage_id=v.voyage_id where vm.company_wise=?";

	public static String revenuecostunoisheet3="select * from vw_get_unfinished_voyages_cost_comp(?)";
	
	public static String revenuecostunoisheet9 ="select v.voyage_id,vesseloptr,sector,pol,pol_arrival_dt,pod_arrival_dt,port_cost,agency_cost from vw_get_unfinished_voyages_poandagecost(?) v left join voyage vm on vm.voyage_id=v.voyage_id where vm.company_wise=?";

	public static String INSERT_JV_DETAILS = "insert into journalvoucher_dtl " + "(JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_credit," + "JOURNAL_NARRATION,SUB_GROUP_CODE,journal_debitusd,journal_creditusd,"
			+ "sl_no,COMPANY,journal_vessel,journal_voyage,journal_sector) " + "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String INSERT_JV_DETAILS_COST = "insert into journalvoucher_dtl " + "(JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_credit," + "JOURNAL_NARRATION,SUB_GROUP_CODE,journal_debitusd,journal_creditusd,"
			+ "sl_no,COMPANY,journal_vessel,journal_voyage,journal_sector) " + "values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String INSERT_JV_DETAILS_TOT = "insert into journalvoucher_dtl " + "(JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_credit," + "JOURNAL_NARRATION,SUB_GROUP_CODE,journal_debitusd,journal_creditusd,"
			+ "sl_no,COMPANY) " + "values(?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String INSERT_JV_DETAILS_TOT_COST = "insert into journalvoucher_dtl " + "(JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,"
			+ "JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT,JOURNAL_credit," + "JOURNAL_NARRATION,SUB_GROUP_CODE,journal_debitusd,journal_creditusd,"
			+ "sl_no,COMPANY) " + "values(?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String  INSERT_ROB_Enteries="insert into robrevenueamounts (jvnumber,company,cmrvenuebilled,cmrvenueaccural,dfcmrvenuebilled,dfcmrvenueaccural,vessel,voyage,sector,closedate)values(?,?,?,?,?,?,?,?,?,?)";
	
	public static String  INSERT_ROBCOS_Enteries="insert into robcosamounts (jvnumber,company,charter_cost,port_cost,agency_cost,insurence,sharejv,slocost,vessel,voyage,sector,closedate,bunker)values(?,?,?,?,?,?,?,?,?,?,?,?,?)";

	public static String INSERT_saveufrev_Enteries="insert into ufjvrevamount(jvnumber,closedate,company)values(?,?,?)";
	public static String INSERT_saveufcos_Enteries="insert into ufjvcosamount(jvnumber,closedate,company)values(?,?,?)";
	public static String INSERT_savecomin_Enteries="insert into comjvrevamount(jvnumber,closedate,company)values(?,?,?)";
	public static String INSERT_savecomex_Enteries="insert into comjvcosamount(jvnumber,closedate,company)values(?,?,?)";
	
	public static String revenuecostsheet4="select voyage_id from vw_get_unfinished_voyages_and_schedule_at(?) group by voyage_id";
	public static String compcost="select * from vw_get_unfinished_voyages_cost_comp(?)";
	public static String revenuecostsheet5="select vesselname,voyage,sectorname,polid,podid,fpod,loadingno,blno as blNo,invoiceno,invoicedt,gino,phcno,debitno,creditnoteno,quotationno,mlo,slotac,subslotname,stackcode,shipment,sailing_dt,sailing_dt1,"
			  +"m20,m40,m45,d20,d45,r20,r40,oog20 as OOG201,oog40 as OOG401,ri20,ri40,flexi20,flexi40,imco20,imco40,twenty,forty,totalteus,weight,wono,special,mh40,dh40,rh40,d120,d140,mi20,mi40,oogslotac,oceanfreight,invoiceamt,giamt,phcamt,debitamt,creditnoteamt,"
			  +"thcrev,cmbcost,jeacost,freightinvoi,firstleg,secleg,tsflag,originalpol,originalpod,exvoyage,tinvoiceno,billingterms,remarks,unbilledQuotatioNo,unbilledinvoiceamount,dischargedate,mloCategory,first_leg,second_leg,third_leg,fourth_leg,final_leg,pol_eta";
	
	public static String revenuecostsheet6="select vesselname,voyage,sectorname,polid,podid,fpod,loadingno,blno as blNo,invoiceno,invoicedt,gino,phcno,debitno,creditnoteno,quotationno,mlocode as mlo,slotac,subslotname,stackcode,shipment,sailing_dt,sailing_dt1,"
			  +"m20,m40,m45,d20,d45,r20,r40,oog20 as OOG201,oog40 as OOG401,ri20,ri40,flexi20,flexi40,imco20,imco40,twenty,forty,totalteus,weight,wono,special,mh40,dh40,rh40,d120,d140,mi20,mi40,oogslotac,oceanfreight,invoiceamt,giamt,phcamt,debitamt,creditnoteamt,"
			  +"thcrev,cmbcost,jeacost,freightinvoi,firstleg,secleg,tsflag,originalpol,originalpod,exvoyage,tinvoiceno,billingterms,remarks,unbilledQuotatioNo,unbilledinvoiceamount,dischargedate,mloCategory,first_leg,second_leg,third_leg,fourth_leg,final_leg,pol_eta,totalrevenue,totalrevenuethird,unandbilledfour,cmdays,totaldays,coalesce(cmrevenuebilled,0) cmrevenuebilled,coalesce(cmrevenueaccrual,0) cmrevenueaccrual,castatus";
	
	public static String revenuecostsheet7="select voyage as voyage_id,sum(cmrevenuebilled) as cmrevenuebilled,sum(cmrevenueaccrual) as cmrevenueaccrual";
	public static String compvoyage=""
			+ "with vye as( select distinct voyage_no   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where (year in (?))) and month in(select distinct max(month) from pl_completed_voyages where (month in(?))) "
			+ "			union "
			+ "			select  distinct gl.sector_code AS sector_id from general_ledger gl inner join profit_loss_vsl_servise_gfs_group_names plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=(?) and extract(month from gl.ledger_dt)=(?) AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in (?) and TO_CHAR(avt.completion_date::timestamp, 'MM') <  (?) order by voyage_no ) group by gl.sector_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  voyage_no) "
			+ "			select string_agg(voyage_no,',') as voyage_no from vye order by voyage_no";
	
	public static String revenuecostsheetviewsum="select voyage as voyage_id,vm.sector_id,sum(cmrevenuebilled) as cmrevenuebilled,sum(cmrevenueaccrual) as cmrevenueaccrual,sum(dfcmrevenuebilled) as dfcmrevenuebilled,sum(dfcmrevenueaccrual) as dfcmrevenueaccrual ";
	
	public static String revenuecostsheetviewsum1="select vm.vessel_id as vesselCode,voyage as voyage_id,vm.sector_id as sector,sum(cmrevenuebilled) as cmrevenuebilled,sum(cmrevenueaccrual) as cmrevenueaccrual ";

	public static String revenuecostsheetviewcos1="select vessel_id as vesselCode,voyage_id,sector as sector,charter_cost,insurance_cost,port_cost,agency_cost,slotcost,sharejv,bunker_cy from vw_get_unfinished_voyages_cost_rob(?,?) where company=?";


	
	public static String revenuecostsheetviewcosvlsfo="select vessel_code as vesselCode,voyageno as voyage_id,robconsusd,sector as sector from vw_get_unfinished_voyages_cost(?,'BT012') where company=?";
	
	public static String revenuecostsheetviewcoslsmgo="select vessel_code as vesselCode,voyageno as voyage_id,robconsusd,sector as sector from vw_get_unfinished_voyages_cost(?,'BT010') where company=?";

	public static String revenuecostsheetviewcosmgo="select vessel_code as vesselCode,voyageno as voyage_id,robconsusd,sector as sector from vw_get_unfinished_voyages_cost(?,'BT002') where company=?";

	public static String revenuecostsheetviewcoslsfo="select vessel_code as vesselCode,voyageno as voyage_id,robconsusd,sector as sector from vw_get_unfinished_voyages_cost(?,'BT001') where company=?";


	
	
	public static final String GET_MAIN_REPORT(OperatingExpensesBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String sql = "";
		String groupBy = "";
		String whereCond = "";
		String identity = "";String identity1 = "";
	 if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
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
		sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
				+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses('" + bean.getVoyageId() + "') VW ";
		sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
		if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
			identity = " where ";
			sql += identity + " AH='" + bean.getAccountCode() + "'";
		}
		
		sql += " order by sg,accountno";
		System.out.println(sql);
		return sql;
	}
	
	
	public static final String GET_SUB_REPORT(UnfinishedvoyageBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String accountCode = "";
		String date=bean.getMonth()+"/"+bean.getYear();
		String tilldate=bean.getTillDate();	

		if (bean.getAccountNo().indexOf(",") == -1) {
			accountCode = "'" + bean.getAccountNo() + "'";
		} else {
			accountCode = bean.getAccountNo();
		}
		
		String sql = "select AH accountNo,a.acct_head_name as accountName, to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName,COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit,vessel_id vesselCode,voyage_no voyageId,pol as polport,pod as podport,podSeq,polSeq,case when null_or_empty(polSeq)  then pol else  polSeq || '-' || pol end as pol,case  when null_or_empty(podSeq)  then pod else  podSeq || '-' || pod end as pod from vw_operation_expenses('" + bean.getVoyageId() + "') IE "
				+ "left outer join  Account_head_master A on AH = ACCT_HEAD_CODE " + "where AH in (" + accountCode + ") and voucher_dt between to_date('"+bean.getCloseDate()+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy')";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			sql += " and  vessel_id IN ('" + bean.getVesselCode() + "') ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			sql += " and voyage_no IN ('" + bean.getVoyageId() + "') ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			sql += " and SECTOR_ID IN ('" + bean.getServiceCode() + "') ";
		}
		
		 
		else if(!userDetails.getUserId().equals("M001")){
		//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
			sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
		}
		sql += "order by AH, voucher_no";
		System.out.println("GET_SUB_REPORT--"+sql);
		return sql;
	}
	
	public static final String GET_SUB_REPORT_UF(UnfinishedvoyageBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String accountCode = "";
		String date=bean.getMonth()+"/"+bean.getYear();
		String tilldate=bean.getTillDate();	

		if (bean.getAccountNo().indexOf(",") == -1) {
			accountCode = "'" + bean.getAccountNo() + "'";
		} else {
			accountCode = bean.getAccountNo();
		}
		
		String sql = "select AH accountNo,a.acct_head_name as accountName, to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName,COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit,vessel_id vesselCode,voyage_no voyageId,pol as polport,pod as podport,podSeq,polSeq,case when null_or_empty(polSeq)  then pol else  polSeq || '-' || pol end as pol,case  when null_or_empty(podSeq)  then pod else  podSeq || '-' || pod end as pod from vw_operation_expenses('" + bean.getVoyageId() + "') IE "
				+ "left outer join  Account_head_master A on AH = ACCT_HEAD_CODE " + "where AH in (" + accountCode + ") and voucher_dt::date <=to_date('"+bean.getCloseDate()+"','dd/mm/yyyy')";
		if (bean.getVesselCode() != null && !bean.getVesselCode().isEmpty()) {
			sql += " and  vessel_id IN ('" + bean.getVesselCode() + "') ";
		} else if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
			sql += " and voyage_no IN ('" + bean.getVoyageId() + "') ";
		} else if (bean.getServiceCode() != null && !bean.getServiceCode().isEmpty()) {
			sql += " and SECTOR_ID IN ('" + bean.getServiceCode() + "') ";
		}
		
		 
		else if(!userDetails.getUserId().equals("M001")){
		//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
			sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
		}
		sql += "order by AH, voucher_no";
		System.out.println("GET_SUB_REPORT--"+sql);
		return sql;
	}
	public static String ADD_Robcostdatarevenue_DTL="insert into robvoyagerevenuedata_store(voyage_id,cmrevenuebilled,cmrevenueaccrual,dfcmrevenuebilled,dfcmrevenueaccrual,closedate,company,created_by,flag,created_dt)values(?,?,?,?,?,?,?,?,?,now())";
    public static String saverevenuesheet="select voyage_id,cmrevenuebilled,cmrevenueaccrual,dfcmrevenuebilled,dfcmrevenueaccrual from robvoyagerevenuedata_store where closedate=? and company=?";
	public static String ADD_Robcostdata_DTL="insert into robvoyagecostdata_store(vessel_id,voyage_id,sector,charter_cost,insurance_cost,port_cost,agency_cost,slotcost,sharejv,bunker_cy,created_by,flag,created_date,closedate,company,activityname,commencedate,completiondate,total_cost,vesseloptr)values(?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?)";
	public static String ADD_Robcostdatabunker_DTL="insert into robvoyagecostbunker_store(vesselcode,voyage_id,sector,robconsusd,created_by,created_date,flag,closedate,company,bunker_type,closingrobq,closingrobusd,purchaseqty,purchaseusd,robconsquan,closingbukq,closingbukusd,qty1,qty2,qty3,qty4,usd1,usd2,usd3,usd4,vesseloptr)values(?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	public static String deletesavedrobrevenue="delete from robvoyagerevenuedata_store where closedate=? and company=?";
	public static String deletesavedrobcost="delete from robvoyagecostdata_store where closedate=? and company=?";
	public static String deletesavedbunkercost="delete from robvoyagecostbunker_store where closedate=? and company=?";
	public static String INSERT_FILES="insert into robvoyagefilestore(number,filename,filepath,created_dt,flag,closedate,compaany)values(?,?,?,now(),true,?,?)";
	public static String Delete_FILES="delete from robvoyagefilestore";
	public static String getFileList="select filename from robvoyagefilestore";
	public static String getFlag="select flag from robvoyagefilestore where filename like ";

	
	/*public static String revenuequery="select voyage_id,pol,pod,sailing_dt,pod_eta,duration_in_days,cy_duration_in_days,sum(rev) as sumrev,sum(cy_rev) as sumcyrev,sum(cy_unbilled) as sumcyunbill,sum(ny_rev) as sumnyrev,sum(ny_unbilled) as nyunbill,voyage_completion_dt from vw_get_unfinished_voyages_rev(?) group by voyage_id,pol,pod,sailing_dt,pod_eta,duration_in_days,cy_duration_in_days,voyage_completion_dt order by voyage_id,sailing_dt";

	public static String revenuecost =""
			+ "select voyage_id,pol,pod,pol_arrival_dt,pod_arrival_dt,transit_and_port_stay,duration_ny,pol_rob,pod_rob,foil_consumption,perday_consumption,bunker_cy,bunker_ny, "
			+ "			port_cost,agency_cost,other_cost,insurance_cost,charter_cost,total_cost_cy,total_cost_ny "
			+ "			from vw_get_unfinished_voyages_cost(?) group by voyage_id,pol,pod,pol_arrival_dt,pod_arrival_dt,transit_and_port_stay,duration_ny,pol_rob,pod_rob,foil_consumption,perday_consumption,bunker_cy,bunker_ny, "
			+ "			port_cost,agency_cost,other_cost,insurance_cost,charter_cost,total_cost_cy,total_cost_ny order by voyage_id,pol_arrival_dt::date";*/
	//public static String revenuequery="select * from vw_get_unfinished_voyages_rev_and_cost(?)";

}
