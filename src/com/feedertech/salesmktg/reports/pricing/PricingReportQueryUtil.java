package com.feedertech.salesmktg.reports.pricing;

public class PricingReportQueryUtil {

	public static String GET_CURRENT_RATE_ON_FILE_QUOT = "select  QPP.terms_of_shipment,QPP.QUOTATION_NO, QPP.QPP_ID,SIMCOMPANYNAME(Q.MLO_ID) CUSTOMER,GET_PAYER_SHORTNAME(QPP.SHIPPER_ID) PAYER,POL,POD,'' as pot, "
			+ "SECTOR,to_char(QPP.VALID_FROM,'dd/mm/yyyy') VALID_FROM,to_char(QPP.VALID_TILL,'dd/mm/yyyy') VALID_TILL, "
			+ "M20 OFM20, "
			+ "			  M40 OFM40, M45 OFM45, D20 OFD20,D40 OFD40,D45 OFD45, IMCOM20,IMCOM40,IMCOM45,IMCOD20, IMCOD40,IMCOD45,R20 OFR20,R40 OFR40, "
			+ "         FLEXID20, FLEXID40, FLEXID45, CBRD20, CBRD40, CBRD45,PHCM20, "
			+ "			  PHCM40, PHCM45, PHCD20, PHCD40, PHCD45,THCM20, THCM40, THCM45, THCD20, THCD40, THCD45 "
			+ "       ,  tsthcm20, tsthcm40,tsthcm45,  tsthcd20, tsthcd40, tsthcd45  "
			+ "			  from QUOTATION Q "
			+ "INNER JOIN QUOTATION_PORT_PAIR QPP on QPP.QUOTATION_NO=Q.QUOTATION_NO "
			+ "INNER JOIN QUOTATIONMLOS_TUES QCC on QCC.QUOTATION_NO=QPP.QUOTATION_NO and QCC.QPP_ID=QPP.QPP_ID "
			+ " where Q.ACTIVE='Y' and QPP.active='Y' AND POL IS NOT NULL AND POD IS NOT NULL";

	public static String GET_CURRENT_RATE_ON_FILE_TRANS_QUOT = "select  QPP.terms_of_shipment,QPP.QUOTATION_NO, QPP.QPP_ID,SIMCOMPANYNAME(Q.MLO_ID) CUSTOMER,GET_PAYER_SHORTNAME(Q.SHIPPER_ID) PAYER,POL,POD,POT, "
			+ "SECTOR,to_char(QPP.VALID_FROM,'dd/mm/yyyy') VALID_FROM,to_char(QPP.VALID_TILL,'dd/mm/yyyy') VALID_TILL, "
			+ "M20 OFM20, "
			+ "			  M40 OFM40, M45 OFM45, D20 OFD20,D40 OFD40,D45 OFD45, IMCOM20,IMCOM40,IMCOM45,IMCOD20, IMCOD40,IMCOD45,R20 OFR20,R40 OFR40, "
			+ "         FLEXID20, FLEXID40, FLEXID45, CBRD20, CBRD40, CBRD45,PHCM20, "
			+ "			  PHCM40, PHCM45, PHCD20, PHCD40, PHCD45,THCM20, THCM40, THCM45, THCD20, THCD40, THCD45 "
			+ "        ,tsthcm20, tsthcm40,tsthcm45,  tsthcd20, tsthcd40, tsthcd45   "
			+ "			  from QUOTATION Q "
			+ "INNER JOIN QUOTATION_PORT_PAIR QPP on QPP.QUOTATION_NO=Q.QUOTATION_NO "
			+ "INNER JOIN QUOTATIONMLOS_TRANS_TUES QCC on QCC.QUOTATION_NO=QPP.QUOTATION_NO and QCC.QPP_ID=QPP.QPP_ID "
			+ " where Q.ACTIVE='Y' and QPP.active='Y' AND POL IS NOT NULL AND POD IS NOT NULL";

	public static String GET_QUOTATION_SURCHARGES = "SELECT quotation_no,QPP_ID FROM QUOTATION_CONTAINER_CHARGES  WHERE SURCHARGE_ID =?";

	public static String GET_TRANS_QUOT_SURCHARGES = "SELECT quotation_no,QPP_ID FROM TRANS_QUOT_CONTAINER_CHARGES  WHERE SURCHARGE_ID =?";

	public static String GET_CURRENT_RATE_ON_FILE_TRANS_QUOT_DOHA = "select   QPP.QUOTATION_NO, QPP.QPP_ID,SIMCOMPANYNAME(Q.MLO_ID) CUSTOMER,GET_PAYER_SHORTNAME(Q.SHIPPER_ID) PAYER,POL,POD,POT, "
			+ "SECTOR,to_char(QPP.VALID_FROM,'dd/mm/yyyy') VALID_FROM,to_char(QPP.VALID_TILL,'dd/mm/yyyy') VALID_TILL,qpp.TERMS_OF_SHIPMENT, "
			+ "M20 OFM20, "
			+ "			  M40 OFM40, M45 OFM45, D20 OFD20,D40 OFD40,D45 OFD45, IMCOM20,IMCOM40,IMCOM45,IMCOD20, IMCOD40,IMCOD45,R20 OFR20,R40 OFR40, "
			+ "         FLEXID20, FLEXID40, FLEXID45, CBRD20, CBRD40, CBRD45,PHCM20, "
			+ "			  PHCM40, PHCM45, PHCD20, PHCD40, PHCD45,THCM20, THCM40, THCM45, THCD20, THCD40, THCD45 "
			+ "        ,tsthcm20, tsthcm40,tsthcm45,  tsthcd20, tsthcd40, tsthcd45   "
			+ "			  from QUOTATION Q "
			+ "INNER JOIN QUOTATION_PORT_PAIR QPP on QPP.QUOTATION_NO=Q.QUOTATION_NO "
			+ "INNER JOIN QUOTATIONMLOS_TRANS_TUES_DOHA QCC on QCC.QUOTATION_NO=QPP.QUOTATION_NO and QCC.QPP_ID=QPP.QPP_ID "
			+ " where Q.ACTIVE='Y' AND POL IS NOT NULL AND POD IS NOT NULL";

	public static String GET_TENDER_VOLUME_REPORT = "select * from VW_TENDER_SHARE_VOLUM where pol is not null and pod is not null";

	public static String GET_TRANS_COST = "select C.CONTAINER_NO,ACCOUNT,C.POL,C.POD,C.FPOD,C.STORAGE_CHARGES,SIMCOMPANYNAME(CUSTOMER) CUSTOMER,VOYAGE,l.SAILING_DT,VE.VESSEL_NAME,C.OTHER_CHARGES from TRANS_CONTAINER_COST C "
			+ "INNER JOIN loading_summary l on L.VOYAGE_ID=C.VOYAGE AND L.POL=C.POL AND L.POD=C.POD AND L.FPOD=C.FPOD "
			+ "AND L.MLO=C.CUSTOMER "
			+ "INNER JOIN VOYAGE V ON V.VOYAGE_ID=C.VOYAGE " + "INNER JOIN VESSEL_MASTER VE ON  VE.VESSEL_CODE=V.VESSEL_ID where VOYAGE is not null";

	public static String GET_QUOTATION_DATA = "select * from VW_QUOTATION_DATA where pol is not null";

	public static String GET_COMP_QUOT_JV = "SELECT POL, POD,quotation_no,D20,D40,M20,M40,ISD20,ISD40,ISM20,ISM40,isjvtariffno,BID20,BID40,BIM20,BIM40,bijvtariffno,SIMCOMPANYNAME(MLO) CUSTOMER,to_char(SAILING_DT,'dd/mm/yyyy') SAILINGDT,teus FROM VW_COMP_QUOT_JV_TARIFF WHERE POL IS NOT NULL";
	
	public static String JV_VS_INVOICE="select jv.*,(invoice_amt-rev)  diff from vw_jv_vs_inv(?,?,?) jv";
	
	public static String JV_VS_INVOICE_TOTAL_AMOUNT="  select sum(invoice_amt) invoice_amt,sum(rev) rev,sum(invoice_amt-rev) diff from  vw_jv_vs_inv(?,?,?)";
	
	public static String GET_CURRENT_RATE_ON_VS_JV=" select quotation_no, quot_pol, quot_pod,  to_char(quot_valid_from,'dd/MM/YYYY') quot_valid_from,to_char(quot_valid_till,'dd/MM/YYYY') quot_valid_till,qm20,qm40,qm45,qd20,qd40,qd45,qr20,qr40,qimcom20,qimcom40,qimcod20,qimcod40,qcustomer, "+
 "jv_tariff_no, jv_pol, jv_pod,to_char(jv_valid_from,'dd/MM/YYYY')  jv_valid_from,to_char(jv_valid_till,'dd/MM/YYYY') jv_valid_till,jm20,jm40, jm45, jd20,jd40,jd45,jr20,jr40,jimcom20,jimcom40,jimcod20,jimcod40,jvcustomer,terms_of_shipment,shipper_id ,SECTOR  from vw_current_quot_vs_JV  where 1=1 ";
	
	public static String JV_VS_PENDINGINVOCE="select * from vw_jv_vs_pblinv(?,?,?) jv";
	
	public static String voyages=" select voyage_id as id, voyage_id as text  from voyage order by voyage_id ";
	
	public static String voyagespol= "with a as (\r\n" + 
			"select port_sequence polseq, 'ROB'::text as pol, 'Y'::text rob from voyage_port  limit 1   \r\n" + 
			"   )\r\n" + 
			"   , b as ( \r\n" + 
			"select port_sequence polseq, from_port_id pol , 'N'::text rob from voyage_port  where voyage_id = ? and from_port_id !='' and  is_next_voyage  = 'N'   order by port_sequence ASC \r\n" + 
			")\r\n" + 
			"select  * from a union all select * from b";
	
	public static String voyagespod= "with tmp1 as\r\n" + 
			" (\r\n" + 
			"  select distinct pod_seq podseq,pod , voyage_id from   voyage_pol_pod_seq  where  voyage_id = ? order by pod_seq asc\r\n" + 
			"\r\n" + 
			" ),\r\n" + 
			" tmp2 as (\r\n" + 
			"\r\n" + 
			"   select distinct podseq,pod from tmp1 t1 \r\n" + 
			"   inner join voyage_port vp on vp.voyage_id = t1.voyage_id \r\n" + 
			"   where is_next_voyage  = 'N'\r\n" + 
			" )\r\n" + 
			"\r\n" + 
			" select * from  tmp2 order by podseq asc";
	
	public static String tuesVale = " select coalesce(sum(no_of_teus),'0.0') from loading_summary where (billing_terms = 'DF' or  billing_terms ='SWAP') and pol = ? and fpod = ? and voyage_id = ? and port_sequence =  ? and pod_seq = ?";
	
	public static String weightVale = " select coalesce(sum(total_weight),'0.0') from loading_summary where (billing_terms = 'DF' or  billing_terms ='SWAP')  and  pol = ? and fpod = ? and voyage_id = ? and port_sequence =  ? and pod_seq = ?";
	
	public static String teus = " select df_teus from df_quotation dq inner join df_quotation_port_pair dfp on dfp.quotation_no = dq.quotation_no where dfp.pol = ?  ";
	
	public static String refteus = " select coalesce(sum(r20),'0') from loading_summary where (billing_terms = 'DF'  or  billing_terms ='SWAP') and pol = ?  and voyage_id = ?  ";
	
	public static String refrate = " select coalesce(dqcc.d20,'0')::int from df_quotation dq inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no where dqcc.surcharge_id = 'SC0003' and dqpp.qpp_id = dqcc.qpp_id and dqpp.pol = ? ";
	
	public static String imcoteus = " select coalesce(sum(imco_20),'0') from loading_summary where (billing_terms = 'DF' or  billing_terms ='SWAP') and pol = ?  and voyage_id = ?  ";
	
	public static String imcoweight = " select dqcw.weight from df_quotation dq inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no inner join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id and dqcc.qpp_id = dqcw.qpp_id and dqpp.pol = ? limit 1 ";

	public static String imcorate = " select coalesce(dqcc.d20,'0')::int from df_quotation dq inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no where dqcc.surcharge_id = 'SC0002' and dqpp.qpp_id = dqcc.qpp_id and dqpp.pol = ? ";
	
	public static String flexiteus = " select coalesce(sum(flexi_20),'0') from loading_summary where   (billing_terms = 'DF' or  billing_terms ='SWAP') and pol = ?  and voyage_id = ?  ";
	
	public static String flexirate = " select coalesce(dqcc.d20,'0')::int from df_quotation dq inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no where dqcc.surcharge_id = 'SC0032' and dqpp.qpp_id = dqcc.qpp_id and dqpp.pol = ? ";

	
	
	public static final String m20Value = "select  m20 from loading_summary where (billing_terms = 'DF' or  billing_terms ='SWAP') and  pol = ? and fpod = ?  and voyage_id = ?";
	public static final String m40Value = "select  m40+m45 as m40  from loading_summary where ( billing_terms = 'DF' or  billing_terms ='SWAP') and  pol = ? and fpod = ?  and voyage_id = ?";
	public static final String d20Value = "select  d20 from loading_summary  where  ( billing_terms = 'DF' or  billing_terms ='SWAP' )  and  pol = ? and fpod = ?  and voyage_id = ?";
	public static final String d40Value = "select  d40 from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and  pol = ? and fpod = ?  and voyage_id = ?";

	public static final String teuspolpod = "select df_teus as dftesus from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator ";
	
	public static final String m20ratepolpod = "select m20 from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator ";

	public static final String d20ratepolpod = "select d20 from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator ";

	public static final String twgtpolpod = "select dfweight from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator";


	
	public static final String countteuspolpod = "select  count (*) from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator ";
	
	public static final String countm20ratepolpod = "select  count (*) from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator ";

	public static final String countm40ratepolpod = "select  count (*) from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator  ";

	public static final String twgtteuspolpod = "select  count (*) from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator ";



	/*public static String getdfpolpod_LIST(String voyage) {
		
		
		String str1 = "select distinct from_port_id dfpol, Lead(from_port_id,1)  OVER ( ORDER BY from_port_id)  as dfpod from voyage_port where voyage_id = '"+voyage+"' and from_port_id !='' order by from_port_id";
		return str1;
	}*/
	
	/*public static String getdfpolpod_LIST(String voyage) {
	
		String str1 = "select distinct port_sequence, from_port_id dfpol, Lead(from_port_id,1)  OVER ( ORDER BY port_sequence)  as dfpod from voyage_port where voyage_id = '\"+voyage+\"' and from_port_id !='' order by port_sequence ";
		

	return str1;
	}*/
	
	public static String getdfpolpod_LIST(String voyage) {
		String str1 = "select port_sequence, from_port_id dfpol,to_port_id dfpod  from voyage_port  where voyage_id = '"+voyage+"'  and is_next_voyage = 'N' order by port_sequence ASC";
	
		return str1;
	}
	
	public static final String teuspolpod1 = "select df_teus as dftesus from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer  ";
	
	public static final String m20ratepolpod1 = "select m20 from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer ";

	public static final String m40ratepolpod1 = "select m40 from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id  inner join mlo_master mm on mm.acct_head_code = dfq.customer";

	public static final String twgtpolpod1 = "select dfweight from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id  inner join mlo_master mm on mm.acct_head_code = dfq.customer ";


	
	public static final String countteuspolpod1 = "select  count (*) from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id  inner join mlo_master mm on mm.acct_head_code = dfq.customer ";
	
	public static final String countm20ratepolpod1 = "select  count (*) from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer ";

	public static final String countm40ratepolpod1 = "select  count (*) from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer ";

	public static final String twgtteuspolpod1 = "select  count (*) from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id  inner join mlo_master mm on mm.acct_head_code = dfq.customer ";

	public static final String refteus1 = " select coalesce(sum(r20) + sum(r40) + sum(ri20) + sum(ri40) ,'0') from loading_summary where ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and pod = ? and voyage_id = ?  ";
	
	public static final String refrate1 = "select coalesce(dqcw.weight,'0')::int from df_quotation dq  \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where  dqcw.surcharge_id = 'REFER' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ? ";

	
	public static final  String imcoteus1 = " select  coalesce( sum(coalesce((ri20 *1),0) + coalesce((ri40 *2),0) + coalesce((di20 *1),0) + coalesce((di40 *2),0) + coalesce((di45 *2),0) + coalesce((mi20 *1),0) + coalesce((mi40 *2),0) ),0)  from loading_summary where ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and pod = ?  and voyage_id = ?  ";
	
	public static final String imcoweight1 = " select dqcw.weight from df_quotation dq inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no inner join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id and dqcc.qpp_id = dqcw.qpp_id and dqpp.pol = ? and dqpp.pod = ? limit 1 ";

	public static final String imcorate1 = "select coalesce(sum(dqcw.weight),'0')::int from df_quotation dq  \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?";

	public static final String flexiteus1 = " select coalesce(sum(flexi_20),'0') from loading_summary where ( billing_terms = 'DF' or  billing_terms ='SWAP') and pol = ? and pod =? and voyage_id = ?  ";
	
	public static final String flexirate1 = " select coalesce(dqcc.d20,'0')::int from df_quotation dq inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no where dqcc.surcharge_id = 'SC0032' and dqpp.qpp_id = dqcc.qpp_id and dqpp.pol = ? and dqpp.pod = ? ";

	public static final String weightValeforcust = "select coalesce(sum(total_weight),'0.0') from loading_summary where ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and fpod = ? and voyage_id = ?  and mlo in( select unnest( string_to_array(?, ',') ) ) and port_sequence =  ? and pod_seq = ?";

	public static final String tuesValeforcust = "select coalesce(sum(no_of_teus),'0.0') from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and fpod = ? and voyage_id = ? and mlo in( select unnest( string_to_array(?, ',') ) ) and port_sequence =  ? and pod_seq = ?";

	public static final String refteus1cust = "select coalesce(sum(r20) + sum(r40) + sum(ri20) + sum(ri40) ,'0') from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and pod = ? and voyage_id = ? and mlo in( select unnest( string_to_array(?, ',') ) ) ";
	public static final String refrate1custcount = "select count(*) from df_quotation dq  \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where  dqcw.surcharge_id = 'REFER' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?  and  mm.mlo_code in(select unnest( string_to_array(?, ',') ) )";

	public static final String refrate1cust = "select coalesce(dqcw.weight,'0')::int from df_quotation dq  \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where  dqcw.surcharge_id = 'REFER' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?  and  mm.mlo_code in(select unnest( string_to_array(?, ',') ) )";

	public static final String refteuscust = "select coalesce(sum(r20),'0') from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ?  and voyage_id = ? and mlo = ? ";

	public static final String refratecust = "select coalesce(dqcc.d20,'0')::int from df_quotation dq \r\n" + 
			"inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where dqcc.surcharge_id = 'SC0003' and dqpp.qpp_id = dqcc.qpp_id and dqpp.pol = ? and mm.mlo_code =?";

	public static final String imcoteus1cust = "select  coalesce( sum(coalesce((ri20 *1),0) + coalesce((ri40 *2),0) + coalesce((di20 *1),0) + coalesce((di40 *2),0) + coalesce((di45 *2),0) + coalesce((mi20 *1),0) + coalesce((mi40 *2),0) ),0)  from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and pod = ?  and voyage_id = ? and mlo in( select unnest( string_to_array(?, ',') ) ) ";

	public static final String imcoweight1cust = "select dqcw.weight from df_quotation dq\r\n" + 
			"inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no \r\n" + 
			"inner join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id and dqcc.qpp_id = dqcw.qpp_id and dqpp.pol = ? and dqpp.pod = ? and mm.mlo_code =? limit 1 ";

	public static final String imcorate1cust = "select coalesce(sum(dqcw.weight),'0')::int from df_quotation dq  \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ? and mm.mlo_code =?";

	public static final String imcoteuscust = "select coalesce(sum(imco_20),'0') from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ?  and voyage_id = ? and mlo = ?";

	public static final String imcoweightcust = "select dqcw.weight from df_quotation dq \r\n" + 
			"inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"inner join mlo_master mm on mm.acct_head_code = dq.customer \r\n" + 
			"where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id and dqcc.qpp_id = dqcw.qpp_id and dqpp.pol = ? and mm.mlo_code =? limit 1";

	public static final String imcoratecust = "select coalesce(dqcc.d20,'0')::int from df_quotation dq \r\n" + 
			"inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"inner join mlo_master mm on mm.acct_head_code = dq.customer \r\n" + 
			"where dqcc.surcharge_id = 'SC0002' and dqpp.qpp_id = dqcc.qpp_id and dqpp.pol = ? and mm.mlo_code =?";

	public static final String flexiteus1cust = " select coalesce(sum(flexi_20),'0') from loading_summary where ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and pod =? and voyage_id = ? and mlo = ?";

	public static final String flexirate1cust = "select coalesce(dqcc.d20,'0')::int from df_quotation dq \r\n" + 
			"inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where dqcc.surcharge_id = 'SC0032' and dqpp.qpp_id = dqcc.qpp_id and dqpp.pol = ? and dqpp.pod = ? and mm.mlo_code =?";

	public static final String flexiteuscust = "select coalesce(sum(flexi_20),'0') from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP') and pol = ?  and voyage_id = ? and and mlo = ? ";

	public static final String flexiratecust = "select coalesce(dqcc.d20,'0')::int from df_quotation dq \r\n" + 
			"inner join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no \r\n" + 
			"inner join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"inner join mlo_master mm on mm.acct_head_code = dq.customer \r\n" + 
			"where dqcc.surcharge_id = 'SC0032' and dqpp.qpp_id = dqcc.qpp_id and dqpp.pol = ? and mm.mlo_code =?";

	public static final String tuesRobValeforcust = "with a as (  select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ?)  and is_next_voyage='Y' and from_port_id= ? ),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(sum(no_of_teus),'0.0') dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and ( billing_terms = 'DF'  or  billing_terms ='SWAP') and mlo in( select unnest( string_to_array(?, ',') ) ) \r\n" + 
			") \r\n" + 
			"select  coalesce(sum(no_of_teus),'0.0')- (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and mlo in(  select unnest( string_to_array(?, ',') ) )";

	public static final String tuesRobVale = "with a as (  select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ?)  and is_next_voyage='Y' and from_port_id= ? ),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(sum(no_of_teus),'0.0') dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP') \r\n" + 
			") \r\n" + 
			"select  coalesce(sum(no_of_teus),'0.0')- (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP') ";

	public static final String weightRobValeforcust = "with a as (  select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ?)  and is_next_voyage='Y' and from_port_id= ? ),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(sum(total_weight),'0.0') dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and mlo in( select unnest( string_to_array(?, ',') ) ) \r\n" + 
			") \r\n" + 
			"select  coalesce(sum(total_weight),'0.0')- (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and mlo in( select unnest( string_to_array(?, ',') ) ) ";

	public static final String weightRobVale = "with a as (  select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ?)  and is_next_voyage='Y' and from_port_id= ? ),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(sum(total_weight),'0.0') dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP' ) \r\n" + 
			") \r\n" + 
			"select  coalesce(sum(total_weight),'0.0')- (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP' ) ";

	public static final String countnextVoy = "select count(*) from voyage_port  where  voyage_id = ?  and is_next_voyage = 'Y' ";

	public static final String refrate1Count = "select count(*) from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no \r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer \r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator \r\n" + 
			"where  dqcw.surcharge_id = 'REFER' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?  and  mm.mlo_code =? and  mm1.mlo_code= ?";


	public static final String imcorate1Count = "select count(*) from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no \r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer \r\n" + 
			"where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?";

	public static final String countmtratepolpod = "select count(*) from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator ";

	public static final String mtratepolpod = "select mt_teus from df_quotation dfq inner join df_quotation_port_pair dfp on dfp.quotation_no = dfq.quotation_no inner join df_quot_container_charges dfc on dfc.quotation_no = dfq.quotation_no and dfp.qpp_id=dfc.qpp_id inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator ";


	public static String getdfpolpodREFER_LIST(String voyage) {
		
		String str1 = "select port_sequence, from_port_id dfpol,to_port_id dfpod  from voyage_port  where voyage_id = '"+voyage+"'  and  to_port_id!='' order by port_sequence ASC";
		
		return str1;
	}


	public static String getdfpolpodIMCO_LIST(String voyage) {
       String str1 = "select port_sequence, from_port_id dfpol,to_port_id dfpod  from voyage_port  where voyage_id = '"+voyage+"'  and  to_port_id!='' order by port_sequence ASC";
		
		return str1;
	}
	
	public static final String imcoteusone5cust = "select  coalesce( sum(coalesce((imco_20 *1),0) + coalesce((imco_40 *2),0) ),0)  from loading_summary where ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and pod = ?  and voyage_id = ? and mlo in( select unnest( string_to_array(?, ',') ) )";

	public static final String imcoteusone5 = "select  coalesce( sum(coalesce((imco_20 *1),0) + coalesce((imco_40 *2),0) ),0)  from loading_summary where ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and pod = ?  and voyage_id = ? ";

	public static final String imcorate15Count = "select count(*) from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no \r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer \r\n" + 
			"where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?";

	public static final String imcorate15cust = "select coalesce(sum(dqcw.weight),'0')::int from df_quotation dq  \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where dqcw.surcharge_id = 'IMCO 5.1' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ? and mm.mlo_code =?";

	public static final String imcorate15 = "select coalesce(sum(dqcw.weight),'0')::int from df_quotation dq\r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no   \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"where dqcw.surcharge_id = 'IMCO 5.1' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?";

	public static final String GET_CONTAINERLIST = "select shdr.voyage_no as voyageno,container_no as containerno,container_type as sltsize,pol ,pod , mlo_shrt_name ||' - '||mlo_name as custname,weight::numeric(5, 2) as conweight from slot_msg_dtl sdtl\r\n" + 
			"left join slot_msg_hdr shdr on shdr.slot_msg_id = sdtl.slot_msg_id \r\n" + 
			"left join mlo_master mm on mm.mlo_code = sdtl.mlo_code \r\n" + 
			"where voyage_no = ? and ( sdtl.remarks = 'DF'  or sdtl.remarks = 'SWAP' ) order by mlo_shrt_name ASC ";

	public static final String GET_CONTAINERLIST_CUST = "select shdr.voyage_no as voyageno,container_no as containerno,container_type as sltsize,pol ,pod , sdtl.mlo_shrt_name ||' - '||mm.mlo_name as custname,weight::numeric(5, 2) as conweight from slot_msg_dtl sdtl\r\n" + 
			"left join slot_msg_hdr shdr on shdr.slot_msg_id = sdtl.slot_msg_id \r\n" + 
			"left join mlo_master mm on mm.mlo_code = sdtl.mlo_code \r\n" + 
			"where voyage_no = ? and sdtl.mlo_code in(select unnest( string_to_array(?, ',') ) ) and ( sdtl.remarks = 'DF'  or sdtl.remarks = 'SWAP' ) order by  pod ASC ";

	public static final String GET_CustData = "select String_agg(mlo_short_name ||' - '||mlo_name,',') as custname from mlo_master  where mlo_code in(select unnest( string_to_array(?, ',') )  )";

	public static final String getDfCount = "select count(*) from loading_summary where voyage_id = ?  and ( billing_terms  = 'DF'  or billing_terms  = 'SWAP' )";

	public static final String getDfCountCust = "select count(*) from loading_summary where voyage_id = ? and mlo in(select unnest( string_to_array(?, ',') ) )  and ( billing_terms  = 'DF'  or billing_terms  = 'SWAP' )";

	public static final String tuesRobMTValeforcust = "with a as (  \r\n" + 
			"select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ? )  and is_next_voyage='Y' and from_port_id= ? \r\n" + 
			"),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP') and mlo in( select unnest( string_to_array(?, ',') ) ) \r\n" + 
			") \r\n" + 
			"select  coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) - (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP') and mlo in( select unnest( string_to_array(?, ',') ) ) ";

	public static final String tuesRobMTVale = "with a as (  \r\n" + 
			"select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ? )  and is_next_voyage='Y' and from_port_id= ? \r\n" + 
			"),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP')\r\n" + 
			") \r\n" + 
			"select  coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) - (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP')";


	
	public static final String tuesRobLDValeforcust = "with a as (  \r\n" + 
			"select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ? )  and is_next_voyage='Y' and from_port_id= ? \r\n" + 
			"),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP') and mlo in( select unnest( string_to_array(?, ',') ) ) \r\n" + 
			") \r\n" + 
			"select  coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) - (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP') and mlo in( select unnest( string_to_array(?, ',') ) )";

	public static final String tuesRobLDVale = "with a as (  \r\n" + 
			"select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ? )  and is_next_voyage='Y' and from_port_id= ? \r\n" + 
			"),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP')\r\n" + 
			") \r\n" + 
			"select  coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) - (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and ( billing_terms = 'DF' or  billing_terms ='SWAP')";

	public static final String MTtuesValeforcust = "select coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and fpod = ? and voyage_id = ? and mlo in( select unnest( string_to_array(?, ',') ) ) and port_sequence =  ? and pod_seq = ?";

	public static final String MTtuesVale = "select coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) from loading_summary where (billing_terms = 'DF' or  billing_terms ='SWAP') and pol = ? and fpod = ? and voyage_id = ? and port_sequence =  ? and pod_seq = ?";

	public static final String LDtuesValeforcust = "select coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and fpod = ? and voyage_id = ? and mlo in( select unnest( string_to_array(?, ',') ) ) and port_sequence =  ? and pod_seq = ?";

	public static final String LDtuesVale = "select coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) from loading_summary where (billing_terms = 'DF' or  billing_terms ='SWAP') and pol = ? and fpod = ? and voyage_id = ? and port_sequence =  ? and pod_seq = ?";


	public static final String tuesRobValeforslot = "with a as (  select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ?)  and is_next_voyage='Y' and from_port_id= ? ),\r\n" + 
			" port_teus as (\r\n" + 
			" select  coalesce(sum(no_of_teus),'0.0') dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence  and slot_code =? \r\n" + 
			" )  \r\n" + 
			" select  coalesce(sum(no_of_teus),'0.0')- (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and slot_code =?";

	public static final String tuesRobValeforcustslot = "with a as (  select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ?)  and is_next_voyage='Y' and from_port_id= ? ),\r\n" + 
			" port_teus as (\r\n" + 
			" select  coalesce(sum(no_of_teus),'0.0') dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code =? \r\n" + 
			" )  \r\n" + 
			" select  coalesce(sum(no_of_teus),'0.0')- (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code =?";

	
	
	public static final String weightRobValeforslot = " with a as (  select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ?)  and is_next_voyage='Y' and from_port_id= ? ),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(sum(total_weight),'0.0') dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence  and slot_code =?\r\n" + 
			") select  coalesce(sum(total_weight),'0.0')- (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence  and slot_code =?";
	public static final String weightRobValeforcustslot = " with a as (  select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ?)  and is_next_voyage='Y' and from_port_id= ? ),\r\n" + 
			"port_teus as (\r\n" + 
			"select  coalesce(sum(total_weight),'0.0') dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and  mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code =?\r\n" + 
			") select  coalesce(sum(total_weight),'0.0')- (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code =?";



	public static final String tuesRobMTValeforslot = "with a as (select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ? )  and is_next_voyage='Y' and from_port_id= ? \r\n" + 
			"),port_teus as (select  coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence  and slot_code =? )select  coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) - (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence  and slot_code =?";
	
	
	public static final String tuesRobMTValeforcustslot = "with a as (select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ? )  and is_next_voyage='Y' and from_port_id= ? \r\n" + 
			"),port_teus as (select  coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code =? )select  coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) - (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code =?";


	
	public static final String tuesRobLDValeforslot = "with a as ( select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ? )  and is_next_voyage='Y' and from_port_id= ? ),port_teus as ( select  coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and slot_code =?) select  coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) - (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence  and slot_code =?";
	public static final String tuesRobLDValeforcustslot = "with a as ( select voyage_id,from_port_id ,port_sequence  from voyage_port where voyage_id in (select pre_voyage from voyage where voyage_id= ? )  and is_next_voyage='Y' and from_port_id= ? ),port_teus as ( select  coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) dis from loading_summary l,a  where   l.voyage_id =a.voyage_id and l.pod_seq::integer<=a.port_sequence and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code =?) select  coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) - (select dis from port_teus) from loading_summary l,a  where  l.voyage_id =a.voyage_id and l.port_sequence::integer<a.port_sequence and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code =?";


	public static final String tuesValeforslot = "select coalesce(sum(no_of_teus),'0.0') from loading_summary where   pol = ? and fpod = ? and voyage_id = ? and slot_code = ? and port_sequence =  ? and pod_seq = ?  ";
	public static final String tuesValeforcustslot = "select coalesce(sum(no_of_teus),'0.0') from loading_summary where   pol = ? and fpod = ? and voyage_id = ? and slot_code = ? and port_sequence =  ? and pod_seq = ? and mlo in( select unnest( string_to_array(?, ',') ) ) ";

	
	public static final String weightValeforslot = "select coalesce(sum(total_weight),'0.0') from loading_summary where pol = ? and fpod = ? and voyage_id = ?  and slot_code = ? and port_sequence =  ? and pod_seq = ?  ";
	public static final String weightValeforcustslot = "select coalesce(sum(total_weight),'0.0') from loading_summary where pol = ? and fpod = ? and voyage_id = ?  and slot_code = ? and port_sequence =  ? and pod_seq = ? and mlo in( select unnest( string_to_array(?, ',') ) ) ";

	
	public static final String MTtuesValeforslot = "select coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) from loading_summary where  pol = ? and fpod = ? and voyage_id = ? and slot_code = ? and port_sequence =  ? and pod_seq = ?  ";
	public static final String MTtuesValeforcustslot = "select coalesce(coalesce(sum(m20),0) + coalesce((sum(m40) + sum(m45) )*2,0),0) from loading_summary where  pol = ? and fpod = ? and voyage_id = ? and slot_code = ? and port_sequence =  ? and pod_seq = ? and mlo in( select unnest( string_to_array(?, ',') ) ) ";

	public static final String LDtuesValeforslot = "select coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) from loading_summary where  pol = ? and fpod = ? and voyage_id = ? and slot_code = ? and port_sequence =  ? and pod_seq = ?  ";

	public static final String LDtuesValeforcustslot = "select coalesce(coalesce((sum(d20) + sum(r20) + sum(oog20))*1,0) + coalesce((sum(d40) + sum(d45) + sum(r40) + sum(oog40))*2,0),0) from loading_summary where  ( billing_terms = 'DF' or  billing_terms ='SWAP' ) and pol = ? and fpod = ? and voyage_id = ? and slot_code = ? and mlo in( select unnest( string_to_array(?, ',') ) ) and port_sequence =  ? and pod_seq = ?";

	public static final String refteus1slot = "select coalesce(sum(r20) + sum(r40) + sum(ri20) + sum(ri40) ,'0') from loading_summary where  pol = ? and pod = ? and voyage_id = ?   and slot_code=? ";
	public static final String refteus1custslot = "select coalesce(sum(r20) + sum(r40) + sum(ri20) + sum(ri40) ,'0') from loading_summary where  pol = ? and pod = ? and voyage_id = ? and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code=? ";


	public static final String imcoteus1slot = "select  coalesce( sum(coalesce((ri20 *1),0) + coalesce((ri40 *2),0) + coalesce((di20 *1),0) + coalesce((di40 *2),0) + coalesce((di45 *2),0) + coalesce((mi20 *1),0) + coalesce((mi40 *2),0) ),0)  from loading_summary where   pol = ? and pod = ?  and voyage_id = ?  and slot_code =?";
	public static final String imcoteus1custslot = "select  coalesce( sum(coalesce((ri20 *1),0) + coalesce((ri40 *2),0) + coalesce((di20 *1),0) + coalesce((di40 *2),0) + coalesce((di45 *2),0) + coalesce((mi20 *1),0) + coalesce((mi40 *2),0) ),0)  from loading_summary where   pol = ? and pod = ?  and voyage_id = ? and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code =?";


	public static final String imcoteusone5slot = "select  coalesce( sum(coalesce((imco_20 *1),0) + coalesce((imco_40 *2),0) ),0)  from loading_summary where  pol = ? and pod = ?  and voyage_id = ?  and slot_code = ?";
	public static final String imcoteusone5custslot = "select  coalesce( sum(coalesce((imco_20 *1),0) + coalesce((imco_40 *2),0) ),0)  from loading_summary where  pol = ? and pod = ?  and voyage_id = ? and mlo in( select unnest( string_to_array(?, ',') ) ) and slot_code = ?";


	public static final String GET_CONTAINERLIST_SLOT = "select shdr.voyage_no as voyageno,container_no as containerno,container_type as sltsize,pol ,pod , sdtl.mlo_shrt_name ||' - '||mm.mlo_name as custname,weight::numeric(5, 2) as conweight from slot_msg_dtl sdtl \r\n" + 
			"left join slot_msg_hdr shdr on shdr.slot_msg_id = sdtl.slot_msg_id \r\n" + 
			"left join mlo_master mm on mm.mlo_code = sdtl.mlo_code\r\n" + 
			"left join mlo_master mm1 on mm1.mlo_code = sdtl.slot\r\n" + 
			"where voyage_no = ? and sdtl.mlo_code= ?  and sdtl.slot = ? order by  pod ASC";

	
/*	public static final String getDfCountslot = "select count(*) from loading_summary where voyage_id = ? and mlo in(select unnest( string_to_array(?, ',') ) ) and slot_code = ? ";*/

	public static final String getDfCountslot = "select count(*) from loading_summary where voyage_id = ? and slot_code = ? ";
	public static final String dfldnrate = "select rate from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer where mm.mlo_code in(select unnest( string_to_array(?, ',') ) )order by quotation_no DESC limit 1";
	
	public static final String dfldnrate1 ="select rate from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where mm1.mlo_code  =? order by quotation_no DESC limit 1";
	public static final String dfldnratecountcust = "select rate from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer where mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) order by quotation_no DESC limit 1";

	public static final String dfldnvolume = "select df_teus from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer where mm.mlo_code = ? order by quotation_no DESC limit 1";
	public static final String dfldnvolume1 = "select df_teus from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator  where mm1.mlo_code = ? order by quotation_no DESC limit 1";

	public static final String dfmtrateCOUNT = " select count(*)  from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer where mm.mlo_code   in( select unnest( string_to_array(?, ',') ) ) ";

	//public static final String dfmtrate = "select mt_rate from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer where mm.mlo_code = ? group by dfq.quotation_no,quotation_no limit 1 ";

	public static final String dfmtrate = "select mt_rate::numeric(5,2) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator \r\n" + 
			"where  mm.mlo_code in( select unnest( string_to_array(?, ',') ) ) order by quotation_no DESC limit 1";
	/*public static final String dfmtratecount = "select count(*) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator \r\n" + 
			"where  mm.mlo_code in (?) ";*/
	/*public static String dfmtrate(String customerid) {
		//String str1 = "select port_sequence, from_port_id dfpol,to_port_id dfpod  from voyage_port  where voyage_id = '"+voyage+"'  and is_next_voyage = 'N' order by port_sequence ASC";
	 	String str1	= "select mt_rate from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer where mm.mlo_code = '"+customerid+"'group by dfq.quotation_no,quotation_no limit 1 ";
		return str1;
	}*/
	public static final String dfmtvolumecustcount = "select count(*) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer where mm.mlo_code = in( select unnest( string_to_array(?, ',') ) )";

	public static final String dfmtvolume = "select mt_teus::numeric(5,2) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer where mm.mlo_code  in( select unnest( string_to_array(?, ',') ) ) order by quotation_no DESC limit 1";
	public static final String dfmtvolumecount = "select count(*) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer where mm.mlo_code = ? ";
	public static final String refrate1custslotcount = "select count(*) from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator\r\n" + 
			"where  dqcw.surcharge_id = 'REFER' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?  and  mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and  mm1.mlo_code= ?";
	public static final String refrate1custslot = "select coalesce(dqcw.weight,'0')::int from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator\r\n" + 
			"where  dqcw.surcharge_id = 'REFER' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?  and  mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and  mm1.mlo_code= ?";
	public static final String refrate1slot = "select coalesce(dqcw.weight,'0')::int from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator\r\n" + 
			"where  dqcw.surcharge_id = 'REFER' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?   and  mm1.mlo_code= ?";
	public static final String refrate1slotcount = "select count(*) from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator\r\n" + 
			"where  dqcw.surcharge_id = 'REFER' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?   and  mm1.mlo_code= ?";
	/*public static final String refrate1slot = "select coalesce(dqcw.weight,'0')::int from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator\r\n" + 
			"where  dqcw.surcharge_id = 'REFER' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?  and  mm.mlo_code =? and  mm1.mlo_code= ?";*/

	public static final String imcorate1slot = "select coalesce(sum(dqcw.weight),'0')::int from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no   \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer \r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator \r\n" + 
			" where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ? and  mm1.mlo_code  =?";
	/*public static final String imcorate1slot = "select coalesce(sum(dqcw.weight),'0')::int from df_quotation dq \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no   \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer \r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator \r\n" + 
			" where dqcw.surcharge_id = 'IMCO' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ? and mm.mlo_code =? and  mm1.mlo_code  =?";
*/
	public static final String imcorate15slot = "select coalesce(sum(dqcw.weight),'0')::int from df_quotation dq  \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator\r\n" + 
			"where dqcw.surcharge_id = 'IMCO 5.1' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ?  and  mm1.mlo_code  =?";
	
	public static final String imcorate15custslot = "select coalesce(sum(dqcw.weight),'0')::int from df_quotation dq  \r\n" + 
			"left join df_quotation_port_pair dqpp on dq.quotation_no = dqpp.quotation_no  \r\n" + 
			"left join df_quot_container_charges dqcc on dqcc.quotation_no = dqpp.quotation_no\r\n" + 
			"left join df_quot_container_weights dqcw on dqcw.quotation_no = dqcc.quotation_no\r\n" + 
			"left join mlo_master mm on mm.acct_head_code = dq.customer\r\n" + 
			"left join mlo_master mm1 on mm1.acct_head_code = dq.slot_operator\r\n" + 
			"where dqcw.surcharge_id = 'IMCO 5.1' and dqpp.qpp_id = dqcc.qpp_id  and dqcw.qpp_id = dqcc.qpp_id  and dqpp.pol = ? and dqpp.pod = ? and mm.mlo_code =? and  mm1.mlo_code  =?";


	public static final String dfmtrateslot = "select mt_rate from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator \r\n" + 
			"where  mm1.mlo_code  =? order by quotation_no DESC limit 1";
	public static final String dfmtratecustslot = "select mt_rate from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator \r\n" + 
			"where mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and mm1.mlo_code  =? order by quotation_no DESC limit 1";
	public static final String dfmtratecustslotcount = "select count(*) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator \r\n" + 
			"where mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and mm1.mlo_code  =? ";


	public static final String dfmtvolumeSlot = "select mt_teus from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where  mm1.mlo_code = ? order by quotation_no DESC limit 1";
	public static final String dfmtvolumecustSlot = "select mt_teus from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and mm1.mlo_code = ? order by quotation_no DESC limit 1";
	public static final String dfmtvolumecustSlotcount = "select count(*) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and mm1.mlo_code = ?";

	public static final String dfldnrateslot = "select rate from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where  mm1.mlo_code = ? order by quotation_no DESC limit 1";
	public static final String dfldnratecustslot = "select rate from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and mm1.mlo_code = ? order by quotation_no DESC limit 1";
	public static final String dfldnratecustslotcount = "select count(*) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and mm1.mlo_code = ? ";

	public static final String dfldnrateslotcount = "select count(*) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where mm1.mlo_code = ?";

	public static final String dfldnvolumeslot = "select df_teus from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where mm1.mlo_code = ? order by quotation_no DESC limit 1";
	public static final String dfldnvolumeslotcount = "select count(*)  from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where  mm1.mlo_code = ? ";
	public static final String dfldnvolumecustslot = "select df_teus from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and mm1.mlo_code = ? order by quotation_no DESC limit 1";
	public static final String dfldnvolumecustslotcount = "select count(*) from df_quotation dfq inner join mlo_master mm on mm.acct_head_code = dfq.customer inner join mlo_master mm1 on mm1.acct_head_code = dfq.slot_operator where mm.mlo_code in(select unnest( string_to_array(?, ',') ) ) and mm1.mlo_code = ? ";


    public static final String getDfCountslotcust = "select count(*) from loading_summary where voyage_id = ? and mlo in(select unnest( string_to_array(?, ',') ) ) and slot_code = ? ";





}
