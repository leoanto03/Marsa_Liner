package com.feedertech.finance.invoice.proformaInvoiceAmount;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateQuery;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerateResultBean;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceGenerationList;
import com.feedertech.finance.invoice.proformaInvoiceGenerate.ProformaInvoiceServiceTAX;

@Repository
public class ProformaInvoiceAmountDAOImpl implements ProformaInvoiceAmountDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	private int maxSlNo(String invoiceNo) {
		int slNo = 1;
		try {
			try {
				slNo = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.MAX_SL_NO, new Object[] { invoiceNo },
						Integer.class);
				slNo++;
			} catch (NullPointerException em) {
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return slNo;
	}

	@Override
	@Transactional
	public synchronized ProformaInvoiceGenerationList showListOfInvoice(ProformaInvoiceGenerationList invoiceval,String userId, String voyageid, String vesselname, String company, String mode) {

		try {
			String sector = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSector,new Object[] { invoiceval.getSubmitBlno() }, String.class);
			boolean isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV,new Object[] { sector, invoiceval.getSubmitPol(), invoiceval.getSubmitPod() }, Boolean.class);
			///// to check either POL or POd based ISO
			if (isIsoBased == false) {
				isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,new Object[] { sector, invoiceval.getSubmitPol(), invoiceval.getSubmitPod() }, Boolean.class);
			}
			ProformaInvoiceGenerateResultBean invoiceGenerateResultBean = null;
			String comapnyCode_mlo_master = getcompanyCode(invoiceval.getSubmitPayer());
			int invoicedBlCount = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.CHECK_INVOICED_COUNT,new Object[] { invoiceval.getSubmitBlno(), voyageid }, Integer.class);
			if (invoicedBlCount == 0) {

				String sailingDate = new String();
				List<Map<String, Object>> loadDetails;
				loadDetails = jdbcTemplate.queryForList(
						"select to_char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) "
								+ " from voyage_port where voyage_id = h.voyage_no and from_port_id = d.pol and port_sequence::int = d.polseq  ) :: date,'dd/mm/yyyy') as sailing_dt,null_or_empty(d.billing_terms,'') as billingTerms  "
								+ " from booking_request_detail d,	booking_request_header h,proforma_invoice_request p where "
								+ " h.book_req_id = d.book_req_id  and d.book_dtl_id = p.book_dtl_id and p.status = 'P' and d.book_dtl_id = ? ",
						invoiceval.getSubmitBlno());

				for (Map<String, Object> row1 : loadDetails) {
					sailingDate = (String) row1.get("sailing_dt");
				}
				invoiceval.setSailingDate(sailingDate);

				if ("No".equals("No")) {

					String total = getAmount(invoiceval, userId, company, true, mode);

					if (total != null && Double.parseDouble(total) > 0) {
						invoiceval.setInvoiceAmount(total);
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return invoiceval;
	}

	// New code added at 24.12.15

	private String getBillingTerms(String blNo) {
		String billingTerms = new String();
		try {

			List<Map<String, Object>> loadDetails;
			loadDetails = jdbcTemplate.queryForList("select  null_or_empty(d.billing_terms,'') as billingTerms  "
					+ " from booking_request_detail d,	booking_request_header h,proforma_invoice_request p where "
					+ " h.book_req_id = d.book_req_id  and d.book_dtl_id = p.book_dtl_id and p.status = 'P' and d.book_dtl_id = ? ",
					blNo.toUpperCase());

			for (Map<String, Object> row1 : loadDetails) {
				billingTerms = (String) row1.get("billingTerms");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return billingTerms;
	}

	private String getSpecialTerm(String blno) {

		List<Map<String, Object>> rows = null;
		String special = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getSpecialTerm, blno);

			for (Map<String, Object> row : rows) {

				if (row.get("SPECIAL") != null)
					special = row.get("special").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return special;
	}

	private String getcompanyCode(String payerCode) throws SQLException {
		String locationCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getcompanyCode,
					payerCode);
			for (Map<String, Object> row : rows) {

				locationCode = row.get("PAYMENT_CENTER_COUNTRY").toString();
			}

		} catch (Exception e) {

		}
		return locationCode;
	}

	private ArrayList surchargeTHCList() throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.surchargeTHC_LIST);

			for (Map<String, Object> row : rows) {
				surchargeList.add(row.get("sur_code").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return surchargeList;
	}

	// ////////fetching status balance/////////////////
	public String fetchingBlAvalStatusFlag(String blno) {

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String blavlflag = "No";
		try {
			List rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.fetchingBlAvalStatusFlag, blno);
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
			List rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getmloCompareBLwithQuots, submitBlno,
					submitQuotationNo);
			if (rows.size() > 0) {
				isMloSame = "YES";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isMloSame;
	}

	private String getAmount(ProformaInvoiceGenerationList listinvoice, String userId, String company, boolean chktax,
			String mode) throws SQLException {

		String special = getSpecialTerm(listinvoice.getSubmitBlno());
		String billingTerms = getBillingTerms(listinvoice.getSubmitBlno());
		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),listinvoice.getSubmitPod());
		String provdescription ="";
		String sector = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSector,new Object[] { listinvoice.getSubmitBlno() }, String.class);
		boolean isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV,
				new Object[] { sector, listinvoice.getSubmitPol(), listinvoice.getSubmitPod() }, Boolean.class);
		///// to check either POL or POd based ISO
		if (isIsoBased == false) {
			isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,
					new Object[] { sector, listinvoice.getSubmitPol(), listinvoice.getSubmitPod() }, Boolean.class);
		}

		listinvoice.setSectorCode(sector);

		String sectorCompany = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSectorCompany,
				new Object[] { listinvoice.getSubmitBlno() }, String.class);

		boolean isSectorQuot = false;
		
		List<Map<String, Object>> rows5 = null;

		if(!listinvoice.getQuotationNo().contains("RR")) {
			//For Quote or Transh Quote
			rows5 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getQuotSector,
					listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector);
		}else if (listinvoice.getQuotationNo().contains("RR")) {
			//For CRR or Transh CRR
			rows5 = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.getQuotSector_for_CRR,
					listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector);
		}
		

		for (Map<String, Object> row3 : rows5) {

			if (row3.get("sector") != null) {
				isSectorQuot = true;
			}

		}

		List<Map<String, Object>> brkBulkQty = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerTEUS,
				listinvoice.getSubmitBlno());
		Integer totBrkBULKCntQty = 0;
		for (Map<String, Object> row : brkBulkQty) {
			totBrkBULKCntQty = Integer.parseInt(row.get("no_of_teus").toString());
		}

		List<Map<String, Object>> checkTHCPayer = null;
		
		if(!listinvoice.getQuotationNo().contains("RR")) {
			//For Quote or Transh Quote
			checkTHCPayer = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_thc_payer,
					listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
			if ((checkTHCPayer == null || checkTHCPayer.size() == 0) && isIsoBased) {
				checkTHCPayer = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_thc_payer_Iso,
						listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
			}
		} else if (listinvoice.getQuotationNo().contains("RR")){
			//For CRR or Transh CRR
			checkTHCPayer = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.GET_thc_payer_for_CRR,
					listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
			if ((checkTHCPayer == null || checkTHCPayer.size() == 0) && isIsoBased) {
				checkTHCPayer = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.GET_thc_payer_Iso_for_CRR,
						listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
			}
		}
		
		String IPA_payer = "";
		String IPA_payer_curr = "";
		Double IPA_payer_ex_rate = 1.0;
		String thc_UQR_payer = "";
		String thc_UQR_payer_curr = "";
		Double thc_UQR_payer_ex_rate = 1.0;
		String thc_QAHMD_payer = "";
		String thc_QAHMD_payer_curr = "";
		Double thc_QAHMD_payer_ex_rate = 1.0;
		String mt_monitor_payer = "";
		String mt_monitor_payer_curr = "";
		Double mt_monitor_payer_ex_rate = 1.0;
		String phcGIpayer = "";
		String phcGIpayer_curr = "";
		Double phcGIpayer_ex_rate = 1.0;
		for (Map<String, Object> row : checkTHCPayer) {
			mt_monitor_payer = CommonUtil.returnEmptyForNull(String.valueOf(row.get("mt_monitor_payer")));
			thc_UQR_payer = CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_uqr_payer")));
			thc_QAHMD_payer = CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_qahmd_payer")));
			phcGIpayer = CommonUtil.returnEmptyForNull(String.valueOf(row.get("phc_payer")));
		}

		String sailing_date = "", voyage = "", chkloading = "", loadmlo = "", loadpol = "", loadpod = "", loadfpod = "";
		int unit20 = 0, unit40 = 0;
		boolean chdate = false;
		List<Map<String, Object>> rowsda = jdbcTemplate.queryForList(
				"select h.voyage_no as voyage ,to_Char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) from voyage_port "
						+ " where voyage_id = h.voyage_no and from_port_id = d.pol and port_sequence::int = d.polseq  ),'DD-MM-YYYY') as sailingDt, "
						+ " book_dtl_id as loadingId,mlo,m20 unit20,m40+m45 unit40,pol,pod,fpod from booking_request_detail d, booking_request_header h "
						+ " where h.book_req_id = d.book_req_id and book_dtl_id = ?",
				listinvoice.getSubmitBlno());
		for (Map<String, Object> row : rowsda) {
			sailing_date = String.valueOf(row.get("sailingDt"));
			voyage = String.valueOf(row.get("voyage"));
			chkloading = String.valueOf(row.get("loadingId"));
			loadmlo = String.valueOf(row.get("mlo"));
			unit20 = Integer.parseInt(String.valueOf(row.get("unit20")));
			unit20 = Integer.parseInt(String.valueOf(row.get("unit40")));
			loadpol = String.valueOf(row.get("pol"));
			loadpod = String.valueOf(row.get("pod"));
			loadfpod = String.valueOf(row.get("fpod"));
		}
		ArrayList surchargeList = null;
		ArrayList surchargeTHCList = surchargeTHCList();

		if (!phcPayer.equals("")) {
			surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),
					listinvoice.getSubmitPod(), sector, isSectorQuot, isIsoBased);
		} else {
			surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),
					listinvoice.getSubmitPod(), sector, isSectorQuot, isIsoBased);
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

		String SURCHARGE_CODE_EMPTY_THC = AccountsConstants.SURCHARGE_CODE_EMPTY_THC;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
		// umq thc
		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;

		String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
		String SURCHARGE_CODE_THC = AccountsConstants.SURCHARGE_CODE_THC;
		String SURCHARGE_CODE_OVERWEIGHT = AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;

		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;

		String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;
		String EMERGENCY_COST_RECOVERY_SURCHARGE = AccountsConstants.EMERGENCY_COST_RECOVERY_SURCHARGE;
		String SURCHARGE_CODE_THC_SHANGHAI = AccountsConstants.SURCHARGE_CODE_THC_SHANGHAI;
		String SURCHARGE_CODE_THC_NINGBO = AccountsConstants.SURCHARGE_CODE_THC_NINGBO;
		String SURCHARGE_CODE_THC_CNTAO = AccountsConstants.SURCHARGE_CODE_THC_CNTAO;

		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap hmQuotCurr = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate = 0;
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
			String currentdate = dateFormat.format(new Date());

			List<GeneralInvoiceDetailBean> giDtlList = new ArrayList<>();
			List<GeneralInvoiceDetailBean> giPHCDtlList = new ArrayList<>();
			List<GeneralInvoiceDetailBean> giTHCQAHMDDtlList = new ArrayList<>();
			List<GeneralInvoiceDetailBean> giTHCUMQDtlList = new ArrayList<>();
			List<GeneralInvoiceDetailBean> giSwapTHCDtlList = new ArrayList<>();
			List<GeneralInvoiceDetailBean> giIPAInvList = new ArrayList<>();
//			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
//			Date sailDate = df.parse(listinvoice.getSailingDate());
			for (int i = 0; i < surchargeList.size(); i++) {
				float tot = 0;
				float total = 0;
				float totQuotCurr = 0;
				float totalQuotCurr = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {
					System.out.println("Surcharge :: " + surchargeList.get(i).toString());
					ArrayList lodingContainerList = new ArrayList();

					for (int j = 0; j < containerIdList.size(); j++) {
						System.out.println("Container no :: " + containerNameList.get(j).toString());
						float tmpTotal = 0;

						quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());

						// making qty zero for SC0045 - Thc at QAHMD port fot passing GI

						/* THC UMQASR */
						String listString = StringUtils.join(surchargeList);

						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SHANGHAI)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_NINGBO)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_CNTAO))
								&& listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1")
									&& Integer.parseInt(imcoList.get(2).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2")
									&& Integer.parseInt(imcoList.get(3).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11")
									&& Integer.parseInt(imcoList.get(0).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14")
									&& Integer.parseInt(imcoList.get(1).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(1).toString());
							}

							if (containerIdList.get(j).toString().equals("43")
									|| containerIdList.get(j).toString().equals("52")
									|| containerIdList.get(j).toString().equals("24")
									|| containerIdList.get(j).toString().equals("26")
									|| containerIdList.get(j).toString().equals("53")
									|| containerIdList.get(j).toString().equals("54")) {
								quantity = 0;
							}
							// added by harsha to make uqr thc zero to pass GI

							// /////////BREAKBULK///////
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))
									&& (sectorCompany.equals("C0001") || sectorCompany.equals("C0028")
											|| sectorCompany.equals("C0029"))
									&& surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
//									quantity = gettingQuantityNew(listinvoice.getSubmitBlno(), containerNameList.get(j).toString());
								lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(),
										listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector, isSectorQuot,
										totBrkBULKCntQty, isIsoBased);
								rate = lumpsumrate;
							}
							// ///////////BREAKBULK//////

						}

						/* End */

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(),
								listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), surchargeList.get(i).toString(),
								sector, isSectorQuot, isIsoBased);
//			
						/* OF RATE REDUCING FOR THC JAL ADDED ON 8.9.2016 */

						if (listinvoice.getQuotationNo().equals("QT1654950")) {

							if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)) {

								float m20Rate = 0;
								float m40Rate = 0;
								float m45Rate = 0;

								float d20Rate = 0;
								float d40Rate = 0;
								float d45Rate = 0;
								
								List<Map<String, Object>> rows1 = null;

								if(!listinvoice.getQuotationNo().contains("RR")) {
									//For Quote or Transh Quote
									
									rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getTHCRate, listinvoice.getQuotationNo(),
											listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
								} else if (listinvoice.getQuotationNo().contains("RR")) {
									//For CRR or Transh CRR
									
									rows1 = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.getTHCRate_for_CRR, listinvoice.getQuotationNo(),
											listinvoice.getSubmitPol(), listinvoice.getSubmitPod());
								}
								
								 

								for (Map<String, Object> row2 : rows1) {

									m20Rate = Float.parseFloat(row2.get("M20").toString());
									m40Rate = Float.parseFloat(row2.get("M40").toString());
									m45Rate = Float.parseFloat(row2.get("M45").toString());

									d20Rate = Float.parseFloat(row2.get("D20").toString());
									d40Rate = Float.parseFloat(row2.get("D40").toString());
									d45Rate = Float.parseFloat(row2.get("D45").toString());

								}

								if (containerNameList.get(j).toString().equals("D20")) {
									rate = rate - d20Rate;
								} else if (containerNameList.get(j).toString().equals("D40")) {
									rate = rate - d40Rate;
								} else if (containerNameList.get(j).toString().equals("D45")) {
									rate = rate - d45Rate;
								} else if (containerNameList.get(j).toString().equals("M20")) {
									rate = rate - m20Rate;
								} else if (containerNameList.get(j).toString().equals("M40")) {
									rate = rate - m40Rate;
								} else if (containerNameList.get(j).toString().equals("M45")) {
									rate = rate - m45Rate;
								}

							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OVERWEIGHT)) {
							quantity = 0;
							int count = 0;
							List<Map<String, Object>> rows = jdbcTemplate.queryForList(
									ProformaInvoiceGenerateQuery.GET_VOYAGE_DATA, listinvoice.getSubmitBlno());

							for (Map<String, Object> row : rows) {

								count = Integer.parseInt(String.valueOf(row.get("countdata")));

							}

							String companySer = getcompcodebysector(voyage);
							Integer chkSailDate = 0;
							List<Map<String, Object>> rowsCount = jdbcTemplate.queryForList(
									"select count(*) as rowCnt from (select d.book_dtl_id, to_Char((SELECT eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min) "
											+ " from voyage_port where voyage_id = h.voyage_no and from_port_id = d.pol and port_sequence::int = d.polseq  ),'DD-MM-YYYY')::date as sailing_dt "
											+ " from booking_request_detail d, booking_request_header h where h.book_req_id = d.book_req_id and book_dtl_id = ? ) tt "
											+ " where to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')>=to_date('15-06-2017','dd-mm-YYYY') and to_date(to_char(sailing_dt,'dd-mm-YYYY'),'dd-mm-YYYY')<=to_date('17-07-2017','dd-mm-YYYY') ",
									chkloading);
							for (Map<String, Object> row : rowsCount) {
								chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
							}
							SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");
							String[] dates = sailing_date.split("-");
							String[] sdates = "15-06-2017".split("-");
							Date sdate = new Date(Integer.parseInt(dates[2]), Integer.parseInt(dates[0]),
									Integer.parseInt(dates[1]));
							Date date = sdf.parse("15-06-2017");

							if (Integer.parseInt(dates[2]) >= Integer.parseInt(sdates[2])
									&& Integer.parseInt(dates[1]) >= Integer.parseInt(sdates[2])
									&& Integer.parseInt(dates[0]) > Integer.parseInt(sdates[2])) {
								chdate = true;
							}

							System.out.println("listinvoice.getSubmitVessel()" + listinvoice.getSubmitVessel()
									+ "listinvoice.getQuotationNo()" + listinvoice.getQuotationNo());
							if (listinvoice.getSubmitVessel() != null
									&& !listinvoice.getSubmitVessel().equals("SIMA GENESIS")
									&& !listinvoice.getQuotationNo().contains("QT") && count > 0) {
								System.out.println("N INMAA POD");
								if ((listinvoice.getSubmitPol().equals("INMAA")
										|| listinvoice.getSubmitPol().equals("INKAT")
										|| listinvoice.getSubmitPol().equals("INVTZ")
										|| listinvoice.getSubmitPol().equals("INKRI"))
										&& (listinvoice.getSubmitPod().equals("OMSOH")
												|| listinvoice.getSubmitPod().equals("SAGT")
												|| listinvoice.getSubmitPod().equals("JCT")
												|| listinvoice.getSubmitPod().equals("CICT")
												|| listinvoice.getSubmitPod().equals("AEJE1")
												|| listinvoice.getSubmitPod().equals("AEJE2")
												|| listinvoice.getSubmitPod().equals("AEJE3"))) {
									if (containerIdList.get(j).toString().equals("11")) {
										quantity = Math.round(gettingSlotMessage(listinvoice.getSubmitBlno()));

										rate = gettingRateNew(listinvoice.getQuotationNo(),
												containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(), sector,
												isSectorQuot, isIsoBased);
									}
								}
							}

							if (listinvoice.getSubmitVessel() != null
									&& !listinvoice.getSubmitVessel().equals("SIMA GENESIS")
									&& !listinvoice.getQuotationNo().contains("QT")) {
								System.out.println("INMAA POD " + chkSailDate);
								if ((listinvoice.getSubmitPod().equals("INMAA")) && companySer.equals("C0003")
										&& containerIdList.get(j).toString().equals("11") && chkSailDate > 0) {
									// || listinvoice.getSubmitPol().equals("INMAA")
									quantity = 0;// String.valueOf((int)
													// Double.parseDouble(String.valueOf(9.876543210E9)));
									quantity = Math.round(gettingSlotMessageINMAA(listinvoice.getSubmitBlno()));

									rate = gettingRateNew(listinvoice.getQuotationNo(),
											containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
											listinvoice.getSubmitPod(), surchargeList.get(i).toString(), sector,
											isSectorQuot, isIsoBased);
								}
							}

						}
						/* END */

						/* Code added for OOG at 19.1.16 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG)
								&& !special.equalsIgnoreCase("HALF HEIGHT")) {

							quantity = 0;

							if (Integer.parseInt(OOGSlotClassValue) > 0) {

								if (containerIdList.get(j).toString().equals("11")) {
									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(),
											listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector,
											isSectorQuot, Integer.parseInt(OOGSlotClassValue), isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);
								}

							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_HALFHEIGHT)
								&& special.equalsIgnoreCase("HALF HEIGHT")) {

							int qty = quantity;
							quantity = 0;
							if (Integer.parseInt(OOGSlotClassValue) > 0) {

								if (containerIdList.get(j).toString().equals("11")) {

									quantity = qty;

								}
							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)) {

							if (containerIdList.get(j).toString().equals("55")
									|| containerIdList.get(j).toString().equals("56")
									|| containerIdList.get(j).toString().equals("57")
									|| containerIdList.get(j).toString().equals("58")) {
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

							if (containerIdList.get(j).toString().equals("43")
									|| containerIdList.get(j).toString().equals("52")) {

								if (sectorCompany.equals("C0003")) {

									if (Integer.parseInt(OOGSlotClassValue) > 0 && quantity > 0) {

										float lumpsumRate = 0;

										lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(),
												listinvoice.getSubmitPol(), listinvoice.getSubmitPod(), sector,
												isSectorQuot, Integer.parseInt(OOGSlotClassValue), isIsoBased);
										if (lumpsumRate > 0) {
											// rate = lumpsumRate;
											// rate = (lumpsumRate/quantity);
											tmpTotal = lumpsumRate + (quantity * rate);
											lumpsumrate = lumpsumRate;
										}

									}

								}

							}

						}

						/* SGC for OOG THC */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC)
								&& !special.equalsIgnoreCase("OT/FR IG")) {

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

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC)
								&& special.equalsIgnoreCase("OT/FR IG")) {
							quantity = 0;
						}

						/* End */

						/* SGC for OOG */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getSubmitBlno());

							if (listinvoice.getSubmitPol().matches("UQR|ICT")
									|| listinvoice.getSubmitPod().matches("UQR|ICT")) {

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

						/* End */

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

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

						// ODO S/C 21.6.16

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

							if ((!(containerIdList.get(j).toString().equals("11")))
									&& (!(containerIdList.get(j).toString().equals("14")))) {
								quantity = 0;
							}

						}

						if (surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_RFTHC_IMCO)) {
							////// For reefer IMCO alone///////
							quantity = 0;
							if (containerIdList.get(j).toString().equals("53")) {
								quantity = Integer.parseInt(imcoList.get(6).toString());
							}

							if (containerIdList.get(j).toString().equals("54")) {
								quantity = Integer.parseInt(imcoList.get(7).toString());
							}
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
							ArrayList d20d40idlist = getd20d40id();

							// OOG IMCO 31.3.16

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									// if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									// if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							// END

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
									 * Code changed for MTY IMCO Containers to Take charge from IMCO Surchrge at
									 * 6.3.14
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
									 * Code changed for MTY IMCO Containers to Take charge from IMCO Surchrge at
									 * 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());

								} else {
									quantity = 0;
								}
							}

							// DI45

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
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO))
									&& (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO))
									&& (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getSubmitBlno());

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

							System.out.println(listinvoice.getSubmitPol() + "--" + listinvoice.getSubmitPod());

						}

						if (surchargeList.get(i).toString().equals("SC0034")) {
							if (Integer.parseInt(OOGSlotClassValue) > 0) {
								if ((listinvoice.getSubmitPol().contains("JEA")
										&& (listinvoice.getSubmitPod().equalsIgnoreCase("KWKWI")
												|| listinvoice.getSubmitPod().equalsIgnoreCase("KWSWK")))
										|| (listinvoice.getSubmitPod().contains("JEA")
												&& (listinvoice.getSubmitPol().equalsIgnoreCase("KWKWI")
														|| listinvoice.getSubmitPol().equalsIgnoreCase("KWSWK")))) {
									if (containerIdList.get(j).toString().equals("59")) {
										rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(),
												containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
												listinvoice.getSubmitPod(), surchargeList.get(i).toString(), sector,
												isSectorQuot);

										quantity = Integer.parseInt(OOGSlotClassValue);
									}
								}

							}

						}

						/*
						 * Code Added for MTY IMCO Containers Separation at 1.3.14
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

						/////////// MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

//								quantity = 0;
							if ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")
									&& (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3")))
									|| (listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && (listinvoice
											.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")))) {
								ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());
//								ArrayList d20d40idlist = getd20d40id();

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
							}
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_EMPTY_THC)) {

							quantity = 0;
							ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());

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

							if (containerIdList.get(j).toString().equals("55") && special.equals("FLEXI GENERAL")) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56") && special.equals("FLEXI GENERAL")) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}

						listString = StringUtils.join(surchargeList);
						if (SURCHARGE_CODE_THC.contains(surchargeList.get(i).toString())) {
							// "SC0045,SC0031,SC0030,SC0009,SC0010,SC0018,SC0019,SC0008,SC0014,SC0046";
							if (listString.contains(SURCHARGE_CODE_RF_THC)) {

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
							if (listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

								ArrayList di20di40list = getDI20DI40(listinvoice.getSubmitBlno());
								ArrayList d20d40idlist = getd20d40id();

								if (containerIdList.get(j).toString().equals("57")) {

									quantity = 0;

								}

								if (containerIdList.get(j).toString().equals("58")) {

									quantity = 0;

								}

								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO))
										&& (containerIdList.get(j).toString().equals("53"))) {

									quantity = 0;

								}

								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO))
										&& (containerIdList.get(j).toString().equals("54"))) {

									quantity = 0;

								}

							}
						}

						if ((surchargeList.get(i).toString().matches(
								"SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018"))
								&& (listinvoice.getSubmitPol().matches("UQR")
										|| (listinvoice.getSubmitPod().matches("UQR")))
								&& (listinvoice.getSubmitMlo() != null && !listinvoice.getSubmitMlo().isEmpty() && listinvoice.getSubmitMlo().equalsIgnoreCase("C01280"))) {
							//// removed all THC calculation for ONE customer for UQR ports
							//// alone/////////////
							quantity = 0;
						}

						////////// For IMCO+OOG//////
						if (special.equals("IMCO+OOG") && containerIdList.get(j).toString().matches("43|52")
								&& surchargeList.get(i).toString().matches("SC0025|SC0026|SC0061")) {
							if (surchargeList.get(i).toString().matches("SC0025|SC0026")) {
								if (containerIdList.get(j).toString().matches("43")) {
									quantity = quantity - Integer.parseInt(imcoList.get(14).toString());
								} else if (containerIdList.get(j).toString().matches("52")) {
									quantity = quantity - Integer.parseInt(imcoList.get(15).toString());
								}
							}
							if (surchargeList.get(i).toString().matches("SC0061")) {
								if (containerIdList.get(j).toString().matches("43")) {
									quantity = Integer.parseInt(imcoList.get(14).toString());
								} else if (containerIdList.get(j).toString().matches("52")) {
									quantity = Integer.parseInt(imcoList.get(15).toString());
								}
							}
						}

						if ((!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061"))
								|| (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")
										&& !containerIdList.get(j).toString().matches("43|52"))) {
							quantity = 0;
						}
						////////// For IMCO+OOG//////

						if ((!special.matches("FLEXI AROMATIC WHITE SPIRIT")
								&& surchargeList.get(i).toString().matches("SC0064"))
								|| (special.equals("FLEXI AROMATIC WHITE SPIRIT")
										&& surchargeList.get(i).toString().matches("SC0064")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065"))
								|| (special.equals("FLEXI BASE OIL")
										&& surchargeList.get(i).toString().matches("SC0065")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066"))
								|| (special.equals("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067"))
								|| (special.equals("FLEXI FURNACE OIL")
										&& surchargeList.get(i).toString().matches("SC0067")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI LINEAR ALKYL BENZENE")
								&& surchargeList.get(i).toString().matches("SC0068"))
								|| (special.equals("FLEXI LINEAR ALKYL BENZENE")
										&& surchargeList.get(i).toString().matches("SC0068")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if (!special.matches("TANK SURCHARGE") && !billingTerms.matches("TANK SURCHARGE")
								&& surchargeList.get(i).toString().matches("SC0077")) {
							quantity = 0;
						}
						if (!special.matches("ENTRY AND EXIT SURCHARGE")
								&& !billingTerms.matches("ENTRY AND EXIT SURCHARGE")
								&& surchargeList.get(i).toString().matches("SC0085")) {
							quantity = 0;
						}

						if (!mt_monitor_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0037")
								&& quantity > 0 && rate > 0) {

							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,
									listinvoice.getSailingDate(), mt_monitor_payer);
							for (Map<String, Object> row2 : rows2) {
								if (row2.get("round") != null) {
									mt_monitor_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								mt_monitor_payer_curr = row2.get("currency").toString();
								if ("USD".equals(mt_monitor_payer_curr)) {
									mt_monitor_payer_ex_rate = 1.0;
								}
							}

							GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber("SC0037");
							giDtlBean.setAccountHead(surNum);
							if (containerIdList.get(j).toString().matches("1")) {
								giDtlBean.setNarration(
										quantity + " X 20 MTY @ USD " + quoteWithOtherCurrRateToUSD(listinvoice, rate));
							} else if (containerIdList.get(j).toString().matches("2")) {
								giDtlBean.setNarration(
										quantity + " X 40 MTY @ USD " + quoteWithOtherCurrRateToUSD(listinvoice, rate));
							} else if (containerIdList.get(j).toString().matches("3")) {
								giDtlBean.setNarration(
										quantity + " X 45 MTY @ USD " + quoteWithOtherCurrRateToUSD(listinvoice, rate));
							}

							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate)
									* mt_monitor_payer_ex_rate);
							giDtlBean.setSubAccountCode(surNum.substring(1, 5));
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							// findVatAccount(mt_monitor_payer, surNum,
							// listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), giDtlBean);
							giDtlList.add(giDtlBean);
							quantity = 0;

						}

						if ((surchargeList.get(i).toString()
								.matches("SC0014|SC0018|SC0031|SC0045|SC0055|SC0056|SC0060"))
								&& special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

//											if(!thc_QAHMD_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0045") && quantity>0){
						if (!thc_QAHMD_payer.isEmpty()
								&& surchargeList.get(i).toString().trim().matches("SC0045|SC0025|SC0026|SC0027")
								&& quantity > 0 && rate > 0) {
							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,
									listinvoice.getSailingDate(), thc_QAHMD_payer);
							for (Map<String, Object> row2 : rows2) {
								if (row2.get("round") != null) {
									thc_QAHMD_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								thc_QAHMD_payer_curr = row2.get("currency").toString();
								if ("USD".equals(thc_QAHMD_payer_curr)) {
									thc_QAHMD_payer_ex_rate = 1.0;
								}
							}

							GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity + " X " + containermap.get(containerIdList.get(j))
									+ " @ USD " + quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate)
									* thc_QAHMD_payer_ex_rate);
							giDtlBean.setSubAccountCode(surNum.substring(1, 5));
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							// findVatAccount(thc_QAHMD_payer, surNum,
							// listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), giDtlBean);
							giTHCQAHMDDtlList.add(giDtlBean);
							quantity = 0;

						}

						if ((surchargeList.get(i).toString().equals("SC0012"))
								&& ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")
										&& (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3|AEJE4")))
										|| (listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3|AEJE4") && (listinvoice
												.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT"))))
								&& (containerIdList.get(j).toString().matches("1|2|3"))) {
							// rate=0;
							quantity = 0;
						}

						if (!phcGIpayer.isEmpty() && surchargeList.get(i).toString().equals("SC0012") && quantity > 0
								&& rate > 0) {

							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,
									listinvoice.getSailingDate(), phcGIpayer);
							for (Map<String, Object> row2 : rows2) {
								if (row2.get("round") != null) {
									phcGIpayer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								phcGIpayer_curr = row2.get("currency").toString();
								if ("USD".equals(phcGIpayer_curr)) {
									phcGIpayer_ex_rate = 1.0;
								}
							}

							GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber("SC0012");
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity + " X " + containermap.get(containerIdList.get(j))
									+ " @ USD " + quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(
									quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate) * phcGIpayer_ex_rate);
							giDtlBean.setSubAccountCode(surNum.substring(1, 5));
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							// findVatAccount(phcGIpayer, surNum, listinvoice.getSubmitPol(),
							// listinvoice.getSubmitPod(),giDtlBean);
							giPHCDtlList.add(giDtlBean);
							quantity = 0;

						}

						if (!IPA_payer.isEmpty() && surchargeList.get(i).toString().equals("SC0074") && quantity > 0
								&& rate > 0) {

							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,
									listinvoice.getSailingDate(), IPA_payer);
							for (Map<String, Object> row2 : rows2) {
								if (row2.get("round") != null) {
									IPA_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								IPA_payer_curr = row2.get("currency").toString();
								if ("USD".equals(IPA_payer_curr)) {
									IPA_payer_ex_rate = 1.0;
								}
							}

							GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber("SC0074");
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity + " X " + containermap.get(containerIdList.get(j))
									+ " @ USD " + quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(
									quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate) * IPA_payer_ex_rate);
							giDtlBean.setSubAccountCode(surNum.substring(1, 5));
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							// findVatAccount(IPA_payer, surNum, listinvoice.getSubmitPol(),
							// listinvoice.getSubmitPod(),giDtlBean);
							giIPAInvList.add(giDtlBean);
							quantity = 0;

						}

						if (!thc_UQR_payer.isEmpty()
								&& surchargeList.get(i).toString().matches("SC0014|SC0025|SC0026|SC0027")
								&& quantity > 0 && rate > 0) {

							List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(InvoiceGenerateQuery.getExrate,
									listinvoice.getSailingDate(), thc_UQR_payer);
							for (Map<String, Object> row2 : rows2) {
								if (row2.get("round") != null) {
									thc_UQR_payer_ex_rate = Double.parseDouble(row2.get("round").toString());
								}
								thc_UQR_payer_curr = row2.get("currency").toString();
								if ("USD".equals(thc_UQR_payer_curr)) {
									thc_UQR_payer_ex_rate = 1.0;
								}
							}

							GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity + " X " + containermap.get(containerIdList.get(j))
									+ " @ USD " + quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(
									quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate) * thc_UQR_payer_ex_rate);
							giDtlBean.setSubAccountCode(surNum.substring(1, 5));
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							// findVatAccount(thc_UQR_payer, surNum,
							// listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), giDtlBean);
							giTHCUMQDtlList.add(giDtlBean);
							quantity = 0;

						}

						if ((billingTerms.contains("SWAP") || special.contains("SWAP"))
								&& !listinvoice.getSubmitPayer().isEmpty()
								&& new ArrayList<>(surchargeTHCList).contains(surchargeList.get(i).toString())
								&& quantity > 0 && rate > 0) {

							GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
							String surNum = getSurchargeNumber(surchargeList.get(i).toString());
							giDtlBean.setAccountHead(surNum);
							giDtlBean.setNarration(quantity + " X " + containermap.get(containerIdList.get(j))
									+ " @ USD " + quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setBcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate));
							giDtlBean.setTcAmount(quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate)
									* Double.parseDouble(listinvoice.getExRate()));
							giDtlBean.setSubAccountCode(surNum.substring(1, 5));
							giDtlBean.setVoyageCode(voyage);
							giDtlBean.setSectorCode(sector);
							giDtlBean.setVesselCode(listinvoice.getSubmitVesselName());
							// findVatAccount(listinvoice.getSubmitPayer(), surNum,
							// listinvoice.getSubmitPol(),listinvoice.getSubmitPod(), giDtlBean);
							giSwapTHCDtlList.add(giDtlBean);
							quantity = 0;

						}

						boolean isDiscount = checkRateForDiscount(rate, surchargeList.get(i).toString(),
								listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());

						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))
								&& (sectorCompany.equals("C0001") || sectorCompany.equals("C0028")
										|| sectorCompany.equals("C0029"))
								&& surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
							ArrayList condtllist = new ArrayList();
							quantity = gettingQuantityNew(listinvoice.getSubmitBlno(),
									containerNameList.get(j).toString());
							lumpsumrate = gettingLumpsumRate(listinvoice.getQuotationNo(), listinvoice.getSubmitPol(),
									listinvoice.getSubmitPod(), sector, isSectorQuot, totBrkBULKCntQty, isIsoBased);
							rate = lumpsumrate;
							condtllist.add(containerIdList.get(j).toString());
							condtllist.add(String.valueOf(totBrkBULKCntQty));
							condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, rate));
							condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, lumpsumrate));
							condtllist.add(rate);
							System.out.println("Rate-" + containerIdList.get(j).toString() + "-" + totBrkBULKCntQty
									+ "-" + rate + "-" + lumpsumrate);
							lodingContainerList.add(condtllist);
						} else {
							if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))
									&& (sectorCompany.equals("C0001") || sectorCompany.equals("C0028")
											|| sectorCompany.equals("C0029"))
									&& !surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
								lumpsumrate = 0;
							}
							if (quantity > 0 && isDiscount && rate != 0) {
								if ((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE))
										&& sector.matches("UAE-UMQ")
										&& listinvoice.getSubmitMlo().equalsIgnoreCase("C00207")
										&& containerIdList.get(j).toString().equals("43")) {
									if (Integer.parseInt(OOGSlotClassValue) > 0) {
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(OOGSlotClassValue));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, rate / 2));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, lumpsumrate));
										condtllist.add(rate / 2);
										lodingContainerList.add(condtllist);
									}
									if (quantity - Integer.parseInt(OOGSlotClassValue) > 0) {
										ArrayList condtllist = new ArrayList();
										condtllist.add(containerIdList.get(j).toString());
										condtllist.add(String.valueOf(quantity - Integer.parseInt(OOGSlotClassValue)));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, rate));
										condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, lumpsumrate));
										condtllist.add(rate);
										lodingContainerList.add(condtllist);
									}

								} else {
									ArrayList condtllist = new ArrayList();
									condtllist.add(containerIdList.get(j).toString());
									condtllist.add(String.valueOf(quantity));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, rate));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, lumpsumrate));
									condtllist.add(rate);
//										System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
									lodingContainerList.add(condtllist);
								}
							}
						}
						if ((rate < 0 || rate == -1 || rate == -999) && !isDiscount) {
							rate = 0;
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG)
								&& sectorCompany.equals("C0003")) {
							// rate=0;
							quantity = 0;
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY")) {
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ))
								&& !special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

						// Here multipling the qty and rate for every container
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM"))
								&& (sectorCompany.equals("C0001") || sectorCompany.equals("C0028")
										|| sectorCompany.equals("C0029"))
								&& surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
							total = quoteWithOtherCurrRateToUSD(listinvoice, rate);
							totalQuotCurr = rate;
						} else {
							total = quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate);
							totalQuotCurr = quantity * rate;
						}

						if (tmpTotal > 0) {
							total = quoteWithOtherCurrRateToUSD(listinvoice, tmpTotal);
							totalQuotCurr = tmpTotal;
						}
						// System.out.println("TOTAL"+total);
						tot = tot + total;
						totQuotCurr = totQuotCurr + totalQuotCurr;
						// System.out.println("TOT"+tot);
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
							break;
						} else if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
							surchargeList.clear();
							surchargeList.add("SC0001");
							surchargeList.add("SC0018");
						}
						
						if(quantity> 0 && rate > 0 ) {
							
							provdescription=provdescription+"\n"+quantity+" X "+containermap.get(containerIdList.get(j))+" @ USD "+rate+"="+quantity*rate;
						
						}
					}

					wholetotal = wholetotal + Float.parseFloat(fractionTruncating(tot));

					if (lodingContainerList.size() > 0) {
						surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
					}

					hm.put(surchargeList.get(i), String.valueOf(fractionTruncating(tot)));
					hmQuotCurr.put(surchargeList.get(i), String.valueOf(fractionTruncating(totQuotCurr)));
				}

			}

			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));

			if (wholetotal > 0) {
				
				int rows = jdbcTemplate.update(ProformaInvoiceAmountQueryUtil.ADD_PROFORMA_PRO_AMOUNT, listinvoice.getSubmitBlno(),listinvoice.getSubmitVessel(),
						listinvoice.getSubmitVoyageId(),wholetotal,provdescription,listinvoice.getQuotationNo(),userId);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();

		}
		return String.valueOf(wholetotal);
	}

	public boolean checkRateForDiscount(float rate, String surId, String qtnNo, String pol, String pod) {
		boolean isDiscount = false;
		////// /// qtnNo param included for future purpose/////
//		For BAF discount exactly rate is -1...BAF. for baf null is -999
//		Jebel ali to Sharjah vv
//		Jebel ali to Khalifa vv
//		Jebel ali to Ajman vv
//		Jebel ali to Umm al Quwain vv
//		Khalifa to Ajman vv
//		Khalifa to Sharjah vv
		try {
			if (rate > 0) {
				isDiscount = true;
			} else {
				if (rate == -999) {
					///// considered as null value for invoicing///
					isDiscount = false;
				} else if (surId.equals("SC0011") && rate != -1 && rate != 0) {
					isDiscount = true;
				} else if (surId.equals("SC0011") && rate == -1 && rate != 0) {
					isDiscount = true;
				} else {
					isDiscount = false;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isDiscount;
	}

	public String getcompcodebysector(String submitVoyageId) throws CustomException {
		String companyCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getcompanycode,
					submitVoyageId);
			for (Map<String, Object> row : rows) {
				companyCode = row.get("sec_company_code").toString();
			}

		} catch (DataAccessException e) {
			// LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}
		return companyCode;
	}

	private String getPhcPayer(String quotationNo, String pol, String pod) throws SQLException {

		ArrayList surchargeList = new ArrayList();
		String phcPayer = "";

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			if(!quotationNo.contains("RR")) {
				//For Quote or Transh Quote
			
			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(ProformaInvoiceGenerateQuery.GET_PHC_PAYER_MISMATCH, quotationNo, pol, pod);
			for (Map<String, Object> row : rows) {

				if (row.get("phc_payer") != null)
					phcPayer = row.get("phc_payer").toString();

			}
			} else if (quotationNo.contains("RR")) {
				//For Quote or Transh Quote
				
				List<Map<String, Object>> rows = jdbcTemplate
						.queryForList(ProformaInvoiceAmountQueryUtil.GET_PHC_PAYER_MISMATCH_for_CRR, quotationNo, pol, pod);
				
				for (Map<String, Object> row : rows) {

					if (row.get("phc_payer") != null)
						phcPayer = row.get("phc_payer").toString();

				}
				
			}
			

		} catch (Exception e) {
			e.printStackTrace();

		}
		return phcPayer;
	}

	private String getAmountBBOPreview(ProformaInvoiceGenerationList listinvoice, String userId, String company,
			boolean chktax) throws SQLException {

		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getReversePol(),
				listinvoice.getReversePod());
		String sector = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSector,
				new Object[] { listinvoice.getSubmitBlno() }, String.class);
		boolean isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV,
				new Object[] { sector, listinvoice.getReversePol(), listinvoice.getReversePod() }, Boolean.class);
		///// to check either POL or POd based ISO
		if (isIsoBased == false) {
			isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,
					new Object[] { sector, listinvoice.getReversePol(), listinvoice.getReversePod() }, Boolean.class);
		}

//			if(sector.matches("BMS|JJS|UAE-UMQ") && (listinvoice.getReversePol().contains("JEA") || listinvoice.getReversePod().contains("JEA") ) ){
//				isIsoBased = true;
//			}
//			if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (listinvoice.getReversePol().matches("JCT|CICT|SAGT") || listinvoice.getReversePod().matches("JCT|CICT|SAGT") ) ){
//				isIsoBased = true;
//			}
//			if(sector.matches("GALEX|CISC|CSC") && (listinvoice.getReversePol().matches("MYPKL|MYPKG") || listinvoice.getReversePod().matches("MYPKL|MYPKG") ) ){
//				isIsoBased = true;
//			}
		ArrayList surchargeList = null;

		if (!phcPayer.equals("")) {
			surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getReversePol(),
					listinvoice.getReversePod(), "", false, isIsoBased);
		} else {
			surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getReversePol(),
					listinvoice.getReversePod(), "", false, isIsoBased);
		}

		// surchargeList(listinvoice.getQuotationNo(), listinvoice.getReversePol(),
		// listinvoice.getReversePod());

		ArrayList containerList = new ArrayList();

		ArrayList container_List = containerList();
		ArrayList containerIdList = (ArrayList) container_List.get(0);
		ArrayList containerNameList = (ArrayList) container_List.get(1);
		HashMap<String, String> containermap = (HashMap<String, String>) container_List.get(2);

		String special = getSpecialTerm(listinvoice.getReverseBlno());

		String billingTerms = getSpecialTerm(listinvoice.getSubmitBlno());

		String OOGSlotClassValue = getOOGSlotValue(listinvoice.getReverseBlno());

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

		String SURCHARGE_CODE_EMPTY_THC = AccountsConstants.SURCHARGE_CODE_EMPTY_THC;

		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;

		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;

		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;

		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;

		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate = 0;

		boolean isSectorQuot = false;

		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getQuotSector,
				listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod(), sector);

		for (Map<String, Object> row3 : rows5) {

			if (row3.get("sector") != null) {
				isSectorQuot = true;
			}

		}

		try {

			ArrayList imcoList = getDI20DI40(listinvoice.getReverseBlno());
			String imcoRemarks = "";

			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}

			for (int i = 0; i < surchargeList.size(); i++) {
				System.out.println("Surcharge Id - " + surchargeList.get(i).toString());
				float tot = 0;
				float total = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {

					ArrayList lodingContainerList = new ArrayList();

					for (int j = 0; j < containerIdList.size(); j++) {
						System.out.println("Container Id - " + containerNameList.get(j).toString());
						quantity = gettingQuantityNew(listinvoice.getReverseBlno(),
								containerNameList.get(j).toString());

						/* THC UMQASR */
						String listString = StringUtils.join(surchargeList);
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD))
								&& listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1")
									&& Integer.parseInt(imcoList.get(2).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2")
									&& Integer.parseInt(imcoList.get(3).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11")
									&& Integer.parseInt(imcoList.get(0).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14")
									&& Integer.parseInt(imcoList.get(1).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(1).toString());
							}

							if (containerIdList.get(j).toString().equals("43")
									|| containerIdList.get(j).toString().equals("52")
									|| containerIdList.get(j).toString().equals("24")
									|| containerIdList.get(j).toString().equals("26")
									|| containerIdList.get(j).toString().equals("53")
									|| containerIdList.get(j).toString().equals("54")) {
								quantity = 0;
							}

						}

						/* End */

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(),
								listinvoice.getReversePol(), listinvoice.getReversePod(),
								surchargeList.get(i).toString(), sector, isSectorQuot, isIsoBased);

						/* Code added for OOG at 19.1.16 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG)) {

							quantity = 0;

							if (Integer.parseInt(OOGSlotClassValue) > 0) {

								if (containerIdList.get(j).toString().equals("11")) {

									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(),
											listinvoice.getReversePol(), listinvoice.getReversePod(), sector,
											isSectorQuot, Integer.parseInt(OOGSlotClassValue), isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);

								}

							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)) {

							if (containerIdList.get(j).toString().equals("55")
									|| containerIdList.get(j).toString().equals("56")
									|| containerIdList.get(j).toString().equals("57")
									|| containerIdList.get(j).toString().equals("58")) {
								quantity = 0;
							}

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

							if (containerIdList.get(j).toString().equals("11")) {
								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
								}

								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
								}

							}

							if (containerIdList.get(j).toString().equals("14")) {

								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
								}

								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
								}
							}

						}

						/* SGC for OOG THC */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC)
								&& !special.equals("OT/FR IG")) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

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

						/* End */

						/* SGC for OOG */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

							if (listinvoice.getReversePol().matches("UQR|ICT")
									|| listinvoice.getReversePod().matches("UQR|ICT")) {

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

						/* End */

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getReverseBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(3).toString()) > 0) {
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

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();

							// OOG IMCO 31.3.16

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									// if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									// if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							// END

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
									 * Code changed for MTY IMCO Containers to Take charge from IMCO Surchrge at
									 * 6.3.14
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
									 * Code changed for MTY IMCO Containers to Take charge from IMCO Surchrge at
									 * 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());
								} else {
									quantity = 0;
								}
							}

							// here fetch RI20,RI40 values
							HashMap Imcomap = new HashMap();
							// Imcomap =
							// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
							Imcomap = getValueRI20RI40(listinvoice.getReverseBlno());

							String RI20QTY = null;
							String RI40QTY = null;
							if (Imcomap.isEmpty()) {
								RI20QTY = "0";
								RI40QTY = "0";
							} else {
								RI20QTY = String.valueOf(Imcomap.get("RI20"));
								RI40QTY = String.valueOf(Imcomap.get("RI40"));
							}
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO))
									&& (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO))
									&& (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}

							if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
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
							/*
							 * String listString = StringUtils.join(surchargeList); if
							 * (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) &&
							 * listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC) &&
							 * (listinvoice.getReversePol().equals("QAHMD") ||
							 * (listinvoice.getReversePod().equals("QAHMD")))){
							 * 
							 * quantity = 0;
							 * 
							 * }
							 */
						}

						/*
						 * Code Added for MTY IMCO Containers Separation at 1.3.14
						 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

							quantity = 0;
							if (!ImcoFiveOne) {
								ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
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

						// /////////MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

//								quantity = 0;
							if ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")
									&& (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3")))
									|| (listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && (listinvoice
											.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")))) {
								ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());
								// ArrayList d20d40idlist = getd20d40id();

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
							}
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_EMPTY_THC)) {

							quantity = 0;
							ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());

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
						}

						/* Code Added for IMCO 5.1 at 23.12.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

							quantity = 0;

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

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
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();
							quantity = 0;

							if (containerIdList.get(j).toString().equals("55") && special.equals("FLEXI GENERAL")) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56") && special.equals("FLEXI GENERAL")) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}

						// Here if we have qty and rate,these are stored in
						// invoice container details table
						// System.out.println("Container=
						// "+containerIdList.get(j).toString()+" Qty =
						// "+String.valueOf(quantity)+" Rate =
						// "+String.valueOf(rate));
						if (quantity > 0 && rate > 0) {
							ArrayList condtllist = new ArrayList();
							condtllist.add(containerIdList.get(j).toString());
							condtllist.add(String.valueOf(quantity));
							condtllist.add(String.valueOf(rate));
							condtllist.add(String.valueOf(lumpsumrate));
							lodingContainerList.add(condtllist);

						}

						if (rate == -1) {
							rate = 0;
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY")) {
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ))
								&& !special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().equals("SC0014")
								|| surchargeList.get(i).toString().equals("SC0031")
								|| surchargeList.get(i).toString().equals("SC0045")) && special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().matches(
								"SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018"))
								&& (listinvoice.getSubmitPol().matches("UQR")
										|| (listinvoice.getSubmitPod().matches("UQR")))
								&& (listinvoice.getSubmitMlo().equalsIgnoreCase("C01280"))) {
							//// removed all THC calculation for ONE customer for UQR ports
							//// alone/////////////
							quantity = 0;
						}

						////////// For IMCO+OOG//////
						if (special.equals("IMCO+OOG") && containerIdList.get(j).toString().matches("43|52")
								&& surchargeList.get(i).toString().matches("SC0025|SC0026|SC0061")) {
							if (surchargeList.get(i).toString().matches("SC0025|SC0026")) {
								if (containerIdList.get(j).toString().matches("43")) {
									quantity = quantity - Integer.parseInt(imcoList.get(14).toString());
								} else if (containerIdList.get(j).toString().matches("52")) {
									quantity = quantity - Integer.parseInt(imcoList.get(15).toString());
								}
							}
							if (surchargeList.get(i).toString().matches("SC0061")) {
								if (containerIdList.get(j).toString().matches("43")) {
									quantity = Integer.parseInt(imcoList.get(14).toString());
								} else if (containerIdList.get(j).toString().matches("52")) {
									quantity = Integer.parseInt(imcoList.get(15).toString());
								}
							}
						}

						if ((!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061"))
								|| (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")
										&& !containerIdList.get(j).toString().matches("43|52"))) {
							quantity = 0;
						}
						////////// For IMCO+OOG//////

						if ((!special.matches("FLEXI AROMATIC WHITE SPIRIT")
								&& surchargeList.get(i).toString().matches("SC0064"))
								|| (special.equals("FLEXI AROMATIC WHITE SPIRIT")
										&& surchargeList.get(i).toString().matches("SC0064")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065"))
								|| (special.equals("FLEXI BASE OIL")
										&& surchargeList.get(i).toString().matches("SC0065")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066"))
								|| (special.equals("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067"))
								|| (special.equals("FLEXI FURNACE OIL")
										&& surchargeList.get(i).toString().matches("SC0067")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI LINEAR ALKYL BENZENE")
								&& surchargeList.get(i).toString().matches("SC0068"))
								|| (special.equals("FLEXI LINEAR ALKYL BENZENE")
										&& surchargeList.get(i).toString().matches("SC0068")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if (!special.matches("TANK SURCHARGE") && !billingTerms.matches("TANK SURCHARGE")
								&& surchargeList.get(i).toString().matches("SC0077")) {
							quantity = 0;
						}
						if (!special.matches("ENTRY AND EXIT SURCHARGE")
								&& !billingTerms.matches("ENTRY AND EXIT SURCHARGE")
								&& surchargeList.get(i).toString().matches("SC0085")) {
							quantity = 0;
						}

//							if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//									 && surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") ) || 
//									(special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//											&& surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") && !containerIdList.get(j).toString().matches("55|56"))  ){
//								quantity = 0;
//							}

						// Here multipling the qty and rate for every container
						total = quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate);
						// System.out.println("TOTAL"+total);
						tot = tot + total;
						// System.out.println("TOT"+tot);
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
			}

			// Here the total is for particualr one invoice
			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));

			if (wholetotal > 0) {

				String invoiceNumber = listinvoice.getInvoiceNumber();
				listinvoice.setInvoiceNumber(invoiceNumber);

				// int inscount = insertInvoice(invoiceNumber, listinvoice,
				// String.valueOf(wholetotal), userId, company, chktax);

				String accountHead = getAccountHead(listinvoice.getSubmitPayer());
				String exchangeRate = "1";

				// here store the amt on general ledger
				// callGLHeader(listinvoice, wholetotal, accountHead, company, chktax); --
				// Commented to add the VAT in header of GL.

				try {
					int slno = 1;
					try {
						// slno =
						// jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.SELECT_INV_MAX_SLNO_PREVIEW,new
						// Object[]{invoiceNumber},Integer.class);
					} catch (EmptyResultDataAccessException e) {
					}

					double totalUSDTaxAmount = 0;
					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = getSurchargeNumber(surchargeList.get(k).toString());

						exchangeRate = String.valueOf(listinvoice.getExRate());
						// getExRate(listinvoice.getInvoicePayer());

						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) > 0) {

							// Commented to add vat details in proforma_invoice_con_dtl table.
							/*
							 * ArrayList condtllist = (ArrayList)
							 * surchargeContainerMap.get(surchargeList.get(k).toString());
							 * 
							 * for (int cnt = 0; cnt < condtllist.size(); cnt++) { ArrayList condtlvallist =
							 * (ArrayList) condtllist.get(cnt); //CMA, POL=AEJE1,POD=SOBBO,
							 * addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(),
							 * surchargeList.get(k).toString(),
							 * Integer.parseInt(condtlvallist.get(1).toString()),
							 * Float.parseFloat(condtlvallist.get(2).toString()),
							 * listinvoice.getReversePol(),listinvoice.getReversePod(),
							 * Float.parseFloat(condtlvallist.get(3).toString())); }
							 */

							double totwithExrate = Double.parseDouble(caltotal) * Double.parseDouble(exchangeRate);

							double settotal = Double.parseDouble(caltotal);
							// jdbcTemplate.update(ProformaInvoiceGenerateQuery.addInvoice3Preview,
							// invoiceNumber, slno, surNum, exchangeRate, settotal, totwithExrate);
							++slno;

							// Insert VAT Details in invoice DUBAI...

							if ("C0001".equals(company) || "C0028".equals(company)) {
								if (!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPol()))
										&& !"".equalsIgnoreCase(
												CommonUtil.returnEmptyForNull(listinvoice.getSubmitPod()))
										&& !"".equalsIgnoreCase(
												CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer()))) {

									/*
									 * String allInRate =
									 * jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.CHK_ALL_IN_RATE,new
									 * Object[]{listinvoice.getQuotationNo()},String.class);
									 * 
									 * String portChk =
									 * "select count(*) from ( select  country_id from port_master where  port_code in ('"
									 * +listinvoice.getSubmitPol()+"' , '"+listinvoice.getSubmitPod()+"') ) A";
									 * 
									 * int countryCnt = jdbcTemplate.queryForObject(portChk,Integer.class);
									 */

									String clientType = jdbcTemplate.queryForObject(
											ProformaInvoiceGenerateQuery.CLIENT_TYPE,
											new Object[] { listinvoice.getSubmitPayer() }, String.class);

									String serviceType = jdbcTemplate.queryForObject(
											ProformaInvoiceGenerateQuery.SERVICE_TYPE, new Object[] { surNum },
											String.class);

									/*
									 * if("Y".equalsIgnoreCase(allInRate)){ serviceType = "Freight Service"; }
									 */

									String serviceProvided = "";

									if (listinvoice.getSubmitPod().matches(
											"AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")
											&& listinvoice.getSubmitPol().matches(
													"AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) { // UAE
										// PORTS
										// check..

										serviceProvided = "domestic";

									} else {

										if ("Freight Service".equalsIgnoreCase(serviceType.trim())) {
											serviceProvided = "Both";

										} else {

											if (listinvoice.getSubmitPod().matches(
													"AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) // UAE
												// PORTS
												// check..
												serviceProvided = "domestic";
											else
												serviceProvided = "international";
										}
									}

									List<Map<String, Object>> rows = jdbcTemplate.queryForList(
											ProformaInvoiceGenerateQuery.GET_TAX,
											new Object[] { serviceType, serviceProvided, clientType });
									for (Map row : rows) {
										if (row.get("tax_type") != null) {
											listinvoice.setTaxCode(row.get("tax_type").toString().trim());
											listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
											listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
										}
									}

									double taxtotwithExrate = totwithExrate
											* (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

									double taxsettotal = settotal
											* (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

									// jdbcTemplate.update(ProformaInvoiceGenerateQuery.addInvoice3Preview,
									// invoiceNumber, slno, listinvoice.getTaxAccount(), surNum, taxsettotal,
									// taxtotwithExrate);
									++slno;

									totalUSDTaxAmount = totalUSDTaxAmount + taxsettotal;

									/// Insert Invoice Coontainer Details with VAT

									ArrayList condtllist = (ArrayList) surchargeContainerMap
											.get(surchargeList.get(k).toString());

//									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//										// CMA, POL=AEJE1,POD=SOBBO,
//										addInvoiceConDtlPreview(invoiceNumber, condtlvallist.get(0).toString(),
//												surchargeList.get(k).toString(),
//												Integer.parseInt(condtlvallist.get(1).toString()),
//												Float.parseFloat(condtlvallist.get(2).toString()),
//												listinvoice.getReversePol(), listinvoice.getReversePod(),
//												Float.parseFloat(condtlvallist.get(3).toString()),
//												listinvoice.getTaxCode(), listinvoice.getTaxPerc(), exchangeRate);
//									}

								}
							} else {

								ArrayList condtllist = (ArrayList) surchargeContainerMap
										.get(surchargeList.get(k).toString());

//								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//									// CMA, POL=AEJE1,POD=SOBBO,
//									addInvoiceConDtlPreview(invoiceNumber, condtlvallist.get(0).toString(),
//											surchargeList.get(k).toString(),
//											Integer.parseInt(condtlvallist.get(1).toString()),
//											Float.parseFloat(condtlvallist.get(2).toString()),
//											listinvoice.getReversePol(), listinvoice.getReversePod(),
//											Float.parseFloat(condtlvallist.get(3).toString()), "", "", exchangeRate);
//								}
							}
						}

					}

					if ("C0002".equals(company) && chktax) {
						double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * wholetotal;

						float serviceTaxL = Float.parseFloat(fractionTruncating(
								Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));
						float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));
						float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

						float serviceTaxUSD = Float.parseFloat(fractionTruncating((wholetotal * 12) / 100));
						float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
						float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));

						ArrayList InvTaxlist = new ArrayList();
						ProformaInvoiceServiceTAX invTax = new ProformaInvoiceServiceTAX();
						invTax.setInvTaxAC("20020011");
						invTax.setInvTaxLocal(serviceTaxL);
						invTax.setInvTaxUSD(serviceTaxUSD);
						InvTaxlist.add(invTax);
						ProformaInvoiceServiceTAX invTax1 = new ProformaInvoiceServiceTAX();
						invTax1.setInvTaxAC("20020012");
						invTax1.setInvTaxLocal(educationCESSL);
						invTax1.setInvTaxUSD(educationCESSUSD);
						InvTaxlist.add(invTax1);
						ProformaInvoiceServiceTAX invTax2 = new ProformaInvoiceServiceTAX();
						invTax2.setInvTaxAC("20020013");
						invTax2.setInvTaxLocal(Higher_edu_cessL);
						invTax2.setInvTaxUSD(Higher_edu_cessUSD);
						InvTaxlist.add(invTax2);

						Iterator ite = InvTaxlist.iterator();
						while (ite.hasNext()) {
							ProformaInvoiceServiceTAX invtax2 = (ProformaInvoiceServiceTAX) ite.next();

							// int cnt =
							// jdbcTemplate.update(ProformaInvoiceGenerateQuery.addInvoice3Preview, slno,
							// invtax2.getInvTaxAC(),
							// String.valueOf(listinvoice.getExRate()), invtax2.getInvTaxUSD(),
							// invtax2.getInvTaxLocal());
							++slno;
						}

					} // getAmountBBO

					wholetotal += totalUSDTaxAmount;

					// general ledger
					// jdbcTemplate.update(ProformaInvoiceGenerateQuery.UPDATE_INVOICE_HDR_PREVIEW,invoiceNumber,invoiceNumber,invoiceNumber);

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return String.valueOf(wholetotal);

	}

	private String getAccountHead(String payerid) {
		String accountHead = "";
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List sectorList = new ArrayList();

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getAccount,
					payerid);

			for (Map<String, Object> row : rows) {
				accountHead = row.get("ACCT_HEAD_CODE").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return accountHead;

	}

	private String getAmountBBO(ProformaInvoiceGenerationList listinvoice, String userId, String company,
			boolean chktax) throws SQLException {

		String special = getSpecialTerm(listinvoice.getSubmitBlno());

		String billingTerms = getBillingTerms(listinvoice.getSubmitBlno());
		String sector = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.getBlSector,
				new Object[] { listinvoice.getSubmitBlno() }, String.class);

		String phcPayer = getPhcPayer(listinvoice.getQuotationNo(), listinvoice.getReversePol(),
				listinvoice.getReversePod());
		boolean isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV,
				new Object[] { sector, listinvoice.getReversePol(), listinvoice.getReversePod() }, Boolean.class);
		///// to check either POL or POd based ISO
		if (isIsoBased == false) {
			isIsoBased = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.check_ISO_BASED_INV_EITHER_POL_OR_POD,
					new Object[] { sector, listinvoice.getReversePol(), listinvoice.getReversePod() }, Boolean.class);
		}

//			if(sector.matches("BMS|JJS|UAE-UMQ") && (listinvoice.getReversePol().contains("JEA") || listinvoice.getReversePod().contains("JEA") ) ){
//				isIsoBased = true;
//			}
//			if(sector.matches("CSC|CCG SERVICE|TCT|IWCS") && (listinvoice.getReversePol().matches("JCT|CICT|SAGT") || listinvoice.getReversePod().matches("JCT|CICT|SAGT") ) ){
//				isIsoBased = true;
//			}
//			if(sector.matches("GALEX|CISC|CSC") && (listinvoice.getReversePol().matches("MYPKL|MYPKG") || listinvoice.getReversePod().matches("MYPKL|MYPKG") ) ){
//				isIsoBased = true;
//			}
		ArrayList surchargeList = null;

		if (!phcPayer.equals("")) {
			surchargeList = surchargeListWithoutThc(listinvoice.getQuotationNo(), listinvoice.getReversePol(),
					listinvoice.getReversePod(), "", false, isIsoBased);
		} else {
			surchargeList = surchargeList(listinvoice.getQuotationNo(), listinvoice.getReversePol(),
					listinvoice.getReversePod(), "", false, isIsoBased);
		}

		// surchargeList(listinvoice.getQuotationNo(), listinvoice.getReversePol(),
		// listinvoice.getReversePod());

		ArrayList containerList = new ArrayList();

		ArrayList container_List = containerList();
		ArrayList containerIdList = (ArrayList) container_List.get(0);
		ArrayList containerNameList = (ArrayList) container_List.get(1);
		HashMap<String, String> containermap = (HashMap<String, String>) container_List.get(2);

		String OOGSlotClassValue = getOOGSlotValue(listinvoice.getReverseBlno());

		String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
		String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

		String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
		String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

		String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
		String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
		String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

		String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
		String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

		String SURCHARGE_CODE_EMPTY_THC = AccountsConstants.SURCHARGE_CODE_EMPTY_THC;

		String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;

		String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
		String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;

		String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
		String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;

		String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;

		String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;

		String EMERGENCY_COST_RECOVERY_SURCHARGE = AccountsConstants.EMERGENCY_COST_RECOVERY_SURCHARGE;
		String SURCHARGE_CODE_THC_SHANGHAI = AccountsConstants.SURCHARGE_CODE_THC_SHANGHAI;
		String SURCHARGE_CODE_THC_NINGBO = AccountsConstants.SURCHARGE_CODE_THC_NINGBO;
		String SURCHARGE_CODE_THC_CNTAO = AccountsConstants.SURCHARGE_CODE_THC_CNTAO;

		ResultSet rs1 = null;
		HashMap hm = new HashMap();
		HashMap hmQuotCurr = new HashMap();
		HashMap surchargeContainerMap = new HashMap();
		int quantity = 0;

		float slotloss = 0;
		float rate = 0;
		float wholetotal = 0;
		float ofrate = 0;
		float lumpsumrate = 0;

		boolean isSectorQuot = false;

		List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getQuotSector,
				listinvoice.getQuotationNo(), listinvoice.getReversePol(), listinvoice.getReversePod(), sector);

		for (Map<String, Object> row3 : rows5) {

			if (row3.get("sector") != null) {
				isSectorQuot = true;
			}

		}

		try {

			ArrayList imcoList = getDI20DI40(listinvoice.getReverseBlno());
			String imcoRemarks = "";

			String chkRemarks = "imco 5.1";
			String chkRemarks1 = "imco5.1";
			boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
			if (!ImcoFiveOne) {
				ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
			}

			SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			Date sailDate = df.parse(listinvoice.getSailingDate());
			for (int i = 0; i < surchargeList.size(); i++) {
				System.out.println("Surcharge Id - " + surchargeList.get(i).toString());
				float tot = 0;
				float total = 0;
				float totQuotCurr = 0;
				float totalQuotCurr = 0;
				if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {

					ArrayList lodingContainerList = new ArrayList();

					for (int j = 0; j < containerIdList.size(); j++) {
						System.out.println("Container Id - " + containerNameList.get(j).toString());
						quantity = gettingQuantityNew(listinvoice.getReverseBlno(),
								containerNameList.get(j).toString());

						/* THC UMQASR */
						String listString = StringUtils.join(surchargeList);
						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SHANGHAI)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_NINGBO)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_CNTAO))
								&& listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

							if (containerIdList.get(j).toString().equals("1")
									&& Integer.parseInt(imcoList.get(2).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(2).toString());
							}

							if (containerIdList.get(j).toString().equals("2")
									&& Integer.parseInt(imcoList.get(3).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(3).toString());
							}

							if (containerIdList.get(j).toString().equals("11")
									&& Integer.parseInt(imcoList.get(0).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(0).toString());
							}

							if (containerIdList.get(j).toString().equals("14")
									&& Integer.parseInt(imcoList.get(1).toString()) > 0) {
								quantity = quantity - Integer.parseInt(imcoList.get(1).toString());
							}

							if (containerIdList.get(j).toString().equals("43")
									|| containerIdList.get(j).toString().equals("52")
									|| containerIdList.get(j).toString().equals("24")
									|| containerIdList.get(j).toString().equals("26")
									|| containerIdList.get(j).toString().equals("53")
									|| containerIdList.get(j).toString().equals("54")) {
								quantity = 0;
							}

						}

						/* End */

						rate = gettingRateNew(listinvoice.getQuotationNo(), containerNameList.get(j).toString(),
								listinvoice.getReversePol(), listinvoice.getReversePod(),
								surchargeList.get(i).toString(), sector, isSectorQuot, isIsoBased);

						/* Code added for OOG at 19.1.16 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG)) {

							quantity = 0;

							if (Integer.parseInt(OOGSlotClassValue) > 0) {

								if (containerIdList.get(j).toString().equals("11")) {

									float lumpsumRate = 0;

									lumpsumRate = gettingLumpsumRate(listinvoice.getQuotationNo(),
											listinvoice.getReversePol(), listinvoice.getReversePod(), sector,
											isSectorQuot, Integer.parseInt(OOGSlotClassValue), isIsoBased);

									if (lumpsumRate > 0) {
										rate = lumpsumRate;
									}

									quantity = Integer.parseInt(OOGSlotClassValue);

								}

							}

						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)) {

							if (containerIdList.get(j).toString().equals("55")
									|| containerIdList.get(j).toString().equals("56")
									|| containerIdList.get(j).toString().equals("57")
									|| containerIdList.get(j).toString().equals("58")) {
								quantity = 0;
							}

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

							if (containerIdList.get(j).toString().equals("11")) {
								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
								}

								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
								}

							}

							if (containerIdList.get(j).toString().equals("14")) {

								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
								}

								if (imcoflexilist.size() > 0 && Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
									quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
								}
							}

						}

						/* SGC for OOG THC */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC)
								&& !special.equals("OT/FR IG")) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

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

						/* End */

						/* SGC for OOG */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {

							quantity = 0;

							ArrayList getOOGQty = getOOGQty(listinvoice.getReverseBlno());

							if (listinvoice.getReversePol().matches("UQR|ICT")
									|| listinvoice.getReversePod().matches("UQR|ICT")) {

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

						/* End */

						/* New Code added on 9.11.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

							quantity = 0;

							ArrayList referQtyList = getReeferQty(listinvoice.getReverseBlno());

							ArrayList d20d40idlist = getd20d40id();

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(0).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(0).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(1).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(1).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(2).toString()) > 0) {
									quantity = Integer.parseInt(referQtyList.get(2).toString());

								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
								if (referQtyList.size() > 0 && Integer.parseInt(referQtyList.get(3).toString()) > 0) {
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

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
								|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
							quantity = 0;

							ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();

							// OOG IMCO 31.3.16

							if (containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
									// if(special.equals("IMOOG20")){
									quantity = Integer.parseInt(di20di40list.get(14).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("52")) {
								if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
									// if(special.equals("IMOOG40")){
									quantity = Integer.parseInt(di20di40list.get(15).toString());
									// }
								} else {
									quantity = 0;
								}
							}

							// END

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
									 * Code changed for MTY IMCO Containers to Take charge from IMCO Surchrge at
									 * 6.3.14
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
									 * Code changed for MTY IMCO Containers to Take charge from IMCO Surchrge at
									 * 6.3.14
									 */
									// quantity = 0;
									quantity = Integer.parseInt(di20di40list.get(3).toString());
								} else {
									quantity = 0;
								}
							}

							// here fetch RI20,RI40 values
							HashMap Imcomap = new HashMap();
							// Imcomap =
							// getingContQtyValueForRI20RI40(listinvoice.getSubmitBlno());
							Imcomap = getValueRI20RI40(listinvoice.getReverseBlno());

							String RI20QTY = null;
							String RI40QTY = null;
							if (Imcomap.isEmpty()) {
								RI20QTY = "0";
								RI40QTY = "0";
							} else {
								RI20QTY = String.valueOf(Imcomap.get("RI20"));
								RI40QTY = String.valueOf(Imcomap.get("RI40"));
							}
							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO))
									&& (containerIdList.get(j).toString().equals("53"))) {
								if (!"null".equals(RI20QTY)) {
									quantity = Integer.parseInt(RI20QTY);
								} else {
									quantity = 0;

								}
							}

							if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO))
									&& (containerIdList.get(j).toString().equals("54"))) {

								if (!"null".equals(RI40QTY)) {
									quantity = Integer.parseInt(RI40QTY);

								} else {

									quantity = 0;
								}
							}

							if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
									&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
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
							/*
							 * String listString = StringUtils.join(surchargeList); if
							 * (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) &&
							 * listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC) &&
							 * (listinvoice.getReversePol().equals("QAHMD") ||
							 * (listinvoice.getReversePod().equals("QAHMD")))){
							 * 
							 * quantity = 0;
							 * 
							 * }
							 */
						}

						/*
						 * Code Added for MTY IMCO Containers Separation at 1.3.14
						 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

							quantity = 0;
							if (!ImcoFiveOne) {
								ArrayList di20di40list = getDI20DI40(listinvoice.getReverseBlno());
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

						// /////////MT CONTAINERCHARGES//////////
						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

//								quantity = 0;
							if ((listinvoice.getSubmitPol().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")
									&& (listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3")))
									|| (listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3") && (listinvoice
											.getSubmitPod().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")))) {
								ArrayList di20di40list = gettingQuantity(listinvoice.getSubmitBlno());
								// ArrayList d20d40idlist = getd20d40id();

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
							}
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_EMPTY_THC)) {

							quantity = 0;
							ArrayList di20di40list = gettingQuantity(listinvoice.getReverseBlno());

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
						}
						/* Code Added for IMCO 5.1 at 23.12.15 */

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

							quantity = 0;

							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());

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
							ArrayList imcoflexilist = getIMCOFLEXI(listinvoice.getReverseBlno());
							ArrayList d20d40idlist = getd20d40id();
							quantity = 0;

							if (containerIdList.get(j).toString().equals("55") && special.equals("FLEXI GENERAL")) {
								if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(0).toString());
								} else {
									quantity = 0;
								}
							}

							if (containerIdList.get(j).toString().equals("56") && special.equals("FLEXI GENERAL")) {
								if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
									quantity = Integer.parseInt(imcoflexilist.get(1).toString());
								} else {
									quantity = 0;
								}
							}

						}

						Date parDate = df.parse("09/12/2019");
						if (sailDate.compareTo(parDate) >= 0) {
							if (sector.matches("GALEX|CIX") && (surchargeList.get(i).toString().matches("SC0059"))) {
								//////// reefer to be 1.5 times of D type container rates/////////
								if (containerIdList.get(j).toString().matches("24|26")) {
									rate = rate * ((float) 1.50);
								}
							}
						}

						if ((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE))
								|| (surchargeList.get(i).toString().matches("SC0059|SC0011"))) {
							//////// added slot loss along with oog quantity/////////
							Date bafDate = df.parse("17/12/2019");
							if (surchargeList.get(i).toString().matches("SC0011") && !sector.matches("GALEX|CIX")
									&& sailDate.compareTo(bafDate) >= 0) {
								///// to allow default oog20 qty alone, excluding slot loss/////
							} else if (surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE)
									&& sailDate.compareTo(bafDate) >= 0
									&& ((listinvoice.getSubmitPol()
											.matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR")
											&& listinvoice.getSubmitPod().matches("AEJE1|AEJE2|AEJE3"))
											|| (listinvoice.getSubmitPol().matches("AEJE1|AEJE2|AEJE3")
													&& listinvoice.getSubmitPod().matches(
															"ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR"))
											|| (sector.matches("CCG SERVICE|IWCS")))) {
								///// to allow default oog20 qty alone, excluding slot loss/////
							} else {
								if (containerIdList.get(j).toString().equals("43")) {
									quantity = quantity
											+ Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
									rate = gettingRateNewSlotLoss(listinvoice.getQuotationNo(),
											containerNameList.get(j).toString(), listinvoice.getSubmitPol(),
											listinvoice.getSubmitPod(), surchargeList.get(i).toString(), sector,
											isSectorQuot);
								}
							}
						}

						// Here if we have qty and rate,these are stored in
						// invoice container details table
						// System.out.println("Container=
						// "+containerIdList.get(j).toString()+" Qty =
						// "+String.valueOf(quantity)+" Rate =
						// "+String.valueOf(rate));

						boolean isDiscount = checkRateForDiscount(rate, surchargeList.get(i).toString(),
								listinvoice.getQuotationNo(), listinvoice.getSubmitPol(), listinvoice.getSubmitPod());

						if (quantity > 0 && isDiscount && rate != 0) {
							if ((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE))
									&& sector.matches("UAE-UMQ")
									&& listinvoice.getSubmitMlo().equalsIgnoreCase("C00207")
									&& containerIdList.get(j).toString().equals("43")) {
								if (Integer.parseInt(OOGSlotClassValue) > 0) {
									ArrayList condtllist = new ArrayList();
									condtllist.add(containerIdList.get(j).toString());
									condtllist.add(String.valueOf(OOGSlotClassValue));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, rate / 2));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, lumpsumrate));
									condtllist.add(rate / 2);
									lodingContainerList.add(condtllist);
								}
								if (quantity - Integer.parseInt(OOGSlotClassValue) > 0) {
									ArrayList condtllist = new ArrayList();
									condtllist.add(containerIdList.get(j).toString());
									condtllist.add(String.valueOf(quantity - Integer.parseInt(OOGSlotClassValue)));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, rate));
									condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, lumpsumrate));
									condtllist.add(rate);
									lodingContainerList.add(condtllist);
								}

							} else {
								ArrayList condtllist = new ArrayList();
								condtllist.add(containerIdList.get(j).toString());
								condtllist.add(String.valueOf(quantity));
								condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, rate));
								condtllist.add(quoteWithOtherCurrRateToUSD(listinvoice, lumpsumrate));
								condtllist.add(rate);
//									System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
								lodingContainerList.add(condtllist);
							}
						}

						if ((rate < 0 || rate == -1 || rate == -999) && !isDiscount) {
							rate = 0;
						}

						if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY")) {
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR)
								|| surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ))
								&& !special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().equals("SC0014")
								|| surchargeList.get(i).toString().equals("SC0031")
								|| surchargeList.get(i).toString().equals("SC0045")) && special.equals("OT/FR IG")) {
							// rate=0;
							quantity = 0;
						}

						if ((surchargeList.get(i).toString().matches(
								"SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018"))
								&& (listinvoice.getSubmitPol().matches("UQR")
										|| (listinvoice.getSubmitPod().matches("UQR")))
								&& (listinvoice.getSubmitMlo().equalsIgnoreCase("C01280"))) {
							//// removed all THC calculation for ONE customer for UQR ports
							//// alone/////////////
							quantity = 0;
						}

						////////// For IMCO+OOG//////
						if (special.equals("IMCO+OOG") && containerIdList.get(j).toString().matches("43|52")
								&& surchargeList.get(i).toString().matches("SC0025|SC0026|SC0061")) {
							if (surchargeList.get(i).toString().matches("SC0025|SC0026")) {
								if (containerIdList.get(j).toString().matches("43")) {
									quantity = quantity - Integer.parseInt(imcoList.get(14).toString());
								} else if (containerIdList.get(j).toString().matches("52")) {
									quantity = quantity - Integer.parseInt(imcoList.get(15).toString());
								}
							}
							if (surchargeList.get(i).toString().matches("SC0061")) {
								if (containerIdList.get(j).toString().matches("43")) {
									quantity = Integer.parseInt(imcoList.get(14).toString());
								} else if (containerIdList.get(j).toString().matches("52")) {
									quantity = Integer.parseInt(imcoList.get(15).toString());
								}
							}
						}

						if ((!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061"))
								|| (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")
										&& !containerIdList.get(j).toString().matches("43|52"))) {
							quantity = 0;
						}
						////////// For IMCO+OOG//////

						if ((!special.matches("FLEXI AROMATIC WHITE SPIRIT")
								&& surchargeList.get(i).toString().matches("SC0064"))
								|| (special.equals("FLEXI AROMATIC WHITE SPIRIT")
										&& surchargeList.get(i).toString().matches("SC0064")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI BASE OIL") && surchargeList.get(i).toString().matches("SC0065"))
								|| (special.equals("FLEXI BASE OIL")
										&& surchargeList.get(i).toString().matches("SC0065")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066"))
								|| (special.equals("FLEXI BITUMEN") && surchargeList.get(i).toString().matches("SC0066")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI FURNACE OIL") && surchargeList.get(i).toString().matches("SC0067"))
								|| (special.equals("FLEXI FURNACE OIL")
										&& surchargeList.get(i).toString().matches("SC0067")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if ((!special.matches("FLEXI LINEAR ALKYL BENZENE")
								&& surchargeList.get(i).toString().matches("SC0068"))
								|| (special.equals("FLEXI LINEAR ALKYL BENZENE")
										&& surchargeList.get(i).toString().matches("SC0068")
										&& !containerIdList.get(j).toString().matches("55|56"))) {
							quantity = 0;
						}
						if (!special.matches("TANK SURCHARGE") && !billingTerms.matches("TANK SURCHARGE")
								&& surchargeList.get(i).toString().matches("SC0077")) {
							quantity = 0;
						}
						if (!special.matches("ENTRY AND EXIT SURCHARGE")
								&& !billingTerms.matches("ENTRY AND EXIT SURCHARGE")
								&& surchargeList.get(i).toString().matches("SC0085")) {
							quantity = 0;
						}
//							if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//									 && surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") ) || 
//									(special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
//											&& surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") && !containerIdList.get(j).toString().matches("55|56"))  ){
//								quantity = 0;
//							}

						// Here multipling the qty and rate for every container
						total = quantity * quoteWithOtherCurrRateToUSD(listinvoice, rate);
						// System.out.println("TOTAL"+total);
						tot = tot + total;
						// System.out.println("TOT"+tot);
						totalQuotCurr = quantity * rate;
						totQuotCurr = totQuotCurr + totalQuotCurr;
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
					hmQuotCurr.put(surchargeList.get(i), String.valueOf(fractionTruncating(totQuotCurr)));

				}
			}

			// Here the total is for particualr one invoice
			wholetotal = Float.parseFloat(fractionTruncating(wholetotal));

			if (wholetotal > 0) {

				String invoiceNumber = listinvoice.getInvoiceNumber();
				listinvoice.setInvoiceNumber(invoiceNumber);

				// int inscount = insertInvoice(invoiceNumber, listinvoice,
				// String.valueOf(wholetotal), userId, company, chktax);

				String accountHead = getAccountHead(listinvoice.getSubmitPayer());
				String exchangeRate = "1";

				// here store the amt on general ledger
				// callGLHeader(listinvoice, wholetotal, accountHead, company, chktax); --
				// Commented to add the VAT in header of GL.

				try {
					int slno = 1;
					try {
						slno = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.SELECT_INV_MAX_SLNO,
								new Object[] { invoiceNumber }, Integer.class);
					} catch (EmptyResultDataAccessException e) {
					}

					double totalUSDTaxAmount = 0;
					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = getSurchargeNumber(surchargeList.get(k).toString());

						exchangeRate = String.valueOf(listinvoice.getExRate());
						// getExRate(listinvoice.getInvoicePayer());

						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) != 0) {

							// Commented to add vat details in proforma_invoice_con_dtl table.
							/*
							 * ArrayList condtllist = (ArrayList)
							 * surchargeContainerMap.get(surchargeList.get(k).toString());
							 * 
							 * for (int cnt = 0; cnt < condtllist.size(); cnt++) { ArrayList condtlvallist =
							 * (ArrayList) condtllist.get(cnt); //CMA, POL=AEJE1,POD=SOBBO,
							 * addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(),
							 * surchargeList.get(k).toString(),
							 * Integer.parseInt(condtlvallist.get(1).toString()),
							 * Float.parseFloat(condtlvallist.get(2).toString()),
							 * listinvoice.getReversePol(),listinvoice.getReversePod(),
							 * Float.parseFloat(condtlvallist.get(3).toString())); }
							 */

							double totwithExrate = Double.parseDouble(caltotal) * Double.parseDouble(exchangeRate);
							if (!listinvoice.getQuoteCurrency().equals("USD")) {
								totwithExrate = Double.parseDouble(hmQuotCurr.get(surchargeList.get(k)).toString());
							}
							double settotal = Double.parseDouble(caltotal);
							jdbcTemplate.update(ProformaInvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, surNum,
									exchangeRate, settotal, totwithExrate);
							++slno;

							// Insert VAT Details in invoice DUBAI...

							if ("C0001".equals(company) || "C0028".equals(company)) {
								if (!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(listinvoice.getSubmitPol()))
										&& !"".equalsIgnoreCase(
												CommonUtil.returnEmptyForNull(listinvoice.getSubmitPod()))
										&& !"".equalsIgnoreCase(
												CommonUtil.returnEmptyForNull(listinvoice.getSubmitPayer()))) {

									/*
									 * String allInRate =
									 * jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.CHK_ALL_IN_RATE,new
									 * Object[]{listinvoice.getQuotationNo()},String.class);
									 * 
									 * String portChk =
									 * "select count(*) from ( select  country_id from port_master where  port_code in ('"
									 * +listinvoice.getSubmitPol()+"' , '"+listinvoice.getSubmitPod()+"') ) A";
									 * 
									 * int countryCnt = jdbcTemplate.queryForObject(portChk,Integer.class);
									 */

									String clientType = jdbcTemplate.queryForObject(
											ProformaInvoiceGenerateQuery.CLIENT_TYPE,
											new Object[] { listinvoice.getSubmitPayer() }, String.class);

									String serviceType = jdbcTemplate.queryForObject(
											ProformaInvoiceGenerateQuery.SERVICE_TYPE, new Object[] { surNum },
											String.class);

									/*
									 * if("Y".equalsIgnoreCase(allInRate)){ serviceType = "Freight Service"; }
									 */

									String serviceProvided = "";

									if (listinvoice.getSubmitPod().matches(
											"AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")
											&& listinvoice.getSubmitPol().matches(
													"AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) { // UAE
																																			// PORTS
																																			// check..

										serviceProvided = "domestic";

									} else {

										if ("Freight Service".equalsIgnoreCase(serviceType.trim())) {
											serviceProvided = "Both";

										} else {

											if (listinvoice.getSubmitPod().matches(
													"AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) // UAE
																																			// PORTS
																																			// check..
												serviceProvided = "domestic";
											else
												serviceProvided = "international";
										}
									}

									List<Map<String, Object>> rows = jdbcTemplate.queryForList(
											ProformaInvoiceGenerateQuery.GET_TAX,
											new Object[] { serviceType, serviceProvided, clientType });
									for (Map row : rows) {
										if (row.get("tax_type") != null) {
											listinvoice.setTaxCode(row.get("tax_type").toString().trim());
											listinvoice.setTaxPerc(row.get("tax_perc").toString().trim());
											listinvoice.setTaxAccount(row.get("tax_account_id").toString().trim());
										}
									}

									double taxtotwithExrate = totwithExrate
											* (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

									double taxsettotal = settotal
											* (Double.parseDouble(listinvoice.getTaxPerc()) / 100);

									jdbcTemplate.update(ProformaInvoiceGenerateQuery.addInvoice3, invoiceNumber, slno,
											listinvoice.getTaxAccount(), surNum, taxsettotal, taxtotwithExrate);
									++slno;

									totalUSDTaxAmount = totalUSDTaxAmount + taxsettotal;

									/// Insert Invoice Coontainer Details with VAT

									ArrayList condtllist = (ArrayList) surchargeContainerMap
											.get(surchargeList.get(k).toString());

//									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//										// CMA, POL=AEJE1,POD=SOBBO,
//										addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(),
//												surchargeList.get(k).toString(),
//												Integer.parseInt(condtlvallist.get(1).toString()),
//												Float.parseFloat(condtlvallist.get(2).toString()),
//												listinvoice.getReversePol(), listinvoice.getReversePod(),
//												Float.parseFloat(condtlvallist.get(3).toString()),
//												listinvoice.getTaxCode(), listinvoice.getTaxPerc(), exchangeRate,
//												Float.parseFloat(condtlvallist.get(4).toString()), listinvoice);
//									}

								}
							} else {

								ArrayList condtllist = (ArrayList) surchargeContainerMap
										.get(surchargeList.get(k).toString());

//								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
//									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//									// CMA, POL=AEJE1,POD=SOBBO,
//									addInvoiceConDtl(invoiceNumber, condtlvallist.get(0).toString(),
//											surchargeList.get(k).toString(),
//											Integer.parseInt(condtlvallist.get(1).toString()),
//											Float.parseFloat(condtlvallist.get(2).toString()),
//											listinvoice.getReversePol(), listinvoice.getReversePod(),
//											Float.parseFloat(condtlvallist.get(3).toString()), "", "", exchangeRate,
//											Float.parseFloat(condtlvallist.get(4).toString()), listinvoice);
//								}
							}
						}

					}

					if ("C0002".equals(company) && chktax) {
						double finaltotalWithExrate = Double.parseDouble(listinvoice.getExRate()) * wholetotal;

						float serviceTaxL = Float.parseFloat(fractionTruncating(
								Float.parseFloat(Double.toString((finaltotalWithExrate * 12) / 100))));
						float educationCESSL = Float.parseFloat(fractionTruncating((serviceTaxL * 2) / 100));
						float Higher_edu_cessL = Float.parseFloat(fractionTruncating((serviceTaxL * 1) / 100));

						float serviceTaxUSD = Float.parseFloat(fractionTruncating((wholetotal * 12) / 100));
						float educationCESSUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 2) / 100));
						float Higher_edu_cessUSD = Float.parseFloat(fractionTruncating((serviceTaxUSD * 1) / 100));

						ArrayList InvTaxlist = new ArrayList();
						ProformaInvoiceServiceTAX invTax = new ProformaInvoiceServiceTAX();
						invTax.setInvTaxAC("20020011");
						invTax.setInvTaxLocal(serviceTaxL);
						invTax.setInvTaxUSD(serviceTaxUSD);
						InvTaxlist.add(invTax);
						ProformaInvoiceServiceTAX invTax1 = new ProformaInvoiceServiceTAX();
						invTax1.setInvTaxAC("20020012");
						invTax1.setInvTaxLocal(educationCESSL);
						invTax1.setInvTaxUSD(educationCESSUSD);
						InvTaxlist.add(invTax1);
						ProformaInvoiceServiceTAX invTax2 = new ProformaInvoiceServiceTAX();
						invTax2.setInvTaxAC("20020013");
						invTax2.setInvTaxLocal(Higher_edu_cessL);
						invTax2.setInvTaxUSD(Higher_edu_cessUSD);
						InvTaxlist.add(invTax2);

						Iterator ite = InvTaxlist.iterator();
						while (ite.hasNext()) {
							ProformaInvoiceServiceTAX invtax2 = (ProformaInvoiceServiceTAX) ite.next();

							int cnt = jdbcTemplate.update(ProformaInvoiceGenerateQuery.addInvoice3, slno,
									invtax2.getInvTaxAC(), String.valueOf(listinvoice.getExRate()),
									invtax2.getInvTaxUSD(), invtax2.getInvTaxLocal());
							++slno;
						}

					} // getAmountBBO

					wholetotal += totalUSDTaxAmount;

					// here store the amt on general ledger
					// callGLHeader(listinvoice, wholetotal, accountHead, company, chktax);

					// general ledger
					jdbcTemplate.update(ProformaInvoiceGenerateQuery.UPDATE_INVOICE_HDR, invoiceNumber, invoiceNumber,
							invoiceNumber);

					// 04-02-2017
					// jdbcTemplate.update(ProformaInvoiceGenerateQuery.UPDATE_LEDGER_DTLS,
					// listinvoice.getSubmitVoyageId(),listinvoice.getSubmitVesselName(),listinvoice.getSubmitPol(),
					// listinvoice.getSubmitPod(),listinvoice.getSubmitMlo(),listinvoice.getSubmitPayer(),listinvoice.getSectorCode(),
					// listinvoice.getInvoiceNumber());

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		return String.valueOf(wholetotal);

	}

	private ArrayList surchargeListWithoutThc(String quotationNo, String pol, String pod, String blSector,
			boolean sectorFlag, boolean isIsoBased) throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = null;
			
			if(!quotationNo.contains("RR")) {
				//For Quote or Transh Quote
			if (sectorFlag) {
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.surchargeWithoutThcSector, quotationNo,
						pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, quotationNo, pol,
						pod);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.surchargeWithoutThcSector_Iso,
							quotationNo, pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod,
							quotationNo, pol, pod);
				}
			} else {
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.surchargeWithoutThc, quotationNo, pol,
						pod, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.surchargeWithoutThc_Iso, quotationNo,
							pol, pod, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod);
				}
			}
			} else if (quotationNo.contains("RR")) {
				//For CRR or Trans CRR
				if (sectorFlag) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.surchargeWithoutThcSector_for_CRR, quotationNo,
							pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, quotationNo, pol,
							pod);
					if ((rows == null || rows.size() == 0) && isIsoBased) {
						rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.surchargeWithoutThcSector_Iso_for_CRR,
								quotationNo, pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod,
								quotationNo, pol, pod);
					}
				} else {
					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.surchargeWithoutThc_for_CRR, quotationNo, pol,
							pod, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod);
					if ((rows == null || rows.size() == 0) && isIsoBased) {
						rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.surchargeWithoutThc_Iso_for_CRR, quotationNo,
								pol, pod, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod);
					}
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

	private ArrayList surchargeList(String quotationNo, String pol, String pod, String blSector, boolean sectorFlag,
			boolean isIsoBased) throws SQLException {
		ArrayList surchargeList = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = null;
			
			if(!quotationNo.contains("RR")) {
				//For Quote or Transh Quote
			if (sectorFlag) {
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.surchargeNewSector, quotationNo, pol, pod,
						blSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, quotationNo, pol, pod);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.surchargeNewSector_Iso, quotationNo,
							pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, quotationNo,
							pol, pod);
				}
			} else {
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.surchargeNew, quotationNo, pol, pod,
						quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.surchargeNew_Iso, quotationNo, pol,
							pod, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod);
				}
			}

		} else if (quotationNo.contains("RR")) {
			//For CRR or Trans CRR
			if (sectorFlag) {
				rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.surchargeNewSector_for_CRR, quotationNo, pol, pod,
						blSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, quotationNo, pol, pod);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.surchargeNewSector_Iso_for_CRR, quotationNo,
							pol, pod, blSector, quotationNo, pol, pod, blSector, quotationNo, pol, pod, quotationNo,
							pol, pod);
				}
			} else {
				rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.surchargeNew_for_CRR, quotationNo, pol, pod,
						quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.surchargeNew_Iso_for_CRR, quotationNo, pol,
							pod, quotationNo, pol, pod, quotationNo, pol, pod, quotationNo, pol, pod);
				}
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

	private ArrayList containerList() throws SQLException {

		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();
		HashMap<String, String> map = new HashMap<>();

		try {
			List<Map<String, Object>> rows = jdbcTemplate
					.queryForList(ProformaInvoiceGenerateQuery.getContainerDetailsNew);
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.oogslotclassquery,
					blno);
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getsurcode);
			for (Map<String, Object> row : rows) {
				surcode = row.get("SUR_CODE").toString();
			}
		} catch (Exception e) {
		}
		return surcode;
	}

	/* End */

	private ArrayList getDI20DI40(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.DI20DI40ValueQuery,
					blno);
			for (Map<String, Object> row : rows) {
				String remarks = "";
				String special = "";

				if (row.get("REMARKS") != null)
					remarks = row.get("REMARKS").toString();

				if (row.get("SPECIAL") != null)
					special = row.get("SPECIAL").toString();

				vallist.add(row.get("DI20").toString());
				vallist.add(row.get("DI40").toString());
				vallist.add(row.get("mi20").toString());
				vallist.add(row.get("mi40").toString());
				vallist.add(row.get("FLEXI_20").toString());

				vallist.add(remarks);
				vallist.add(row.get("RI20").toString());
				vallist.add(row.get("RI40").toString());

				vallist.add(row.get("IMCO_20").toString());
				vallist.add(row.get("IMCO_40").toString());

				vallist.add(row.get("FLEXI_40").toString());

				vallist.add(row.get("OOG20").toString());
				vallist.add(row.get("OOG40").toString());

				vallist.add(special);

				vallist.add(row.get("OOGI20").toString());
				vallist.add(row.get("OOGI40").toString());

				vallist.add(row.get("ODO20").toString());
				vallist.add(row.get("ODO40").toString());

				vallist.add(row.get("DI45").toString());

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	private int gettingQuantityNew(String blno, String contid) {
		int quantity = 0;
		ResultSet rs1 = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQtyNew,
					blno);

			for (Map<String, Object> row : rows) {
				if (row.get(contid) != null)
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
			weight = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_CONTAINER_WEIGHT,
					new Object[] { blno }, Float.class);
			if (weight == 0) {
				weight = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_CONTAINER_WEIGHT1,
						new Object[] { blno }, Float.class);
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
			weight = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_CONTAINER_WEIGHT_INMAA,
					new Object[] { blno }, Float.class);
			if (weight == 0) {
				weight = jdbcTemplate.queryForObject(ProformaInvoiceGenerateQuery.GET_CONTAINER_WEIGHT1_INMAA,
						new Object[] { blno }, Float.class);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return weight;
	}

	private float gettingRateNew(String quotnum, String contType, String pol, String pod, String surid, String blSector,
			boolean sectorFlag, boolean isIsoBased) {
		float rate = 0;
		float rate1 = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}

		try {

			List<Map<String, Object>> rows = null;
			
			if(!quotnum.contains("RR")) {
				//For Quote or Transh Quote
			
			if (sectorFlag) {

				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNewSector, quotnum, pol, pod,
						surid, blSector, quotnum, pol, pod, surid, blSector, quotnum, surid);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNewSector_Iso, quotnum,
							pol, pod, surid, blSector, quotnum, pol, pod, surid, blSector, quotnum, surid);
				}
			} else {
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotnum, pol, pod, surid,
						quotnum, pol, pod, surid, quotnum, surid);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew_ISO, quotnum, pol,
							pod, surid, quotnum, pol, pod, surid, quotnum, surid);
				}
			}
			
			} else if (quotnum.contains("RR")) {
				//For CRR or Trans CRR
				
				if (sectorFlag) {

					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.quoteChargesNewSector_for_CRR, quotnum, pol, pod,
							surid, blSector, quotnum, pol, pod, surid, blSector, quotnum, surid);
					if ((rows == null || rows.size() == 0) && isIsoBased) {
						rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.quoteChargesNewSector_Iso_for_CRR, quotnum,
								pol, pod, surid, blSector, quotnum, pol, pod, surid, blSector, quotnum, surid);
					}
				} else {
					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.quoteChargesNew_for_CRR, quotnum, pol, pod, surid,
							quotnum, pol, pod, surid, quotnum, surid);
					if ((rows == null || rows.size() == 0) && isIsoBased) {
						rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.quoteChargesNew_ISO_for_CRR, quotnum, pol,
								pod, surid, quotnum, pol, pod, surid, quotnum, surid);
					}
				}
				
			}

			for (Map<String, Object> row : rows) {
				if (row.get(contType) != null) {
					rate = Float.parseFloat(row.get(contType).toString());
					int decimalPlace = 2;
					BigDecimal bd = new BigDecimal(Float.toString(rate));
					bd = bd.setScale(decimalPlace, BigDecimal.ROUND_HALF_UP);
					System.out.println(bd.floatValue());
					rate1 = bd.floatValue();

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate1;
	}

	private float gettingLumpsumRate(String quotnum, String pol, String pod, String blSector, boolean sectorFlag,
			int slotLossCount, boolean isIsoBased) {
		float rate = 0;

		try {

			List<Map<String, Object>> rows = null;
			
			if(!quotnum.contains("RR")) {
				//For Quote or Transh Quote
			if (sectorFlag) {

				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getLumpSumRateSector, slotLossCount,
						slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getLumpSumRateSector_Iso,
							slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
				}
			} else {

				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getLumpSumRate, slotLossCount,
						slotLossCount, slotLossCount, quotnum, pol, pod);
				if ((rows == null || rows.size() == 0) && isIsoBased) {
					rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getLumpSumRate_Iso, slotLossCount,
							slotLossCount, slotLossCount, quotnum, pol, pod);
				}
			}
			
			} else if (quotnum.contains("RR")) {
				//For CRR or Trans CRR
				if (sectorFlag) {

					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.getLumpSumRateSector_for_CRR, slotLossCount,
							slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
					if ((rows == null || rows.size() == 0) && isIsoBased) {
						rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.getLumpSumRateSector_Iso_for_CRR,
								slotLossCount, slotLossCount, slotLossCount, quotnum, pol, pod, blSector);
					}
				} else {

					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.getLumpSumRate_for_CRR, slotLossCount,
							slotLossCount, slotLossCount, quotnum, pol, pod);
					if ((rows == null || rows.size() == 0) && isIsoBased) {
						rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.getLumpSumRate_Iso_for_CRR, slotLossCount,
								slotLossCount, slotLossCount, quotnum, pol, pod);
					}
				}
				
			}

			for (Map<String, Object> row : rows) {
				if (row.get("lumpsum") != null) {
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

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.DI20DI40ValueQuery,
					blno);

			for (Map<String, Object> row : rows) {
				mapp.put("RI20", row.get("RI20").toString());
				mapp.put("RI40", row.get("RI40").toString());

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mapp;
	}

	private ArrayList getIMCOFLEXI(String blno) {
		ArrayList vallist = new ArrayList();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.DI20DI40ValueQuery,
					blno);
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQty, blno,
					contid);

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

	private float gettingRate(String quotnum, String contid, String pol, String pod, String surid) {
		float rate = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteCharges,
					quotnum, contid, pol, pod, surid);

			for (Map<String, Object> row : rows) {
				rate = Float.parseFloat(row.get("RATE").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}

	private ArrayList getOOGQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_OOG_QTY, blno);
			for (Map<String, Object> row : rows) {

				vallist.add(row.get("OOG20").toString());
				vallist.add(row.get("OOG40").toString());

			}

		} catch (Exception e) {
		}
		return vallist;
	}

	private ArrayList getReeferQty(String blno) {
		ArrayList vallist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.GET_REFER_QTY,
					blno);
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

	private ArrayList getd20d40id() {

		ArrayList d20d40idlist = new ArrayList();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getIdforD20);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.getIdforD40);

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

	private float gettingRateNewSlotLoss(String quotnum, String contType, String pol, String pod, String surid,
			String blSector, boolean sectorFlag) {
		float rate = 0;
		if (contType.matches("R20|OOG20|RI20|FLEXI_20|IMCO_20")) {
			contType = "D20";
		} else if (contType.matches("R40|OOG40|RI40|FLEXI_40|IMCO_40")) {
			contType = "D40";
		}
		contType = "D20";
		try {

			List<Map<String, Object>> rows = null;
			
			if(!quotnum.contains("RR")) {
				//For Quote or Transh Quote

			if (sectorFlag) {

				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNewSector, quotnum, pol, pod,
						surid, blSector, quotnum, pol, pod, surid, blSector, quotnum, surid);

			} else {
				rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.quoteChargesNew, quotnum, pol, pod, surid,
						quotnum, pol, pod, surid, quotnum, surid);

			}
			
			} else if(quotnum.contains("RR")) {
				//For CRR or Transh CRR
				
				if (sectorFlag) {

					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.quoteChargesNewSector_for_CRR, quotnum, pol, pod,
							surid, blSector, quotnum, pol, pod, surid, blSector, quotnum, surid);

				} else {
					rows = jdbcTemplate.queryForList(ProformaInvoiceAmountQueryUtil.quoteChargesNew_for_CRR, quotnum, pol, pod, surid,
							quotnum, pol, pod, surid, quotnum, surid);

				}
			}

			for (Map<String, Object> row : rows) {
				if (row.get(contType) != null) {
					rate = Float.parseFloat(row.get(contType).toString());
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rate;
	}

	private ArrayList gettingQuantity(String blno) {
		int quantity = 0;
		ArrayList vallist = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.containerQtyNew,
					blno);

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

	private String getSurchargeNumber(String surchageid) {
		String surNum = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List sectorList = new ArrayList();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProformaInvoiceGenerateQuery.surNo, surchageid);

			for (Map<String, Object> row : rows) {
				surNum = row.get("sur_no").toString();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return surNum;
	}

	public float quoteWithOtherCurrRateToUSD(ProformaInvoiceGenerationList listinvoice, float total) {
		float tot = 0;
		if (listinvoice.getQuoteCurrency() != null && !listinvoice.getQuoteCurrency().equals("USD")) {
			tot = (float) (total / Double.parseDouble(listinvoice.getQuoteCurrencyExRate()));
		} else {
			tot = total;
		}
		return tot;
	}

}
