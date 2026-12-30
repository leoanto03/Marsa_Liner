

package com.feedertech.finance.invoice.invoicegenerate;

public class InvoiceGenerateQuery {

	public final static String getBillDetail = "SELECT POL,POD,MLO FROM BILL_OF_LADING_HDR WHERE BL_NO = ? ";

	public final static String getSectorList = "select SECTOR_CODE,SECTOR_CODE||'-'||SECTOR_NAME as SECTOR_NAME  from sector_master where SECTOR_ACTIVE = 'Y' order by SECTOR_NAME";

	public final static String getVesselList = " select vessel_code,vessel_code||'-'||vessel_name vesselName from vessel_master where VESSEL_ACTIVE='Y' order by vessel_name";

	public final static String getVoyageList = " select voyage_id from voyage where vessel_id= ? order by voyage_id";

	public final static String getVoyageDefaultList = " select voyage_id from voyage order by voyage_id";

	public final static String getPollist = "SELECT DISTINCT POL,PORT_SEQUENCE FROM LOADING_SUMMARY  where voyage_id= ? order by PORT_SEQUENCE";
	
	//public final static String getagentPollist = "SELECT DISTINCT POL,PORT_SEQUENCE FROM LOADING_SUMMARY  where voyage_id= ? AND pol in(?) order by PORT_SEQUENCE";
	public static String getagentPollist(String voyageId,String portLists) {
		return "SELECT DISTINCT POL,PORT_SEQUENCE FROM LOADING_SUMMARY  where voyage_id= "+ voyageId +" AND pol in(" + portLists + ") order by PORT_SEQUENCE";
	}
	public final static String getPodlist = "SELECT DISTINCT POD,POD_SEQ FROM LOADING_SUMMARY  where voyage_id= ? order by POD_SEQ";

	public final static String getslotlist = "select distinct Slot_Ac ,mlo_short_name || '-' || mlo_NAME as mlo_short_name from VW_BL_FOR_INVOICE_GEN, mlo_master where Slot_ac = mlo_code and voyage= ? order by mlo_short_name";

	public final static String getcustomerlist = "select distinct mlo_code, mlo_short_name || '-' || mlo_name AS mlo_short_name from VW_BL_FOR_INVOICE_GEN, mlo_master where MLO = mlo_code and voyage= ? and bl_no not in (select bl_no from singleinvoice_bl_dtl ) order by mlo_short_name";

	public final static String selectCountryforpaymentterms = "select COMPANY_CODE, LOCATION from company_master where company_code in ('C0001','C0002')";

	public final static String getcompanycode = "select distinct sec_company_code from sector_master s,voyage v WHERE v.sector_id=s.SECTOR_CODE AND voyage_id=?";

	public final static String getcompanycode_by_voyage = "select company_wise  from voyage where  voyage_id = ? ";
	
	public final static String getVesselName = "select vessel_name from vessel_master where vessel_code=?";

	public final static String getTaxStatus = "select * from voyage where VOYAGE_ID = ? and SECTOR_ID = 'IWCS'";

	public final static String blnolistquery = "select distinct(a.bl_no) as billno,c.PORT_SEQUENCE as port,a.pod as pod,a.mlo as mlo from VW_BL_FOR_INVOICE_GEN a, bill_of_lading_hdr b, LOADING_SUMMARY c";
	
	public final static String quotlistquery = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS a,VW_BL_FOR_INVOICE_GEN b where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id";

	public final static String quotlistquery1 = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";
	
	public final static String quotlistquerySin = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";

	
	public final static String quotlistquery2 = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.QUOTATION_NO like '%QT%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";
	
	public final static String quotlistquerySinTs = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.QUOTATION_NO like '%QT%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";

	
	public final static String quotlistquery3 = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.QUOTATION_NO like '%QO%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type!='ONEOFF'";

	
	
	public final static String Oneoffquotlistquery1 = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' ";
	
	public final static String OneoffquotlistquerySin = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' ";

	
	public final static String Oneoffquotlistquery2 = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.QUOTATION_NO like '%QT%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' ";
	
 public final static String Oneoffquotlistquery3 = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.QUOTATION_NO like '%QO%' and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' ";
	
 public final static String GET_QUOT_CONT_TYPE_billing = "with quot as ( "
 		+ "select currency,coalesce(container_type,'') as container_type,coalesce(container_type_billing,'') as container_type_billing,null_or_empty(quote_wo_qo,'') quote_wo_qo from quotation where quotation_no=? "
 		+ ") "
 		+ "select quot.currency,container_type,container_type_billing, e.value,quote_wo_qo from quot left join exchange_rate_table e on e.currency =quot.currency and e.EX_DATE::date=TO_DATE(?,'DD/MM/YYYY')";	
 
 public final static String GET_QUOT_CONT_TYPE = "select coalesce(container_type,'') from quotation where quotation_no=? ";
	
	public final static String GET_QUOT_CONT_TYPE_BILLING = "select coalesce(container_type_billing,'') from quotation where quotation_no=? ";


	public final static String quotlistquerynonsimatech = "select distinct a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_NON_SSF a,VW_BL_INVOICE_GEN_NON_SSF b where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
			+ "and b.actual_payer=a.MLO_id";

	public final static String selectslotAC = "select SLOT_AC from VW_BL_FOR_INVOICE_GEN where bl_no=?";

	public final static String selectSubSlotAC = "select SUBSLOT from VW_BL_FOR_INVOICE_GEN where bl_no=?";
	
	public final static String GET_INVOICE_TO_PAYER = "select trim(l.invoice_to) as invoice_to from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? ";


	public final static String selectPayerCode = "select p.payer_code from payer_master p, mlo_master m where p.payer_short_name = m.mlo_short_name and m.mlo_code = ? ";

	public final static String getmloname = "select distinct c.COMPANY_CODE,c.COMPANY_SHORT_NAME from VW_BL_FOR_INVOICE_GEN a,"
			+ "vbusiness_associate c where a.BL_NO=? and c.COMPANY_CODE=a.mlo";

	public final static String getslotname = "select distinct c.COMPANY_CODE,c.COMPANY_SHORT_NAME from VW_BL_FOR_INVOICE_GEN a,"
			+ "vbusiness_associate c where a.BL_NO=? and c.COMPANY_CODE=a.slot_ac";

	public final static String getShortName = "select COMPANY_SHORT_NAME from vbusiness_associate where COMPANY_CODE=?";

	public final static String getex_ratenew = "select v.CURRENCY as currency, round(value::NUMERIC,4) as round,v.EXCHANGE_RATE as rate from vbusiness_associate v, exchange_rate_table e"
			+ "	where   v.CURRENCY=e.CURRENCY and company_code=? AND EX_DATE=TO_DATE(?,'DD/MM/YYYY')";

	public final static String getExrate_VN_2ndleg_exrate = "with aa as ( "
			+ "select bolh.bl_no ,brd.book_dtl_id ,brh.voyage_no ,brd.pol,brd.polseq , ls1.loading_id , coalesce(ls1.sailing_dt,get_sailing_date(brh.voyage_no ,brd.pol,brd.polseq::text)) as sailing_dt from bill_of_lading_hdr bolh join loading_summary ls on ls.loading_id =bolh.loading_no "
			+ "  join transhipment_request_detail trd on trd.booking_req_dtl_id =ls.book_dtl_id left join booking_request_detail brd on brd.transhipment_dtl_id=trd.transhipment_dtl_id and brd.pol=trd.pot1  left join booking_request_header brh on brh.book_req_id=brd.book_req_id "
			+ "  left join loading_summary ls1 on ls.book_dtl_id =brd.book_dtl_id where trd.pot1 like'VN%' and bolh.bl_no =? "
			+ ") select  company_code,v.CURRENCY as currency, round(e.value::NUMERIC,4) as round,v.EXCHANGE_RATE as rate from vbusiness_associate v  "
			+ " left outer join exchange_rate_table e on  v.CURRENCY=e.CURRENCY and e.EX_DATE::date=TO_DATE((select to_char(aa.sailing_dt,'dd/mm/yyyy') from aa),'DD/MM/YYYY') where v.company_code=? ";
	
	public final static String getExrate = "select v.CURRENCY as currency, round(e.value::NUMERIC,4) as round,v.EXCHANGE_RATE as rate from vbusiness_associate v "
			+ " left outer join exchange_rate_table e on  v.CURRENCY=e.CURRENCY and e.EX_DATE::date=TO_DATE(?,'DD/MM/YYYY') where v.company_code=?";

	public final static String example = "select distinct(a.quotation_no),a.bl_no,to_char(b.SAILING_DT,'dd/mm/yyyy'),b.invoice_to as shipper_id,c.pol,c.pod,d.POT,substr(f.remarks,0,(case WHEN INSTR(f.remarks,'<>',1,1)=0 THEN length(f.remarks) ELSE INSTR(f.remarks,'<>',1,1)-1 END)),b.remarks,b.IMCO_FLAG,b.FLEXI_FLAG from VW_BL_QT_DTLS a, LOADING_SUMMARY b,VW_BL_FOR_INVOICE_GEN c,bill_of_lading_hdr  d,QUOTATION f  where a.quotation_no=? and a.BL_NO=d.BL_NO and C.VOYAGE=? and a.bl_no=?  and  a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no and c.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)";

	public final static String samplequery = "select distinct(a.quotation_no),a.bl_no,b.wo_no,"
			+ "to_char(b.SAILING_DT,'dd/mm/yyyy') SAILING_DT,b.invoice_to as SHIPPER_ID ,"
			+ "c.pol,c.pod,d.POT,"
			+ "coalesce(substr(coalesce(qp.remarks,f.remarks),0,"
			+ "(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN "
			+ "length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,"
			+ "b.remarks,b.IMCO_FLAG,b.FLEXI_FLAG,b.SPECIAL,b.SHIPMENT,b.stack_type as stackType,f.QUOTATION_TYPE, get_company(b.subslot) as SUB_SLOT,"
			+ "b.FLAG,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, get_port_iso(b.pod) as fls_pot,b.pod as fls_pod,f.voyage as quot_voyage " +
			" ,a.mlo_id,a.sector,b.fpod as lfpod,b.pod as lpod "+
			" from VW_BL_QT_DTLS_iso a, LOADING_SUMMARY b,VW_BL_FOR_INVOICE_GEN c,bill_of_lading_hdr d,"
			+ "QUOTATION f,QUOTATION_PORT_PAIR qp where a.quotation_no=? and a.quotation_no=qp.quotation_no "
			+ "and get_port_iso(qp.pol)=get_port_iso(b.pol) and qp.active='Y' "
			+ "and get_port_iso(qp.pod)= get_port_iso((case when b.fpod is not null then b.fpod else b.pod end)) "
			+ "and a.BL_NO=d.BL_NO and C.VOYAGE=? and a.bl_no=? "; 
	
	public final static String samplequeryForBBO = "select distinct(a.quotation_no),a.bl_no,b.wo_no,"
			+ "to_char(b.SAILING_DT,'dd/mm/yyyy') SAILING_DT,b.invoice_to as SHIPPER_ID,"
			+ "c.pol,c.pod,d.POT,"
			+ "coalesce(substr(coalesce(qp.remarks,f.remarks),0,"
			+ "(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN "
			+ "length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,"
			+ "b.remarks,b.IMCO_FLAG,b.FLEXI_FLAG,b.SPECIAL,b.SHIPMENT,b.stack_type as stackType,f.QUOTATION_TYPE, get_company(b.subslot) as SUB_SLOT,"
			+ "b.FLAG,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, get_port_iso(b.pod) as fls_pot,b.pod as fls_pod,f.voyage as quot_voyage " +
			" ,a.mlo_id,a.sector,b.fpod as lfpod,b.pod as lpod "+
			" from VW_BL_QT_DTLS a, LOADING_SUMMARY b,VW_BL_FOR_INVOICE_GEN c,bill_of_lading_hdr d,"
			+ "QUOTATION f,QUOTATION_PORT_PAIR qp where a.quotation_no=? and a.quotation_no=qp.quotation_no "
			+ "and get_port_iso(qp.pol)=get_port_iso(b.pol) "
			+ "and qp.pot= (case when b.fpod is not null then b.fpod else b.pod end) and qp.active='Y' "
			+ "and a.BL_NO=d.BL_NO and C.VOYAGE=? and a.bl_no=? "; 
			

	// 12.1.16

	public final static String getQuotDetailsPortChange = "select distinct(a.quotation_no),a.bl_no,to_char(b.SAILING_DT,'dd/mm/yyyy'),"
			+ " c.invoice_to as SHIPPER_ID, a.pol,c.pod,d.POT,substr(f.remarks,0,(case WHEN INSTR(f.remarks,'<>',1,1)=0 "
			+ " THEN length(f.remarks) ELSE INSTR(f.remarks,'<>',1,1)-1 END)),b.remarks, "
			+ " b.IMCO_FLAG,b.FLEXI_FLAG,f.TERMS_OF_SHIPMENT from VBL_QT_DTLS_PORT_CHANGE a,loading b, "
			+ " VLIST_BL_FOR_INVOICE_GEN c,bill_of_lading_hdr  d,QUOTATION f ";

	public final static String getQuotDetailsPodChange = "select distinct(a.quotation_no),a.bl_no,to_char(b.SAILING_DT,'dd/mm/yyyy'),"
			+ " c.invoice_to as SHIPPER_ID, c.pol,a.pod,d.POT,substr(f.remarks,0,(case WHEN INSTR(f.remarks,'<>',1,1)=0 "
			+ " THEN length(f.remarks) ELSE INSTR(f.remarks,'<>',1,1)-1 END)),b.remarks, "
			+ " b.IMCO_FLAG,b.FLEXI_FLAG,f.TERMS_OF_SHIPMENT from VBL_QT_DTLS_POD_CHANGE a,loading b, "
			+ " VLIST_BL_FOR_INVOICE_GEN c,bill_of_lading_hdr  d,QUOTATION f ";

	public final static String getQuotlistPolChange = "select distinct a.QUOTATION_NO from VBL_QT_DTLS_PORT_CHANGE a,"
			+ " vlist_bl_for_invoice_gen b where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL "
			+ " AND a.bl_no= ? and a.bl_no=b.bl_no and b.actual_payer=a.MLO_id and a.pol = 'JAL' ";

	public final static String getQuotlistPodChange = "select distinct a.QUOTATION_NO from VBL_QT_DTLS_POD_CHANGE a,"
			+ " vlist_bl_for_invoice_gen b where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL "
			+ " AND a.bl_no= ? and a.bl_no=b.bl_no and b.actual_payer=a.MLO_id ";

	public final static String quotlistquerynonsimatechPol = "select distinct a.QUOTATION_NO from VBL_QT_DTL_NON_SSF_POLCHANGE a,vlist_bl_for_invoice_gen b "
			+ "where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no " + "and b.actual_payer=a.MLO_id";

	public final static String quotlistquerynonsimatechPod = "select distinct a.QUOTATION_NO from VBL_QT_DTL_NON_SSF_PODCHANGE a,vlist_bl_for_invoice_gen b "
			+ "where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no " + "and b.actual_payer=a.MLO_id";

	public final static String validTillPortChange = "select distinct " + "TO_CHAR(valid_till,'DD-MM-YY') from VBL_QT_DTLS_PORT_CHANGE VBL where "
			+ "quotation_no = ? and BL_NO = ?";

	public final static String validTillPodChange = "select distinct " + "TO_CHAR(valid_till,'DD-MM-YY') from VBL_QT_DTLS_POD_CHANGE VBL where "
			+ "quotation_no = ? and BL_NO = ?";

	public final static String validTillNonSSFPolChange = "select distinct "
			+ "TO_CHAR(valid_till,'DD-MM-YY') from VBL_QT_DTL_NON_SSF_POLCHANGE VBL where " + "quotation_no = ? and BL_NO = ?";

	public final static String validTillNonSSFPodChange = "select distinct "
			+ "TO_CHAR(valid_till,'DD-MM-YY') from VBL_QT_DTL_NON_SSF_PODCHANGE VBL where " + "quotation_no = ? and BL_NO = ?";

	// End

	public final static String fetchingBlAvalStatusFlag = "select bl_no from singleinvoice_bl_dtl where bl_no=?";

	public final static String getmloCompareBLwithQuots = "SELECT QUOTATION_NO,BL_NO,MLO_ID,MLO FROM QUOTATION Q,BILL_OF_LADING_HDR B WHERE Q.MLO_ID=B.MLO AND QUOTATION_NO= ? AND BL_NO=?";

	public final static String getcompanyCode = "select PAYMENT_CENTER_COUNTRY  from mlo_master where mlo_CODE=?";

	public final static String surcharge = "select distinct qc.surcharge_id from quotation_charges qc, quotation_port_pair qpp where qpp.quotation_no=? and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no";

	public final static String surchargeNew = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public final static String surchargeNewSector = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and  qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public final static String surchargeWithoutThc = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";
	
	
	public final static String surchargeWithoutThcSector = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pol=? and qpp.pod=? and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";

	

	public final static String addInvoice1 = "insert into singleinvoice_bl_dtl (invoice_no, invoice_dt,sl_no, bl_no,voyage, vessel, status,payment_country) values (?, now(),?, ?, GET_BL_VOYAGE(?), GET_BL_VESSEL(?),'SI',?)";
	
	public final static String updateInvoice1="update singleinvoice_bl_dtl set other_bl=? where invoice_no=?";

	public final static String getVesselId = "select vessel_code from vessel_master where vessel_name=?";

	public final static String addInvoice4 = "update BILL_OF_LADING_HDR set APPROVED_BY='' where BL_NO in(select BL_NO from SINGLEINVOICE_BL_DTL where invoice_no = ?)";

	public final static String addInvoice5 = "update quotation set approved_by = 'Y' where quotation_no =  ?";

	public final static String addInvoice6 = "update SPLIT_BILL_OF_LADING_HDR set APPROVED_BY = '' where SPLIT_BL_NO in(select BL_NO from SINGLEINVOICE_BL_DTL where invoice_no = ?)";

	// Need Change
	public final static String getContainerDetails = "select container_type_id, " + "container_type from container_type order by container_type_id";

	public final static String getContainerDetailsNew = "select container_type_id, "
			+ "container_type from container_type_master order by container_type_id";

	public final static String oogslotclassquery = "select lo.OOG_SLOT_LOSS from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO=? and bl.LOADING_NO=lo.LOADING_ID";

	public final static String getsurcode = "select SUR_CODE from surcharge_master where SUR_NAME = 'OOG'";

	public final static String imcosurcode = "select SUR_CODE from surcharge_master where SUR_NAME = 'IMCO'";

	public final static String DI20DI40ValueQuery = "select lo.DI20,lo.DI40,lo.mi20,lo.mi40,lo.FLEXI_20,lo.FLEXI_40,lo.IMCO_20,lo.IMCO_40,lo.RI20,lo.RI40,lo.OOG20,lo.OOG40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.DI45,lo.REMARKS,lo.SPECIAL from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO=? and bl.LOADING_NO=lo.LOADING_ID";

	public final static String GET_REFER_QTY = "select lo.R20,lo.R40,lo.RI20,lo.RI40 from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO=? and bl.LOADING_NO=lo.LOADING_ID";

	public final static String GET_OOG_QTY = "select lo.OOG20,lo.OOG40 from LOADING_SUMMARY lo,bill_of_lading_hdr bl where bl.BL_NO=? and bl.LOADING_NO=lo.LOADING_ID";

	// Need Change
	public final static String containerQty = "SELECT  LT.CONTAINER_TYPE_ID,LT.QUANTITY, "
			+ "HDR.DI20, HDR.DI40, HDR.LOADING_ID, HDR.OOG_SLOT_LOSS,HDR.MI20,HDR.MI40,HDR.FLEXI_20 FROM "
			+ "LOADING_CONTAINER_TYPE LT, LOADING_SUMMARY HDR, BILL_OF_LADING_HDR " + "where  LT.LOADING_ID = HDR.LOADING_ID and "
			+ "HDR.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO AND " + "LT.LOADING_ID = BILL_OF_LADING_HDR.LOADING_NO and "
			+ "BILL_OF_LADING_HDR.BL_NO = ? and container_type_id=?";
	public final static String quoteCharges = "select coalesce(rate,0) as rate from quotation_charges qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and container_type_id=? and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=?";
	public final static String getIdforOOGD20 = "select CONTAINER_TYPE_ID from container_type where CONTAINER_TYPE='OOG20'";
	public final static String getIdforOOGD40 = "select CONTAINER_TYPE_ID from container_type where CONTAINER_TYPE='OOG40'";

	public final static String fetchD20Rate = "select rate from quotation_charges QC, quotation_port_pair qpp where qc.qpp_id=qpp.QPP_ID and qc.quotation_no=qpp.QUOTATION_NO and qpp.pol=? and qpp.POD=? and surcharge_id='SC0001' and container_type_id='11' and qc.quotation_no = ?";
	public final static String slotlossqry = "select coalesce(slotloss,0) as slotloss from quotation_port_pair where pol=? and pod=? and quotation_no=?";
	public final static String getIdforD20 = "select CONTAINER_TYPE_ID from container_type where CONTAINER_TYPE='D20'";
	public final static String getIdforD40 = "select CONTAINER_TYPE_ID from container_type where CONTAINER_TYPE='D40'";
	public final static String RI20RI40LoadingQty = "select b.CONTAINER_TYPE,a.QUANTITY from loading_container_type A,container_type B,bill_of_lading_hdr c "
			+ "WHERE c.BL_NO=? and  A.LOADING_ID=c.LOADING_no AND b.CONTAINER_TYPE in('RI20','RI40') and a.CONTAINER_TYPE_ID=b.CONTAINER_TYPE_ID";

	public final static String fetchingLocation = "select LOCATION from company_master where COMPANY_CODE=?";

	public final static String gettingYear = "select (to_char(now(),'YY')) as year";

	public final static String addInvoice = "Insert into singleinvoice_hdr (invoice_no, invoice_dt, customer, agent, currency, exchange_rate, status, total, amttotal, created_by, created_dt, payment_terms, quotation_no,SI_COMPANY_CODE,tax_flag,LPO_NO,mode) values (?,to_date((to_char(now(),'DD/MM/YYYY')),'DD/MM/YYYY'), GET_CUST_ACCOUNT(?), GET_PAYER_ACCOUNT(?), ?, ?, 'SI', ?, ?, ?, now(), 0, ?, ?,?,?,?)";

	public final static String addInvoice_HDR = "Insert into singleinvoice_hdr (invoice_no, invoice_dt, customer, agent, currency, exchange_rate, status, total, amttotal, created_by, created_dt, payment_terms, quotation_no,SI_COMPANY_CODE,tax_flag,LPO_NO,mode,ref_no,amt_aed,all_in_rate) values (?,to_date((to_char(now(),'DD/MM/YYYY')),'DD/MM/YYYY'), GET_CUST_ACCOUNT(?), GET_PAYER_ACCOUNT(?), ?, ?, 'SI', ?, ?, ?, now(), 0, ?, ?,?,?,?,?,?,?)";

//	public final static String addInvoice_Man_crtdt_HDR = "Insert into singleinvoice_hdr (invoice_no, invoice_dt, customer, agent, currency, exchange_rate, status, total, amttotal, created_by, created_dt, payment_terms, quotation_no,SI_COMPANY_CODE,tax_flag,LPO_NO,mode,ref_no) values (?,to_date(?,'dd/mm/yyyy'), GET_CUST_ACCOUNT(?), GET_PAYER_ACCOUNT(?), ?, ?, 'SI', ?, ?, ?, now(), 0, ?, ?,?,?,?,?)";
	
	public final static String getAccount = "select ACCT_HEAD_CODE from vbusiness_associate where COMPANY_CODE = ?";

	public final static String surNo = "select sur_no from surcharge_master where " + "sur_code = ?";

	// Need Change
	public final static String addInvoice2 = "insert into invoice_con_dtl (invoice_no, container_id, sur_id, qty, rate,pol,pod,lumpsum_rate,vat_type,vat_perc,vat_amt_aed,vat_exg_rate,of_amount_aed,vat_bc,vat_tc,amount_bc,amount_tc,quot_currency_rate,amt_aed) values (?, ?, ?, ?, ?,?,?,?, ?,?,?,?,?,?,?,?,?,?,?)";

	public final static String addInvoice3 = "insert into singleinvoice_dtl (invoice_no, invoice_dt, sl_no, particulars, description, amount_usd, amount,amt_aed) values (?, now(), ?, ?, ?, ?, ?,?)";

	public final static String gettingShowingDetails = " select q.mlo_id,qp.shipper_id,substr(q.remarks,0,"
			+ "(case WHEN position('<>' in q.remarks)=0 THEN length(q.remarks) "
			+ "ELSE position('<>' in q.remarks)-1 END)) as remarks from quotation q,quotation_port_pair qp where q.quotation_no = qp.quotation_no "
			+ " and q.QUOTATION_NO=? and qp.pol=? and qp.pod=?";

	public final static String validTill = "select distinct TO_CHAR(valid_till,'DD-MM-YY') as validdate from VW_BL_QT_DTLS VBL where quotation_no = ? and BL_NO = ?";

	public final static String validTill1 = "select distinct TO_CHAR(valid_till,'DD-MM-YY') as validdate from VW_BL_QT_DTLS_NON_SSF VBL where quotation_no = ? and BL_NO = ?";

	// Need Change
	public final static String getContainerType = "select container_type from container_type order by container_type_id";

	public final static String surchargeName = "select sur_name from surcharge_master where sur_code = ?";

	public final static String getImcoFiveOne = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and "
			+ "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and " + "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0005'";

	// Need Change
	public final static String getImcoD20 = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and CONTAINER_TYPE_ID = '11'";
	public final static String getImcoD40 = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and CONTAINER_TYPE_ID = '14'";
	public final static String getImcoM20 = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and CONTAINER_TYPE_ID = '1'";
	public final static String getImcoM40 = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and CONTAINER_TYPE_ID = '2'";
	public final static String getflexiImco = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0020'";
	public final static String getImco = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0002'";
	public final static String getImcoRI20 = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and CONTAINER_TYPE_ID = '53'";
	public final static String getImcoRI40 = "select distinct SURCHARGE_ID from QUOTATION_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and CONTAINER_TYPE_ID = '54'";
	public final static String containerlistforOF = "select container_type_id,container_type from container_type order by container_type_id";

	public final static String checkSlotssfAvail = "SELECT L.SLOT_CODE FROM BILL_OF_LADING_HDR BLH, LOADING_SUMMARY L WHERE BLH.LOADING_NO=L.LOADING_ID AND BLH.BL_NO=?";

	// Need Change
	public final static String checkSlotAvail = " SELECT (CASE WHEN SUM(A.D20+A.D40+A.D45+A.M20+A.M40+A.M45+A.R20+A.R40) <= SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40) THEN 'GREEN' "
			+ " ELSE 'RED' END ) AS FLAG,SUM(A.D20+A.D40+A.D45+A.M20+A.M40+A.M45+A.R20+A.R40) as FLS,SUM(B.D20+B.D40+B.M20+B.M40+B.R20+B.R40) as SLT "
			+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
			+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
			+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
			+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) where A.BL_NO= ? "
			+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null)";

	public final static String printAddress = "select sh.status, INVOICE_NO, " + "TO_CHAR(invoice_dt,'DD-MM-YYYY') as taxdate, "
			+ "company_name, ADDRESS1, ADDRESS2, FAX_NO, " + "OFFICE_TELEPHONE, sh.CURRENCY, " + "sh.EXCHANGE_RATE, TOTAL, AMTTOTAL, "
			+ "agent,customer from vbusiness_associate,SINGLEINVOICE_HDR SH " + "where agent = company_code and INVOICE_NO = ?";

	public final static String getcomaddress = "select LOCATION,company_name,c.address,ph_no,fax_no,email,g.SI_COMPANY_CODE, SUBSTR(INVOICE_NO, 0, 4)  invoice from singleinvoice_HDR g, company_master c where "
			+ " g.SI_COMPANY_CODE=c.COMPANY_CODE and INVOICE_NO=?";

	public final static String taxquery = "select SERV_TAX from TAXLIST where to_date('?','DD-MM-YYYY') between FROM_DATE and TO_DATE";

	public final static String getVoyagewithdir = "select distinct v.VOYAGE_ID ||case when LEG_DEC='.' or LEG_DEC='01' then '' else upper (substr(trim(sp.LEG_DEC),0,1))end as voyage from sector_master sm, sector_port sp , voyage v ,"
			+ "singleinvoice_bl_dtl bldtl, bill_of_lading_hdr bl where sm.SECTOR_CODE=sp.SECTOR_ID and v.SECTOR_ID=sm.SECTOR_CODE "
			+ "and bldtl.voyage= v.VOYAGE_ID and bldtl.bl_no =bl.BL_NO and bl.pol=sp.PORT_ID  and bldtl.INVOICE_NO=?";

	public final static String vesselVoyage1 = "Select voyage,vessel_name from singleinvoice_bl_dtl,vessel_master "
			+ "where vessel = vessel_code and invoice_no = ?";

	public final static String getPayer = "select company_name from vbusiness_associate where company_code = ?";

	public final static String payershortname = "select trim(MLO_short_name) as mlo from mlo_master where mlo_code=?";

	public final static String getCurrency = "select currency_name from currency_master " + "where currency_code = ?";

	public final static String printInvoice = "select VOYAGE, vessel_name, bl_no from "
			+ "SINGLEINVOICE_BL_DTL, vessel_master, voyage where vessel_code = " + "vessel_id and voyage_id = voyage and INVOICE_NO = ?";

	public final static String printSailingDate = "SELECT TO_CHAR(l.SAILING_DT,'DD-MM-YYYY') as sailing FROM "
			+ " LOADING_SUMMARY l INNER JOIN BILL_OF_LADING_HDR bl ON " + "l.LOADING_ID = bl.LOADING_NO WHERE " + "(bl.BL_NO = ?)";

	public final static String woquery = "SELECT WO_NO from BOOKING_REQUEST_DETAIL WHERE WO_NO is not null and BOOK_DTL_ID IN (SELECT BOOK_DTL_ID FROM LOADING_SUMMARY "
			+ "WHERE LOADING_ID IN (SELECT LOADING_NO FROM bill_of_lading_hdr "
			+ "WHERE BL_NO IN (SELECT BL_NO FROM singleinvoice_bl_dtl WHERE INVOICE_NO = ?)))";

	public final static String fraction = "select currency_fraction from currency_master " + "where currency_code = ?";

	public final static String fileformat = "select ATTACH_FILE_FORMAT,invoice_no from singleinvoice_hdr ,mlo_master where agent=mlo_code and invoice_no=?";

	// Need Change
	public final static String printInvoiceList = "select subtitle subtitle, " + "substr(sur_desc,4,length(sur_desc)-7)  acct_head_name, "
			+ "local amount, usd  AMOUNT_USD, sur_id, POL, POD from " + "VW_INVOICE_QTY_DESC where invoice_no = ? order by "
			+ "sur_id, description, sur_desc";
	public final static String getCurrencyCode = "select CURRENCY from SINGLEINVOICE_HDR where invoice_no = ?";

	public final static String printInvoiceTaxList = "select ACCT_HEAD_NAME,sum(amount) as amount, sum(amount_usd) as amount_usd,ACCT_HEAD_code from singleinvoice_dtl,account_head_master where particulars=ACCT_HEAD_code  and "
			+ " particulars  in('L061412','L061404','L061413') and invoice_no =? group by ACCT_HEAD_NAME,ACCT_HEAD_code ORDER BY ACCT_HEAD_code,ACCT_HEAD_NAME ";

	public final static String portseq = " select PORT_SEQUENCE from LOADING_SUMMARY l,bill_of_lading_hdr b,singleinvoice_bl_dtl s "
			+ " where b.bl_no=s.bl_no and l.loading_id=b.loading_no and invoice_no= ? ";

	// Need Change
	public final static String printPort = "select distinct POL, POD from " + "VW_INVOICE_QTY_DESC where invoice_no = ?";

	public final static String getSailingDate = "SELECT TO_CHAR(l.SAILING_DT,'dd/MM/yyyy') as sailingdt FROM LOADING_SUMMARY l,bill_of_lading_hdr b,singleinvoice_bl_dtl s "
			+ " where b.bl_no=s.bl_no and l.loading_id=b.loading_no and invoice_no= ? ";

	public final static String IndiadubaiRelatedpayer = "	select PAYMENT_COUNTRY from singleinvoice_bl_dtl where invoice_no= ? ";

	public final static String blRelatedpayer = "select * from mlo_master where bl_related='Y' AND MLO_CODE=?";

	public final static String sectorActivity = "select sector_name,activity_name from voyage v,sector_master s,activity_master a where v.sector_id=s.sector_code and v.ACTIVITY_CODE=a.ACTIVITY_CODE AND voyage_ID=?";

	public final static String companyCode = "select distinct c.location as location from sector_master s,voyage v , company_master c WHERE v.sector_id=s.SECTOR_CODE AND c.COMPANY_CODE = sec_company_code and  voyage_id=?";

	/*
	 * Below alternative Queries added for new Loading Summary Table structure
	 */

	public final static String getImcoFiveOneNew = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and "
			+ "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and " + "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0005'";
	public final static String getImcoD20New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D20 <> 0 ";
	
	public final static String getImcoD20NewTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D20 <> 0 ";
	
	public final static String getImcoD20Sector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D20 <> 0 ";
	
	public final static String getImcoD20SectorTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D20 <> 0 ";
	
	public final static String getImcoM20Rate = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 <> 0 ";
	
	public final static String getImcoM20RateTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 <> 0 ";
	
	public final static String getImcoM20RateSector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and M20 <> 0 ";
	
	public final static String getImcoM20RateSectorTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and M20 <> 0 ";	
	
	public final static String getImcoD40New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0 ";
	
	public final static String getImcoD40NewTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0 ";	
	
	public final static String getImcoD40Sector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D40 <> 0 ";
	
	public final static String getImcoD40SectorTrans = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D40 <> 0 ";	
	
	public final static String getImcoM40Rate = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 <> 0 ";
	
	public final static String getImcoM40RateTrans = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 <> 0 ";	
	
	public final static String getImcoM40RateSector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and M40 <> 0 ";
	
	public final static String getImcoM40RateSectorTrans = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ?  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and M40 <> 0 ";
	
	public final static String getImcoM20New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 > 0 ";
	public final static String getImcoM40New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 > 0 ";
	public final static String getflexiImcoNew = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?";

	public final static String getflexiImco20New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and D20 <> 0";
	
	public final static String getflexiImco20Sector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and D20 <> 0";

	public final static String getflexiImco40New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0";
	
	public final static String getflexiImco40Sector = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and D40 <> 0";

	public final static String getImcoNew = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = 'SC0002'";
	public final static String getImcoRI20New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and RI20 > 0 ";
	public final static String getImcoRI40New = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and qpp.POL = ? and qpp.pod = ? and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and RI40 > 0 ";
	public final static String containerlistforOFNew = "select container_type_id,container_type from container_type order by container_type_id";
	public final static String containerQtyNew = "select M20,M40, M45, D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,DI20,DI40,MI20,MI40,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,OOG_SLOT_LOSS,LOADING_ID,special,(m20+m40+m45+d20+d40+d45+r20+r40+oog20+oog40+flexi_20+flexi_40+imco_20+imco_40+oog_slot_loss) tot_cont from LOADING_SUMMARY L, BILL_OF_LADING_HDR B where  B.LOADING_NO = L.LOADING_ID and B.BL_NO = ?";
	public final static String quoteChargesNew = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";
	
	
	
	public final static String  GETPAYE_COUNTRY = "select  pm.payment_center_country paymentCenter "
                               +  "  from  generalinvoice_hdr  sh "
                              +  "   left join payer_master  pm  "
                              +  "   on pm.acct_head_code = sh.mlo where sh.invoice_no = ?";
	
	public final static String  GETPAYE_COUNTRY_DRAFT = "select  pm.payment_center_country paymentCenter "
            +  "  from  generalinvoice_hdr_draft  sh "
           +  "   left join payer_master  pm  "
           +  "   on pm.acct_head_code = sh.mlo where sh.invoice_no = ?";
		
	public final static String quoteChargesSector = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.SECTOR = ? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=? and QPP.SECTOR = ? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";
	
	
	
	public final static String quoteChargesNewSector = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND (QPP.POD = ? or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ? and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";
	
	
	public final static String RI20RI40LoadingQtyNew = "select b.CONTAINER_TYPE,a.QUANTITY from loading_container_type A,container_type B,bill_of_lading_hdr c "
			+ "WHERE c.BL_NO=? and  A.LOADING_ID=c.LOADING_no AND b.CONTAINER_TYPE in('RI20','RI40') and a.CONTAINER_TYPE_ID=b.CONTAINER_TYPE_ID";
	public final static String getSpecialTerm = "SELECT L.SPECIAL FROM BILL_OF_LADING_HDR BLH, LOADING_SUMMARY L WHERE BLH.LOADING_NO=L.LOADING_ID AND BLH.BL_NO=?";
	
	public final static String getShipment = "SELECT L.SHIPMENT FROM BILL_OF_LADING_HDR BLH, LOADING_SUMMARY L WHERE BLH.LOADING_NO=L.LOADING_ID AND BLH.BL_NO=?";
	
	public final static String getTs = "SELECT L.FLAG FROM BILL_OF_LADING_HDR BLH, LOADING_SUMMARY L WHERE BLH.LOADING_NO=L.LOADING_ID AND BLH.BL_NO=?";

	public static final String getPayerPaymentCenter = " select PAYMENT_CENTER_COUNTRY as PAYMENT_COUNTRY from payer_master where payer_code = ? ";

	public static final String getPayerCurrency = " select payer_curr_code as payer_curr_code from payer_master where   payer_code = ? ";

	public final static String getExrateLanka = "select e.CURRENCY as currency, round(value::NUMERIC,3) as round from exchange_rate_table e where   e.CURRENCY='SLR' AND EX_DATE=TO_DATE(?,'DD/MM/YYYY')";

	public static String SEARCH_BULK_INVOICE = "select * from(select a.invoice_no, TO_CHAR(b.invoice_dt,'DD-MM-YYYY') as InvoiceDate,c.vessel_name as Vessel, "
			+ " b.voyage,b.bl_no as blno,a.quotation_no as quotationNo,m.mlo_short_name as customer, "
			+ " p.payer_short_name as payerName,bl.pol,(case when bl.fpod is not null then bl.fpod else bl.pod end) as pod from singleinvoice_hdr a, singleinvoice_bl_dtl b,vessel_master c,mlo_master m, "
			+ " payer_master p,bill_of_lading_hdr bl where bl.bl_no = b.bl_no and b.vessel = c.vessel_code and a.invoice_no = b.invoice_no and m.mlo_code=get_cust_gen_code(a.CUSTOMER) "
			+ " and p.PAYER_CODE=get_payer_gen_code(a.AGENT) and a.SI_COMPANY_CODE in (select c.COMPANY_CODE from company_user c, user_rights_new u where user_id = ? "
			+ " and u.company_user_id = c.company_user_id and u.FORM_PROPERTY_ID='7725') ";

	public static final String GETPAYERMAILID = "select PAYER_FINANCE_EMAIL from payer_master where PAYER_FINANCE_EMAIL is not null and  payer_code = ?";
	
	public static final String GETSLOTCOUNT = "SELECT (CASE WHEN SUM(s_d20 + s_d40 + s_m20 + s_m40 + s_r20 + s_r40 + s_oog20 + s_oog40 + s_ri20 + s_ri40 + s_di20 + s_di40) > 0 THEN 'Y'  ELSE 'N' END ) AS FLAG FROM vw_get_slot_mes_count(?)";

	public static final String SELECT_REMARKS_LOADING = "select remarks from loading_summary where loading_id=?";


	public static final String SELECT_EMPTY_CONT_RATE =
			"select M20,M40,M45 from trans_quot_container_charges  where quotation_no=?  and surcharge_id=?";
	
	public static String SLOT_FOR_INV = "SELECT SLOT_MSG_DTL_ID FROM INV_Container_dtls where ";
	
	public static String UPDATE_SLOT_STATUS = "update slot_msg_dtl set STATUS = ? where  ";

	public static final String check_BL_Exist_in_slot ="select count(*) from slot_msg_dtl  where bill_no IN (select bl_no from bill_of_lading_hdr where loading_no = ?)";	
	
	 public static final String GET_SPECIAL = "select special from loading_summary where loading_id=?";
	 
	 public static final String VW_LOADING_SLOT_WITH_SLOT="select * from vw_loading_vs_slot(?,?)"; 
	 
	 public static final String VW_LOADING_SLOT_WITH_OUT_SLOT="select * from vw_loading_vs_slot(?)"; 
	 
	 public static final String VW_LOADING_vs_BOOKING="select * from vw_loading_vs_booking(?)";
	 
	 public static final String REVERSE_BL_NUMBER="select bl_no,l.pol,l.pod  from loading_summary l inner join bill_of_lading_hdr bl "
	 		+ "on l.loading_id=bl.loading_no  where l.voyage_id =? and l.pol='SOBBO' and l.pod in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') "
	 		+ "and l.mlo='C00167'";

	public static final String VW_LOADING_SLOT_WITH_SLOT_BL = "select * from vw_loading_vs_slot_bl(?)";

	public static final String ALTR_BL_NUMBER(String voyageId,String pol) {
		return "select bl_no,l.pol,l.pod from loading_summary l inner join bill_of_lading_hdr bl on "
			+ "l.loading_id=bl.loading_no  where l.voyage_id ='"+voyageId+"' and "
			+ "l.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') AND "
			+ "L.POL !='"+pol+"'  and l.pod ='SOBBO' "
			+ "and l.mlo='C00167'";
		}
	
	public static final String ALTR_BL_NUMBER_WO(String voyageId,String blNo, String cust, String woNo) {
		return "select bl_no,l.pol,l.pod,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on "
			+ "l.loading_id=bl.loading_no and bl.bl_no != '"+blNo+"' and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
					+ "and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
					+ "where l.voyage_id ='"+voyageId+"' and  "
			+ "L.WO_NO  like '%'||split_part('"+woNo+"','/',1)||'%' "
			+ "and l.mlo='"+cust+"' and null_or_empty(l.slot_code ,'BA1000'::text)='BA1000'::text "
					+ " and ( (null_or_empty(l.special,''::text),null_or_empty(l.billing_terms ,''::text),l.subslot ) in "
			+ " (select null_or_empty(ls.special,''::text),null_or_empty(ls.billing_terms ,''::text),ls.subslot from loading_summary ls where ls.loading_id=get_loading('"+blNo+"') ) ) ";
		}

	public static final String ALTR_BL_NUMBER_WO_HMM(String voyageId,String blNo, String woNo) {
		return "select bl_no,l.pol,l.pod,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on "
			+ "l.loading_id=bl.loading_no and bl.bl_no != '"+blNo+"' and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
					+ "and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
					+ "where l.no_of_teus >0 and l.flag::int <=1 and l.voyage_id ='"+voyageId+"' and "
			+ " (l.pol in ('AEJE1','AEJE2','AEJE3','AEJE4') or l.pod in('AEJE1','AEJE2','AEJE3','AEJE4') )AND "
			+ "L.WO_NO  like '%'||split_part('"+woNo+"','/',1)||'%' "
			+ "and l.mlo='C00207' and null_or_empty(l.slot_code ,'BA1000'::text)='BA1000'::text "
			+ "and ( (null_or_empty(l.special,''::text),null_or_empty(l.billing_terms ,''::text),l.subslot ) in "
			+ " (select null_or_empty(ls.special,''::text),null_or_empty(ls.billing_terms ,''::text),ls.subslot from loading_summary ls where ls.loading_id=(select get_loading('"+blNo+"')) ) )";
		}
	
	public static final String ALTR_BL_NUMBER_ONEOFF(String voyageId,String blNo) {
		return "with a1 as ("
				+ " select ls.voyage_id ,ls.mlo ,ls.pol,ls.pod,ls.fpod,ls.wo_no ,ls.special ,ls.billing_terms ,ls.slot_code ,ls.subslot, ls.invoice_to,null_or_empty(ls.shipment,'FIFO') as shipment from loading_summary ls "
				+ " inner join bill_of_lading_hdr bl  on ls.loading_id=bl.loading_no  where bl.bl_no ='"+blNo+"'"
				+ " ) "
				+ " select bl_no,l.pol,l.pod,l.fpod from loading_summary l join a1 on  (l.voyage_id,l.mlo ,get_port_iso(l.pol),(l.pod),(l.fpod),null_or_empty(l.wo_no,'') ,null_or_empty(l.special,'') ,null_or_empty(l.billing_terms,'') ,l.slot_code ,l.subslot,null_or_empty(l.invoice_to,''),null_or_empty(l.shipment,'FIFO')) in "
				+ " (select a1.voyage_id ,a1.mlo ,get_port_iso(a1.pol),(a1.pod),(a1.fpod),null_or_empty(a1.wo_no,'') ,null_or_empty(a1.special,'') ,null_or_empty(a1.billing_terms,'') ,a1.slot_code ,a1.subslot,null_or_empty(a1.invoice_to,''),null_or_empty(a1.shipment,'FIFO') from a1)  "
				+ "inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
				+ " and bl.bl_no not in (select distinct unnest(array_append(string_to_array(other_bl, ','),bl_no::text)) bl_no  from singleinvoice_bl_dtl where voyage='"+voyageId+"') "
				+ " where  l.no_of_teus >0 and l.flag::int <=1 and (l.special='One-Off Rate' or l.billing_terms='One-Off Rate' ) and l.voyage_id ='"+voyageId+"'  and bl.bl_no != '"+blNo+"' "
				+ " and l.loading_id not in(select COALESCE(NULLIF(loading_id, ''), ref_loading_id) from correction_advise join correction_advise_detail using(fc_advise_no) where ((status  ='W' or status='PA') or ( status='A' and null_or_empty(invoice_no)=false))  ) and get_port_iso(l.pol) in ('AEJEA','INNSA','INMUN','SAJED') and l.pod=a1.pod ";
	}
	
	public static final String MAX_SL_NO = "select max(sl_no) from singleinvoice_bl_dtl where invoice_no =?";

	public static final String SELECT_INV_MAX_SLNO = "select (max(sl_no)+1) as nextSlNo from singleinvoice_dtl  where invoice_no =? ";

	public static final String UPDATE_INVOICE_HDR = "update singleinvoice_hdr set total =(select sum(amount_usd) from singleinvoice_dtl where invoice_no =?), "
			+ "amttotal=(select sum(amount) from singleinvoice_dtl where invoice_no =?) where invoice_no =?";

	
	public final static String GET_PHC_PAYER_MISMATCH = "select phc_payer  from quotation_port_pair where phc_payer is not null and phc_payer !='' " +
			" and shipper_id != phc_payer and quotation_no = ? and pol = ? and pod = ? " ;
	
	public final static String GET_SYSDATE = "select to_char(now(),'dd/mm/yyyy') as systemdate";
	
	public final static String GET_BOOK_DTL_ID = "select l.BOOK_DTL_ID,l.FLAG from BILL_OF_LADING_HDR b join loading_summary l on l.loading_id = b.loading_no where bl_no = ?";
	
	public final static String ADD_LOG_PHC_INVOICE = "insert into PHC_PAYER_INV_LOG( bl_no , phc_inv_no ,   si_inv_no , invoice_dt , phc_payer , created_by , created_dt ) values (?,?,?, to_date(?,'dd-mm-YYYY'),?,?,now()) ";

	public static final String SELECT_INVOICE_BLNO = "select  other_bl from singleinvoice_bl_dtl where invoice_no=?";

	public static final String INSERT_REVENUE_COMPLETION_CLOSE_HAP = "insert into revenue_completion_close (bl_no,revenve_close,remarks,created_date,created_by) values (?,'Not to be Invoiced','Billed in Round HAP Terminal Invoice',now(),?)";
	
	public static final String INSERT_REVENUE_COMPLETION_CLOSE_BTL = "insert into revenue_completion_close (bl_no,revenve_close,remarks,created_date,created_by) values (?,'Not to be Invoiced',?,now(),?)";

	public static final String INSERT_REVENUE_COMPLETION_CLOSE_COMMON = "insert into revenue_completion_close (bl_no,revenve_close,remarks,created_date,created_by) values (?,'Not to be Invoiced',?,now(),?)";
	
	public static final String INSERT_REVENUE_COMPLETION_CLOSE = "insert into revenue_completion_close (bl_no,revenve_close,remarks,created_date,created_by) values (?,'Not to be Invoiced','Billed in Round Voyage BBO Invoice',now(),?)";


	/*public static final String COMPARE_BOOKING_LOADING_COUNT = "with I as("
			+ "select count(*) bcount from booking_request_detail dtl inner join booking_request_header hdr on hdr.book_req_id=dtl.book_req_id  "
			+ "where  mlo='C00167' and ((get_port_iso(pol)='AEJEA' and pod='SOBBO')or (pol='AEKLF' and pod='SOBBO')or  "
			+ "(get_port_iso(pod)='AEJEA' and pol='SOBBO')or (pod='AEKLF' and pol='SOBBO')) and voyage_no =?),"
			+ "J as("
			+ "select count(*) lcount from loading_summary where book_dtl_id in(select book_dtl_id from booking_request_detail dtl inner join booking_request_header hdr on hdr.book_req_id=dtl.book_req_id  "
			+ "where  mlo='C00167' and ((get_port_iso(pol)='AEJEA' and pod='SOBBO')or (pol='AEKLF' and pod='SOBBO')or  "
			+ "(get_port_iso(pod)='AEJEA' and pol='SOBBO')or (pod='AEKLF' and pol='SOBBO')) and voyage_no =?) and approved_dt is not null) "
			+ "select I.bcount-j.lcount from I,J";*/
	public static final String CHECK_CLOSED_VOYAGE="select count(*) as cnt from vessel_arrival_hdr where voyage_id="
			+ "(select voyage_id from voyage where pre_voyage= ? ) and port_sequence::integer=1";
	
	public final static String CHECK_STACK_USAGE_PRMOC_EXIST="select count(*) from loading_summary lo inner join bill_of_lading_hdr bl on lo.loading_id=bl.loading_no where bl.bl_no= ? and shipment='CY/FO' AND lower(SPECIAL)='stack usage' and lower(stack_type)='prmoc'";
	
	public final static String GET_STACK_USAGE_ID="select  'SU'|| nextval('STACK_USAGE_ID_SEQ') as stackUsageId";
	
	
	public static String UPDATE_LEDGER_DTL = "update general_ledger set voyage_code = ?, vessel_code = ?, port_code = ?, pod = ?,customer_code = ?, agent_code = ? where particulars = ? ";
	
	public static String UPDATE_LEDGER_DTLS = "update general_ledger set voyage_code = ?, vessel_code = ?, port_code = ?, pod = ?,customer_code = ?, agent_code = ?, sector_code = ? where particulars = ? ";
	
	public static final String Quantity = "SELECT (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 , (COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) +COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))   AS TOTAL40 FROM LOADING_SUMMARY WHERE LOADING_ID= (select loading_no from bill_of_lading_hdr where bl_no = ?) ";
	
	public final static String getTHCRate = "select sum(coalesce(M20,0)) as M20, sum(coalesce(M40,0)) as M40,sum(coalesce(M45,0)) as M45, " +
			" sum(coalesce(D20,0)) as D20, sum(coalesce(D40,0)) as D40, sum(coalesce(D45,0)) as D45, sur_name as surchargename  from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp,surcharge_master " +
			" where qpp.QUOTATION_NO like 'Q%' and qpp.QUOTATION_NO = ? " +
			" and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = ? AND QPP.POD = ?  and sur_code=qc.SURCHARGE_ID  and qc.SURCHARGE_ID= ?   group by sur_name ";
	
	
	public final static String getVoyageSector = "select sector_id from voyage where voyage_id = ? ";
	
	public final static String payerAcctHeadCode = "select acct_head_code from payer_master where payer_code = ? ";
	
	public final static String getBlSector = "select v.sector_id from voyage v, bill_of_lading_hdr h where v.voyage_id = h.voyage and h.bl_no = ? ";
	
	public final static String getBlSectorCompany = "select s.sec_company_code from voyage v, bill_of_lading_hdr h,sector_master s where v.voyage_id = h.voyage and v.sector_id = s.sector_code and h.bl_no = ? ";
	
	public final static String getWoNo = "select l.wo_no from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? ";
	
	public final static String getQuotSector = "select distinct sector from QUOTATION_PORT_PAIR where quotation_no = ? " +
			" and POL = ? and pod = ? and sector = ? ";
	
	public final static String getLumpSumRate = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and pol = ? and pod = ? ";
	
	public final static String getLumpSumRateSector = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and pol = ? and pod = ? and sector = ? ";
	
	public final static String CHECK_CLOSED_ACTUAL_VOYAGE= "select count(*) from actual_voyage_time where lower(status)='close' and voyage_no =  ? ";
	
	public final static String GET_CONTAINER_WEIGHT="select  count(*) weight from slot_msg_dtl   where bill_no =? and trim(upper(contr_type))='FULL' and slot_size::int=20 and weight>=26";
	
	public final static String GET_CONTAINER_WEIGHT_INMAA="select  count(*) weight from slot_msg_dtl   where bill_no =? and trim(upper(contr_type))='FULL' and slot_size::int=20 and weight>21";
	
	public final static String GET_CONTAINER_WEIGHT1="select count(*) weight from slot_msg_dtl sd "
	+ "inner join slot_msg_hdr on slot_msg_hdr.slot_msg_id =sd.slot_msg_id "
	+ "inner join loading_summary ls on ls.pol=sd.pol and ls.pod=sd.pod and ls.fpod=sd.fpod and ls.mlo=sd.mlo_code and ls.slot_code=sd.slot "
	+ "and ls.subslot=sd.subslot and pol_seq=port_sequence and null_or_empty(ls.stack_type,'')=null_or_empty(sd.stack_type,'') "
	+ "and ls.voyage_id=slot_msg_hdr.voyage_no "
	+ "and loading_id in(select loading_no from BILL_OF_LADING_HDR where BL_NO=? "
	+ ")where  trim(upper(contr_type))='FULL' and slot_size::int=20  and weight>=26";
	
	public final static String GET_CONTAINER_WEIGHT1_INMAA="select count(*) weight from slot_msg_dtl sd "
			+ "inner join slot_msg_hdr on slot_msg_hdr.slot_msg_id =sd.slot_msg_id "
			+ "inner join loading_summary ls on ls.pol=sd.pol and ls.pod=sd.pod and ls.fpod=sd.fpod and ls.mlo=sd.mlo_code and ls.slot_code=sd.slot "
			+ "and ls.subslot=sd.subslot and pol_seq=port_sequence and null_or_empty(ls.stack_type,'')=null_or_empty(sd.stack_type,'') "
			+ "and ls.voyage_id=slot_msg_hdr.voyage_no "
			+ "and loading_id in(select loading_no from BILL_OF_LADING_HDR where BL_NO=? "
			+ ")where  trim(upper(contr_type))='FULL' and slot_size::int=20  and weight>21";
	
	
	public final static String GET_VOYAGE_DATA="select count(*) as countdata from voyage where voyage_id in (select voyage from bill_of_lading_hdr where bl_no=?) and sch_start_date>=to_date('12/03/2017','dd/mm/YYYY') and sector_id='CCG SERVICE'";
	
	public final static String GET_Payer_COUNT ="  select count(*) as count from subslot_payer_mapping where subslot = ? ";
	
	public final static String GET_subslot_payer="  SELECT distinct  payer FROM subslot_payer_mapping where subslot = ?    ";

	public final static String ALTR_BL_NUMBER_GOA_CMB (String pol,String pod,String voyage){
		return "select bl_no,ls.pol,ls.pod from loading_summary ls inner join bill_of_lading_hdr bl on bl.loading_no=ls.loading_id "+ 
				" where ls.pol in("+pol+") and "+
				" ls.pod in ("+pod+") and voyage_id in(select voyage_id from voyage where sector_id ='IWCS') and "+ 
				" voyage_id='"+voyage+"' and get_company(subslot)='BTL'";
	};
	
	public static final String checkSingaporeLoadingOnlyOOG = "select  case when l.no_of_teus=(oog_slot_loss+oog20+2*(oog40)) then 'true' else 'false' end as check  FROM BILL_OF_LADING_HDR BLH, LOADING_SUMMARY L WHERE BLH.LOADING_NO=L.LOADING_ID AND BLH.BL_NO=? "; 

	public static final String select_SubSlotAC_loading ="select subslot from loading_summary  where loading_id  in(select loading_no from bill_of_lading_hdr  where bl_no  =?)";

//	public static final String BTL_quotlistquery = "with a as( " + " SELECT  hdr.bl_no, vq.valid_from,   vq.valid_till, vq.quotation_no, vq.mlo_id, "
//			+ "         to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date,   vq.remarks, vq.shipper_id, vq.sector "
//			+ "    FROM vw_quotation_details vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,   loading_summary l,quotation q  "
//			+ " WHERE vq.pol::text = hdr.pol::text AND   hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text AND vq.pod::text =   CASE "
//			+ "   WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod   ELSE hdr.fpod "
//			+ "             END::text and spm.subslot=l.subslot and spm.payer=vq.shipper_id "
//			+ " and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?) "
//			+ " select distinct a.shipper_id,c.QUOTATION_NO from a,quotation c where   a.quotation_no = c.QUOTATION_NO and (a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL) ";

	public static final String BTL_quotlistquery = "with a as("
			+ "   SELECT  hdr.bl_no, vq.valid_from,   vq.valid_till, vq.quotation_no, vq.mlo_id,           to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date,   vq.remarks, l.invoice_to AS shipper_id, vq.sector "
			+ "      FROM vw_quotation_details vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,   loading_summary l,quotation q "
			+ "       WHERE  hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text"
			+ "	and case "
			+ "	when (vq.sector,get_port_iso(hdr.pol),get_port_iso(null_or_empty(hdr.fpod,hdr.pod))) in ( SELECT inv_quote_pick_iso.service_code, inv_quote_pick_iso.pol_iso, inv_quote_pick_iso.pod_iso FROM inv_quote_pick_iso)"
			+ "	then get_port_iso(vq.pol::text) = get_port_iso(hdr.pol::text) and get_port_iso(vq.pod::text) = get_port_iso(null_or_empty(hdr.fpod,hdr.pod))"
			+ "	WHEN  ((v.sector_id::text, get_port_iso(hdr.pol::text)::text) IN ( SELECT inv_quote_pick_pol_pod_iso.service_code,"
			+ "               inv_quote_pick_pol_pod_iso.port_iso"
			+ "               FROM inv_quote_pick_pol_pod_iso)) and ((v.sector_id::text, get_port_iso(null_or_empty(hdr.fpod, hdr.pod)::text)::text) IN ( SELECT inv_quote_pick_pol_pod_iso.service_code,"
			+ "                inv_quote_pick_pol_pod_iso.port_iso"
			+ "               FROM inv_quote_pick_pol_pod_iso))"
			+ "	THEN get_port_iso(vq.pol::text)::text = get_port_iso(hdr.pol::text)::text and get_port_iso(vq.pod::text)::text = get_port_iso(null_or_empty(hdr.fpod, hdr.pod)::text)::text"
			+ "	WHEN ((v.sector_id::text, get_port_iso(hdr.pol::text)::text) IN ( SELECT inv_quote_pick_pol_pod_iso.service_code,"
			+ "                inv_quote_pick_pol_pod_iso.port_iso"
			+ "               FROM inv_quote_pick_pol_pod_iso)) and ((v.sector_id::text, get_port_iso(null_or_empty(hdr.fpod, hdr.pod)::text)::text) not IN ( SELECT inv_quote_pick_pol_pod_iso.service_code,"
			+ "                inv_quote_pick_pol_pod_iso.port_iso"
			+ "               FROM inv_quote_pick_pol_pod_iso))"
			+ "	THEN get_port_iso(vq.pol::text)::text = get_port_iso(hdr.pol::text)::text and vq.pod::text = null_or_empty(hdr.fpod, hdr.pod)::text"
			+ "	when ((v.sector_id::text, get_port_iso(hdr.pol::text)::text) not IN ( SELECT inv_quote_pick_pol_pod_iso.service_code,"
			+ "                inv_quote_pick_pol_pod_iso.port_iso"
			+ "               FROM inv_quote_pick_pol_pod_iso)) and ((v.sector_id::text, get_port_iso(null_or_empty(hdr.fpod, hdr.pod)::text)::text) IN ( SELECT inv_quote_pick_pol_pod_iso.service_code,"
			+ "                inv_quote_pick_pol_pod_iso.port_iso"
			+ "               FROM inv_quote_pick_pol_pod_iso))"
			+ "	then get_port_iso(vq.pod::text)::text = get_port_iso(null_or_empty(hdr.fpod, hdr.pod)::text)::text and vq.pol::text = hdr.pol::text"
			+ "        ELSE vq.pol::text = hdr.pol::text and vq.pod::text = null_or_empty(hdr.fpod, hdr.pod)::text"
			+ "        END"
			+ "  and spm.subslot=l.subslot and spm.payer=l.invoice_to   and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?"
			+ "   )   select distinct a.shipper_id,c.QUOTATION_NO from a,quotation c where   a.quotation_no = c.QUOTATION_NO and (a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL)";
	
	public static final String containerTEUS = "select  no_of_teus from LOADING_SUMMARY L, BILL_OF_LADING_HDR B where  B.LOADING_NO = L.LOADING_ID and B.BL_NO = ?";
	
	public static final String GET_QUOT_SUBSLOT_TYPE = "select case when (sub_slot is null or sub_slot='' or sub_slot='BA1000') and ('BA1000'=?) then 1 when (sub_slot=?) and (sub_slot!='BA1000') then 1 else 0 end from quotation where quotation_no=?";

	public static final String GET_QUOT_SUBSLOT_TYPE_SING = "select case when (sub_slot='C00925') and ('C00925'=?) then 1 when (sub_slot is null or sub_slot='' or sub_slot!='C00925') and ('C00925'!=?) then 1 else 0 end from quotation where quotation_no=? ";
	
	public static final String GET_thc_payer = "select coalesce(nullif(thc_uqr_payer,''),'') thc_uqr_payer,coalesce(nullif(thc_qahmd_payer,''),'') thc_qahmd_payer,coalesce(nullif(mt_monitor_payer,''),'')  mt_monitor_payer,coalesce(nullif(phc_payer,''),'') phc_payer,null_or_empty(ipa_payer,'') ipa_payer from quotation_port_pair where quotation_no= ? and pol=? and pod=?";

	public final static String Oneoffquotlistquery4 = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL " 
+" AND a.bl_no=? and a.bl_no=b.bl_no and b.actual_payer=a.MLO_id and a.SECTOR = b.SECTOR and a.quotation_no = c.QUOTATION_NO  and c.quotation_type='ONEOFF' ";
	
	public final static String Oneoffquotlistquery4_NEW = "select distinct a.QUOTATION_NO,b.invoice_to as shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL " 
+" AND a.bl_no=? and a.bl_no=b.bl_no and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO  and c.quotation_type='ONEOFF' and (case when c.QUOTATION_NO like '%QO%' then (a.SECTOR = b.SECTOR) else true end ) ";
	
	public static final String CLIENT_TYPE = "select coalesce(client_type,'') from country_master where country_id in (select distinct payer_country_id from payer_master where payer_code = ?)";

	public static final String GET_TAX = "select tsm.tax_type, tax_perc,tax_account_id from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where service_type = ? and service_provided = ? and client_type = ?  and (now()::date  between from_date and  to_date) and tsm.tax_type not in('SST0','SST6')";

	public static final String GET_TAX_STS_MALAYSIA = "select tsm.tax_type, tax_perc,tax_account_id from tax_service_mapping tsm inner join tax on tsm.tax_type = tax.tax_code where service_type = ? and service_provided = ? and client_type = ?  and (now()::date  between from_date and  to_date) and tsm.tax_type in('SST0')";
	
	public static final String SERVICE_TYPE = "select distinct coalesce(service_type,'') from account_head_master where acct_head_code = ?";
	
	public static final String CHK_ALL_IN_RATE = "select coalesce(all_in_rate,'N') from quotation where quotation_no = ?";
	

	public final static String  GETPAYE_COUNTRY_MISC = "select  pm.payment_center_country paymentCenter "
                               +  "  from  miscinvoice_hdr  sh "
                              +  "   left join payer_master  pm  "
                              +  "   on pm.acct_head_code = sh.mlo where sh.invoice_no = ?";
	
	public final static String GET_VESSEL_SKIPPING="select count(*) from  loading_summary where  ( billing_terms='VESSEL SKIPPING' or special ='VESSEL SKIPPING' )  "+
			" and loading_id in (select loading_no from bill_of_lading_hdr where bl_no =?)";

	////// Invoice Automation Query start////////////////
	public final static String INV_VOYAGE_TO_BE_INVOICED = "select distinct  TBL_PBL.VOYAGE_ID,substring(TBL_PBL.VOYAGE_ID,0,position('-' in TBL_PBL.VOYAGE_ID)) vesselCode  from vw_pbl_iso() TBL_PBL order by TBL_PBL.VOYAGE_ID ";

//	public final static String INV_VOYAGE_TO_BE_INVOICED = "select distinct  TBL_PBL.VOYAGE_ID,substring(TBL_PBL.VOYAGE_ID,0,position('-' in TBL_PBL.VOYAGE_ID)) vesselCode  from vw_pbl() TBL_PBL inner join loading_summary on TBL_PBL.loading_id =loading_summary.loading_id     where   TBL_PBL.VOYAGE_ID='BRIZO-0010' order by TBL_PBL.VOYAGE_ID ";

	public final static String GET_TODAY_INV_LIST = "select * from (select invoice_no from singleinvoice_hdr where created_dt  ::date=now()::date and mode='A' and invoice_no  not in(select unnest(string_to_array(string_agg(generated_invoices,','), ',')) from single_invoice_automation_session_list where mail_timing::date=now()::date) union select invoice_no from generalinvoice_hdr where created_dt  ::date=now()::date and mode='A' and invoice_no  not in(select unnest(string_to_array(string_agg(generated_invoices,','), ',')) from single_invoice_automation_session_list where mail_timing::date=now()::date)  )t where invoice_no not in (select invoice_no from mail_sent_invoice  where error_log ='SENT SUCCESS') order by invoice_no  ";

	public final static String GET_AUTOMATED_INVOICE_LIST = "select * from vw_invoice_view() where to_date(invoicedate,'DD-MM-YYYY')=now()::date and invMode='A' and invoice_no not in(select unnest(string_to_array(string_agg(generated_invoices,','), ',')) from single_invoice_automation_session_list where mail_timing::date=now()::date)  order by invoice_no ";

	public final static String INSERT_INV_AUTOMATION_MAIL = "insert into single_invoice_automation_session_list(generated_invoices,mail_timing) values(?,now())";
	///////////////Invoice Automation Query end////////////////
	
	//public final static String GET_UNSENT_AUTO_INV_LIST = "select * from (select invoice_no from singleinvoice_hdr where   mode='A' and invoice_no  not in(select unnest(string_to_array(string_agg(generated_invoices,','), ',')) from single_invoice_automation_session_list ) union select invoice_no from generalinvoice_hdr where   mode='A' and invoice_no  not in(select unnest(string_to_array(string_agg(generated_invoices,','), ',')) from single_invoice_automation_session_list ) )t where invoice_no not in (select invoice_no from mail_sent_invoice  where error_log ='SENT SUCCESS')  order by invoice_no ";

	public final static String GET_UNSENT_AUTO_INV_LIST = "with temp as( "
			+ "select invoice_no,string_agg(distinct error_log,',') as elog from mail_sent_invoice where  null_or_empty(error_log)=false "
			+ "and (invoice_no like '%MIN%' or invoice_no like '%SSI%' or invoice_no like '%MGI%' or invoice_no like '%MSUGI%' or invoice_no like '%SIGI%' or invoice_no like '%PHC%'  or invoice_no like '%THC%') "
			+ "group by  invoice_no "
			+ ") "
			+ ",sentlist as ( "
			+ "select invoice_no,elog from temp where elog like  '%SENT SUCCESS%' "
			+ ") "
			+ ",silist as ( "
			+ "select invoice_no from singleinvoice_hdr where mode='A' and invoice_dt::date>=(now()-interval'1 year')::date "
			+ " and invoice_no not in (select invoice_no from sentlist where invoice_no like '%MIN%' or invoice_no like '%SSI%') "
			+ ") "
			+ ",gilist as ( "
			+ "select invoice_no from generalinvoice_hdr where mode='A'  and invoice_dt::date>=(now()-interval'1 year')::date "
			+ "and invoice_no not in (select invoice_no from sentlist where (invoice_no like '%MGI%' or invoice_no like '%MSUGI%' or invoice_no like '%SIGI%')) "
			+ "),phclist as ( "
			+ "select invoice_no from phc_invoice_hdr where mode='A'  and invoice_dt::date>=(now()-interval'7 day')::date "
			+ "and invoice_no not in (select invoice_no from sentlist where (invoice_no like '%PHC%' or invoice_no like '%THC%')) "
			+ ") "
			+ "select * from silist union select * from gilist union select * from phclist ";
	
	public final static String GET_OOG_SRCH_LIST = "select * from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no  and qpp.pol=? and qpp.pod=? and (d20>0 or d40>0) and surcharge_id='SC0006'";
	
	/////////Invoice subslot automation query start////////////
	public final static String INV_VOYAGE_SUBSLOT_WISE_TO_BE_INVOICED = "select distinct  TBL_PBL.VOYAGE_ID,substring(TBL_PBL.VOYAGE_ID,0,position('-' in TBL_PBL.VOYAGE_ID)) vesselCode  from vw_pbl_iso() TBL_PBL inner join loading_summary on TBL_PBL.loading_id =loading_summary.loading_id where loading_summary.subslot in('C00286','C00312','C01225','C01289','C01224')  order by TBL_PBL.VOYAGE_ID ";
//	public final static String INV_VOYAGE_SUBSLOT_WISE_TO_BE_INVOICED = "select distinct  TBL_PBL.VOYAGE_ID,substring(TBL_PBL.VOYAGE_ID,0,position('-' in TBL_PBL.VOYAGE_ID)) vesselCode  from vw_pbl() TBL_PBL inner join loading_summary on TBL_PBL.loading_id =loading_summary.loading_id where loading_summary.subslot in('C00286','C00312','C01225','C01289','C01224') and TBL_PBL.VOYAGE_ID='ALSF-0013' order by TBL_PBL.VOYAGE_ID ";
	/////////Invoice subslot automation query end////////////
	
	public final static String check_imco = "select case when (di20 +di40  +mi20 +mi40 +ri20 +ri40 +imco_20 +imco_40 +di45 +oogi20 +oogi40)>0 then true else false end from loading_summary  where  loading_id  in(select loading_no from bill_of_lading_hdr where bl_no =? )";

	public final static String get_imco_quote_list = "with a as ( select pol, CASE  WHEN  fpod IS NULL OR  fpod::text = ''::text OR fpod::text = ' '::text THEN pod ELSE fpod END AS pod from bill_of_lading_hdr  where bl_no  = ?) "
			+" select string_agg(distinct qpp.quotation_no , ',') as quot from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp,a where qpp.QUOTATION_NO in(select unnest(string_to_array(?, ','))) and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and QPP.POL = a.pol AND QPP.POD = a.pod and qc.SURCHARGE_ID='SC0002' group by qc.SURCHARGE_ID";
			
	// print preview
	
	public final static String addInvoice_PREVIEW_HDR = "Insert into singleinvoice_hdr_draft (invoice_no, invoice_dt, customer, agent, currency, exchange_rate, status, total, amttotal, created_by, created_dt, payment_terms, quotation_no,SI_COMPANY_CODE,tax_flag,LPO_NO,mode,ref_no) values (?,to_date((to_char(now(),'DD/MM/YYYY')),'DD/MM/YYYY'), GET_CUST_ACCOUNT(?), GET_PAYER_ACCOUNT(?), ?, ?, 'SI', ?, ?, ?, now(), 0, ?, ?,?,?,?,?)";

	public final static String addInvoice3Preview = "insert into singleinvoice_dtl_draft (invoice_no, invoice_dt, sl_no, particulars, description, amount_usd, amount) values (?, now(), ?, ?, ?, ?, ?)";

	public final static String addInvoice2Preview = "insert into invoice_con_dtl_draft (invoice_no, container_id, sur_id, qty, rate,pol,pod,lumpsum_rate,vat_type,vat_perc,vat_amt_aed,vat_exg_rate,of_amount_aed,vat_bc,vat_tc,amount_bc,amount_tc) values (?, ?, ?, ?, ?,?,?,?, ?,?,?,?,?,?,?,?,?)";

	public static final String UPDATE_INVOICE_HDR_PREVIEW = "update singleinvoice_hdr_draft set total =(select sum(amount_usd) from singleinvoice_dtl_draft where invoice_no =?), "
			+ "amttotal=(select sum(amount) from singleinvoice_dtl_draft where invoice_no =?) where invoice_no =?";
	
	public final static String addInvoice1Preview = "insert into singleinvoice_bl_dtl_draft (invoice_no, invoice_dt,sl_no, bl_no,voyage, vessel, status,payment_country) values (?, now(),?, ?, GET_BL_VOYAGE(?), GET_BL_VESSEL(?),'SI',?)";

	public static final String SELECT_INV_MAX_SLNO_PREVIEW = "select (max(sl_no)+1) as nextSlNo from singleinvoice_dtl_draft  where invoice_no =? ";
	
	public static final String DELETE_SINGLE_INV_HDR="delete from singleinvoice_hdr_draft";
	
	public static final String DELETE_SINGLE_INV_DTL="delete from singleinvoice_dtl_draft";
	
	public static final String DELETE_SINGLE_INV_BL_DTL="delete from singleinvoice_bl_dtl_draft";
	
	public static final String DELETE_SINGLE_INV_CON_DTL="delete from invoice_con_dtl_draft";
	
	public static final String GET_PROFORMA_INV_QUOTATION="select quotation_no from (select hdr.quotation_no,h.bl_no from proforma_invoice_request r "
			+ " inner join loading_summary l on l.book_dtl_id = r.book_dtl_id "
			+ " inner join bill_of_lading_hdr h on h.loading_no = l.loading_id and h.bl_no = ? "
			+ " inner join proforma_invoice_bl_dtl dtl on dtl.bl_no = l.book_dtl_id "
			+ " inner join proforma_invoice_hdr hdr on hdr.invoice_no = dtl.invoice_no ) t";
	
	public static final String GET_VOYAGE_ACTIVITY = "select distinct activity_code from voyage where  voyage_id in(select distinct  voyage_id  from loading_summary  where  loading_id =?) limit 1 ";
	
	public static final String CHECK_QUOTE_FOR_PORT_PAIR = "select count(*) from quotation_port_pair where active='Y' and quotation_no=? and pol=? and pod  =? ";
	
	public static final String CHECK_QUOTE_FOR_PORT_PAIR_ISO = "select count(*) from quotation_port_pair where active='Y' and quotation_no=? and get_port_iso(pol)=get_port_iso(?) and get_port_iso(pod)  =get_port_iso(?) ";
	
	public static final String CHECK_INVOICED_COUNT = "select case when ( (?::text  in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') ) or ( ?::text  in (select distinct unnest(array_append(string_to_array(other_bl, ','),bl_no::text)) bl_no  from singleinvoice_bl_dtl where voyage=? ) ) ) then 1 else 0 end as invoicedcount";
	
	public static final String HMM_WO_INV_ALERT_CHECK = "with qt as ( "
			+ "select pol,pod from quotation_port_pair where  quotation_no = ? ), "
			+ "lt as ( "
			+ "select l.pol,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on l.loading_id=bl.loading_no "
			+ "where  (l.pol in ('AEJE1','AEJE2','AEJE3','AEJE4') or l.fpod in('AEJE1','AEJE2','AEJE3','AEJE4') ) and l.mlo='C00207' and "
			+ " bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') and "
			+ " bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) and "
			+ " l.wo_no like '%'||(select split_part(l.wo_no,'/',1) from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? )||'%' "
			+ "),fl as (select * from lt where(pol,fpod) not in (select pol,pod from qt)) "
			+ "select case when count(*)>0 then false else true  end from fl";
	
	public static final String check_TSJALACT = "select case when t_s_jal_act ='Y' then true else false end from quotation where  quotation_no = ? ";
	
	public static final String check_ISO_BASED_INV = "SELECT case when count(*)>0 then true else false end from  inv_quote_pick_iso where service_code =? and  pol_iso=get_port_iso(?) and  pod_iso =get_port_iso(?) ";
	
	public static final String check_ISO_BASED_INV_EITHER_POL_OR_POD = "SELECT case when count(*)>0 then true else false end from  inv_quote_pick_pol_pod_iso where service_code =? and (port_iso=get_port_iso(?) or port_iso=get_port_iso(?) )";
	
	public static final String quoteChargesNew_ISO = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND (get_port_iso(QPP.POD) = get_port_iso(?) or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND get_port_iso(QPP.POD) = get_port_iso(?) and qc.SURCHARGE_ID=? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";
	
	public final static String GET_OOG_SRCH_LIST_ISO = "select * from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no  and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and (d20>0 or d40>0) and surcharge_id='SC0006'";
	
	public final static String getLumpSumRate_ISO = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) ";

	public final static String get_imco_quote_list_iso = "with a as ( select pol, CASE  WHEN  fpod IS NULL OR  fpod::text = ''::text OR fpod::text = ' '::text THEN pod ELSE fpod END AS pod from bill_of_lading_hdr  where bl_no  = ?)  "
			+ " select string_agg(distinct qpp.quotation_no , ',') as quot from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp,a where qpp.QUOTATION_NO in(select unnest(string_to_array(?, ','))) and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(a.pol) AND get_port_iso(QPP.POD) = get_port_iso(a.pod) and qc.SURCHARGE_ID='SC0002' group by qc.SURCHARGE_ID";
	
	public static final String HMM_WO_INV_ALERT_CHECK_ISO = "with qt as ( "
			+ "select pol,pod from quotation_port_pair where  quotation_no = ? ), "
			+ "lt as ( "
			+ "select l.pol,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on l.loading_id=bl.loading_no "
			+ "where  (l.pol in ('AEJE1','AEJE2','AEJE3','AEJE4') or l.fpod in('AEJE1','AEJE2','AEJE3','AEJE4') ) and l.mlo='C00207' and "
			+ " bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') and "
			+ " bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) and "
			+ " l.wo_no like '%'||(select split_part(l.wo_no,'/',1) from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? )||'%' "
			+ "),fl as (select * from lt where(get_port_iso(pol),get_port_iso(fpod) ) not in (select get_port_iso(pol),get_port_iso(pod) from qt)) "
			+ "select case when count(*)>0 then false else true  end from fl";
	
	public final static String getImcoD20SectorTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D20 <> 0 ";
	
	public final static String getImcoD20NewTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D20 <> 0 ";
	
	public final static String getImcoM20RateSectorTrans_iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and M20 <> 0 ";
	
	public final static String getImcoM20RateTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 <> 0 ";
	
	public final static String getImcoD20New_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D20 <> 0 ";
	
	public final static String getImcoD40SectorTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D40 <> 0 ";	
	
	public final static String getImcoD20Sector_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D20 <> 0 ";
	
	public final static String getImcoM20RateSector_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and QPP.SECTOR = ? and M20 <> 0 ";
	
	public final static String getImcoM20Rate_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M20 <> 0 ";
	
	public final static String getImcoD40Sector_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ?  and D40 <> 0 ";
	
	public final static String getImcoD40New_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0 ";
	
	public final static String getImcoD40NewTrans_Iso = "select distinct SURCHARGE_ID from trans_quot_container_charges QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and D40 <> 0 ";
	
	public final static String getImcoM40RateSector_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and M40 <> 0 ";
	
	public final static String getImcoM40RateSectorTrans_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ? and QPP.SECTOR = ? and M40 <> 0 ";
	
	public final static String getImcoM40Rate_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?) and get_port_iso(qpp.pod) = get_port_iso(?) and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 <> 0 ";
	
	public final static String getImcoM40RateTrans_Iso = "select distinct SURCHARGE_ID from QUOTATION_CONTAINER_CHARGES QC, "
			+ "QUOTATION_PORT_PAIR  QPP where QC.quotation_no = ? and " + "qpp.Quotation_no = ? and get_port_iso(qpp.POL) = get_port_iso(?)  and "
			+ "qpp.QPP_ID = QC.QPP_ID AND SURCHARGE_ID = ?  and M40 <> 0 ";	
	
	public final static String getQuotSector_Iso = "select distinct sector from QUOTATION_PORT_PAIR where quotation_no = ? " +
			" and get_port_iso(POL) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) and sector = ? ";

	public static final String GET_thc_payer_Iso = "select coalesce(nullif(thc_uqr_payer,''),'') thc_uqr_payer,coalesce(nullif(thc_qahmd_payer,''),'') thc_qahmd_payer,coalesce(nullif(mt_monitor_payer,''),'')  mt_monitor_payer,coalesce(nullif(phc_payer,''),'') phc_payer,null_or_empty(ipa_payer,'') ipa_payer from quotation_port_pair where quotation_no= ? and get_port_iso(pol)=get_port_iso(?) and get_port_iso(pod)=get_port_iso(?)";

	public final static String surchargeWithoutThcSector_Iso = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";

	public final static String surchargeWithoutThc_Iso = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp where temp.surcharge_id not in (select sur_code from surcharge_master where sur_desc like '%TRANSHIPMENT THC AT JAL%') order by surcharge_id";
	
	public final static String surchargeNewSector_Iso = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.sector = ? and  qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public final static String surchargeNew_Iso = "select surcharge_id from (select distinct qc.surcharge_id from quotation_container_charges qc, quotation_port_pair qpp where qpp.quotation_no like '%QO%' and qpp.quotation_no=? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " UNION ALL "
			+ " (select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and get_port_iso(qpp.pol)=get_port_iso(?) and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no "
			+ " union "
			+ "select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ "  and get_port_iso(qpp.pol)=get_port_iso(?) and qpp.pot=? and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POL = 'AEKLF') "
			+ "UNION "
			+ " select distinct qc.surcharge_id from TRANS_QUOT_CONTAINER_CHARGES qc, quotation_port_pair qpp where qpp.quotation_no= ? "
			+ " and qpp.pot=? and get_port_iso(qpp.pod)=get_port_iso(?) and qpp.qpp_id=qc.qpp_id and qpp.quotation_no=qc.quotation_no and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or QPP.POD = 'AEKLF') "
			+ ")) as temp order by surcharge_id";
	
	public final static String GET_PHC_PAYER_MISMATCH_ISO = "select phc_payer  from quotation_port_pair where phc_payer is not null and phc_payer !='' " +
			" and shipper_id != phc_payer and quotation_no = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) " ;
	
	public final static String quoteChargesSector_Iso = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND (get_port_iso(QPP.POD) = get_port_iso(?) or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.SECTOR = ? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND get_port_iso(QPP.POD) = get_port_iso(?) and qc.SURCHARGE_ID=? and QPP.SECTOR = ? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";
	
	public final static String quoteChargesNewSector_Iso = "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  QUOTATION_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO like '%QO%' and qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND (get_port_iso(QPP.POD) = get_port_iso(?) or QPP.pot='SOBBO') and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION ALL "
			+ "(select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ " from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and get_port_iso(QPP.POL) = get_port_iso(?) AND get_port_iso(QPP.POD) = get_port_iso(?) and qc.SURCHARGE_ID=? and QPP.sector = ? "
			+ " UNION "
			+ "select coalesce(M20,0) as M20, coalesce(M40,0) as M40,coalesce(M45,0) as M45, "
			+ "coalesce(D20,0) as D20, coalesce(D40,0) as D40,coalesce(D45,0) as D45, coalesce(R20,0) as R20, coalesce(R40,0) as R40, "
			+ "coalesce(OOG20,0) as OOG20,coalesce(OOG40,0) as OOG40, coalesce(RI20,0) as RI20,coalesce(RI40,0) as RI40 "
			+ "from  TRANS_QUOT_CONTAINER_CHARGES qc,quotation_port_pair qpp where qpp.QUOTATION_NO = ? "
			+ "and qpp.QUOTATION_NO=qc.QUOTATION_NO and QPP.QPP_ID = QC.QPP_ID and "
			+ "(QPP.POL = 'AEJE1' or QPP.POL = 'AEJE2' or QPP.POL = 'AEJE3' or QPP.POL = 'AEJE4' or QPP.POL = 'AEKLF') AND QPP.POT = 'SOBBO' "
			+ "and (QPP.POD = 'AEJE1' or QPP.POD = 'AEJE2' or QPP.POD = 'AEJE3' or QPP.POD = 'AEJE4' or  QPP.POL = 'AEKLF') "
			+ "and qc.SURCHARGE_ID=?)";
	
	public final static String getLumpSumRateSector_Iso = "select case " +
			" when coalesce(lumpsum_qty1,0) = ? then coalesce(lumpsum_rate1,0) " +
			" when coalesce(lumpsum_qty2,0) = ? then coalesce(lumpsum_rate2,0) " +
			" when coalesce(lumpsum_qty3,0) = ? then coalesce(lumpsum_rate3,0) else '0'::numeric end as lumpsum " +
			" from quotation_port_pair where quotation_no = ? and get_port_iso(pol) = get_port_iso(?) and get_port_iso(pod) = get_port_iso(?) and sector = ? ";
	
	public static String surchargeTHC_LIST = "select sur_code from surcharge_master where upper(sur_name ) like '%THC%' ";
	
	public static String INSERT_PCS_PENDING_LIST = "insert into pcs_slot_invoices (invoice_no,created_by,created_dt,is_pcs_raised) values(?,?,now(),false) ";
	
	public static final String ONE_OFF_GROUP_INV_QUOT_CHECK = "with qt as (  "
			+ "select pol,pod from quotation_port_pair where  quotation_no = ?"
			+ "), a1 as ( "
			+ "select ls.voyage_id ,ls.mlo ,ls.pol,ls.pod,ls.fpod,ls.wo_no ,ls.special ,ls.billing_terms ,ls.slot_code ,ls.subslot, ls.invoice_to,null_or_empty(ls.shipment,'FIFO') as shipment from loading_summary ls "
			+ "inner join bill_of_lading_hdr bl  on ls.loading_id=bl.loading_no  where bl.bl_no =? "
			+ "),  lt as ( "
			+ "select l.pol, l.fpod from loading_summary l join a1 on  (l.voyage_id,l.mlo ,get_port_iso(l.pol),get_port_iso(l.pod),get_port_iso(l.fpod),null_or_empty(l.wo_no,''),null_or_empty(l.special ,''),null_or_empty(l.billing_terms,''),l.slot_code ,l.subslot,null_or_empty(l.invoice_to,''),null_or_empty(l.shipment,'FIFO')) in "
			+ "(select a1.voyage_id ,a1.mlo ,get_port_iso(a1.pol),get_port_iso(a1.pod),get_port_iso(a1.fpod),null_or_empty(a1.wo_no,''),null_or_empty(a1.special,''),null_or_empty(a1.billing_terms,'') ,a1.slot_code,a1.subslot,null_or_empty(a1.invoice_to,''),null_or_empty(a1.shipment,'FIFO') from a1) "
			+ " inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
			+ " and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl)  where   (l.special='One-Off Rate' or l.billing_terms='One-Off Rate' ) and l.voyage_id =? "
			+ "),fl as ( "
			+ "select * from lt where(get_port_iso(pol),get_port_iso(fpod) ) not in (select get_port_iso(pol),get_port_iso(pod) from qt) "
			+ ") "
			+ "select case when count(*)>0 then false else true  end from fl";
	
	public static final String ONE_OFF_GROUP_INV_QUOT_CHECK_ISO = "with qt as (  "
			+ "select pol,pod from quotation_port_pair where  quotation_no = ?"
			+ "), a1 as ( "
			+ "select ls.voyage_id ,ls.mlo ,ls.pol,ls.pod,ls.fpod,ls.wo_no ,ls.special ,ls.billing_terms ,ls.slot_code ,ls.subslot, ls.invoice_to,null_or_empty(ls.shipment,'FIFO') as shipment from loading_summary ls "
			+ "inner join bill_of_lading_hdr bl  on ls.loading_id=bl.loading_no  where bl.bl_no =? "
			+ "),  lt as ( "
			+ "select l.pol, l.fpod from loading_summary l join a1 on  (l.voyage_id,l.mlo ,get_port_iso(l.pol),get_port_iso(l.pod),get_port_iso(l.fpod),null_or_empty(l.wo_no,''),null_or_empty(l.special ,''),null_or_empty(l.billing_terms,'') ,l.slot_code ,l.subslot,null_or_empty(l.invoice_to,''),null_or_empty(l.shipment,'FIFO')) in "
			+ "(select a1.voyage_id ,a1.mlo ,get_port_iso(a1.pol),get_port_iso(a1.pod),get_port_iso(a1.fpod),null_or_empty(a1.wo_no,''),null_or_empty(a1.special,''),null_or_empty(a1.billing_terms,'') ,a1.slot_code ,a1.subslot,null_or_empty(a1.invoice_to,''),null_or_empty(a1.shipment,'FIFO') from a1) "
			+ " inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
			+ " and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl)  where   (l.special='One-Off Rate' or l.billing_terms='One-Off Rate' ) and l.voyage_id =? "
			+ "),fl as ( "
			+ "select * from lt where(get_port_iso(pol),get_port_iso(fpod) ) not in (select get_port_iso(pol),get_port_iso(pod) from qt) "
			+ ") "
			+ "select case when count(*)>0 then false else true  end from fl";
	
	public static final String check_loading_oneoff_group = " with a1 as ( select ls.voyage_id ,ls.mlo ,ls.pol,ls.pod,ls.fpod,ls.wo_no ,ls.special ,ls.billing_terms ,ls.slot_code ,ls.subslot,ls.invoice_to,null_or_empty(ls.shipment,'FIFO') as shipment from loading_summary ls inner join bill_of_lading_hdr bl  on ls.loading_id=bl.loading_no  where bl.bl_no =? )  select case when count(*)>1 then true else false end from loading_summary l  join a1 on  (l.voyage_id,l.mlo ,get_port_iso(l.pol),(l.pod),(l.fpod),null_or_empty(l.wo_no,'') ,null_or_empty(l.special,'') ,null_or_empty(l.billing_terms,'') ,l.slot_code ,l.subslot,null_or_empty(l.invoice_to,''),null_or_empty(l.shipment,'FIFO')) in (select a1.voyage_id ,a1.mlo ,get_port_iso(a1.pol),(a1.pod),(a1.fpod),null_or_empty(a1.wo_no,'') ,null_or_empty(a1.special,'') ,null_or_empty(a1.billing_terms,'') ,a1.slot_code ,a1.subslot,null_or_empty(a1.invoice_to,''),null_or_empty(a1.shipment,'FIFO') from a1) inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%')  and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) where l.no_of_teus>0 and  (l.special='One-Off Rate' or l.billing_terms='One-Off Rate' ) and l.voyage_id =get_bl_voyage(?) and l.loading_id not in(select COALESCE(NULLIF(loading_id, ''), ref_loading_id) from correction_advise join correction_advise_detail using(fc_advise_no) where ((status  ='W' or status='PA') or ( status='A' and null_or_empty(invoice_no)=false)) )    ";

	public static final String HAP_WO_INV_ALERT_CHECK_ISO = "with qt as ( "
			+ "select pol,pod from quotation_port_pair where  quotation_no = ? ), "
			+ "lt as ( "
			+ "select l.pol,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on l.loading_id=bl.loading_no "
			+ "where   l.mlo='C00234' and "
			+ " bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') and "
			+ " bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) and "
			+ " l.wo_no like '%'||(select split_part(l.wo_no,'/',1) from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? )||'%' "
			+ "),fl as (select * from lt where(get_port_iso(pol),get_port_iso(fpod) ) not in (select get_port_iso(pol),get_port_iso(pod) from qt)) "
			+ "select case when count(*)>0 then false else true  end from fl";
	
	public static final String HAP_WO_INV_ALERT_CHECK = "with qt as ( "
			+ "select pol,pod from quotation_port_pair where  quotation_no = ? ), "
			+ "lt as ( "
			+ "select l.pol,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on l.loading_id=bl.loading_no "
			+ "where  l.mlo='C00234' and "
			+ " bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') and "
			+ " bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) and "
			+ " l.wo_no like '%'||(select split_part(l.wo_no,'/',1) from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? )||'%' "
			+ "),fl as (select * from lt where(pol,fpod) not in (select pol,pod from qt)) "
			+ "select case when count(*)>0 then false else true  end from fl";
	
	public static final String ALTR_BL_NUMBER_WO_HAP(String voyageId,String blNo, String woNo) {
		return "select bl_no,l.pol,l.pod,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on "
			+ "l.loading_id=bl.loading_no and bl.bl_no != '"+blNo+"' and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
					+ "and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
					+ "where l.no_of_teus >0 and l.flag::int <=1 and l.voyage_id ='"+voyageId+"' AND "
			+ "L.WO_NO  like '%'||split_part('"+woNo+"','/',1)||'%' "
			+ "and l.mlo='C00234' and null_or_empty(l.slot_code ,'BA1000'::text)='BA1000'::text "
			+ "  and null_or_empty(l.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and null_or_empty(l.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP') "
			+ " and ( (null_or_empty(l.special,''::text),null_or_empty(l.billing_terms ,''::text),l.subslot,l.sailing_dt::date) in "
			+ " (select null_or_empty(ls.special,''::text),null_or_empty(ls.billing_terms ,''::text),ls.subslot,ls.sailing_dt::date from loading_summary ls where ls.loading_id=(select get_loading('"+blNo+"')) ) )";
		}
	
	public static final String ALTR_BL_NUMBER_WO_HAP_SPMSTS_INDVDL_INV(String voyageId,String blNo, String woNo, String quotno) {
		return "select bl_no,l.pol,l.pod,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on "
			+ "l.loading_id=bl.loading_no and bl.bl_no != '"+blNo+"' and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
					+ "and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
					+ "where l.no_of_teus >0 and l.flag::int <=1 and l.voyage_id ='"+voyageId+"' AND "
			+ "L.WO_NO  like '%'||split_part('"+woNo+"','/',1)||'%' "
			+ "and l.mlo='C00234' and null_or_empty(l.slot_code ,'BA1000'::text)='BA1000'::text "
			+ "  and null_or_empty(l.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and null_or_empty(l.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP') "
			+ " and ( (null_or_empty(l.special,''::text),null_or_empty(l.billing_terms ,''::text),l.subslot,l.sailing_dt::date,null_or_empty(l.shipment,'')) in "
			+ " (select null_or_empty(ls.special,''::text),null_or_empty(ls.billing_terms ,''::text),ls.subslot,ls.sailing_dt::date,null_or_empty(ls.shipment,'') from loading_summary ls where ls.loading_id=(select get_loading('"+blNo+"')) ) ) "
			+ "and (l.pol,l.fpod) in(select pol,pod from quotation_port_pair where quotation_no='"+quotno+"') ";
		}
	
	public static final String SAILING_DATE_CHECK_HAP(String voyageId,String blNo, String woNo) {
		return "select case when count(sailingCount)<=1 then true else false end as count from (select count(l.sailing_dt::date) as sailingCount from loading_summary l inner join bill_of_lading_hdr bl on "
			+ "l.loading_id=bl.loading_no and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
					+ "and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
					+ "where l.no_of_teus >0 and l.flag::int <=1 and l.voyage_id ='"+voyageId+"' AND "
			+ "L.WO_NO  like '%'||split_part('"+woNo+"','/',1)||'%' "
			+ "and l.mlo='C00234' and null_or_empty(l.slot_code ,'BA1000'::text)='BA1000'::text "
			+ "  and null_or_empty(l.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and null_or_empty(l.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP') "
			+ " and ( (null_or_empty(l.special,''::text),null_or_empty(l.billing_terms ,''::text),l.subslot,l.sailing_dt::date) in "
			+ " (select null_or_empty(ls.special,''::text),null_or_empty(ls.billing_terms ,''::text),ls.subslot,ls.sailing_dt::date from loading_summary ls where ls.loading_id=(select get_loading('"+blNo+"')) ) ) group by l.sailing_dt::date) x";
		}

	public static final String SAME_ISO_SAILING_DATE_CHECK_HAP(String voyageId,String blNo, String woNo) {
		return "select case when count(pol)<=1 then true else false end as count from (select get_port_iso(l.pol) as pol from loading_summary l inner join bill_of_lading_hdr bl on "
			+ "l.loading_id=bl.loading_no and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
					+ "and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
					+ "where l.no_of_teus >0 and l.flag::int <=1 and l.voyage_id ='"+voyageId+"' AND "
			+ "L.WO_NO  like '%'||split_part('"+woNo+"','/',1)||'%' "
			+ "and l.mlo='C00234' and null_or_empty(l.slot_code ,'BA1000'::text)='BA1000'::text "
			+ "  and null_or_empty(l.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and null_or_empty(l.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP') "
			+ " and ( (null_or_empty(l.special,''::text),null_or_empty(l.billing_terms ,''::text),l.subslot,l.sailing_dt::date) in "
			+ " (select null_or_empty(ls.special,''::text),null_or_empty(ls.billing_terms ,''::text),ls.subslot,ls.sailing_dt::date from loading_summary ls where ls.loading_id=(select get_loading('"+blNo+"')) ) ) group by get_port_iso(l.pol)) x";
		}
	
	public static final String ALTR_BL_NUMBER_WO_HAP_STSSPM(String voyageId,String blNo, String woNo) {
		return "select bl_no,l.pol,l.pod,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on "
			+ "l.loading_id=bl.loading_no and bl.bl_no != '"+blNo+"' and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') "
					+ "and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) "
					+ "where l.no_of_teus >0 and l.flag::int <=1 and l.voyage_id ='"+voyageId+"' AND "
			+ "L.WO_NO  like '%'||split_part('"+woNo+"','/',1)||'%' "
			+ "and l.mlo='C00234' and null_or_empty(l.slot_code ,'BA1000'::text)='BA1000'::text "
			+ "  and null_or_empty(l.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and null_or_empty(l.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP') ";
//			+ " and ( (null_or_empty(l.special,''::text),null_or_empty(l.billing_terms ,''::text),l.subslot ) in "
//			+ " (select null_or_empty(ls.special,''::text),null_or_empty(ls.billing_terms ,''::text),ls.subslot from loading_summary ls where ls.loading_id=(select get_loading('"+blNo+"')) ) )";
		}
	
	public static final String get_port_iso = "select get_port_iso(?)";

	public static final String WO_INV_ALERT_CHECK_ISO = "with qt as ( "
			+ "select pol,pod from quotation_port_pair where  quotation_no = ? ), "
			+ "lt as ( "
			+ "select l.pol,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on l.loading_id=bl.loading_no "
			+ "where   l.mlo=? and "
			+ " bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') and "
			+ " bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) and "
			+ " l.wo_no like '%'||(select split_part(l.wo_no,'/',1) from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? )||'%' "
			+ "),fl as (select * from lt where(get_port_iso(pol),get_port_iso(fpod) ) not in (select get_port_iso(pol),get_port_iso(pod) from qt)) "
			+ "select case when count(*)>0 then false else true  end from fl";

	public static final String WO_INV_ALERT_CHECK = "with qt as ( "
			+ "select pol,pod from quotation_port_pair where  quotation_no = ? ), "
			+ "lt as ( "
			+ "select l.pol,l.fpod from loading_summary l inner join bill_of_lading_hdr bl on l.loading_id=bl.loading_no "
			+ "where  l.mlo=? and "
			+ " bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%') and "
			+ " bl.bl_no not in (select bl_no from singleinvoice_bl_dtl) and "
			+ " l.wo_no like '%'||(select split_part(l.wo_no,'/',1) from loading_summary l, bill_of_lading_hdr h where l.loading_id = h.loading_no and h.bl_no = ? )||'%' "
			+ "),fl as (select * from lt where(pol,fpod) not in (select pol,pod from qt)) "
			+ "select case when count(*)>0 then false else true  end from fl";

	public static final String GL_Narration_update = "update general_ledger set narration = subquery.narration from (with inv_qt as ( "
			+ "select string_agg(distinct subtitle,',') subtitle,invoice_no ,sur_no ,usd from vw_invoice_qty_desc where   invoice_no =? "
			+ "group by invoice_no ,sur_no , usd "
			+ "),gldtls as ( "
			+ "select ledger_no,particulars,account_head,credit,sl_no,voyage_code,customer_code,port_code from general_ledger gl where ledger_dt ::date>=to_date('01/01/2024','dd/mm/yyyy') and (particulars like 'MIN%' or particulars like 'SSI%') and particulars=? "
			+ "),fin as ( "
			+ "select gd.account_head,case when gd.account_head not like '4%' and sl_no=0 then gd.voyage_code||'-'||simcompanyname(gd.customer_code)||'-'||port_code  "
			+ "when gd.account_head not like '4%' and sl_no!=0 then "
			+ "get_acct_name(gd.account_head) "
			+ "else iq.subtitle end as narration ,gd.ledger_no from gldtls gd left join inv_qt iq on gd.particulars=iq.invoice_no and gd.account_head=iq.sur_no and gd.credit=iq.usd::numeric "
			+ "),ss1 as ( "
			+ "select null_or_empty(narration,get_acct_name(account_head)) narration , ledger_no from fin "
			+ ")select  * from ss1) as subquery where general_ledger.ledger_no=subquery.ledger_no ";
}
