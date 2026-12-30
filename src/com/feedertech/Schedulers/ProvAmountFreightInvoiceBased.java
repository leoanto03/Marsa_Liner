package com.feedertech.Schedulers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateService;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceQueryUtil;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceService;

@Component("PrvAmtFrtInvBsdCron")
public class ProvAmountFreightInvoiceBased extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	WeeklyPerformanceService weeklyPerformanceService;

	@Autowired
	InvoiceGenerateService invoiceGenerateService;

	public void runScheduleJob() throws Exception {
		List<InvoiceGenerationList> List1 = new ArrayList<>();
		ArrayList<HashMap<String, String>> totList = new ArrayList();
		HashMap voyAmt = new HashMap();
		// FreightInvoicePendingAmount tmpFrAmt = new
		// FreightInvoicePendingAmount();
		System.out.println("Prov SCHE Start - "+CommonExcelUtils.getCurrentTimeStamp() );
		try {
			jdbcTemplate.update("delete from scheduler_tmp_vw_current_quot_vs_jv");
			jdbcTemplate.update(WeeklyPerformanceQueryUtil.Update_FROM_JV_VIEW);
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			List<String> voyageList = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.complete_voyage_list, String.class);

			for (String obj : voyageList) {
				InvoiceGenerationValue bean = new InvoiceGenerationValue();
				System.out.println(obj);
				bean.setVesselCode(obj.split("-")[0]);
				bean.setVoyageId(obj);

				List1 = new ArrayList<>();
				ArrayList missedBL = new ArrayList<String>();
				ArrayList invoiceList = (ArrayList) weeklyPerformanceService.showInvoiceList(bean, "M").get(0);
				ArrayList GETBLLIST = weeklyPerformanceService.GETBLLIST(bean, "M");
				List1 = getInvoiceListFilter(invoiceList, missedBL, obj);
				ArrayList viewlistpage = weeklyPerformanceService.getQuotationListPending(missedBL, bean);
				List1.addAll(getInvoiceListFilter(invoiceList, missedBL, obj));

				// ///whole list print//////
//				for (InvoiceGenerationList lis : List1) {
//					System.out.println(lis.getSubmitBlno());
//				}

				// ////////////Removing the duplicate BL///////////
				List<InvoiceGenerationList> tmpList = new ArrayList<>();
				for (int i = 0; i < List1.size(); i++) {
					int count = 0;
					for (int j = List1.size() - 1; j >= 0; j--) {
						if (List1.get(i).getSubmitBlno().equals(List1.get(j).getSubmitBlno()) && i != j) {
							count++;
							// if (count > 0 ) {
							List1.remove(j);
							// missedBL.add(List1.get(j).getSubmitBlno());
							// }
						}
					}
//					if (count > 0) {
//						// tmpList.add(List1.get(i));
//					}
				}

				// ////whole to be delete list ////////
//				for (InvoiceGenerationList tp : tmpList) {
//					System.out.println(tp.getSubmitBlno());
//				}

				// //////removing the HEAD BL that are duplicated/////////
				for (int k = tmpList.size() - 1; k >= 0; k--) {
					for (int j = List1.size() - 1; j >= 0; j--) {
						if (tmpList.get(k).getSubmitBlno().equals(List1.get(j).getSubmitBlno())) {
							List1.remove(j);
						}
					}
					// missedBL.add(tmpList.get(k).getSubmitBlno());
				}

				// ///////////Removing Group invoice List///////////////
				for (int j = List1.size() - 1; j >= 0; j--) {
					Boolean groupInvoice = checkGroupInvoice(List1.get(j));
					if (groupInvoice) {
						List1.remove(j);
					}
				}

				// ///////////Removing based SPECIAL CONDITIONS
				// List///////////////
//				for (int j = List1.size() - 1; j >= 0; j--) {
					// ///////////Removing EMC customer with IWCS sector
					// List///////////////
					// if (List1.get(j).getSubmitShortMlo().equals("EMC") &&
					// List1.get(j).getSectorCode().equals("IWCS")) {
					// List1.remove(j);
					// }

					// ///////////Removing CMA customer with BMS sector JEA
					// to SOBBo List///////////////
//					if (List1.get(j).getSubmitShortMlo().equals("CMA") && List1.get(j).getSectorCode().equals("BMS") && List1.get(j).getSubmitPol().matches("AEJE1|AEJE2|AEJE3")
//							&& List1.get(j).getSubmitPod().equals("SOBBO")) {
						// List1.remove(j);
						// missedBL.add(List1.get(j).getSubmitBlno());
//					}

					// ///////////Removing APL customer///////////////
					// if (List1.get(j).getSubmitShortMlo().equals("APL")) {
					// List1.remove(j);
					// }
//				}
				if(List1!=null && List1.size()>0){
				for (InvoiceGenerationList generateList : List1) {
					String userId = "M001";
					int i = 0;
//					System.out.println("Loop-" + i + "-" + generateList.getSubmitVoyageId());
					String companycode = null;
					try {
						companycode = invoiceGenerateService.getcompcodebysector(generateList.getSubmitVoyageId());
					} catch (CustomException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
//					System.out.println("comanycode" + companycode);
					// invoiceGenerateResultBean.setCompany(companycode);
//					System.out.println(generateList.getCompanyCode());
					try {
						voyAmt = new HashMap();
						// if (invCount < 26) {
						String tmp = "",provDescription = "";
						HashMap<String, String> mapObjfinal = weeklyPerformanceService.showListOfInvoices(generateList, userId, generateList.getSubmitVoyageId(), generateList.getSubmitVesselName(),
								companycode, null, "A");
						i++;
						for ( String key : mapObjfinal.keySet()) {
							tmp =key;
							provDescription=provDescription+"\n"+mapObjfinal.get(key);
						}
						if(tmp==null || tmp.isEmpty() || tmp.equals("0") || tmp.equals("0.0") ){
							HashMap<String, String> finalGeneric = weeklyPerformanceService.getFinalAmount(generateList.getSubmitBlno());
							for (Entry<String, String> entry :  finalGeneric.entrySet()) {
								if(!entry.getKey().equalsIgnoreCase("quotationNo")){
									tmp=entry.getKey();
									provDescription=provDescription+"\n"+entry.getValue() ;		
								}else{
									voyAmt.put("quotationNo",entry.getValue());
								}
					        }
//							for ( String key : finalGeneric.keySet()) {
//								if(!key.equalsIgnoreCase("quotationNo")){
//									tmp =key;
//									provDescription=provDescription+"\n"+finalGeneric.get(key);
//								}else{
//									voyAmt.put("quotationNo",finalGeneric.get(key));
//								}
//							}
						}
						if(tmp!=null && Double.parseDouble(tmp)>0 ){
							GETBLLIST.remove(generateList.getSubmitBlno());
							voyAmt.put("voyage", obj);
							voyAmt.put("bl", generateList.getSubmitBlno());
							voyAmt.put("amt", tmp);
							voyAmt.put("description", provDescription);
							voyAmt.put("quotationNo",generateList.getQuotationNo());
							totList.add(voyAmt);	
						}
//						invAmount = (Double.parseDouble(invAmount) + Double.parseDouble(tmp)) + "";
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				///////for missed out BL///////////////
				for (int i = 0; i < GETBLLIST.size(); i++) {
					int oldProvCount = jdbcTemplate.queryForObject("select count(*) from prov_frt_amt_voyage where null_or_empty(inv_amount,'0')::numeric>0 and bl_no_pr = ? and voyage=get_bl_voyage(?)", new Object[] {GETBLLIST.get(i).toString(),GETBLLIST.get(i).toString()}, Integer.class);
					if(oldProvCount>0){
					}else{
					voyAmt = new HashMap();
					String tmp = "",provDescription = "";
					HashMap<String, String> finalGeneric = weeklyPerformanceService.getFinalAmount(GETBLLIST.get(i).toString());
					for (Entry<String, String> entry :  finalGeneric.entrySet()) {
						if(!entry.getKey().equalsIgnoreCase("quotationNo")){
							tmp=entry.getKey();
							provDescription=provDescription+"\n"+entry.getValue() ;		
						}else{
							voyAmt.put("quotationNo",entry.getValue());
						}
			        }
//					if(tmp==null || tmp.isEmpty() || tmp.equals("0")){
//						tmp = weeklyPerformanceService.getFinalAmount(GETBLLIST.get(i).toString());
//					}
					voyAmt.put("voyage", obj);
					voyAmt.put("bl", GETBLLIST.get(i).toString());
					voyAmt.put("amt", tmp);
					voyAmt.put("description", provDescription);
					totList.add(voyAmt);
				}
				}
			}else{
				for (int i = 0; i < GETBLLIST.size(); i++) {
					int oldProvCount = jdbcTemplate.queryForObject("select count(*) from prov_frt_amt_voyage where null_or_empty(inv_amount,'0')::numeric>0 and bl_no_pr = ? and voyage=get_bl_voyage(?)", new Object[] {GETBLLIST.get(i).toString(),GETBLLIST.get(i).toString()}, Integer.class);
					if(oldProvCount>0){
					}else{
					voyAmt = new HashMap();
					String tmp = "",provDescription = "";
					HashMap<String, String> finalGeneric = weeklyPerformanceService.getFinalAmount(GETBLLIST.get(i).toString());
					for (Entry<String, String> entry :  finalGeneric.entrySet()) {
						if(!entry.getKey().equalsIgnoreCase("quotationNo")){
							tmp=entry.getKey();
							provDescription=provDescription+"\n"+entry.getValue() ;		
						}else{
							voyAmt.put("quotationNo",entry.getValue());
						}
			        }
//					for ( String key : finalGeneric.keySet()) {
//						if(!key.equalsIgnoreCase("quotationNo")){
//							tmp =key;
//							provDescription=provDescription+"\n"+finalGeneric.get(key);	
//						}else{
//							voyAmt.put("quotationNo",finalGeneric.get(key));
//						}
//					}
//					if(tmp==null || tmp.isEmpty() || tmp.equals("0")){
//						tmp = weeklyPerformanceService.getFinalAmount(GETBLLIST.get(i).toString());
//					}
					voyAmt.put("voyage", obj);
					voyAmt.put("bl", GETBLLIST.get(i).toString());
					voyAmt.put("amt", tmp);
					voyAmt.put("description", provDescription);
					totList.add(voyAmt);
				}
			}
			}
//				voyAmt.put(obj, invAmount);
//				System.out.println("Prov SCHE voyage End - "+bean.getVoyageId()+CommonExcelUtils.getCurrentTimeStamp());
			}
//			System.out.println("Prov SCHE loop End - "+CommonExcelUtils.getCurrentTimeStamp());
			try {
				jdbcTemplate.update("delete from prov_frt_amt_voyage");
				for(HashMap<String, String> map : totList){
//					for (Map.Entry<String, String> entry : map.entrySet()) {
						jdbcTemplate.update(WeeklyPerformanceQueryUtil.INSERT_PROV_AMT_FRT_INV, map.get("voyage").toString(), map.get("bl").toString(),map.get("amt").toString(),
								map.get("description").toString(),map.get("description").toString(),map.get("description").toString(),map.get("description").toString(),
								map.get("bl").toString(),map.get("quotationNo").toString(),map.get("bl").toString(),
								map.get("description").toString(),map.get("description").toString(),map.get("description").toString(),map.get("description").toString(),map.get("description").toString() );
//					}
				}
				jdbcTemplate.update("insert into prov_frt_amt_voyage(voyage,inv_amount,loading_id_prv,billing_description,is_inv_ca,pr_quot_no,bl_no_pr) select voyage,inv_amount,loading_id_prv,billing_description,is_inv_ca,pr_quot_no,bl_no_pr from prov_frt_amt_voyage_tmp");
				jdbcTemplate.update("with a as(select  voyage,loading_id_prv,is_inv_ca,bl_no_pr,inv_amount,pr_quot_no,prov_frt_amt_voyage_id,RANK () OVER (PARTITION BY bl_no_pr ORDER BY voyage,bl_no_pr,inv_amount::numeric desc,loading_id_prv,is_inv_ca,prov_frt_amt_voyage_id 	) rank_number    from prov_frt_amt_voyage  ORDER BY voyage,bl_no_pr,inv_amount::numeric,loading_id_prv,is_inv_ca,prov_frt_amt_voyage_id  ) delete from prov_frt_amt_voyage where prov_frt_amt_voyage_id in(select prov_frt_amt_voyage_id from a where rank_number>1)");
				jdbcTemplate.update("delete from prov_frt_amt_voyage_tmp");
				jdbcTemplate.update("select prov_inv_amt_splitup_update()");
			} catch (Exception e) {
				e.printStackTrace();
			}
			System.out.println("Prov SCHE end - "+CommonExcelUtils.getCurrentTimeStamp() );
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public List<InvoiceGenerationList> getInvoiceListFilter(ArrayList invoiceList, ArrayList missedBL, String obj) {
		List<InvoiceGenerationList> List1 = new ArrayList<>();
		Iterator ite = invoiceList.iterator();
		while (ite.hasNext()) {
			InvoiceGenerateResultBean obj1 = (InvoiceGenerateResultBean) ite.next();
			InvoiceGenerationList newObj = new InvoiceGenerationList();

			if (obj1.getCheckalt() == false && obj1.getSubmitDisableMode() != null && obj1.getSubmitDisableMode().equalsIgnoreCase("No")) {
				newObj.setSubmitVesselName(obj.split("-")[0]);
				newObj.setSubmitVoyageId(obj);
				newObj.setCompanyCode(obj1.getCompanyCode());
				newObj.setTaxStatus(obj1.getTaxStatus());
				newObj.setSubmitShortMlo(obj1.getSubmitShortMlo());
				newObj.setSubmitMlo(obj1.getSubmitMlo());
				newObj.setSubmitPayer(obj1.getSubmitPayer());
				newObj.setsubmitShortPayer(obj1.getSubmitShortPayer());
				newObj.setSubmitPol(obj1.getSubmitPol());
				newObj.setSubmitPod(obj1.getSubmitPod());
				newObj.setSubmitSlot(obj1.getSubmitSlot());
				newObj.setSubmitShortSlot(obj1.getSubmitShortSlot());
				newObj.setSubmitBlno(obj1.getSubmitBlno());
				newObj.setSubmithidBlno(obj1.getSubmitHidBlno());
				newObj.setQuotationNo(obj1.getSubmitQuotationNo());
				newObj.setSailingDate(obj1.getSubmitSailingDate());
				newObj.setCurrency(obj1.getSubmitCurrency());
				newObj.setExRate(obj1.getSubmitex_rate());
				newObj.setSubmitTranshipment(obj1.getSubmitTranshipment());
				newObj.setQutoRemarks(obj1.getSubmitQuotRemarks());
				newObj.setFlsRemarks(obj1.getSubmitFLSRemarks());
				newObj.setsubmitDisableMode(obj1.getSubmitDisableMode());
				newObj.setSubmitSubSlot(obj1.getSubmitSubSlot());
				newObj.setSectorCode(obj1.getService());
				newObj.setSubmitLpo("");

				List1.add(newObj);

			} else {
				missedBL.add(obj1.getSubmitBlno());
			}
			// System.out.println(sb.toString());
		}
		return List1;
	}

	public Boolean checkGroupInvoice(InvoiceGenerationList invBean) {
		Boolean groupInvoice = false;
		String subSlotOFLoading = invBean.getSubmitSubSlot();
		String blPol = invBean.getSubmitPol();
		String blPod = invBean.getSubmitPod();
		String sector = invBean.getSectorCode();
		try {
			if ((((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL"))
					&& (blPol.matches("INMRM|INGOA|SAGT|JCT|CICT") && (blPod.matches("INMRM|INGOA|SAGT|JCT|CICT"))) && sector.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && (blPol.matches("INCOK") && (blPod.matches("SAGT|JCT|CICT"))) && sector
							.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector
							.equalsIgnoreCase("CCG SERVICE"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX"))
							&& ((blPol.matches("INKRI") && (blPod.matches("SAGT|JCT|CICT"))) || (blPod.matches("INKRI") && (blPol.matches("SAGT|JCT|CICT")))) && sector
								.equalsIgnoreCase("CCG SERVICE"))
					|| ((subSlotOFLoading.equalsIgnoreCase("XPF"))
							&& ((blPol.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQBGT") && blPod.matches("AEJE1|AEJE2|AEJE3")) || (blPol.matches("AEJE1|AEJE2|AEJE3") && blPod
									.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|IQBGT"))) && sector.equalsIgnoreCase("UAE-UMQ")) || ((subSlotOFLoading.equalsIgnoreCase("XPF")) && ((blPol
					.matches("INVTZ") && blPod.matches("SAGT|JCT|CICT")) || (blPol.matches("SAGT|JCT|CICT") && blPod.matches("INVTZ")))))
					|| (subSlotOFLoading.equalsIgnoreCase("FPL"))) {
				groupInvoice = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return groupInvoice;
	}

}
