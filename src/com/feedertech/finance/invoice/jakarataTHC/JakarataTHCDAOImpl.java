package com.feedertech.finance.invoice.jakarataTHC;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDetailBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewQueryUtil;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;
import com.feedertech.finance.phcinvoice.PHCInvoiceQueryUtilNew;

@Repository
public class JakarataTHCDAOImpl implements JakarataTHCDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	DecimalFormat df = new DecimalFormat("#.##");
	
	@Override
	public List<JakarataTHCBean> loadlist(JakarataTHCBean viewlist) {
		// TODO Auto-generated method stub
		List<JakarataTHCBean> llist = new ArrayList<>();
		try {
			
			String [] pol = viewlist.getPol().split("-");
			String [] pod = viewlist.getPod().split("-");
			
			String wherecond = "";
			
			if(viewlist.getVoyage()!= null && !viewlist.getVoyage().isEmpty()) {
				wherecond += " and voyage = '"+viewlist.getVoyage()+"' ";
			}
			if(viewlist.getPol()!= null && !viewlist.getPol().isEmpty()) {
				wherecond += " and pol = '"+pol[0]+"' ";
			}
			if(viewlist.getPod()!= null && !viewlist.getPod().isEmpty()) {
				wherecond += " and pod = '"+pod[0]+"' ";
			}
			if(viewlist.getCustomer()!= null && !viewlist.getCustomer().isEmpty()) {
				wherecond += " and customer = '"+viewlist.getCustomer()+"' ";
			}
			
			System.out.print(JakarataTHCQueryUtil.getLoadList+wherecond);			
			llist = jdbcTemplate.query(JakarataTHCQueryUtil.getLoadList+wherecond,new BeanPropertyRowMapper<>(JakarataTHCBean.class));	
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return llist;
	}

	@Override
	public PHCInvoiceNewResultBean viewPhcDetail(JakarataTHCBean viewlist) {
		// TODO Auto-generated method stub
		PHCInvoiceNewResultBean objPhcInvoiceNewResultBean = new PHCInvoiceNewResultBean();
		PHCInvoiceNewBean objPHCInvoiceBean = new PHCInvoiceNewBean();
		List<PHCInvoiceNewDetailBean> phcContainerRatedtls = new ArrayList<>();
		ArrayList surchargeList = null;
		float jakartarate = 0;
		int slNo = 1;
		
		try {
			
			ArrayList container_List = containerList();
			ArrayList containerIdList = (ArrayList) container_List.get(0);
			ArrayList containerNameList = (ArrayList) container_List.get(1);
			
			surchargeList = surchargeList(viewlist.getJakId());
			
			objPHCInvoiceBean = jdbcTemplate.queryForObject(JakarataTHCQueryUtil.get_THC_Header,new Object[] {viewlist.getBlno(),viewlist.getBlno(),viewlist.getLoadingId()}, new BeanPropertyRowMapper<>(PHCInvoiceNewBean.class));
			
			//SGD was hard coded as they made a requirement to show both the currency in the invoice generation - By Jeason on 05-09-2024
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(JakarataTHCQueryUtil.getExrate, objPHCInvoiceBean.getSailingdt());
			for (Map<String, Object> row2 : rows2) {
				objPHCInvoiceBean.setExchangeRate(Double.parseDouble(row2.get("round").toString()));
			}
			
			
			for (int i = 0; i < surchargeList.size(); i++) {
				for (int j = 0; j < containerIdList.size(); j++) {
					
					String quantity = jdbcTemplate.queryForObject("select "+ containerNameList.get(j).toString() +" from loading_summary l inner join bill_of_lading_hdr on loading_id=loading_no WHERE l.approved_by is not null and bl_no='"+ objPHCInvoiceBean.getBlNo() +"'",String.class);
					
					if((Integer.parseInt(quantity) > 0)) {
					jakartarate = gettingRateNewJakarta(viewlist.getJakId(), containerNameList.get(j).toString(), surchargeList.get(i).toString());
					
					if(jakartarate>0) {
						
						
						PHCInvoiceNewDetailBean objPhcInvoiceNewDetailBean = new PHCInvoiceNewDetailBean();
						
						objPhcInvoiceNewDetailBean.setCrdtlAccountHead(jdbcTemplate.queryForObject(JakarataTHCQueryUtil.getSurName,new Object [] {surchargeList.get(i).toString()},String.class));
						objPhcInvoiceNewDetailBean.setSurchargeCode(surchargeList.get(i).toString());
						objPhcInvoiceNewDetailBean.setConType(containerNameList.get(j).toString());
						objPhcInvoiceNewDetailBean.setConRate(jakartarate);
						objPhcInvoiceNewDetailBean.setNoOfCon(quantity);
						double bcamount = Integer.parseInt(objPhcInvoiceNewDetailBean.getNoOfCon()) * objPhcInvoiceNewDetailBean.getConRate();
						double tcamount = bcamount * (objPHCInvoiceBean.getExchangeRate());
						objPhcInvoiceNewDetailBean.setTcamount(Double.valueOf(df.format(tcamount)));
						objPhcInvoiceNewDetailBean.setBcamount(bcamount);
						objPhcInvoiceNewDetailBean.setSlNo(slNo++);
						objPhcInvoiceNewDetailBean.setSelect(true);
						objPhcInvoiceNewDetailBean.setService(objPHCInvoiceBean.getSectorId());
						
						if(bcamount > 0) {
						phcContainerRatedtls.add(objPhcInvoiceNewDetailBean);
						}
						
					}
					}
					
				}
			}
			
			objPHCInvoiceBean.setCredittables((ArrayList<PHCInvoiceNewDetailBean>) phcContainerRatedtls);
			
			objPhcInvoiceNewResultBean.setPhcInvoice(objPHCInvoiceBean);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return objPhcInvoiceNewResultBean;
	}
	
	private ArrayList surchargeList(String quotationNo) throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {

			List<Map<String, Object>> rows = null;

			rows = jdbcTemplate.queryForList(JakarataTHCQueryUtil.surchargeNew, quotationNo);

			for (Map<String, Object> row : rows) {
				surchargeList.add(row.get("surcharge_id").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}
	
	private ArrayList containerList() throws SQLException {

		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();
		HashMap<String, String> map=new HashMap<>();

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getContainerDetailsNew);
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
	
	private float gettingRateNewJakarta(String jakartaTHCId, String contType, String surid) {
		float rate = 0;
		float rate1 = 0;
		boolean reeferFlag = false;
		boolean oFFlag = false;
		boolean imcoFlag = false;
		boolean flexiFlag = false;
		boolean oogFlag = false;
		
		if (surid.matches("SC0003|SC0004|SC0027") && contType.matches("R20|R40|RI20|RI40")) {
			reeferFlag = true;
		} else if (surid.matches("SC0002|SC0005|SC0025") && contType.matches("IMCO_20|IMCO_40")) {
			imcoFlag = true;
		}else if (surid.matches("SC0001|SC0089|SC0090") && contType.matches("D20|D40|D45|M20|M40|M45|FLEXI_20|FLEXI_40")){
			oFFlag = true;
		}else if (surid.matches("SC0006|SC0026") && contType.matches("OOG20|OOG40")) {
			oogFlag = true;
		}
		
//		else if (surid.matches("SC0032") && contType.matches("FLEXI_20|FLEXI_40")) {
//			flexiFlag = true;
//		}
		
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}

		try {

			if( reeferFlag || oFFlag || imcoFlag || flexiFlag || oogFlag ) {
				
			List<Map<String, Object>> rows = null;

				rows = jdbcTemplate.queryForList(JakarataTHCQueryUtil.get_jakarta_charges, jakartaTHCId, surid);
				

			for (Map<String, Object> row : rows) {
				if (row.get(contType) != null) {
					rate = Float.parseFloat(row.get(contType).toString());
					int decimalPlace = 2;
					BigDecimal bd = new BigDecimal(Float.toString(rate));
					bd = bd.setScale(decimalPlace, BigDecimal.ROUND_HALF_UP);
					// System.out.println(bd.floatValue());
					rate1 = bd.floatValue();

				}
			}
			
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate1;
	}

	@Override
	@SuppressWarnings("deprecation")
	public boolean checkBlExistWthSamePayer(String blNo, String payer,String voyageId) {
		String pyrCode="";
		int count =0;
		List<Map<String, Object>> custRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getPyrAcct,
				new Object[] { payer });
		for (Map<String, Object> row2 : custRows) {
			pyrCode = CommonExcelUtils.checkEmptyString(String.valueOf(row2.get("ACCT_HEAD_CODE")));
		}
		System.out.println(pyrCode);
		if(!pyrCode.equals("")){
			count = jdbcTemplate.queryForInt(PHCInvoiceQueryUtilNew.CHECK_EXIST_PAYER, new Object[] { blNo,pyrCode });
		}else{
			count =1;
		}
		System.out.println("PHC BL count CHECK-BL-"+blNo+"payerCode-"+pyrCode+"Count="+count);
		if(count>0){
			count = jdbcTemplate.queryForInt(PHCInvoiceQueryUtilNew.CHECK_EXIST_PAYER_TS, new Object[] { blNo,pyrCode,voyageId });
			System.out.println("PHC BL FOR TS count CHECK-BL-"+blNo+"payerCode-"+pyrCode+"Count="+count);
		}
		return count > 0 ? true : false;
	}
	
	@Override
	@Transactional
	public synchronized List<PHCInvoiceNewBean> saveTempData(PHCInvoiceNewBean objPHCInvoiceBean, String userId,String mode) {
		
		// Don't get Confused as the copy of PHC is made for THC, so the terms will be under PHC........ SMILE ......!@!@!@!@!

		List<PHCInvoiceNewBean> alPHCInvoiceList = new ArrayList<>();
		String pyrCode = "", custCode = "";
		try {
		    String linkcompany=jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.voyage_company,new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
		    String PHCInvoiceNo = getPHCInvoiceNo(linkcompany,objPHCInvoiceBean);
			objPHCInvoiceBean.setInvoiceNo(PHCInvoiceNo);
		

			String PHCInvoiceDate = objPHCInvoiceBean.getInvoiceDate();
			String customerCode = objPHCInvoiceBean.getCustomerCode();
			String acctHeadCode = objPHCInvoiceBean.getAccountName();
			String currencyCode = objPHCInvoiceBean.getCurrencyCode();
			String blNo = objPHCInvoiceBean.getBlNo();
			String leg = objPHCInvoiceBean.getFlag();
			String pol = objPHCInvoiceBean.getPol();
			String pod = objPHCInvoiceBean.getPod();
			String vessel = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.sGetVesselId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String sector = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.sGetSectorId, new Object[] { objPHCInvoiceBean.getVoyage() }, String.class);
			String voyage = objPHCInvoiceBean.getVoyage();
			double exchangeRate = objPHCInvoiceBean.getExchangeRate();

			String flag = "N";
			String TSFlag = "";

			List<Map<String, Object>> pyrRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getCustAcct, new Object[] { customerCode });
			for (Map<String, Object> row1 : pyrRows) {
				custCode = (String) row1.get("ACCT_HEAD_CODE");
			}

			List<Map<String, Object>> custRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.getPyrAcct, new Object[] { acctHeadCode });
			for (Map<String, Object> row2 : custRows) {
				pyrCode = (String) row2.get("ACCT_HEAD_CODE");
			}

			if (!"".equals(objPHCInvoiceBean.getPot()) && objPHCInvoiceBean.getPot() != null) {
				flag = "Y";
				TSFlag = "Y";
			}

			if (pyrCode != null && custCode != null && !("").equals(pyrCode) && !("").equals(custCode)) {

				String loadingId = null;
				if (leg.trim().equals("2")) {
					List<Map<String, Object>> loadingIdRows = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.get2ndLegLoadingIdForBl, new Object[] { blNo });
					for (Map<String, Object> row : loadingIdRows) {
						loadingId = (String) row.get("LOADING_ID");
					}
					if (loadingIdRows.size() == 0) {
						List<Map<String, Object>> loadingIdRows1 = jdbcTemplate.queryForList(PHCInvoiceNewQueryUtil.get3rdLegLoadingIdForBl, new Object[] { blNo });
						for (Map<String, Object> row : loadingIdRows1) {
							loadingId = (String) row.get("LOADING_ID");
						}
					}
				}

				jdbcTemplate.update(PHCInvoiceNewQueryUtil.addphcblInvoice, new Object[] { PHCInvoiceNo, PHCInvoiceDate, blNo, voyage, vessel, blNo, flag, TSFlag, custCode,
						pyrCode, leg, pol, pod, loadingId });

				int iHdr = jdbcTemplate.update(JakarataTHCQueryUtil.savePHCInvoiceData, new Object[] { PHCInvoiceNo, PHCInvoiceDate, custCode, pyrCode, currencyCode,
						exchangeRate, objPHCInvoiceBean.getTotalBCAmount(), objPHCInvoiceBean.getTotalTCAmount(), userId, linkcompany,objPHCInvoiceBean.getQuotationNo(),mode,"Jakarta THC" });

				if (iHdr > 0) {
					System.out.println(" THC_invoice_hdr,bl_dtl inserted::::::::::::::::::::::" + PHCInvoiceNo+"-Quote-"+objPHCInvoiceBean.getQuotationNo());
					callGLHeaderTHC(objPHCInvoiceBean, linkcompany, pyrCode);
					System.out.println(" general_ledger for phc inserted::::::::::::::::::::::" + PHCInvoiceNo);
					savePHCInvoiceDetailTemp(objPHCInvoiceBean, PHCInvoiceNo, jdbcTemplate, currencyCode, exchangeRate, pol, pod,pyrCode);
				}
				System.out.println(" saveTempData THC_INVOICE_NO::::::::::::::::::::::" + PHCInvoiceNo);

				jdbcTemplate.update(PHCInvoiceNewQueryUtil.updateGeneralLedgerWithVoyage, new Object[] { "Jakarta THC",objPHCInvoiceBean.getVoyage(), vessel, pol, pod, sector, PHCInvoiceNo });
				objPHCInvoiceBean.setPHCInvoiceCode(PHCInvoiceNo);
				alPHCInvoiceList.add(objPHCInvoiceBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alPHCInvoiceList;
	}
	
	private void callGLHeaderTHC(PHCInvoiceNewBean objPHCInvoiceBean, String company, String pyrCode) {
			// TODO Auto-generated method stub
			try {
				

				double sum_local = 0.0;
				double sum_usd = 0.0;
				
				for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean : objPHCInvoiceBean.getCredittables()) {
					sum_local += objPHCInvoiceDetailBean.getTcamount();
					sum_usd += objPHCInvoiceDetailBean.getBcamount();						
				}
				
				jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[] { AccountsConstants.TRADE_DEBTORS_AH,
						AccountsConstants.TRADE_DEBTORS_SG, objPHCInvoiceBean.getInvoiceNo(), objPHCInvoiceBean.getCurrencyCode(), objPHCInvoiceBean.getExchangeRate(), sum_local, 0,
						sum_usd, 0, "INSERT", CommonUtil.stringToSqlDate(objPHCInvoiceBean.getInvoiceDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0, company, pyrCode, "Jakarta THC", null, null,
						null });

			} catch (Exception e) {
				e.printStackTrace();
			}
	}

	private void savePHCInvoiceDetailTemp(PHCInvoiceNewBean objPHCInvoiceBean, String pHCInvoiceNo, JdbcTemplate jdbcTemplate2, String currencyCode, double exchangeRate,
			String pol, String pod, String pyrCode) {
		List<String> exclusionBlList = new ArrayList<>();
		try {
			String fee_acct_head = "";
			String fee_type = "";
			String surcharge_id = "";
			String surchargeCode = "";
			String acchead = "";
			String acchead1 = "";

			double sum_local = 0.0;
			double sum_usd = 0.0;
			double sum_local1 = 0.0;
			double sum_usd1 = 0.0;
			boolean isInsert = false;
			boolean isInsert1 = false;
			
			List<PHCInvoiceNewDetailBean> crTableData = objPHCInvoiceBean.getCredittables();
			int index = 1;
			int index1 = 1;
			int slno = 1;
			for (PHCInvoiceNewDetailBean objPHCInvoiceDetailBean : crTableData) {
				if (objPHCInvoiceDetailBean.isSelect() && CommonExcelUtils.convertStringToDouble(String.valueOf(objPHCInvoiceDetailBean.getConRate())) > 0) {
					String service = objPHCInvoiceDetailBean.getService();

					sum_local += objPHCInvoiceDetailBean.getTcamount();
					sum_usd += objPHCInvoiceDetailBean.getBcamount();
					surchargeCode = objPHCInvoiceDetailBean.getSurchargeCode();
					
					
					if (surchargeCode.matches("SC0027")) {
						acchead = "REEFER THC";
					} else if (surchargeCode.matches("SC0025")) {
						acchead = "IMCO THC";
					}else if (surchargeCode.matches("SC0032")) {
						acchead = "FLEXI SURCHARGE";
					}else if (surchargeCode.matches("SC0089")){
						acchead = "THC AT JAKARTA";
					}else if (surchargeCode.matches("SC0026")) {
						acchead = "OOG THC ";
					}else if (surchargeCode.matches("SC0090")) {
						acchead = "T/S THC AT JAKARTA";
					}
					
					if(objPHCInvoiceDetailBean.getConType().equalsIgnoreCase("M20")) {
						objPHCInvoiceDetailBean.setConType("MT20");
					}
					if(objPHCInvoiceDetailBean.getConType().equalsIgnoreCase("M40")) {
						objPHCInvoiceDetailBean.setConType("MT40");
					}
					if(objPHCInvoiceDetailBean.getConType().equalsIgnoreCase("M45")) {
						objPHCInvoiceDetailBean.setConType("MT45");
					}
					if(objPHCInvoiceDetailBean.getConType().equalsIgnoreCase("FLEXI_20")) {
						objPHCInvoiceDetailBean.setConType("D20");
					}
					if(objPHCInvoiceDetailBean.getConType().equalsIgnoreCase("FLEXI_40")) {
						objPHCInvoiceDetailBean.setConType("D40");
					}
					
					
					
					service = "";

					if (objPHCInvoiceDetailBean.getTcamount() > 0) {
						isInsert = true;
						jdbcTemplate.update(PHCInvoiceNewQueryUtil.addphcInvoicecontdtl,
								new Object[] { pHCInvoiceNo, objPHCInvoiceDetailBean.getConType(), Integer.parseInt(objPHCInvoiceDetailBean.getNoOfCon()),
										objPHCInvoiceDetailBean.getConRate(), service, index, surchargeCode, objPHCInvoiceDetailBean.getBcamount() });
					}
					index++;

					if (isInsert) {
						jdbcTemplate.update(PHCInvoiceNewQueryUtil.savePHCInvoiceDetailData,
								new Object[] { pHCInvoiceNo, objPHCInvoiceBean.getInvoiceDate(), index1++, acchead, objPHCInvoiceBean.getExchangeRate(), objPHCInvoiceDetailBean.getBcamount(), objPHCInvoiceDetailBean.getTcamount() });
						System.out.println("PHC_INVOICE_dtl inserted for container details");
						
					}

				}
			}

			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

//	private void callGLHeader(PHCInvoiceNewBean objPHCInvoiceBean, float grdtotal, String company, String pyrCode) {
//		// TODO Auto-generated method stub
//		try {
//			double totLocal = 0;
//			double totUSD = 0;
//
//			totLocal = Double.parseDouble(df.format(objPHCInvoiceBean.getExchangeRate() * grdtotal));
//			totUSD = Double.parseDouble(df.format(grdtotal));
//			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[] { AccountsConstants.TRADE_DEBTORS_AH,
//					AccountsConstants.TRADE_DEBTORS_SG, objPHCInvoiceBean.getInvoiceNo(), objPHCInvoiceBean.getCurrencyCode(), objPHCInvoiceBean.getExchangeRate(), totLocal, 0,
//					totUSD, 0, "INSERT", CommonUtil.stringToSqlDate(objPHCInvoiceBean.getInvoiceDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0, company, pyrCode, null, null, null,
//					null });
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	public String getPHCInvoiceNo(String companycode,PHCInvoiceNewBean objPHCInvoiceBean) {
		String invNo = null;
		String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		year = year.substring(2);
		if(companycode.matches("C0003|C0028")){
			String sIndexWithPer = "SITHC" + year + "%";
			String sIndex = "SITHC" + year;
			String firstInvNumber = "SITHC" + year+"00001";
			invNo = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GENERATE_PHC_INVOICE_NO, new Object[] { firstInvNumber,sIndex, sIndexWithPer }, String.class);
		}
		else{
			String sIndexWithPer = "GITHC" + year + "%";
			String sIndex = "GITHC" + year;
			String firstInvNumber = "GITHC" + year+"00001";
			invNo = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.GENERATE_PHC_INVOICE_NO, new Object[] { firstInvNumber,sIndex, sIndexWithPer }, String.class);
		}
		return invNo;
	}

}
