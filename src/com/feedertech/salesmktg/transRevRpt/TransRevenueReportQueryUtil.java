package com.feedertech.salesmktg.transRevRpt;

public class TransRevenueReportQueryUtil {

	public static String GET_REPORT_DATA = /*
											 * "select sur_name surcode,quotation quotation ,Loading loadingNo,pol,pod,qty,rate,amount,voyage , "
											 * +
											 * " local_amount localamount,ts_status tsleg,to_char(sailing_date,'dd/mm/yyyy') sailingdate,Ex_voyage exvoyage,"
											 * +
											 * " invoice_amount invoiceamount,invoice_total_amount invoicelocalamount,get_company(mlo) customer from "
											 * +
											 * " TRANSHIPMENT_REVENUE_TBL inner join SURCHARGE_MASTER on SURCHARGE_CODE= sur_code where quotation is not null "
											 * ;
											 */

	/*
	 * "  SELECT REVENUE_ID,INVOICE_NO invoice,ROTATION rotation,SUR_NAME surcode,QUOTATION ,LOADING loadingNo,VOYAGE,POL,POD,QTY,RATE,AMOUNT,"
	 * +
	 * "TS_STATUS tsleg,TS_DATE,EX_VOYAGE exvoyage,MLO customer,to_char(sailing_date,'dd/mm/yyyy') sailingdate,INVOICE_AMOUNT invoiceamount,INVOICE_LOCAL_AMOUNT invoicelocalamount FROM TRANSHIPMENT_REVENUE_TBL WHERE quotation is not null "
	 * ;
	 */

	" select INVOICE_NO invoice, QUOTATION_NO quotation, TOTAL invoiceamount, AMTTOTAL invoicelocalamount, LOADING_ID loadingNo, FLAG tsleg, VOYAGE_ID voyage, "
			+ " to_char(SAILING_DT,'dd/mm/yyyy') sailingdate, POL, POD,"
			+ " EX_VOYAGE exvoyage, TRANSHIPMENT_DTL_ID, ROTATION rotation,  M20 , M40, M45, D20, D40, D45, R20, R40, DI20, DI40, MI20, MI40, OOG20, OOG40,"
			+ " RI20, RI40, REMARKS, OOG_SLOT_LOSS, FLEXI_20, FLEXI_40, IMCO_20, IMCO_40, THCTSD20QTY THCTSD20QTY, THCTSD40QTY  THCTSD40QTY, "
			+ " THCTSD45QTY THCTSD45QTY, THCTSM20QTY THCTSM20QTY, THCTSM40QTY THCTSM40QTY, "
			+ " THCTSM45QTY THCTSM45QTY,  D20QTY, D40QTY, D45QTY, M20QTY, M40QTY, "
			+ " M45QTY, VD20QTY, VD40QTY, VD45QTY, R20QTY, R40QTY, RI20QTY, RI40QTY, OOG20QTY, OOG40QTY, IMCOD20QTY, IMCOD40QTY, IMCO51D20QTY,TSM20QTY,TSM45QTY,"
			+ " TSD45QTY,TSM40QTY,TSD20QTY,TSD40QTY, phcd40qty,  phcd45qty,  phcm20qty, phcm40qty,  phcm45qty, thcrev, "
			+ " IMCO51D40QTY, TOTAL_EMPTY_20, TOTAL_EMPTY_40, TOTAL_LADEN_20, TOTAL_LADEN_40, TOTAL_TEUS, REV, CUST customer"
			+ " FROM VW_TRANS_REVENUE_TRANS_EXL  WHERE QUOTATION_NO is not null";

	public static String GET_REPORT_DATA_EXCEL = "SELECT * FROM VW_TRANS_REVENUE_TRANS_EXL WHERE voyage_id is not null ";

	public static String GET_TRANS_REV_POST = "  select JOURNALVOUCHER_DTL.JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,acct_head_name JOURNAL_ACCOUNT_HEAD_NAME,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE, "
			+ " JOURNAL_DEBIT,JOURNAL_CREDIT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, sub_group_acct_name,"
			+ " JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,JOURNALVOUCHER_DTL.JOURNAL_NARRATION from "
			+ " JOURNALVOUCHER_DTL,JOURNALVOUCHER_HDR,account_head_master,sub_group_acct_master  where "
			+ "account_head_master.acct_head_code =JOURNAL_ACCOUNT_HEAD and "
			+ "sub_group_acct_master.sub_group_acct_code=SUB_GROUP_CODE and  JOURNALVOUCHER_DTL.JOURNAL_NO=JOURNALVOUCHER_HDR.JOURNAL_NO  and JOURNALVOUCHER_DTL.JOURNAL_NO like '%JVT%' ";

	
	public static String GET_TRANS_REV_THC_POST = "  select JOURNALVOUCHER_DTL.JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,acct_head_name JOURNAL_ACCOUNT_HEAD_NAME,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE, "
			+ "  round(JOURNAL_DEBIT,2)  JOURNAL_DEBIT, round(JOURNAL_CREDIT,2)  JOURNAL_CREDIT,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, sub_group_acct_name,"
			+ "  round(JOURNAL_DEBITUSD,2)  JOURNAL_DEBITUSD,  round(JOURNAL_CREDITUSD,2) JOURNAL_CREDITUSD,SL_NO,JOURNALVOUCHER_DTL.JOURNAL_NARRATION from "
			+ " JOURNALVOUCHER_DTL,JOURNALVOUCHER_HDR,account_head_master,sub_group_acct_master  where "
			+ "account_head_master.acct_head_code =JOURNAL_ACCOUNT_HEAD and "
			+ "sub_group_acct_master.sub_group_acct_code=SUB_GROUP_CODE and  JOURNALVOUCHER_DTL.JOURNAL_NO=JOURNALVOUCHER_HDR.JOURNAL_NO  and JOURNALVOUCHER_DTL.JOURNAL_NO like '%JVTS%' ";
	
	public static String GET_THC_VOYAGES="select distinct JOURNAL_VOYAGE voyage_id from JOURNALVOUCHER_DTL where JOURNALVOUCHER_DTL.JOURNAL_NO like '%JVTS%'";
	
	
	public static String GET_TRANS_REV_THC_ROW_POST =  " select '' as JOURNAL_NO,account_head JOURNAL_ACCOUNT_HEAD,acct_head_name JOURNAL_ACCOUNT_HEAD_NAME, "+
	 "  currency JOURNAL_CURRENCY,exchange_rate JOURNAL_EXCHANGE_RATE, "+
	    "   round((cast(DEBIT as double precision)*EXCHANGE_RATE)::numeric,2)  JOURNAL_DEBIT,round((cast(CREDIT as double precision)*EXCHANGE_RATE)::numeric,2) JOURNAL_CREDIT,"+
			  "  voyage_id JOURNAL_VOYAGE,vessel_id JOURNAL_VESSEL,sector_id JOURNAL_SECTOR,sub_group_code SUB_GROUP_CODE, "+
			 "  sub_group_acct_name,"+
			 "  round(debit,2) JOURNAL_DEBITUSD,round(credit,2) JOURNAL_CREDITUSD,1 sl_no,'System THC POSTING '||'-'|| voyage_id as "+
			 "  JOURNAL_NARRATION from "+
			 "  jv_ts_port_cost  JOURNALVOUCHER_DTL,account_head_master,sub_group_acct_master  where "+
			 "  account_head_master.acct_head_code =account_head and "+
			 " sub_group_acct_master.sub_group_acct_code=sub_group_code and voyage_id=?";
	
	public static String GET_TRANS_COST_REPORT = "SELECT distinct * FROM trans_revenue_cost where voyage_id is not null ";
	

	/*public static String GET_INVOICE_APPROVAL_NEW="select    round(sum(load_laden_20+load_laden_40),2) loadladenaed, "
	+ "			round((sum(load_laden_20+load_laden_40)/3.67),2) loadladenusd, "
	 +" round(sum(tbl_load_laden_20+tbl_load_laden_40),2) tblloadladenaed, "
				+ "			round((sum(tbl_load_laden_20+tbl_load_laden_40)/3.67),2) tblloadladenusd, "
	+ "			round(sum(load_laden_20),2) loadladen20, "
	+ "			round(sum(load_laden_40),2) loadladen40, "
	+ "			round(sum(load_empty_20+load_empty_40),2) loademptyaed, "
	+ "			round((sum(load_empty_20+load_empty_40)/3.67),2) loademptyusd, "
	+ "			round(sum(tbl_load_empty_20+tbl_load_empty_40),2) tblloademptyaed, "
	+ "			round((sum(tbl_load_empty_20+tbl_load_empty_40)/3.67),2) tblloademptyusd, "
	+ "			round(sum(load_empty_20),2) loadempty20, "
	+ "			round(sum(load_empty_40),2) loadempty40, "
	+ "			round(sum(discharge_laden_20),2) dischargeladen20, "
	+ "			round(sum(discharge_laden_40),2) dischargeladen40, "
	+ "			round(sum(discharge_laden_20+discharge_laden_40),2) dischargeladenaed, "
	+ "			round((sum(discharge_laden_20+discharge_laden_40)/3.674),2) dischargeladenusd, "
	+ "			round(sum(tbl_discharge_laden_20+tbl_discharge_laden_40),2) tbldischargeladenaed, "
	+ "			round((sum(tbl_discharge_laden_20+tbl_discharge_laden_40)/3.674),2) tbldischargeladenusd, "
	+ "			round(sum(discharge_empty_20),2) dischargeempty20, "
	+ "			round(sum(discharge_empty_40),2) dischargeempty40, "
	+ "			round(sum(discharge_empty_20+discharge_empty_40),2) dischargeemptyaed, "
	+ "			round((sum(discharge_empty_20+discharge_empty_40)/3.674),2) dischargeemptyusd , "
	+ "			round(sum(tbl_discharge_empty_20+tbl_discharge_empty_40),2) tbldischargeemptyaed, "
	+ "			round((sum(tbl_discharge_empty_20+tbl_discharge_empty_40)/3.674),2) tbldischargeemptyusd , "
	+ "			array_to_string(array_agg(distinct loading_id), ''',''') loading_id , "
	+ "			  sum(load_empty_20cont) load_empty_20cont, sum(load_empty_40cont) load_empty_40cont,sum(load_laden_20cont) load_laden_20cont, "
	+ "			 sum(load_laden_40cont) load_laden_40cont, "
	+ "					 sum(dis_empty_20cont) dis_empty_20cont,  sum(dis_empty_40cont) dis_empty_40cont,  sum(dis_laden_20cont) dis_laden_20cont, "
	+ "					 sum(dis_laden_40cont) dis_laden_40cont "
	+ "					      "
	+ " 		  from fn_invoice_approval_test (?,?) "
	+ " where   voyage_id is not null  ";*/
	
	public static String GET_INVOICE_APPROVAL_NEW= "select round(sum(load_oog_20+load_oog_40),2) loadoogaed, "
			+ "round((sum(load_oog_20+load_oog_40)/3.67),2) loadoogusd, "
			+ "round(sum(tbl_load_oog_20+tbl_load_oog_40),2) tblloadoogaed, "
			+ "round((sum(tbl_load_oog_20+tbl_load_oog_40)/3.67),2) tblloadoogusd, "
			+ "round(sum(load_oog_20),2) loadoog20, "
			+ "round(sum(load_oog_40),2) loadoog40, "
			+ "round(sum(discharge_oog_20),2) dischargeoog20, "
			+ "round(sum(discharge_oog_40),2) dischargeoog40, "
			+ "round(sum(discharge_oog_20+discharge_oog_40),2) dischargeoogaed, "
			+ "round((sum(discharge_oog_20+discharge_oog_40)/3.674),2) dischargeoogusd, "
			+ "round(sum(tbl_discharge_oog_20+tbl_discharge_oog_40),2) tbldischargeoogaed, "
			+ "round((sum(tbl_discharge_oog_20+tbl_discharge_oog_40)/3.674),2) tbldischargeoogusd, "
			+ " "
			+ "round(sum(load_imco_20+load_imco_40),2) loadimcoaed, "
			+ "round((sum(load_imco_20+load_imco_40)/3.67),2) loadimcousd, "
			+ "round(sum(tbl_load_imco_20+tbl_load_imco_40),2) tblloadimcoaed, "
			+ "round((sum(tbl_load_imco_20+tbl_load_imco_40)/3.67),2) tblloadimcousd, "
			+ "round(sum(load_imco_20),2) loadimco20, "
			+ "round(sum(load_imco_40),2) loadimco40, "
			+ "round(sum(discharge_imco_20),2) dischargeimco20, "
			+ "round(sum(discharge_imco_40),2) dischargeimco40, "
			+ "round(sum(discharge_imco_20+discharge_imco_40),2) dischargeimcoaed, "
			+ "round((sum(discharge_imco_20+discharge_imco_40)/3.674),2) dischargeimcousd, "
			+ "round(sum(tbl_discharge_imco_20+tbl_discharge_imco_40),2) tbldischargeimcoaed, "
			+ "round((sum(tbl_discharge_imco_20+tbl_discharge_imco_40)/3.674),2) tbldischargeimcousd, "
			+ " "
			+ " "
			+ " "
			+ "round(sum(load_laden_20+load_laden_40),2) loadladenaed, "
			+ "round((sum(load_laden_20+load_laden_40)/3.67),2) loadladenusd, "
			+ "round(sum(tbl_load_laden_20+tbl_load_laden_40),2) tblloadladenaed, "
			+ "round((sum(tbl_load_laden_20+tbl_load_laden_40)/3.67),2) tblloadladenusd, "
			+ "round(sum(load_laden_20),2) loadladen20, "
			+ "round(sum(load_laden_40),2) loadladen40, "
			+ "round(sum(load_empty_20+load_empty_40),2) loademptyaed, "
			+ "round((sum(load_empty_20+load_empty_40)/3.67),2) loademptyusd, "
			+ "round(sum(tbl_load_empty_20+tbl_load_empty_40),2) tblloademptyaed, "
			+ "round((sum(tbl_load_empty_20+tbl_load_empty_40)/3.67),2) tblloademptyusd, "
			+ "round(sum(load_empty_20),2) loadempty20, "
			+ "round(sum(load_empty_40),2) loadempty40, "
			+ "round(sum(discharge_laden_20),2) dischargeladen20, "
			+ "round(sum(discharge_laden_40),2) dischargeladen40, "
			+ "round(sum(discharge_laden_20+discharge_laden_40),2) dischargeladenaed, "
			+ "round((sum(discharge_laden_20+discharge_laden_40)/3.674),2) dischargeladenusd, "
			+ "round(sum(tbl_discharge_laden_20+tbl_discharge_laden_40),2) tbldischargeladenaed, "
			+ "round((sum(tbl_discharge_laden_20+tbl_discharge_laden_40)/3.674),2) tbldischargeladenusd, "
			+ "round(sum(discharge_empty_20),2) dischargeempty20, "
			+ "round(sum(discharge_empty_40),2) dischargeempty40, "
			+ "round(sum(discharge_empty_20+discharge_empty_40),2) dischargeemptyaed, "
			+ "round((sum(discharge_empty_20+discharge_empty_40)/3.674),2) dischargeemptyusd , "
			+ "round(sum(tbl_discharge_empty_20+tbl_discharge_empty_40),2) tbldischargeemptyaed, "
			+ "round((sum(tbl_discharge_empty_20+tbl_discharge_empty_40)/3.674),2) tbldischargeemptyusd , "
			+ "array_to_string(array_agg(distinct loading_id), ''',''') loading_id , "
			+ "  sum(load_empty_20cont) load_empty_20cont, sum(load_empty_40cont) load_empty_40cont,sum(load_laden_20cont) load_laden_20cont, "
			+ " sum(load_laden_40cont) load_laden_40cont, sum(load_oog_20cont) load_oog_20cont, "
			+ " sum(load_oog_40cont) load_oog_40cont, sum(load_imco_20cont) load_imco_20cont, "
			+ " sum(load_imco_40cont) load_imco_40cont, "
			+ "		 sum(dis_empty_20cont) dis_empty_20cont,  sum(dis_empty_40cont) dis_empty_40cont,  sum(dis_laden_20cont) dis_laden_20cont, "
			+ "		 sum(dis_laden_40cont) dis_laden_40cont ,  sum(dis_oog_20cont) dis_oog_20cont, "
			+ "		 sum(dis_oog_40cont) dis_oog_40cont ,  sum(dis_imco_20cont) dis_imco_20cont, "
			+ "		 sum(dis_imco_40cont) dis_imco_40cont "
			+ "		       "
			+ "from fn_invoice_approval_test(?,?) "
			+ "where   voyage_id is not null";
	
	public static String GET_INVOICE_APPROVAL_LOADING_WISE="select l.shipment shipmentterm, l.flag, null_or_empty(l.loading_id,a.loading_id) loading_id,sum(load_laden_20+load_laden_40+load_empty_20+load_empty_40+discharge_empty_20+discharge_empty_40+discharge_laden_20+discharge_laden_40-null_or_empty(thc_aed,0)) thccost from fn_invoice_approval(?,?)  a"+
			" left join loading_summary l on a.loading_id=l.book_dtl_id  "
			+ " left join (select sum(thc_usd) thc_usd,sum(thc_aed) thc_aed,loading_id  from trans_cost_load_wise where line_code=? and rotation_number=? group by loading_id)  tlw on tlw.loading_id =null_or_empty(l.loading_id,a.loading_id) where (upper(a.POT) in ('AEJEA'))";
	
	public static String GET_INVOICE_APPROVAL_TBL="select  POT potisocode, round(sum(load_laden_20+load_laden_40),2) loadladenaed, "
			+ "round((sum(load_laden_20+load_laden_40)/3.67),2) loadladenusd, "
			+ "round(sum(load_laden_20),2) loadladen20, "
			+ "round(sum(load_laden_40),2) loadladen40, "						
			+ "round(sum(load_empty_20+load_empty_40),2) loademptyaed, "
			+ "round((sum(load_empty_20+load_empty_40)/3.674),2) loademptyusd, "
			+ "round(sum(load_empty_20),2) loadempty20, "
			+ "round(sum(load_empty_40),2) loadempty40, "
			+ "round(sum(discharge_laden_20),2) dischargeladen20, "
			+ "round(sum(discharge_laden_40),2) dischargeladen40, "
			+ "round(sum(discharge_laden_20+discharge_laden_40),2) dischargeladenaed, "
			+ "round((sum(discharge_laden_20+discharge_laden_40)/3.67),2) dischargeladenusd, "
			+ "round(sum(discharge_empty_20),2) dischargeempty20, "
			+ "round(sum(discharge_empty_40),2) dischargeempty40, "						
			+ "round(sum(discharge_empty_20+discharge_empty_40),2) dischargeemptyaed, "
			+ "round((sum(discharge_empty_20+discharge_empty_40)/3.67),2) dischargeemptyusd , "
			+ "array_to_string(array_agg(distinct loading_id), ''',''') loading_id ,"
			+ "sum(coalesce(port_invoice_cost,0)) port_invoice_cost, "
			+"  sum(load_empty_20cont) load_empty_20cont, sum(load_empty_40cont) load_empty_40cont,sum(load_laden_20cont) load_laden_20cont,"+
			" sum(load_laden_40cont) load_laden_40cont, "+
					" sum(dis_empty_20cont) dis_empty_20cont,  sum(dis_empty_40cont) dis_empty_40cont,  sum(dis_laden_20cont) dis_laden_20cont,"+
					" sum(dis_laden_40cont) dis_laden_40cont,"
					+"  sum(DISCHARGE_LADEN_port_cost) DISCHARGE_LADEN_port_cost,sum(DISCHARGE_EMPTY_port_cost) DISCHARGE_EMPTY_port_cost,"
					 +"sum(LOAD_LADEN_port_cost) LOAD_LADEN_port_cost,sum(LOAD_EMPTY_port_cost) LOAD_EMPTY_port_cost,"
						+"array_to_string(array_agg(distinct discharge_laden_status), '') discharge_laden_status,"+
						" array_to_string(array_agg(distinct discharge_empty_status), '') discharge_empty_status,"+
						" array_to_string(array_agg(distinct load_laden_status), '') load_laden_status,"+
						" array_to_string(array_agg(distinct load_empty_status), '') load_empty_status,"+
						" array_to_string(array_agg(distinct discharge_laden_remarks), '') discharge_laden_remarks,"+
						" array_to_string(array_agg(distinct discharge_empty_remarks), '') discharge_empty_remarks,"+
						" array_to_string(array_agg(distinct load_laden_remarks), '') load_laden_remarks,"+
						" array_to_string(array_agg(distinct load_empty_remarks), '') load_empty_remarks,"+
						" array_to_string(array_agg(distinct discharge_laden_invoice_no), '') discharge_laden_invoice_no,"+
						" array_to_string(array_agg(distinct discharge_empty_invoice_no), '') discharge_empty_invoice_no,"+
		" array_to_string(array_agg(distinct load_laden_invoice_no), '') load_laden_invoice_no,"+
		" array_to_string(array_agg(distinct load_empty_invoice_no), '') load_empty_invoice_no,"+
		" array_to_string(array_agg(distinct loading_remarks), '') loading_remarks"+
 		 " from fn_invoice_approval(?,?) where   voyage_id is not null  ";
	
	
	public static String GET_INVOICE_APPROVAL_DATA="select  POT potisocode, round(sum(load_laden_20+load_laden_40),2) loadladenaed, "
			+ "round((sum(load_laden_20+load_laden_40)/3.67),2) loadladenusd, "
			+ "round(sum(load_laden_20),2) loadladen20, "
			+ "round(sum(load_laden_40),2) loadladen40, "						
			+ "round(sum(load_empty_20+load_empty_40),2) loademptyaed, "
			+ "round((sum(load_empty_20+load_empty_40)/3.67),2) loademptyusd, "
			+ "round(sum(load_empty_20),2) loadempty20, "
			+ "round(sum(load_empty_40),2) loadempty40, "
			+ "round(sum(discharge_laden_20),2) dischargeladen20, "
			+ "round(sum(discharge_laden_40),2) dischargeladen40, "
			+ "round(sum(discharge_laden_20+discharge_laden_40),2) dischargeladenaed, "
			+ "round((sum(discharge_laden_20+discharge_laden_40)/3.67),2) dischargeladenusd, "
			+ "round(sum(discharge_empty_20),2) dischargeempty20, "
			+ "round(sum(discharge_empty_40),2) dischargeempty40, "						
			+ "round(sum(discharge_empty_20+discharge_empty_40),2) dischargeemptyaed, "
			+ "round((sum(discharge_empty_20+discharge_empty_40)/3.67),2) dischargeemptyusd , "
			+ "array_to_string(array_agg(distinct loading_id), ''',''') loading_id ,"
			+ "sum(coalesce(port_invoice_cost,0)) port_invoice_cost, "
			+"  sum(load_empty_20cont) load_empty_20cont, sum(load_empty_40cont) load_empty_40cont,sum(load_laden_20cont) load_laden_20cont,"+
			" sum(load_laden_40cont) load_laden_40cont, "+
					" sum(dis_empty_20cont) dis_empty_20cont,  sum(dis_empty_40cont) dis_empty_40cont,  sum(dis_laden_20cont) dis_laden_20cont,"+
					" sum(dis_laden_40cont) dis_laden_40cont,"
					+"  sum(DISCHARGE_LADEN_port_cost) DISCHARGE_LADEN_port_cost,sum(DISCHARGE_EMPTY_port_cost) DISCHARGE_EMPTY_port_cost,"
					 +"sum(LOAD_LADEN_port_cost) LOAD_LADEN_port_cost,sum(LOAD_EMPTY_port_cost) LOAD_EMPTY_port_cost,"
						+"array_to_string(array_agg(distinct discharge_laden_status), '') discharge_laden_status,"+
						" array_to_string(array_agg(distinct discharge_empty_status), '') discharge_empty_status,"+
						" array_to_string(array_agg(distinct load_laden_status), '') load_laden_status,"+
						" array_to_string(array_agg(distinct load_empty_status), '') load_empty_status,"+
						" array_to_string(array_agg(distinct discharge_laden_remarks), '') discharge_laden_remarks,"+
						" array_to_string(array_agg(distinct discharge_empty_remarks), '') discharge_empty_remarks,"+
						" array_to_string(array_agg(distinct load_laden_remarks), '') load_laden_remarks,"+
						" array_to_string(array_agg(distinct load_empty_remarks), '') load_empty_remarks,"+
						" array_to_string(array_agg(distinct discharge_laden_invoice_no), '') discharge_laden_invoice_no,"+
						" array_to_string(array_agg(distinct discharge_empty_invoice_no), '') discharge_empty_invoice_no,"+
		" array_to_string(array_agg(distinct load_laden_invoice_no), '') load_laden_invoice_no,"+
		" array_to_string(array_agg(distinct load_empty_invoice_no), '') load_empty_invoice_no,"+
		" array_to_string(array_agg(distinct loading_remarks), '') loading_remarks"+
 		 " from fn_invoice_approval_new(?,?) where   voyage_id is not null  ";
	
	public static String GET_ROT_VOYAGE="select distinct curr_voyage from (select agent_voyage_number as curr_voyage,rotation_number from trans_discharge_load where rotation_number not in (select rotation_no from voyage_port where is_next_voyage='N' and trim(rotation_no)=trim(?)) union select  curr_voyage,curr_rotation from trans_discharge_load where curr_rotation not in (select rotation_no from voyage_port where is_next_voyage='N' and trim(rotation_no)=trim(?)) union select voyage_id,rotation_no from voyage_port where is_next_voyage='N') as a where trim(rotation_number)=trim(?) and curr_voyage is not null limit 1";
	
	public static String GET_DETAILS_FOR_REASON="select voyage_no,sector_id,pol,pod,fpod,simcompanyname(mlo) mlo,stack from booking_request_header a, booking_request_detail b where a.book_req_id = b.book_req_id and book_dtl_id  in(?)";

	public static String GET_INVOICE_APPROVAL_DATA_OLD="select round((invoice_approval.jeacost+invoice_approval.cmbcost),2) as thccostaed,round((invoice_approval.jeacost+invoice_approval.cmbcost)/3.67,2) as thccostusd, "+
			" coalesce(port_invoice_cost,0) port_invoice_cost,invoice_no,coalesce(invoice_amt,0) invoice_amt,remarks,status,loading_id from invoice_approval where voyage_id is not null";
				
	
	
	public static String GET_CONTAINER_DATA_OLD="select distinct slot_msg_dtl.contr_type,slot_msg_dtl.slot_size,loading_id ,slot_msg_dtl.container_no,slot_msg_dtl.container_type,coalesce(rate,0) rate,"
			+ " case when is_invoiced is null  or is_invoiced='f' then 'false' else 'true' end  is_invoiced from  slot_msg_dtl "
			+ "inner join slot_msg_hdr on slot_msg_hdr.slot_msg_id=slot_msg_dtl.slot_msg_id "
			+ "inner join loading_summary  on voyage_no=loading_summary.voyage_id  and slot_msg_dtl.pol=loading_summary.pol and "
			+ "slot_msg_dtl.pod=loading_summary.pod and slot_msg_dtl.fpod=loading_summary.fpod "
			+ "and slot_msg_dtl.mlo_code=loading_summary.mlo and coalesce(slot_msg_dtl.stack_type,'')=coalesce(loading_summary.stack_type,'') "
			+ "and coalesce(slot_msg_dtl.slot,'')=coalesce(loading_summary.slot_code,'') "
			+ "and coalesce(slot_msg_dtl.subslot,'')=coalesce(loading_summary.subslot,'') "
			+ "left join trans_invoice_approval_container tac on tac.loading_no=loading_id and tac.container_no=slot_msg_dtl.container_no "
			+ "where loading_id=?";
	
	public static String GET_CONTAINER_DATA="select distinct loading_summary.voyage_id conn_voyage,slot_msg_dtl.contr_type,slot_msg_dtl.slot_size,loading_id ,slot_msg_dtl.container_no,slot_msg_dtl.container_type, "
			+ "			round(cast(case when slot_msg_dtl.slot_size::int=20 then (case when ?=0 then ? else (?/?) end) "
			+ "			when slot_msg_dtl.slot_size::int=40 then (case when ?=0 then ? else (?/?) end) END as numeric),2)  rate, "
			+ "			 case when is_invoiced is null  or is_invoiced='t' then 'true' else 'false' end  is_invoiced from  slot_msg_dtl "
			+ "			inner join slot_msg_hdr on slot_msg_hdr.slot_msg_id=slot_msg_dtl.slot_msg_id "
			+ "			inner join loading_summary  on voyage_no=loading_summary.voyage_id  and slot_msg_dtl.pol=loading_summary.pol and "
			+ "			slot_msg_dtl.pod=loading_summary.pod and slot_msg_dtl.fpod=loading_summary.fpod  and (loading_summary.book_dtl_id=slot_msg_dtl.book_dtl_id or slot_msg_dtl.book_dtl_id is null or slot_msg_dtl.book_dtl_id ='' )"
			+ "			and slot_msg_dtl.mlo_code=loading_summary.mlo and coalesce(slot_msg_dtl.stack_type,'')=coalesce(loading_summary.stack_type,'') "
			+ "			and coalesce(slot_msg_dtl.slot,'')=coalesce(loading_summary.slot_code,'') "
			+ "			and coalesce(slot_msg_dtl.subslot,'')=coalesce(loading_summary.subslot,'')  "+
	  " left join trans_voy_invoice_approval_cont on trans_voy_invoice_approval_cont.voyage_id=? and trans_voy_invoice_approval_cont.container_no=slot_msg_dtl.container_no where loading_id";
	 
		
	public static String DISCHARGE_DATA=	"select shipment_term as shipmentterms,checkappornot,trans_discharge_load.voyage_id conn_voyage,case when trans_discharge_load.designation='T/S' then 'FULL' else 'MT' end  contr_type,trans_discharge_load.size_type slot_size,loading_id,"
	+ "trans_discharge_load.container_no, round(cast(null_or_empty(case when  trans_discharge_load.size_type::int=20 then (case when ?=0 then ? else (?/?) end) when trans_discharge_load.size_type::int in (40,45) then"+
		 " (case when ?=0 then ? else (?/?) end) END,0.0) as numeric),2)  rate,"
		 + " case when trans_voy_invoice_approval_cont.is_invoiced is null  or is_invoiced='t' then 'true' else 'false' end  is_invoiced"
		 + "  from fn_invoice_approval_container_new(?) trans_discharge_load"
		  + " left join trans_voy_invoice_approval_cont on trans_voy_invoice_approval_cont.voyage_id=? and trans_voy_invoice_approval_cont.container_no=trans_discharge_load.container_no"
		  + " where trans_discharge_load.voyage_id is not null " ;
	
	public static String DISCHARGE_DATA_loading=	"select loading_id,shipment_term "
		 + "  from fn_invoice_approval_container_new(?) trans_discharge_load"
		  + " left join trans_voy_invoice_approval_cont on trans_voy_invoice_approval_cont.voyage_id=? and trans_voy_invoice_approval_cont.container_no=trans_discharge_load.container_no"
		  + " where trans_discharge_load.voyage_id is not null " ;
	
	
	public static String INSERT_CONTAINERS="insert into trans_voy_invoice_approval_cont (trans_voy_invoice_appr_id,container_no,rate,is_invoiced,voyage_id) values (?,?,?,?,?)";
	
	public static String DELETE_CONTAINERS="DELETE FROM trans_voy_invoice_approval_cont WHERE trans_voy_invoice_appr_id=?";
	
	
	public static String INSERT_INVOICE_APPROVAL="insert into trans_voy_invoice_approval(type_cont,thccost_usd,thccost_aed,port_cost,invoice_no,status,remarks,voyage_id,pot,line_code,is_partial ,pia_number) values (?,?,?,?,?,?,?,?,?,?,? ,?)";
	public static String SELECT_INVOICE_APPROVAL="select count(*) from  trans_voy_invoice_approval where type_cont=? and line_code=? and voyage_id=? and pia_number = ?";
	
	public static String INSERT_VOYAGE_WISE_DATA=" insert into trans_cost_voyage_wise (voyage_id,accruals_thc,thc_usd,thc_aed,partial_alloc,rotation_number,pia_number,line_code)"+
	  " values (?,?,?,?,?,?,?,?)";
	
	public static String GET_ROTATION_NUMBER="select distinct trim(BOTH 'Â ' FROM trim(rotation_number)) as id,trim(BOTH 'Â ' FROM trim(rotation_number)) as text  from (select rotation_number from trans_discharge_load union select rotation_no from voyage_port union   select curr_rotation from trans_discharge_load ) as a  where rotation_number is not null and rotation_number<>'' and rotation_number<>'-' and rotation_number<>'.'";
	
	public static String GET_LINE_CODE="select distinct line_code as id,line_code as text  from trans_discharge_load";
	public static String GET_EXISTING_PIA="select distinct rotation_no as id,rotation_no as text  from pia_gener_inv_appr";

	
	public static String GET_ROTATION_VOYAGE="select rotation_no from voyage_port where rotation_no is not null and  is_next_voyage = 'N' and voyage_id=?  limit 1";
	
	public static String UNALLOCATED_WITHOUT_VOYAGE =  "select journalvoucher_dtl.JOURNAL_VOYAGE as journal_voyage  "
			+ ",sum(journalvoucher_dtl.journal_credit) as journal_credit,journalvoucher_hdr.JOURNAL_CREATED_DT,"
			+" sum(journalvoucher_dtl.journal_debit) as journal_debit "
			 + ",sum(journalvoucher_dtl.journal_debit) - sum(journalvoucher_dtl.journal_credit) as balance, "
			  + " max(substring(journalvoucher_dtl.journal_narration,20,"
			 + "   position('-' in substring(journalvoucher_hdr.journal_narration,20, length(journalvoucher_hdr.journal_narration)))-1))"
			   +  " invoice_no,journalvoucher_dtl.journal_no from journalvoucher_dtl"
			  +  "   join journalvoucher_hdr on journalvoucher_hdr.journal_no = journalvoucher_dtl.journal_no"
			   +  "   where journalvoucher_dtl.journal_no  like '%JVT%'"
			   +  "  and journalvoucher_dtl.journal_no not like '%JVTS%' and journal_account_head='20050006' ";
	
	
	public static String UNALLOCATED_WITHOUT_GROUPVOYAGE  =   " select journalvoucher_dtl.JOURNAL_VOYAGE as journal_voyage  "
			+  " ,sum(journalvoucher_dtl.journal_credit) as "
			+  " journal_credit, sum(journalvoucher_dtl.journal_debit) as journal_debit ,"
			+  " sum(journalvoucher_dtl.journal_debit) - sum(journalvoucher_dtl.journal_credit) as balance from journalvoucher_dtl  "
			+  "  join journalvoucher_hdr on journalvoucher_hdr.journal_no = journalvoucher_dtl.journal_no   "
			+  "  where journalvoucher_dtl.journal_no  like '%JVT%'  and journalvoucher_dtl.journal_no not like"
			+ "  '%JVTS%' and journal_account_head='20050006' ";


			     

	public static String VOYAGE_SPECIFIC  =  " select journalvoucher_dtl.JOURNAL_VOYAGE as journal_voyage  , journalvoucher_hdr.journal_narration as journal_narration"
			+ " ,sum(journalvoucher_dtl.journal_credit) as "
		+"	journal_credit,journalvoucher_hdr.JOURNAL_CREATED_DT, sum(journalvoucher_dtl.journal_debit) as journal_debit ,"
		+"	sum(journalvoucher_dtl.journal_debit) - sum(journalvoucher_dtl.journal_credit) as balance, " 
		+"	max(substring(journalvoucher_dtl.journal_narration,20,  "
			+" position('-' in substring(journalvoucher_hdr.journal_narration,20,"
	+	"	  length(journalvoucher_hdr.journal_narration)))-1))"
		+	"   invoice_no,journalvoucher_dtl.journal_no from journalvoucher_dtl  "
		+	"    join journalvoucher_hdr on journalvoucher_hdr.journal_no = journalvoucher_dtl.journal_no   "
		+	 "   where journalvoucher_dtl.journal_no  like '%JVT%'  and journalvoucher_dtl.journal_no not like"
		+	"     '%JVTS%' and journal_account_head='20050006'  ";


	
	public static String GET_VOYAGE_DETAILS="select voyage.voyage_id,vessel_id,sector_id,vessel_optr,acct_head_code from voyage_port  "+
" inner join voyage on voyage.voyage_id=voyage_port.voyage_id  left outer join vendor_master vn on vn.vendor_short_name=voyage.vessel_optr where voyage_port.voyage_id=?";
	
	public static String GET_INVOICE_APPROVE_LIST="SELECT voyage_id, potisocode, loadladenaed, loadladenusd, loadladen20,  "+
		     "   loadladen40, loademptyaed, loademptyusd, loadempty20, loadempty40, "+
		     "   dischargeladen20, dischargeladen40, dischargeladenaed, dischargeladenusd, "+
		     "   dischargeempty20, dischargeempty40, dischargeemptyaed, dischargeemptyusd, "+
		      "  loading_id, port_invoice_cost, load_empty_20cont, load_empty_40cont, "+
		      "  load_laden_20cont, load_laden_40cont, dis_empty_20cont, dis_empty_40cont, "+
		      "  dis_laden_20cont, dis_laden_40cont, discharge_laden_port_cost, "+
		       " discharge_empty_port_cost, load_laden_port_cost, load_empty_port_cost,"+ 
		      "  discharge_laden_status, discharge_empty_status, load_laden_status, "+
		       " load_empty_status, discharge_laden_remarks, discharge_empty_remarks, "+
		       " load_laden_remarks, load_empty_remarks, discharge_laden_invoice_no, "+
		       " discharge_empty_invoice_no, load_laden_invoice_no, load_empty_invoice_no,"+ 
		       " journal_no "+
		  " FROM vw_invoice_approve_jv ";
	
	public static final String sAddPurchaseInvoice = "INSERT INTO PURCHASE_INVOICE_HDR (INVOICE_NO, INVOICE_DT,PURCHASE_NO,SUPPLIER, DUE_DT, CURRENCY,EXCHANGE_RATE, "
			+ " CREATED_BY, CREATED_DT,PARTYINVOICE_NO,PARTYINVOICE_DT,BC_AMOUNT,TC_AMOUNT,STATUS,COMPANY_CODE,DESCRIPTION,MAIN_ACCOUNT_CODE,SUB_GROUP_CODE,REF_NO,danaos_invoice_no)  "
			+ " VALUES(?,to_date(?,'dd-mm-yy'),COALESCE(?,'-'), ?,"
			+ "current_date + interval '15 day' ,?,?,?,now(),?,to_date(?,'dd-mm-yy'),?,?,'T',?,?,?,?,?,?)";
	
	
	public static final String GET_TRAS_INVOICE_APPROVAL_DATA="select distinct type_cont,status,voyage_id,remarks,invoice_no,port_cost,is_partial from trans_voy_invoice_approval where voyage_id =? and null_or_empty(line_code,'VERESK')=null_or_empty(?,'VERESK') ";

	public static final String SELECT_INVOICE_CNT_COUNT = "select sum(cnt) from ( " +
			" select count(*) as cnt from trans_voy_invoice_approval_cont where trans_voy_invoice_appr_id in (select id from trans_voy_invoice_approval where voyage_id= ?) union select 0 ) A";

	public static final String UPDATE_STATUS =  "update trans_voy_invoice_approval set status = 'Approved' where id = ? and voyage_id = ? ";

	public static String CONTAINER_DATA=	 "select shipment_term as shipmentterms,'' checkappornot,trans_discharge_load.curr_voyage conn_voyage,case when trans_discharge_load.designation='T/S' then 'FULL' else 'MT' end  contr_type,trans_discharge_load.size_type slot_size,null_or_empty(book_dtl_id,stack_usage_id)loading_id, "
			+ "			trans_discharge_load.container_no, round(cast(null_or_empty(case when  trans_discharge_load.size_type::int=20 then (case when ?=0 then ? else (?/?) end) when trans_discharge_load.size_type::int in (40,45) then+ "
			+ "				  (case when ?=0 then ? else (?/?) end) END,0.0) as numeric),2)   rate, "
			+ "				  case when trans_voy_invoice_approval_cont.is_invoiced is null  or is_invoiced='t' then 'true' else 'false' end  is_invoiced "
			+ "				   from trans_discharge_load "
			+ "				   left join trans_voy_invoice_approval_cont on trans_voy_invoice_approval_cont.voyage_id=? and trans_voy_invoice_approval_cont.container_no=trans_discharge_load.container_no "
			+ "				   where trans_discharge_load.curr_voyage is not null and curr_voyage <>''" ;
	

	public static String UPDATE_HDR=	 "update  PURCHASE_INVOICE_HDR set tc_amount=(select sum(null_or_empty(tc_amount,0)) from PURCHASE_INVOICE_DTL where purchase_inv_no=?),"
+" bc_amount=(select sum(null_or_empty(bc_amount,0)) from PURCHASE_INVOICE_DTL where purchase_inv_no=?) where invoice_no=?";
	

	public static String UPDATE_GL_HDR=	 "update  general_ledger set local_credit=(select sum(null_or_empty(tc_amount,0)) from PURCHASE_INVOICE_DTL where purchase_inv_no=?),"
			+" credit=(select sum(null_or_empty(bc_amount,0)) from PURCHASE_INVOICE_DTL where purchase_inv_no=?) where particulars=? and sl_no=0";
	
	public static String GET_REASON ="select * from get_reason_accrualsThc(?)";
	

	public static String SAVE_VOYAGE_INV_ALLOCATE_DTL="INSERT INTO VOYAGE_PROVI_ALLOC_DTL (IA_NO,ACCT_CODE,CURRENCY,EXCHANGE_RATE,TC_AMOUNT,BC_AMOUNT,VOYAGE,PORT,PORT_SEQUENCE,EST_AMT,SL_NO,COMPANY,STATUS,sub_group_code,narration,remarks,sub_acct_code,loading_id)"
													+" values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String SAVE_VOYAGE_INV_ALLOCATE_DTL_DRAFT="INSERT INTO VOYAGE_PROVI_ALLOC_DTL_DRAFT (IA_NO,ACCT_CODE,CURRENCY,EXCHANGE_RATE,TC_AMOUNT,BC_AMOUNT,VOYAGE,PORT,PORT_SEQUENCE,EST_AMT,SL_NO,COMPANY,STATUS,sub_group_code,narration,remarks,sub_acct_code,loading_id)"
			+" values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	
	public static String GET_TOTAL_ACCURALS="select Sum(null_or_empty(credit,0)-null_or_empty(debit,0)) from general_ledger where voyage_code =? and  account_head ='20050017'";

	public static String Port_Invoice = "select count(*) from port_invoice_tdl where rotation_no=? ";
	
	public static String GET_FICY_WITH_STACKUSAGE ="select count(*) from trans_discharge_load where stack_usage_id =? and stack_usage_id like 'FC%' and stack_usage='Y'";
	
	public static String INSERT_PIA_SCHEDULER_REASON="insert into pia_pending_reason (pia_reason_id,rotation,line_code,reason,created_dt,vessel,voyage,shipmentterm,dischargedt) values (?,?,?,?,now(),?,?,?,?)";
	
	public static String DELETE_PIA_SCHEDULER_REASON="delete from pia_pending_reason";
	
	public final static String GET_PIA_SCHEDULER_REASON_SEQ = " select nextVal('pia_reason_id') as SEQ_NO";
	
	public final static String GET_PIA_SCHEDULER_REASON = "with tdl as (select * from trans_discharge_load),  \r\n" + 
			"						t as (select *,ROW_NUMBER() OVER ( PARTITION BY trim(rotation),trim(reason) ORDER BY trim(rotation) ) row_num from pia_pending_reason order by rotation,reason)  \r\n" + 
			"						,rst as (select distinct trim(BOTH ' ' FROM trim(rotation)) as roNum,reason,  \r\n" + 
			"						case when a.reason like 'BD%' and (book.shipment !='CYFO' or book.shipment !='CY/FO') and null_or_empty(book.ex_voyage)=false then book.ex_voyage   \r\n" + 
			"						when a.reason like 'LO%' and (load.shipment !='CYFO' or load.shipment!='CY/FO') and null_or_empty(load.exvoyage)=false then load.exvoyage   \r\n" + 
			"						when a.reason like 'SU%' then trans.agent_voyage_number  \r\n" + 
			"						else (select agent_voyage_number from tdl where rotation_number=rotation or curr_rotation=rotation limit 1)  end as exvoyage,  \r\n" + 
			"						  \r\n" + 
			"						case when a.reason like 'BD%' and (book.shipment !='CYFO' or book.shipment !='CY/FO') and null_or_empty(book.ex_voyage)=false then substring(book.ex_voyage,1,4)   \r\n" + 
			"						when a.reason like 'LO%' and (load.shipment !='CYFO' or load.shipment!='CY/FO') and null_or_empty(load.exvoyage)=false then substring(load.exvoyage,1,4)   \r\n" + 
			"						when a.reason like 'SU%' then trans.agent_voyage_number  \r\n" + 
			"						else (select agent_voyage_number from tdl where rotation_number=rotation or curr_rotation=rotation limit 1)  end as exvsl,  \r\n" + 
			"			 \r\n" + 
			"						case when a.reason like 'BD%' then bhdr.voyage_no when a.reason like 'LO%' then load.voyage_id   \r\n" + 
			"						when a.reason like 'SU%' then trans.curr_voyage else (select curr_voyage from tdl where rotation_number=rotation or curr_rotation=rotation limit 1) end as currvye, \r\n" + 
			"						  \r\n" + 
			"			 \r\n" + 
			"						case when a.reason like 'BD%' then book.book_req_dt::date  when a.reason like 'LO%' then to_char(load.sailing_dt,'DD-MON-YYYY')::date\r\n" + 
			"						when a.reason like 'SU%' then to_date(trans.exp_arrive_date,'dd-mon-yyyy')::date else (select to_date(trans.exp_arrive_date,'dd-mon-yyyy')::date from tdl where rotation_number=rotation or curr_rotation=rotation limit 1) end as dischargedt, \r\n" + 
			"						  \r\n" + 
			"						case when a.reason like 'BD%' then substring(bhdr.vessel_id,1,4) when a.reason like 'LO%' then substring(load.voyage_id,1,4)  \r\n" + 
			"						when a.reason like 'SU%' then trans.curr_vessel else (select curr_vessel from tdl where rotation_number=rotation or curr_rotation=rotation limit 1) end as currvsl,  \r\n" + 
			"						case when null_or_empty(book.shipment)=false and a.reason like 'BD%' then book.shipment when null_or_empty(load.shipment)=false and a.reason like 'LO%' then load.shipment   \r\n" + 
			"						when a.reason like 'SU%' then 'STACKUSAGE'  \r\n" + 
			"						when null_or_empty(book.shipment)= true and a.reason like 'BD%' then 'TBL'  \r\n" + 
			"						when null_or_empty(load.shipment)=true and a.reason like 'LO%' then 'TBL' else 'TBL'  end as shipmentterm \r\n" + 
			"						from (select * from t where row_num = 1 ) as a  \r\n" + 
			"						left join booking_request_detail book on book.book_dtl_id = substring(a.reason, 1,8) and a.reason like 'BD%'  \r\n" + 
			"						left join booking_request_header bhdr on bhdr.book_req_id=book.book_req_id  \r\n" + 
			"						left join loading_summary load on load.loading_id = substring(a.reason, 1,8) and a.reason like 'LO%'  \r\n" + 
			"						left join trans_discharge_load trans on stack_usage_id = substring(a.reason, 1,8) and a.reason like 'SU%'  \r\n" + 
			"						where rotation is not null and rotation<>'' and rotation<>'-' and rotation<>'.' ) \r\n" + 
			"			select * from rst where dischargedt::date  >= to_date('2020/01/01' ,'yyyy-mm-dd')::date \r\n" + 
			"						order by roNum";
	
	/*public final static String GET_PIA_SCHEDULER_REASON = " with tdl as ( " + 
			" select distinct trim(BOTH ' ' FROM trim(rotation)) as roNum,shipmentterm,dischargedt,voyage,vessel,reason from (select * from pia_pending_reason ) as a " + 
			" left join booking_request_detail book on book_dtl_id = substring(a.reason, 1,8) and a.reason like 'BD%' " + 
			" left join loading_summary load on loading_id = substring(a.reason, 1,8) and a.reason like 'LO%' " + 
			" left join trans_discharge_load trans on stack_usage_id = substring(a.reason, 1,8) and a.reason like 'SU%' " + 
			" where rotation is not null and rotation<>'' and rotation<>'-' and rotation<>'.' " + 
			" ), bd as ( " + 
			" select bd.book_dtl_id ,vessel_id,voyage_no from booking_request_header bh , booking_request_detail bd where bh.book_req_id = bd.book_req_id and bd.book_dtl_id in( " + 
			" select distinct substring(reason, 1,8) from pia_pending_reason where reason like 'BD%') order by book_dtl_id " + 
			"  " + 
			" ), lo as ( " + 
			" select loading_id,substring(voyage_id,1,4) as vessel,voyage_id from loading_summary where loading_id in(select distinct substring(reason, 1,8) from pia_pending_reason where reason like 'LO%') order by loading_id " + 
			" ), su as ( " + 
			" select distinct stack_usage_id, curr_vessel,curr_voyage from trans_discharge_load where stack_usage_id in(select distinct substring(reason, 1,8) from pia_pending_reason where reason like 'SU%') order by stack_usage_id " + 
			" ), dtls as ( " + 
			"  " + 
			" select *, substring(reason, 1,8),ROW_NUMBER() OVER ( PARTITION BY roNum ORDER BY roNum ) as rowNo from tdl, bd where tdl.voyage = bd.voyage_no and substring(reason, 1,8) = book_dtl_id and reason like 'BD%' " + 
			"  " + 
			" union " + 
			"  " + 
			" select *, substring(reason, 1,8),ROW_NUMBER() OVER ( PARTITION BY roNum ORDER BY roNum ) as rowNo  from tdl, lo where tdl.voyage = lo.voyage_id and substring(reason, 1,8) = loading_id and reason like 'LO%' " + 
			"  " + 
			" union " + 
			"  " + 
			" select *, substring(reason, 1,8),ROW_NUMBER() OVER ( PARTITION BY roNum ORDER BY roNum ) as rowNo  from tdl, su where substring(reason, 1,8) = stack_usage_id and reason like 'SU%' order by roNum " + 
			"  " + 
			" ), " + 
			" pia as ( " + 
			" select LTRIM(description, 'System Invoice Approval ') as roNumber from voyage_provi_alloc where description like 'System Invoice Approval%' " + 
			" ), " + 
			" ro as ( " + 
			" select NULLIF(regexp_replace(roNum, '[^0-9.]*','','g'), '') as rotatioNo,shipmentterm,dischargedt,voyage,vessel,reason from dtls where roNum not in (select roNumber from pia) and rowNo = 1 " + 
			" ) " + 
			" select rotatioNo as rotation,shipmentterm,dischargedt,voyage,vessel,reason from ro where rotatioNo<>'' and dischargedt <>'' order by rotatioNo,dischargedt desc ";*/

	public static String GET_PIA_REV="select sum(load_laden_20 + load_laden_40 +  load_empty_20 + load_empty_40 + discharge_laden_20 + discharge_laden_40 +  discharge_empty_20 + discharge_empty_40)  from fn_invoice_approval_test(?,'MARSALINER')";
	
	public static String GET_REV_COST_UMMQASR_TERMINAL_WISE = "select cost from cal_thc_cost_load_wise(?,?,?,?)";

	public static String INSERT_PIA_SCHEDULER_PIA="insert into pia_pending_rev (pia_id,rotation,line_code,revenue,created_dt,vessel,voyage,shipmentterm,dischargedt) values (?,?,?,?,now(),?,?,?,?)";
	
	public final static String GET_PIA_REV_SEQ = " select nextVal('pia_id') as SEQ_NO";
	
	/*public final static String GET_THC_REV_PENDING_TO_BE_BILLED_WITH_PROVISION = " select * from ( "
			+ "with ls as ( "
			+ "select distinct loading_id,book_dtl_id,shipment,voyage_id,pol,pod,fpod,mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40 from loading_summary where null_or_empty(approved_by)=false and flag in('0','1') and loading_id in (select "
			+ "loading_id_prv from prov_frt_amt_voyage where pr_quot_no like '%QT%') "
			+ "),lq as (select distinct loading_id,book_dtl_id, (select book_dtl_id slbook_dtl_id from booking_request_detail where transhipment_dtl_id in(select transhipment_dtl_id from transhipment_request_detail where booking_req_dtl_id=ls.book_dtl_id)),shipment,voyage_id,pol,pod,fpod,mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40 from ls), "
			+ "pro as( "
			+ "	select pr.voyage,pr.inv_amount,pr.loading_id_prv,pr.pr_quot_no,q.quotation_no,q.m20,q.m40,q.m45,q.d20,q.d40,q.d45,q.r20,q.r40,q.oog20,q.oog40,q.ri20,q.ri40 from prov_frt_amt_voyage pr "
			+ "join quotation_container_charges q on pr.pr_quot_no =q.quotation_no where surcharge_id ='40010040' and pr.pr_quot_no like '%QT%' ), "
			+ "cal as( "
			+ "	select lq.loading_id loading_id,lq.voyage_id voyage_id,lq.shipment shipment_term,lq.book_dtl_id book_dtlId,slbook_dtl_id,sum(lq.m20 *pro.m20) as m_20, sum(lq.m40 *pro.m40) as m_40, sum(lq.m45 *pro.m45) as m_45, sum(lq.d20 *pro.d20) as d_20, sum(lq.d40 *pro.d40) as d_40, sum(lq.d45 *pro.d45) as d_45, sum(lq.r20 *pro.r20) as r_20, sum(lq.r40 *pro.r40) as r_40, sum(lq.oog20 *pro.oog20) as oog_20, sum(lq.oog40 *pro.oog40) as oog_40, sum(lq.ri20 *pro.ri20) as ri_20, sum(lq.ri40 *pro.ri40) as ri_40 from lq,pro "
			+ "	where lq.loading_id = pro.loading_id_prv group by lq.loading_id,lq.voyage_id,lq.shipment,lq.book_dtl_id,slbook_dtl_id) "
			+ "	 "
			+ " , prov as (select loading_id,voyage_id,book_dtlId,slbook_dtl_id,sum(m_20 + m_40 + m_45 + d_20 + d_40 + d_45 + r_20 + r_40 + oog_20 + oog_40 + ri_20 + ri_40) as provision from cal group by loading_id,voyage_id,book_dtlId,slbook_dtl_id) --select * from prov  "
			+ " , a as (select distinct loading_id,voyage_id,book_dtlId as flbook_dtl_id,slbook_dtl_id, tdl.rotation_number,tdl.curr_rotation,tdl.shipment_term,provision from prov inner join trans_discharge_load tdl on tdl.book_dtl_id=prov.slbook_dtl_id) "
			+ " select * from a where a.provision <> 0)t "
			+ " "
			+ "UNION "
			+ "select * from ( "
			+ "with lss as ( "
			+ "select distinct loading_id,book_dtl_id,shipment,voyage_id,pol,pod,fpod,mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40 from loading_summary where shipment like 'CY%FO' and null_or_empty(approved_by)=false and flag in('0','1') and loading_id in (select loading_id_prv from prov_frt_amt_voyage) and book_dtl_id in (select book_dtl_id from trans_discharge_load ) ) "
			+ ",ls as( "
			+ "select distinct loading_id,lss.book_dtl_id,shipment,voyage_id,pol,pod,fpod,lss.mlo,lss.m20,lss.m40,lss.m45,lss.d20,lss.d40,lss.d45,lss.r20,lss.r40,oog20,oog40,ri20,ri40, tdl.rotation_number,tdl.curr_rotation,tdl.shipment_term from lss join trans_discharge_load tdl on tdl.book_dtl_id=lss.book_dtl_id "
			+ ") "
			+ ",pro as( "
			+ "	select surcharge_id,pr.voyage,pr.inv_amount,pr.loading_id_prv,pr.pr_quot_no,q.quotation_no,q.m20,q.m40,q.m45,q.d20,q.d40,q.d45,q.r20,q.r40,q.oog20,q.oog40,q.ri20,q.ri40 from prov_frt_amt_voyage pr "
			+ "join quotation_container_charges q on pr.pr_quot_no =q.quotation_no where surcharge_id ='40010040' "
			+ ") "
			+ ",cal as( "
			+ "	select ls.loading_id loading_id,ls.voyage_id voyage_id,ls.shipment shipment_term,ls.book_dtl_id book_dtlId,sum(ls.m20 *pro.m20) as m_20, sum(ls.m40 *pro.m40) as m_40, sum(ls.m45 *pro.m45) as m_45, sum(ls.d20 *pro.d20) as d_20, sum(ls.d40 *pro.d40) as d_40, sum(ls.d45 *pro.d45) as d_45, sum(ls.r20 *pro.r20) as r_20, sum(ls.r40 *pro.r40) as r_40, sum(ls.oog20 *pro.oog20) as oog_20, sum(ls.oog40 *pro.oog40) as oog_40, sum(ls.ri20 *pro.ri20) as ri_20, sum(ls.ri40 *pro.ri40) as ri_40,rotation_number,curr_rotation from ls,pro "
			+ "	where ls.loading_id = pro.loading_id_prv group by loading_id,voyage_id,ls.shipment,book_dtlId,rotation_number,curr_rotation) --select * from cal "
			+ "	 "
			+ " , a as ( "
			+ " select loading_id,voyage_id,book_dtlId,null slbook_dtl_id,sum(m_20 + m_40 + m_45 + d_20 + d_40 + d_45 + r_20 + r_40 + oog_20 + oog_40 + ri_20 + ri_40) as provision,rotation_number,curr_rotation from cal group by loading_id,voyage_id,book_dtlId,slbook_dtl_id,rotation_number,curr_rotation) "
			+ ", b as( "
			+ "select * from a "
			+ "union select loading_id,voyage_id,book_dtl_Id as book_dtlId,null slbook_dtl_id,0 as provision,rotation_number,curr_rotation from ls where loading_id not in(select loading_id from a)) --select * from b "
			+ "select loading_id,voyage_id,book_dtlId as flbook_dtl_id,null:: character varying as slbook_dtl_id,rotation_number,curr_rotation,'CYFO':: character varying as shipment_term ,case when provision <> 0 then provision else (select sum(load_laden_20 + load_laden_40 +  load_empty_20 + load_empty_40 + discharge_laden_20 + discharge_laden_40 +  discharge_empty_20 + discharge_empty_40) from fn_invoice_approval(curr_rotation,'MARSALINER') where loading_id = book_dtlId) end as provision from b)tt "
			+ " "
			+ " "
			+ "UNION "
			+ "select * from ( "
			+ "with lsss as ( "
			+ "select distinct loading_id,book_dtl_id,shipment,voyage_id,pol,pod,fpod,mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40 from loading_summary where shipment like 'FI%' and null_or_empty(approved_by)=false and flag in('0','1') and loading_id in (select loading_id_prv from prov_frt_amt_voyage) and book_dtl_id in (select book_dtl_id from trans_discharge_load ) ) "
			+ ",ls as( "
			+ "select distinct loading_id,lsss.book_dtl_id,shipment,voyage_id,pol,pod,fpod,lsss.mlo,lsss.m20,lsss.m40,lsss.m45,lsss.d20,lsss.d40,lsss.d45,lsss.r20,lsss.r40,oog20,oog40,ri20,ri40, tdl.rotation_number,tdl.curr_rotation,tdl.shipment_term from lsss join trans_discharge_load tdl on tdl.book_dtl_id=lsss.book_dtl_id "
			+ ") "
			+ ",pro as( "
			+ "	select surcharge_id,pr.voyage,pr.inv_amount,pr.loading_id_prv,pr.pr_quot_no,q.quotation_no,q.m20,q.m40,q.m45,q.d20,q.d40,q.d45,q.r20,q.r40,q.oog20,q.oog40,q.ri20,q.ri40 from prov_frt_amt_voyage pr "
			+ "join quotation_container_charges q on pr.pr_quot_no =q.quotation_no where surcharge_id ='40010040' "
			+ ") "
			+ ",cal as( "
			+ "	select ls.loading_id loading_id,ls.voyage_id voyage_id,ls.shipment shipment_term,ls.book_dtl_id book_dtlId,sum(ls.m20 *pro.m20) as m_20, sum(ls.m40 *pro.m40) as m_40, sum(ls.m45 *pro.m45) as m_45, sum(ls.d20 *pro.d20) as d_20, sum(ls.d40 *pro.d40) as d_40, sum(ls.d45 *pro.d45) as d_45, sum(ls.r20 *pro.r20) as r_20, sum(ls.r40 *pro.r40) as r_40, sum(ls.oog20 *pro.oog20) as oog_20, sum(ls.oog40 *pro.oog40) as oog_40, sum(ls.ri20 *pro.ri20) as ri_20, sum(ls.ri40 *pro.ri40) as ri_40,rotation_number,curr_rotation from ls,pro "
			+ "	where ls.loading_id = pro.loading_id_prv group by loading_id,voyage_id,ls.shipment,book_dtlId,rotation_number,curr_rotation) --select * from cal "
			+ "	 "
			+ " , a as ( "
			+ " select loading_id,voyage_id,book_dtlId,null slbook_dtl_id,sum(m_20 + m_40 + m_45 + d_20 + d_40 + d_45 + r_20 + r_40 + oog_20 + oog_40 + ri_20 + ri_40) as provision,rotation_number,curr_rotation from cal group by loading_id,voyage_id,book_dtlId,slbook_dtl_id,rotation_number,curr_rotation) "
			+ ", b as( "
			+ "select * from a "
			+ "union select loading_id,voyage_id,book_dtl_Id as book_dtlId,null slbook_dtl_id,0 as provision,rotation_number,curr_rotation from ls where loading_id not in(select loading_id from a)) --select * from b "
			+ "select loading_id,voyage_id,book_dtlId as flbook_dtl_id,null:: character varying as slbook_dtl_id,rotation_number,curr_rotation,'CYFO':: character varying as shipment_term ,case when provision <> 0 then provision else (select sum(load_laden_20 + load_laden_40 +  load_empty_20 + load_empty_40 + discharge_laden_20 + discharge_laden_40 +  discharge_empty_20 + discharge_empty_40) from fn_invoice_approval(curr_rotation,'MARSALINER') where loading_id = book_dtlId) end as provision from b)ttt";
*/

	
	
	public final static String GET_THC_REV_PENDING_TO_BE_BILLED_WITH_PROVISION = "select * from (with ls as (  \r\n" + 
			"							select distinct loading_id,book_dtl_id,shipment,voyage_id,pol,pod,fpod,mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,sailing_dt from 		loading_summary where null_or_empty(approved_by)=false and flag in('0','1') and loading_id in (select  \r\n" + 
			"							loading_id_prv from prov_frt_amt_voyage where pr_quot_no like '%QT%')  \r\n" + 
			"							),lq as (select distinct loading_id,book_dtl_id, (select book_dtl_id slbook_dtl_id from booking_request_detail where transhipment_dtl_id in(select transhipment_dtl_id from transhipment_request_detail where booking_req_dtl_id=ls.book_dtl_id) and flag in ('2')),shipment,voyage_id,pol,pod,fpod,mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,sailing_dt from ls),  \r\n" + 
			"							pro as(  \r\n" + 
			"							select pr.voyage,pr.inv_amount,pr.loading_id_prv,pr.pr_quot_no,q.quotation_no,q.m20,q.m40,q.m45,q.d20,q.d40,q.d45,q.r20,q.r40,q.oog20,q.oog40,q.ri20,q.ri40 from prov_frt_amt_voyage pr  \r\n" + 
			"							join quotation_container_charges q on pr.pr_quot_no =q.quotation_no where surcharge_id ='40010040' and pr.pr_quot_no like '%QT%' ),  \r\n" + 
			"							cal as(  \r\n" + 
			"							select lq.loading_id loading_id,lq.voyage_id voyage_id,lq.shipment shipment_term,lq.book_dtl_id book_dtlId,slbook_dtl_id,sum(lq.m20 * pro.m20) as m_20, sum(lq.m40 * pro.m40) as m_40, sum(lq.m45 * pro.m45) as m_45, sum(lq.d20 * pro.d20) as d_20, sum(lq.d40 * pro.d40) as d_40, sum(lq.d45 * pro.d45) as d_45, sum(lq.r20 * pro.r20) as r_20, sum(lq.r40 * pro.r40) as r_40, sum(lq.oog20 * pro.oog20) as oog_20, sum(lq.oog40 * pro.oog40) as oog_40, sum(lq.ri20 * pro.ri20) as ri_20, sum(lq.ri40 * pro.ri40) as ri_40,sailing_dt from lq,pro  \r\n" + 
			"							where lq.loading_id = pro.loading_id_prv group by lq.loading_id,lq.voyage_id,lq.shipment,lq.book_dtl_id,slbook_dtl_id,sailing_dt)  \r\n" + 
			"						  \r\n" + 
			"							  \r\n" + 
			"							, prov as (select loading_id,voyage_id,book_dtlId,slbook_dtl_id,sum(m_20 + m_40 + m_45 + d_20 + d_40 + d_45 + r_20 + r_40 + oog_20 + oog_40 + ri_20 + ri_40) as provision,sailing_dt from cal group by loading_id,voyage_id,book_dtlId,slbook_dtl_id,cal.sailing_dt)  \r\n" + 
			"							, pia as (select invoice_no piaInvoice,invoice_dt,LTRIM(description, 'System Invoice Approval ') as roNumber, tc_amount from voyage_provi_alloc  \r\n" + 
			"						where  description like 'System Invoice Approval%' )  \r\n" + 
			"							, a as (select distinct loading_id,voyage_id,book_dtlId as flbook_dtl_id,slbook_dtl_id, tdl.rotation_number ,tdl.curr_rotation ,tdl.shipment_term,provision,to_char(coalesce(sailing_dt),'dd/MM/YYYY') as discharge_dt,tdl.vessel_name vessel_name,case when null_or_empty(pia.piaInvoice)=false then pia.piaInvoice else 'PIA not generated' end as dischargePIA, case when null_or_empty(ppia.piaInvoice)=false then ppia.piaInvoice else 'PIA not generated' end as currentPIA,COALESCE(pia.tc_amount,null) dischargeTCAmount,to_char(coalesce(pia.invoice_dt),'dd/MM/YYYY') dischargeInvoiceDt,to_char(coalesce(ppia.invoice_dt),'dd/MM/YYYY') currInvoiceDt ,COALESCE(ppia.tc_amount,null) currentTCAmount from prov inner join trans_discharge_load tdl on tdl.book_dtl_id=prov.slbook_dtl_id  \r\n" + 
			"						left join pia on pia.roNumber = tdl.rotation_number  \r\n" + 
			"						left join pia as ppia on ppia.roNumber = tdl.curr_rotation  \r\n" + 
			"						group by loading_id,voyage_id,book_dtlId,slbook_dtl_id,tdl.rotation_number ,tdl.curr_rotation,tdl.shipment_term,provision,prov.sailing_dt,tdl.vessel_name,pia.piaInvoice ,ppia.piaInvoice,pia.tc_amount,ppia.tc_amount,pia.invoice_dt,ppia.invoice_dt )  \r\n" + 
			"							select * from a where a.provision <> 0)t  \r\n" + 
			"													     \r\n" + 
			"													UNION  \r\n" + 
			"													select * from ( \r\n" + 
			"													with lss as (  \r\n" + 
			"													select distinct loading_id,book_dtl_id,shipment,voyage_id,pol,pod,fpod,mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,sailing_dt from loading_summary where shipment like 'CY%FO' and null_or_empty(approved_by)=false and flag in('0','1') and loading_id in (select loading_id_prv from prov_frt_amt_voyage) and book_dtl_id in (select book_dtl_id from trans_discharge_load ) )  \r\n" + 
			"													,ls as(  \r\n" + 
			"													select distinct lss.loading_id,lss.book_dtl_id,lss.shipment,load.voyage_id,lss.pol,lss.pod,lss.fpod,lss.mlo,lss.m20,lss.m40,lss.m45,lss.d20,lss.d40,lss.d45,lss.r20,lss.r40,lss.oog20,lss.oog40,lss.ri20,lss.ri40, tdl.rotation_number,tdl.curr_rotation,tdl.shipment_term,string_agg(tdl.exp_arrive_date,',') as discharge_dt,substring(load.voyage_id,1,4)  vessel_name,lss.sailing_dt from lss \r\n" + 
			"													join trans_discharge_load tdl on tdl.book_dtl_id=lss.book_dtl_id \r\n" + 
			"													left join booking_request_detail book on book.book_dtl_id = loading_id --like 'BD%'   \r\n" + 
			"									left join booking_request_header bhdr on bhdr.book_req_id=book.book_req_id   \r\n" + 
			"									left join loading_summary load on load.loading_id = lss.loading_id --like 'LO%'   \r\n" + 
			"									--left join trans_discharge_load trans on stack_usage_id = substring(a.reason, 1,8) and a.reason like 'SU%'\r\n" + 
			"									group by lss.loading_id,lss.voyage_id,lss.book_dtl_id,tdl.rotation_number,tdl.curr_rotation,tdl.shipment_term,tdl.exp_arrive_date,tdl.vessel_name,lss.shipment,lss.pol,lss.pod,lss.fpod,lss.mlo,lss.m20,lss.m40,lss.m45,lss.d20,lss.d40,lss.d45,lss.r20,lss.r40,lss.oog20,lss.oog40,lss.ri20,lss.ri40,lss.sailing_dt ,load.voyage_id \r\n" + 
			"													    \r\n" + 
			"													)  \r\n" + 
			"													,pro as(  \r\n" + 
			"														select surcharge_id,pr.voyage,pr.inv_amount,pr.loading_id_prv,pr.pr_quot_no,q.quotation_no,q.m20,q.m40,q.m45,q.d20,q.d40,q.d45,q.r20,q.r40,q.oog20,q.oog40,q.ri20,q.ri40 from prov_frt_amt_voyage pr  \r\n" + 
			"													join quotation_container_charges q on pr.pr_quot_no =q.quotation_no where surcharge_id ='40010040'  \r\n" + 
			"													)  \r\n" + 
			"													,cal as(  \r\n" + 
			"														select ls.loading_id loading_id,ls.voyage_id voyage_id,ls.shipment shipment_term,ls.book_dtl_id book_dtlId,sum(ls.m20 *pro.m20) as m_20, sum(ls.m40 *pro.m40) as m_40, sum(ls.m45 *pro.m45) as m_45, sum(ls.d20 *pro.d20) as d_20, sum(ls.d40 *pro.d40) as d_40, sum(ls.d45 *pro.d45) as d_45, sum(ls.r20 *pro.r20) as r_20, sum(ls.r40 *pro.r40) as r_40, sum(ls.oog20 *pro.oog20) as oog_20, sum(ls.oog40 *pro.oog40) as oog_40, sum(ls.ri20 *pro.ri20) as ri_20, sum(ls.ri40 *pro.ri40) as ri_40,rotation_number,curr_rotation,discharge_dt,vessel_name,sailing_dt from ls,pro  \r\n" + 
			"														where ls.loading_id = pro.loading_id_prv group by loading_id,voyage_id,ls.shipment,book_dtlId,rotation_number,curr_rotation,discharge_dt,vessel_name,ls.sailing_dt)  \r\n" + 
			"														, pia as (select invoice_no piaInvoice,invoice_dt,LTRIM(description, 'System Invoice Approval ') as roNumber, tc_amount from voyage_provi_alloc where description like 'System Invoice Approval%' )  \r\n" + 
			"													 , a as (  \r\n" + 
			"													 select loading_id,voyage_id,book_dtlId,null slbook_dtl_id,sum(m_20 + m_40 + m_45 + d_20 + d_40 + d_45 + r_20 + r_40 + oog_20 + oog_40 + ri_20 + ri_40) as provision,rotation_number,curr_rotation,discharge_dt,vessel_name,sailing_dt from cal  \r\n" + 
			"						group by loading_id,voyage_id,book_dtlId,slbook_dtl_id,rotation_number,curr_rotation,discharge_dt,vessel_name,sailing_dt)  \r\n" + 
			"													, b as(  \r\n" + 
			"													select  \r\n" + 
			"													loading_id,voyage_id,book_dtlId,null slbook_dtl_id, provision,rotation_number,curr_rotation,sailing_dt,vessel_name,case when null_or_empty(pia.piaInvoice)=false then pia.piaInvoice else 'PIA not generated' end as dischargePIA, case when null_or_empty(ppia.piaInvoice)=false then ppia.piaInvoice else 'PIA not generated' end as currentPIA,COALESCE(pia.tc_amount,null) dischargeTCAmount,to_char(coalesce(pia.invoice_dt),'dd/MM/YYYY') dischargeInvoiceDt,to_char(coalesce(ppia.invoice_dt),'dd/MM/YYYY') currInvoiceDt, COALESCE(ppia.tc_amount,null) currentTCAmount  from a  \r\n" + 
			"						left join pia on pia.roNumber = a.rotation_number  \r\n" + 
			"						left join pia as ppia on ppia.roNumber = a.curr_rotation  \r\n" + 
			"													union  \r\n" + 
			"			 \r\n" + 
			"													select loading_id,voyage_id,book_dtl_Id as book_dtlId,null slbook_dtl_id,0 as provision,rotation_number,curr_rotation,sailing_dt,vessel_name, case when null_or_empty(pia.piaInvoice)=false then pia.piaInvoice else 'PIA not generated' end as dischargePIA, case when null_or_empty(ppia.piaInvoice)=false then ppia.piaInvoice else 'PIA not generated' end as currentPIA,COALESCE(pia.tc_amount,null) dischargeTCAmount,to_char(coalesce(pia.invoice_dt),'dd/MM/YYYY') dischargeInvoiceDt,to_char(coalesce(ppia.invoice_dt),'dd/MM/YYYY') currInvoiceDt,COALESCE(ppia.tc_amount,null) currentTCAmount from ls  \r\n" + 
			"						left join pia on pia.roNumber = rotation_number  \r\n" + 
			"						left join pia as ppia on ppia.roNumber = curr_rotation  \r\n" + 
			"						where loading_id not in(select loading_id from a) group by loading_id,voyage_id,book_dtlId,rotation_number,curr_rotation,provision,discharge_dt,vessel_name,pia.piaInvoice ,ppia.piaInvoice,pia.tc_amount,ppia.tc_amount,pia.invoice_dt,ppia.invoice_dt,sailing_dt \r\n" + 
			"													    \r\n" + 
			"													)  \r\n" + 
			"													select loading_id,voyage_id,book_dtlId as flbook_dtl_id,null:: character varying as slbook_dtl_id,rotation_number,curr_rotation,'CYFO':: character varying as shipment_term ,case when (provision <> 0 or  provision != null) then provision else (select sum(load_laden_20 + load_laden_40 +  load_empty_20 + load_empty_40 + discharge_laden_20 + discharge_laden_40 +  discharge_empty_20 + discharge_empty_40) from fn_invoice_approval(curr_rotation,'MARSALINER') where loading_id = book_dtlId) end as provision,to_char(coalesce(b.sailing_dt),'dd/MM/YYYY') as discharge_dt,vessel_name, case when null_or_empty(pia.piaInvoice)=false then pia.piaInvoice else 'PIA not generated' end as dischargePIA, case when null_or_empty(ppia.piaInvoice)=false then ppia.piaInvoice else 'PIA not generated' end as currentPIA,COALESCE(pia.tc_amount,null) dischargeTCAmount,to_char(coalesce(pia.invoice_dt),'dd/MM/YYYY') dischargeInvoiceDt,to_char(coalesce(ppia.invoice_dt),'dd/MM/YYYY') currInvoiceDt,COALESCE(ppia.tc_amount,null) currentTCAmount from b  \r\n" + 
			"						left join pia on pia.roNumber = rotation_number  \r\n" + 
			"						left join pia as ppia on ppia.roNumber = curr_rotation  \r\n" + 
			"						)tt  \r\n" + 
			"													    \r\n" + 
			"													    \r\n" + 
			"													UNION  \r\n" + 
			"													select * from (with lsss as (  \r\n" + 
			"													select distinct loading_id,book_dtl_id,shipment,voyage_id,pol,pod,fpod,mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,sailing_dt from loading_summary where shipment like 'FI%' and null_or_empty(approved_by)=false and flag in('0','1') and loading_id in (select loading_id_prv from prov_frt_amt_voyage) and book_dtl_id in (select book_dtl_id from trans_discharge_load ) )  \r\n" + 
			"													,ls as(  \r\n" + 
			"													select distinct loading_id,lsss.book_dtl_id,shipment,voyage_id,pol,pod,fpod,lsss.mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40, tdl.rotation_number,tdl.curr_rotation,tdl.shipment_term,string_agg(tdl.exp_arrive_date,',') as discharge_dt,tdl.vessel_name vessel_name , sailing_dt from lsss join trans_discharge_load tdl on tdl.book_dtl_id=lsss.book_dtl_id group by loading_id,voyage_id,lsss.book_dtl_id,tdl.rotation_number,tdl.curr_rotation,tdl.shipment_term,tdl.exp_arrive_date,tdl.vessel_name,shipment,pol,pod,fpod,lsss.mlo,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,lsss.sailing_dt \r\n" + 
			"													    \r\n" + 
			"													)  \r\n" + 
			"													,pro as(  \r\n" + 
			"														select surcharge_id,pr.voyage,pr.inv_amount,pr.loading_id_prv,pr.pr_quot_no,q.quotation_no,q.m20,q.m40,q.m45,q.d20,q.d40,q.d45,q.r20,q.r40,q.oog20,q.oog40,q.ri20,q.ri40 from prov_frt_amt_voyage pr  \r\n" + 
			"													join quotation_container_charges q on pr.pr_quot_no =q.quotation_no where surcharge_id ='40010040'  \r\n" + 
			"													)  \r\n" + 
			"													,cal as(  \r\n" + 
			"														select ls.loading_id loading_id,ls.voyage_id voyage_id,ls.shipment shipment_term,ls.book_dtl_id book_dtlId,sum(ls.m20 *pro.m20) as m_20, sum(ls.m40 *pro.m40) as m_40, sum(ls.m45 *pro.m45) as m_45, sum(ls.d20 *pro.d20) as d_20, sum(ls.d40 *pro.d40) as d_40, sum(ls.d45 *pro.d45) as d_45, sum(ls.r20 *pro.r20) as r_20, sum(ls.r40 *pro.r40) as r_40, sum(ls.oog20 *pro.oog20) as oog_20, sum(ls.oog40 *pro.oog40) as oog_40, sum(ls.ri20 *pro.ri20) as ri_20, sum(ls.ri40 *pro.ri40) as ri_40,rotation_number,curr_rotation,discharge_dt,vessel_name,sailing_dt from ls,pro  \r\n" + 
			"														where ls.loading_id = pro.loading_id_prv group by loading_id,voyage_id,ls.shipment,book_dtlId,rotation_number,curr_rotation,discharge_dt,vessel_name,ls.sailing_dt)  \r\n" + 
			"													, pia as (select invoice_no piaInvoice,invoice_dt,LTRIM(description, 'System Invoice Approval ') as roNumber, tc_amount from voyage_provi_alloc where description like 'System Invoice Approval%' )  \r\n" + 
			"													 , a as (  \r\n" + 
			"													 select loading_id,voyage_id,book_dtlId,null slbook_dtl_id,sum(m_20 + m_40 + m_45 + d_20 + d_40 + d_45 + r_20 + r_40 + oog_20 + oog_40 + ri_20 + ri_40) as provision,rotation_number,curr_rotation,sailing_dt,vessel_name from cal group by loading_id,voyage_id,book_dtlId,slbook_dtl_id,rotation_number,curr_rotation,discharge_dt,vessel_name,cal.sailing_dt)  \r\n" + 
			"													, b as(  \r\n" + 
			"													select  \r\n" + 
			"													loading_id,voyage_id,book_dtlId,null slbook_dtl_id, provision,rotation_number,curr_rotation,sailing_dt,vessel_name,case when null_or_empty(pia.piaInvoice)=false then pia.piaInvoice else 'PIA not generated' end as dischargePIA, case when null_or_empty(ppia.piaInvoice)=false then ppia.piaInvoice else 'PIA not generated' end as currentPIA,COALESCE(pia.tc_amount,null) dischargeTCAmount,to_char(coalesce(pia.invoice_dt),'dd/MM/YYYY') dischargeInvoiceDt,to_char(coalesce(ppia.invoice_dt),'dd/MM/YYYY') currInvoiceDt, COALESCE(ppia.tc_amount,null) currentTCAmount  from a  \r\n" + 
			"						left join pia on pia.roNumber = a.rotation_number  \r\n" + 
			"						left join pia as ppia on ppia.roNumber = a.curr_rotation  \r\n" + 
			"													union select loading_id,voyage_id,book_dtl_Id as book_dtlId,null slbook_dtl_id,0 as provision,rotation_number,curr_rotation,sailing_dt,vessel_name, case when null_or_empty(pia.piaInvoice)=false then pia.piaInvoice else 'PIA not generated' end as dischargePIA, case when null_or_empty(ppia.piaInvoice)=false then ppia.piaInvoice else 'PIA not generated' end as currentPIA,COALESCE(pia.tc_amount,null) dischargeTCAmount,to_char(coalesce(pia.invoice_dt),'dd/MM/YYYY') dischargeInvoiceDt,to_char(coalesce(ppia.invoice_dt),'dd/MM/YYYY') currInvoiceDt,COALESCE(ppia.tc_amount,null) currentTCAmount--,to_char(coalesce(sailing_dt),'dd/MM/YYYY') as discharge_dt  \r\n" + 
			"													from ls  \r\n" + 
			"						left join pia on pia.roNumber = rotation_number  \r\n" + 
			"						left join pia as ppia on ppia.roNumber = curr_rotation  \r\n" + 
			"						where loading_id not in(select loading_id from a) group by loading_id,voyage_id,book_dtlId,rotation_number,curr_rotation,provision,discharge_dt,vessel_name,pia.piaInvoice ,ppia.piaInvoice,pia.tc_amount,ppia.tc_amount,pia.invoice_dt,ppia.invoice_dt,ls.sailing_dt \r\n" + 
			"													    \r\n" + 
			"													)  \r\n" + 
			"													select loading_id,voyage_id,book_dtlId as flbook_dtl_id,null:: character varying as slbook_dtl_id,rotation_number,curr_rotation,'FICY':: character varying as shipment_term ,case when provision <> 0 then provision else (select sum(load_laden_20 + load_laden_40 +  load_empty_20 + load_empty_40 + discharge_laden_20 + discharge_laden_40 +  discharge_empty_20 + discharge_empty_40) from fn_invoice_approval(curr_rotation,'MARSALINER') where loading_id = book_dtlId) end as provision,to_char(coalesce(sailing_dt),'dd/MM/YYYY') as discharge_dt,vessel_name, case when null_or_empty(pia.piaInvoice)=false then pia.piaInvoice else 'PIA not generated' end as dischargePIA, case when null_or_empty(ppia.piaInvoice)=false then ppia.piaInvoice else 'PIA not generated' end as currentPIA,COALESCE(pia.tc_amount,null) dischargeTCAmount,to_char(coalesce(pia.invoice_dt),'dd/MM/YYYY') dischargeInvoiceDt,to_char(coalesce(ppia.invoice_dt),'dd/MM/YYYY') currInvoiceDt,COALESCE(ppia.tc_amount,null) currentTCAmount from b  \r\n" + 
			"						left join pia on pia.roNumber = rotation_number  \r\n" + 
			"						left join pia as ppia on ppia.roNumber = curr_rotation  \r\n" + 
			"						  \r\n" + 
			"						)ttt  \r\n" + 
			"										   \r\n" + 
			"										UNION  \r\n" + 
			"										select * from (with  pia as (select invoice_no piaInvoice,invoice_dt,LTRIM(description, 'System Invoice Approval ') as roNumber, tc_amount from voyage_provi_alloc where description like 'System Invoice Approval%' )    ,stack as(  \r\n" + 
			"										select distinct s.stack_usage_id loading_id,tdl.agent_voyage_number voyage_id,null as flbook_dtl_id, null as slbok_dtl_id,tdl.rotation_number rotation_number, tdl.curr_rotation curr_rotation,tdl.shipment_term shipment_term,((si.D20*si.D20RATE)+(si.D40*si.D40RATE)+(si.D45*si.D45RATE)+(si.M20*si.M20RATE)+(si.M40*si.M40RATE)+(si.M45*si.M45RATE)+(si.R20*(si.R20RATE)) +(si.R40*(si.R40RATE))+(si.OOG20*(si.oog20rate))  \r\n" + 
			"										 +(si.OOG40*(si.oog40rate))+(si.RI20*(si.RI20RATE))) provision,tdl.exp_arrive_date as discharge_dt,tdl.vessel_name vessel_name,case when null_or_empty(pia.piaInvoice)=false then pia.piaInvoice else 'PIA not generated' end as dischargePIA, case when null_or_empty(ppia.piaInvoice)=false then ppia.piaInvoice else 'PIA not generated' end as currentPIA,COALESCE(pia.tc_amount,null) dischargeTCAmount,to_char(coalesce(pia.invoice_dt),'dd/MM/YYYY') dischargeInvoiceDt,to_char(coalesce(ppia.invoice_dt),'dd/MM/YYYY') currInvoiceDt,COALESCE(ppia.tc_amount,null) currentTCAmount from stack_usage s  \r\n" + 
			"										left join trans_discharge_load tdl on s.stack_usage_id=tdl.stack_usage_id  \r\n" + 
			"										left join VW_STACK_INVOICE si on si.stack_usage_id = s.stack_usage_id  \r\n" + 
			"										left join pia on pia.roNumber = rotation_number  \r\n" + 
			"										left join pia as ppia on ppia.roNumber = curr_rotation  \r\n" + 
			"										 where tdl.line_code='MARSALINER' and  \r\n" + 
			"										  null_or_empty(s.approved_by)=false and null_or_empty(s.stack_invoice_id)=true and null_or_empty(tdl.reversed)=true and shipment_term like any(array['%STACKUSAGE%']) and stack_usage='Y'  \r\n" + 
			"										 group by loading_id,vessel_name,rotation_number,curr_rotation,shipment_term,voyage_id,si.D20,si.D20RATE,si.D40,si.D40RATE,si.D45,si.D45RATE,si.M20,si.M20RATE,si.M40,si.M40RATE,si.M45,si.M45RATE,si.R20,si.R20RATE,si.R40,si.R40RATE,si.OOG20,si.oog20rate,si.OOG40,si.oog40rate,si.RI20,si.RI20RATE,si.RI40,si.RI40RATE,si.IMCO_20,si.IMCO_20RATE,si.IMCO_40,si.IMCO_40RATE,tdl.line_code,pia.piaInvoice ,ppia.piaInvoice,pia.tc_amount,ppia.tc_amount,pia.invoice_dt,ppia.invoice_dt,tdl.exp_arrive_date)  \r\n" + 
			"										,stack1 as(  \r\n" + 
			"										select distinct loading_id,null voyage_id,null as flbook_dtl_id, null as slbok_dtl_id,voyage_id as rotation_number,null curr_rotation,'STACKUSAGE':: character varying as shipment_term,case when provision <> 0 then provision else (select sum(load_laden_20 + load_laden_40 +  load_empty_20 + load_empty_40 + discharge_laden_20 + discharge_laden_40 +  discharge_empty_20 + discharge_empty_40) from fn_invoice_approval(rotation_number,'MARSALINER') where provision <> 0 and loading_id = loading_id) end as provision,discharge_dt,vessel_name from stack)  \r\n" + 
			"										select * from stack)tttt;\r\n" ;
		
	public static String GET_DETAIL_SUPPLIER_EXRATE_CHECK = "select vendor_exg_rate from vendor_master where (upper(vendor_active)='Y' and null_or_empty(vendor_active) =false) and acct_head_code=? ";

	public static String GET_DETAIL_SUPPLIER_CURRENCY_CHECK = "select vendor_curr_code from vendor_master where (upper(vendor_active)='Y' and null_or_empty(vendor_active) =false) and acct_head_code=? ";
		
	public static String without_accurals_fifo="select count(*) from loading_summary where null_or_empty(shipment)=true and pod in(select distinct port from without_accruals_gfs) and loading_id in( " + 
					" select distinct loading_summary.loading_id  from loading_summary ls " + 
					"	inner join booking_request_detail on booking_request_detail.book_dtl_id =ls.book_dtl_id " + 
					"	inner join transhipment_request_detail on transhipment_request_detail.transhipment_dtl_id =booking_request_detail.transhipment_dtl_id " + 
					"	left join loading_summary on transhipment_request_detail.booking_req_dtl_id =loading_summary.book_dtl_id " + 
					"	left join bill_of_lading_hdr  on loading_summary.loading_id =loading_no " + 
					"	left join singleinvoice_bl_dtl  on singleinvoice_bl_dtl.bl_no =bill_of_lading_hdr.bl_no  " + 
					"	left join singleinvoice_hdr  on singleinvoice_bl_dtl.invoice_no =singleinvoice_hdr.invoice_no  " + 
					"	left join mlo_master  on mlo_master.mlo_code =loading_summary.mlo   " + 
					"	left join transhipment_request_header on transhipment_request_header.book_req_id = transhipment_request_detail.book_req_id " + 
					" where ls.loading_id in(?) and  ls.flag::int>=2) ";

}
