package com.feedertech.finance.invoice.pcsinvoicegenerate;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDAO;
import com.feedertech.operations.loading.finalloadingsummary.FinalLoadingSummaryQueryUtil;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

@Repository
public class PcsInvoiceGenerateDAOImpl implements PcsInvoiceGenerateDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	private final static Logger LOGGER = LoggerFactory.getLogger(PcsInvoiceGenerateDAOImpl.class);
	private static PcsInvoiceGenerateDAOImpl instance;
	@Autowired
	DataSource dataSource;
	
	@Autowired
	PHCInvoiceNewDAO objPHCInvoiceDAO;
	
	@Autowired
	GeneralInvoiceDao objGeneralInvoiceDao;

	@Override
	public ArrayList showInvoiceList(InvoiceGenerationValue viewlist,String mode) throws CustomException {
		String blnoquery = null;
//		if (viewlist.getVoyageId() != null && !viewlist.getVoyageId().isEmpty()) {
			blnoquery = PcsInvoiceGenerateQuery.blnolistquery + " where true ";
//		}

		ArrayList billnoList = getBillNoList(blnoquery, viewlist,mode);

		ArrayList viewlistpage = getQuotationList(billnoList, viewlist);

		return viewlistpage;
	}

	private ArrayList getBillNoList(String blnoquery, InvoiceGenerationValue invoiceGenerateVal,String mode) {

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		ArrayList<String> billNoList = new ArrayList();
		try {
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//			String userId = userDetails.getUserId();
//			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
//				if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
//					blnoquery = blnoquery + " and c.pol||'-'||trim(c.PORT_SEQUENCE)='" + invoiceGenerateVal.getPol().trim() + "' "
//							+ " and c.pod||'-'||trim(c.POD_SEQ)='" + invoiceGenerateVal.getPod().trim() + "'";
//				} else {
//					blnoquery = blnoquery + "  and c.pol||'-'||trim(c.PORT_SEQUENCE)='" + invoiceGenerateVal.getPol().trim() + "' ";
//				}
//			} else if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
//				blnoquery = blnoquery + " and a.pod='" + invoiceGenerateVal.getPod().substring(0, invoiceGenerateVal.getPol().length() - 2) + "'";
//			}

			blnoquery = blnoquery + " and c.slot_code ='BA1000'  and c.no_of_teus > 0 "
					+ " and null_or_empty(c.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP') and null_or_empty(c.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP') "
//					+ " and (case when a.sector='UAE-UMQ' and a.mlo='C00301' then (c.special='SWAP' or c.billing_terms='SWAP') else c.special!='SWAP' and c.billing_terms!='SWAP' end ) "
//					+ "and c.LOADING_ID not in (select loading_id from loading_summary where special in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP') "
//					+ " or billing_terms in ('DF','D/F','Not to be Invoiced','SWAP','SLOT SWAP')) "
					+ " and b.bl_no not in(select distinct quotation_no from generalinvoice_hdr  where upper(subject) like '%PCS%' and null_or_empty(inv_quotation )=false and quotation_no like 'BL%')"
					+ " and c.remarks not like '%LCA1%'   ";
					

				/*if(!userId.equals("E108")){
					blnoquery = blnoquery + " and (a.mlo,c.pol,c.pod) not in(select mlo_id,pol,pod  from quotation, quotation_port_pair where quotation.quotation_no=quotation_port_pair.quotation_no and is_private='Y')";
				}*/
			if(!mode.isEmpty() && mode.equals("A")){
				blnoquery = blnoquery + "  and null_or_empty(c.special,'') not in ('DF','D/F','Not to be Invoiced','SLOT SWAP','SWAP') and null_or_empty(c.billing_terms,'') not in ('DF','D/F','Not to be Invoiced', 'SLOT SWAP','SWAP')  "
						+ "and (c.LOADING_ID not in (select unnest(string_to_array(string_agg(loading_restrict,','), ',')) from exclude_voyage_inv_automation where loading_restrict !='' and loading_restrict is not null )) "
						+ "and ((c.voyage_id,c.subslot) not in(select voyage,subslot from exclude_voyage_inv_automation where voyage!='' and voyage is not null and subslot !='' and subslot is not null)) "
						+ "and ((c.voyage_id,c.pol) not in(select voyage,pol from exclude_voyage_inv_automation where voyage!='' and voyage is not null and pol !='' and pol is not null)) "
						+ "and ((select count(*) from (select invoice_no   from correction_advise  where invoice_no is not null and invoice_no!='' and fc_advise_no in(select fc_advise_no from correction_advise_detail where  ref_loading_id = c.loading_id))a)=0) "
						+ " and (c.LOADING_ID not in ( select loading_id from loading_summary  where ( r20 +r40 )>0 and voyage_id in(select voyage_id  from voyage where  sector_id in('GALEX','CIX') ) )) " ;
			}
			
			blnoquery = blnoquery +" and  ((select count(*) from (select loading_no from correction_advise where (status  ='W' or status='PA') and loading_no= c.loading_id)at)=0)"
					+ " and (split_part(c.voyage_id, '-', 1) not in (select distinct vessel from exclude_voyage_inv_automation where vessel!='' and vessel is not null)) \" "
			+ " order by c.PORT_SEQUENCE,b.POD,c.MLO ";
			
			
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(blnoquery);
			
//			System.out.println("blnoquery ==> "+blnoquery);

			for (Map<String, Object> row : rows) {
				billNoList.add(row.get("billno").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return billNoList;
	}

	private ArrayList getQuotationList(ArrayList billnoList, InvoiceGenerationValue invoiceGenerateVal) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList showlist = new ArrayList();
		String imcomsg = "";
		String slotlossmsg = "";
		String passmsg = "";
		String imcoThc = "";
		String passmsg1 = "";
		String passmsg2 = "";
		String passmsg3 = "";
		String subslotCodeCheck = "C00312";
		String subslotNameCheck = "BTL";
		ArrayList retlist = new ArrayList();
		List<Map<String, Object>> resultOneoff;
		List<Map<String, Object>> result;
		
		try {
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date sailDate = new Date();
			Date boxDate = df.parse("23/12/2017");
			
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; // "SC0002";
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; // "SC0090";
			

			String oneOffTeusCond="";
			String blPol = "";
			String blPod = "";
			String blFpod = "";
			String sector = "";
			String subSlotOFLoading = "";
			String polrestrict = "";
			String podrestrict = "";
			String mloRestrict = "";
			String fpodrestrict = "";
			String billingTerms = "",slShipment="",sailingDate="";
			
			for (int i = 0; i < billnoList.size(); i++) {
				List<Map<String, Object>> loadDtls = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_LOADING_DTLS, billnoList.get(i).toString().toUpperCase());
				for (Map<String, Object> row : loadDtls) {
					invoiceGenerateVal.setVesselCode(CommonUtil.returnEmptyForNull(String.valueOf(row.get("vessel_id"))));
					invoiceGenerateVal.setVoyageId(CommonUtil.returnEmptyForNull(String.valueOf(row.get("voyage"))));
					blPol = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol")));
					blPod = CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod")));
					blFpod = CommonUtil.returnEmptyForNull(String.valueOf(row.get("fpod")));
					sector = CommonUtil.returnEmptyForNull(String.valueOf(row.get("sector_id")));
					subSlotOFLoading = CommonUtil.returnEmptyForNull(String.valueOf(row.get("subslot")));
					polrestrict = blPol;
					podrestrict = blPod;
					fpodrestrict = blFpod;
					mloRestrict = CommonUtil.returnEmptyForNull(String.valueOf(row.get("mlo")));
					sailingDate = CommonUtil.returnEmptyForNull(String.valueOf(row.get("sailingDate")));
					billingTerms = CommonUtil.returnEmptyForNull(String.valueOf(row.get("billingTerms")));
					slShipment = CommonUtil.returnEmptyForNull(String.valueOf(row.get("shipment")));
				}
				String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;
				Boolean groupInvoice = false;
				 
				
				if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
					if(mloRestrict.equals("C00207")){
						////hmm customer check/////
						int hmmteus = 0;
						List<Map<String, Object>> hmmteusBl = jdbcTemplate.queryForList("select null_or_empty(sum(no_of_teus )::integer,0) tteus,string_agg(bl_no,',') blnoss from loading_summary l inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no     where L.WO_NO!='TBA' and (l.special='One-Off Rate' or l.billing_terms='One-Off Rate' ) and l.voyage_id =get_bl_voyage( ? ) and   (l.pol in ('AEJE1','AEJE2','AEJE3','AEJE4') or l.pod in('AEJE1','AEJE2','AEJE3','AEJE4') )AND  L.WO_NO  like '%'||split_part(get_loading_wo_no(?),'/',1)||'%'  and l.mlo='C00207'",billnoList.get(i).toString().toUpperCase(),billnoList.get(i).toString().toUpperCase());
//						"select sum(no_of_teus ) tteus,string_agg(bl_no,',') blnoss from loading_summary l inner join bill_of_lading_hdr bl on  l.loading_id=bl.loading_no  and bl.bl_no not in (select bl_no from revenue_completion_close where revenve_close like 'Not to be Invoiced%')  and bl.bl_no not in (select bl_no from singleinvoice_bl_dtl)  where l.voyage_id =get_bl_voyage( ? ) and   (l.pol in ('AEJE1','AEJE2','AEJE3') or l.pod in('AEJE1','AEJE2','AEJE3') )AND  L.WO_NO  like '%'||split_part(get_loading_wo_no(?),'/',1)||'%'  and l.mlo='C00207'";
						for (Map<String, Object> rw : hmmteusBl) {
							if(rw.get("tteus")!=null){
								hmmteus = (int) rw.get("tteus");								
							}
						}
						oneOffTeusCond = " and ( "+hmmteus+" =COALESCE(NULLIF(quot_teus,''),null)::integer or b.no_of_teus=COALESCE(NULLIF(quot_teus,''),null)::integer) ";
					}else{
						oneOffTeusCond = " and b.no_of_teus=COALESCE(NULLIF(quot_teus,''),null)::integer ";						
					}
				}
				
				 
				sailDate = df.parse(sailingDate);
				
				if( ( ((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("INMRM|INGOA|SAGT|JCT|CICT")&&(blFpod.matches("INMRM|INGOA|SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS")) || 
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("INCOK")&&(blFpod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("SAGT|JCT|CICT")&&(blFpod.matches("INCOK"))) && sector.equalsIgnoreCase("IWCS")) ||
						(subSlotOFLoading.equalsIgnoreCase("C00286") && (blPol.matches("INCOK")&&(blFpod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("WIS")) ||
						(subSlotOFLoading.equalsIgnoreCase("C00286") && (blPol.matches("SAGT|JCT|CICT")&&(blFpod.matches("INCOK"))) && sector.equalsIgnoreCase("WIS")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("INCOK")&&(blFpod.matches("SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("CCG SERVICE")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312")) && (blPol.matches("SAGT|JCT|CICT")&&(blFpod.matches("INCOK"))) && sector.equalsIgnoreCase("CCG SERVICE")) ||
						((subSlotOFLoading.equalsIgnoreCase("C00286") || subSlotOFLoading.equalsIgnoreCase("C00312") || subSlotOFLoading.equalsIgnoreCase("C01224") || subSlotOFLoading.equalsIgnoreCase("C01225")) && ((blPol.matches("INKRI")&&(blFpod.matches("SAGT|JCT|CICT"))) || (blFpod.matches("INKRI")&&(blPol.matches("SAGT|JCT|CICT")))) && sector.equalsIgnoreCase("CCG SERVICE")) || 
						((subSlotOFLoading.equalsIgnoreCase("C00312")  ) && ((blPol.matches("INIXE")&&(blFpod.matches("SAGT|JCT|CICT"))) || (blFpod.matches("INIXE")&&(blPol.matches("SAGT|JCT|CICT")))) && sector.matches("IWCS|CCG SERVICE")) ||
						((subSlotOFLoading.equalsIgnoreCase("C01225") ) && ((blPol.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST")&& blFpod.matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (blPol.matches("AEJE1|AEJE2|AEJE3|AEJE4")&& blFpod.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST"))) && (  sector.equalsIgnoreCase("BMS") || sector.equalsIgnoreCase("JJS"))) ||
						((subSlotOFLoading.equalsIgnoreCase("C01225") ) && ((blPol.matches("INVTZ")&& blFpod.matches("SAGT|JCT|CICT")) || (blPol.matches("SAGT|JCT|CICT")&& blFpod.matches("INVTZ"))) ) || 
						((subSlotOFLoading.equalsIgnoreCase("C01225") ) && ((blPol.matches("INKRI")&&(blFpod.matches("AEJE1|AEJE2|AEJE3|AEJE4"))) || (blFpod.matches("INKRI")&&(blPol.matches("AEJE1|AEJE2|AEJE3|AEJE4")))) && sector.matches("CCG SERVICE|PIX2")) ) || (subSlotOFLoading.equalsIgnoreCase("C01289")) ){
					
					groupInvoice = true;
				}
				if(sailDate.compareTo(boxDate)>0 && subSlotOFLoading.equalsIgnoreCase("C00286")){
					subslotNameCheck = "BOX";
					subslotCodeCheck = "C00286";
				}
				if(subSlotOFLoading.equalsIgnoreCase("C01225")){
					subslotNameCheck = "XPF";
					subslotCodeCheck = "C01225";
				}
				if(subSlotOFLoading.equalsIgnoreCase("C01289")){
					subslotNameCheck = "FPL";
					subslotCodeCheck = "C01289";
				}
				if(subSlotOFLoading.equalsIgnoreCase("C01224")){
					subslotNameCheck = "TWF";
					subslotCodeCheck = "C01224";
				}
				
				int oogcount = jdbcTemplate.queryForObject(
						"select count(*) from bill_of_lading_hdr where loading_no in ("
							 +"	select loading_id from loading_summary where (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) )  +(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) =COALESCE(OOG20, 0)+COALESCE(OOG40, 0) and special in ('OOG'))"
							  + " and bl_no=?",new Object[] {billnoList.get(i).toString().toUpperCase()}, Integer.class);
				 
				
				String countEmtContQry = " select count(*) from loading_summary ls, bill_of_lading_hdr bh where ls.pol in (select port_code from port_master where country_id = 'C0017') and  "
				+" ls.pod in (select port_code from port_master where country_id = 'C0017') and ls.fpod in (select port_code from port_master where country_id = 'C0017') and" 
				+" ls.loading_id = bh.loading_no "
				//+ "and  r20 = 0 and r40 = 0 and oog20 = 0 and oog40 = 0 and ri20= 0 and ri40 = 0 and oog_slot_loss = 0 and "
				//+" mh40 = 0 and dh40 = 0 and rh40 = 0 	and (m20 !=0 or m40 !=0 or m45 !=0 or d20 = 0 or d40 = 0 or d45 = 0 or di20 = 0 or di40 = 0 or di45 = 0) " 
				+" and bh.bl_no = ?";
				
				int countCont = 0;
				countCont = jdbcTemplate .queryForObject(countEmtContQry, new Object[]{ billnoList.get(i).toString().toUpperCase() },Integer.class);
				
				String ports = ""; 
				List<Map<String, Object>> portsInd;
				portsInd = jdbcTemplate.queryForList("select port_code as port from port_master where country_id = ?", "C0017");			
				for(Map<String, Object> port : portsInd){
					ports += (String) port.get("port")+"|";
				}
				
//				System.out.println("ports:=> "+ports.substring(0, ports.length()-1));
						
//				System.out.println(polrestrict+" "+podrestrict);
				/*if((CommonUtil.returnEmptyForNull(polrestrict).matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") &&
					  CommonUtil.returnEmptyForNull(podrestrict).matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") &&
				      CommonUtil.returnEmptyForNull(fpodrestrict).matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) ){
				     System.out.println("UAE ports Restricted ....");
			    } else*/ if((CommonUtil.returnEmptyForNull(polrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
						CommonUtil.returnEmptyForNull(podrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
						CommonUtil.returnEmptyForNull(fpodrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY")) && !(countCont>0) && !(sector.equalsIgnoreCase("IWCS"))){
//					System.out.println("indian ports with non-empty cntr");
				}else{
							
//						System.out.println("all ports also with indian ports with empty cntr generate invoice");
						String slot = gettingSlotName(billnoList.get(i).toString());
//						String subSlot = gettingSubSlotName(billnoList.get(i).toString());
						
						String specialTerm = getSpecialTerm(billnoList.get(i).toString());
//						String ship = getShipment(billnoList.get(i).toString());
						String tsFlag = getTs(billnoList.get(i).toString());	
//						String onlySG_OOG = "false";
//						if(company.equals("C0003")){		
//						onlySG_OOG = checkSingaporeLoadingOnlyOOG(billnoList.get(i).toString());
//						}
						resultOneoff = new ArrayList<>();
						if (((specialTerm != null && !specialTerm.isEmpty()) || (billingTerms != null && !billingTerms.isEmpty()))
								&& (specialTerm.equalsIgnoreCase("One-Off Rate") || billingTerms.equalsIgnoreCase("One-Off Rate")) ) {
						if ("BA1000".equals(slot)) {
							
							//if ("BA1000".equals(subSlot)) {
							if(tsFlag.endsWith("1")){
							if(oogcount>0){
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.Oneoffquotlistquery2+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());

							}else{
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.Oneoffquotlistquery2+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
 
							}
							
							}else{
							resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.Oneoffquotlistquery3+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
							}
							
							////checking for BTL & BOX subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice){
							resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
							}
							//}
							
						////checking for XPF subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")  && groupInvoice){
							resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
							}
							
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck)  && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
							//}
	
							///////checking for FPL subslot/////
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289") &&  groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QO%' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
							/////
						} else {
							resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());
		
						}
						
						if(company.equals("C0003") && tsFlag.endsWith("1") && resultOneoff.size() == 0){
						
							if ("BA1000".equals(slot)) {
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.OneoffquotlistquerySin+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
						}
						
//						if(company.equals("C0003") && onlySG_OOG.equalsIgnoreCase("true")){
//							if ("BA1000".equals(slot)) {
//								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.OneoffquotlistquerySin+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%' and c.quot_cont='OOG'", billnoList.get(i).toString().toUpperCase());
//							}
//						}
		 				
						if (resultOneoff.size() == 0) {
							if ("BA1000".equals(slot)) {
								if(tsFlag.endsWith("1")){
									resultOneoff = jdbcTemplate.queryForList("select distinct a.QUOTATION_NO,a.shipper_id from VW_BL_QT_DTLS_iso a,VW_BL_FOR_INVOICE_GEN b,quotation c where a.BL_DATE  BETWEEN a.VALID_FROM AND a.VALID_TILL AND a.bl_no=? and a.bl_no=b.bl_no "
											+ "and b.actual_payer=a.MLO_id and a.quotation_no = c.QUOTATION_NO and c.quotation_type='ONEOFF' and a.QUOTATION_NO like '%QT%'"+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
								}else{
									resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.Oneoffquotlistquery1+" and a.QUOTATION_NO like '%QO%' "+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
								}
							////checking for BTL & BOX subslot///
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
								/////end ////
								
							////checking for XPF subslot///
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")  && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
								
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && groupInvoice){
									resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
									}
								/////end ////
								
							////checking for FPL subslot///
								if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck)  && subslotCodeCheck.equals("C01289") && groupInvoice){
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and c.quotation_type='ONEOFF' and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());	
								}
								/////end ////
							} else {
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());
		
							}
							
							if("BA1000".equals(slot) &&  ( (polrestrict.toUpperCase().matches("QAHMD|CNSHA|CNNGB|CNTSN|MYPKG|MYPKL|CNTAO|CNDCB|CNXMN|CNTAG|VNSGN|VNCMT|VNITC") || podrestrict.toUpperCase().matches("QAHMD|CNSHA|CNNGB|CNTSN|MYPKG|MYPKL|CNTAO|CNDCB|CNXMN|CNTAG|VNSGN|VNCMT|VNITC")) 
									|| ( (polrestrict.toUpperCase().matches("DEHAM|NLRTM") && podrestrict.toUpperCase().matches("KRPUS") && slShipment.equalsIgnoreCase("CY/TK") ) || 
											(polrestrict.toUpperCase().matches("KRPUS") && podrestrict.toUpperCase().matches("DEHAM|NLRTM") && slShipment.equalsIgnoreCase("CY/TK")  ) ) ) )
							{
									resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.Oneoffquotlistquery4_NEW+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
									//resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.Oneoffquotlistquery4+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
							if(billingTerms.equalsIgnoreCase("VESSEL SKIPPING") || specialTerm.equalsIgnoreCase("VESSEL SKIPPING")){
								////added this condition to pick one off quotes of QO if loading is also one off///
								resultOneoff = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.Oneoffquotlistquery1+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
							if(specialTerm.matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")){
								////added this condition to pick one off quotes of QO if loading is also one off///
								resultOneoff = jdbcTemplate.queryForList(InvoiceGenerateQuery.Oneoffquotlistquery1+oneOffTeusCond+" and c.voyage like '%"+invoiceGenerateVal.getVoyageId()+"%'", billnoList.get(i).toString().toUpperCase());
							}
							
						}
						}
						
						
						if (resultOneoff.size() == 0  && ( !specialTerm.equalsIgnoreCase("One-Off Rate") && !billingTerms.equalsIgnoreCase("One-Off Rate") ) ) {
		
						if ("BA1000".equals(slot)) {
							result = new ArrayList<>();
							
							//if ("BA1000".equals(subSlot)) {
							if(tsFlag.endsWith("1")){	
							result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquery2, billnoList.get(i).toString().toUpperCase());
							}else{
							result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquery3, billnoList.get(i).toString().toUpperCase());	
							}
							//}
						////checking for BTL & BOX subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1") && (sector.equalsIgnoreCase("IWCS") || sector.equalsIgnoreCase("CCG SERVICE")) && groupInvoice){
								result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							/////end ////
						////checking for XPF subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && !tsFlag.endsWith("1")   && groupInvoice){
								result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && groupInvoice){
								result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							/////end ////
						////checking for FPL subslot///
							if(subSlotOFLoading.equalsIgnoreCase(subslotCodeCheck) && subslotCodeCheck.equals("C01289")  && groupInvoice){
								result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.BTL_quotlistquery+" and a.QUOTATION_NO like '%QO%' and c.quotation_type!='ONEOFF' ", billnoList.get(i).toString().toUpperCase());	
							}
							/////end ////
						} else {
							result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());
		
						}
						
						if(company.equals("C0003") && tsFlag.endsWith("1") && result.size() == 0){
						
							if ("BA1000".equals(slot)) {
								
								result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquerySinTs, billnoList.get(i).toString().toUpperCase());
								
								if (result.size() == 0) {
								
								result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquerySin, billnoList.get(i).toString().toUpperCase());
								
								}
							}	
							
						}
						
						if (result.size() == 0) {
							
							if ("BA1000".equals(slot)) {
								result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquery1, billnoList.get(i).toString().toUpperCase());
							} else {
								result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquerynonsimatech, billnoList.get(i).toString().toUpperCase());
		
							}
							
						}
						
						}else{
						
							result = resultOneoff;
							
						}
						
						if (result.size() > 0) {
							boolean isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,blPol,blFpod},Boolean.class);
							/////to check either POL or POd based ISO
							if(isIsoBased==false){
								isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,blPol,blFpod},Boolean.class);
							}
							
//							if(sector.matches("BMS|JJS|UAE-UMQ") && (blPol.contains("JEA") || blFpod.contains("JEA") ) ){
//								isIsoBased = true;
//							}
//							if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (blPol.matches("JCT|CICT|SAGT") || blFpod.matches("JCT|CICT|SAGT") ) ){
//								isIsoBased = true;
//							}
//							if(sector.matches("GALEX|CISC|CSC") && (blPol.matches("MYPKL|MYPKG") || blFpod.matches("MYPKL|MYPKG") ) ){
//								isIsoBased = true;
//							}
							String tempBl1 = "";
							String tempBl2 = "";
										
						//////picking non imco quote for non imco loadings with POL or POD as HAMAD////
							if( (polrestrict.matches("QAHMD") || podrestrict.matches("QAHMD") || fpodrestrict.matches("QAHMD")) && !groupInvoice){
								Boolean checkImco = false;
								checkImco = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_imco,new Object[]{billnoList.get(i).toString()},Boolean.class);									
								if(result.size()>1 && !checkImco){
									String quotNoList = "";
									String quotNoIMCOList = "";
									for (Map<String, Object> row : result) {
										quotNoList = quotNoList.isEmpty() ? (String) row.get("QUOTATION_NO") : quotNoList+","+(String) row.get("QUOTATION_NO");
									}
									/////////getting imco containing quotes/////////
									List<Map<String, Object>> rowss = null;
									rowss = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.get_imco_quote_list, billnoList.get(i).toString(),quotNoList);
									if( (rowss==null || rowss.size()==0) && isIsoBased){
										rowss = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.get_imco_quote_list_iso, billnoList.get(i).toString(),quotNoList);										
									}

									for (Map<String, Object> ro : rowss) {
										quotNoIMCOList = ro.get("quot").toString();
									}
//									quotNoIMCOList = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.get_imco_quote_list,new Object[]{billnoList.get(i).toString(),quotNoList},String.class);
									if(quotNoIMCOList!=null && !quotNoIMCOList.isEmpty()){
										String[] quotNoIMCOListArr = quotNoIMCOList.split(",");
//										Collections.reverse(result);
										//////removal of imco quote from quote list to get non imco quote list///
										List<Map<String, Object>> nonImco = new ArrayList<>();
										if(quotNoIMCOListArr!=null && quotNoIMCOListArr.length<result.size()){
											///checked count for - imco quotes are removed if only non imco quotes are present//////
											for(Map<String, Object> row : result){
												Boolean isAvailable = false;
													for(int z=0;z<quotNoIMCOListArr.length;z++){
														if(((String) row.get("QUOTATION_NO")).equals(quotNoIMCOListArr[z])){
															isAvailable =true;
															break;
														}
													}
													if(!isAvailable){
														nonImco.add(row);
													}
											}
											result = nonImco;
										}
									}
								}
							}
						//////end of picking non imco quote for non imco loadings with POL or POD as HAMAD////	
							
							for (Map<String, Object> row : result) {
								String quotno = (String) row.get("QUOTATION_NO");
								
								String quotPayer = (String) row.get("shipper_id");
								int oogquotation = jdbcTemplate.queryForObject("select count(*) from  quotation where quotation_no=? and container_type='OOG' and quotation_type='ONEOFF' and voyage=?"
										,new Object[] {quotno,invoiceGenerateVal.getVoyageId()}, Integer.class);
								InvoiceGenerateResultBean invoiceGenVal = getShowList(invoiceGenerateVal, quotno, billnoList.get(i).toString(),quotPayer);
								if(company.equals("C0003")){
								if(oogcount>0){
									
									
									if(oogquotation==0){
										invoiceGenVal=null;
									}
									
									}else{
										if(oogquotation>0){
											invoiceGenVal=null;
										}
									}
								}
								//anandh
								if (invoiceGenVal != null) {
									
									tempBl2 = invoiceGenVal.getSubmitBlno();
									
									if(tempBl1.equals("")){
									tempBl1 = tempBl2;	
									invoiceGenVal.setMultiQuot("N");
									}else if(tempBl1.equals(tempBl2)){
										invoiceGenVal.setMultiQuot("Y");	
									}else{
										tempBl1 = tempBl2;
										invoiceGenVal.setMultiQuot("N");
									}
		
									showlist.add(invoiceGenVal);
									// /////////////////////////////Added code to be
									// checked///////////////////////////////////////////
									if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
										String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
										if (!"NoNeed".equals(imcoThcmsg)) {
											if ("".equals(imcoThc)) {
												imcoThc = imcoThcmsg;
											} else {
												imcoThc += "," + imcoThcmsg;
											}
										}
									}
		
									String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
									if (!"NoNeed".equals(imcomssg)) {
										if ("".equals(imcomsg)) {
											imcomsg = imcomssg;
										} else {
											imcomsg += "," + imcomssg;
										}
									}
		
									String slotlossalert = checkslotlossrate(invoiceGenVal);
									if (!"NoNeed".equals(slotlossalert)) {
										if ("".equals(slotlossmsg)) {
											slotlossmsg = slotlossalert;
										} else {
											slotlossmsg += "," + slotlossalert;
										}
									}
		
									if (!"".equals(imcomsg)) {
										passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
									}
									if (!"".equals(slotlossmsg)) {
										passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
									}
									if (!"".equals(imcoThc)) {
										passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
									}
		
									if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
										passmsg = passmsg1 + passmsg2 + passmsg3;
									}
		
								}
							}
						}
						
						//11.1.16
						
						else{
							
						String pol = "";
						String pod = "";
						
						List<Map<String, Object>> maps;
						maps = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getBillDetail, billnoList.get(i).toString().toUpperCase());
						
						for (Map<String, Object> row1 : maps) {
						pol = (String) row1.get("POL");
						pod = (String) row1.get("POD");
						}
						
						if(pol.matches("JA3|JEB") || pod.matches("JA3|JEB")){
						boolean isPolChange = false;
						
						if ("BA1000".equals(slot)) {
							if(pol.matches("JA3|JEB")){	
							isPolChange = true;
							result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getQuotlistPolChange, billnoList.get(i).toString().toUpperCase());
							}else{
							result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getQuotlistPodChange, billnoList.get(i).toString().toUpperCase());	
							}
							
						} else {
							if(pol.matches("JA3|JEB")){	
							isPolChange = true;
							result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquerynonsimatechPol, billnoList.get(i).toString().toUpperCase());
							}else{
							result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquerynonsimatechPod, billnoList.get(i).toString().toUpperCase());	
							}
		
						}
					
						for (Map<String, Object> row : result) {
							 
							String quotno = (String) row.get("QUOTATION_NO");
							
//							List<Map<String, Object>> rowsPQ = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_PROFORMA_INV_QUOTATION, billnoList.get(i).toString());
//							for (Map<String, Object> row22 : rowsPQ) {
//								quotno = row22.get("quotation_no").toString();
//							}
							boolean isIsoBased =false;
							InvoiceGenerateResultBean invoiceGenVal = getShowListWithPortChange(invoiceGenerateVal, quotno, billnoList.get(i).toString(), isPolChange,isIsoBased);
							int oogquotation = jdbcTemplate.queryForObject("select count(*) from  quotation where quotation_no=? and container_type='OOG'"
									,new Object[] {quotno}, Integer.class);
							if(company.equals("C0003")){
							if(oogcount>0){								
								if(oogquotation==0){
									invoiceGenVal=null;
								}								
								}else{
									if(oogquotation>0){
										invoiceGenVal=null;
									}
								}
							}
							if (invoiceGenVal != null) {
		
								//showlist.add(invoiceGenVal);
								// /////////////////////////////Added code to be
								// checked///////////////////////////////////////////
								if (invoiceGenVal.getSubmitPol().matches("DOH|UMQ|ICT|IQS") || invoiceGenVal.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
									String imcoThcmsg = checkIMCORateNew(invoiceGenVal,isIsoBased);
									if (!"NoNeed".equals(imcoThcmsg)) {
										if ("".equals(imcoThc)) {
											imcoThc = imcoThcmsg;
										} else {
											imcoThc += "," + imcoThcmsg;
										}
									}
								}
		
								String imcomssg = checkIMCORateNew(invoiceGenVal,isIsoBased);
								if (!"NoNeed".equals(imcomssg)) {
									if ("".equals(imcomsg)) {
										imcomsg = imcomssg;
									} else {
										imcomsg += "," + imcomssg;
									}
								}
		
								String slotlossalert = checkslotlossrate(invoiceGenVal);
								if (!"NoNeed".equals(slotlossalert)) {
									if ("".equals(slotlossmsg)) {
										slotlossmsg = slotlossalert;
									} else {
										slotlossmsg += "," + slotlossalert;
									}
								}
		
								if (!"".equals(imcomsg)) {
									passmsg1 = "IMCO surcharge is not defined for these BL no " + imcomsg + ". ";
								}
								if (!"".equals(slotlossmsg)) {
									passmsg2 = "SlotLoss Rate is not defined for these BL no " + slotlossmsg + ". ";
								}
								if (!"".equals(imcoThc)) {
									passmsg3 = "IMCO THC surcharge is not defined for these BL no " + imcoThc + ". ";
								}
		
								if (!"".equals(passmsg1) || !"".equals(passmsg2) || !"".equals(passmsg3)) {
									passmsg = passmsg1 + passmsg2 + passmsg3;
								}
								
								invoiceGenVal.setQuotPol(invoiceGenVal.getSubmitPol());
								invoiceGenVal.setQuotPod(invoiceGenVal.getSubmitPod());
														
								invoiceGenVal.setSubmitPol(pol);
								invoiceGenVal.setSubmitPod(pod);
								
								showlist.add(invoiceGenVal);
		
							}
						}
						
						}
					
						}	
						//
				}	// indian port
			}
			retlist.add(showlist);
			retlist.add(passmsg);
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return retlist;

	}

	// ///////////////////getshowlist//////////////////////////////
	private InvoiceGenerateResultBean getShowList(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno,String quotPayer) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int first = 0;
		int last = 0;
		boolean flag = true;
		String billingTerms = "";
        
		InvoiceGenerateResultBean invoiceGenerateRes = null;
		Boolean isTsJalAct = false;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; 
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; 
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; 
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; 
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OVERWEIGHT= AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
			
			String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;
					//invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = PcsInvoiceGenerateQuery.samplequery;
			String bboQuery=PcsInvoiceGenerateQuery.samplequeryForBBO;
			String subSlot = gettingSubSlotName(blno);
			String invoiceToPayer = getInvoiceToPayer(blno);
			String flsSpecial = "";
			
			//invoiceToPayer,quotPayer
			String bboQry=" and  (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
			String notBBOQry=" and not (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
//			System.out.println("bbo query=>"+bboQry);
//			System.out.println("not bbo query=>"+notBBOQry);
			/*String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,quotPayer,quotPayer);
			queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,quotPayer,quotPayer) +bboQry;*/
			
			String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,invoiceToPayer,quotPayer);
//			queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,invoiceToPayer,quotPayer) +bboQry;
			
			//queryforexecute = "select * from ( "+queryforexecute+" )t where fls_pot = quot_pot ";
			String BTLQUERY = " select * from(with a as( "
					+ " SELECT  hdr.bl_no, vq.valid_from, vq.valid_till,l.wo_no, vq.quotation_no, vq.mlo_id, l.pol,CASE "
					+ "             WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "         ELSE hdr.fpod  END AS pod,hdr.pot,l.IMCO_FLAG,l.FLEXI_FLAG,l.SPECIAL,l.SHIPMENT,l.stack_type as stackType,l.fpod, "
					+ "     get_port_iso(l.pod) as fls_pot,l.pod as fls_pod,to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date, "
					+ " get_company(l.subslot) as SUB_SLOT,l.FLAG,  l.remarks, vq.shipper_id, vq.sector FROM vw_quotation_details_pcs vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,quotation q, "
					+ "         loading_summary l  WHERE vq.pol::text = hdr.pol::text AND   hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text  "
					+ " AND vq.pod::text =   CASE   WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "             ELSE hdr.fpod                END::text and spm.subslot=l.subslot and spm.payer=vq.shipper_id "
					+ " and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?) "
					+ " select distinct(a.quotation_no),a.bl_no,a.wo_no,to_char(a.bl_date,'dd/mm/yyyy') SAILING_DT,a.SHIPPER_ID,a.pol,a.pod,a.pot, "
					+ " coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN  "
					+ " length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,a.remarks,a.IMCO_FLAG, "
					+ " a.FLEXI_FLAG,a.SPECIAL,a.SHIPMENT,a.stackType,f.QUOTATION_TYPE,a.sub_slot,a.flag,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, "
					+ " a.fls_pot,a.fls_pod,f.voyage as quot_voyage  ,a.mlo_id,a.sector,a.fpod as lfpod,a.pod as lpod "
					+ " from a,QUOTATION_PORT_PAIR qp,quotation f where a.quotation_no=? and a.quotation_no=qp.quotation_no "
					+ " and get_port_iso(qp.pol)=get_port_iso(a.pol)  and qp.active='Y' and f.quotation_no=a.quotation_no  ) tt";
//			System.out.println("queryforexecute => "+queryforexecute+" union" +BTLQUERY);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute+" union" +BTLQUERY, quotno, invoiceGenerateVal.getVoyageId(), blno,blno,quotno);
			
			
			for (Map<String, Object> row : rows) {
				 /*if(((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("TERMS_OF_SHIPMENT")) != "FIFO") && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))){*/
				//&& ( (((String) row.get("SHIPMENT")).equalsIgnoreCase("") || ((String) row.get("SHIPMENT"))==null) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT"))))
				
				boolean chkShipment = true;
				
				/*if(((String) row.get("SHIPMENT"))!=null){
					if((((String) row.get("SHIPMENT")).equalsIgnoreCase("")) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT")))){
						chkShipment = true;
					}else{
						chkShipment = false;
					}
				}else{
					chkShipment = true;
				}*/
				int chkPyrAct = 0;				
				//chkPyrAct = jdbcTemplate.queryForInt("select count(*) from payer_master where payer_active = 'Y' and payer_code = ?",new Object[] {row.get("SHIPPER_ID").toString() });
				
				List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList("select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] {row.get("SHIPPER_ID").toString() });
				
				for (Map<String, Object> chkPyrActR : chkPyrActQ) {
					if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
						chkPyrAct = (int) chkPyrActR.get("CntPayerAct") ;
					}					
				}
				
				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					flsSpecial = (String) row.get("SPECIAL");
				} else {
					flsSpecial="";
				}
				
				billingTerms = getBillingTerms(row.get("bl_no").toString());
				
//				if(chkPyrAct>0)System.out.println("PAYER ACTIVE--===========");
//				else System.out.println("PAYER INACTIVE--===========");
//				if(((((((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))) && chkShipment))) && chkPyrAct>0){
				if(  ( ( ( (quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) 
						|| ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != "")))
						|| !(quotno.contains("QT")) ) 
						|| ( quotno.contains("QT") && (flsSpecial.equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) && (((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) || !((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) )   ) )
							&& chkShipment && chkPyrAct>0    ){
					String blSector = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getBlSector,new Object[]{row.get("bl_no").toString()},String.class);

					boolean isIsoBased = false;
					isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
				/////to check either POL or POd based ISO
					if(isIsoBased==false){
						isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
					}
					
					///added code to allow vessel skipping with QT quote even pot doesnot match////// 
//					if(blSector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("pod").toString().contains("JEA") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("pod").toString().matches("JCT|CICT|SAGT") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("pod").toString().matches("MYPKL|MYPKG") ) ){
//						isIsoBased = true;
//					}
//					 System.out.println("conditionvalidation");
					 Integer quotSubslotCheck=1;
					 //////////Subslot checking with quotation for dubai and singapore//////
					 if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}else if (company.equalsIgnoreCase("C0003")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE_SING,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}
					 ///////
					 if(quotSubslotCheck==1){
				invoiceGenerateRes = new InvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);
				invoiceGenerateRes.setSubmitVoyageId(invoiceGenerateVal.getVoyageId());
				System.out.println(invoiceGenerateRes.getSubmitVoyageId());
				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}
				
				if (row.get("SHIPPER_ID") != null) {
				invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
				}
				}else{
					invoiceGenerateRes.setSubmitPayer("-");
					invoiceGenerateRes.setSubmitShortPayer("-");
				}
				

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());
				
				if (row.get("wo_no") != null) {
				invoiceGenerateRes.setSubmitWoNo(row.get("wo_no").toString());
				}else{
				invoiceGenerateRes.setSubmitWoNo("");	
				}
				
				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				try{
					invoiceGenerateRes.setSubmitQuotContainerType(jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_QUOT_CONT_TYPE,new Object[]{row.get("quotation_no").toString()},String.class));
					invoiceGenerateRes.setSubmitQuotContainerTypeBilling(jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_QUOT_CONT_TYPE_BILLING,new Object[]{row.get("quotation_no").toString()},String.class));

//					isTsJalAct = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_TSJALACT,new Object[]{row.get("quotation_no").toString()},Boolean.class);
				}catch(Exception e){
					e.printStackTrace();
				}
				invoiceGenerateRes.setSubmitSailingDate(row.get("SAILING_DT").toString());

				String Pyr = invoiceGenerateRes.getSubmitPayer();
				String payCenter = getPayerPaymentCenter(Pyr);
				
				if("C0007".equals(payCenter)){
					
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrateLanka, invoiceGenerateRes.getSubmitSailingDate());
					for (Map<String, Object> row2 : rows2) {
						invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

					}					
					
				}else{

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrate,invoiceGenerateRes.getSubmitSailingDate(), invoiceGenerateRes.getSubmitPayer());
				for (Map<String, Object> row2 : rows2) {
                    String exRate = "";
					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
					
					if(row2.get("round")!= null){
						exRate = row2.get("round").toString();
					}
//anandh
					if (Pyr.equals("P00275")) {
						invoiceGenerateRes.setSubmitex_rate("3.685");
					}else if (Pyr.equals("P00046")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P01753")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P00290")) {
						invoiceGenerateRes.setSubmitex_rate("3.68");
					}else if(((Pyr.equals("P01695") || (CommonUtil.checkEmptyString(String.valueOf(row.get("mlo_id")))).equals("C00167")) && ((CommonUtil.checkEmptyString(String.valueOf(row.get("sector")))).equals("WEX")))){
						//'CMA' - C00167
						//'CMACGMPKL' - P01695
						invoiceGenerateRes.setSubmitex_rate("4.00");
					}else if(Pyr.matches("P04085|P00694")){
						invoiceGenerateRes.setSubmitex_rate("3.674");
					}
					else {

						invoiceGenerateRes.setSubmitex_rate(exRate);

					}

				}
				}
				
				if("USD".equals(invoiceGenerateRes.getSubmitCurrency())){
					invoiceGenerateRes.setSubmitex_rate("1");	
				}
				
				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				
				int vesselskpcount = ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) ? 1 : 0;
//				int	vesselskpcount=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
				if (row.get("FLAG").toString().equals("1")  && vesselskpcount==0) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}

				invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));
				
				invoiceGenerateRes.setCheckImco(jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_imco,new Object[]{blno},Boolean.class));
				
				List<Map<String, Object>> isPrmoc = jdbcTemplate.queryForList("select is_prmoc as isPrmoc,t_s_jal_act from quotation where quotation_no = ? ", quotno);
				
				invoiceGenerateRes.setQuotPrmoc("");
				for (Map<String, Object> Prmoc : isPrmoc) {
					if (Prmoc.get("isPrmoc") != null && !Prmoc.get("isPrmoc").equals("null")) {
						invoiceGenerateRes.setQuotPrmoc((String) Prmoc.get("isPrmoc"));
//						isTsJalAct = (Prmoc.get("t_s_jal_act")!=null && ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
					}else{
						invoiceGenerateRes.setQuotPrmoc("");
					}
					if (Prmoc.get("t_s_jal_act") != null && !Prmoc.get("t_s_jal_act").equals("null")) {
						isTsJalAct = ( ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
					}
				}
				
				if (row.get("stackType") != null && !row.get("stackType").equals("null")) {
					invoiceGenerateRes.setStackType((String) row.get("stackType"));
				} else {
					invoiceGenerateRes.setStackType("");
				}
				
//				System.out.println("Special------"+invoiceGenerateRes.getSpecial());

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}
				
				if (row.get("QUOT_VOYAGE") != null) {
					invoiceGenerateRes.setQuotVoyage((String) row.get("QUOT_VOYAGE"));
				} else {
					invoiceGenerateRes.setQuotVoyage("");
				}
				
				if (row.get("TERMS_OF_SHIPMENT") != null) {
					invoiceGenerateRes.setQuotShip((String) row.get("TERMS_OF_SHIPMENT"));
				} else {
					invoiceGenerateRes.setQuotShip("");
				}
				
				if (row.get("SHIPMENT") != null) {
					invoiceGenerateRes.setBookShip((String) row.get("SHIPMENT"));
				} else {
					invoiceGenerateRes.setBookShip("");
				}
				
				
				
				String payerEmail = getPayerEmail(Pyr);
				String slotCount = getSlotCount(invoiceGenerateRes.getSubmitBlno());
				
				if(!payerEmail.trim().equals("") && payerEmail != null){
					invoiceGenerateRes.setPayerEmail("Y");	
				}else{
					invoiceGenerateRes.setPayerEmail("N");
				}
				
				if(!slotCount.trim().equals("N") && slotCount != null){
					invoiceGenerateRes.setSlotAvail("Y");	
				}else{
					invoiceGenerateRes.setSlotAvail("N");
				}
				

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));
				
				//BBO Invoice Loading Check
//				if(CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitMlo()).equals("C00167") &&
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPod()).equals("SOBBO")
//						){
//					int count=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.CHECK_CLOSED_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//					if(count==0){
//						count= jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.CHECK_CLOSED_ACTUAL_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//						invoiceGenerateRes.setBboLoading(count == 0 ? "N" : null);
//					}
//
//				}
				invoiceGenerateRes.setBboLoading( "Y");
				//POT Change
				
				if (row.get("FLS_POD") != null && !row.get("FLS_POD").equals("null")) {
					invoiceGenerateRes.setFlsPod((String) row.get("FLS_POD"));
				} else {
					invoiceGenerateRes.setFlsPod("");
				}
				
				if (row.get("FLS_POT") != null && !row.get("FLS_POT").equals("null")) {
					invoiceGenerateRes.setFlsPot((String) row.get("FLS_POT"));
				} else {
					invoiceGenerateRes.setFlsPot("");
				}
				
				if (row.get("QUOT_POT") != null && !row.get("QUOT_POT").equals("null")) {
					invoiceGenerateRes.setQuotPot((String) row.get("QUOT_POT"));
				} else {
					invoiceGenerateRes.setQuotPot("");
				}

				
				invoiceGenerateRes.setBlSector(blSector);
				
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getQuotSector, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				if( (rows5==null || rows5.size()==0) && isIsoBased){
					rows5 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getQuotSector_Iso, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				}
					for (Map<String, Object> row3 : rows5) {

						if (row3.get("sector") != null) {
							invoiceGenerateRes.setSectorFlag(true);
						}
						if (blSector.equalsIgnoreCase(row3.get("sector").toString())) {
							invoiceGenerateRes.setService(row3.get("sector").toString());
							break;
						} else {
							invoiceGenerateRes.setService(null);
						}
					}
				if(rows5==null || rows5.size()==0){
					invoiceGenerateRes.setService(null);
				}

//				billingTerms = getBillingTerms(invoiceGenerateRes.getSubmitBlno());
//				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				//End


				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////
				String blSectorCompany = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getBlSectorCompany,new Object[]{invoiceGenerateRes.getSubmitBlno()},String.class);

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				if(!msg.equals("pass") && invoiceGenerateRes.getSpecial()!=null && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") || invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) 
						&& (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
					msg = "pass";
				}
				/* Code added at 10.11.15 */
				
				String referCheck = "pass";
				
				if(!invoiceGenerateRes.getSpecial().equalsIgnoreCase("RFDRY")){
					
				referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}

				/*String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO);*/
				

				String oogCheck = "pass";
				String oogSurchargeCheck = "pass";
				String oogCheckLumpsum = "pass";
				String ricecargoCheck = "pass";
				String oogHalfHeight = "pass";
				String breakBulk = "pass";
				String lumpsum = "pass";
				String OOGSlotLossValue = getOOGSlotValue(invoiceGenerateRes.getSubmitBlno());
				Integer OOGSlotLossVal = (OOGSlotLossValue==null || (OOGSlotLossValue!=null && OOGSlotLossValue.isEmpty())) ? 0 : Integer.parseInt(OOGSlotLossValue);
				
				if(blSectorCompany.equals("C0003")){
					
					 oogCheckLumpsum = CheckLumpsum(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
							
					
				}else{
					if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){

					 oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
					
				}
				
				if( (!blSectorCompany.equals("C0003")) && (invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) && OOGSlotLossVal>0 ){
					oogSurchargeCheck = CheckOOGSurchargeAvail(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				breakBulk = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				lumpsum = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){
				ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, blSector, invoiceGenerateRes.isSectorFlag() );
				}
				
				if(invoiceGenerateRes.getSpecial().equals("HALF HEIGHT")){
					oogHalfHeight = checkHalfHeight(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_HALFHEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
				}
					
				
				String oogThcCheck = "pass";
				String umqThcCheck = "pass";
				String umqIPACheck = "pass";
				String hmdThcCheck = "pass";
				String shangaiTHCCheck = "pass";
				String ningBoTHCCheck = "pass";
				String umqPhcCheck = "pass";
				String imcoThcCheck = "NoNeed";
				String mtContChargeCheck = "pass";
				String cntaoTHCCheck = "pass";
				String mesaieedTHCCheck = "pass";
				String vietnamSPITCThcCheck = "pass";
				String portsudanTHCCheck = "pass";
				String imco_OOGThcCheck = "pass";
				String imco_IGThcCheck = "pass";
				String flexiGeneral = "pass";
				String flexiAlkylBenzene = "pass";
				String flexiFurnaceOil = "pass";
				String flexiBitumen = "pass";
				String flexiBaseOil = "pass";
				String flexiWhiteSpirit = "pass";
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT")){
					
				oogThcCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}
				
				if( (invoiceGenerateRes.getSubmitPol().matches("QAHMD") || invoiceGenerateRes.getSubmitPod().matches("QAHMD"))){
//					&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
//					(invoiceGenerateRes.getSubmitPod().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY")) || 
//					(invoiceGenerateRes.getSubmitPol().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO")))
					hmdThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0045",isIsoBased);
					
					}
				
				/////shangaiTHC Check///////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNSHA") || invoiceGenerateRes.getSubmitPod().matches("CNSHA")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					shangaiTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0055",isIsoBased);
					
					}
				
				//////////Ningbo(CNNGB) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNNGB") || invoiceGenerateRes.getSubmitPod().matches("CNNGB")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					ningBoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0056",isIsoBased);
					
					}
				
				//////////QINGDAO(CNTAO) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNTAO") || invoiceGenerateRes.getSubmitPod().matches("CNTAO")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
							cntaoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0060",isIsoBased);
							
				}
				
				//////////MESAIEED THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("QAMES") || invoiceGenerateRes.getSubmitPod().matches("QAMES")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					mesaieedTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0078",isIsoBased);
							
				}
				
				////////// Vietnam(VNITC) THC check/////////
				if ((invoiceGenerateRes.getSubmitPol().matches("VNITC") || invoiceGenerateRes.getSubmitPod().matches("VNITC"))
						&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO")))
								|| (invoiceGenerateRes.getSubmitPod().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY"))
								|| (invoiceGenerateRes.getSubmitPol().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY|CY/HK")))) {

					vietnamSPITCThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
							invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), AccountsConstants.SURCHARGE_CODE_THC_SPITC_VN, isIsoBased);

				}
				//////////PORT SUDAN THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("SDPZU") || invoiceGenerateRes.getSubmitPod().matches("SDPZU")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					portsudanTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0079",isIsoBased);
							
				}
						
				if(invoiceGenerateRes.getSubmitPol().matches("IQSS|IQSG|IQSK") || invoiceGenerateRes.getSubmitPod().matches("IQSS|IQSG|IQSK")){
					
					imcoThcCheck = checkIMCOTHCRateNew(invoiceGenerateRes,isIsoBased);
					
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT")){
					
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
					//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0014",isIsoBased);
					}
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
					//// Included IPA ADDITIONAL STEVEDORING CHARGES for all UQR ports/////////////
					umqIPACheck = CheckMT_IPARateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0074",isIsoBased);
				}
				
//				if(invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")){
//					
//					umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
//							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0031");
//					
//				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSK|IQSJ|IQSS|IQSP|IQIST") || invoiceGenerateRes.getSubmitPod().matches("IQSK|IQSJ|IQSS|IQSP|IQIST")){
					///////PHC check only for UMQ south ports//////////////
					if(!invoiceGenerateRes.getSubmitShortMlo().equalsIgnoreCase("LNL") && !(invoiceGenerateRes.getBookShip().equalsIgnoreCase("CYFO")|| invoiceGenerateRes.getBookShip().equalsIgnoreCase("CY/FO") ) ){
						umqPhcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0012",isIsoBased);
						
					}
				}

				////previously checked - UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK
				if((invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) ){
					
					mtContChargeCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
				
				//////////IMCO+OOG special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("IMCO+OOG") ){
					imco_OOGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0061",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("IMCO+IG") ){
					imco_IGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0073",isIsoBased);
				}
				//FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI GENERAL") || invoiceGenerateRes.getSubmitBillingTerms().equals("FLEXI GENERAL")){
					flexiGeneral = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0032",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI LINEAR ALKYL BENZENE") ){
					flexiAlkylBenzene = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0068",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI FURNACE OIL") ){
					flexiFurnaceOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0067",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BITUMEN") ){
					flexiBitumen = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0066",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BASE OIL") ){
					flexiBaseOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0065",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI AROMATIC WHITE SPIRIT") ){
					flexiWhiteSpirit = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0064",isIsoBased);
				}

				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
					String remarks=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingSummaryContainerBean.getLoadingId()},String.class);
					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					String imco51Check = checkIMCO51RateNew(invoiceGenerateRes,isIsoBased);
//					String imcoFlexiCheck = checkIMCOFlexiRateNew(invoiceGenerateRes);
//					String odoCheck = checkOdoRate(invoiceGenerateRes);
					String otfrCheck = "pass";
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
						//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						otfrCheck = checkOTFRRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					}
					
					Boolean invgen = true;
					//anandh - 26-06-2017
					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(referCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}/* else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					}*/  if (!"pass".equals(oogCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(ricecargoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(oogHalfHeight) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HALFHEIGHT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}					
					 if (!"pass".equals(oogCheckLumpsum) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGSIN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(oogThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqIPACheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQIPA");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(hmdThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HMDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqPhcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQPHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"NoNeed".equals(imcoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}
					if( (!"pass".equals(oogSurchargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("OVERWEIGHTOOGSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ( (!"pass".equals(otfrCheck) && invoiceGenerateRes.getSpecial().equals("OT/FR IG")) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OTFR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ((!"NoNeed".equals(imco51Check)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO51");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if( (!"NoNeed".equals(imcoThcCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(breakBulk)) {
						invoiceGenerateRes.setSubmitDisableMode("BREAKBULK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(lumpsum)) {
						invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(mtContChargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if( invgen && (invoiceGenerateRes.getSubmitex_rate()==null || invoiceGenerateRes.getSubmitex_rate().isEmpty()) ){
						invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if(invgen && (invoiceGenerateRes.getPayerEmail().equals("N") ) ){
						invoiceGenerateRes.setSubmitDisableMode("PAYEREMAIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if(invgen && ( (!invoiceGenerateRes.getBlSector().equalsIgnoreCase(invoiceGenerateRes.getService())) && (invoiceGenerateRes.getSubmitQuotationNo().indexOf("QT")==-1) ) ){
						invoiceGenerateRes.setSubmitDisableMode("FLSQUOTSERVICE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && (invoiceGenerateRes.getQuotType().toUpperCase().equalsIgnoreCase("PROVISIONAL") ) ) {
						invoiceGenerateRes.setSubmitDisableMode("PROVISIONALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("PRMOC") ) ) && ((  !invoiceGenerateRes.getSubmitShortMlo().equals("PERMA")&& !invoiceGenerateRes.getQuotPrmoc().equals("Y") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS")) && invoiceGenerateRes.getCheckImco()==false ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BLPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getQuotPrmoc().equals("Y")) && ( (!invoiceGenerateRes.getSpecial().equals("PRMOC")) ) )){
			        	invoiceGenerateRes.setSubmitDisableMode("QUOTEPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && ( (invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF") && (!invoiceGenerateRes.getQuotVoyage().toUpperCase().contains(invoiceGenerateVal.getVoyageId().toUpperCase())) ) || (!invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF")) ) ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("ONEOFFSPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("BREAKBULK") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BREAKBULK")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BREAKBULKQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equals("LUMPSUM") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LUMPSUM")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (("T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) || "T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ((!"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) && !"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("T/S")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
					/*
					 * if(invgen && (
					 * ((invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (!invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") &&
					 * !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 * if(invgen && ( (
					 * (!invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") ||
					 * invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 */
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        
			        if(invgen && ( invoiceGenerateRes.getSpecial().equals("CASHEW") && !invoiceGenerateRes.getSubmitQuotContainerType().toUpperCase().equals("CASHEW") ) ){
			            invoiceGenerateRes.setSubmitDisableMode("CASHEW");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			 //       }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("HAP") || invoiceGenerateRes.getSubmitShortMlo().equals("HMM") || invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			        }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){ 
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            
			            Boolean sailingDatePOLISOCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAME_ISO_SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
			            
						Boolean sailingDateCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
						
						if (!sailingDatePOLISOCheck && !sailingDateCheck) {
			            	invoiceGenerateRes.setSubmitDisableMode("HAPSAILINGDATEMISMATCH");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}
			        }  if(invgen && (  invoiceGenerateRes.getSubmitShortMlo().equals("NYK")  ) && 
			        		( ( invoiceGenerateRes.getBlSector().matches("CCG SERVICE|IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
			        				( invoiceGenerateRes.getBlSector().matches("IWCS")  ) ||
			        				( invoiceGenerateRes.getBlSector().matches("IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("OMSOH|QAHMD")) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
			        	
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            } 
			        }  if(invgen && //( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   )   &&   
				        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
				        	
				            if(invoiceGenerateRes.getSubmitWoNo()==null){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            }
				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            } 
				        }
			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ADM")   && invoiceGenerateRes.getBlSector().equals("UAE-UMQ") )  &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			            
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			        }  if(invgen && (invoiceGenerateRes.getSubmitShortPayer().equals("-")) ){
			        		invoiceGenerateRes.setSubmitDisableMode("PAYERALERT");
			        		invoiceGenerateRes.setCheckalt(true);
			        		invgen = false;
			        }  if(invgen && ( invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO")) ){
			        	if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")  )){
			        	} else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
		                	////////to allow galex sectors/////////////////////////////////
		                } else {
			        		if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") && invoiceGenerateRes.getCompany().equals("C0003") && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) )){
			        		} else if( (!invoiceGenerateRes.getSpecial().equals("Direct")) && ((!invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || !invoiceGenerateRes.getSubmitShortMlo().equals("IACC") ) && !invoiceGenerateRes.getSubmitSubSlot().equals("FPL") && !invoiceGenerateRes.getSpecial().equals("Stack Usage") )){
			        			if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY")) ){
			        				/////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
			        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
			        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
			                    } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
			        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") && (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && (invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  || invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for CHINA to GERMANY & Vice Versa /////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
				                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
				                } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
			                    	invoiceGenerateRes.setCheckalt(true);
			                    	invgen = false;
			                    }
			        		}
			        	}
			        }  if (invgen && (invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ) {
			            if (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") ) {
			                if (invoiceGenerateRes.getSpecial().equals("Direct") || ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") )) {
			                } else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
			                	////////to allow galex sectors/////////////////////////////////
			                } else if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|CNSHK|CNNSA|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY") ) ){
			                	   /////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSubmitPol().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("IDJKT") && (invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("CY/HK") || invoiceGenerateRes.getBookShip().equals("CY/CY"))) ){
		        				/////to allow direct quotation only for Indonesia ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("HK/CY"))) || (invoiceGenerateRes.getSubmitPod().matches("THLCH") && (invoiceGenerateRes.getBookShip().equals("CY/HK"))) ){
		        				/////to allow direct quotation only for THAILAND ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getSubmitPol().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
			                	   /////to allow direct quotation only for VNSGN|VNITC ports with ceratin shipment terms
			                } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
		        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") &&  (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && ( invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  ||  invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if(invoiceGenerateRes.getSubmitSubSlot().equals("FPL")){
			                	/////to pick direct quotation for FPL subslot/////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for CHINA to GERMANY & Vice Versa /////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
			                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
			                } else if((invoiceGenerateRes.getSpecial().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"))  
			                		&& invoiceGenerateRes.getSubmitQuotContainerType().matches("T/S ON CUSTOMER ACCOUNT AND T/S CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO|T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO|T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO|T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL|T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")){
			                	/////to pick direct quotation for T/S ON CUSTOMER ACCOUNT AND T/S CARGO special and quotation container type /////////////
			                } else {
			                    if ( (invoiceGenerateRes.getCompany().equals("C0003") || (invoiceGenerateRes.getSubmitPol().matches("PSA"))) && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) ) {
			                    } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
					        		invoiceGenerateRes.setCheckalt(true);
					        		invgen = false;
			                    }
			                }
			            } else if ( !invoiceGenerateRes.getFlsPot().equals(invoiceGenerateRes.getQuotPot()) ) {
			                if (invoiceGenerateRes.getQuotPot().isEmpty() && (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("FI/CY") || invoiceGenerateRes.getQuotShip().equals("HK/CY") || invoiceGenerateRes.getQuotShip().equals("CY/HK") || invoiceGenerateRes.getQuotShip().equals("TK/FO") || invoiceGenerateRes.getQuotShip().equals("CY/TK") || invoiceGenerateRes.getQuotShip().equals("CY/CY") )) {
			                    if (!invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod())) {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
			                        invgen = false;
			                    }
			                } else {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
		                        invgen = false;
			                }

			            }
			        }  if(invgen && (!invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ){
			        	if ((invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")) && !invoiceGenerateRes.getSubmitBillingTerms().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getSpecial().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getBookShip().equals("CY/FO") && !invoiceGenerateRes.getBookShip().equals("CYFO") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS") && !invoiceGenerateRes.getBookShip().equals("FICY") && !invoiceGenerateRes.getBookShip().equals("FI/CY")) {
			                if (!invoiceGenerateRes.getSubmitShortMlo().equals("CMA") ) {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
		                        invgen = false;
			                } else {
			                    if ((invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF") ) && invoiceGenerateRes.getSubmitPod().equals("SOBBO") ) {
			                    } else {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
			                        invgen = false;
			                    }
			                }

			            }
			        }  if(invgen && ( (!invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getBookShip().equals(invoiceGenerateRes.getQuotShip()) ) || ( (invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getQuotShip().equals("FIFO")) ) ) ){
			        	if (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") ) {
		                    if ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") ) {
		                    } else {
		                    	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
		                        invgen = false;
		                    }
		                } else {
		                	invoiceGenerateRes.setCheckalt(true);
	                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
	                        invgen = false;
		                }
			        }  if (invgen && (invoiceGenerateRes.getBboLoading() != null && invoiceGenerateRes.getBboLoading().equals("N") ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("BBOALERTJ");
		        		invoiceGenerateRes.setCheckalt(true);
		        		invgen = false;
			        } if (!"pass".equals(shangaiTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNSHATHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(ningBoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNNGBTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(cntaoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNTAOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(mesaieedTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("MESAIEEDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(vietnamSPITCThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("vietnamSPITCThcCheck");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(portsudanTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("PORTSUDANTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_OOGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOOOGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_IGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOIGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HMM") && (invoiceGenerateRes.getSubmitPol().contains("JEA") || invoiceGenerateRes.getSubmitPod().contains("JEA") ) ) {
						Boolean checkHmmWOGrpInv = false;
						if(isIsoBased){
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHmmWOGrpInv!=null && checkHmmWOGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("HMMGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						}else{
							List<Map<String, Object>> altrRows = jdbcTemplate
									.queryForList(PcsInvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HMM(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()));
							for (Map row1 : altrRows) {
								if (row1.get("bl_no") != null) {
									InvoiceGenerationValue invGenVal= invoiceGenerateVal;
									invGenVal.setPol("");
									invGenVal.setPod("");
									InvoiceGenerateResultBean rsBean = getBLQuoteCheck(invGenVal, quotno, (String) row1.get("bl_no"),quotPayer);
									if(rsBean != null && rsBean.getCheckalt()==true){
										invoiceGenerateRes.setSubmitDisableMode(rsBean.getSubmitDisableMode());
										invoiceGenerateRes.setCheckalt(rsBean.getCheckalt());
										invgen = false;	
										break;										
									}
								}
							}
						}
					} if (!"pass".equals(flexiWhiteSpirit) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIWHITESPIRIT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBaseOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBitumen) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMEN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiFurnaceOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiAlkylBenzene) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIALKYLBENZENE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiGeneral) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (invgen && OOGSlotLossVal<=0 && invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG") ) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTYPE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if(invgen) {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}
			}
			}
			} 
				 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}
	
	public String getcompcodebysector(String submitVoyageId) throws CustomException {
		String companyCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getcompanycode, submitVoyageId);
			for (Map<String, Object> row : rows) {
				companyCode = row.get("sec_company_code").toString();
			}

		} catch (DataAccessException e) {
			LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		return companyCode;
	}
	
	private String getBillingTerms(String blNo) {
		String billingTerms = new String();
		try{
			List<Map<String, Object>> loadDetails;
			loadDetails = jdbcTemplate.queryForList("select  null_or_empty(billing_terms,'') as billingTerms from loading_summary where loading_id in ("
					 +"	select loading_no from bill_of_lading_hdr where bl_no=?)", blNo.toUpperCase());
		
			for (Map<String, Object> row1 : loadDetails) {
				billingTerms = (String) row1.get("billingTerms");
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return billingTerms;
	}
	
	public String getPayerPaymentCenter(String payer) {
		String paymentCountry = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getPayerPaymentCenter, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						paymentCountry = String.valueOf(rowValues.get("PAYMENT_COUNTRY"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return paymentCountry;
	}
	
	public String getPayerEmail(String payer) {
		String payerEmail = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GETPAYERMAILID, new Object[] { payer });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						payerEmail = String.valueOf(rowValues.get("PAYER_FINANCE_EMAIL"));
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return payerEmail;
	}
	
	public String getSlotCount(String blno) {
		String slotCount = "N";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GETSLOTCOUNT, new Object[] { blno });
				if (rows1.size() > 0) {
					for (Map<String, Object> rowValues : rows1) {
						slotCount = String.valueOf(rowValues.get("FLAG"));
						
					}
				}


		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return slotCount;
	}
	
	private String CheckOFQtyandRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,boolean isIsoBased) {
		String flag = "pass";
		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF; // "SC0001";

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;
			
			int r20;
			int r40;

			int oog20;
			int oog40;
			
			int ri20;
			int ri40;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				
				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());
				
				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());
				

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OF,blSector,
						quotno, pol, pod, SURCHARGE_CODE_OF,blSector, quotno,SURCHARGE_CODE_OF);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, SURCHARGE_CODE_OF,blSector,
								quotno, pol, pod, SURCHARGE_CODE_OF,blSector, quotno,SURCHARGE_CODE_OF);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OF,
					quotno, pol, pod, SURCHARGE_CODE_OF,quotno,SURCHARGE_CODE_OF);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, SURCHARGE_CODE_OF,
								quotno, pol, pod, SURCHARGE_CODE_OF,quotno,SURCHARGE_CODE_OF);
					}	
				}

				
				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() <= 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() <= 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()<= 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() <= 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() <= 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() <= 0)
							
							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)							

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String CheckQtyRateRefer(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
			//String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;

			int r20 = 0;
			int r40 = 0;
			
			int oog20 = 0;
			int oog40 = 0;
			int oogSL = 0;
			
			int ri20 = 0;
			int ri40 = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_RF)) {
					r20 = Integer.parseInt(row.get("R20").toString());
					r40 = Integer.parseInt(row.get("R40").toString());
				
					ri20 = Integer.parseInt(row.get("RI20").toString());
					ri40 = Integer.parseInt(row.get("RI40").toString());
				}

				if (surcode.equals(SURCHARGE_CODE_OOG) || surcode.equals(SURCHARGE_CODE_OOG_THC)) {
					oog20 = Integer.parseInt(row.get("OOG20").toString());
					oog40 = Integer.parseInt(row.get("OOG40").toString());
					oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());
					
					if(oogSL > 0){
					
					lumpsumRate = gettingLumpsumRate(quotno,pol, pod, blSector, sectorFlag, oogSL,isIsoBased);			
						
					}
					
					
				}


				if (r20 > 0 || r40 > 0 || ri20 > 0 || ri40 > 0 || oog20 > 0 || oog40 > 0) {
					
					HashMap mapObj = new HashMap();
					List<Map<String, Object>> rows1 = null;
							
							if(sectorFlag){
							
								rows1 =	jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
							quotno, pol, pod, surcode,blSector, quotno,surcode);
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
											quotno, pol, pod, surcode,blSector, quotno,surcode);
								}
							}else{
								rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
										quotno, pol, pod, surcode,quotno,surcode);	
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
											quotno, pol, pod, surcode,quotno,surcode);
								}
							}

					for (Map<String, Object> row2 : rows1) {

						mapObj.put("D20", row2.get("D20").toString());
						mapObj.put("D40", row2.get("D40").toString());

					}

					if (mapObj.isEmpty()) {
						flag = blno;
					} else {

						if ((r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
								|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
								
								|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue()== 0)
							    || (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							   
							    || ((oog20 > 0 ||  oog40 > 0) && Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0)) {

							flag = blno;
						} else {
							flag = "pass";
						}
						
						
						if(surcode.equals(SURCHARGE_CODE_OOG_THC)) {
							
							if ((oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue()== 0)
						     || (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)) {

								flag = blno;
							} else {
								flag = "pass";
							}	
							
						}

					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String CheckUMQTHCRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,String surcode,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());
				
							

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}					
				}

				
				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()== 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)
																				

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

			/*if(surcode.equals("SC0012") && (totCount-(m20+m40+m45))==0 ){//////checking for PHC SURCHARGE only for laden containers///////////
				 flag = "pass";
			}
			*/
			if(surcode.equals("SC0012") && (totCount-(m20+m40+m45))==0 && (pol.matches("AEJE1|AEJE2|AEJE3|AEJE4") || pod.matches("AEJE1|AEJE2|AEJE3|AEJE4") )){//////checking for PHC SURCHARGE only for laden containers for JAL to UMQ and vv///////////
				 flag = "pass";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	/////////////// For IPA Surcharge even if the laden rate is zero, system
	/////////////// will allow to generate invoice -- based on the mail GQT43880
	/////////////// - NIL IPA FOR LADEN UNITS NOT RELFECTING (mail Sub) as per
	/////////////// Sujatha's request discussed with Gopi on 29-06-2024
	/////////////// ///////////////
	private String CheckMT_IPARateNew(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag, String surcode, boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";

		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int totCount = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());

				HashMap mapObj = new HashMap();

				List<Map<String, Object>> rows1 = null;

				if (sectorFlag) {

					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode, blSector, quotno,
							surcode);
					if ((rows1 == null || rows1.size() == 0) && isIsoBased) {
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode, blSector, quotno, pol, pod, surcode, blSector,
								quotno, surcode);
					}
				} else {

					rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode, quotno, pol, pod, surcode, quotno, surcode);
					if ((rows1 == null || rows1.size() == 0) && isIsoBased) {
						rows1 = jdbcTemplate.queryForList(InvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode, quotno, pol, pod, surcode, quotno, surcode);
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {

					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0) || (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

				// if((surcode.equalsIgnoreCase("SC0074") && ((m20 > 0 &&
				// Double.valueOf((mapObj.get("M20").toString())).intValue() ==
				// 0)
				// || (m40 > 0 &&
				// Double.valueOf((mapObj.get("M40").toString())).intValue() ==
				// 0)
				// || (m45 > 0 &&
				// Double.valueOf((mapObj.get("M45").toString())).intValue()==
				// 0)))){
				// flag = blno;
				// }else {
				// flag = "pass";
				// }

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	private String CheckFlexiRateNew(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,String surcode,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int flexi_20 = 0;
			int flexi_40 = 0;
			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				flexi_20 = Integer.parseInt(row.get("FLEXI_20").toString());
				flexi_40 = Integer.parseInt(row.get("FLEXI_40").toString());
				totCount = Integer.parseInt(row.get("tot_cont").toString());
				
							

				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}					
				}

				
				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ( (flexi_20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (flexi_40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String checkSlotssfAvail(String blno) {
		ResultSet rs = null;
		String flag = "GREEN";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.checkSlotssfAvail, blno);

			for (Map<String, Object> row : rows) {
				flag = row.get("SLOT_CODE").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO, "
				+ " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
				+ " lo.SUBSLOT from loading_summary lo , BILL_OF_LADING_HDR bl where bl.loading_no=lo.LOADING_ID and bl.bl_no = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));

				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));
				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));

				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
			}

		}
		return objLoadingSummaryBean;

	}
	
	private String checkIMCORateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;

		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;
		
				
		int oogi20 = 0;
		int oogi40 = 0;

		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				
				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
				
				//if(DI20DI40List.get(13).toString().equals("IMOOG20")){
				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());
				//}
				
				//if(DI20DI40List.get(13).toString().equals("IMOOG40")){
				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());
				//}
				
				
				
			}
			
		   String sQuot="";
		   sQuot = invoiceGenVal.getSubmitQuotationNo().substring(0, 2);
			

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}
					
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20RateSectorTrans_iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}						
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
						
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20RateTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20RateTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}						
					}
					
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{

						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}						
					}
					
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}	
				}

				
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
					
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}	
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40RateSectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40RateSectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}	
					}
				}else{
					
					
					if (!sQuot.equalsIgnoreCase("QT")) {
						
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
						
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40RateTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40RateTrans_Iso , invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO);
						}
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
					}else{
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40SectorTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40SectorTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(),  SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
						}
					}
				}else{
					
					if (!sQuot.equalsIgnoreCase("QT")) {
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
					}else{
					
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40NewTrans, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						if( (rows==null || rows.size()==0) && isIsoBased){
							rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40NewTrans_Iso, invoiceGenVal.getSubmitQuotationNo(),
									invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), SURCHARGE_CODE_IMCO);
						}
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	private String checkIMCO51RateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;


		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;

		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
			}
			
			if (im20 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){

				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
						SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
								SURCHARGE_CODE_IMCO_FIVE_ONE);
					}
				}
				
			
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 

			if (im40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
						invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
						SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE,invoiceGenVal.getBlSector());
				}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
							SURCHARGE_CODE_IMCO_FIVE_ONE);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(),
								SURCHARGE_CODE_IMCO_FIVE_ONE);
					}	
				}
				
				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			} 


			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	private String checkOTFRRate(String quotno, String blno, String pol, String pod,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR; 
		

		ArrayList oflist = new ArrayList();

		try {

			int m20;
			int m40;
			int m45;

			int d20;
			int d40;
			int d45;
			
			int r20;
			int r40;

			int oog20;
			int oog40;
			
			int ri20;
			int ri40;


			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				d20 = Integer.parseInt(row.get("D20").toString());
				d40 = Integer.parseInt(row.get("D40").toString());
				d45 = Integer.parseInt(row.get("D45").toString());
				
				r20 = Integer.parseInt(row.get("R20").toString());
				r40 = Integer.parseInt(row.get("R40").toString());
				
				oog20 = Integer.parseInt(row.get("OOG20").toString());
				oog40 = Integer.parseInt(row.get("OOG40").toString());

				ri20 = Integer.parseInt(row.get("RI20").toString());
				ri40 = Integer.parseInt(row.get("RI40").toString());


				HashMap mapObj = new HashMap();
				
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
					
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,
						quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,quotno,SURCHARGE_CODE_OT_FR);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector,
								quotno, pol, pod, SURCHARGE_CODE_OT_FR,blSector, quotno,SURCHARGE_CODE_OT_FR);
					}
				}else{
					
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, SURCHARGE_CODE_OT_FR,
					quotno, pol, pod, SURCHARGE_CODE_OT_FR,quotno,SURCHARGE_CODE_OT_FR);
					if( (rows1==null || rows1.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, SURCHARGE_CODE_OT_FR, quotno, pol, pod, SURCHARGE_CODE_OT_FR,quotno,SURCHARGE_CODE_OT_FR);	
					}
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
					mapObj.put("D45", row2.get("D45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue() == 0)

							|| (d20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (d40 > 0 &&  Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							|| (d45 > 0 && Double.valueOf((mapObj.get("D45").toString())).intValue() == 0)
							
							|| (r20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (r40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (ri20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (ri40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)
							
							|| (oog20 > 0 && Double.valueOf((mapObj.get("D20").toString())).intValue() == 0)
							|| (oog40 > 0 && Double.valueOf((mapObj.get("D40").toString())).intValue() == 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private InvoiceGenerateResultBean getBLQuoteCheck(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno,String quotPayer) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int first = 0;
		int last = 0;
		boolean flag = true;
		String billingTerms = "";
        
		InvoiceGenerateResultBean invoiceGenerateRes = null;
		Boolean isTsJalAct = false;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; 
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; 
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; 
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; 
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;
			String SURCHARGE_CODE_OVERWEIGHT= AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
			String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
			
			String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;

			String company = getcompcodebysector(invoiceGenerateVal.getVoyageId()) ;
					//invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = PcsInvoiceGenerateQuery.samplequery;
			String bboQuery=PcsInvoiceGenerateQuery.samplequeryForBBO;
			String subSlot = gettingSubSlotName(blno);
			String invoiceToPayer = getInvoiceToPayer(blno);
			String flsSpecial = "";
			
			//invoiceToPayer,quotPayer
			String bboQry=" and  (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
			String notBBOQry=" and not (a.mlo_id='C00167' and (b.pol in ('AEJE1','AEJE2','AEJE3','AEJE4','AEKLF') and b.pod='SOBBO')) ";
//			System.out.println("bbo query=>"+bboQry);
//			System.out.println("not bbo query=>"+notBBOQry);
			/*String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,quotPayer,quotPayer);
			queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,quotPayer,quotPayer) +bboQry;*/
			
			String queryforexecute = filteringQuery(invoiceGenerateVal, query,subSlot,invoiceToPayer,quotPayer);
//			queryforexecute+=notBBOQry+ " union "+ filteringQuery(invoiceGenerateVal, bboQuery,subSlot,invoiceToPayer,quotPayer) +bboQry;
			
			//queryforexecute = "select * from ( "+queryforexecute+" )t where fls_pot = quot_pot ";
			String BTLQUERY = " select * from(with a as( "
					+ " SELECT  hdr.bl_no, vq.valid_from, vq.valid_till,l.wo_no, vq.quotation_no, vq.mlo_id, l.pol,CASE "
					+ "             WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "         ELSE hdr.fpod  END AS pod,hdr.pot,l.IMCO_FLAG,l.FLEXI_FLAG,l.SPECIAL,l.SHIPMENT,l.stack_type as stackType,l.fpod, "
					+ "     get_port_iso(l.pod) as fls_pot,l.pod as fls_pod,to_date(to_char(l.sailing_dt, 'MM/DD/YYYY'::text), 'MM/DD/YYYY'::text) AS bl_date, "
					+ " get_company(l.subslot) as SUB_SLOT,l.FLAG,  l.remarks, vq.shipper_id, vq.sector FROM vw_quotation_details_pcs vq, bill_of_lading_hdr hdr, voyage v,subslot_payer_mapping spm,quotation q, "
					+ "         loading_summary l  WHERE vq.pol::text = hdr.pol::text AND   hdr.voyage::text = v.voyage_id::text AND hdr.loading_no::text = l.loading_id::text  "
					+ " AND vq.pod::text =   CASE   WHEN hdr.fpod IS NULL OR hdr.fpod::text = ''::text OR hdr.fpod::text = ' '::text THEN hdr.pod "
					+ "             ELSE hdr.fpod                END::text and spm.subslot=l.subslot and spm.payer=vq.shipper_id "
					+ " and  (hdr.approved_by::text <> 'y'::text OR hdr.approved_by IS NULL OR hdr.approved_by::text = ''::text) and q.sub_slot=l.subslot and vq.quotation_no=q.quotation_no and hdr.bl_no =?) "
					+ " select distinct(a.quotation_no),a.bl_no,a.wo_no,to_char(a.bl_date,'dd/mm/yyyy') SAILING_DT,a.SHIPPER_ID,a.pol,a.pod,a.pot, "
					+ " coalesce(substr(coalesce(qp.remarks,f.remarks),0,(case WHEN position('<>' in coalesce(qp.remarks,f.remarks))=0 THEN  "
					+ " length(coalesce(qp.remarks,f.remarks)) ELSE position('<>' in coalesce(qp.remarks,f.remarks)) END)),'') as quote_remarks,a.remarks,a.IMCO_FLAG, "
					+ " a.FLEXI_FLAG,a.SPECIAL,a.SHIPMENT,a.stackType,f.QUOTATION_TYPE,a.sub_slot,a.flag,qp.TERMS_OF_SHIPMENT,get_port_iso(qp.pot) as quot_pot, "
					+ " a.fls_pot,a.fls_pod,f.voyage as quot_voyage  ,a.mlo_id,a.sector,a.fpod as lfpod,a.pod as lpod "
					+ " from a,QUOTATION_PORT_PAIR qp,quotation f where a.quotation_no=? and a.quotation_no=qp.quotation_no "
					+ " and get_port_iso(qp.pol)=get_port_iso(a.pol)  and qp.active='Y' and f.quotation_no=a.quotation_no  ) tt";
//			System.out.println("queryforexecute => "+queryforexecute+" union" +BTLQUERY);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute+" union" +BTLQUERY, quotno, invoiceGenerateVal.getVoyageId(), blno,blno,quotno);
			
			
			for (Map<String, Object> row : rows) {
				 /*if(((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("TERMS_OF_SHIPMENT")) != "FIFO") && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))){*/
				//&& ( (((String) row.get("SHIPMENT")).equalsIgnoreCase("") || ((String) row.get("SHIPMENT"))==null) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT"))))
				
				boolean chkShipment = true;
				
				/*if(((String) row.get("SHIPMENT"))!=null){
					if((((String) row.get("SHIPMENT")).equalsIgnoreCase("")) || ((String) row.get("TERMS_OF_SHIPMENT")).equalsIgnoreCase(((String) row.get("SHIPMENT")))){
						chkShipment = true;
					}else{
						chkShipment = false;
					}
				}else{
					chkShipment = true;
				}*/
				int chkPyrAct = 0;				
				//chkPyrAct = jdbcTemplate.queryForInt("select count(*) from payer_master where payer_active = 'Y' and payer_code = ?",new Object[] {row.get("SHIPPER_ID").toString() });
				
				List<Map<String, Object>> chkPyrActQ = jdbcTemplate.queryForList("select count(*)::int as CntPayerAct from payer_master where payer_active = 'Y' and payer_code = ? ", new Object[] {row.get("SHIPPER_ID").toString() });
				
				for (Map<String, Object> chkPyrActR : chkPyrActQ) {
					if (chkPyrActR.get("CntPayerAct") != null && !chkPyrActR.get("CntPayerAct").equals("null")) {
						chkPyrAct = (int) chkPyrActR.get("CntPayerAct") ;
					}					
				}
				
				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					flsSpecial = (String) row.get("SPECIAL");
				} else {
					flsSpecial="";
				}
				
				billingTerms = getBillingTerms(row.get("bl_no").toString());
				
//				if(chkPyrAct>0)System.out.println("PAYER ACTIVE--===========");
//				else System.out.println("PAYER INACTIVE--===========");
//				if(((((((quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) || ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != ""))) || !(quotno.contains("QT"))) && chkShipment))) && chkPyrAct>0){
				if(  ( ( ( (quotno.contains("QT") && ((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT"))) 
						|| ((((String) row.get("LPOD")).equalsIgnoreCase((String) row.get("LFPOD"))) && (((String) row.get("QUOT_POT")) != null || ((String) row.get("QUOT_POT")) != "")))
						|| !(quotno.contains("QT")) ) 
						|| ( quotno.contains("QT") && (flsSpecial.equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) && (((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) || !((String) row.get("FLS_POT")).equalsIgnoreCase((String) row.get("QUOT_POT")) )   ) )
							&& chkShipment && chkPyrAct>0    ){
					String blSector = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getBlSector,new Object[]{row.get("bl_no").toString()},String.class);

					boolean isIsoBased = false;
					isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
				/////to check either POL or POd based ISO
					if(isIsoBased==false){
						isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{blSector,row.get("pol").toString(),row.get("pod").toString()},Boolean.class);
					}
					
					///added code to allow vessel skipping with QT quote even pot doesnot match////// 
//					if(blSector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("pod").toString().contains("JEA") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("pod").toString().matches("JCT|CICT|SAGT") ) ){
//						isIsoBased = true;
//					}
//					if(blSector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("pod").toString().matches("MYPKL|MYPKG") ) ){
//						isIsoBased = true;
//					}
//					 System.out.println("conditionvalidation");
					 Integer quotSubslotCheck=1;
					 //////////Subslot checking with quotation for dubai and singapore//////
					 if(company.equalsIgnoreCase("C0001") || company.equalsIgnoreCase("C0028")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}else if (company.equalsIgnoreCase("C0003")){
					 try{
						 String sltCde = gettingSubSlotName(row.get("bl_no").toString());
						 quotSubslotCheck=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_QUOT_SUBSLOT_TYPE_SING,new Object[]{sltCde,sltCde,row.get("quotation_no").toString()},Integer.class);
//						 System.out.println("Quotation Sub Slot-"+quotSubslotCheck);	
					 }catch(Exception e){
							e.printStackTrace();
						}
				}
					 ///////
					 if(quotSubslotCheck==1){
				invoiceGenerateRes = new InvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);

				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				if (row.get("SPECIAL") != null && !row.get("SPECIAL").equals("null")) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}
				
				if (row.get("SHIPPER_ID") != null) {
				invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
				}
				}else{
					invoiceGenerateRes.setSubmitPayer("-");
					invoiceGenerateRes.setSubmitShortPayer("-");
				}
				

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());
				
				if (row.get("wo_no") != null) {
				invoiceGenerateRes.setSubmitWoNo(row.get("wo_no").toString());
				}else{
				invoiceGenerateRes.setSubmitWoNo("");	
				}
				
				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				try{
					invoiceGenerateRes.setSubmitQuotContainerType(jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_QUOT_CONT_TYPE,new Object[]{row.get("quotation_no").toString()},String.class));
//					isTsJalAct = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_TSJALACT,new Object[]{row.get("quotation_no").toString()},Boolean.class);
				}catch(Exception e){
					e.printStackTrace();
				}
				invoiceGenerateRes.setSubmitSailingDate(row.get("SAILING_DT").toString());

				String Pyr = invoiceGenerateRes.getSubmitPayer();
				String payCenter = getPayerPaymentCenter(Pyr);
				
				if("C0007".equals(payCenter)){
					
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrateLanka, invoiceGenerateRes.getSubmitSailingDate());
					for (Map<String, Object> row2 : rows2) {
						invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

					}					
					
				}else{

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrate,invoiceGenerateRes.getSubmitSailingDate(), invoiceGenerateRes.getSubmitPayer());
				for (Map<String, Object> row2 : rows2) {
                    String exRate = "";
					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());
					
					if(row2.get("round")!= null){
						exRate = row2.get("round").toString();
					}
//anandh
					if (Pyr.equals("P00275")) {
						invoiceGenerateRes.setSubmitex_rate("3.685");
					}else if (Pyr.equals("P00046")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P01753")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P00290")) {
						invoiceGenerateRes.setSubmitex_rate("3.68");
					}else if(((Pyr.equals("P01695") || (CommonUtil.checkEmptyString(String.valueOf(row.get("mlo_id")))).equals("C00167")) && ((CommonUtil.checkEmptyString(String.valueOf(row.get("sector")))).equals("WEX")))){
						//'CMA' - C00167
						//'CMACGMPKL' - P01695
						invoiceGenerateRes.setSubmitex_rate("4.00");
					}else if(Pyr.matches("P04085|P00694")){
						invoiceGenerateRes.setSubmitex_rate("3.674");
					}
					else {

						invoiceGenerateRes.setSubmitex_rate(exRate);

					}

				}
				}
				
				if("USD".equals(invoiceGenerateRes.getSubmitCurrency())){
					invoiceGenerateRes.setSubmitex_rate("1");	
				}
				
				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				
				int vesselskpcount = ( invoiceGenerateRes.getSpecial().equalsIgnoreCase("VESSEL SKIPPING") || billingTerms.equalsIgnoreCase("VESSEL SKIPPING") ) ? 1 : 0;
//				int	vesselskpcount=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
				if (row.get("FLAG").toString().equals("1")  && vesselskpcount==0) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}

				invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));
				
				invoiceGenerateRes.setCheckImco(jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_imco,new Object[]{blno},Boolean.class));
				
				List<Map<String, Object>> isPrmoc = jdbcTemplate.queryForList("select is_prmoc as isPrmoc,t_s_jal_act from quotation where quotation_no = ? ", quotno);
				
				invoiceGenerateRes.setQuotPrmoc("");
				for (Map<String, Object> Prmoc : isPrmoc) {
					if (Prmoc.get("isPrmoc") != null && !Prmoc.get("isPrmoc").equals("null")) {
						invoiceGenerateRes.setQuotPrmoc((String) Prmoc.get("isPrmoc"));
//						isTsJalAct = (Prmoc.get("t_s_jal_act")!=null && ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
					}else{
						invoiceGenerateRes.setQuotPrmoc("");
					}
					if (Prmoc.get("t_s_jal_act") != null && !Prmoc.get("t_s_jal_act").equals("null")) {
						isTsJalAct = ( ((String) Prmoc.get("t_s_jal_act")).equals("Y")) ? true :false;
					}
				}
				
				if (row.get("stackType") != null && !row.get("stackType").equals("null")) {
					invoiceGenerateRes.setStackType((String) row.get("stackType"));
				} else {
					invoiceGenerateRes.setStackType("");
				}
				
//				System.out.println("Special------"+invoiceGenerateRes.getSpecial());

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}
				
				if (row.get("QUOT_VOYAGE") != null) {
					invoiceGenerateRes.setQuotVoyage((String) row.get("QUOT_VOYAGE"));
				} else {
					invoiceGenerateRes.setQuotVoyage("");
				}
				
				if (row.get("TERMS_OF_SHIPMENT") != null) {
					invoiceGenerateRes.setQuotShip((String) row.get("TERMS_OF_SHIPMENT"));
				} else {
					invoiceGenerateRes.setQuotShip("");
				}
				
				if (row.get("SHIPMENT") != null) {
					invoiceGenerateRes.setBookShip((String) row.get("SHIPMENT"));
				} else {
					invoiceGenerateRes.setBookShip("");
				}
				
				
				
				String payerEmail = getPayerEmail(Pyr);
				String slotCount = getSlotCount(invoiceGenerateRes.getSubmitBlno());
				
				if(!payerEmail.trim().equals("") && payerEmail != null){
					invoiceGenerateRes.setPayerEmail("Y");	
				}else{
					invoiceGenerateRes.setPayerEmail("N");
				}
				
				if(!slotCount.trim().equals("N") && slotCount != null){
					invoiceGenerateRes.setSlotAvail("Y");	
				}else{
					invoiceGenerateRes.setSlotAvail("N");
				}
				

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));
				
				//BBO Invoice Loading Check
//				if(CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitMlo()).equals("C00167") &&
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//						CommonUtil.returnEmptyForNull(invoiceGenerateRes.getSubmitPod()).equals("SOBBO")
//						){
//					int count=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.CHECK_CLOSED_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//					if(count==0){
//						count= jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.CHECK_CLOSED_ACTUAL_VOYAGE,new Object[]{invoiceGenerateVal.getVoyageId()},Integer.class);
//						invoiceGenerateRes.setBboLoading(count == 0 ? "N" : null);
//					}
//
//				}
				invoiceGenerateRes.setBboLoading( "Y");
				//POT Change
				
				if (row.get("FLS_POD") != null && !row.get("FLS_POD").equals("null")) {
					invoiceGenerateRes.setFlsPod((String) row.get("FLS_POD"));
				} else {
					invoiceGenerateRes.setFlsPod("");
				}
				
				if (row.get("FLS_POT") != null && !row.get("FLS_POT").equals("null")) {
					invoiceGenerateRes.setFlsPot((String) row.get("FLS_POT"));
				} else {
					invoiceGenerateRes.setFlsPot("");
				}
				
				if (row.get("QUOT_POT") != null && !row.get("QUOT_POT").equals("null")) {
					invoiceGenerateRes.setQuotPot((String) row.get("QUOT_POT"));
				} else {
					invoiceGenerateRes.setQuotPot("");
				}

				
				invoiceGenerateRes.setBlSector(blSector);
				
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getQuotSector, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				if( (rows5==null || rows5.size()==0) && isIsoBased){
					rows5 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getQuotSector_Iso, invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitPol(),invoiceGenerateRes.getSubmitPod(),blSector);
				}
					for (Map<String, Object> row3 : rows5) {

						if (row3.get("sector") != null) {
							invoiceGenerateRes.setSectorFlag(true);
						}
						if (blSector.equalsIgnoreCase(row3.get("sector").toString())) {
							invoiceGenerateRes.setService(row3.get("sector").toString());
							break;
						} else {
							invoiceGenerateRes.setService(null);
						}
					}
				if(rows5==null || rows5.size()==0){
					invoiceGenerateRes.setService(null);
				}

//				billingTerms = getBillingTerms(invoiceGenerateRes.getSubmitBlno());
//				invoiceGenerateRes.setSubmitBillingTerms(billingTerms);
				//End


				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////
				String blSectorCompany = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getBlSectorCompany,new Object[]{invoiceGenerateRes.getSubmitBlno()},String.class);

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				if(!msg.equals("pass") && invoiceGenerateRes.getSpecial()!=null && (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") || invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
					msg = "pass";
				}
				/* Code added at 10.11.15 */
				
				String referCheck = "pass";
				
				if(!invoiceGenerateRes.getSpecial().equalsIgnoreCase("RFDRY")){
					
				referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}

				/*String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO);*/
				

				String oogCheck = "pass";
				String oogSurchargeCheck = "pass";
				String oogCheckLumpsum = "pass";
				String ricecargoCheck = "pass";
				String oogHalfHeight = "pass";
				String breakBulk = "pass";
				String lumpsum = "pass";
				String OOGSlotLossValue = getOOGSlotValue(invoiceGenerateRes.getSubmitBlno());
				Integer OOGSlotLossVal = (OOGSlotLossValue==null || (OOGSlotLossValue!=null && OOGSlotLossValue.isEmpty())) ? 0 : Integer.parseInt(OOGSlotLossValue);
				
				if(blSectorCompany.equals("C0003")){
					
					 oogCheckLumpsum = CheckLumpsum(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
							
					
				}else{
					if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){

					 oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
					
				}
				
				if( (!blSectorCompany.equals("C0003")) && (invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")) && OOGSlotLossVal>0 ){
					oogSurchargeCheck = CheckOOGSurchargeAvail(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				breakBulk = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM") && (blSectorCompany.equalsIgnoreCase("C0001") || blSectorCompany.equalsIgnoreCase("C0028") || blSectorCompany.equals("C0029")) ){
				lumpsum = CheckBreakBulk(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial()!=null && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("BREAKBULK") && !invoiceGenerateRes.getSpecial().equalsIgnoreCase("LUMPSUM")){
				ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT, blSector, invoiceGenerateRes.isSectorFlag() );
				}
				
				if(invoiceGenerateRes.getSpecial().equals("HALF HEIGHT")){
					oogHalfHeight = checkHalfHeight(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_HALFHEIGHT, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
				}
					
				
				String oogThcCheck = "pass";
				String umqThcCheck = "pass";
				String umqIPACheck = "pass";
				String hmdThcCheck = "pass";
				String shangaiTHCCheck = "pass";
				String ningBoTHCCheck = "pass";
				String umqPhcCheck = "pass";
				String imcoThcCheck = "NoNeed";
				String mtContChargeCheck = "pass";
				String cntaoTHCCheck = "pass";
				String mesaieedTHCCheck = "pass";
				String vietnamSPITCThcCheck = "pass";
				String portsudanTHCCheck = "pass";
				String imco_OOGThcCheck = "pass";
				String imco_IGThcCheck = "pass";
				String flexiGeneral = "pass";
				String flexiAlkylBenzene = "pass";
				String flexiFurnaceOil = "pass";
				String flexiBitumen = "pass";
				String flexiBaseOil = "pass";
				String flexiWhiteSpirit = "pass";
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("IQSP|IQSS|ICT|IQSG|IQSK|UQR|IQUQC|IQBGT")){
					
				oogThcCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG_THC, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
				
				}
				
				if( (invoiceGenerateRes.getSubmitPol().matches("QAHMD") || invoiceGenerateRes.getSubmitPod().matches("QAHMD"))){
//					&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
//					(invoiceGenerateRes.getSubmitPod().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY")) || 
//					(invoiceGenerateRes.getSubmitPol().matches("QAHMD") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO")))
					hmdThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0045",isIsoBased);
					
					}
				
				/////shangaiTHC Check///////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNSHA") || invoiceGenerateRes.getSubmitPod().matches("CNSHA")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNSHA") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					shangaiTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0055",isIsoBased);
					
					}
				
				//////////Ningbo(CNNGB) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNNGB") || invoiceGenerateRes.getSubmitPod().matches("CNNGB")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNNGB") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
					
					ningBoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0056",isIsoBased);
					
					}
				
				//////////QINGDAO(CNTAO) THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("CNTAO") || invoiceGenerateRes.getSubmitPod().matches("CNTAO")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("CNTAO") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
							cntaoTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0060",isIsoBased);
							
				}
				
				//////////MESAIEED THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("QAMES") || invoiceGenerateRes.getSubmitPod().matches("QAMES")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("QAMES") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					mesaieedTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0078",isIsoBased);
							
				}
				
				////////// Vietnam(VNITC) THC check/////////
				if ((invoiceGenerateRes.getSubmitPol().matches("VNITC") || invoiceGenerateRes.getSubmitPod().matches("VNITC"))
						&& (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO")))
								|| (invoiceGenerateRes.getSubmitPod().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY"))
								|| (invoiceGenerateRes.getSubmitPol().matches("VNITC") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY|CY/HK")))) {

					vietnamSPITCThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitPol(),
							invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(), AccountsConstants.SURCHARGE_CODE_THC_SPITC_VN, isIsoBased);

				}
						
				//////////PORT SUDAN THC check/////////
				if( (invoiceGenerateRes.getSubmitPol().matches("SDPZU") || invoiceGenerateRes.getSubmitPod().matches("SDPZU")) && (((invoiceGenerateRes.getBookShip().matches("FIFO|FI/FO"))) ||
						(invoiceGenerateRes.getSubmitPod().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("FICY|FI/CY|CY/CY")) || 
						(invoiceGenerateRes.getSubmitPol().matches("SDPZU") && !invoiceGenerateRes.getBookShip().matches("CYFO|CY/FO|CY/CY")))){
						
					portsudanTHCCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0079",isIsoBased);
							
				}
						
				if(invoiceGenerateRes.getSubmitPol().matches("IQSS|IQSG|IQSK") || invoiceGenerateRes.getSubmitPod().matches("IQSS|IQSG|IQSK")){
					
					imcoThcCheck = checkIMCOTHCRateNew(invoiceGenerateRes,isIsoBased);
					
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSS|IQSG|IQSK|IQSP|ICT|IQBGT")){
					
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
					//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0014",isIsoBased);
					}
				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST") || invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|BMT|IQSG|IQUQC|IQBGT|IQIST")){
					//// Included IPA ADDITIONAL STEVEDORING CHARGES for all UQR ports/////////////
					umqIPACheck = CheckMT_IPARateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0074",isIsoBased);
				}
				
//				if(invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")){
//					
//					umqThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
//							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0031");
//					
//				}
				
				if(invoiceGenerateRes.getSubmitPol().matches("IQSK|IQSJ|IQSS|IQSP|IQIST") || invoiceGenerateRes.getSubmitPod().matches("IQSK|IQSJ|IQSS|IQSP|IQIST")){
					///////PHC check only for UMQ south ports//////////////
					if(!invoiceGenerateRes.getSubmitShortMlo().equalsIgnoreCase("LNL") && !(invoiceGenerateRes.getBookShip().equalsIgnoreCase("CYFO")|| invoiceGenerateRes.getBookShip().equalsIgnoreCase("CY/FO") ) ){
						umqPhcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0012",isIsoBased);
						
					}
				}

				////previously checked - UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK
				if((invoiceGenerateRes.getSubmitPol().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (invoiceGenerateRes.getSubmitPod().matches("UQR|IQSK|IQSJ|IQSS|IQSP|ICT|IQSG|IQUQC|IQBGT|IQIST")&&invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) ){
					
					mtContChargeCheck = CheckMTRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE, blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					
					}
				
				//////////IMCO+OOG special in FLS & rate check///////////
				if(invoiceGenerateRes.getSpecial().equals("IMCO+OOG") ){
					imco_OOGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0061",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("IMCO+IG") ){
					imco_IGThcCheck = CheckUMQTHCRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0073",isIsoBased);
				}
				//FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI GENERAL")  || invoiceGenerateRes.getSubmitBillingTerms().equals("FLEXI GENERAL")){
					flexiGeneral = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0032",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI LINEAR ALKYL BENZENE") ){
					flexiAlkylBenzene = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0068",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI FURNACE OIL") ){
					flexiFurnaceOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0067",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BITUMEN") ){
					flexiBitumen = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0066",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI BASE OIL") ){
					flexiBaseOil = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0065",isIsoBased);
				}
				
				if(invoiceGenerateRes.getSpecial().equals("FLEXI AROMATIC WHITE SPIRIT") ){
					flexiWhiteSpirit = CheckFlexiRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
							invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),"SC0064",isIsoBased);
				}

				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				String slotCheck="";
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
					String remarks=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingSummaryContainerBean.getLoadingId()},String.class);
					if(remarks != null && remarks.toLowerCase().contains("bundle")){
						 int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,invoiceGenerateRes.getSubmitBlno());
							if(count >0){
							slotCheck="GREEN";
							}else{
								slotCheck="RED";
							}
						
					}else{
					 slotCheck = getSlotStatusView(loadingSummaryContainerBean);
					}
					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					String imco51Check = checkIMCO51RateNew(invoiceGenerateRes,isIsoBased);
//					String imcoFlexiCheck = checkIMCOFlexiRateNew(invoiceGenerateRes);
//					String odoCheck = checkOdoRate(invoiceGenerateRes);
					String otfrCheck = "pass";
					if( !( (invoiceGenerateRes.getSubmitPol().matches("UQR") || invoiceGenerateRes.getSubmitPod().matches("UQR")) && (invoiceGenerateRes.getSubmitMlo().equalsIgnoreCase("C01280")) ) ){
						//// removed all THC calculation mandatory for ONE customer for UQR ports alone/////////////
						otfrCheck = checkOTFRRate(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
								invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), blSector, invoiceGenerateRes.isSectorFlag(),isIsoBased);
					}
					
					Boolean invgen = true;
					//anandh - 26-06-2017
					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(referCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}/* else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					}*/  if (!"pass".equals(oogCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(ricecargoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"pass".equals(oogHalfHeight) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HALFHEIGHT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}					
					 if (!"pass".equals(oogCheckLumpsum) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGSIN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(oogThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqIPACheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQIPA");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(hmdThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("HMDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(umqPhcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("UMQPHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"GREEN".equals(slotCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode(slotCheck);
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (!"NoNeed".equals(imcoCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}
//					if (!"NoNeed".equals(odoCheck) && invgen) {
//						invoiceGenerateRes.setSubmitDisableMode("ODO");
//						invoiceGenerateRes.setCheckalt(true);
//						invgen = false;
//					}
					if( (!"pass".equals(oogSurchargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("OVERWEIGHTOOGSURCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ( (!"pass".equals(otfrCheck) && invoiceGenerateRes.getSpecial().equals("OT/FR IG")) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("OTFR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if ((!"NoNeed".equals(imco51Check)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO51");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} /*if ((!"NoNeed".equals(imcoFlexiCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOFLX");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} */ if( (!"NoNeed".equals(imcoThcCheck)) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(breakBulk)) {
						invoiceGenerateRes.setSubmitDisableMode("BREAKBULK");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && !"pass".equals(lumpsum)) {
						invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if((!"pass".equals(mtContChargeCheck)) && invgen){
						invoiceGenerateRes.setSubmitDisableMode("MTCHARGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if( invgen && (invoiceGenerateRes.getSubmitex_rate()==null || invoiceGenerateRes.getSubmitex_rate().isEmpty()) ){
						invoiceGenerateRes.setSubmitDisableMode("EXCHGRATE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if(invgen && (invoiceGenerateRes.getPayerEmail().equals("N") ) ){
						invoiceGenerateRes.setSubmitDisableMode("PAYEREMAIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if(invgen && ( (!invoiceGenerateRes.getBlSector().equalsIgnoreCase(invoiceGenerateRes.getService())) && (invoiceGenerateRes.getSubmitQuotationNo().indexOf("QT")==-1) ) ){
						invoiceGenerateRes.setSubmitDisableMode("FLSQUOTSERVICE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}  if (invgen && (invoiceGenerateRes.getQuotType().toUpperCase().equalsIgnoreCase("PROVISIONAL") ) ) {
						invoiceGenerateRes.setSubmitDisableMode("PROVISIONALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("PRMOC") ) ) && ((  !invoiceGenerateRes.getSubmitShortMlo().equals("PERMA")&& !invoiceGenerateRes.getQuotPrmoc().equals("Y") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS")) && invoiceGenerateRes.getCheckImco()==false ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BLPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getQuotPrmoc().equals("Y")) && ( (!invoiceGenerateRes.getSpecial().equals("PRMOC")) ) )){
			        	invoiceGenerateRes.setSubmitDisableMode("QUOTEPROMOC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("MUNTAJAT CARGO / Q TERMINAL") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("MUNTAJAT"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MUNTAJAT CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MUNTAJATCARGOQTERMINAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if (invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("One-Off Rate") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("One-Off Rate")) && ( (invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF") && (!invoiceGenerateRes.getQuotVoyage().toUpperCase().contains(invoiceGenerateVal.getVoyageId().toUpperCase())) ) || (!invoiceGenerateRes.getQuotType().toUpperCase().equals("ONEOFF")) ) ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("ONEOFFSPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equals("BREAKBULK") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BREAKBULK")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BREAKBULKQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equals("LUMPSUM") && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LUMPSUM")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LUMPSUM");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (("T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) || "T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (!isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( ((!"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSpecial()) && !"T/S ON CUSTOMER ACCOUNT".equals(invoiceGenerateRes.getSubmitBillingTerms())) && (invoiceGenerateRes.getCompany().equals("C0001") || invoiceGenerateRes.getCompany().equals("C0028")) && (isTsJalAct) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSCUSTACJAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } /* if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BASE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BASE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI FURNACE OIL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI FURNACE OIL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOILQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI AROMATIC WHITE SPIRIT")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIAROMATICWHITESPIRITQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI LINEAR ALKYL BENZENE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXILINEARALKYLBENZENEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("FLEXI BITUMEN")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("FLEXI BITUMEN")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMENQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }*/  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MESSAID CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MESSAID CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MESSAIDCARGOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("MIXED IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("MIXED IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("MIXEDIMCOQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("LPG TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("LPG TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("LPGTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S HAZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S HAZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSHAZQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("HELIUM TANKS")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("HELIUM TANKS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("HELIUMTANKSQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("T/S")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TRANSSPECIALQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("CAR")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("CAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("CARQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("SPECIAL RATE") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("SPECIAL RATE"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("SPECIAL RATE") || invoiceGenerateRes.getSubmitQuotContainerTypeBilling().equalsIgnoreCase("SPECIAL RATE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("SPECIALRATEQUOTE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("ANIMAL FEED")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("ANIMAL FEED")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("ANIMALFEED");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
					/*
					 * if(invgen && (
					 * ((invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (!invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") &&
					 * !invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 * if(invgen && ( (
					 * (!invoiceGenerateRes.getSubmitBillingTerms().
					 * equalsIgnoreCase("Diff Ex.Vsls")) &&
					 * (invoiceGenerateRes.getSubmitQuotContainerType().
					 * equalsIgnoreCase("Diff Ex.Vsls") ||
					 * invoiceGenerateRes.getSubmitQuotContainerTypeBilling().
					 * equalsIgnoreCase("Diff Ex.Vsls")) ) ) ){
					 * invoiceGenerateRes.setSubmitDisableMode("Diff Ex.Vsls");
					 * invoiceGenerateRes.setCheckalt(true); invgen = false; }
					 */
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BITUTAINER")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BITUTAINER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BITUTAINER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("BOROUGE")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("BOROUGE")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("BOROUGE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("IKEA BIZ")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("IKEA BIZ")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("IKEA BIZ");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER AND IMCO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER AND IMCO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S REEFER AND IMCO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        } 
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL") && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        if(invgen && ( ( (!invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("REEFER BAF"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("REEFER BAF")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("REEFERBAF");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("T/S REEFER"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("T/S REEFER")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("TSREEFER");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( (invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL")  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("OOG SPECIAL"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG SPECIAL")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("OOG SPECIAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("GWADAR") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("GWADAR"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("GWADAR")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("GWADAR");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ((invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") || invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (!invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }  if(invgen && ( ( ( !invoiceGenerateRes.getSpecial().equalsIgnoreCase("WET BLUE SHIPMENTS") && !invoiceGenerateRes.getSubmitBillingTerms().equalsIgnoreCase("WET BLUE SHIPMENTS"))  && (invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("WET BLUE SHIPMENTS")) ) ) ){
			        	invoiceGenerateRes.setSubmitDisableMode("WET BLUE SHIPMENTS");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
			        }
			        
			        
			        if(invgen && ( invoiceGenerateRes.getSpecial().equals("CASHEW") && !invoiceGenerateRes.getSubmitQuotContainerType().toUpperCase().equals("CASHEW") ) ){
			            invoiceGenerateRes.setSubmitDisableMode("CASHEW");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
		//	        }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("HAP") || invoiceGenerateRes.getSubmitShortMlo().equals("HMM") || invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			        }  if(invgen && ((invoiceGenerateRes.getSubmitShortMlo().equals("GSLINE") || invoiceGenerateRes.getSubmitShortMlo().equals("OOCL") || invoiceGenerateRes.getSubmitShortMlo().equals("STOLT") ) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
   
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            
			            Boolean sailingDatePOLISOCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAME_ISO_SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
			            
						Boolean sailingDateCheck = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SAILING_DATE_CHECK_HAP(invoiceGenerateVal.getVoyageId(), invoiceGenerateRes.getSubmitBlno(), invoiceGenerateRes.getSubmitWoNo()),Boolean.class);
						
						if (!sailingDatePOLISOCheck && !sailingDateCheck) {
			            	invoiceGenerateRes.setSubmitDisableMode("HAPSAILINGDATEMISMATCH");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;
						}
			        }  if(invgen && (  invoiceGenerateRes.getSubmitShortMlo().equals("NYK")  ) && 
			        		( ( invoiceGenerateRes.getBlSector().matches("CCG SERVICE|IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
			        				( invoiceGenerateRes.getBlSector().matches("IWCS")  ) ||
			        				( invoiceGenerateRes.getBlSector().matches("IGI|NDX|ASX") && !invoiceGenerateRes.getSubmitPol().matches("OMSOH|QAHMD")) ) &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
			        	
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            } 
			        }  if(invgen && //( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   )   &&   
				        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
				        	
				            if(invoiceGenerateRes.getSubmitWoNo()==null){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            }
				            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//				            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//								invoiceGenerateRes.setCheckalt(true);
//								invgen = false;
				            } 
				        }
//			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ONE")   ) && 
//			        		( ( invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && invoiceGenerateRes.getSubmitPod().matches("KWSWK|KWSAA")) 
//			        			|| (  invoiceGenerateRes.getSubmitPol().matches("KWSWK|KWSAA") &&  invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))	 ) &&   
//			        			(invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000"))){
//			        	
//			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            }
//			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
//			            } 
//			        } 
			        if(invgen && ( invoiceGenerateRes.getSubmitShortMlo().equals("ADM")   && invoiceGenerateRes.getBlSector().equals("UAE-UMQ") )  &&   (invoiceGenerateRes.getSubmitSubSlot().equals("MARSALINER") || invoiceGenerateRes.getSubmitSubSlot().equals("BA1000")) ){
			            
			            if(invoiceGenerateRes.getSubmitWoNo()==null){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			            if(invoiceGenerateRes.getSubmitWoNo()!=null && (invoiceGenerateRes.getSubmitWoNo().isEmpty() || invoiceGenerateRes.getSubmitWoNo().replace(" ", "").isEmpty() || invoiceGenerateRes.getSubmitWoNo().toLowerCase().indexOf("tba")>-1  || invoiceGenerateRes.getSubmitWoNo().toLowerCase().trim().equals("1") )){
//			            	invoiceGenerateRes.setSubmitDisableMode("WONOALERT");
//							invoiceGenerateRes.setCheckalt(true);
//							invgen = false;
			            }
			        }  if(invgen && (invoiceGenerateRes.getSubmitShortPayer().equals("-")) ){
			        		invoiceGenerateRes.setSubmitDisableMode("PAYERALERT");
			        		invoiceGenerateRes.setCheckalt(true);
			        		invgen = false;
			        }  if(invgen && ( invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO")) ){
			        	if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")  )){
			        	} else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
		                	////////to allow galex sectors/////////////////////////////////
		                } else {
			        		if( (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("CYFO")) && (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") && invoiceGenerateRes.getCompany().equals("C0003") && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) )){
			        		} else if( (!invoiceGenerateRes.getSpecial().equals("Direct")) && ((!invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || !invoiceGenerateRes.getSubmitShortMlo().equals("IACC") ) && !invoiceGenerateRes.getSubmitSubSlot().equals("FPL") && !invoiceGenerateRes.getSpecial().equals("Stack Usage") )){
			        			if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY")) ){
			        				/////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                    } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
			        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
			                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") && (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && (invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  || invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                    	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                    } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for China to Germany and vice versa/////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
				                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
				                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
				                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
				                } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
			                    	invoiceGenerateRes.setCheckalt(true);
			                    	invgen = false;
			                    }
			        		}
			        	}
			        }  if (invgen && (invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ) {
			            if (invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("O") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("O") ) {
			                if (invoiceGenerateRes.getSpecial().equals("Direct") || ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") )) {
			                } else if(invoiceGenerateRes.getBlSector().matches("GALEX|CSC")){
			                	////////to allow galex sectors/////////////////////////////////
			                } else if((invoiceGenerateRes.getSubmitPol().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/FO")) || (invoiceGenerateRes.getSubmitPod().matches("QAHMD|CNNGB|CNSHA|PSA|CNTSN|CNTAO|CNDCB|CNXMN|VNSGN|VNCMT|VNITC") && invoiceGenerateRes.getBookShip().equals("FI/CY") ) ){
			                	   /////to allow direct quotation only for QAHMD ports with ceratin shipment terms
			                } else if((invoiceGenerateRes.getSubmitPol().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) || (invoiceGenerateRes.getSubmitPod().matches("VNSGN|VNITC") && invoiceGenerateRes.getBookShip().equals("CY/HK")) ){
			                	   /////to allow direct quotation only for VNSGN|VNITC ports with ceratin shipment terms
			                } else if( (invoiceGenerateRes.getSubmitPol().matches("MYPKG|MYPKL") || invoiceGenerateRes.getSubmitPod().matches(" MYPKG|MYPKL") ) && invoiceGenerateRes.getBookShip().equals("FI/CY")  ){
		        				/////to allow direct quotation only for MALAYSIAN ports with certain shipment terms
		                    } else if((invoiceGenerateRes.getBlSector().equals("AGI") && invoiceGenerateRes.getBookShip().equals("FI/HK") &&(invoiceGenerateRes.getSubmitPol().equals("QAHMD") || invoiceGenerateRes.getSubmitPod().equals("QAHMD")))){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if((invoiceGenerateRes.getSubmitShortMlo().equals("LNL") &&  (invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("FI/CY")) && ( invoiceGenerateRes.getSubmitPol().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST")  ||  invoiceGenerateRes.getSubmitPod().matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQSJ|ICT|IQBGT|IQIST") ) )){
			                	/////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
			                } else if(invoiceGenerateRes.getSubmitSubSlot().equals("FPL")){
			                	/////to pick direct quotation for FPL subslot/////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("CNTAG|CNSHK|CNHUA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for China to Germany and vice versa/////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM|SOBBO"))||(invoiceGenerateRes.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4|JEA ANCH") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM|SOBBO")) ) && (invoiceGenerateRes.getBookShip().equals("FI/FO") || invoiceGenerateRes.getBookShip().equals("FIFO") || invoiceGenerateRes.getBookShip().equals("FI/CY") || invoiceGenerateRes.getBookShip().equals("FICY") || invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") || invoiceGenerateRes.getBookShip().equals("CY/CY") || invoiceGenerateRes.getBookShip().equals("CYCY"))){
			                	/////to pick direct quotation for AEJEA to GERMANY & Vice Versa /////////////
			                } else if( ( (invoiceGenerateRes.getSubmitPol().matches("KRPUS") && invoiceGenerateRes.getSubmitPod().matches("DEHAM|NLRTM"))||(invoiceGenerateRes.getSubmitPod().matches("KRPUS") && invoiceGenerateRes.getSubmitPol().matches("DEHAM|NLRTM")) ) && (invoiceGenerateRes.getBookShip().equals("CY/TK") ||  invoiceGenerateRes.getBookShip().equals("CYTK") ) ){
			                	/////to pick direct quotation for KRPUS(Korea) to GERMANY & Vice Versa /////////////
			                } else {
			                    if ( (invoiceGenerateRes.getCompany().equals("C0003") || (invoiceGenerateRes.getSubmitPol().matches("PSA"))) && invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod()) ) {
			                    } else {
			                    	invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEALERT");
					        		invoiceGenerateRes.setCheckalt(true);
					        		invgen = false;
			                    }
			                }
			            } else if ( !invoiceGenerateRes.getFlsPot().equals(invoiceGenerateRes.getQuotPot()) ) {
			                if (invoiceGenerateRes.getQuotPot().isEmpty() && (invoiceGenerateRes.getQuotShip().equals("CY/FO") || invoiceGenerateRes.getQuotShip().equals("FI/CY") || invoiceGenerateRes.getQuotShip().equals("HK/CY") || invoiceGenerateRes.getQuotShip().equals("CY/HK") || invoiceGenerateRes.getQuotShip().equals("TK/FO") || invoiceGenerateRes.getQuotShip().equals("CY/TK") || invoiceGenerateRes.getQuotShip().equals("CY/CY") )) {
			                    if (!invoiceGenerateRes.getFlsPod().equals(invoiceGenerateRes.getSubmitPod())) {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
			                        invgen = false;
			                    }
			                } else {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("VALIDQUOTEPOTALERT");
		                        invgen = false;
			                }

			            }
			        }  if(invgen && (!invoiceGenerateRes.getSubmitTranshipment().equals("Yes") ) ){
			        	if ((invoiceGenerateRes.getSubmitQuotationNo().substring(1, 2).equals("T") || invoiceGenerateRes.getSubmitQuotationNo().substring(2, 3).equals("T")) && !invoiceGenerateRes.getSubmitBillingTerms().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getSpecial().equals("VESSEL SKIPPING") && !invoiceGenerateRes.getBookShip().equals("CY/FO") && !invoiceGenerateRes.getBookShip().equals("CYFO") && !invoiceGenerateRes.getSubmitSubSlot().equals("IWS") && !invoiceGenerateRes.getBookShip().equals("FICY") && !invoiceGenerateRes.getBookShip().equals("FI/CY")) {
			                if (!invoiceGenerateRes.getSubmitShortMlo().equals("CMA") ) {
			                	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
		                        invgen = false;
			                } else {
			                    if ((invoiceGenerateRes.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4|AEKLF") ) && invoiceGenerateRes.getSubmitPod().equals("SOBBO") ) {
			                    } else {
			                    	invoiceGenerateRes.setCheckalt(true);
			                        invoiceGenerateRes.setSubmitDisableMode("DIRECTQUOTEALERT");
			                        invgen = false;
			                    }
			                }

			            }
			        }  if(invgen && ( (!invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getBookShip().equals(invoiceGenerateRes.getQuotShip()) ) || ( (invoiceGenerateRes.getBookShip().isEmpty() && !invoiceGenerateRes.getQuotShip().equals("FIFO")) ) ) ){
			        	if (invoiceGenerateRes.getBookShip().equals("CY/FO") || invoiceGenerateRes.getBookShip().equals("CYFO") ) {
		                    if ((invoiceGenerateRes.getSubmitShortMlo().equals("CARA") || invoiceGenerateRes.getSubmitShortMlo().equals("IACC") || invoiceGenerateRes.getSubmitSubSlot().equals("FPL") ) && invoiceGenerateRes.getSpecial().equals("Stack Usage") ) {
		                    } else {
		                    	invoiceGenerateRes.setCheckalt(true);
		                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
		                        invgen = false;
		                    }
		                } else {
		                	invoiceGenerateRes.setCheckalt(true);
	                        invoiceGenerateRes.setSubmitDisableMode("SHIPTERMALERT");
	                        invgen = false;
		                }
			        }  if (invgen && (invoiceGenerateRes.getBboLoading() != null && invoiceGenerateRes.getBboLoading().equals("N") ) ) {
			        	invoiceGenerateRes.setSubmitDisableMode("BBOALERTJ");
		        		invoiceGenerateRes.setCheckalt(true);
		        		invgen = false;
			        } if (!"pass".equals(shangaiTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNSHATHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(ningBoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNNGBTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(cntaoTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("CNTAOTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(mesaieedTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("MESAIEEDTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(vietnamSPITCThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("vietnamSPITCThcCheck");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(portsudanTHCCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("PORTSUDANTHC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_OOGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOOOGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(imco_IGThcCheck) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOIGThC");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					}if (invgen && invoiceGenerateRes.getSubmitShortMlo().equals("HMM") && (invoiceGenerateRes.getSubmitPol().contains("JEA") || invoiceGenerateRes.getSubmitPod().contains("JEA") ) ) {
						Boolean checkHmmWOGrpInv = false;
						if(isIsoBased){
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK_ISO,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}else{
							checkHmmWOGrpInv = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.HMM_WO_INV_ALERT_CHECK,new Object[]{invoiceGenerateRes.getSubmitQuotationNo(),invoiceGenerateRes.getSubmitBlno() },Boolean.class);
						}
						if(checkHmmWOGrpInv!=null && checkHmmWOGrpInv==false){
							invoiceGenerateRes.setSubmitDisableMode("HMMGROUPCHECK");
							invoiceGenerateRes.setCheckalt(true);
							invgen = false;							
						}
					} if (!"pass".equals(flexiWhiteSpirit) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIWHITESPIRIT");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBaseOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBASEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiBitumen) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIBITUMEN");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiFurnaceOil) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIFURNACEOIL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiAlkylBenzene) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIALKYLBENZENE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (!"pass".equals(flexiGeneral) && invgen) {
						invoiceGenerateRes.setSubmitDisableMode("FLEXIGENERAL");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if (invgen && OOGSlotLossVal<=0 && invoiceGenerateRes.getSubmitQuotContainerType().equalsIgnoreCase("OOG") ) {
						invoiceGenerateRes.setSubmitDisableMode("OOGTYPE");
						invoiceGenerateRes.setCheckalt(true);
						invgen = false;
					} if(invgen) {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}
			}
			}
			} 
				 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	// //////////////getting slot name in quotation
	// list///////////////////////////////////

	private String gettingSlotName(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.selectslotAC, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("SLOT_AC").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private String gettingSubSlotName(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.selectSubSlotAC, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("SUBSLOT").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private String gettingSubSlotOFLoading(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.select_SubSlotAC_loading, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("subslot").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}
	
	private List<Map<String, Object>> gettingPortOFLoading(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			rows = jdbcTemplate.queryForList("select pol,pod,fpod from loading_summary where loading_id in(select loading_no from bill_of_lading_hdr where bl_no = ?)", blno);
//			for (Map<String, Object> row : rows) {
//				slotname = row.get("subslot").toString();
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;
	}
	
	
	private String getInvoiceToPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String payer = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_INVOICE_TO_PAYER, blno);

			for (Map<String, Object> row : rows) {
				
				if (row.get("invoice_to") != null) {
				payer = row.get("invoice_to").toString();
				}
				
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return payer;
	}
	
	private String gettingSubSlotPayer(String blno) {

		List<Map<String, Object>> rows = null;
		String slotname = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.selectPayerCode, blno);

			for (Map<String, Object> row : rows) {
				slotname = row.get("PAYER_CODE").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotname;
	}

	// New code added at 24.12.15

	private String getSpecialTerm(String blno) {

		List<Map<String, Object>> rows = null;
		String special = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getSpecialTerm, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return special;
	}
	
	private String getShipment(String blno) {

		List<Map<String, Object>> rows = null;
		String ship = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getShipment, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("SHIPMENT") != null)
					ship = row.get("SHIPMENT").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return ship;
	}
	
	private String getTs(String blno) {

		List<Map<String, Object>> rows = null;
		String flag = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getTs, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("FLAG") != null)
					flag = row.get("FLAG").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	private String checkSingaporeLoadingOnlyOOG(String blno) {

		List<Map<String, Object>> rows = null;
		String flag = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.checkSingaporeLoadingOnlyOOG, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("check") != null)
					flag = row.get("check").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	//

	private InvoiceGenerateResultBean getShowListWithPortChange(InvoiceGenerationValue invoiceGenerateVal, String quotno, String blno, boolean polFlag,boolean isIsoBased) {
		List showList = new ArrayList();
		List<Map<String, Object>> retlist = new ArrayList();
		String exequery = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int first = 0;
		int last = 0;
		boolean flag = true;

		InvoiceGenerateResultBean invoiceGenerateRes = null;
		try {
			String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO; // "SC0002";
			String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC; // "SC0090";
			String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF; // old
			String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO; // old
			String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG; // old
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT; // old

			String company = invoiceGenerateVal.getCompany_code(); // "SC0065";

			String query = "";
			    
			if(polFlag){
				query = query + PcsInvoiceGenerateQuery.getQuotDetailsPortChange;	
			}else{
				query = query + PcsInvoiceGenerateQuery.getQuotDetailsPodChange;	
			}
			
			query = query 
					+ " where a.quotation_no= ? and a.BL_NO=d.BL_NO and C.VOYAGE=? and a.bl_no= ? ";
			
			
			if (!"select".equals(invoiceGenerateVal.getMlo())) {
				query =
					query + " and c.mlo='" + invoiceGenerateVal.getMlo() + "'";

			}

			if (!"select".equals(invoiceGenerateVal.getSlot())) {
				query =
					query
						+ " and c.slot_ac='"
						+ invoiceGenerateVal.getSlot()
						+ "'";
			}

		 
			query =
				query
					+ " and a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no "
					+ "and c.bl_no not in(SELECT BL_NO FROM SINGLEINVOICE_BL_DTL)";
			
			String queryforexecute = query;
//			System.out.println("SHOWLIST ==> "+queryforexecute);
			//String queryforexecute = filteringQuery(invoiceGenerateVal, query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(queryforexecute, quotno, invoiceGenerateVal.getVoyageId(), blno);
			for (Map<String, Object> row : rows) {
				invoiceGenerateRes = new InvoiceGenerateResultBean();

				invoiceGenerateRes = getMloCodeShortName(row.get("bl_no").toString());

				invoiceGenerateRes.setCompany(company);

				ArrayList mloslotcodelist = getMloSlotcodeValue(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitSlot(mloslotcodelist.get(1).toString());

				invoiceGenerateRes.setSubmitMlo(mloslotcodelist.get(0).toString());

				invoiceGenerateRes.setSubmitPayer(row.get("SHIPPER_ID").toString());
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getShortName, row.get("SHIPPER_ID").toString());

				for (Map<String, Object> row1 : rows1) {
					invoiceGenerateRes.setSubmitShortPayer(row1.get("COMPANY_SHORT_NAME").toString());
				}

				invoiceGenerateRes.setSubmitPol(row.get("pol").toString());
				invoiceGenerateRes.setSubmitPod(row.get("pod").toString());

				invoiceGenerateRes.setSubmitBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitHidBlno(row.get("bl_no").toString());

				invoiceGenerateRes.setSubmitQuotationNo(row.get("quotation_no").toString());
				invoiceGenerateRes.setSubmitSailingDate(row.get("to_char(b.SAILING_DT,'dd/mm/yyyy')").toString());

				String Pyr = invoiceGenerateRes.getSubmitPayer();

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getex_ratenew, invoiceGenerateRes.getSubmitPayer(),
						invoiceGenerateRes.getSubmitSailingDate());
				for (Map<String, Object> row2 : rows2) {

					invoiceGenerateRes.setSubmitCurrency(row2.get("currency").toString());

					if (Pyr.equals("P00275")) {
						invoiceGenerateRes.setSubmitex_rate("3.685");
					}else if (Pyr.equals("P00046")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P01753")) {
						invoiceGenerateRes.setSubmitex_rate("3.67");
					}else if (Pyr.equals("P00290")) {
						invoiceGenerateRes.setSubmitex_rate("3.68");
					}else if(Pyr.matches("P04085|P00694")){
						invoiceGenerateRes.setSubmitex_rate("3.674");
					}else {

						invoiceGenerateRes.setSubmitex_rate(row2.get("round").toString());

					}

				}

				int	vesselskpcount=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_VESSEL_SKIPPING,new Object[]{row.get("bl_no")},Integer.class);
				if (row.get("FLAG").toString().equals("1") && vesselskpcount==0) {
					invoiceGenerateRes.setSubmitTranshipment("Yes");
				} else {
					invoiceGenerateRes.setSubmitTranshipment("No");
				}

				invoiceGenerateRes.setSubmitQuotRemarks(StringUtils.trimToEmpty((String) row.get("quote_remarks")));
				invoiceGenerateRes.setSubmitFLSRemarks(StringUtils.trimToEmpty((String) row.get("remarks")));

				invoiceGenerateRes.setImco_flag(StringUtils.trimToEmpty((String) row.get("IMCO_FLAG")));
				invoiceGenerateRes.setFlexi_flag(StringUtils.trimToEmpty((String) row.get("FLEXI_FLAG")));

				if (row.get("SPECIAL") != null) {
					invoiceGenerateRes.setSpecial((String) row.get("SPECIAL"));
				} else {
					invoiceGenerateRes.setSpecial("");
				}

				if (row.get("QUOTATION_TYPE") != null) {
					invoiceGenerateRes.setQuotType((String) row.get("QUOTATION_TYPE"));
				} else {
					invoiceGenerateRes.setQuotType("");
				}

				invoiceGenerateRes.setSubmitSubSlot((String) row.get("SUB_SLOT"));

				showList.add(invoiceGenerateRes);
				// ///////////////////////////To be
				// checked////////////////////////////////////////////////

				String msg = CheckOFQtyandRateNew(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(),"",false,isIsoBased);

				/* Code added at 10.11.15 */
				String referCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RF,"",false,isIsoBased);

				String referImcoCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_RFIMCO,"",false,isIsoBased);

				String oogCheck = CheckQtyRateRefer(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OOG,"",false,isIsoBased);

				
				String ricecargoCheck = CheckRaceCargo(invoiceGenerateRes.getSubmitQuotationNo(), invoiceGenerateRes.getSubmitBlno(),
						invoiceGenerateRes.getSubmitPol(), invoiceGenerateRes.getSubmitPod(), SURCHARGE_CODE_OVERWEIGHT,"",false);

				String slotssfCheck = checkSlotssfAvail(invoiceGenerateRes.getSubmitBlno());
				String slotCheck="";
				if (slotssfCheck.equals("BA1000")) {
					// String slotCheck =
					// checkSlotAvail(invoiceGenerateRes.getSubmitBlno());
					LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(invoiceGenerateRes.getSubmitBlno());
					String remarks=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.SELECT_REMARKS_LOADING,new Object[]{loadingSummaryContainerBean.getLoadingId()},String.class);
					if(remarks != null && remarks.toLowerCase().contains("bundle")){
						 int count=jdbcTemplate.queryForInt(FinalLoadingSummaryQueryUtil.checkBillNoExist,invoiceGenerateRes.getSubmitBlno());
							if(count >0){
							slotCheck="GREEN";
							}else{
								slotCheck="RED";
							}
						
					}else{
					 slotCheck = getSlotStatusView(loadingSummaryContainerBean);
					}
					
					String imcoCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);

					String imcoThcCheck = "NoNeed";
					if (invoiceGenerateRes.getSubmitPol().matches("DOH|UMQ|ICT|IQS")
							|| invoiceGenerateRes.getSubmitPod().matches("DOH|UMQ|ICT|IQS")) {
						imcoThcCheck = checkIMCORateNew(invoiceGenerateRes,isIsoBased);
					}

					// Code added 10.11.15 for REFER check
					if (!"pass".equals(msg)) {
						invoiceGenerateRes.setSubmitDisableMode("Yes");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(referCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFER");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(referImcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("REFERIMCO");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"pass".equals(oogCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("OOG");
						invoiceGenerateRes.setCheckalt(true);
					}else if (!"pass".equals(ricecargoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("RICECARGO");
						invoiceGenerateRes.setCheckalt(true);
					}
					 else if (!"GREEN".equals(slotCheck)) {
						invoiceGenerateRes.setSubmitDisableMode(slotCheck);
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"NoNeed".equals(imcoCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("IMCO");
						invoiceGenerateRes.setCheckalt(true);
					} else if (!"NoNeed".equals(imcoThcCheck)) {
						invoiceGenerateRes.setSubmitDisableMode("IMCOTHC");
						invoiceGenerateRes.setCheckalt(true);
					} else {
						invoiceGenerateRes.setSubmitDisableMode("No");
						invoiceGenerateRes.setCheckalt(false);
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceGenerateRes;
	}
	
	
	private String filteringQuery(InvoiceGenerationValue invoiceGenerateVal, String query, String subSlot, String invoiceToPayer,String quotPayer) {
		int whereappand = 0;
		try {

			if (invoiceGenerateVal.getSlot() != null && !invoiceGenerateVal.getSlot().isEmpty()) {
				query = query + " and c.slot_ac='" + invoiceGenerateVal.getSlot() + "'";
			}

			if (invoiceGenerateVal.getPol() != null && !invoiceGenerateVal.getPol().isEmpty()) {
				query = query + " and c.pol||'-'||trim(b.PORT_SEQUENCE)='" + invoiceGenerateVal.getPol().trim() + "'";
			}

			if (invoiceGenerateVal.getPod() != null && !invoiceGenerateVal.getPod().isEmpty()) {
				query = query + " and c.pod='" + invoiceGenerateVal.getPod().substring(0, invoiceGenerateVal.getPod().indexOf("-")) + "'";
			}
			
			if ("C01027".equals(subSlot) 
					|| "C00913".equals(subSlot) 
					|| "C00925".equals(subSlot) 
					|| "C00186".equals(subSlot) 
					|| "C00306".equals(subSlot) 
					|| "C00286".equals(subSlot) 
					|| "C00312".equals(subSlot) 
					|| "C00952".equals(subSlot)
					|| "C01225".equals(subSlot)
					|| "C01349".equals(subSlot)
					|| "C02182".equals(subSlot)
					|| "C01565".equals(subSlot)
					|| "C02376".equals(subSlot)) {
				
				String payer = gettingSubSlotPayer(subSlot);
				
				int count=0;
				String tempPayer ="";
				 List<Map<String, Object>> drows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_Payer_COUNT, new Object[] {subSlot});
					for (Map drow : drows) {
						count = Integer.parseInt(String.valueOf(drow.get("count")));
					}
					
					if( count > 0){
						 List<Map<String, Object>> drow = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_subslot_payer, new Object[] {subSlot});
						 for (Map row : drow) {
							 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("payer"))))){
								 if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(tempPayer))){
									 tempPayer =String.valueOf(row.get("payer"));
								 }else{
									 tempPayer +="','"+String.valueOf(row.get("payer"));
								 }
								// tempPayer =  String.valueOf(row.get("payer")).replaceAll(",", "','") ;
							 }
							
							} 
						 if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(payer))){
							 payer= payer+"','"+tempPayer;
						 }else{
							 payer= tempPayer;
						 }
					}
				
				
				if ("C00286".equals(subSlot)){
					payer ="P02849";
				}else if ("C00186".equals(subSlot)){
					payer ="P02849";
				}else if ("C01027".equals(subSlot)){
					payer ="P02549";
				}
				else if ("C01349".equals(subSlot)){
				     payer ="P03680";
			    }
				
				if(payer == null){
					payer = "-";	
				}
				query = query + " and a.SHIPPER_ID in ('" +payer+ "')";
				
			}else if(!"".equals(invoiceToPayer) && invoiceToPayer != null){
			
				query = query + " and a.SHIPPER_ID='" +invoiceToPayer+ "'";
				
			}else{
				if(!quotPayer.equals("P00165")){
					query = query + " and a.SHIPPER_ID='" +quotPayer+ "'";
				}else{
					query = query + " and a.SHIPPER_ID !='P00165'";	
				}
				
			}

			query = query + " and a.BL_NO=c.BL_NO and d.LOADING_NO=b.LOADING_ID and f.quotation_no=a.quotation_no  ";
//			System.out.println("Test ==> "+ query);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return query;
	}

	// ///////////////////////get Mlo code and short name when it is not
	// explicitly given//////////////////////////////

	private InvoiceGenerateResultBean getMloCodeShortName(String blno) {
		List<Map<String, Object>> rows;
		String mloname = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		InvoiceGenerateResultBean invoiceRes = new InvoiceGenerateResultBean();
		try {

			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getmloname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setMlo(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortMlo(row.get("COMPANY_SHORT_NAME").toString());

			}
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getslotname, blno);

			for (Map<String, Object> row : rows) {
				invoiceRes.setSetSlot(row.get("COMPANY_CODE").toString());
				invoiceRes.setSubmitShortSlot(row.get("COMPANY_SHORT_NAME").toString());
			}

		} catch (Exception e) {
		}
		return invoiceRes;
	}

	private ArrayList getMloSlotcodeValue(String blno) {
		ArrayList mlocodeslotlist = new ArrayList();
		List<Map<String, Object>> rows;
		List<Map<String, Object>> rows1;
		String mloname = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		InvoiceGenerateResultBean invoiceRes = new InvoiceGenerateResultBean();

		try {
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getmloname, blno);

			for (Map<String, Object> row : rows) {
				mlocodeslotlist.add(StringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));
			}
			rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getslotname, blno);

			for (Map<String, Object> row : rows1) {

				mlocodeslotlist.add(StringUtils.trimToEmpty((String) row.get("COMPANY_CODE")));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mlocodeslotlist;
	}

	@Override
	public synchronized ArrayList showListOfInvoices(InvoiceGenerationList generateList, String userId, String submitVoyageId,
			String submitVesselName, String company, List list,String mode) throws CustomException {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList listofInvoice = new ArrayList();

		try {
//			String avlblFlag = fetchingBlAvalStatusFlag(generateList.getSubmitBlno());
			String isMloSame = mloCompareBLwithQuots(generateList.getSubmitBlno(), generateList.getQuotationNo());
//			if ("No".equals(avlblFlag)) {
				// if ("YES".equals(isMloSame)) {	
				
				
				//  13-04-2017 -- anandh	
//				System.out.println("Inv gen dao-"+generateList.getSubmitBlno()+"-"+generateList.getSubmitPod() + "-" +generateList.getSubmitPol()+"-" +generateList.getQuotationNo());
				String sector = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getBlSector,new Object[]{generateList.getSubmitBlno()},String.class);
				generateList.setSectorCode(sector);
				
				String polrestrict = "";
				String podrestrict = "";
				String fpodrestrict = "";
				
				List<Map<String, Object>> polpod;
				polpod = jdbcTemplate.queryForList("SELECT POL,POD,FPOD FROM BILL_OF_LADING_HDR WHERE BL_NO = ?",generateList.getSubmitBlno().toString().toUpperCase());
				
				for (Map<String, Object> row1 : polpod) {
					polrestrict = (String) row1.get("POL");
					podrestrict = (String) row1.get("POD");
					fpodrestrict = (String) row1.get("FPOD");
				}
				//generateList.getSubmitPod()
				if((CommonUtil.returnEmptyForNull(polrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
					CommonUtil.returnEmptyForNull(podrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY") &&
					CommonUtil.returnEmptyForNull(fpodrestrict).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA|INIXY"))
					&& !(generateList.getSectorCode().equalsIgnoreCase("IWCS"))){
					generateList.setSubmitPayer("P00026");//PSIM0001 - P00026	SIMA MARINE generateList.getSectorCode().equalsIgnoreCase("COASTAL")
				}
				
				
				InvoiceGenerationList listinvoice = showListOfInvoice(generateList, userId, submitVoyageId, submitVesselName, company,mode);

				listofInvoice.add(listinvoice);
				// }
//			}

			// listofInvoice = findingContainerDiff(listofInvoice);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return listofInvoice;
	}
	
	public String[] getStringSplit1(String text) {
		String[] str = text.split("-");
		return str;
	}


	private ArrayList findingContainerDiff(ArrayList listofInvoice) {

		try {
			Iterator ite = listofInvoice.iterator();
			while (ite.hasNext()) {
				InvoiceGenerationValue listinvoice = (InvoiceGenerationValue) ite.next();
				// listinvoice.setContDiffFlag(invoiceDAO.fetchingContainerDiffFlag(listinvoice.getInvoiceNumber()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listofInvoice;
	}

	// ////////fetching status balance/////////////////
	public String fetchingBlAvalStatusFlag(String blno) {

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String blavlflag = "No";
		try {
			List rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.fetchingBlAvalStatusFlag, blno);
			if (rows.size() > 0) {
				blavlflag = "Yes";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return blavlflag;
	}

	// /////////MLO CompareBL with Quots//////////////////////////////
	public String mloCompareBLwithQuots(String submitBlno, String submitQuotationNo) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String isMloSame = "No";
		try {
			List rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getmloCompareBLwithQuots, submitBlno, submitQuotationNo);
			if (rows.size() > 0) {
				isMloSame = "YES";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isMloSame;
	}

	public InvoiceGenerationList showListOfInvoice(InvoiceGenerationList invoiceval, String userId, String voyageid, String vesselname,
			String company,String mode) throws Exception {

//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		String userName = userDetails.getUsername();
		try {
			String sector = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getBlSector,new Object[]{invoiceval.getSubmitBlno()},String.class);

			InvoiceGenerateResultBean invoiceGenerateResultBean = null;
			String comapnyCode_mlo_master = getcompanyCode(invoiceval.getSubmitPayer());
			int invoicedBlCount=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.CHECK_INVOICED_COUNT,new Object[]{invoiceval.getSubmitBlno(),invoiceval.getSubmitBlno(),voyageid },Integer.class);
			if(invoicedBlCount==1){
				
			//			String paymentCenterCntry = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_code = ? ", new Object[] {invoiceval.getSubmitPayer()}, String.class);
//			if(mode.equals("M") || ( mode.equals("A") && !paymentCenterCntry.equalsIgnoreCase("C0007"))){
				/////for automation except srilanka payment center country
	
			/*
			 * if (invoiceval.getCompanyCode().equalsIgnoreCase("C0001") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0002") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0003 ") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0004") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0005 ") ||
			 * invoiceval.getCompanyCode().equalsIgnoreCase("C0006")) { //
			 * invoiceGenerateResultBean.setCode(invoiceval.getCompanyCode()); }
			 * else { //
			 * invoiceGenerateResultBean.setCode(comapnyCode_mlo_master); }
			 */
			
			
			/*Code added on 12.1.16*/
					
			if(invoiceval.getQuotPol() != null && !invoiceval.getQuotPol().equals("")){
			if(!invoiceval.getQuotPol().equals(invoiceval.getSubmitPol())){
				invoiceval.setSubmitPol(invoiceval.getQuotPol());
			}
			}
						
			if(invoiceval.getQuotPod() != null && !invoiceval.getQuotPod().equals("")){
			if(!invoiceval.getQuotPod().equals(invoiceval.getSubmitPod())){
				invoiceval.setSubmitPod(invoiceval.getQuotPod());
			}
			}			
			invoiceval.setSubmitVessel(vesselname);	
			/*End*/
			
			
			if ("No".equals(invoiceval.getsubmitDisableMode())) {
				String total = getAmount(invoiceval, userId, company, true,mode);
				String JelPorts="'AEJE1','AEJE2','AEJE3','AEJE4'";
				String khalifaPort="'AEKLF'";
				String altrPol="";
//				if (total != null && Double.parseDouble(total) > 0) {
//					insertInvoice1(invoiceval, voyageid, vesselname,maxSlNo(invoiceval.getInvoiceNumber()));
//				}
				
				
				
				/* CODE ADDED FOR HAPAG INVOICE ON 21.9.16 */
				
//				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C00234") &&
//						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEJE4")) {
//
//					String woNo = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getWoNo, new Object[] { invoiceval.getSubmitBlno() }, String.class);
//
//					if (woNo == null) {
//						woNo = "";
//					}
//
//					if (!woNo.equals("")) {
//
//						String pol = invoiceval.getSubmitPol();
//						String pod = invoiceval.getSubmitPod();
//
//						List<Map<String, Object>> altrRows = jdbcTemplate
//								.queryForList(PcsInvoiceGenerateQuery.ALTR_BL_NUMBER_WO(voyageid, invoiceval.getSubmitBlno(), invoiceval.getSubmitMlo(), woNo));
//						for (Map row : altrRows) {
//							if (row.get("bl_no") != null) {
//								invoiceval.setReverseBlno(row.get("bl_no").toString().trim());
//
//								List<Map<String, Object>> result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
//								String quotno = "";
//								boolean isQuotMatch = false;
//
//								for (Map<String, Object> row1 : result) {
//									quotno = (String) row1.get("QUOTATION_NO");
//									if (quotno.equals(invoiceval.getQuotationNo())) {
//										isQuotMatch = true;
//									}
//								}
//
//								if (isQuotMatch) {
//
//									invoiceval.setReversePol(row.get("pol").toString());
//									invoiceval.setReversePod(row.get("pod").toString());
//									String altrTotal = getAmountBBO(invoiceval, userId, company, true);
//									total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
//									if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
//										updateInvoiceForHAP(invoiceval, userId);
//									}
//
//								}
//
//							}
//						}
//
//					}
//				}
				
				//////FOr HMM MLO based on wo group invoicing if POL/POD has JAL ports ////
				
//				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C00207") &&
//						(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).contains("JEA") || 
//								CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).contains("JEA")) ) {
//
//					String woNo = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getWoNo, new Object[] { invoiceval.getSubmitBlno() }, String.class);
//
//					if (woNo == null) {
//						woNo = "";
//					}
//
//					if (!woNo.equals("")) {
//						String pol = invoiceval.getSubmitPol();
//						String pod = invoiceval.getSubmitPod();
//
//						List<Map<String, Object>> altrRows = jdbcTemplate
//								.queryForList(PcsInvoiceGenerateQuery.ALTR_BL_NUMBER_WO_HMM(voyageid, invoiceval.getSubmitBlno(), woNo));
//						
//						for (Map row : altrRows) {
//							if (row.get("bl_no") != null) {
//								invoiceval.setReverseBlno(row.get("bl_no").toString().trim());
//								boolean isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
//								/////to check either POL or POd based ISO
//								if(isIsoBased==false){
//									isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,row.get("pol").toString(),row.get("fpod").toString()},Boolean.class);
//								}
//								
////								if(sector.matches("BMS|JJS|UAE-UMQ") && (row.get("pol").toString().contains("JEA") || row.get("fpod").toString().contains("JEA") ) ){
////									isIsoBased = true;
////								}
////								if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (row.get("pol").toString().matches("JCT|CICT|SAGT") || row.get("fpod").toString().matches("JCT|CICT|SAGT") ) ){
////									isIsoBased = true;
////								}
////								if(sector.matches("GALEX|CISC|CSC") && (row.get("pol").toString().matches("MYPKL|MYPKG") || row.get("fpod").toString().matches("MYPKL|MYPKG") ) ){
////									isIsoBased = true;
////								}
//								int quoteCount=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);
//								if(quoteCount==0 && isIsoBased ){
//									quoteCount=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.CHECK_QUOTE_FOR_PORT_PAIR_ISO,new Object[]{invoiceval.getQuotationNo(),row.get("pol").toString().trim(),row.get("fpod").toString().trim()},Integer.class);				
//								}
//								if(quoteCount>0){
//									invoiceval.setReversePol(row.get("pol").toString());
//									invoiceval.setReversePod(row.get("fpod").toString());
//									String altrTotal = getAmountBBO(invoiceval, userId, company, true);
//									total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
//									if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
//										updateInvoiceForCOMMON(invoiceval, userId,"HMM COMMON WO NO Group Invoice");
//									}
//								}else{/*
//									List<Map<String, Object>> result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
//									for (Map<String, Object> row1 : result) {
//										invoiceval.setQuotationNo((String) row1.get("QUOTATION_NO"));
//										break;
//									}
//									invoiceval.setReversePol(row.get("pol").toString());
//									invoiceval.setReversePod(row.get("pod").toString());
//									String altrTotal = getAmountBBO(invoiceval, userId, company, true);
//									total = "" + (Double.parseDouble(altrTotal) + Double.parseDouble(total));
//									if (!altrTotal.isEmpty() && Double.parseDouble(altrTotal) > 0) {
//										updateInvoiceForCOMMON(invoiceval, userId,"HMM COMMON WO NO Group Invoice");
//									}
//									jdbcTemplate.update("insert into invoice_of_bl_quote_map (invoice_no,bl_no,quotation_no) values(?,?,?)", invoiceval.getInvoiceNumber(), invoiceval.getReverseBlno(), invoiceval.getQuotationNo() );
//								*/}
//							}
//						}
//					}
//				}
				
				
				/* END */
				
				
				////start of GOA - CMB PORTS WITH BTL & BOX SUBSLOT IWCS service MULTI INVOICE//////
				////start of INCOK - CMB PORTS WITH BTL & BOX SUBSLOT IWCS service MULTI INVOICE//////
			////start of CMB - INCOK PORTS WITH BTL & BOX SUBSLOT CCG service MULTI INVOICE//////

//				if( ( ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL") || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
//						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INMRM|INGOA|SAGT|JCT|CICT") && 
//						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INMRM|INGOA|SAGT|JCT|CICT") && sector.equalsIgnoreCase("IWCS") ) || 
//						((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
//								CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK") && 
//								CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("IWCS") ) ||
//								((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
//										CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK") && 
//										CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("CCG SERVICE") ) ||
//										((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) &&
//												CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK") &&
//												sector.equalsIgnoreCase("CCG SERVICE")) || 
//										((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX")) &&
//												CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INCOK") && 
//												CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT") && sector.equalsIgnoreCase("WIS") ) || 
//												((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX")) && 
//														(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")&&(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK"))) && 
//														sector.equalsIgnoreCase("WIS")) || 
//												((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))) && 
//														(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")&&(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INCOK"))) && 
//														sector.equalsIgnoreCase("IWCS")) ||
//														((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL")||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BOX"))||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("TWF"))||(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("XPF"))) &&
//																( (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) || 
//																		(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")) ) &&
//																		sector.equalsIgnoreCase("CCG SERVICE")) ||
//																			(((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("BTL") )) &&
//																					( (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INIXE") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) || 
//																							(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INIXE") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT")) ) &&
//																							sector.matches("IWCS|CCG SERVICE")) ||
//																								((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("XPF"))
//																										&& ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEJE4") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod())
//																												.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST"))) && (  sector.equalsIgnoreCase("BMS") || sector.equalsIgnoreCase("JJS"))) || 
//																												((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("XPF")) && ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol())
//																														.matches("INVTZ") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INVTZ")))) || 
//																															(( CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("XPF")) &&
//																																	( (CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
//																																			(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INKRI") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEJE4")) ) &&
//																																			sector.matches("CCG SERVICE|PIX2")) ) || (CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equalsIgnoreCase("FPL")) ){
//					
//					String pol=invoiceval.getSubmitPol();
//					String pod=invoiceval.getSubmitPod();
//					String polQuery="";
//					String podQuery="";
//					String[] revBl = invoiceval.getReverseBlno().split(",");
//					for (String row : revBl) {
//						if(row != null){
//						invoiceval.setReverseBlno(row.toString().trim());
//						
//						List<Map<String, Object>> result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
//						String quotno = "";
//						boolean isQuotMatch = true;
//						
//						for (Map<String, Object> row1 : result) {
//						quotno = (String) row1.get("QUOTATION_NO");
//						if(quotno.equals(invoiceval.getQuotationNo())){
//							isQuotMatch = true;	
//						}
//						}
//						
//						if(isQuotMatch){
//						
//						invoiceval.setReversePol(invoiceval.getSubmitPol());
//						invoiceval.setReversePod(invoiceval.getSubmitPod());
//						String altrTotal = getAmountBBO(invoiceval, userId, company, true);	
//						total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
//						if(!altrTotal.isEmpty() && Double.parseDouble(altrTotal)>0){
//							updateInvoiceForBTL(invoiceval,userId);
//						}
//												
//						}
//						
//						}
//					}
//					
//					
//									
//				}
				////END OF GOA - CMB PORTS WITH BTL & BOX SUBSLOT MULTI INVOICE /////////////////
				
			////start of XPF SUBSLOT UAE-UMQ MULTI INVOICE//////

//							if( ((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("XPF")) && sector.equalsIgnoreCase("UAE-UMQ") &&
//									(( CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("AEJE1|AEJE2|AEJE3")) ||
//									( CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS")))) || 
//									((CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("XPF")) &&
//											(( CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("INVTZ") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("SAGT|JCT|CICT")) ||
//													( CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("SAGT|JCT|CICT") && CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INVTZ"))))
//									 ){
//								
//								String pol=invoiceval.getSubmitPol();
//								String pod=invoiceval.getSubmitPod();
//								String[] revBl = invoiceval.getReverseBlno().split(",");
//								for (String row : revBl) {
//									if(row != null){
//									invoiceval.setReverseBlno(row.toString().trim());
//									
//									List<Map<String, Object>> result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
//									String quotno = "";
//									boolean isQuotMatch = true;
//									
//									for (Map<String, Object> row1 : result) {
//									quotno = (String) row1.get("QUOTATION_NO");
//									if(quotno.equals(invoiceval.getQuotationNo())){
//										isQuotMatch = true;	
//									}
//									}
//									
//									if(isQuotMatch){
//									
//									invoiceval.setReversePol(invoiceval.getSubmitPol());
//									invoiceval.setReversePod(invoiceval.getSubmitPod());
//									String altrTotal = getAmountBBO(invoiceval, userId, company, true);	
//									total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
//									if(!altrTotal.isEmpty() && Double.parseDouble(altrTotal)>0){
//										updateInvoiceForBTL(invoiceval,userId);
//									}
//															
//									}
//									
//									}
//								}
//								
//								
//												
//							}
							////END OF UAE-UMQ with XPF SUBSLOT MULTI INVOICE /////////////////
							
							////start of FPL SUBSLOT MULTI INVOICE//////

//							if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitSubSlot()).equals("FPL")   ){
//								
//								String pol=invoiceval.getSubmitPol();
//								String pod=invoiceval.getSubmitPod();
//								String[] revBl = invoiceval.getReverseBlno().split(",");
//								for (String row : revBl) {
//									if(row != null){
//									invoiceval.setReverseBlno(row.toString().trim());
//									
//									List<Map<String, Object>> result = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quotlistquery1, invoiceval.getReverseBlno());
//									String quotno = "";
//									boolean isQuotMatch = true;
//									
//									for (Map<String, Object> row1 : result) {
//									quotno = (String) row1.get("QUOTATION_NO");
//									if(quotno.equals(invoiceval.getQuotationNo())){
//										isQuotMatch = true;	
//									}
//									}
//									
//									if(isQuotMatch){
//									
//									invoiceval.setReversePol(invoiceval.getSubmitPol());
//									invoiceval.setReversePod(invoiceval.getSubmitPod());
//									String altrTotal = getAmountBBO(invoiceval, userId, company, true);	
//									total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
//									if(!altrTotal.isEmpty() && Double.parseDouble(altrTotal)>0){
//										updateInvoiceForBTL(invoiceval,userId);
//									}
//															
//									}
//									
//									}
//								}
//								
//								
//												
//							}
							////END OF FPL SUBSLOT MULTI INVOICE /////////////////
							
//				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitMlo()).equals("C00167") &&
//						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("AEJE1|AEJE2|AEJE3|AEKLF") && 
//						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).equals("SOBBO")
//						){
//					String pol=invoiceval.getSubmitPol();
//					String pod=invoiceval.getSubmitPod();
//					
//					/*JEBEL ALI OR KHALIFA LOADING*/
//					
//					/*if(pol.matches("AEJE1|AEJE2|AEJE3")){
//						altrPol=khalifaPort;
//					}else if(pol.equalsIgnoreCase("AEKLF")){
//						altrPol=JelPorts;
//					}*/
//					List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.ALTR_BL_NUMBER(voyageid,pol));
//					for (Map row : altrRows) {
//						if(row.get("bl_no") != null){
//						invoiceval.setReverseBlno(row.get("bl_no").toString().trim());	
//						invoiceval.setReversePol(row.get("pol").toString());
//						invoiceval.setReversePod(row.get("pod").toString());
//						String altrTotal = getAmountBBO(invoiceval, userId, company, true);	
//						total	=""+(Double.parseDouble(altrTotal)+Double.parseDouble(total));
//						if(!altrTotal.isEmpty() && Double.parseDouble(altrTotal)>0){
//							updateInvoiceForBBO(invoiceval,userId);
//						}
//						}
//					}
//					/*REVERSE LOADING */
//					List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.REVERSE_BL_NUMBER,
//							new Object[] { voyageid });
//					for (Map row : rows) {
//						if(row.get("bl_no") != null){
//						invoiceval.setReverseBlno(row.get("bl_no").toString().trim());	
//						invoiceval.setReversePol(row.get("pol").toString());
//						invoiceval.setReversePod(row.get("pod").toString());
//						String total1 = getAmountBBO(invoiceval, userId, company, true);	
//						total	=""+(Double.parseDouble(total1)+Double.parseDouble(total));
//						if(!total1.isEmpty() && Double.parseDouble(total1)>0){
//							updateInvoiceForBBO(invoiceval,userId);
//						}
//						}
//					}
//					
//				}
				invoiceval.setInvoiceAmount(total);
				invoiceval.setCompanyCode(company);

			}

//			if (Double.parseDouble(invoiceval.getInvoiceAmount()) > 0) {
//				System.out.println("final insert invoice");
////				if(invoiceval.getSubmitMlo().equals("HMM")){
////					insertPendingPCSInvoiceList(invoiceval,userId);
////				}
//				insertInvoice2(invoiceval);
//
//				insertInvoice3(invoiceval);
//
//				insertInvoice4(invoiceval);
//				
////				slotMessageUpdate(voyageid,invoiceval.getSubmitBlno(),invoiceval.getInvoiceNumber());
//				
//				stackUsageAndTransDischarg(invoiceval.getSubmitBlno());				
//				 
//				//transPortCost(voyageid);
////				System.out.println("invoiceval.getQuotationNo()"+invoiceval.getQuotationNo());
//				
//				if(invoiceval.getQuotationNo().startsWith("QT")){
//					revenuedata(invoiceval.getInvoiceNumber());
//				}
//				
//				if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPol()).matches("MYPKG|MYPEN|MYBKI|MYBTU|MYPKL") && 
//						CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("MYPKG|MYPEN|MYBKI|MYBTU|MYPKL")){
//				insertGSTForInvoice(invoiceval,voyageid);
//				}
//				
//				/*if(CommonUtil.returnEmptyForNull(invoiceval.getSubmitPod()).matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA")){
//				insertServiceTax(invoiceval,voyageid);
//				}*/
//
//				invoiceval.setCreatedBy(userId);
//			}
		}
//			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return invoiceval;
	}
	private int maxSlNo(String invoiceNo){
		int slNo=1;
		try{
			try{
			slNo=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.MAX_SL_NO,new Object[]{invoiceNo},Integer.class);
			slNo++;
			}catch(NullPointerException em){}
		}catch(Exception e){
			e.printStackTrace();
		}
		return slNo;
	}

	private String getcompanyCode(String payerCode) throws SQLException {
		String locationCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getcompanyCode, payerCode);
			for (Map<String, Object> row : rows) {

				locationCode = row.get("PAYMENT_CENTER_COUNTRY").toString();
			}

		} catch (Exception e) {

		}
		return locationCode;
	}
	
	private String getAmount(InvoiceGenerationList listinvoice, String userId, String company, boolean chktax,String mode) throws SQLException {

		String special = getSpecialTerm(listinvoice.getSubmitBlno());
		String billingTerms = getBillingTerms(listinvoice.getSubmitBlno());
		String sector = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getBlSector,new Object[]{listinvoice.getSubmitBlno()},String.class);
		boolean isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV,new Object[]{sector,listinvoice.getSubmitPol(),listinvoice.getSubmitPod()},Boolean.class);
		/////to check either POL or POd based ISO
		if(isIsoBased==false){
			isIsoBased = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[]{sector,listinvoice.getSubmitPol(),listinvoice.getSubmitPod()},Boolean.class);
		}
		
//		if(sector.matches("BMS|JJS|UAE-UMQ") && (listinvoice.getSubmitPol().contains("JEA") || listinvoice.getSubmitPod().contains("JEA") ) ){
//			isIsoBased = true;
//		}
//		if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (listinvoice.getSubmitPol().matches("JCT|CICT|SAGT") || listinvoice.getSubmitPod().matches("JCT|CICT|SAGT") ) ){
//			isIsoBased = true;
//		}
//		if(sector.matches("GALEX|CISC|CSC") && (listinvoice.getSubmitPol().matches("MYPKL|MYPKG") || listinvoice.getSubmitPod().matches("MYPKL|MYPKG") ) ){
//			isIsoBased = true;
//		}
		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),isIsoBased);
		
		listinvoice.setSectorCode(sector);
		
		String sectorCompany = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.getBlSectorCompany,new Object[]{listinvoice.getSubmitBlno()},String.class);
		
		boolean isSectorQuot = false;
		
		
		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getQuotSector, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),sector);
		if( (rows5==null || rows5.size()==0 ) && isIsoBased){
			rows5 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getQuotSector_Iso, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod(),sector);
		}
		for (Map<String, Object> row3 : rows5) {
		
			if(row3.get("sector") != null){
			isSectorQuot = true;
			}
								
		}
		
		List<Map<String, Object>> brkBulkQty = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerTEUS, listinvoice.getSubmitBlno());
		Integer totBrkBULKCntQty =0;
		for (Map<String, Object> row : brkBulkQty) {
			totBrkBULKCntQty = Integer.parseInt(row.get("no_of_teus").toString());
		}
		
		List<Map<String, Object>> checkTHCPayer = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_thc_payer, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod());
		if( (checkTHCPayer==null || checkTHCPayer.size()==0 ) && isIsoBased){
			checkTHCPayer = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_thc_payer_Iso, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod());
		}
		String  IPA_payer ="";
		String  IPA_payer_curr ="";
		Double  IPA_payer_ex_rate =1.0;
		String  thc_UQR_payer ="";
		String  thc_UQR_payer_curr ="";
		Double  thc_UQR_payer_ex_rate =1.0;
		String  thc_QAHMD_payer ="";
		String  thc_QAHMD_payer_curr ="";
		Double  thc_QAHMD_payer_ex_rate =1.0;
		String  mt_monitor_payer="";
		String  mt_monitor_payer_curr ="";
		Double  mt_monitor_payer_ex_rate =1.0;
		String phcGIpayer = "";
		String  phcGIpayer_curr ="";
		Double  phcGIpayer_ex_rate =1.0;
		for (Map<String, Object> row : checkTHCPayer) {
			mt_monitor_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("mt_monitor_payer")));
			thc_UQR_payer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_uqr_payer")));
			thc_QAHMD_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_qahmd_payer")));
			phcGIpayer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("phc_payer")));
			IPA_payer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("ipa_payer")));
		}

		String sailing_date = "",voyage="",chkloading = "",loadmlo="",loadpol="",loadpod="",loadfpod="";
		int unit20=0,unit40=0;
		boolean chdate = false;
		List<Map<String, Object>> rowsda = jdbcTemplate.queryForList("select voyage_id as voyage ,to_Char(sailing_dt,'DD-MM-YYYY') as sailingDt, loading_id as loadingId,mlo,m20 unit20,m40+45 unit40,pol,pod,fpod from loading_summary where loading_id in  (select loading_no from bill_of_lading_hdr where bl_no = ?)", listinvoice.getSubmitBlno());
		for (Map<String, Object> row : rowsda) {
			sailing_date = String.valueOf(row.get("sailingDt"));
			voyage = String.valueOf(row.get("voyage"));
			chkloading = String.valueOf(row.get("loadingId"));
			loadmlo = String.valueOf(row.get("mlo"));
			unit20= Integer.parseInt(String.valueOf(row.get("unit20")));
			unit20= Integer.parseInt(String.valueOf(row.get("unit40")));
			loadpol = String.valueOf(row.get("pol"));
			loadpod = String.valueOf(row.get("pod"));
			loadfpod = String.valueOf(row.get("fpod"));
		}
		ArrayList surchargeList = null;
		ArrayList surchargeTHCList = surchargeTHCList();
				
		if(!phcPayer.equals("")){
			surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),sector,isSectorQuot,isIsoBased);
		}else{
			surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),sector,isSectorQuot,isIsoBased);	
		}
		
		
		ArrayList containerList = new ArrayList();

		ArrayList container_List = containerList();
		ArrayList containerIdList = (ArrayList) container_List.get(0);
		ArrayList containerNameList = (ArrayList) container_List.get(1);
		HashMap<String, String> containermap = (HashMap<String, String>) container_List.get(2);

		String OOGSlotClassValue = getOOGSlotValue(listinvoice.getSubmitBlno());

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;
		
		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
		//umq thc
		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;
		
		String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
		String SURCHARGE_CODE_THC=  AccountsConstants.SURCHARGE_CODE_THC;
		String SURCHARGE_CODE_OVERWEIGHT=  AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
		
		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;	
		
		String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;	
		String EMERGENCY_COST_RECOVERY_SURCHARGE = AccountsConstants.EMERGENCY_COST_RECOVERY_SURCHARGE;
		String SURCHARGE_CODE_THC_SHANGHAI = AccountsConstants.SURCHARGE_CODE_THC_SHANGHAI;	
		String SURCHARGE_CODE_THC_NINGBO = AccountsConstants.SURCHARGE_CODE_THC_NINGBO;
		String SURCHARGE_CODE_THC_CNTAO = AccountsConstants.SURCHARGE_CODE_THC_CNTAO;
		
		String FLEXI_AROMATIC_WHITE_SPIRIT = AccountsConstants.FLEXI_AROMATIC_WHITE_SPIRIT;
		String FLEXI_BASE = AccountsConstants.FLEXI_BASE;
		String FLEXI_BITUMEN = AccountsConstants.FLEXI_BITUMEN;
		String FLEXI_FURNACE = AccountsConstants.FLEXI_FURNACE;
		String FLEXI_LINEAR_ALKYL_BENZENE = AccountsConstants.FLEXI_LINEAR_ALKYL_BENZENE;
		
		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate=0;
		try {
			ArrayList imcoList = getDI20DI40(listinvoice.getSubmitBlno());
			String imcoRemarks = "";
			
			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}

			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");		 
			String currentdate=dateFormat.format(new Date());
			
			
			List<GeneralInvoiceDetailBean> giDtlList=new ArrayList<>();
			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date sailDate = df.parse(listinvoice.getSailingDate() );
			for (int i = 0; i < surchargeList.size(); i++) {
				float tot = 0;
				float total = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {
//					System.out.println("Surcharge :: "+surchargeList.get(i).toString()  );
					ArrayList lodingContainerList = new ArrayList();

					for (int j = 0; j < containerIdList.size(); j++) {
//						System.out.println("Container no :: "+containerNameList.get(j).toString() );
						float tmpTotal = 0;

						quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
						
						// making qty zero for SC0045 - Thc at QAHMD port fot passing GI
						/*if("SC0045".equalsIgnoreCase(surchargeList.get(i).toString()) && listinvoice.getSubmitPod().matches("QAHMD") && !"-".equalsIgnoreCase(thc_QAHMD_payer)){
							if(!thc_QAHMD_payer.equalsIgnoreCase(listinvoice.getSubmitPayer())){
							quantity=0;
							}
						}*/
						/*THC UMQASR*/
						String listString =  StringUtils.join(surchargeList);
						 
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SHANGHAI) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_NINGBO) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_CNTAO) ) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1")
								&& Integer.parseInt(imcoList.get(2).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2")
								&& Integer.parseInt(imcoList.get(3).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11")
								&& Integer.parseInt(imcoList.get(0).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14")
								&& Integer.parseInt(imcoList.get(1).toString())
									> 0) {
								quantity =
									quantity
										- Integer.parseInt(
											imcoList.get(1).toString());
							}
							
                            if (containerIdList.get(j).toString().equals("43") 
                            		|| containerIdList.get(j).toString().equals("52")
                            		|| containerIdList.get(j).toString().equals("24")
                            		|| containerIdList.get(j).toString().equals("26")
                            		|| containerIdList.get(j).toString().equals("53")
                            		|| containerIdList.get(j).toString().equals("54")) {
                                quantity = 0;
						    }
                           //added by harsha to make uqr thc zero to pass GI 	
                           /* if(!"-".equalsIgnoreCase(thc_UQR_payer) && !thc_UQR_payer.equalsIgnoreCase(listinvoice.getSubmitPayer())){
                            quantity = 0;
                            }*/
                         // /////////BREAKBULK///////
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
//								quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
								lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
										totBrkBULKCntQty,isIsoBased);
								rate = lumpsumrate;
							}
							// ///////////BREAKBULK//////

						}
						
						/*End*/

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
								listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
//						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001")) {
////							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
//							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
//									totBrkBULKCntQty);
//							rate = lumpsumrate;
//						}
						/*OF RATE REDUCING FOR THC JAL ADDED ON 8.9.2016*/
						
						if (listinvoice.getQuotationNo().equals("QT1654950")) {
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
						
						float m20Rate =0; 
						float m40Rate =0;
						float m45Rate =0;

						float d20Rate =0;
						float d40Rate =0;
						float d45Rate =0;
						
						List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getTHCRate, listinvoice.getQuotationNo(),listinvoice.getSubmitPol(),listinvoice.getSubmitPod());

							for (Map<String, Object> row2 : rows1) {
							
							m20Rate = Float.parseFloat(row2.get("M20").toString());
							m40Rate = Float.parseFloat(row2.get("M40").toString());
							m45Rate = Float.parseFloat(row2.get("M45").toString());

							d20Rate = Float.parseFloat(row2.get("D20").toString());
							d40Rate = Float.parseFloat(row2.get("D40").toString());
							d45Rate = Float.parseFloat(row2.get("D45").toString());
										

							}
							
							if(containerNameList.get(j).toString().equals("D20")){
							rate = rate - d20Rate;	
							}else if(containerNameList.get(j).toString().equals("D40")){
								rate = rate - d40Rate;		
							}else if(containerNameList.get(j).toString().equals("D45")){
								rate = rate - d45Rate;	
							}else if(containerNameList.get(j).toString().equals("M20")){
								rate = rate - m20Rate;	
							}else if(containerNameList.get(j).toString().equals("M40")){
								rate = rate - m40Rate;	
							}else if(containerNameList.get(j).toString().equals("M45")){
								rate = rate - m45Rate;	
							}
							
						}
						
						
						}
						
						
						if(surchargeList.get(i).toString().equals(SURCHARGE_CODE_OVERWEIGHT)){
							quantity = 0;
							int count=0;
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_VOYAGE_DATA, listinvoice.getSubmitBlno());

							for (Map<String, Object> row : rows) {

								 
									count = Integer.parseInt(String.valueOf(row.get("countdata")));
							 
								} 
							
							
							String companySer = getcompcodebysector(voyage) ;
							Integer chkSailDate = 0;
							List<Map<String, Object>> rowsCount = jdbcTemplate.queryForList("select count(*) as rowCnt from loading_summary where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') and loading_id =?", chkloading);
							for (Map<String, Object> row : rowsCount) {
								chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
							}
								SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");							
								String[] dates=sailing_date.split("-");
								String[] sdates="15-06-2017".split("-");
								Date sdate = new Date(Integer.parseInt(dates[2]), Integer.parseInt(dates[0]), Integer.parseInt(dates[1]));
								Date date = sdf.parse("15-06-2017");
								
								if(Integer.parseInt(dates[2]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[1]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[0])>Integer.parseInt(sdates[2])){
									chdate = true;
								}
								
//								System.out.println("listinvoice.getSubmitVessel()"+listinvoice.getSubmitVessel()+"listinvoice.getQuotationNo()"+listinvoice.getQuotationNo());
						 if(listinvoice.getSubmitVessel()!=null && !listinvoice.getSubmitVessel().equals("SIMA GENESIS") && !listinvoice.getQuotationNo().contains("QT") && count>0){
//							 System.out.println("N INMAA POD");
								if ((listinvoice.getSubmitPol().equals("INMAA") || listinvoice.getSubmitPol().equals("INKAT") || listinvoice.getSubmitPol().equals("INVTZ") || listinvoice.getSubmitPol().equals("INKRI")) &&
										(listinvoice.getSubmitPod().equals("OMSOH") || listinvoice.getSubmitPod().equals("SAGT") || listinvoice.getSubmitPod().equals("JCT") || listinvoice.getSubmitPod().equals("CICT")
												 || listinvoice.getSubmitPod().equals("AEJE1") || listinvoice.getSubmitPod().equals("AEJE2") || listinvoice.getSubmitPod().equals("AEJE3") || listinvoice.getSubmitPod().equals("AEJE4") )){
								if (containerIdList.get(j).toString().equals("11")) {
									quantity =Math.round(gettingSlotMessage(listinvoice.getSubmitBlno()));
									
									rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
											listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
								}
							}
						 }
						 
						 
						 if(listinvoice.getSubmitVessel()!=null && !listinvoice.getSubmitVessel().equals("SIMA GENESIS") && !listinvoice.getQuotationNo().contains("QT")){
//							 System.out.println("INMAA POD " +chkSailDate);
								if((listinvoice.getSubmitPod().equals("INMAA")) && companySer.equals("C0003") && containerIdList.get(j).toString().equals("11") && chkSailDate > 0){
									 //|| listinvoice.getSubmitPol().equals("INMAA") 
									 quantity = 0;//String.valueOf((int) Double.parseDouble(String.valueOf(9.876543210E9)));
									 quantity = Math.round(gettingSlotMessageINMAA(listinvoice.getSubmitBlno()));
									 
									 rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
								 }								
						 }
						 
							
						}
						/*END*/

						
						/*Code added for OOG at 19.1.16*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && !special.equalsIgnoreCase("HALF HEIGHT")) {
							
							quantity = 0;
							
					   if (Integer.parseInt(OOGSlotClassValue) > 0) {
						   
								if (containerIdList.get(j).toString().equals("11")) {
									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
											Integer.parseInt(OOGSlotClassValue),isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);
								}
								
					   }
							

						}
						
if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_HALFHEIGHT) && special.equalsIgnoreCase("HALF HEIGHT")) {
							
							
							int qty=quantity;
							quantity = 0;
					   if (Integer.parseInt(OOGSlotClassValue) > 0) {
						   
								if (containerIdList.get(j).toString().equals("11")) {

									quantity = qty;

								}
					   }
							

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
							
							if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57") || containerIdList.get(j).toString().equals("58")) {
								quantity = 0;	
							}
							
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

							if (containerIdList.get(j).toString().equals("11")) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
								}
								
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
								}
							}

							if (containerIdList.get(j).toString().equals("14")) {
								
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
								}
								
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
								}  
							}
							
							if (containerIdList.get(j).toString().equals("43") || containerIdList.get(j).toString().equals("52")) {
								
								
								if(sectorCompany.equals("C0003")){
									
							     if (Integer.parseInt(OOGSlotClassValue) > 0 && quantity > 0) {
							    	 
											   float lumpsumRate = 0;
											   
											   lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue),isIsoBased);
											   if(lumpsumRate > 0){
												   //rate = lumpsumRate;
												 //  rate = (lumpsumRate/quantity);
												   tmpTotal = lumpsumRate+(quantity*rate);
												   lumpsumrate=lumpsumRate;
											   }
											   
								}
							     
							}
								
							}
							
							
						 
						}
						
						/*SGC for OOG THC*/
						
                 if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && !(special.equalsIgnoreCase("OT/FR IG") && special.equalsIgnoreCase("IMCO+IG")) ) {

						quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getSubmitBlno());

							

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							

						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && special.equalsIgnoreCase("OT/FR IG")) {
							quantity = 0;
						}
						
						/*End*/
						
						/*SGC for OOG*/
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getSubmitBlno());

							
							if (listinvoice.getSubmitPol().matches("UQR|ICT") || listinvoice.getSubmitPod().matches("UQR|ICT")) {

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(0).toString());
									
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
									quantity = Integer.parseInt(getOOGQty.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							}

						}
						
						/*End*/
						

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if (Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (Integer.parseInt(referQtyList.get(3).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(3).toString());
								} else {
									quantity = 0;
								}
							}
							
							

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

							quantity = 0;

						
						}

						/* End */
						
						//ODO S/C 21.6.16
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_ODO)) {

							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();
							
												
							if (containerIdList.get(j).toString().equals("11")) {
								if (Integer.parseInt(di20di40list.get(16).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(16).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("14")) {
								if (Integer.parseInt(di20di40list.get(17).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(17).toString());
								} else {
									quantity = 0;
								}
							}
							
							
							if ((!(containerIdList.get(j).toString().equals("11"))) && (!(containerIdList.get(j).toString().equals("14")))) {
								quantity = 0;
							}
							
							
						}
						
						

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
							ArrayList d20d40idlist = getd20d40id();
							
							
							
							
							//OOG IMCO 31.3.16
							
							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									//if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									//}
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									//if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									//}
								} else {
									quantity = 0;
								}
							}
							
							//END

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									quantity = Integer.parseInt(di20di40list.get(2).toString());
									// quantity = 0;
									/* End */
									
								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
								if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {
									/*
									 * Code changed for MTY IMCO Containers to
									 * Take charge from IMCO Surchrge at 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());
									
								} else {
									quantity = 0;
								}
							}
							
							
							//DI45
							
							if (containerIdList.get(j).toString().equals("20")) {
								if (Integer.parseInt(di20di40list.get(18).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(18).toString());
									
								} else {
									quantity = 0;
								}
							}

							// here fetch RI20,RI40 values
							HashMap Imcomap = new HashMap();
							// Imcomap =
							// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
							Imcomap = getValueRI20RI40(listinvoice.getSubmitBlno());

							String RI20QTY = null;
							String RI40QTY = null;
							if (Imcomap.isEmpty()) {
								RI20QTY = "0";
								RI40QTY = "0";
							} else {
								RI20QTY = String.valueOf(Imcomap.get("RI20"));
								RI40QTY = String.valueOf(Imcomap.get("RI40"));
							}
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}
							
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());
							if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)){
								//////imco THC to be included for 5.1 containers, IMCO surcharges are not included///////
								if (containerIdList.get(j).toString().equals("57")) {
									if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
										quantity = Integer.parseInt(imcoflexilist.get(2).toString());
//										System.out.println("57" + quantity);
									} else {
										quantity = 0;
									}
								}

								if (containerIdList.get(j).toString().equals("58")) {
									if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
										quantity = Integer.parseInt(imcoflexilist.get(3).toString());
//										System.out.println("58" + quantity);
									} else {
										quantity = 0;
									}
								}
							}

							if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
									&& (!(containerIdList.get(j).toString().equals("20"))) 
									&& (!(containerIdList.get(j).toString().equals("53"))) 
									&& (!(containerIdList.get(j).toString().equals("54")))
									&& (!(containerIdList.get(j).toString().equals("43")))
									&& (!(containerIdList.get(j).toString().equals("52")))
									&& (!(containerIdList.get(j).toString().equals("57")))
									&& (!(containerIdList.get(j).toString().equals("58")))) {
								quantity = 0;
							}
							// hidden at 25.08.14
							// }
							
//							System.out.println( listinvoice.getSubmitPol() +"--"+ listinvoice.getSubmitPod());
 							/* listString =  StringUtils.join(surchargeList);
							if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)
									&& (listinvoice.getSubmitPol().equals("QAHMD") || (listinvoice.getSubmitPod().equals("QAHMD")))){
						  
									quantity = 0;
								 
							}*/
						}
						
						
						if (surchargeList.get(i).toString().equals("SC0034")) {
						   if (Integer.parseInt(OOGSlotClassValue) > 0) {
							   if((listinvoice.getSubmitPol().contains("JEA") && (listinvoice.getSubmitPod().equalsIgnoreCase("KWKWI")||listinvoice.getSubmitPod().equalsIgnoreCase("KWSWK"))) || 
									   (listinvoice.getSubmitPod().contains("JEA") && (listinvoice.getSubmitPol().equalsIgnoreCase("KWKWI")||listinvoice.getSubmitPol().equalsIgnoreCase("KWSWK")))){
								   if (containerIdList.get(j).toString().equals("59")) {
										rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
										
										quantity = Integer.parseInt(OOGSlotClassValue);	
									}
							   }
									
									
						   }
							

						}

						
				/////////LOW_SULPHUR_SURCHARGE////////
//						if (surchargeList.get(i).toString().equals("SC0059")) {
////							float lumpsumRate = 0;
////							rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
////							listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot);
//							if (containerIdList.get(j).toString().equals("43") ) {
//								 quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
////								 lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue));
////								 if(lumpsumRate > 0){
////							   //rate = lumpsumRate;
////							 //  rate = (lumpsumRate/quantity);
////								   tmpTotal = lumpsumRate+(quantity*rate);
////								 lumpsumrate=lumpsumRate;
////								 }
//							 }
//							if (containerIdList.get(j).toString().equals("52")) {
//								 lumpsumrate = 0;
//							}
//						}
										
						/*
						 * Code Added for MTY IMCO Containers Separation at
						 * 1.3.14
						 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

							quantity = 0;
							if (!ImcoFiveOne) {
								ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
									if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
										quantity = Integer.parseInt(di20di40list.get(2).toString());
										// /////////BREAKBULK///////
//										if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001")) {
//											lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
//													totBrkBULKCntQty);
//											rate = lumpsumrate;
//										}
										// ///////////BREAKBULK//////

									} else {
										quantity = 0;
									}
								}
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
									if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {

										quantity = Integer.parseInt(di20di40list.get(3).toString());

									} else {
										quantity = 0;
									}
								}

							}

						}

						
						///////////MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

							quantity = 0;
//							if((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQSJ")  )
//									||(  (listinvoice.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQSJ")) )){
							ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());
//							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().matches("1")) {
								if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(0).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("2")) {
								if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(1).toString());

								} else {
									quantity = 0;
								}
							}
							if (containerIdList.get(j).toString().matches("3")) {
								if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
									quantity = Integer.parseInt(di20di40list.get(2).toString());

								} else {
									quantity = 0;
								}
							}
//						}
						}
						
						
						
						/* Code Added for IMCO 5.1 at 23.12.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

							quantity = 0;

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals("57")) {
								if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(2).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("58")) {
								if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(3).toString());
								} else {
									quantity = 0;
								}
							}

						}

						/* End */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());
							ArrayList d20d40idlist = getd20d40id();
							quantity = 0;

							if (containerIdList.get(j).toString().equals("55")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56")  && (special.equals("FLEXI GENERAL") || (billingTerms != null && billingTerms.equals("FLEXI GENERAL")))) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}
						
						if ( (surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) || (surchargeList.get(i).toString().matches("SC0059|SC0011")) ) {
							////////added slot loss along with oog quantity/////////
							Date bafDate = df.parse("17/12/2019");
							if(surchargeList.get(i).toString().matches("SC0011") && !sector.matches("GALEX|CIX|CSC") && sailDate.compareTo(bafDate)>=0){
								///// to allow default oog20 qty alone, excluding slot loss/////
							} else if(surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) && sailDate.compareTo(bafDate)>=0 && 
									( (listinvoice.getSubmitPol().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR") && listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")) || 
											(listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && listinvoice.getSubmitPod().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR")) ||
											(sector.matches("CCG SERVICE|IWCS")) ) ){
								///// to allow default oog20 qty alone, excluding slot loss/////	
							} else{
								if (containerIdList.get(j).toString().equals("43")) {
									quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
									rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(), containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
											listinvoice.getSubmitPod(), surchargeList.get(i).toString(),sector,isSectorQuot,isIsoBased);
								}
							}
						}
						
						 listString =  StringUtils.join(surchargeList);
						if (SURCHARGE_CODE_THC.contains(surchargeList.get(i).toString())){
							//"SC0045,SC0031,SC0030,SC0009,SC0010,SC0018,SC0019,SC0008,SC0014,SC0046";
							if (listString.contains(SURCHARGE_CODE_RF_THC)){
								

								ArrayList referQtyList = getReeferQty(listinvoice.getSubmitBlno());

								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								 
										quantity = 0;
 
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								 
										quantity = 0;
								 
								}
								
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								 
										quantity = 0;
  
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
									 
										quantity = 0;
								 
								}

							
								
							}
							
							
							if (listString.contains(SURCHARGE_CODE_OOG_THC)) {

								if ((containerIdList.get(j).toString()).equalsIgnoreCase("43")) {								 
										quantity = 0;
								}

								if ((containerIdList.get(j).toString()).equalsIgnoreCase("52")) {
									quantity = 0;
								}

							}
							if(listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC))
									{


								ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
								ArrayList d20d40idlist = getd20d40id();
								
								
								//OOG IMCO 31.3.16
								
								/*if (containerIdList.get(j).toString().equals("43")) {
								 
										quantity = 0;
									 
								}

								if (containerIdList.get(j).toString().equals("52")) {
									 
										quantity = 0;
									 
								}*/
								
								if (containerIdList.get(j).toString().equals("57")) {
									 
									quantity = 0;
								 
								}
								
								if (containerIdList.get(j).toString().equals("58")) {
									 
									quantity = 0;
								 
								}
								
								//END

								/*if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
								 
										quantity = 0;
									 
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
								 
										quantity = 0;
									 
								}

								if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
								 
										quantity = 0;
									 
								}
								if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
							 
										quantity = 0;
									 
								}
								
								
								//DI45
								
								if (containerIdList.get(j).toString().equals("20")) {
								  
										quantity = 0;
									 
								}*/

							 
								 
								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
									 
										quantity = 0;
 
								}

								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {
 
										quantity = 0;
									 
								}

							  

							
									}
						}

						if ((surchargeList.get(i).toString().matches("SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018") ) 
								&& (listinvoice.getSubmitPol().matches("UQR") || (listinvoice.getSubmitPod().matches("UQR"))) && (listinvoice.getSubmitMlo().equalsIgnoreCase("C01280")) ){
							//// removed all THC calculation for ONE customer for UQR ports alone/////////////
							quantity = 0;
						}
						
						
						//////////For IMCO+OOG//////
						if(special.equals("IMCO+OOG") && containerIdList.get(j).toString().matches("43|52") && 
								surchargeList.get(i).toString().matches("SC0025|SC0026|SC0061") ){
							if(surchargeList.get(i).toString().matches("SC0025|SC0026")){
								if(containerIdList.get(j).toString().matches("43")){
									quantity = quantity- Integer.parseInt(imcoList.get(14).toString());									
								}else if(containerIdList.get(j).toString().matches("52")){
									quantity = quantity- Integer.parseInt(imcoList.get(15).toString());	
								}
							}
							if(surchargeList.get(i).toString().matches("SC0061")){
								if(containerIdList.get(j).toString().matches("43")){
									quantity = Integer.parseInt(imcoList.get(14).toString());									
								}else if(containerIdList.get(j).toString().matches("52")){
									quantity = Integer.parseInt(imcoList.get(15).toString());	
								}
							}
						}
						
						if( (!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")) || (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061") && !containerIdList.get(j).toString().matches("43|52")) ){
							quantity = 0;
						}
						//////////For IMCO+OOG//////
				/////////For IMCO+IG//////
						if(special.equals("IMCO+IG") && containerIdList.get(j).toString().matches("11|14") && 
								surchargeList.get(i).toString().matches("SC0025|SC0042|SC0073") ){
							if(surchargeList.get(i).toString().matches("SC0025")){
								/////ot fr surcharge for non imco////
								if(containerIdList.get(j).toString().matches("11")){
									quantity = 0;									
								}else if(containerIdList.get(j).toString().matches("14")){
									quantity = 0;	
								}
							}
							if(surchargeList.get(i).toString().matches("SC0042")){
								/////ot fr surcharge for non imco////
								if(containerIdList.get(j).toString().matches("11")){
									quantity = quantity- Integer.parseInt(imcoList.get(0).toString());									
								}else if(containerIdList.get(j).toString().matches("14")){
									quantity = quantity- Integer.parseInt(imcoList.get(1).toString());	
								}
							}
							if(surchargeList.get(i).toString().matches("SC0073")){
								if(containerIdList.get(j).toString().matches("11")){
									quantity = Integer.parseInt(imcoList.get(0).toString());									
								}else if(containerIdList.get(j).toString().matches("14")){
									quantity = Integer.parseInt(imcoList.get(1).toString());	
								}
							}
						}
						
						if( (!special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073")) || (special.equals("IMCO+IG") && surchargeList.get(i).toString().matches("SC0073") && !containerIdList.get(j).toString().matches("11|14")) ){
							quantity = 0;
						}
						
						
						//////////For IMCO+IG//////
						
						if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064"))|| 
								(special.equals("FLEXI AROMATIC WHITE SPIRIT") && surchargeList.get(i).toString().matches("SC0064") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if( (!special.matches("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065"))|| 
								(special.equals("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if( (!special.matches("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066"))|| 
								(special.equals("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if( (!special.matches("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067"))|| 
								(special.equals("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if( (!special.matches("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068"))|| 
								(special.equals("FLEXI LINEAR ALKYL BENZENE") && surchargeList.get(i).toString().matches("SC0068") && !containerIdList.get(j).toString().matches("55|56")) ){
							quantity = 0;
						}
						if(!special.matches("TANK SURCHARGE") && !billingTerms.matches("TANK SURCHARGE") && surchargeList.get(i).toString().matches("SC0077")){
							quantity = 0;
						}
						if(!special.matches("ENTRY AND EXIT SURCHARGE") && !billingTerms.matches("ENTRY AND EXIT SURCHARGE") && surchargeList.get(i).toString().matches("SC0085")){
							quantity = 0;
						}
						
//						if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//								 && surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") ) || 
//								(special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//										&& surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") && !containerIdList.get(j).toString().matches("55|56"))  ){
//							quantity = 0;
//						}
						
						if(!mt_monitor_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0037") && quantity>0 && rate>0){
							
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), mt_monitor_payer);
							for (Map<String, Object> row2 : rows2) {
								if(row2.get("round")!= null){
									mt_monitor_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								mt_monitor_payer_curr = row2.get("currency").toString();
								if("USD".equals(mt_monitor_payer_curr)){
									mt_monitor_payer_ex_rate=1.0;	
								}
							}
							
							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber("SC0037");
							giDtlBean.setAccountHead(surNum);
							if (containerIdList.get(j).toString().matches("1")) {
								giDtlBean.setNarration(quantity+" X 20 MTY @ USD "+rate);
							}else if (containerIdList.get(j).toString().matches("2")) {
								giDtlBean.setNarration(quantity+" X 40 MTY @ USD "+rate);
							}else if (containerIdList.get(j).toString().matches("3")) {
								giDtlBean.setNarration(quantity+" X 45 MTY @ USD "+rate);
							}
							
							giDtlBean.setBcAmount(quantity * rate);
							giDtlBean.setTcAmount(quantity * rate*mt_monitor_payer_ex_rate);
							giDtlBean.setSubAccountCode(surNum.substring(1,5));
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							findVatAccount(mt_monitor_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
							giDtlList.add(giDtlBean);							
							quantity=0;
							
						}
						
						if ((surchargeList.get(i).toString().matches("SC0014|SC0018|SC0031|SC0045|SC0055|SC0056|SC0060|SC0078|SC0079")) && special.equals("OT/FR IG") ){
							//rate=0;
							quantity = 0;
						}
						
//						if(!thc_QAHMD_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0045") && quantity>0){
//						if(!thc_QAHMD_payer.isEmpty() && surchargeList.get(i).toString().trim().matches("SC0045|SC0025|SC0026|SC0027") && quantity>0 && rate>0){
//							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), thc_QAHMD_payer);
//							for (Map<String, Object> row2 : rows2) {
//								if(row2.get("round")!= null){
//								thc_QAHMD_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
//								}
//								thc_QAHMD_payer_curr = row2.get("currency").toString();
//								if("USD".equals(thc_QAHMD_payer_curr)){
//									thc_QAHMD_payer_ex_rate=1.0;	
//								}
//							}
//							
//							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
//							giDtlBean.setAccountHead(surNum);
//							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate);
//							giDtlBean.setBcAmount(quantity * rate);
//							giDtlBean.setTcAmount(quantity * rate*thc_QAHMD_payer_ex_rate);
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(thc_QAHMD_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							giTHCQAHMDDtlList.add(giDtlBean);							
//							quantity=0;
//							
//						}
						
						if ((surchargeList.get(i).toString().equals("SC0012") ) && ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT") && (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")))
								||(listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && (listinvoice.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")) )) && (containerIdList.get(j).toString().matches("1|2|3")) ){
							//rate=0;
							quantity = 0;
						}
						
//						if(!phcGIpayer.isEmpty() && surchargeList.get(i).toString().equals("SC0012") && quantity>0 && rate>0){
//							
//							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), phcGIpayer);
//							for (Map<String, Object> row2 : rows2) {
//								if(row2.get("round")!= null){
//								phcGIpayer_ex_rate = Double.parseDouble(row2.get("round").toString());
//								}
//								phcGIpayer_curr = row2.get("currency").toString();
//								if("USD".equals(phcGIpayer_curr)){
//									phcGIpayer_ex_rate = 1.0;
//								}
//							}
//							
//							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//							String surNum = getSurchargeNumber("SC0012");
//							giDtlBean.setAccountHead(surNum);
//							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate);
//							giDtlBean.setBcAmount(quantity * rate);
//							giDtlBean.setTcAmount(quantity * rate*phcGIpayer_ex_rate);
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(phcGIpayer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							giPHCDtlList.add(giDtlBean);							
//							quantity=0;
//							
//						}
						
//						if(!IPA_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0074") && quantity>0 && rate>0){
//							
//							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), IPA_payer);
//							for (Map<String, Object> row2 : rows2) {
//								if(row2.get("round")!= null){
//									IPA_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
//								}
//								IPA_payer_curr = row2.get("currency").toString();
//								if("USD".equals(IPA_payer_curr)){
//									IPA_payer_ex_rate = 1.0;
//								}
//							}
//							
//							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//							String surNum = getSurchargeNumber("SC0074");
//							giDtlBean.setAccountHead(surNum);
//							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate);
//							giDtlBean.setBcAmount(quantity * rate);
//							giDtlBean.setTcAmount(quantity * rate*IPA_payer_ex_rate);
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(IPA_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							giIPAInvList.add(giDtlBean);							
//							quantity=0;
//							
//						}
						
//						if(!thc_UQR_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0014") && quantity>0){
//						if(!thc_UQR_payer.isEmpty() && surchargeList.get(i).toString().matches("SC0014|SC0025|SC0026|SC0027") && quantity>0 && rate>0){
//
//							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), thc_UQR_payer);
//							for (Map<String, Object> row2 : rows2) {
//								if(row2.get("round")!= null){
//									thc_UQR_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
//								}
//								thc_UQR_payer_curr = row2.get("currency").toString();
//								if("USD".equals(thc_UQR_payer_curr)){
//									thc_UQR_payer_ex_rate = 1.0;
//								}
//							}
//							
//							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
//							giDtlBean.setAccountHead(surNum);
//							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate);
//							giDtlBean.setBcAmount(quantity * rate);
//							giDtlBean.setTcAmount(quantity * rate*thc_UQR_payer_ex_rate);
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(thc_UQR_payer, surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							giTHCUMQDtlList.add(giDtlBean);							
//							quantity=0;
//							
//						}
						
//						if( (billingTerms.contains("SWAP") || special.contains("SWAP")) && !listinvoice.getSubmitPayer().isEmpty() && new ArrayList<>(surchargeTHCList).contains(surchargeList.get(i).toString())  && quantity>0 && rate>0){
//
////							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getExrate,listinvoice.getSailingDate(), listinvoice.getSubmitPayer());
////							for (Map<String, Object> row2 : rows2) {
////								if(row2.get("round")!= null){
////									thc_UQR_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
////								}
////								thc_UQR_payer_curr = row2.get("currency").toString();
////								if("USD".equals(thc_UQR_payer_curr)){
////									thc_UQR_payer_ex_rate = 1.0;
////								}
////							}
//							
//							GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
//							giDtlBean.setAccountHead(surNum);
//							giDtlBean.setNarration(quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate);
//							giDtlBean.setBcAmount(quantity * rate);
//							giDtlBean.setTcAmount(quantity * rate*Double.parseDouble(listinvoice.getExRate()));
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(listinvoice.getSubmitPayer(), surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							giSwapTHCDtlList.add(giDtlBean);							
//							quantity=0;
//							
//						}
						// Here if we have qty and rate,these are stored in
						// invoice container details table
						// System.out.println("Container=
						// "+containerIdList.get(j).toString()+" Qty =
						// "+String.valueOf(quantity)+" Rate =
						// "+String.valueOf(rate));
						
//						///////////////
//						if((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001") ){
//							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
//							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), sector, isSectorQuot, totBrkBULKCntQty);
//							rate = lumpsumrate ;
//						}
//						///////////////
						
						Date parDate = df.parse("09/12/2019");
						if(sailDate.compareTo(parDate)>=0){
							if ( sector.matches("GALEX|CIX|CSC") && (surchargeList.get(i).toString().matches("SC0059")) ) {
								////////reefer to be 1.5 times of D type container rates/////////
								if (containerIdList.get(j).toString().matches("24|26")) {
									rate = rate* ((float) 1.50);
								}
							}
						}
						
						boolean isDiscount = checkRateForDiscount(rate,surchargeList.get(i).toString(),listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
						
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							ArrayList condtllist = new ArrayList();
							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
									totBrkBULKCntQty,isIsoBased);
							rate = lumpsumrate;
							condtllist.add(containerIdList.get(j).toString());
							condtllist.add(String.valueOf(totBrkBULKCntQty));
							condtllist.add(String.valueOf(rate));
							condtllist.add(String.valueOf(lumpsumrate));
//							System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
							lodingContainerList.add(condtllist);
						}else{
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
								lumpsumrate = 0;
							}
							if (quantity > 0 && isDiscount && rate != 0) {
								if((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) && 
										sector.matches("UAE-UMQ") && listinvoice.getSubmitMlo().equalsIgnoreCase("C00207") && 
										containerIdList.get(j).toString().equals("43")){
									if( Integer.parseInt(OOGSlotClassValue)>0){
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(OOGSlotClassValue));
										condtllist.add(String.valueOf(rate/2));
										condtllist.add(String.valueOf(lumpsumrate));
//										System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
										lodingContainerList.add(condtllist);
									}if(quantity-Integer.parseInt(OOGSlotClassValue)>0){
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(quantity-Integer.parseInt(OOGSlotClassValue)));
										condtllist.add(String.valueOf(rate));
										condtllist.add(String.valueOf(lumpsumrate));
//										System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
										lodingContainerList.add(condtllist);
									}
									
								}else{
									ArrayList condtllist = new ArrayList();
									condtllist.add(containerIdList.get(j).toString());
									condtllist.add(String.valueOf(quantity));
									condtllist.add(String.valueOf(rate));
									condtllist.add(String.valueOf(lumpsumrate));
//									System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
									lodingContainerList.add(condtllist);
								}
							}
						}
						if( (rate < 0 || rate == -1 || rate==-999) && !isDiscount){
							rate=0;
						}
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && sectorCompany.equals("C0003") ){
							//rate=0;
							quantity = 0;
						}						
						
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY") ){
							quantity = 0;
						}
						
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR) || 
								surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ)) && !(special.equalsIgnoreCase("OT/FR IG") || special.equalsIgnoreCase("IMCO+IG")) ){
							//rate=0;
							quantity = 0;
						}
						
						// Here multipling the qty and rate for every container
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							total =  rate;
						}else{
							total = quantity * rate;	
						}
						
						
						if(tmpTotal > 0){
						total	= tmpTotal;
						}
						// System.out.println("TOTAL"+total);
						tot = tot + total;
						// System.out.println("TOT"+tot);
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
							break;
						} else if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
						}
					}

					// Here calculating the total for every surcharges
					// System.out.println(Float.parseFloat(fractionTruncating(tot)));
					wholetotal = wholetotal + Float.parseFloat(fractionTruncating(tot));
					// System.out.println("whole"+wholetotal);
					// Here maping the loading container dtls with surcharge to
					// store on invoice con dtl
					if (lodingContainerList.size() > 0) {
						surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
					}

					// Here we set surcharge total for storing this on
					// single_invoice_dtl table
					hm.put(surchargeList.get(i), String.valueOf(fractionTruncating(tot)));
				}
				/*
				 * if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) &&
				 * (sectorCompany.equals("C0001") ||
				 * sectorCompany.equals("C0028")) ) { break; }
				 */
			}

			// Here the total is for particualr one invoice
			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));

			if (wholetotal > 0) {
				
				String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_code = ? ", new Object[] {listinvoice.getSubmitPayer()}, String.class);

//				String invoiceNumber  ="";
//				String refNumber="";
//				if(CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0003") || CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0028")){
//					 invoiceNumber = generatingInvoicenumber(listinvoice, company);
//					 refNumber= generatingRefNoSingapore(listinvoice, company);
//
//				}	
//				else if(CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0004") || CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0029")){
//					 invoiceNumber = generatingInvoicenumber(listinvoice, company);
//					 refNumber= generatingRefNoMalaysia(listinvoice, company);
//				}
//				else {
//					 invoiceNumber = generatingInvoicenumber(listinvoice, company);
//				}
//				invoiceNumber = jdbcTemplate.queryForObject("select invoice_no from inv_tempp where bl_no= ? ", new Object[] {listinvoice.getSubmitBlno()}, String.class);

//				if(listinvoice.getSectorCode().equals("CSC")){
//					company="C0028";
//				}
//				listinvoice.setInvoiceNumber(invoiceNumber);
//				listinvoice.setReferenceNo(refNumber);
	
				
				int inscount = 0;
//				if(!billingTerms.equals("SWAP") && !special.equals("SWAP") ){
//					inscount = insertInvoice(invoiceNumber, listinvoice, String.valueOf(wholetotal), userId, company, chktax,mode);
//					System.out.println("INSERT HDR = "+inscount);
//				}


				
				String accountHead = getAccountHead(listinvoice.getSubmitPayer());
				String exchangeRate = "1";

				
//               if(giPHCDtlList.size() >0 ){
//            	   GIGenrate(phcGIpayer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giPHCDtlList,userId,phcGIpayer_curr,phcGIpayer_ex_rate,mode,"");
//               }
//               if(giDtlList.size() >0 ){
//            	   GIGenrate(mt_monitor_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giDtlList,userId,mt_monitor_payer_curr,mt_monitor_payer_ex_rate,mode,"");
//               }
//               if(giTHCQAHMDDtlList.size() >0 ){
//            	   GIGenrate(thc_QAHMD_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giTHCQAHMDDtlList,userId,thc_QAHMD_payer_curr,thc_QAHMD_payer_ex_rate,mode,"");
//               }
//               if(giTHCUMQDtlList.size() >0 ){
//            	   GIGenrate(thc_UQR_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giTHCUMQDtlList,userId,thc_UQR_payer_curr,thc_UQR_payer_ex_rate,mode,"");
//               }
//               if(giIPAInvList.size() >0 ){
//            	   GIGenrate(IPA_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giIPAInvList,userId,IPA_payer_curr,IPA_payer_ex_rate,mode,"");
//               }
//               if(giSwapTHCDtlList.size() >0 ){
//            	   GIGenrate(IPA_payer,listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giSwapTHCDtlList,userId,listinvoice.getCurrency() ,Double.parseDouble(listinvoice.getExRate()),mode,"SWAP THC");
//               }
               
//				if(giDtlList.size()>0){
//					String accmt_monitor_payer = getAccountHead(mt_monitor_payer);
//					GeneralInvoiceBean giHdrBean=new GeneralInvoiceBean();
//					giHdrBean.setBlRelated("True");
//					giHdrBean.setInvoiceDate(currentdate);
//					giHdrBean.setQuotationNumber(listinvoice.getQuotationNo());
//					giHdrBean.setCustomerName(loadmlo);
//					giHdrBean.setSubject("");
//					giHdrBean.setCurrencyName(listinvoice.getCurrency());
//					giHdrBean.setExchangeRate(listinvoice.getExRate());			
//					giHdrBean.setVoyage(voyage);
//					giHdrBean.setServiceName(sector);		 
//					giHdrBean.setMloName(accmt_monitor_payer);
//					giHdrBean.setVesselName(listinvoice.getSubmitVesselName());
//					giHdrBean.setPol(loadpol); 
//					giHdrBean.setPod(loadpod);
//					giHdrBean.setFpod(loadfpod);
//					giHdrBean.setUnit20(unit20); 
//					giHdrBean.setUnit40(unit40);					
//					giHdrBean.setCompanyCode("C0001");
//					giHdrBean.setBl(listinvoice.getSubmitBlno());
//					giHdrBean.setGIDtl(giDtlList);
//					objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean);
//				}
				// here store the amt on general ledger
				if(inscount == 0){
					
					
				//callGLHeader(listinvoice, wholetotal, accountHead, company, chktax);
				double totalUSDTaxAmount = 0;
//				try {
//					int slno = 1;
//					
//					GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
//					for (int k = 0; k < surchargeList.size(); k++) {
//						giDtlBean = new GeneralInvoiceDetailBean();
//						String surNum = getSurchargeNumber(surchargeList.get(k).toString());
//
//						exchangeRate = String.valueOf(listinvoice.getExRate());
//						// getExRate(listinvoice.getInvoicePayer());
//
//						String caltotal = hm.get(surchargeList.get(k)).toString();
//
//						if (Double.parseDouble(caltotal) != 0) {
//
//							double totwithExrate = Double.parseDouble(caltotal) * Double.parseDouble(exchangeRate);
//
////							double settotal = Double.parseDouble(caltotal);
//							
//							giDtlBean.setAccountHead(surNum);
////							giDtlBean.setNarration(condtlvallist.get(1).toString()+" X "+containermap.get(condtlvallist.get(0).toString())+" @ USD "+condtlvallist.get(2).toString());
//							giDtlBean.setBcAmount(Double.parseDouble(caltotal));
//							giDtlBean.setTcAmount(totwithExrate);
//							giDtlBean.setSubAccountCode(surNum.substring(1,5));
//							giDtlBean.setVoyageCode(voyage);
//							giDtlBean.setSectorCode(sector);
//							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
//							findVatAccount(listinvoice.getSubmitPayer(), surNum, listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), giDtlBean);
//							
//							ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
//							for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//								System.out.println("cont"+cnt);
//								ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//								giDtlBean.setNarration(giDtlBean.getNarration()+"/n"+condtlvallist.get(1).toString()+" X "+containermap.get(condtlvallist.get(0).toString())+" @ USD "+condtlvallist.get(2).toString());
//							}
//							giDtlList.add(giDtlBean);
//						}
//					}
//					
//	            	   GIGenrate(listinvoice.getSubmitPayer(),listinvoice,currentdate,loadmlo,loadpol,loadpod,loadfpod,voyage,sector,unit20,unit40,giDtlList,userId,listinvoice.getCurrency() ,Double.parseDouble(listinvoice.getExRate()),mode,"PCS");
//					
////					listinvoice.setSlNo(slno);
//
//				} catch (Exception e) {
//					e.printStackTrace();
//				}//getAmount
				
			
		}else{
			
			wholetotal = 0;
			listinvoice.setInvoiceNumber("-");
			
		}
						
			/*End*/
			
			
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return String.valueOf(wholetotal);

	}


	private void findVatAccount(String payer,String surNum,String pol,String pod,GeneralInvoiceDetailBean  bean){
		String clientType = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.CLIENT_TYPE,new Object[]{payer},String.class);
		
		String serviceType = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);
		
		String serviceProvided = "";
		
	/*if("Y".equalsIgnoreCase(allInRate)){
		serviceType = "Freight Service";
	}*/
	
		if(pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
				pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
			
				serviceProvided = "domestic";
				
		}else{
			
			if("Freight Service".equalsIgnoreCase(serviceType.trim())){
				serviceProvided = "Both";
				
			}else {
				
				if(pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") || 
						pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
					serviceProvided = "domestic";
				else
					serviceProvided = "international";
			}
		}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_TAX,
					new Object[] { serviceType,serviceProvided,clientType });
			for (Map row : rows) {
				if(row.get("tax_type") != null){
					bean.setVatType(row.get("tax_type").toString().trim());	
					bean.setVatPerc(row.get("tax_perc").toString().trim());
					bean.setVatAccount(row.get("tax_account_id").toString().trim());
				}
			}
	}

	private ArrayList surchargeList(String quotationNo, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = null;
					
			if(sectorFlag){	
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surchargeNewSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod,blSector, quotationNo,pol,pod,quotationNo,pol,pod);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surchargeNewSector_Iso, quotationNo, pol, pod, blSector, quotationNo, pol, pod,blSector, quotationNo,pol,pod,quotationNo,pol,pod);	
				}
			}else{
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surchargeNew, quotationNo, pol, pod, quotationNo, pol,
				pod,quotationNo,pol,pod,quotationNo,pol,pod);				
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surchargeNew_Iso, quotationNo, pol, pod, quotationNo, pol,
							pod,quotationNo,pol,pod,quotationNo,pol,pod);	
				}
			}

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("surcharge_id").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}

	private ArrayList surchargeTHCList() throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surchargeTHC_LIST );

			for (Map<String, Object> row : rows) {
				surchargeList.add(row.get("sur_code").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return surchargeList;
	}
	
	private void insertInvoice1(InvoiceGenerationList listinvoice, String voyageid, String vesselname,int slNo) throws Exception {
		String vesselid = getVesselId(vesselname);
		String countrypay = null;
		try {
			//String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_short_name = ? ", new Object[] {listinvoice.getsubmitShortPayer()}, String.class);
			String paymentCenter = jdbcTemplate.queryForObject("select payment_center_country from payer_master where payer_code = ? ", new Object[] {listinvoice.getSubmitPayer()}, String.class);
			if(CommonUtil.checkEmptyString(paymentCenter).equalsIgnoreCase("C0015")){
				paymentCenter = "";
//				if(listinvoice.getInvoiceNumber().contains("MIN")){
					paymentCenter = "C0001";				
//				}else{
//					paymentCenter = "C0003";
//				}
			}
			/*if(paymentCenter.equalsIgnoreCase("C0016")){
				paymentCenter = "";
				paymentCenter = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id = ? ", new Object[] {voyageid}, String.class);
			}*/
			
			int rows = jdbcTemplate.update(PcsInvoiceGenerateQuery.addInvoice1, listinvoice.getInvoiceNumber(),slNo,listinvoice.getSubmitBlno(), listinvoice.getSubmitBlno(),
					listinvoice.getSubmitBlno(), paymentCenter);//listinvoice.getCompanyCode()
//			System.out.println("---------------------------------------------------------------------anan");
//			System.out.println("  listinvoice.getsubmitShortPayer()=> "+listinvoice.getsubmitShortPayer()+"  paymentCenter=> "+paymentCenter+"  listinvoice.getCompanyCode()=> "+listinvoice.getCompanyCode()+"  listinvoice.getSubmitPayer()=> "+listinvoice.getSubmitPayer());
			if ("-".equalsIgnoreCase(listinvoice.getCompanyCode())) {
				countrypay = "";
			} else {
				countrypay = listinvoice.getCompanyCode();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String getVesselId(String vesselname) {

		String vesselcode = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getVesselId, vesselname);
			for (Map<String, Object> row : rows) {
				vesselcode = row.get("vessel_code").toString();
			}
		} catch (Exception e) {
		}
		return vesselcode;
	}

	private void insertInvoice2(InvoiceGenerationList invoiceGenerationList) throws SQLException {
		try {
			int value = jdbcTemplate.update(PcsInvoiceGenerateQuery.addInvoice4, invoiceGenerationList.getInvoiceNumber().trim());

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void insertInvoice3(InvoiceGenerationList listinvoice) throws SQLException {
		try {
			int value = jdbcTemplate.update(PcsInvoiceGenerateQuery.addInvoice5, listinvoice.getQuotationNo().trim());

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void insertInvoice4(InvoiceGenerationList listinvoice) throws SQLException {

		try {
			int value = jdbcTemplate.update(PcsInvoiceGenerateQuery.addInvoice6, listinvoice.getInvoiceNumber().trim());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private ArrayList containerList() throws SQLException {

		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();
		HashMap<String, String> map=new HashMap<>();

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getContainerDetailsNew);
			// Checks whether the result set contains more than a value
			// and matches the result to country Id and country Name
			for (Map<String, Object> row : rows) {
				idList.add(row.get("container_type_id").toString());
				nameList.add(row.get("container_type").toString());
				map.put(row.get("container_type_id").toString(), row.get("container_type").toString());
			}
			list.add(idList);
			list.add(nameList);
			list.add(map);
		} catch (Exception e) {
		}
		return list;
	}

	private String getOOGSlotValue(String blno) {
		String OOGSlotVal = null;

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.oogslotclassquery, blno);
			for (Map<String, Object> row : rows) {
				OOGSlotVal = row.get("OOG_SLOT_LOSS").toString();
			}
		} catch (Exception e) {
		}

		return OOGSlotVal;
	}

	private String getsurcode() {

		String surcode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getsurcode);
			for (Map<String, Object> row : rows) {
				surcode = row.get("SUR_CODE").toString();
			}
		} catch (Exception e) {
		}
		return surcode;
	}

	/*
	 * private String getImcoSurcode() {
	 * 
	 * String imcosurcodeval = null; try { JdbcTemplate jdbcTemplate = new
	 * JdbcTemplate(dataSource); List<Map<String, Object>> rows =
	 * jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.imcosurcode); for
	 * (Map<String, Object> row : rows) { imcosurcodeval =
	 * row.get("SUR_CODE").toString(); }
	 * 
	 * } catch (Exception e) { } return imcosurcodeval; }
	 */

	/* New Code added on 9.11.15 */

	private ArrayList getReeferQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_REFER_QTY, blno);
			for (Map<String, Object> row : rows) {

				vallist.add(row.get("R20").toString());
				vallist.add(row.get("R40").toString());
				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

			}

		} catch (Exception e) {
		}
		return vallist;
	}
	
	private ArrayList getOOGQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_OOG_QTY, blno);
			for (Map<String, Object> row : rows) {

				vallist.add(row.get("OOG20").toString());
				vallist.add(row.get("OOG40").toString());
				

			}

		} catch (Exception e) {
		}
		return vallist;
	}
	

	/* End */

	private ArrayList getDI20DI40(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.DI20DI40ValueQuery, blno);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";
				
				if (row.get("REMARKS") != null)
					remarks = row.get("REMARKS").toString();
				
				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();
				
				vallist.add(row.get("DI20").toString());//0
				vallist.add(row.get("DI40").toString());//1
				vallist.add(row.get("mi20").toString());//2
				vallist.add(row.get("mi40").toString());//3
				vallist.add(row.get("FLEXI_20").toString());//4

				vallist.add(remarks);//5
				vallist.add(row.get("RI20").toString());//6
				vallist.add(row.get("RI40").toString());//7

				vallist.add(row.get("IMCO_20").toString());//8
				vallist.add(row.get("IMCO_40").toString());//9

				vallist.add(row.get("FLEXI_40").toString());//10
				
				vallist.add(row.get("OOG20").toString());//11
				vallist.add(row.get("OOG40").toString());//12
				
				vallist.add(special);//13
				
				vallist.add(row.get("OOGI20").toString());//14
				vallist.add(row.get("OOGI40").toString());//15
				
				vallist.add(row.get("ODO20").toString());//16
				vallist.add(row.get("ODO40").toString());//17
				
				vallist.add(row.get("DI45").toString());//18

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	private ArrayList getIMCOFLEXI(String blno) {
		ArrayList vallist = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.DI20DI40ValueQuery, blno);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";

				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();

				vallist.add(row.get("FLEXI_20").toString());
				vallist.add(row.get("FLEXI_40").toString());

				vallist.add(row.get("IMCO_20").toString());
				vallist.add(row.get("IMCO_40").toString());

				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

				vallist.add(special);

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	private int gettingQuantity(String blno, String contid) {
		int quantity = 0;
		ResultSet rs1 = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQty, blno, contid);

			for (Map<String, Object> row : rows) {
				quantity = Integer.parseInt(row.get("QUANTITY").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quantity;
	}

	private String fractionTruncating(float tot) {
		String retAmount = null;
		String temp = String.valueOf(tot);
		String full = null;
		String fraction = null;

		for (int i = 1; i < temp.length(); i++) {
			char tempchar = temp.charAt(i);
			if (".".equals(String.valueOf(tempchar))) {
				full = temp.substring(0, i);
				fraction = temp.substring(i + 1, temp.length());
				if (fraction.length() > 2) {
					fraction = fraction.substring(0, 2);
				}
				if (fraction.length() == 1) {
					fraction = fraction + "0";
				}
			}
		}
		retAmount = full + "." + fraction;
		return retAmount;
	}


	private float fetchingD20Rate(String pol, String pod, String quotationNo) {
		float d20rate = 0;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.fetchD20Rate, pol, pod, quotationNo);

			for (Map<String, Object> row : rows) {
				d20rate = Integer.parseInt(row.get("rate").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return d20rate;
	}


	private String convertDecimal(int fraction, double myDouble) {

		StringBuffer decimalPart = new StringBuffer("");
		for (int i = 1; i <= fraction; i++) {
			decimalPart.append("0");

		}
		DecimalFormat format = new DecimalFormat("###0." + decimalPart);
		FieldPosition f = new FieldPosition(0);
		StringBuffer s = new StringBuffer();
		format.format(myDouble, s, f);
		String decimalValue = new String(s);
		return decimalValue;

	}

	private ArrayList getd20d40id() {

		ArrayList d20d40idlist = new ArrayList();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getIdforD20);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getIdforD40);

			for (Map<String, Object> row : rows) {
				d20d40idlist.add(row.get("CONTAINER_TYPE_ID").toString());
			}
			for (Map<String, Object> row : rows1) {
				d20d40idlist.add(row.get("CONTAINER_TYPE_ID").toString());
			}

			d20d40idlist.add("1"); // M20 FOR MI20
			d20d40idlist.add("2"); // M40 FOR MI40

			d20d40idlist.add("24"); // R20
			d20d40idlist.add("26"); // R40

			d20d40idlist.add("43"); // OOG20
			d20d40idlist.add("52"); // OOG40

			d20d40idlist.add("53"); // RI20
			d20d40idlist.add("54"); // RI40

		} catch (Exception e) {
			e.printStackTrace();
		}
		return d20d40idlist;
	}

	private HashMap getingContQtyValueForRI20RI40(String blno) {
		HashMap mapp = new HashMap();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.RI20RI40LoadingQty, blno);

			for (Map<String, Object> row : rows) {
				mapp.put(row.get("CONTAINER_TYPE").toString(), row.get("QUANTITY").toString());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapp;
	}
//shakthi added - 23-10-2018
	
	
	//

	private String fetchingLocation(String company) throws SQLException {
		String locationName = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.fetchingLocation, company);

			for (Map<String, Object> row : rows) {
				locationName = row.get("LOCATION").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return locationName;
	}

	private String gettingYear() {
		String year = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.gettingYear);

			for (Map<String, Object> row : rows) {
				year = row.get("year").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return year;
	}

	private int insertInvoice(String invoiceNumber, InvoiceGenerationList listinvoice, String total, String userId, String company, boolean chktax,String mode)
			throws Exception {
		int cnt = 0;

		double totLocal = 0;
		double totUSD = 0;
		// listinvoice.setExRate("1");
		if ("C0002".equals(company) && chktax) {

			double finaltotalWithExrate = Integer.parseInt(listinvoice.getExRate()) * Double.parseDouble(total);

			float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));

			float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));

			float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

			// Here calculating the total for every surcharges
			totLocal = finaltotalWithExrate + serviceTaxL + educationCESSL + Higher_edu_cessL;
			// System.out.println(finaltotalWithExrate+":"+serviceTaxL+":"+educationCESSL+""+Higher_edu_cessL);
			float serviceTaxUSD = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((Double.parseDouble(total) * 12) / 100))));
			float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
			float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));
			// Here calculating the total for every surcharges
			totUSD = Double.parseDouble(total) + serviceTaxUSD + educationCESSUSD + Higher_edu_cessUSD;
			// System.out.println(Double.parseDouble(total)+":"+serviceTaxUSD+":"+educationCESSUSD+":"+Higher_edu_cessUSD);
		} else {
			totLocal = Double.parseDouble(listinvoice.getExRate()) * Double.parseDouble(total);
			totUSD = Double.parseDouble(total);
		}
		try {

			List sectorList = new ArrayList();
			String taxFlag = "N";
			if("C0002".equals(company)){
				taxFlag = "Y";
			}

			cnt = jdbcTemplate.update(PcsInvoiceGenerateQuery.addInvoice_HDR, invoiceNumber, listinvoice.getSubmitMlo().trim(), listinvoice.getSubmitPayer(),
					listinvoice.getCurrency(), Double.valueOf((listinvoice.getExRate())), totUSD, totLocal, userId, listinvoice.getQuotationNo(), company,taxFlag, "",mode,listinvoice.getReferenceNo());

		} catch (Exception e) {
			e.printStackTrace();
		}
		return cnt;
	}
	

	private String getAccountHead(String payerid) {
		String accountHead = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List sectorList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getAccount, payerid);

			for (Map<String, Object> row : rows) {
				accountHead = row.get("ACCT_HEAD_CODE").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return accountHead;

	}

	private String getSurchargeNumber(String surchageid) {
		String surNum = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List sectorList = new ArrayList();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surNo, surchageid);

			for (Map<String, Object> row : rows) {
				surNum = row.get("sur_no").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return surNum;
	}

	private void addInvoiceConDtl(String invoiceNo, String containerId, String surchageid, int quantity, float rate,String pol,String pod, float lumpsumrate,String vatType,String vatPerc, String exgRate) throws Exception {

		try {

			/*
			 * if (surchageid.equals("SC0065") && containerId.equals("11"))
			 * containerId = "24";
			 * 
			 * if (surchageid.equals("SC0065") && containerId.equals("14"))
			 * containerId = "26";
			 */

			double bc_amount =0,tc_amount =0,bc_vat =0,tc_vat=0,aed_vat =0,aed_of =0, aed_exg_rate = 3.6725 , vat_per =0;
			
			bc_amount = quantity * rate + lumpsumrate ;
			
			tc_amount = bc_amount * Double.parseDouble(exgRate);
			
			aed_of = bc_amount * aed_exg_rate;
			
			
			if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(vatType))){
				
				if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(vatPerc))){
					
					vat_per = Double.parseDouble(vatPerc);
					
					bc_vat = bc_amount * Double.parseDouble(vatPerc) / 100;
					
					tc_vat = tc_amount * Double.parseDouble(vatPerc) / 100;
					
					aed_vat = aed_of * Double.parseDouble(vatPerc) / 100;
				}
				
			}
			
		///	invoice_no, container_id, sur_id, qty, rate,pol,pod,lumpsum_rate,vat_type,vat_perc,vat_amt_aed,vat_exg_rate,of_amount_aed,vat_bc,vat_tc,amount_bc,amount_tc

			int rows = jdbcTemplate.update(PcsInvoiceGenerateQuery.addInvoice2, invoiceNo.toUpperCase(), Integer.parseInt(containerId),
					surchageid.toUpperCase(), quantity, rate,pol,pod,lumpsumrate,CommonUtil.returnEmptyForNull(vatType),vat_per,
					aed_vat,aed_exg_rate,aed_of,bc_vat,tc_vat,bc_amount,tc_amount);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

//	@Override
//	public InvoiceGenerateResultBean gettingShowingDetails(InvoiceSummary summaryList, InvoiceGenerateResultBean invoiceGenerateResultBean)
//			throws CustomException {
//
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//
//		List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.gettingShowingDetails, summaryList.getSummryQuotationNo(),
//				summaryList.getSummryPol(), summaryList.getSummryPod());
//
//		for (Map<String, Object> row : rows) {
//			String remarks = "";
//			if (row.get("remarks") != null)
//				remarks = row.get("remarks").toString();
//
//			invoiceGenerateResultBean.setSummaryMlo(row.get("mlo_id").toString());
//			invoiceGenerateResultBean.setSummaryPayer(row.get("shipper_id").toString());
//			invoiceGenerateResultBean.setSumaryRemarks(remarks);
//
//		}
//
//		return invoiceGenerateResultBean;
//	}

//	@Override
//	public String getValidTill(String summryQuotationNo, String summryBlno) throws CustomException {
//		String validtill = "";
//		String slot = gettingslotcode(summryBlno);
//		String subSlot = gettingSubSlotName(summryBlno);
//		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//		List<Map<String, Object>> rows;
//
//
//		if ("BA1000".equals(slot)) {
//			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.validTill, summryQuotationNo, summryBlno);
//		} else {
//			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.validTill1, summryQuotationNo, summryBlno);
//		}
//		for (Map<String, Object> row : rows) {
//			validtill = row.get("validdate").toString();
//		}
//
//		return validtill;
//	}
	
//	@Override
//	public String getValidTillPortChange(String summryQuotationNo, String summryBlno,boolean isPolChange) throws CustomException {
//		String validtill = "";
//		String slot = gettingslotcode(summryBlno);
//
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//		List<Map<String, Object>> rows;
//
//
//		if ("BA1000".equals(slot)) {
//			if(isPolChange){
//			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.validTillPortChange, summryQuotationNo, summryBlno);
//			}else{
//			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.validTillPodChange, summryQuotationNo, summryBlno);	
//			}
//		} else {
//			if (isPolChange) {
//			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.validTillNonSSFPolChange, summryQuotationNo, summryBlno);
//			}else{
//			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.validTillNonSSFPodChange, summryQuotationNo, summryBlno);	
//			}
//		}
//		for (Map<String, Object> row : rows) {
//			validtill = row.get("validdate").toString();
//		}
//
//		return validtill;
//	}
	

	private String gettingslotcode(String blno) {
		String slotcode = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getslotname, blno);
			for (Map<String, Object> row : rows) {
				slotcode = row.get("COMPANY_CODE").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotcode;
	}

//	@Override
//	public ArrayList container() throws CustomException {
//
//		ArrayList container_typeList = new ArrayList();
//
//		try {
//
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getContainerType);
//			for (Map<String, Object> row : rows) {
//				InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
//				invoiceGenerateResultBean.setContainerType(row.get("container_type").toString());
//				container_typeList.add(invoiceGenerateResultBean);
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return container_typeList;
//
//	}

	private String CheckingImcoForRI20RI40(String quotno, String pol, String pod) {
		String sendmsg = "no";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImco, quotno, quotno, pol, pod);

			if (rows.size() > 0) {
				sendmsg = "yes";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sendmsg;
	}

	private String checkslotlossrate(InvoiceGenerateResultBean invoiceGenVal) throws SQLException {
		String flag = null;
		String msg = null;
		int oogslotlossqty = 0;
		try {
			oogslotlossqty = getoogslotlossqty(invoiceGenVal.getSubmitBlno());

			if (oogslotlossqty > 0) {

				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.slotlossqry, invoiceGenVal.getSubmitPol(),
						invoiceGenVal.getSubmitPod(), invoiceGenVal.getSubmitQuotationNo());
				if (rows.size() > 0) {
					for (Map<String, Object> row : rows) {
						if (Double.parseDouble(String.valueOf(row.get("slotloss"))) >= 0) {
							flag = "yes";
						} else {
							flag = "no";
						}
					}
				} else {
					flag = "no";
				}

			} else {
				msg = "NoNeed";
			}

			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return msg;
	}

	private int getoogslotlossqty(String blno) throws SQLException {
		ResultSet rs = null;
		int slotlossqty = 0;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.oogslotclassquery, blno);

			for (Map<String, Object> row : rows) {
				slotlossqty = Integer.parseInt(row.get("OOG_SLOT_LOSS").toString());

			}

		} catch (Exception e) {
		}

		return slotlossqty;
	}


	private ArrayList containerListForCheckOf() throws SQLException {
		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerlistforOF);

			for (Map<String, Object> row : rows) {
				idList.add(row.get("container_type_id"));
				nameList.add(row.get("container_type"));

			}

			list.add(idList);
			list.add(nameList);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return list;

	}

	public String taxValue(String date) {
		String tax = null;

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.taxquery, date);

			for (Map<String, Object> row : rows) {
				tax = row.get("SERV_TAX").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return tax;
	}

	protected String trim(String str) {
		String returnString = "";
		if (str != null)
			returnString = str.trim();
		else
			returnString = "-";
		return returnString;
	}

	private String getVoyage(String invoice_id) throws SQLException {

		String voyagewithdir = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getVoyagewithdir, invoice_id);

			for (Map<String, Object> row : rows) {
				voyagewithdir = row.get("voyage").toString();
			}

			if ("".equals(voyagewithdir) || voyagewithdir == null) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.vesselVoyage1, invoice_id);

				for (Map<String, Object> row : rows1) {
					voyagewithdir = row.get("voyage").toString();
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyagewithdir;
	}

	private String payer(String payer) throws SQLException {
		String payerName = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getPayer, payer);

			for (Map<String, Object> row : rows) {
				payerName = row.get("company_name").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return payerName;

	}

	private String payershort(String payer) throws SQLException {

		String payershrtName = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.payershortname, payer);

			for (Map<String, Object> row : rows) {
				payershrtName = row.get("mlo").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return payershrtName;
	}

	private String currency(String currency) throws SQLException {
		String currencyName = "";

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getCurrency, currency);

			for (Map<String, Object> row : rows) {
				currencyName = row.get("currency_name").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return currencyName;

	}

	public String currencyInWords(double amount, String curr, String smallCurrency) {

		String return_str = "";
		if (amount == 0) {
			return_str = "Zero";
		}
		double dupAmount = amount;
		long intAmount = (long) amount;
		int fils = 0;
		String str_amount = inWords(intAmount);
		String str_fils = inWords(fils);

		if (intAmount == 0) {

			if (fils == 0) {
				return_str = "Zero";
			} else {
				return_str = str_fils + smallCurrency;

			}

		} else {

			if (fils == 0) {

				return_str = "(" + curr + str_amount + ")";

			} else {

				return_str = "(" + curr + str_amount + " and " + fils + "/100 only)";
			}

		}
		return return_str;

	}

	public String inWords(long val) {

		double ibillion = val / 1000000000;

		long billion = (long) (ibillion);

		val = val - billion * 1000000000;

		float imillion = val / 1000000;

		int million = (int) (imillion);

		val = val - million * 1000000;

		float ithousand = val / 1000;

		int thousand = (int) ithousand;

		float ihundred = (val - (thousand * 1000));

		int hundred = Math.abs((int) (ihundred));

		String return_str = convert1(hundred);

		if (thousand != 0) {
			String str_thousand = convert1(thousand);

			if (return_str == "")
				return_str = str_thousand + " Thousand";
			else
				return_str = str_thousand + " Thousand  " + return_str;

		}
		if (million != 0) {

			String str_million = convert1(million);
			if (return_str == "")
				return_str = str_million + " million";
			else
				return_str = str_million + " Million  " + return_str;

		}

		if (billion != 0) {

			String str_billion = convert1(billion);

			if (return_str == "")
				return_str = str_billion + " Billion";
			else
				return_str = str_billion + " Billion  " + return_str;

		}
		return return_str;

	}

	public String convert1(long value) {
		float ihundred;
		int ten;
		long val;
		val = value;
		String convert = null;

		if (val > 99) {
			ihundred = val / 100;
			int hundred = (int) ihundred;
			val = (val - (hundred * 100));
			String str_hundred = "";

			if (hundred >= 1)
				str_hundred = convert1(hundred);

			if (val == 0)
				convert = str_hundred + " Hundred ";

			else
				convert = str_hundred + " Hundred " + convert1(val);

		} else {

			if (val > 19) {
				float iten = (val / 10);
				ten = (int) iten;
				val = (val - (ten * 10));

				switch (ten) {
				case 2:
					convert = " Twenty " + convert1(val);
					break;
				case 3:
					convert = " Thirty " + convert1(val);
					break;
				case 4:
					convert = " Fourty " + convert1(val);
					break;
				case 5:
					convert = " Fifty " + convert1(val);
					break;
				case 6:
					convert = " Sixty " + convert1(val);
					break;
				case 7:
					convert = " Seventy " + convert1(val);
					break;
				case 8:
					convert = " Eighty " + convert1(val);
					break;
				case 9:
					convert = " Ninety " + convert1(val);
					break;

				}

			} else {

				switch ((int) val) {
				case 1:
					convert = " One ";
					break;
				case 2:
					convert = " Two ";
					break;
				case 3:
					convert = " Three ";
					break;
				case 4:
					convert = " Four ";
					break;
				case 5:
					convert = " Five ";
					break;
				case 6:
					convert = " Six ";
					break;
				case 7:
					convert = " Seven ";
					break;
				case 8:
					convert = " Eight ";
					break;
				case 9:
					convert = " Nine ";
					break;
				case 10:
					convert = " Ten ";
					break;
				case 11:
					convert = " Eleven ";
					break;
				case 12:
					convert = " Twelve ";
					break;
				case 13:
					convert = " Thirteen ";
					break;
				case 14:
					convert = " Fourteen ";
					break;
				case 15:
					convert = " Fifteen ";
					break;
				case 16:
					convert = " Sixteen ";
					break;
				case 17:
					convert = " Seventeen ";
					break;
				case 18:
					convert = " Eighteen ";
					break;
				case 19:
					convert = " Nineteen ";
					break;
				default:
					convert = "";

				}

			}

		}
		return convert;

	}


	private String sailingDate(String blNo) {
		String sailingDate = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.printSailingDate, blNo);

			for (Map<String, Object> row : rows) {
				sailingDate = row.get("sailing").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();
			;

		}
		return sailingDate;

	}

	public String woNo(String invNo) throws SQLException {

		String woNo = "-";

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.woquery, invNo);

			for (Map<String, Object> row : rows) {
				woNo = row.get("WO_NO").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();

		}

		return woNo;

	}

	private int currencyFraction(String currency) throws SQLException {
		int currFractionAED = 0;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.fraction, currency);

			for (Map<String, Object> row : rows) {
				currFractionAED = Integer.parseInt(row.get("currency_fraction").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
			;

		}
		return currFractionAED;
	}




	public static PcsInvoiceGenerateDAOImpl getInstance() {
		if (instance == null)
			synchronized (PcsInvoiceGenerateDAOImpl.class) {
				if (instance == null) {
					PcsInvoiceGenerateDAOImpl newInstance = new PcsInvoiceGenerateDAOImpl();
					instance = newInstance;
				}
			}
		return instance;

	}

	private String getportseq(String invoiceNo) throws SQLException {
		String portSeq = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.portseq, invoiceNo);

			for (Map<String, Object> row : rows) {
				portSeq = (row.get("PORT_SEQUENCE").toString()).trim();

			}

		} catch (Exception e) {
			e.printStackTrace();
			;

		}
		return portSeq;

	}

	private void polPod(String invoiceNo, Invoice invoice, int count) {

		String pol = "";
		String pod = "";

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.printPort, invoiceNo);

			for (Map<String, Object> row : rows) {
				pol = row.get("POL").toString();
				pod = row.get("POD").toString();

			}

			if (count == 1) {
				invoice.setPol(pol);
				invoice.setPod(pod);
			} else {
				invoice.setPol(null);
				invoice.setPod(null);
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	private String getSailingDate(String invoiceNo) throws SQLException {
		String sailingDate = null;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getSailingDate, invoiceNo);

			for (Map<String, Object> row : rows) {
				sailingDate = row.get("sailingdt").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingDate;

	}

	public String check_payer_For_India_Bank_Details(String invoiceValue) throws Exception {
		String payer_For_India_Bank_Details = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.IndiadubaiRelatedpayer, invoiceValue);

			for (Map<String, Object> row : rows) {
				payer_For_India_Bank_Details = row.get("PAYMENT_COUNTRY").toString();

			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return payer_For_India_Bank_Details;
	}

	public boolean checkbLRelated_payer(String payerid) throws SQLException {
		boolean chk_bl_related = false;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.blRelatedpayer, payerid);

			if (rows.size() > 0) {
				chk_bl_related = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return chk_bl_related;
	}

//	@Override
//	public ArrayList getActivityList(String voyageId) throws CustomException {
//
//		ArrayList activityList = new ArrayList();
//		try {
//
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.sectorActivity, voyageId);
//			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.companyCode, voyageId);
//			if (rows.size() > 0 || rows1.size() > 0) {
//				for (Map<String, Object> row : rows) {
//					activityList.add(row.get("sector_name").toString());
//					activityList.add(row.get("activity_name").toString());
//
//				}
//
//				for (Map<String, Object> row : rows1) {
//					activityList.add(row.get("location").toString());
//				}
//
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return activityList;
//	}

	/*End*/

	private String CheckRaceCargo(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
		
			 
			//code added - 09- 
			
			String sailing_date = "", voyage = "", chkloading = "";
			List<Map<String, Object>> rowsda = jdbcTemplate.queryForList("select voyage_id as voyage ,to_Char(sailing_dt,'DD-MM-YYYY') as sailingDt, loading_id as loadingId from loading_summary where loading_id in  (select loading_no from bill_of_lading_hdr where bl_no = ?)", blno);
			for (Map<String, Object> row : rowsda) {
				sailing_date = String.valueOf(row.get("sailingDt"));
				voyage = String.valueOf(row.get("voyage"));
				chkloading = String.valueOf(row.get("loadingId"));
			}
			String company = getcompcodebysector(voyage) ;
			
			SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");
			Date sdate = sdf.parse(sailing_date);
			Date date = sdf.parse("15-06-2017");
			
			Integer chkSailDate = 0;
			List<Map<String, Object>> rowsCount = jdbcTemplate.queryForList("select count(*) as rowCnt from loading_summary where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') and loading_id =?", chkloading);
			for (Map<String, Object> row : rowsCount) {
				chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
			}
			
			
			
			
			String special="";
		/*	List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getSpecialTerm, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) {
					special = String.valueOf(row.get("SPECIAL"));
			 
				}

			 
					
				}*/
			int count=0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_VOYAGE_DATA, blno);

			for (Map<String, Object> row : rows) {

				if (surcode.equals(SURCHARGE_CODE_OVERWEIGHT)) {
					count = Integer.parseInt(String.valueOf(row.get("countdata")));
			 
				} 
					
				}
			float weight=gettingSlotMessage(blno);

//			if (!quotno.contains("QT") && (pol.equals("INMAA") || pol.equals("INKAT") || pol.equals("INVTZ") || pol.equals("INKRI")) &&
//					(pod.equals("OMSOH") || pod.equals("SAGT") || pod.equals("JCT") || pod.equals("CICT")
//							 || pod.equals("AEJE1") || pod.equals("AEJE2") || pod.equals("AEJE3")) && count>0 && weight>0)
//					
//				 {				
//					
//					
//					
//					HashMap mapObj = new HashMap();
//					List<Map<String, Object>> rows1 = null;
//							
//							if(sectorFlag){
//							
//								rows1 =	jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
//							quotno, pol, pod, surcode,blSector, quotno,surcode);
//								
//							}else{
//								rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
//										quotno, pol, pod, surcode,quotno,surcode);	
//							}
//
//					for (Map<String, Object> row2 : rows1) {
//
//						mapObj.put("D20", row2.get("D20").toString());
//						mapObj.put("D40", row2.get("D40").toString());
//
//					}
//
//					
//						if (mapObj.isEmpty()) {
//							flag = blno;
//						} else {
//							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
//	
//								flag = blno;
//							} else {
//								flag = "pass";
//							}		
//						}
//					
//				}
			 if(!quotno.contains("QT") && (( pod.equals("INMAA")) && company.equals("C0003") && Math.round(gettingSlotMessageINMAA(blno)) > 0) && chkSailDate>0){
					 //|| pol.equals("INMAA") 
				HashMap mapObj = new HashMap();
				List<Map<String, Object>> rows1 = null;
						if(sectorFlag){
							rows1 =	jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
						}else{
							rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
									quotno, pol, pod, surcode,quotno,surcode);	
						}
				for (Map<String, Object> row2 : rows1) {
					mapObj.put("D20", row2.get("D20").toString());
					mapObj.put("D40", row2.get("D40").toString());
				}
				
				if (mapObj.isEmpty()) {
					flag = blno+ ".";
				} else {
					if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
						flag = blno+ ".";
					} else {
						//
						/*if(pod.equals("INMAA") && company.equals("C0003") && Math.round(gettingSlotMessageINMAA(blno)) > 0 && sdate.after(date)){
							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
								flag = blno + ".";
							}else{
								flag = "pass";
							}
						}else{
							flag = "pass";
						}*/
						
						flag = "pass";
					}		
				}
			}

		 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String CheckLumpsum(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			int r20 = 0;
			int r40 = 0;
			
			int oog20 = 0;
			int oog40 = 0;
			int oogSL = 0;
			
			int ri20 = 0;
			int ri40 = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				
				
					oog20 = Integer.parseInt(row.get("OOG20").toString());
					oog40 = Integer.parseInt(row.get("OOG40").toString());
					oogSL = Integer.parseInt(row.get("oog_slot_loss").toString());
					
					if(oogSL > 0){
					
					lumpsumRate = gettingLumpsumRate(quotno,pol, pod, blSector, sectorFlag, oogSL,isIsoBased);			
						
					}
					
					
				


				if (oog20 > 0 || oog40 > 0) {

					if (((oog20 > 0 || oog40 > 0) && lumpsumRate == 0) || (oog20 > 0 && oog40 > 0)) {

						flag = blno;
					} else {
						flag = "pass";
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String CheckBreakBulk(String quotno, String blno, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			int totCont = 0;
			
			float lumpsumRate = 0;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerTEUS, blno);

			for (Map<String, Object> row : rows) {

				totCont = Integer.parseInt(row.get("no_of_teus").toString());

				if (totCont > 0) {

					lumpsumRate = gettingLumpsumRate(quotno, pol, pod, blSector, sectorFlag, totCont,isIsoBased);

				}

				if (totCont > 0 && lumpsumRate>0) {

					flag = "pass";
				} else {
					flag = blno;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private String checkHalfHeight(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;
			
					HashMap mapObj = new HashMap();
					List<Map<String, Object>> rows1 = null;
							
							if(sectorFlag){
							
								rows1 =	jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
							quotno, pol, pod, surcode,blSector, quotno,surcode);
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
											quotno, pol, pod, surcode,blSector, quotno,surcode);
								}
							}else{
								rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
										quotno, pol, pod, surcode,quotno,surcode);	
								if( (rows1==null || rows1.size()==0) && isIsoBased){
									rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
											quotno, pol, pod, surcode,quotno,surcode);
								}
							}

							
					for (Map<String, Object> row2 : rows1) {

						mapObj.put("D20", row2.get("D20").toString());
						mapObj.put("D40", row2.get("D40").toString());

					}

					
						if (mapObj.isEmpty()) {
							flag = blno;
						} else {
							if (Double.valueOf((mapObj.get("D20").toString())).intValue()  == 0) {
	
								flag = blno;
							} else {
								flag = "pass";
							}		
						}
					
			 

		 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}

	/* End */

	private int gettingQuantityNew(String blno, String contid) {
		int quantity = 0;
		ResultSet rs1 = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {
				if(row.get(contid) != null)
				quantity = Integer.parseInt(row.get(contid).toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quantity;
	}
	
	private Float gettingSlotMessage(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			  weight  = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_CONTAINER_WEIGHT, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_CONTAINER_WEIGHT1, new Object[]{blno}, Float.class);
			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}
	
	private Float gettingSlotMessageINMAA(String blno) {
		Float weight = 0.0f;
		ResultSet rs1 = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			  weight  = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_CONTAINER_WEIGHT_INMAA, new Object[]{blno}, Float.class);
			 if(weight ==0){
				   weight  = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_CONTAINER_WEIGHT1_INMAA, new Object[]{blno}, Float.class);
			 }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	private float gettingRateNew(String quotnum, String contType, String pol, String pod, String surid, String blSector, boolean sectorFlag,boolean isIsoBased) {
		float rate = 0;
		float rate1 = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}

		try {
			
			
			List<Map<String, Object>> rows = null; 
					
			if(sectorFlag){
				
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNewSector, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNewSector_Iso, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);
				}	
			}else{
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);	
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew_ISO, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);
				}				
			}

			
			for (Map<String, Object> row : rows) {
				if(row.get(contType) != null){
				rate = Float.parseFloat(row.get(contType).toString());
				int decimalPlace = 2;        
				BigDecimal bd = new BigDecimal(Float.toString(rate));         
				bd = bd.setScale(decimalPlace, BigDecimal.ROUND_HALF_UP);    
//				System.out.println(bd.floatValue());
				rate1 = bd.floatValue();
				
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate1;
	}
	
	
	private float gettingRateNewSlotLoss(String quotnum, String contType, String pol, String pod, String surid, String blSector, boolean sectorFlag,boolean isIsoBased) {
		float rate = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}
		contType = "D20"; 
		try {
			
			
			List<Map<String, Object>> rows = null; 
					
			if(sectorFlag){
				
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNewSector, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNewSector_Iso, quotnum, pol, pod, surid,blSector, quotnum, pol, pod, surid, blSector, quotnum,surid);					
				}	
			}else{
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);	
				if( (rows==null || rows.size()==0) && isIsoBased){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew_ISO, quotnum, pol, pod, surid, quotnum, pol, pod, surid,quotnum,surid);					
				}				
			}

			
			for (Map<String, Object> row : rows) {
				if(row.get(contType) != null){
				rate = Float.parseFloat(row.get(contType).toString());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}
	
	
	
	
	private float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag, int slotLossCount,boolean isIsoBased ) {
		float rate = 0;

		try {
			
			List<Map<String, Object>> rows = null; 
					
			if(sectorFlag){
				
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getLumpSumRateSector, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getLumpSumRateSector_Iso, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);				
				}	
			}else{
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getLumpSumRate, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);	
				if( (rows==null || rows.size()==0) && isIsoBased ){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getLumpSumRate_ISO, slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod);				
				}
			}
			

			for (Map<String, Object> row : rows) {
				if(row.get("lumpsum") != null){
				rate = Float.parseFloat(row.get("lumpsum").toString());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}
	
	

	private HashMap getValueRI20RI40(String blno) {
		HashMap mapp = new HashMap();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.DI20DI40ValueQuery, blno);

			for (Map<String, Object> row : rows) {
				mapp.put("RI20", row.get("RI20").toString());
				mapp.put("RI40", row.get("RI40").toString());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapp;
	}


	private String getSlotStatusView(LoadingSummaryContainerBean objLoadingSummaryBean) {
		boolean flag = false, isMultiStack = false;
		String woStackCount = "", recordCount = "";
		int count = 0, woCount = 0, countStack = 0;
		String stack = "", defaultFlag = "Red";
		List<Map<String, Object>> countValues = null;
		List<Map<String, Object>> stackcountValues = null;
		String query1 = "", query5 = "";
		try {

			recordCount = "select count(*) as count,l.pol,l.pod,l.fpod,l.mlo,l.port_sequence, "
					+ " l.slot_code from loading_summary l inner join loading_summary b on l.voyage_id = b.voyage_id "
					+ " and l.pol = b.pol and l.port_sequence = b.port_sequence and l.pod = b.pod ";

			if (!objLoadingSummaryBean.getFpod().equals("-")) {
				recordCount = recordCount + " and l.fpod = b.fpod ";
			} else {
				recordCount = recordCount + " and l.fpod is null ";
			}

			woStackCount = recordCount;

			if (!objLoadingSummaryBean.getStack().equals("-")) {
				recordCount = recordCount + " and l.STACK_TYPE = b.STACK_TYPE ";
			}else{
				recordCount = recordCount + " and (l.STACK_TYPE is null or l.STACK_TYPE ='') ";
			}

			recordCount = recordCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId()
					+ "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' " + " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' "
					+ " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			woStackCount = woStackCount + " and l.mlo= b.mlo and l.SLOT_code='" + objLoadingSummaryBean.getSlotId()
					+ "' and l.APPROVED_BY is not null  and l.NO_OF_TEUS <> '0' " + " where b.loading_id ='" + objLoadingSummaryBean.getLoadingId() + "' "
					+ " group by l.pol,l.pod,l.fpod,l.mlo,l.port_sequence,l.slot_code  having count(*)>1 ";

			countValues = jdbcTemplate.queryForList(recordCount);
			for (Map<String, Object> rowValue : countValues) {
				count = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}
			stackcountValues = jdbcTemplate.queryForList(woStackCount);
			for (Map<String, Object> rowValue : stackcountValues) {
				woCount = Integer.parseInt(String.valueOf(rowValue.get("count")));
			}

			if (objLoadingSummaryBean.getStack() != null && 
					!objLoadingSummaryBean.getStack().equals("-")) {
				/*if (objLoadingSummaryBean.getStack().contains(",")) {
					isMultiStack = true;
					//stack = objLoadingSummaryBean.getStack().trim().replaceAll(",", "','").replaceAll("\\s", "");
				}*/
				stack = objLoadingSummaryBean.getStack().trim();

				/*String queryStack = "SELECT SUM(coalesce(B.D20,0)+ coalesce(B.D40,0)+ " + " coalesce(B.M20,0) + coalesce(B.M40,0)+ " + " coalesce(B.R20,0)+ coalesce(B.R40,0)+ "
						+ " coalesce(B.OOG20,0)+ coalesce(B.OOG40,0)+ " + " coalesce(B.RI20,0)+  coalesce(B.RI40,0)+ " + " coalesce(B.DI20,0)+ coalesce(B.DI40,0)) as TOT "
						+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN VW_SLOT_INV_FLS_COMPARE B "
						+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
						+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
						+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
						+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " + " and B.STACK_TYPE in ('" + stack
						+ "') where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId()
						+ "' )";

				countStack = jdbcTemplate.queryForInt(queryStack);*/
			}

			// if (isMultiStack) {
			/**
			 * If Multi Stack is True and Count Stack greater Than Zero!
			 */
			/*query1 = " SELECT A.D20, A.D40, " + " A.M20, A.M40, " + " A.R20, A.R40, " + " A.OOG20, A.OOG40, " + " A.RI20, A.RI40, "
					+ " A.DI20, A.DI40, " + " B.S_D20,B.S_D40, " + " B.S_M20,B.S_M40, " + " B.S_R20, B.S_R40, " + " B.S_OOG20,B.S_OOG40, "
					+ " B.S_RI20,B.S_RI40, " + " B.S_DI20,S_DI40 " + " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, "
					+ " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, " + " sum(B.M20) as S_M20, sum(B.M40) as S_M40, "
					+ " sum(B.R20) as S_R20, sum(B.R40) as S_R40, " + " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, "
					+ " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, " + " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " 
					+ " and B.STACK_TYPE in ('" + stack + "') "
					+ " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') "
					+ " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B " + " where A.BL_NO "
					+ " in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') ";

			*//**
			 * If Multi Stack is True and defaultFlag is Red
			 *//*

			query5 = " SELECT A.D20, A.D40, A.M20, A.M40, A.R20, A.R40,  A.OOG20, A.OOG40,  A.RI20, A.RI40, " + " A.DI20, A.DI40, "
					+ " B.S_D20,B.S_D40, " + " B.S_M20,B.S_M40, " + " B.S_R20, B.S_R40, " + " B.S_OOG20,B.S_OOG40, " + " B.S_RI20,B.S_RI40, "
					+ " B.S_DI20,S_DI40 " + " FROM VW_FLS_INV_SLOT_COMPARE_NEW A, " + " (SELECT  sum(B.D20) as S_D20, sum(B.D40) as S_D40, "
					+ " sum(B.M20) as S_M20, sum(B.M40) as S_M40, " + " sum(B.R20) as S_R20, sum(B.R40) as S_R40, "
					+ " sum(B.OOG20) as S_OOG20, sum(B.OOG40) as S_OOG40, " + " sum(B.RI20) as S_RI20,  sum(B.RI40) as S_RI40, "
					+ " sum(B.DI20) as S_DI20, sum(B.DI40) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) " 
					+ " and B.STACK_TYPE in ('" + stack + "') and A.BL_NO = B.BL_NO "
					+ " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') "
					+ " GROUP BY B.MLO_CODE,B.POL,B.POD,B.FPOD,B.VOYAGE,B.POL_SEQ,B.SLOT,B.BL_NO) B " + " where A.BL_NO "
					+ " in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId() + "') ";

			// }
			String query = "SELECT A.D20, A.D40, " + " A.M20, A.M40, " + " A.R20, A.R40, " + " A.OOG20, A.OOG40," + " A.RI20, A.RI40, "
					+ " A.DI20, A.DI40, " + " coalesce(B.D20,0) as S_D20, coalesce(B.D40,0) as S_D40, " + " coalesce(B.M20,0) as S_M20, coalesce(B.M40,0) as S_M40, "
					+ " coalesce(B.R20,0) as S_R20, coalesce(B.R40,0) as S_R40, " + " coalesce(B.OOG20,0) as S_OOG20, coalesce(B.OOG40,0) as S_OOG40, "
					+ " coalesce(B.RI20,0) as S_RI20,  coalesce(B.RI40,0) as S_RI40, " + " coalesce(B.DI20,0) as S_DI20, coalesce(B.DI40,0) as S_DI40 "
					+ " FROM VW_FLS_INV_SLOT_COMPARE_NEW A LEFT OUTER JOIN	VW_SLOT_INV_FLS_COMPARE B "
					+ " on B.MLO_CODE=A.MLO_CODE AND B.VOYAGE=A.VOYAGE_ID AND B.POL=A.POL AND B.POD = A.POD "
					+ " and B.FPOD = (case when A.FPOD is not null then A.FPOD else A.POD end ) "
					+ " and B.POL_SEQ = (case when B.POL_SEQ = '-' then '-' else trim(A.POL_SEQ) end ) "
					+ " and (B.SLOT = A.SLOT_CODE or B.SLOT is null) ";

			String query2 = query;
			query2 = query2 + " and A.BL_NO = B.BL_NO  where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '"
					+ objLoadingSummaryBean.getLoadingId() + "' )";

			if (stack != null && !stack.equals("") && !isMultiStack) {
				query = query + " and B.STACK_TYPE = '" + stack + "' ";
			}else{
				query = query + " and (B.STACK_TYPE is null or B.STACK_TYPE ='') ";	
			}

			if ((count > 1 && countStack == 0) || (stack != null && !stack.equals("") && countStack == 0 && woCount > 1)) {
				query = query + " and A.BL_NO = B.BL_NO ";
			}

			query = query + " where A.BL_NO in (select BL_NO from bill_of_lading_hdr where loading_no = '" + objLoadingSummaryBean.getLoadingId()
					+ "' )";*/

			/*if (defaultFlag.equals("Red")) {
				defaultFlag = getSlotStatusFlag(query2,objLoadingSummaryBean.getLoadingId());
			}

			if (isMultiStack && defaultFlag.equals("Red")) {
				defaultFlag = getSlotStatusFlag(query5,objLoadingSummaryBean.getLoadingId());
			}*/

			if (!stack.isEmpty()) {
				defaultFlag = getSlotStatusFlag(stack,objLoadingSummaryBean.getLoadingId());
			} else {
				defaultFlag = getSlotStatusFlag("",objLoadingSummaryBean.getLoadingId());
			}

			if (defaultFlag.equalsIgnoreCase("Red")) {
				defaultFlag = "RED";
			} else {
				defaultFlag = "GREEN";
			}
			
			
		} catch (Exception e) {
			LOGGER.error("Error in ", e);
		}

		return defaultFlag;
	}

	private String getSlotStatusFlag(String slot,String loadingId) {
		String defaultFlag = "Red";
		if(slot!=null && !slot.isEmpty()){
			slot = slot.replaceAll(",+\\s", ",");
		}
		int lri20 = 0;
		int lri40 = 0;
		int ld20 = 0;
		int ld40 = 0;
		int ldi20 = 0;
		int ldi40 = 0;
		int lmi20 = 0;
		int lmi40 = 0;
		int lr20 = 0;
		int lr40 = 0;
		int loog20 = 0;
		int loog40 = 0;
		int lm20 = 0;
		int lm40 = 0;
		double lweight=0;
		
		int lim5120 = 0;
		int lim5140 = 0;
		int lflexi20 = 0;
		int lflexi40 = 0;

		int sri20 = 0;
		int sri40 = 0;
		int sd20 = 0;
		int sd40 = 0;
		int sdi20 = 0;
		int sdi40 = 0;
		int smi20 = 0;
		int smi40 = 0;
		int sr20 = 0;
		int sr40 = 0;
		int soog20 = 0;
		int soog40 = 0;
		int sm20 = 0;
		int sm40 = 0;
		
		int sim5120 = 0;
		int sim5140 = 0;
		int sflexi20 = 0;
		int sflexi40 = 0;
		double sweight = 0;

		int vri20 = 0;
		int vri40 = 0;
		int vd20 = 0;
		int vd40 = 0;
		int vdi20 = 0;
		int vdi40 = 0;
		int vmi20 = 0;
		int vmi40 = 0;
		int vr20 = 0;
		int vr40 = 0;
		int voog20 = 0;
		int voog40 = 0;
		int vm20 = 0;
		int vm40 = 0;
		
		int vim5120 = 0;
		int vim5140 = 0;
		int vflexi20 = 0;
		int vflexi40 = 0;
		double vweight = 0;
		
		String special="";
		String query="";
		List<Map<String, Object>> rows=new ArrayList<>();
		try {
			///////weight based variance checked only for slot swap and dead freight activity type voyages/////
			String voyageActivity = getVoyageActivity(loadingId);
			////////////////
			
			try{
				special=jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_SPECIAL,new Object[]{loadingId},String.class);
			}catch(EmptyResultDataAccessException e){
				
			}
			int blCount = jdbcTemplate.queryForInt(PcsInvoiceGenerateQuery.check_BL_Exist_in_slot,new Object[]{loadingId});
			if(!slot.isEmpty()){
				if(blCount > 0){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
				}else{
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT,new Object[]{loadingId,slot});	
				}
			}else{
				if(blCount > 0){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.VW_LOADING_SLOT_WITH_SLOT_BL,new Object[]{loadingId});
				}else{
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.VW_LOADING_SLOT_WITH_OUT_SLOT,new Object[]{loadingId});	
				}
			}
			
			if (rows.size() == 1) {
				boolean isInvoicedSlotMsg=jdbcTemplate.queryForObject("select case when count(*)>0 then true else false end from slot_msg_dtl "
						+ " where null_or_empty(status)=false and slot_msg_dtl_id  in(select unnest(string_to_array(?, ',')))",new Object[]{String.valueOf(rows.get(0).get("sltmsgdtlid"))},Boolean.class);
				if(isInvoicedSlotMsg==false){
					for (Map<String, Object> rowsToItearte : rows) {


						lm20 = Integer.parseInt(String.valueOf(rowsToItearte.get("M20")));
						lm40 = Integer.parseInt(String.valueOf(rowsToItearte.get("M40")));

						lr20 = Integer.parseInt(String.valueOf(rowsToItearte.get("R20")));
						lr40 = Integer.parseInt(String.valueOf(rowsToItearte.get("R40")));

						loog20 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG20")));
						loog40 = Integer.parseInt(String.valueOf(rowsToItearte.get("OOG40")));
						
						ld20 = Integer.parseInt(String.valueOf(rowsToItearte.get("D20")));
						ld40 = Integer.parseInt(String.valueOf(rowsToItearte.get("D40")));
						
						/*if(CommonUtil.returnEmptyForNull(special).equalsIgnoreCase("Nil Slot Loss")){
							ld20+=loog20;
							ld40+=loog40;
							loog20=0;
							loog40=0;
						}*/

						lri20 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI20")));
						lri40 = Integer.parseInt(String.valueOf(rowsToItearte.get("RI40")));

						ldi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI20")));
						ldi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("DI40")));
						
						lmi20 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI20")));
						lmi40 = Integer.parseInt(String.valueOf(rowsToItearte.get("MI40")));
						lweight = Double.parseDouble(String.valueOf(rowsToItearte.get("weight")));
						
						lim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_20"))));
						lim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("IM51_40"))));
						lflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_20"))));
						lflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("FLEXI_40"))));
						

						sd20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D20"))));
						sd40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_D40"))));

						sm20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M20"))));
						sm40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_M40"))));

						sr20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R20"))));
						sr40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_R40"))));

						soog20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG20"))));
						soog40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_OOG40"))));

						sri20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI20"))));
						sri40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_RI40"))));

						sdi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI20"))));
						sdi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_DI40"))));
						
						smi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI20"))));
						smi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_MI40"))));					
						
						sim5120 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_20"))));
						sim5140 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_IM51_40"))));
						sflexi20 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_20"))));
						sflexi40 = Integer.parseInt(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rowsToItearte.get("S_FLEXI_40"))));
						sweight = Double.parseDouble(String.valueOf(rowsToItearte.get("s_weight")));

						vd20 = ld20 - sd20;
						vd40 = ld40 - sd40;
						vdi20 = ldi20 - sdi20;
						vdi40 = ldi40 - sdi40;
						
						vmi20 = lmi20 - smi20;
						vmi40 = lmi40 - smi40;
						
						vr20 = lr20 - sr20;
						vr40 = lr40 - sr40;
						voog20 = loog20 - soog20;
						voog40 = loog40 - soog40;
						vm20 = lm20 - sm20;
						vm40 = lm40 - sm40;
						vri20 = lri20 - sri20;
						vri40 = lri40 - sri40;
						
						vim5120 = lim5120 - sim5120;
						vim5140 = lim5140 - sim5140;
						vflexi20 = lflexi20 - sflexi20;
						vflexi40 = lflexi40 - sflexi40;
						if(voyageActivity.toUpperCase().matches("A0004|A0009")){
							vweight = lweight - sweight;
						}else{
							vweight = 0.0;
						}
						

						if (vd20 != 0 || vd40 != 0 || vdi20 != 0 || vdi40 != 0 || vmi20 != 0 || vmi40 != 0 || vr20 != 0 || vr40 != 0 || voog20 != 0 || voog40 != 0 || vm20 != 0
								|| vm40 != 0 || vri20 != 0 || vri40 != 0
								|| vim5120 != 0 || vim5140 != 0 || vflexi20 != 0 || vflexi40 != 0 || !(vweight>-2 && vweight<2) ) {

							defaultFlag = "Red";

						} else {

							defaultFlag = "GREEN";
						}
					}
				}
			}
			if (rows.size() > 1) {
				defaultFlag = "Red";
			}

		} catch (Exception e) {
			LOGGER.error("Error in ", e);
		}
		return defaultFlag;
	}

	public LoadingSummaryContainerBean valuesLoadBean(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO,lo.book_dtl_id, "
				+ " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
				+ " lo.SUBSLOT from loading_summary lo , BILL_OF_LADING_HDR bl where bl.loading_no=lo.LOADING_ID and bl.bl_no = '" + blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));
				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));

				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
				objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("book_dtl_id"))));
				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);

			}

		}
		return objLoadingSummaryBean;

	}
	
	private String getPhcPayer(String quotationNo, String pol, String pod,boolean isIsoBased) throws SQLException {
		
		ArrayList surchargeList = new ArrayList();
		String phcPayer = "";
		
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_PHC_PAYER_MISMATCH, quotationNo, pol, pod);

			if( (rows==null || rows.size()==0) && isIsoBased){
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_PHC_PAYER_MISMATCH_ISO, quotationNo, pol, pod);	
			}
			 
			for (Map<String, Object> row : rows) {

				if(row.get("phc_payer") != null)
				phcPayer = row.get("phc_payer").toString();		
							
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return phcPayer;
	}
	
	
	private ArrayList surchargeListWithoutThc(String quotationNo, String pol, String pod, String blSector, boolean sectorFlag,boolean isIsoBased) throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {
			
			

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			List<Map<String, Object>> rows = null;
					
			if(sectorFlag){		
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surchargeWithoutThcSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo,pol,pod,quotationNo,pol,pod);
			if( (rows==null || rows.size()==0) && isIsoBased){
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surchargeWithoutThcSector_Iso, quotationNo, pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo,pol,pod,quotationNo,pol,pod);	
			}
			}else{
			rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surchargeWithoutThc, quotationNo, pol, pod, quotationNo, pol,
						pod,quotationNo,pol,pod,quotationNo,pol,pod);	
			if( (rows==null || rows.size()==0) && isIsoBased){
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.surchargeWithoutThc_Iso, quotationNo, pol, pod, quotationNo, pol,
						pod,quotationNo,pol,pod,quotationNo,pol,pod);	
			}
			}

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("surcharge_id").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}
	
	
	 public String generateJournalNumber(String sCompanyCode) {

		  String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
		  String sCurrentYear = String.valueOf(Calendar.getInstance().get(
	  				Calendar.YEAR));
	  		sCurrentYear = sCurrentYear.substring(2);
	  	
	  		String AUTO_GEN_PG_JOURNAL_NO_SIN =  "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end  JOURNAL_NO  from  ( "
	  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,8,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";


	  		String AUTO_GEN_PG_JOURNAL_NO = "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end  JOURNAL_NO  from  ( "
	  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,6,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";

		  
		  String sLocnName="";
		  String journalNo = "";
		  try{
//			  System.out.println(sCompanyCode);
			 
			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_LOCATION_WITH_COMPANY_ID,new Object[]{sCompanyCode});

			for(Map<String, Object> rs1:rows1){
				sLocnName = String.valueOf(rs1.get("LOCATION"));
			}
			
			
			  sLocnName = sLocnName.substring(0, 2);



		  String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo=""; 

		   if (!sLocnName.equalsIgnoreCase("DU")) {
		    sJVYearWithLike = sLocnName+"MJVT" + sCurrentYear + "%";
		    sJVLocn = sLocnName+"MJVT";
		    sJVYear = sLocnName+"MJVT" + sCurrentYear;
		    sJVstartingNo = sLocnName+"MJVT" + sCurrentYear+"00001";

		   
			
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO_SIN,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

			for(Map<String, Object> rs1:rows2){
				journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
			}
			
			

		   } else {
		    sJVYearWithLike = "MJVT" + sCurrentYear + "%";
		    sJVYear = "MJVT" + sCurrentYear;
		    sJVLocn = "MJVT";
		    sJVstartingNo = "MJVT" + sCurrentYear+"00001";


		 
		    
		    List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

			for(Map<String, Object> rs1:rows2){
				journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
			}
			
	 
		 

		   }

		  } catch (Exception e) {
			  e.printStackTrace();
		  }
		  return journalNo;
		 }
		 public String getRefernceNo(String sCompanyCode, String journalNumber)   {
			   String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			   sCurrentYear = sCurrentYear.substring(2);
			  String refno = "";
			  String GET_OWNERS_COMPANY = "select company_code from owners_company";

				String GET_REF_NO_FEEDER = "select replace( 'MJVT'||" + sCurrentYear+" || to_char(COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT%" + sCurrentYear+"'";


				String GET_REF_NO_OWNERS ="select replace( 'OJVT'||" + sCurrentYear+" || to_char( COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT%" + sCurrentYear+"'";

		  try{
			  List<String> lOwnersCompany = new ArrayList<>();
		
		  
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_OWNERS_COMPANY);

			for(Map<String, Object> rowVale:rows1){
				  lOwnersCompany.add(String.valueOf(rowVale.get("COMPANY_CODE")));
			}



		  if ("C0001".equalsIgnoreCase(sCompanyCode) || "C0028".equalsIgnoreCase(sCompanyCode)) {			   

				rows1 = jdbcTemplate.queryForList(GET_REF_NO_FEEDER);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				

		  } else if (lOwnersCompany.contains(sCompanyCode)) {
			 
				
				rows1 = jdbcTemplate.queryForList(GET_REF_NO_OWNERS);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				
		  } else {
		   refno = journalNumber;
		  }
		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  return refno;
		 }
		 
		 public String generateJournalNumberCost(String sCompanyCode) {

			  String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
			  String sCurrentYear = String.valueOf(Calendar.getInstance().get(
		  				Calendar.YEAR));
		  		sCurrentYear = sCurrentYear.substring(2);
		  	
		  		String AUTO_GEN_PG_JOURNAL_NO_SIN =  "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end JOURNAL_NO  from  ( "
		  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,9,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";


		  		String AUTO_GEN_PG_JOURNAL_NO = "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end JOURNAL_NO  from  ( "
		  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,7,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";

			  
			  String sLocnName="";
			  String journalNo = "";
			  try{
//				  System.out.println(sCompanyCode);
				 
				
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_LOCATION_WITH_COMPANY_ID,new Object[]{sCompanyCode});

				for(Map<String, Object> rs1:rows1){
					sLocnName = String.valueOf(rs1.get("LOCATION"));
				}
				
				
				  sLocnName = sLocnName.substring(0, 2);



			  String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo=""; 

			   if (!sLocnName.equalsIgnoreCase("DU")) {
			    sJVYearWithLike = sLocnName+"MJVTS" + sCurrentYear + "%";
			    sJVLocn = sLocnName+"MJVTS";
			    sJVYear = sLocnName+"MJVTS" + sCurrentYear;
			    sJVstartingNo = sLocnName+"MJVTS" + sCurrentYear+"00001";

			   
				
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO_SIN,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

				for(Map<String, Object> rs1:rows2){
					journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
				}
				
				

			   } else {
			    sJVYearWithLike = "JVTS" + sCurrentYear + "%";
			    sJVYear = "JVTS" + sCurrentYear;
			    sJVLocn = "JVTS";
			    sJVstartingNo = "JVTS" + sCurrentYear+"00001";


			 
			    
			    List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

				for(Map<String, Object> rs1:rows2){
					journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
				}
				
		 
			 

			   }

			  } catch (Exception e) {
				  e.printStackTrace();
			  }
			  return journalNo;
			 }
		 public void revenuedata(String invoiceNo){
			 jdbcTemplate.update("insert into revenuposting_invoice(invoice_no,created_date) values (?,now())",new Object[]{invoiceNo});
		 }
		 public String getRefernceNoCost(String sCompanyCode, String journalNumber)   {
			   String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			   sCurrentYear = sCurrentYear.substring(2);
			  String refno = "";
			  String GET_OWNERS_COMPANY = "select company_code from owners_company";

				String GET_REF_NO_FEEDER = "select replace( 'MJVTS'||" + sCurrentYear+" || to_char(COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT%" + sCurrentYear+"'";


				String GET_REF_NO_OWNERS ="select replace( 'OJVT'||" + sCurrentYear+" || to_char( COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT%" + sCurrentYear+"'";

		  try{
			  List<String> lOwnersCompany = new ArrayList<>();
		
		  
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_OWNERS_COMPANY);

			for(Map<String, Object> rowVale:rows1){
				  lOwnersCompany.add(String.valueOf(rowVale.get("COMPANY_CODE")));
			}



		  if ("C0001".equalsIgnoreCase(sCompanyCode) || "C0028".equalsIgnoreCase(sCompanyCode)) {			   

				rows1 = jdbcTemplate.queryForList(GET_REF_NO_FEEDER);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				

		  } else if (lOwnersCompany.contains(sCompanyCode)) {
			 
				
				rows1 = jdbcTemplate.queryForList(GET_REF_NO_OWNERS);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				
		  } else {
		   refno = journalNumber;
		  }
		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  return refno;
		 }
		 
		 
	private void stackUsageAndTransDischarg(String submitBlno) {
		String bookDtl="";
		int existcount=0;
		try{
			int count=jdbcTemplate.queryForInt(PcsInvoiceGenerateQuery.CHECK_STACK_USAGE_PRMOC_EXIST,new Object[]{submitBlno});
			if(count > 0){
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_BOOK_DTL_ID,submitBlno);
				if(rows1.size() > 0){
					for(Map<String, Object> rowVale:rows1){
						bookDtl=CommonExcelUtils.checkEmptyString(String.valueOf(rowVale.get("BOOK_DTL_ID")));
						
					}
					if(!bookDtl.equals("")){
							String blExistQuery=" select count(*) from stack_usage  "
					                    +" inner join (select distinct book_dtl_id,stack_usage_id from trans_discharge_load where book_dtl_id !='' and  book_dtl_id is not null ) " 
					                    +" tdl on tdl.stack_usage_id=stack_usage.stack_usage_id  "
					                    +" left join loading_summary on loading_summary.book_dtl_id =tdl.book_dtl_id "
					                    +" where tdl.book_dtl_id='"+bookDtl+"'";
							existcount=jdbcTemplate.queryForInt(blExistQuery);
							
							if(existcount == 0){
							
							String stackUsageid = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_STACK_USAGE_ID,String.class);

							String insertStackUsageQuery=" INSERT INTO stack_usage (STACK_USAGE_ID,customer, voyage_name, ex_voyage_name, d20, d40, " 
			                        +" d45, m20, m40, m45, imco_20, "
			                        +" imco_40, r20, r40, ri40, ri20, oog20, oog40, pol, pod, fpod, created_by, created_dt,discharge_dt) "
			                        +" select  '"+stackUsageid+"',lo.mlo,lo.voyage_id,lo.exvoyage,d20, d40, "
			                        +" d45, m20, m40, m45, (di20 + mi20), (di40 + mi40), r20, r40, ri40, ri20, oog20, oog40, lo.pol, lo.pod, lo.fpod,lo.created_by,NOW(),(select eta from voyage_port vp where  vp.voyage_id=lo.voyage_id and from_port_id=lo.pol and vp.port_sequence::int=lo.port_sequence::int ) as eta from loading_summary lo "  
			                        +" inner join bill_of_lading_hdr bl on lo.loading_id=bl.loading_no  "
			                        +" where  lo.book_dtl_id not  in  (select distinct tdl.book_dtl_id  from stack_usage "
			                        +" inner join (select distinct book_dtl_id,stack_usage_id from trans_discharge_load where book_dtl_id !='' and  book_dtl_id is not null ) "
			                        +" tdl on tdl.stack_usage_id=stack_usage.stack_usage_id "
			                        +" left join loading_summary on loading_summary.book_dtl_id =tdl.book_dtl_id ) and lo.book_dtl_id='"+bookDtl+"'";
							
							jdbcTemplate.update(insertStackUsageQuery);
							
							
							 String trans_discharge_load =" INSERT INTO trans_discharge_load( "
			       					+ "			 curr_vessel,curr_voyage, container_no, check_digit,designation,shipment_term, stack_usage, "
			       					+ "			 mlo,line_Code,size_type,book_dtl_id,stack_usage_id ) "
			       					+ "			  ( select smh.vessel_id,lo.voyage_id, "
			       					+ "	left(container_no, length(container_no)-1) as containerno,right(container_no, length(container_no)- (length(container_no)-1)) as checkDigit, " 
			       					+ " case when lower(contr_type) ='full' then 'T/S' else contr_type end as ctype,'CYFO' ,'Y',lo.mlo,lo.stack_type,slot_size,lo.book_dtl_id,'"+stackUsageid+"' from slot_msg_hdr smh " 
			       					+ " inner join slot_msg_dtl smd on smh.slot_msg_id=smd.slot_msg_id "
			       					+ " inner join loading_summary lo on smh.VOYAGE_NO=lo.voyage_id "
			       					+ " and smd.pol=lo.pol and smd.pod=lo.pod and smd.pol_Seq=lo.port_Sequence and smd.MLO_CODE=lo.mlo " 
			       					+ " and smd.fpod=lo.fpod and smd.slot=lo.slot_code and smd.STACK_TYPE = lo.stack_type  "
			       					+ " inner join bill_of_lading_hdr bl on lo.loading_id=bl.loading_no  "
			       					+ " where bl.bl_no in (select bl.bl_no from loading_summary lo inner join bill_of_lading_hdr bl on lo.loading_id=bl.loading_no where  shipment='CY/FO' " 
			       					+ " AND lower(SPECIAL)='stack usage' and lower(stack_type)='prmoc' and lo.book_dtl_id ='"+bookDtl+"') "
			       					+ " and lo.book_dtl_id not  in "
			       					+ " (select distinct book_dtl_id from trans_discharge_load where book_dtl_id !='' and  book_dtl_id is not null) ) ";
							 
							 jdbcTemplate.update(trans_discharge_load);
						}
						
					}
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private String checkIMCOTHCRateNew(InvoiceGenerateResultBean invoiceGenVal,boolean isIsoBased) {

		String SURCHARGE_CODE_IMCO_THC = AccountsConstants.SURCHARGE_CODE_IMCO_THC;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;

		String flag = "";
		String msg = null;

		int di20 = 0;
		int di40 = 0;

		int mi20 = 0;
		int mi40 = 0;

		int ri20 = 0;
		int ri40 = 0;

		int im20 = 0;
		int im40 = 0;

		int flexi20 = 0;
		int flexi40 = 0;
		
				
		int oogi20 = 0;
		int oogi40 = 0;

		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList DI20DI40List = getDI20DI40(invoiceGenVal.getSubmitBlno());
			if (!DI20DI40List.isEmpty()) {

				di20 = Integer.parseInt(DI20DI40List.get(0).toString());
				di40 = Integer.parseInt(DI20DI40List.get(1).toString());

				mi20 = Integer.parseInt(DI20DI40List.get(2).toString());
				mi40 = Integer.parseInt(DI20DI40List.get(3).toString());

				ri20 = Integer.parseInt(DI20DI40List.get(6).toString());
				ri40 = Integer.parseInt(DI20DI40List.get(7).toString());

				im20 = Integer.parseInt(DI20DI40List.get(8).toString());
				im40 = Integer.parseInt(DI20DI40List.get(9).toString());
				
				flexi20 = Integer.parseInt(DI20DI40List.get(4).toString());
				flexi40 = Integer.parseInt(DI20DI40List.get(10).toString());
				
				oogi20 = Integer.parseInt(DI20DI40List.get(14).toString());
				
				oogi40 = Integer.parseInt(DI20DI40List.get(15).toString());
				
				
				
			}
			

			if (di20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);

					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;

				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM20Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}


				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (ri20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi20 > 0 && !"no".equals(flag)) {
				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD20New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}

			if (di40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (mi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40RateSector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40RateSector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40Rate, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);	
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoM40Rate_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if (ri40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			if (oogi40 > 0 && !"no".equals(flag)) {

				List<Map<String, Object>> rows;
				
				if(invoiceGenVal.isSectorFlag()){
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40Sector_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC,invoiceGenVal.getBlSector());
					}
				}else{
					
					rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New, invoiceGenVal.getSubmitQuotationNo(),
							invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					if( (rows==null || rows.size()==0) && isIsoBased){
						rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getImcoD40New_Iso, invoiceGenVal.getSubmitQuotationNo(),
								invoiceGenVal.getSubmitQuotationNo(), invoiceGenVal.getSubmitPol(), invoiceGenVal.getSubmitPod(), SURCHARGE_CODE_IMCO_THC);
					}
				}



				if (rows.size() > 0) {
					flag = "yes";
				} else {
					flag = "no";
				}

			}
			
			
			if ("no".equals(flag)) {
				msg = invoiceGenVal.getSubmitBlno();
			} else {
				msg = "NoNeed";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return msg;
	}
	
	
	/*GST*/
	
//	private void insertGSTForInvoice(InvoiceGenerationList listinvoice, String voyage) throws SQLException {
//
//		try {
//
//			//String kkTaxFlag = "N";
//			
//			//kkTaxFlag = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_KK_TAX_FLAG,new Object[]{invoiceDate},String.class);
//			
//			double totLocal = 0;
//			double totUSD = 0;
//
//			String invoiceNumber = listinvoice.getInvoiceNumber();
//
//			double totalAmountUsd = Double.parseDouble(listinvoice.getInvoiceAmount());
//			double finaltotalWithExrateTotal = Double.parseDouble(listinvoice.getExRate())* totalAmountUsd;
//			
//			//double finaltotalWithExrate = (finaltotalWithExrateTotal * 100)/104.35;
//			double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * totalAmountUsd;
//
//			float serviceTaxUSD = Float.parseFloat(fractionTruncating((Float.parseFloat(listinvoice.getInvoiceAmount()) * 6) / 100));
//			
//			float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 6) / 100))));
//			
//			ArrayList InvTaxlist = new ArrayList();
//			InvoiceServiceTAX invTax = new InvoiceServiceTAX();
//			invTax.setInvTaxAC("10090011");
//			invTax.setInvTaxLocal(serviceTaxL);
//			invTax.setInvTaxUSD(serviceTaxUSD);
//			InvTaxlist.add(invTax);
//
//			
//			int slno = listinvoice.getSlNo();
//			String accountHead = getAccountHead(listinvoice.getSubmitPayer());
//			
//			Iterator ite = InvTaxlist.iterator();
//			while (ite.hasNext()) {
//				InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();
//				
//
//				int cnt = jdbcTemplate.update(PcsInvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, invtax2.getInvTaxAC(), String.valueOf(listinvoice.getExRate()),
//						invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal());
//				++slno;
//				
//				callGLHeader(listinvoice, (float) invtax2.getInvTaxUSD(), accountHead, listinvoice.getCompanyCode(), false);
//
//				// here store the amt on general ledger
//				
//			}//insertGSTForInvoice
//
//			totUSD = totalAmountUsd + serviceTaxUSD ;
//			totLocal = Double.parseDouble(listinvoice.getExRate()) * totUSD;
//			
//			//general ledger
//			jdbcTemplate.update(PcsInvoiceGenerateQuery.UPDATE_INVOICE_HDR, invoiceNumber, invoiceNumber, invoiceNumber);
//			
//			//04-02-2017
//			jdbcTemplate.update(PcsInvoiceGenerateQuery.UPDATE_LEDGER_DTLS, listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),listinvoice.getSectorCode(), listinvoice.getInvoiceNumber());
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	/*Service Tax*/
	
//	private void insertServiceTax(InvoiceGenerationList listinvoice, String voyage) throws SQLException {
//
//		try {
//
//			//String kkTaxFlag = "N";
//			
//			//kkTaxFlag = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_KK_TAX_FLAG,new Object[]{invoiceDate},String.class);
//			
//			double totLocal = 0;
//			double totUSD = 0;
//
//			String invoiceNumber = listinvoice.getInvoiceNumber();
//
//			double totalAmountUsd = Double.parseDouble(listinvoice.getInvoiceAmount());
//			double finaltotalWithExrateTotal = Double.parseDouble(listinvoice.getExRate())* totalAmountUsd;
//			
//			//double finaltotalWithExrate = (finaltotalWithExrateTotal * 100)/104.35;
//			double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * totalAmountUsd;
//
//			float serviceTaxUSD = Float.parseFloat(fractionTruncating((Float.parseFloat(listinvoice.getInvoiceAmount()) * Float.parseFloat("4.20")) / 100));
//			float serviceTaxL = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 4.20) / 100))));
//			
//			float serviceTaxUSD1 = Float.parseFloat(fractionTruncating((Float.parseFloat(listinvoice.getInvoiceAmount()) * Float.parseFloat("0.15")) / 100));
//			float serviceTaxL1 = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 0.15) / 100))));
//			
//			float serviceTaxUSD2 = Float.parseFloat(fractionTruncating((Float.parseFloat(listinvoice.getInvoiceAmount()) * Float.parseFloat("0.15")) / 100));
//			float serviceTaxL2 = Float.parseFloat(fractionTruncating(Float.parseFloat(Double.toString((finaltotalWithExrate * 0.15) / 100))));
//			
//	
//			
//			
//			ArrayList InvTaxlist = new ArrayList();
//			
//			InvoiceServiceTAX invTax = new InvoiceServiceTAX();
//			invTax.setInvTaxAC("20020011");
//			invTax.setInvTaxLocal(serviceTaxL);
//			invTax.setInvTaxUSD(serviceTaxUSD);
//			InvTaxlist.add(invTax);
//			
//			InvoiceServiceTAX invTax1 = new InvoiceServiceTAX();
//			invTax1.setInvTaxAC("20020021");
//			invTax1.setInvTaxLocal(serviceTaxL1);
//			invTax1.setInvTaxUSD(serviceTaxUSD1);
//			InvTaxlist.add(invTax1);
//			
//			InvoiceServiceTAX invTax2 = new InvoiceServiceTAX();
//			invTax2.setInvTaxAC("20020022");
//			invTax2.setInvTaxLocal(serviceTaxL2);
//			invTax2.setInvTaxUSD(serviceTaxUSD2);
//			InvTaxlist.add(invTax2);
//
//			
//			int slno = listinvoice.getSlNo();
//			String accountHead = getAccountHead(listinvoice.getSubmitPayer());
//			
//			Iterator ite = InvTaxlist.iterator();
//			while (ite.hasNext()) {
//				InvoiceServiceTAX invtax2 = (InvoiceServiceTAX) ite.next();
//				
//
//				int cnt = jdbcTemplate.update(PcsInvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, invtax2.getInvTaxAC(), String.valueOf(listinvoice.getExRate()),
//						invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal());
//				++slno;
//				
//				callGLHeader(listinvoice, (float) invtax2.getInvTaxUSD(), accountHead, listinvoice.getCompanyCode(), false);
//
//				// here store the amt on general ledger
//				
//			}//insertServiceTax
//
//			totUSD = totalAmountUsd + serviceTaxUSD ;
//			totLocal = Double.parseDouble(listinvoice.getExRate()) * totUSD;
//			
//			//general ledger
//			jdbcTemplate.update(PcsInvoiceGenerateQuery.UPDATE_INVOICE_HDR, invoiceNumber, invoiceNumber, invoiceNumber);
//			
//			//04-02-2017
//			jdbcTemplate.update(PcsInvoiceGenerateQuery.UPDATE_LEDGER_DTLS, listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(), listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),listinvoice.getSectorCode(), listinvoice.getInvoiceNumber());
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
	
	
	private ArrayList  gettingQuantity (String blno) {
		int quantity = 0;
		ArrayList vallist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				vallist.add(row.get("m20").toString());
				vallist.add(row.get("m40").toString());
				vallist.add(row.get("m45").toString());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vallist;
	}
	
	private String CheckMTRate(String quotno, String blno, String pol, String pod,String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		
		ArrayList oflist = new ArrayList();

		try {

			int m20 = 0;
			int m40 = 0;
			int m45 = 0;

			int totCount = 0;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.containerQtyNew, blno);

			for (Map<String, Object> row : rows) {

				m20 = Integer.parseInt(row.get("M20").toString());
				m40 = Integer.parseInt(row.get("M40").toString());
				m45 = Integer.parseInt(row.get("M45").toString());

				if ((m20 + m40 +m45) > 0 ) {
				HashMap mapObj = new HashMap();
				
				List<Map<String, Object>> rows1 = null;
				
				if(sectorFlag){
						
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector, quotno, pol, pod, surcode,blSector,
						quotno, pol, pod, surcode,blSector, quotno,surcode);
					if( (rows1==null || rows1.size()==0 )&& isIsoBased){
						rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesSector_Iso, quotno, pol, pod, surcode,blSector,
								quotno, pol, pod, surcode,blSector, quotno,surcode);
					}	
				}else{
					
					rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew, quotno, pol, pod, surcode,
					quotno, pol, pod, surcode,quotno,surcode);
					if( (rows1==null || rows1.size()==0 )&& isIsoBased){
						rows1 = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.quoteChargesNew_ISO, quotno, pol, pod, surcode,
								quotno, pol, pod, surcode,quotno,surcode);
					}					
				}

				for (Map<String, Object> row2 : rows1) {

					mapObj.put("M20", row2.get("M20").toString());
					mapObj.put("M40", row2.get("M40").toString());
					mapObj.put("M45", row2.get("M45").toString());

				}

				if (mapObj.isEmpty()) {
					flag = blno;
				} else {
					if ((m20 > 0 && Double.valueOf((mapObj.get("M20").toString())).intValue() == 0)
							|| (m40 > 0 && Double.valueOf((mapObj.get("M40").toString())).intValue() == 0)
							|| (m45 > 0 && Double.valueOf((mapObj.get("M45").toString())).intValue()== 0)

					) {
						flag = blno;
					} else {
						flag = "pass";
					}

				}
			}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	private void GIGenrate(String payer, InvoiceGenerationList listinvoice, String currentdate, String loadmlo, String loadpol, String loadpod, String loadfpod,
			String voyage, String sector, int unit20, int unit40, List<GeneralInvoiceDetailBean> giDtlList,String userId,String currency,Double exRate,String mode,String sub) {
		try{
		String accmt_monitor_payer = getAccountHead(payer);
		GeneralInvoiceBean giHdrBean=new GeneralInvoiceBean();
		giHdrBean.setBlRelated("True");
		giHdrBean.setInvoiceDate(currentdate);
		giHdrBean.setQuotationNumber(listinvoice.getQuotationNo());
		giHdrBean.setCustomerName(loadmlo);
		giHdrBean.setSubject(sub);
		giHdrBean.setCurrencyName(currency);
		giHdrBean.setExchangeRate(exRate+"");			
		giHdrBean.setVoyage(voyage);
		giHdrBean.setServiceName(sector);		 
		giHdrBean.setMloName(accmt_monitor_payer);
		giHdrBean.setVesselName(listinvoice.getSubmitVesselName());
		giHdrBean.setPol(loadpol); 
		giHdrBean.setPod(loadpod);
		giHdrBean.setFpod(loadfpod);
		giHdrBean.setUnit20(unit20); 
		giHdrBean.setUnit40(unit40);
//		String companyCode = "";
//		List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getcompanycode_by_voyage, voyage);
//		for (Map<String, Object> row : rows) {
//			companyCode = row.get("company_wise").toString();
//		}
		if(listinvoice.getSectorCode().equals("CSC")){
			giHdrBean.setCompanyCode("C0028");
		}else{
			giHdrBean.setCompanyCode("C0001");			
		}
		giHdrBean.setBl(listinvoice.getSubmitBlno());
		giHdrBean.setGIDtl(giDtlList);
		objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean,userId,mode);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String CheckOOGSurchargeAvail(String quotno, String blno, String pol, String pod, String surcode,String blSector, boolean sectorFlag,boolean isIsoBased) {
		int quantity = 0;
		int rate = 0;
		String flag = "pass";
		ArrayList oflist = new ArrayList();

		try {
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_OOG_SRCH_LIST, quotno,pol,pod);

			if( (rows==null || rows.size()==0) && isIsoBased){
				rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.GET_OOG_SRCH_LIST_ISO, quotno,pol,pod);
			}
			if(rows==null || rows.size()==0){
				flag = "fail";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return flag;
	}
	
	
	
	
	private String getVoyageActivity(String loadingId ) {
		String activity = new String();
		try{
			activity = jdbcTemplate.queryForObject(PcsInvoiceGenerateQuery.GET_VOYAGE_ACTIVITY, String.class,loadingId);
		}catch(Exception e){
			e.printStackTrace();
		}
		return activity;
	}
	
	public boolean checkRateForDiscount(float rate, String surId, String qtnNo, String pol, String pod){
		boolean isDiscount = false;
		////// /// qtnNo param included for future purpose/////
//		For BAF discount exactly rate is -1...BAF. for baf null is -999
//		Jebel ali to Sharjah vv
//		Jebel ali to Khalifa vv
//		Jebel ali to Ajman vv
//		Jebel ali to Umm al Quwain vv
//		Khalifa to Ajman vv
//		Khalifa to Sharjah vv
		try{
			if(rate>0){
				isDiscount = true;
			} else{
				if(rate==-999){
					/////considered as null value for invoicing///
					isDiscount = false;
				} else if(surId.equals("SC0011") && rate!=-1 && rate !=0){
					isDiscount = true;
				} else if(surId.equals("SC0011") && rate==-1 && rate !=0 ){
					isDiscount = true;
				} else{
					isDiscount = false;
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return isDiscount;
	}
	
	@Override
	public String getcompcodebyVoyage(String submitVoyageId) throws CustomException {
		String companyCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PcsInvoiceGenerateQuery.getcompanycode_by_voyage, submitVoyageId);
			for (Map<String, Object> row : rows) {
				companyCode = row.get("company_wise").toString();
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		return companyCode;
	}
	
}