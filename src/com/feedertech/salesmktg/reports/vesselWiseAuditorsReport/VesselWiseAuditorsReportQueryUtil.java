package com.feedertech.salesmktg.reports.vesselWiseAuditorsReport;

public class VesselWiseAuditorsReportQueryUtil {

	public static String SLOT_ACT = "select mlo_CODE,mlo_NAME  from mlo_master where SLOT_TYPE='Y' order by mlo_name";
	public static String GET_PORT = "select  distinct port_code portCode,port_sequence portseq from voyage_port ,port_master   where voyage_id=? and port_code=FROM_PORT_ID ORDER BY port_sequence";

	public static String loadingQuery = "select   l.pol,l.pod,l.fpod, simcompanyname(l.mlo) mlo, SIMCOMPANYNAME(l.SLOT_CODE) slotcode,"
			+ "QUOTATION_NO, sd.INVOICE_NO, b.bl_no,loading_no,VOYAGE_id,sh.TOTAL,sh.QUOTATION_NO "
			+ "from loading l, bill_of_lading_hdr b,SINGLEINVOICE_BL_DTL sd, "
			+ "SINGLEINVOICE_HDR sh where loading_id=loading_no and b.bl_no = sd.bl_no " + "and sd.INVOICE_NO = sh.INVOICE_NO and ";

	public static String surchargeQuery = "select distinct sur_id, sm.sur_name,sm.sur_no from INVOICE_CON_DTL,"
			+ "surcharge_master sm where SUR_ID=SUR_CODE and INVOICE_NO= ? ";

	public static String containersQuery = "select CONTAINER_TYPE_ID,CONTAINER_TYPE from container_type order by CONTAINER_TYPE_ID ";
	
	public static String GET_SUBMIT_DATA = /* "SELECT VOYAGE_ID voyage,LOADING_NO ,POL pol,POD pod,FPOD fpod,MLO mlo,SLOTCODE slotac,INVOICE_NO invoiceNo,BL_NO,QUOTATION_NO quotation, "
			+ "			SUR_NAME surcharge,TOTAL invoiceAmt,coalesce(M20QTY,0) m20qty,coalesce(M40QTY,0) m40qty,coalesce(M45QTY,0) m45qty,coalesce(D20QTY,0) d20qty,coalesce(D40QTY,0) d40qty, "
			+ "			 coalesce(R20QTY,0) r20qty,coalesce(R40QTY,0) r40qty,coalesce(OOG20QTY,0) OOG20qty,coalesce(OOG40QTY,0) OOG40qty,coalesce(RI20QTY,0) ri20qty,coalesce(RI40QTY,0) ri40qty,coalesce(SUMQTY,0) sumqty, "
			+ "			 TO_CHAR(SAILING_DT,'MM/DD/YYYY') sailingdate,coalesce(REV,0) as rev, "
			+ "			 TO_CHAR(VALID_FROM,'MM/DD/YYYY') validfrom, TO_CHAR(VALID_TILL,'MM/DD/YYYY') validtill,coalesce(RATED20,0) d20rate ,coalesce(RATED40,0) d40rate,coalesce(RATEM20,0) m20rate,coalesce(RATEM40,0) m40rate, "
			+ "			 coalesce(RATER20,0) r20rate,coalesce(RATER40,0) r40rate, "
			+ "			coalesce(RATEOOG20,0) oog20rate,coalesce(RATEOOG40,0) oog40rate,coalesce(RATERI20,0) ri20rate,coalesce(RATERI40,0) ri40rate, "
			+ "			QUOTATIONTYPE quotationtype,SECTOR sector,TO_CHAR(QUOTATION_DT,'MM/DD/YYYY')  quotationdt,coalesce(OOG40QTY,0) OOG40qty,coalesce(imco_20qty,0) imco20qty,coalesce(imco_40qty,0) imco40qty,coalesce(flexi20qty,0) flexi20qty,coalesce(flexi40qty,0) flexi40qty, "
			+ "	coalesce(debitnote_no,'-') debitInvoice,coalesce(debit_amount,0) debitAmount, "
			+ "	coalesce(creditnote_no,'-') creditInvoice,coalesce(credit_amount,0) creditAmount,coalesce(phc_invoice_no,'-') phcInvoice,coalesce(phc_amount,0) phcAmount, "
			+ "	coalesce(rateimco5120,0) imco5120rate,coalesce(rateimco5140,0) imco5140rate,coalesce(rateimco20,0) imco20rate,coalesce(rateimco40,0) imco40rate, "
			+ "	coalesce(mi20qty,0) mi20qty,coalesce(mi40qty,0) mi40qty,coalesce(di20qty,0) di20qty,coalesce(di40qty,0) di40qty FROM "
			+ "			VW_VESSEL_WISE_AUDI_SUB_REPORT where VOYAGE_ID is not null";
	*/
	
	" select voyage_id voyage,pol,pod,fpod,get_company(slot) slotac,mlo as customer ,get_company(mlo) mlo,to_char(sailing_dt,'dd/mm/YYYY') sailingdate,invoice_no invoiceNo,"
	+ " ladenteus,emptyteus,quotation_no quotation,sur_id,sur_name surcharge,empty_rate emptyrate,laden_rate ladenrate,laden_20 d20qty,laden_40 d40qty,laden_45 d45qty,empty_20 m20qty,empty_40 m40qty,empty_45 m45qty,"
	+ "    m20 m20rate,m40 m40rate,m45 m45rate,d20 d20rate,d40 d40rate,d45 d45rate,creditnote_no creditInvoice,coalesce(credit_amount,0) creditAmount,debitnote_no debitInvoice,coalesce(debit_amount,0) debitAmount,empty_rate+laden_rate rev,TOTAL invoiceAmt from vessel_wise_audi_exexcel_report   where VOYAGE_ID is not null";
	
	public static String GET_INVOICE_REC_DATA =/*"SELECT VOYAGE_ID voyage,LOADING_NO ,POL pol,POD pod,FPOD fpod,MLO mlo,SLOTCODE slotac,INVOICE_NO invoiceNo,BL_NO,QUOTATION_NO quotation, "
			+ "			SUR_NAME surcharge,coalesce(TOTAL,0) invoiceAmt,coalesce(M20QTY,0) m20qty,coalesce(M40QTY,0) m40qty,coalesce(M45QTY,0) m45qty,coalesce(D20QTY,0) d20qty,coalesce(D40QTY,0) d40qty, "
			+ "			 coalesce(R20QTY,0) r20qty,coalesce(R40QTY,0) r40qty,coalesce(OOG20QTY,0) OOG20qty,coalesce(OOG40QTY,0) OOG40qty,coalesce(RI20QTY,0) ri20qty,coalesce(RI40QTY,0) ri40qty,coalesce(SUMQTY,0) sumqty, "
			+ "			 TO_CHAR(SAILING_DT,'MM/DD/YYYY') sailingdate,coalesce(REV,0) as rev, "
			+ "			 TO_CHAR(VALID_FROM,'MM/DD/YYYY') validfrom, TO_CHAR(VALID_TILL,'MM/DD/YYYY') validtill,coalesce(RATED20,0) d20rate ,coalesce(RATED40,0) d40rate,coalesce(RATEM20,0) m20rate,coalesce(RATEM40,0) m40rate, "
			+ "			 coalesce(RATER20,0) r20rate,coalesce(RATER40,0) r40rate, "
			+ "			coalesce(RATEOOG20,0) oog20rate,coalesce(RATEOOG40,0) oog40rate,coalesce(RATERI20,0) ri20rate,coalesce(RATERI40,0) ri40rate, "
			+ "			QUOTATIONTYPE quotationtype,SECTOR sector,TO_CHAR(QUOTATION_DT,'MM/DD/YYYY')  quotationdt,coalesce(OOG40QTY,0) OOG40qty,coalesce(imco_20qty,0) imco20qty,coalesce(imco_40qty,0) imco40qty,coalesce(flexi20qty,0) flexi20qty,coalesce(flexi40qty,0) flexi40qty, "
			+ "	coalesce(debitnote_no,'-') debitInvoice,coalesce(debit_amount,0) debitAmount, "
			+ "	coalesce(creditnote_no,'-') creditInvoice,coalesce(credit_amount,0) creditAmount,coalesce(phc_invoice_no,'-') phcInvoice,coalesce(phc_amount,0) phcAmount, "
			+ "	coalesce(rateimco5120,0) imco5120rate,coalesce(rateimco5140,0) imco5140rate,coalesce(rateimco20,0) imco20rate,coalesce(rateimco40,0) imco40rate, "
			+ "	coalesce(mi20qty,0) mi20qty,coalesce(mi40qty,0) mi40qty,coalesce(di20qty,0) di20qty,coalesce(di40qty,0) di40qty FROM "
			+ "			VW_VESSEL_WISE_AUDI_INV_REC_REPORT where VOYAGE_ID is not null";
*/
			
			"select voyage_id voyage,pol,pod,fpod,get_company(slot_code) slotac,mlo as customer ,get_company(mlo) mlo,to_char(sailing_dt,'dd/mm/YYYY') sailingdate,invoice_no invoiceNo, "
			+ "			 ladenteus,emptyteus,quotation_no quotation,sur_id,sur_name surcharge,null_or_empty(empty_rate,0) emptyrate,null_or_empty(laden_rate,0) ladenrate, d20qty, d40qty, d45qty, m20qty, m40qty, m45qty, "
			+ "			   null_or_empty(m20,0) m20rate,null_or_empty(m40,0) m40rate,null_or_empty(m45,0) m45rate,null_or_empty(d20,0) d20rate,null_or_empty(d40,0) d40rate,null_or_empty(d45,0) d45rate,creditnote_no creditInvoice,coalesce(credit_amount,0) creditAmount,debitnote_no debitInvoice,coalesce(debit_amount,0) debitAmount,null_or_empty(empty_rate,0)+null_or_empty(laden_rate,0) rev,null_or_empty(TOTAL,0) invoiceAmt from vessel_wise_audi_inv_con_excel_report   where VOYAGE_ID is not null  ";

	public static String QtyRateDataPivot1 = "select RI20_qty,RI20_rate,M20_qty,M20_rate,M40_qty,M40_rate,M45_qty,M45_rate,D20_qty,D20_rate,D40_qty,D40_rate,D45_qty,D45_rate,R20_qty,R20_rate,R40_qty,R40_rate,OOG20_qty,OOG20_rate,OOG40_qty,OOG40_rate,RI40_qty,RI40_rate,(RI20_qty*RI20_rate)+(M20_qty*M20_rate)+(M40_qty*M40_rate)+(M45_qty*M45_rate)+(D20_qty*D20_rate)+(D40_qty*D40_rate)+(D45_qty*D45_rate)+(R20_qty*R20_rate)+(R40_qty*R40_rate)+(OOG20_qty*OOG20_rate)+(OOG40_qty*OOG40_rate)+(RI40_qty*RI40_rate) as rev,(RI20_qty*1)+(M20_qty*1)+(M40_qty*2)+(M45_qty*2)+(D20_qty*1)+(D40_qty*2)+(D45_qty*2)+(R20_qty*1)+(R40_qty*2)+(OOG20_qty*1)+(OOG40_qty*2)+(RI40_qty*2) as sumqty from (select * from ("
			+ "  select QTY,Rate,A.Container_Type from (select CASE WHEN ( sum(QTY) is not null OR  sum(QTY) <> '') "
			+ "  then sum(QTY) ELSE  0 End qty,CONTAINER_TYPE_ID,container_type from container_type t  left  join "
			+ "  (select * from  invoice_con_dtl where INVOICE_NO=? and sur_id=?)i   on  t.CONTAINER_TYPE_ID=i.CONTAINER_ID "
			+ "  group by t.CONTAINER_TYPE_ID,container_type )A, ( select  CASE WHEN ( sum(r.Rate) is not null OR  sum(r.Rate) <> '')"
			+ "  then sum(r.Rate) ELSE  0 End Rate,t.CONTAINER_TYPE_ID, t.container_type from  container_type t left   "
			+ "  		join (select qpp.QUOTATION_NO,qc.SURCHARGE_ID,container_type_id,coalesce(rate,0) as rate,QPP.POL,QPP.POD from "
			+ "     quotation_charges qc,quotation_port_pair qpp where qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID "
			+ "      and qpp.quotation_no=? and qpp.POL =? AND qpp.POD =? and qc.SURCHARGE_ID=? )  r  "
			+ "      on t.container_type_id = r.container_type_id group by t.CONTAINER_TYPE_ID,container_type)B where "
			+ "     A.container_type_id=B.container_type_id order by A.container_type_id) t PIVOT(sum(QTY)as qty,sum(Rate) as rate"
			+ "   FOR Container_Type IN ('RI20' as RI20,'M20' as M20,'M40' as M40,'M45' as M45,'D20' as D20,'D40' as D40,  'D45'  as D45,'R20'  as R20,'R40'  as R40,'OOG20'  as OOG20,'OOG40'  as OOG40,'RI40'  as RI40))) ";

	public static String QtyRateDataPivot = " select RI20_qty,RI20_rate,M20_qty,M20_rate,M40_qty,M40_rate,M45_qty,M45_rate,D20_qty,D20_rate,D40_qty,D40_rate "
			+ " ,D45_qty,D45_rate,R20_qty,R20_rate,R40_qty,R40_rate,OOG20_qty,OOG20_rate,OOG40_qty,OOG40_rate,RI40_qty,RI40_rate,"
			+ " (RI20_qty*RI20_rate)+(M20_qty*M20_rate)+(M40_qty*M40_rate)+(M45_qty*M45_rate)+(D20_qty*D20_rate)+(D40_qty*D40_rate"
			+ " )+(D45_qty*D45_rate)+(R20_qty*R20_rate)+(R40_qty*R40_rate)+(OOG20_qty*OOG20_rate)+(OOG40_qty*OOG40_rate)+(RI40_qty*RI40_rate) as rev,"
			+ " (RI20_qty*1)+(M20_qty*1)+(M40_qty*2)+(M45_qty*2)+(D20_qty*1)+(D40_qty*2)+(D45_qty*2)+(R20_qty*1)+(R40_qty*2)+(OOG20_qty*1)+"
			+ " (OOG40_qty*2)+(RI40_qty*2) as sumqty"
			+ " from ( "
			+ "  select * from ("
			+ "   select QTY,Rate,Container_Type from ("
			+ "   select CASE WHEN ( sum(QTY) is not null OR  sum(QTY) <> '') then sum(QTY) ELSE  0 End qty ,CASE WHEN ( sum(r.Rate) is not null OR "
			+ "  sum(r.Rate) <> '')"
			+ " then sum(r.Rate) ELSE  0 End Rate,t.CONTAINER_TYPE_ID, t.container_type"
			+ "  from container_type t"
			+ "    left   "
			+ " 		join (select * from  invoice_con_dtl where INVOICE_NO=? and sur_id=?) i  on "
			+ " "
			+ " t.CONTAINER_TYPE_ID=i.CONTAINER_ID "
			+ "  left  "
			+ " 		join (select qpp.QUOTATION_NO,qc.SURCHARGE_ID,container_type_id,coalesce(rate,0) as rate,QPP.POL,QPP.POD from"
			+ "   quotation_charges qc,quotation_port_pair qpp where qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID "
			+ "   and qpp.quotation_no=? and qpp.POL =? AND qpp.POD =? and qc.SURCHARGE_ID=?)  r  "
			+ "   on t.container_type_id = r.container_type_id  group by t.CONTAINER_TYPE_ID,container_type)) t PIVOT(sum(QTY)as qty,sum(Rate) as rate"
			+ " FOR Container_Type IN ('RI20' as RI20,'M20' as M20,'M40' as M40,'M45' as M45,'D20' as D20,'D40' as D40,"
			+ " 'D45'  as D45,'R20'  as R20,'R40'  as R40,'OOG20'  as OOG20,'OOG40'  as OOG40,'RI40'  as RI40)))";

	public static String QuotationSurchrge1 = "select DISTINCT INVOICE_NO ,QUOTATION_NO,SUR_ID,SUR_NO,SUR_NAME from (select * from INVOICE_CON_DTL where INVOICE_NO=?) IC"
			+ " RIGHT OUTER JOIN (SELECT * FROM VBL_QT_DTLSNONSIMATECH WHERE QUOTATION_NO=?)  VD"
			+ " ON IC.SUR_ID = VD.SUR_N0 "
			+ " left join SURCHARGE_MASTER S ON S.SUR_CODE =VD.SUR_N0";

	public static String QuotationSurchrge = "SELECT distinct rate,QUOTATION_No,SUR AS SUR_NO, (SELECT SUR_NO FROM SURCHARGE_MASTER WHERE SUR_CODE =SUR) AS SUR_ID,"
			+ " (SELECT SUR_NAME FROM  SURCHARGE_MASTER  WHERE SUR_CODE =SUR) AS SUR_NAME,INVOICE_NO FROM "
			+ " (SELECT DISTINCT INVOICE_NO, VD.SUR_N0 AS SUR,VD.QUOTATION_NO,rate"
			+ " from (select sum(qty*rate)   rate,INVOICE_NO,sur_id from invoice_con_dtl group by INVOICE_NO,sur_id) IC RIGHT OUTER JOIN "
			+ " (SELECT * FROM VBL_QT_DTLSNONSIMATECH WHERE QUOTATION_NO=?)  VD" + " ON IC.SUR_ID = VD.SUR_N0 AND  INVOICE_NO=?) QUOTE ";

	public static String LoadingAmount = "select coalesce((select invoice_no from   phc_AMOUNT_frightmaifest  where loading_no=?),'-') invoice_no,"
			+ " coalesce((select invoice_amt from   phc_AMOUNT_frightmaifest  where loading_no=?),0.0) invoice_amt,"
			+ " coalesce((select DEBITNOTE_NO from DEBITNOTE_AMTUSD_FRIGHTMAIFEST where loading_no=?),'-') DEBITNOTE_NO,"
			+ " coalesce((select DEBITNOTE_AMOUNTUSD from DEBITNOTE_AMTUSD_FRIGHTMAIFEST where loading_no=?),0.0) DEBITNOTE_AMOUNTUSD,"
			+ " SIMFreightManifestaMT(?) oogAmt,"
			+ " coalesce((select  OOG_SLOT_LOSS from VIEW_FINAL_LOADING_hdr where  loading_id= ?),0.0) OOG_SLOT_LOSS,"
			+ " coalesce((select  REMARKS from VIEW_FINAL_LOADING_hdr where  loading_id= ?),'-') REMARKS,"
			+ " (select  SAILING_DT from VIEW_FINAL_LOADING_hdr where  loading_id= ?) SAILING_DT" + " from dual";

	public static String creditQuery = "select cn.creditnote_no,to_char(CREDITNOTE_DATE, 'dd/mm/yyyy'), buss.MLO_NAME, "
			+ " CREDITNOTE_INVOICE_NO,approve_status,c.location,CREDITNOTE_AMOUNT ,CREDITNOTE_AMOUNTUSD " + " from account_head_master f, "
			+ " creditnote_temp_hdr cn, CREDITNOTE_TEMP_DTL  CND, mlo_master buss,company_master c "
			+ " where buss.acct_head_code=cn.creditnote_account_head and creditnote_invoice_no=? "
			+ " and CND.creditnote_account_head=f.Acct_Head_Code and f.Acct_head_code=? "
			+ " and c.company_code=cn.company_code AND CN.creditnote_no=CND.creditnote_no   order by f.Acct_Head_Name desc ";

	public static String InvoiceAmountQuery = "select Amount_usd from singleinvoice_dtl " + "  where   " + "  particulars=?  and  INVOICE_NO=?";

	public static String QtyRateWithoutQuotation = "select RI20_qty,RI20_rate,M20_qty,M20_rate,M40_qty,M40_rate,M45_qty,M45_rate,D20_qty,D20_rate,D40_qty,D40_rate"
			+ " ,D45_qty,D45_rate,R20_qty,R20_rate,R40_qty,R40_rate,OOG20_qty,OOG20_rate,OOG40_qty,OOG40_rate,RI40_qty,RI40_rate,"
			+

			" (RI20_qty*RI20_rate)+(M20_qty*M20_rate)+(M40_qty*M40_rate)+(M45_qty*M45_rate)+(D20_qty*D20_rate)+(D40_qty*D40_rate"
			+ " )+(D45_qty*D45_rate)+(R20_qty*R20_rate)+(R40_qty*R40_rate)+(OOG20_qty*OOG20_rate)+(OOG40_qty*OOG40_rate)+(RI40_qty*RI40_rate) as rev,"
			+ " (RI20_qty*1)+(M20_qty*1)+(M40_qty*2)+(M45_qty*2)+(D20_qty*1)+(D40_qty*2)+(D45_qty*2)+(R20_qty*1)+(R40_qty*2)+(OOG20_qty*1)+(OOG40_qty*2)+(RI40_qty*2) as sumqty"
			+

			" from ("
			+ " select * from (select Quantity,Rate,Container_Type from (select CASE WHEN ( sum(Quantity) is not null OR  sum(Quantity) <> '')"
			+ " then sum(Quantity) ELSE  0 End Quantity,t.CONTAINER_TYPE_ID,container_type,Sum(0) rate  from container_type t left join  loading_container_type lt"
			+ " on t.container_type_id=lt.container_type_id and lt.loading_id=? group by t.CONTAINER_TYPE_ID,container_type  order by t.container_type_id) )t"
			+ " PIVOT(sum(Quantity)as qty,sum(Rate) as rate"
			+ " FOR Container_Type IN ('RI20' as RI20,'M20' as M20,'M40' as M40,'M45' as M45,'D20' as D20,'D40' as D40,"
			+ " 'D45'  as D45,'R20'  as R20,'R40'  as R40,'OOG20'  as OOG20,'OOG40'  as OOG40,'RI40'  as RI40)))";

	public static String GET_QUOTATION_CHARGES_DATA_old = "SELECT surcharge_id,M20,M40,M45,case when surcharge_id not in ('SC0003','SC0004','SC0006') THEN D20 ELSE 0.0 END D20, "
			+ "case when surcharge_id not in ('SC0003','SC0004','SC0006') THEN D40 ELSE 0.0 END D40, "
			+ "case when surcharge_id not in ('SC0003','SC0004','SC0006') THEN D45 ELSE 0.0 END D45, "
			+ "case when surcharge_id in ('SC0003') THEN  (select sum(D20) from QUOTATION_CONTAINER_CHARGES "
			+ "where QUOTATION_NO=? AND SURCHARGE_ID IN ('SC0001','SC0003')) ELSE 0.0 END R20, "
			+ "case when surcharge_id in ('SC0003') THEN  (select sum(D40) from QUOTATION_CONTAINER_CHARGES "
			+ "where QUOTATION_NO=? AND SURCHARGE_ID IN ('SC0001','SC0003')) ELSE 0.0 END R40, "
			+ "case when surcharge_id in ('SC0004') THEN (select sum(D40) from QUOTATION_CONTAINER_CHARGES "
			+ "where QUOTATION_NO=? AND SURCHARGE_ID IN ('SC0001','SC0004')) ELSE 0.0 END RI20, "
			+ "case when surcharge_id in ('SC0004') THEN (select sum(D40) from QUOTATION_CONTAINER_CHARGES "
			+ "where QUOTATION_NO=? AND SURCHARGE_ID IN ('SC0001','SC0004')) ELSE 0.0 END RI40, "
			+ "case when surcharge_id in ('SC0006') THEN (select sum(D40) from QUOTATION_CONTAINER_CHARGES "
			+ "where QUOTATION_NO=? AND SURCHARGE_ID IN ('SC0001','SC0006')) ELSE 0.0 END OOG20, "
			+ "case when surcharge_id in ('SC0006') THEN (select sum(D40) from QUOTATION_CONTAINER_CHARGES "
			+ "where QUOTATION_NO=? AND SURCHARGE_ID IN ('SC0001','SC0006')) ELSE 0.0 END OOG40   FROM QUOTATION_CONTAINER_CHARGES,QUOTATION_PORT_PAIR "
			+ "where QUOTATION_CONTAINER_CHARGES.QUOTATION_NO=QUOTATION_PORT_PAIR.QUOTATION_NO AND  QUOTATION_CONTAINER_CHARGES.QPP_ID=QUOTATION_PORT_PAIR.QPP_ID "
			+ "AND QUOTATION_CONTAINER_CHARGES.QUOTATION_NO=? AND QUOTATION_CONTAINER_CHARGES.surcharge_id=? AND QUOTATION_PORT_PAIR.POL=? AND QUOTATION_PORT_PAIR.POD=?";

	public static String GET_QUOTATION_CHARGES_DATA ="select M20_RATE M20,M40_RATE M40,M45_RATE M45,D20_RATE D20,D40_RATE D40,D45_RATE D45,OOG20_RATE OOG20,OOG40_RATE OOG40,R20_RATE R20, "
			+ " R40_RATE R40,RI20_RATE RI20,RI40_RATE RI40 from VW_QUOTATION_CONT_RATE vq,QUOTATION_PORT_PAIR qpp where vq.quotation_no=qpp.quotation_no "
			+ "  and vq.qpp_id=qpp.qpp_id "
			+ " and vq.quotation_no=? and qpp.pol=? and qpp.pod=?";
	
	public static String sgetCustomerAcctHead =" select acct_head_code from mlo_master where mlo_code= ? " ;
	
	public static String  sgetinvoiceDateWiseexcelexportData =" select * from vw_customer_usage(?, ?,?) " ;
	
	public static String  GET_CREDITNOTE_DTL ="    SELECT creditnote_hdr.creditnote_no,creditnote_hdr.creditnote_invoice_no,creditnote_hdr.bc_amount AS credit_amount  FROM creditnote_hdr where creditnote_invoice_no=?";
	
	public static String  GET_DEBITNOTE_DTL ="    SELECT debitnote_hdr.debitnote_no, debitnote_hdr.debitnote_invoice_no,     debitnote_hdr.bc_amount AS debit_amount    FROM debitnote_hdr where debitnote_invoice_no=?";
	
	public static String GET_QUOTATION_RATE = "select case when m20>0 then m20 else 0 end m20,case when m40>0 then m40 else 0 end m40,case when m45>0 then m45 else 0 end m45,case when d20>0 then d20 else 0 end d20,case when d40>0 then d40 else 0 end d40,case when d45>0 then d45 else 0 end d45 from quotation_container_charges where (quotation_no,qpp_id) in  (select quotation_no,max(qpp_id) qpp_id from quotation_port_pair where quotation_no=? and pol=? and pod=? and quotation_no like '%QO%'  group by quotation_no,pol,pod ) and surcharge_id= ?"
			+ "union "
			+ "select case when m20>0 then m20 else 0 end m20,case when m40>0 then m40 else 0 end m40,case when m45>0 then m45 else 0 end m45,case when d20>0 then d20 else 0 end d20,case when d40>0 then d40 else 0 end d40,case when d45>0 then d45 else 0 end d45 from trans_quot_container_charges where (quotation_no,qpp_id) in  (select quotation_no,max(qpp_id) qpp_id from quotation_port_pair where quotation_no=? and pol=? and pod=? and quotation_no like 'QT%'  group by quotation_no,pol,pod) and surcharge_id= ?";

}
