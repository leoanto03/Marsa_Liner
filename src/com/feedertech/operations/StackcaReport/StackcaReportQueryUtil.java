package com.feedertech.operations.StackcaReport;

public class StackcaReportQueryUtil {

	public static final String CA_HDR_LIST ="select ca_hdr_no as correctionId,pol as pol,pod as pod,status as status,"
			+ "stack_invoice as stackinvoice,stack_usage_id as stackusage,requested_by as requestby,to_char(requested_dt,'dd/mm/yyyy') as requestdate,rejected_by as rejectby,"
            + "to_char(rejected_dt,'dd/mm/yyyy') as rejecteddate,approved_by as approvedby "
			+ "from stack_usage_ca_hdr ";
	
	
/*	public static final String SEARCH_LIST = "select ca_hdr_no as correctionId,pol as pol,pod as pod,status as status,"
			+ "to_char(requested_dt,'dd/mm/yyyy') as requestdate,"
			+ "stack_invoice as stackinvoice,stack_usage_id as stackusage  from stack_usage_ca_hdr where 1=1";*/
	
	
	public static final String SEARCH_LIST= "select ca_hdr_no as correctionId,pol as pol,pod as pod,status as status,"
	+ "stack_invoice as stackinvoice,stack_usage_id as stackusage,requested_by as requestby,to_char(requested_dt,'dd/mm/yyyy') as requestdate,rejected_by as rejectby,"
	+ "to_char(rejected_dt,'dd/mm/yyyy') as rejecteddate,approved_by as approvedby "
	+ "from stack_usage_ca_hdr where 1=1";

	
	
	
			

	public static final String CA_DTL_LIST = "select ca_hdr_no as correctionId,container_no as cnno,load_port as loadport,"
			+ "distination_port as distinationport,rotation_number as rotationno from stack_usage_ca_dtl where ca_hdr_no=?";


	public static final String get_dynamic_headers = "select (select string_agg( '\"'||sname,'\" numeric ,') || '\" numeric' as sndqry from( select distinct sur_id||'-'||res.container_type_id code ,(select sur_short_name from surcharge_master where sur_code= sur_id)||'-'||(select description from container_type_master ct where ct.container_type_id = res.container_type_id) as sname "
			+ " from (select * from of_invoice_dtl_rp('',?,?,?) where qty!=0 and rate!=0 )res "
			+ " order by sur_id||'-'||res.container_type_id)t)";

			public static final String report_query_1 = "With T as ( SELECT distinct v.vessel_name, LO.VOYAGE_ID, LO.LOADING_ID,null_or_empty(null_or_empty(inv.originalbl,inv1.originalbl),BL.BL_NO) BL_NO, TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY') as SAILING_DT, "
			+ " TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY HH24:MI') as SAILING_DT1,LO.POL L_POL,LO.POD L_POD,LO.FPOD L_FPOD,simcompanyname(LO.MLO) MLONAME,simcompanyname(LO.SLOT_CODE) SLOTNAME, "
			+ " simcompanyname(LO.SUBSLOT) SUBSLOTNAME,simcompanyname(LO.STACK_TYPE) STACKNAME,LO.shipment,LO.billing_terms, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.M20 end L_M20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.M40 end L_M40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.M45 end L_M45, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.D20 end L_D20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.D40 end L_D40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.D45 end L_D45, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.R20 end L_R20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.R40 end L_R40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.RI20 end L_RI20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.RI40 end L_RI40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.OOG20 end L_OOG20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.OOG40 end L_OOG40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.flexi_20 end L_flexi_20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.flexi_40 end L_flexi_40, " 
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.imco_20 end L_imco_20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else lo.imco_40 end L_imco_40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else NO_OF_TEUS end as total_teus, " 
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.TOTAL_WEIGHT end AS Weight, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.MH40 end MH40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.DH40 end DH40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.RH40 end RH40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.DI20 end DI20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else LO.DI40 end DI40, "
			+ " LO.PORT_SEQUENCE, LO.REMARKS,LO.FLAG, case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else "
			+ " LO.OOG_SLOT_LOSS end AS OOG_SLOT_LOSS, VOY.VESSEL_ID, VOY.SECTOR_ID,s.sector_name,LO.special, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else MI20 end MI20, " 
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else MI40 end MI40, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (LO.M20+LO.D20+LO.R20+LO.RI20+LO.OOG20+LO.flexi_20+LO.imco_20) end AS Teus20, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (LO.M40+LO.M45+LO.D40+LO.D45+LO.R40+LO.RI40+LO.OOG40+LO.flexi_40+LO.imco_40) end AS Teus40, "
			+ " null_or_empty(inv.invoice_no,inv1.invoice_no) invoice_no,TO_CHAR(inv.invoice_dt,'DD/MM/YYYY') as invoice_dt,null_or_empty(inv.invoice_amt, "
			+ " inv1.invoice_amt) invoice_amt,case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then '' else ginv.INVOICE_NO end as ginv_invoice_no, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else ginv.INVOICE_AMT end as ginv_amount, "
			+ " phc.invoice_no as phc_invoice_no, "
			+ " TO_CHAR(phc.invoice_dt,'DD/MM/YYYY') as phc_invoice_dt,coalesce(phc.invoice_amt,0) as phc_invoice_amt,DEBITNOTE_NO, " 
			+ " coalesce(DEBITNOTE_AMOUNTUSD,0) as DEBITNOTE_AMOUNTUSD,cn.creditnote_no, coalesce(cn.creditnote_amountusd,0) as creditnote_amountusd,"
			+ " null_or_empty(inv.QUOTATION_NO,inv1.QUOTATION_NO) as QUOTATION_NO, "
			+ " c.mlo_short_name as mlo_name,sl.mlo_short_name as slot_ac_name,ssl.mlo_short_name as subSlotName, "
			+ " qtdtl.*, "
			+ " coalesce(ofc.ocean_freight,0) as ocean_freight, " 
			+ " exvoyage, "
			+ " invt.invoice_no as tInvoiceNo,TO_CHAR(invt.invoice_dt,'DD/MM/YYYY') as tinvoice_dt, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else threvcost.thcrev end thcrev, " 
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else threvcost.cmbcost end cmbcost, " 
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else threvcost.jeacost end jeacost, "
			+ " case when ((LO.pod = LO.fpod and LO.flag in( '0','1')) or null_or_empty(inv.originalbl,inv1.originalbl) like '%A') then 0 else (-1)*thft.freightinvoi end freightinvoi, " 
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (-1)*legthft.firstleg end firstleg, "
			+ " case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else legthsec.amount end secleg FROM LOADING_SUMMARY LO " 
			+ " join VOYAGE VOY on LO.VOYAGE_ID = VOY.VOYAGE_ID "
			+ " join vessel_master v on v.vessel_code=VOY.VESSEL_ID " 
			+ " join SECTOR_MASTER s on VOY.SECTOR_ID=s.sector_code "
			+ " join mlo_master c on lo.MLO=c.mlo_code "
			+ " join mlo_master sl on lo.SLOT_CODE=sl.mlo_code " 
			+ " join mlo_master ssl on lo.SUBSLOT=ssl.mlo_code "
			+ " left join bill_of_lading_hdr BL on LO.loading_id=BL.loading_no " 
			+ " left join vsi_si_amount inv on inv.loading_no=LO.loading_id "
			+ " and inv.pol=BL.pol and inv.pod=(case when lo.fpod is not null then lo.fpod else lo.pod end) " 
			+ " left join vsi_si_amount inv1 on inv1.loading_no=LO.loading_id and inv1.pol=BL.pol and "
			+ " get_port_iso(inv1.pod)=(case when lo.fpod is not null then get_port_iso(lo.fpod) else get_port_iso(lo.pod) end) " 
			+ " left join vsi_gi_amount_dul ginv on ginv.loading_no=LO.loading_id "
			+ " left join phc_AMOUNT_frightmaifest phc on phc.loading_no=lo.loading_id " 
			+ " left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.invoice_no like '%'||inv.invoice_no||'%' " 
			+ " left join creditnote_amtusd_frightmaifest cn on cn.invoice_no like '%'||inv.invoice_no||'%' " 
			+ " left join vw_ocean_freight ofc on ofc.invoice_no=null_or_empty(inv.invoice_no,inv1.invoice_no) " 
			+ " left join vsi_si_amount_transhipment invt on invt.loading_id=lo.loading_id "
			+ " left join TBL_trans_revenue_cost threvcost on threvcost.loading_id=lo.loading_id " 
			+ " left join trans_freight_account thft on thft.loading_no=lo.loading_id and null_or_empty(inv.invoice_no,inv1.invoice_no)=thft.invoice_no " 
			+ " left join trans_freight_account_leg legthft on legthft.loading_no=lo.loading_id "
			+ " left join trans_freight_account_leg legthsec on legthsec.loading_no=lo.loading_id "
			+ " left join quotationmlos_qpp_tues qtdtl on qtdtl.quotation_no = inv1.quotation_no and qtdtl.quotation_no = inv.quotation_no "
			+ " and LO.POL=qtdtl.pol and LO.FPOD=qtdtl.pod ";

			public static final String report_query_final = ") "
			+ " ) "
			+ " select t.*,coalesce(inv_amount,'0.0') as " 
			+ " unbilledInvoiceAmount,inv_dtl.* from t "
			+ " left join prov_frt_amt_voyage on t.voyage_id = prov_frt_amt_voyage.voyage and t.loading_id = prov_frt_amt_voyage.loading_id_prv " 
			+ " left join inv_dtl on inv_dtl.bl=t.BL_NO ";

			public static final String VoyageDropDown = "select distinct voyage_id as id,voyage_id as text from  voyage order by voyage_id ";

}



