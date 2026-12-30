package com.feedertech.salesmktg.ratematrixreport;

public class RateMatrixReportQueryUtil {

	public static String SLOT_ACT = "select mlo_CODE,mlo_NAME  from mlo_master where SLOT_TYPE='Y' order by mlo_name";
	public static String GET_PORT = "select  distinct port_code portCode,port_sequence portseq from voyage_port ,port_master   where voyage_id=? and port_code=FROM_PORT_ID ORDER BY port_sequence";

	public static String loadingQuery = "select   l.pol,l.pod,l.fpod, simcompanyname(l.mlo) mlo, SIMCOMPANYNAME(l.SLOT_CODE) slotcode,"
			+ "QUOTATION_NO, sd.INVOICE_NO, b.bl_no,loading_no,VOYAGE_id,sh.TOTAL,sh.QUOTATION_NO "
			+ "from loading l, bill_of_lading_hdr b,SINGLEINVOICE_BL_DTL sd, "
			+ "SINGLEINVOICE_HDR sh where loading_id=loading_no and b.bl_no = sd.bl_no " + "and sd.INVOICE_NO = sh.INVOICE_NO and ";

	public static String surchargeQuery = "select distinct sur_id, sm.sur_name,sm.sur_no from INVOICE_CON_DTL,"
			+ "surcharge_master sm where SUR_ID=SUR_CODE and INVOICE_NO= ? ";

	public static String containersQuery = "select CONTAINER_TYPE_ID,CONTAINER_TYPE from container_type order by CONTAINER_TYPE_ID ";

	public static String QtyRateDataPivot1 = "select RI20_qty,RI20_rate,M20_qty,M20_rate,M40_qty,M40_rate,M45_qty,M45_rate,D20_qty,D20_rate,D40_qty,D40_rate,D45_qty,D45_rate,R20_qty,R20_rate,R40_qty,R40_rate,OOG20_qty,OOG20_rate,OOG40_qty,OOG40_rate,RI40_qty,RI40_rate,(RI20_qty*RI20_rate)+(M20_qty*M20_rate)+(M40_qty*M40_rate)+(M45_qty*M45_rate)+(D20_qty*D20_rate)+(D40_qty*D40_rate)+(D45_qty*D45_rate)+(R20_qty*R20_rate)+(R40_qty*R40_rate)+(OOG20_qty*OOG20_rate)+(OOG40_qty*OOG40_rate)+(RI40_qty*RI40_rate) as rev,(RI20_qty*1)+(M20_qty*1)+(M40_qty*2)+(M45_qty*2)+(D20_qty*1)+(D40_qty*2)+(D45_qty*2)+(R20_qty*1)+(R40_qty*2)+(OOG20_qty*1)+(OOG40_qty*2)+(RI40_qty*2) as sumqty from (select * from ("
			+ "  select QTY,Rate,A.Container_Type from (select CASE WHEN ( sum(QTY) is not null OR  sum(QTY) <> '') "
			+ "  then sum(QTY) ELSE  0 End qty,CONTAINER_TYPE_ID,container_type from container_type t  left  join "
			+ "  (select * from  invoice_con_dtl where INVOICE_NO=? and sur_id=?)i   on  t.CONTAINER_TYPE_ID=i.CONTAINER_ID "
			+ "  group by t.CONTAINER_TYPE_ID,container_type )A, ( select  CASE WHEN ( sum(r.Rate) is not null OR  sum(r.Rate) <> '')"
			+ "  then sum(r.Rate) ELSE  0 End Rate,t.CONTAINER_TYPE_ID, t.container_type from  container_type t left   "
			+ "  		join (select qpp.QUOTATION_NO,qc.SURCHARGE_ID,container_type_id,nvl(rate,0) as rate,QPP.POL,QPP.POD from "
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
			+ " 		join (select qpp.QUOTATION_NO,qc.SURCHARGE_ID,container_type_id,nvl(rate,0) as rate,QPP.POL,QPP.POD from"
			+ "   quotation_charges qc,quotation_port_pair qpp where qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID "
			+ "   and qpp.quotation_no=? and qpp.POL =? AND qpp.POD =? and qc.SURCHARGE_ID=?)  r  "
			+ "   on t.container_type_id = r.container_type_id  group by t.CONTAINER_TYPE_ID,container_type)) t PIVOT(sum(QTY)as qty,sum(Rate) as rate"
			+ " FOR Container_Type IN ('RI20' as RI20,'M20' as M20,'M40' as M40,'M45' as M45,'D20' as D20,'D40' as D40,"
			+ " 'D45'  as D45,'R20'  as R20,'R40'  as R40,'OOG20'  as OOG20,'OOG40'  as OOG40,'RI40'  as RI40)))";

	public static String QuotationSurchrge1 = "select DISTINCT INVOICE_NO ,QUOTATION_NO,SUR_ID,SUR_NO,SUR_NAME from (select * from INVOICE_CON_DTL where INVOICE_NO=?) IC"
			+ " RIGHT OUTER JOIN (SELECT * FROM VBL_QT_DTLSNONSIMATECH WHERE QUOTATION_NO=?)  VD"
			+ " ON IC.SUR_ID = VD.SUR_N0 "
			+ " left join SURCHARGE_MASTER S ON S.SUR_CODE =VD.SUR_N0";

	public static String QuotationSurchrge = "SELECT distinct QUOTATION_No,SUR AS SUR_NO, (SELECT SUR_NO FROM SURCHARGE_MASTER WHERE SUR_CODE =SUR) AS SUR_ID,"
			+ " (SELECT SUR_NAME FROM  SURCHARGE_MASTER  WHERE SUR_CODE =SUR) AS SUR_NAME,INVOICE_NO FROM "
			+ " (SELECT DISTINCT INVOICE_NO, VD.SUR_N0 AS SUR,VD.QUOTATION_NO"
			+ " from INVOICE_CON_DTL IC RIGHT OUTER JOIN "
			+ " (SELECT * FROM VBL_QT_DTLSNONSIMATECH WHERE QUOTATION_NO=?)  VD" + " ON IC.SUR_ID = VD.SUR_N0 AND  INVOICE_NO=?) QUOTE ";

	public static String LoadingAmount = "select nvl((select invoice_no from   phc_AMOUNT_frightmaifest  where loading_no=?),'-') invoice_no,"
			+ " nvl((select invoice_amt from   phc_AMOUNT_frightmaifest  where loading_no=?),'0.0') invoice_amt,"
			+ " nvl((select DEBITNOTE_NO from DEBITNOTE_AMTUSD_FRIGHTMAIFEST where loading_no=?),'-') DEBITNOTE_NO,"
			+ " nvl((select DEBITNOTE_AMOUNTUSD from DEBITNOTE_AMTUSD_FRIGHTMAIFEST where loading_no=?),'0.0') DEBITNOTE_AMOUNTUSD,"
			+ " SIMFreightManifestaMT(?) oogAmt,"
			+ " nvl((select  OOG_SLOT_LOSS from VIEW_FINAL_LOADING_hdr where  loading_id= ?),'0.0') OOG_SLOT_LOSS,"
			+ " nvl((select  REMARKS from VIEW_FINAL_LOADING_hdr where  loading_id= ?),'-') REMARKS,"
			+ " nvl((select  SAILING_DT from VIEW_FINAL_LOADING_hdr where  loading_id= ?),'') SAILING_DT" + " from dual";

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

	public static String GET_QUOTATION_CHARGES_DATA = "SELECT surcharge_id,M20,M40,M45,case when surcharge_id not in ('SC0003','SC0004','SC0006') THEN D20 ELSE 0.0 END D20, "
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

}
