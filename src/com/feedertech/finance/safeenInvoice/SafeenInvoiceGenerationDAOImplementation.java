package com.feedertech.finance.safeenInvoice;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.creditnote.CreditNoteSyncBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.documentation.BillOfLaddingBean;

@Repository
@Transactional
public class SafeenInvoiceGenerationDAOImplementation implements SafeenInvoiceGenerationDAO {
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public SafeenInvoiceGenerationBean getserviceList(String userId) throws Exception {
		SafeenInvoiceGenerationBean bean = new SafeenInvoiceGenerationBean();
		try {

			Double twentyRateUsd = 0.0, fourtyRateUsd = 0.0, totalRate = 0.0, exrate = 0.0, totalsubdetail = 0.0, grandTotal = 0.0;

			// URL url = new
			// URL("https://sfms.adports.ae/SAFEEN/app/invoice/costalservice");

			// URL url = new URL("http://192.168.5.79:8060/SAFEEN/app/invoice/safeenservice?NoOfDays=50&Payer=('PGLO0041')");

//			URL url = new URL("https://sfms.adports.ae/SAFEEN/app/invoice/safeenservice?NoOfDays=15&Payer=('PGLO0041')");
//			
//			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//			connection.setRequestMethod("GET");
//
//			BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//			String inputLine;
//			StringBuilder content = new StringBuilder();
//			while ((inputLine = in.readLine()) != null) {
//				content.append(inputLine);
//			}
//			in.close();
//			String data = "";
//
//			System.out.println("Response Content: " + content.toString());
//			JSONObject jsonObj = new JSONObject(content.toString());
//			JSONArray invoicehdrlist = jsonObj.getJSONArray("invoiceHeaderList");
//			JSONArray invoicedtllist = jsonObj.getJSONArray("invoiceDetailList");
//			JSONArray invoicecontainerlist = jsonObj.getJSONArray("invoiceContainerList");
//			JSONArray invconlist = jsonObj.getJSONArray("invConList");
//			JSONArray blList = jsonObj.getJSONArray("blList");
//			JSONArray lCNHDRList = jsonObj.getJSONArray("lCNHDRlist");
//			JSONArray lCNDTLList = jsonObj.getJSONArray("lCNDTLlist");
//			JSONArray ltemphdrcn = jsonObj.getJSONArray("lTEMPCNHDRlist");
//			JSONArray ltempdtlcn = jsonObj.getJSONArray("lTEMPCNDTLlist");
//
//			List<SafeenInvoiceGenerationBean> invheaderList = new ArrayList<>();
//			List<SafeenInvoiceGenerationBean> invdtlList = new ArrayList<>();
//			List<SafeenInvoiceGenerationBean> invcontainerList = new ArrayList<>();
//			List<SafeenInvoiceGenerationBean> invinvList = new ArrayList<>();
//			List<BillOfLaddingBean> invBlList = new ArrayList<>();
//			List<CreditNoteSyncBean> lCnHDRList = new ArrayList<>();
//			List<CreditNoteSyncBean> lCnDTLList = new ArrayList<>();
//			
//			List<CreditNoteSyncBean> ltempHDRList = new ArrayList<>();
//			List<CreditNoteSyncBean> ltempDTLList = new ArrayList<>();
//
//			System.out.print(invoicehdrlist);
//			for (int i = 0; i < invoicehdrlist.length(); i++) {
//				SafeenInvoiceGenerationBean savebean = new SafeenInvoiceGenerationBean();
//				JSONObject jsonObj1 = invoicehdrlist.getJSONObject(i);
//
//				savebean.setInvoiceNo(jsonObj1.getString("invoiceno"));
//				savebean.setSafeenInvoiceDate(jsonObj1.getString("safeeninvoicedate"));
//				savebean.setCustomer(jsonObj1.getString("customer"));
//				savebean.setAgent(jsonObj1.getString("agent"));
//				savebean.setPayercode(jsonObj1.getString("payercode"));
//				savebean.setMlocode(jsonObj1.getString("mlocode"));
//				savebean.setSubject(jsonObj1.getString("subject"));
//				savebean.setBlNo(jsonObj1.getString("blno"));
//				savebean.setLine(jsonObj1.getString("line"));
//				savebean.setCurrency(jsonObj1.getString("currency"));
//				savebean.setExchangerate(Double.parseDouble(jsonObj1.getString("exchangerate")));
//				savebean.setVoyage(jsonObj1.getString("voyage"));
//				savebean.setBcAmount(Double.parseDouble(jsonObj1.getString("bcamount")));
//				savebean.setTcAmount(Double.parseDouble(jsonObj1.getString("tcamount")));
//				savebean.setVessel(jsonObj1.getString("vessel"));
//				savebean.setPol(jsonObj1.getString("pol"));
//				savebean.setPod(jsonObj1.getString("pod"));
//				savebean.setCompany(jsonObj1.getString("company"));
//				savebean.setSkipIRN(Boolean.parseBoolean(jsonObj1.getString("skipIRN")));
//				savebean.setSailingdate(jsonObj1.getString("sailingdate"));
//				savebean.setSafeenInvoiceReferenceNo(jsonObj1.getString("safeeninvoicereferenceno"));
//				savebean.setCustomerName(jsonObj1.getString("customername"));
//				savebean.setSector(jsonObj1.getString("sector"));
//				invheaderList.add(savebean);
//
//			}
//
//			for (SafeenInvoiceGenerationBean rbean : invheaderList) {
//
//				Integer invoiceCount = jdbcTemplate.queryForObject("select count(safeen_invoice) from safeen_invoice_hdr_temp where safeen_invoice=?", Integer.class,
//						rbean.getSafeenInvoiceReferenceNo());
//				if (invoiceCount == 0) {
//
//					String currency = "MYR";
//					
//					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//					LocalDateTime now = LocalDateTime.now();
//					dtf.format(now);
//					String str = dtf.format(now);
////					rbean.setSafeenInvoiceDate(str);
//
//					exrate = jdbcTemplate.queryForObject("select * from vw_get_safeen_invoice_dtl_exrate(?)", Double.class, str);
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_INVOICE_HDR_temp,
//							new Object[] { rbean.getSafeenInvoiceReferenceNo(), rbean.getSafeenInvoiceDate(), rbean.getCustomer(), rbean.getCustomerName(), rbean.getAgent(),
//									currency, exrate, rbean.getStatus(), rbean.getBlNo(), rbean.getPol(), rbean.getPod(), rbean.getSubject(), rbean.getBcAmount(),
//									rbean.getTcAmount() * exrate, rbean.getVessel(), rbean.getVoyage(), rbean.getSailingdate(), userId, 0, rbean.getCompany(), rbean.getPayercode(),
//									rbean.getMlocode(),rbean.getSector() });
//					data = "1";
//				}
//
//			}
//			for (int i = 0; i < invoicedtllist.length(); i++) {
//				SafeenInvoiceGenerationBean savebean = new SafeenInvoiceGenerationBean();
//				JSONObject jsonObj1 = invoicedtllist.getJSONObject(i);
//
//				savebean.setInvoiceNo(jsonObj1.getString("invoiceno"));
//				savebean.setSlNo(jsonObj1.getString("slNo"));
//				savebean.setDescription(jsonObj1.getString("description"));
//				savebean.setParticulars(jsonObj1.getString("particulars"));
//				savebean.setSafeenInvoiceReferenceNo(jsonObj1.getString("safeeninvoicereferenceno"));
//				savebean.setSafeenInvoiceDate(jsonObj1.getString("invoicedate"));
//				savebean.setBcAmount(Double.parseDouble(jsonObj1.getString("amountBC")));
//				savebean.setTcAmount(Double.parseDouble(jsonObj1.getString("amountTC")));
//
//				invdtlList.add(savebean);
//
//				int accountCount = jdbcTemplate.queryForObject(
//						"select count(*)::int from safeen_invoice_dtl_temp where safeen_invoice=? and particulars=? and description=? and sl_no =?::int ",
//						new Object[] { savebean.getSafeenInvoiceReferenceNo(),"20020032", savebean.getDescription(), savebean.getSlNo() }, Integer.class);
//				
//				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//				LocalDateTime now = LocalDateTime.now();
//				dtf.format(now);
//				String str = dtf.format(now);
//
//				if (accountCount == 0) {
//
//					exrate = jdbcTemplate.queryForObject("select * from vw_get_safeen_invoice_dtl_exrate(?)", Double.class, str);
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_INVOICE_DTL_temp, new Object[] { savebean.getSafeenInvoiceDate(), savebean.getSlNo(),
//							"20020032", savebean.getDescription(), savebean.getBcAmount(), savebean.getTcAmount() * exrate, savebean.getSafeenInvoiceReferenceNo() });
//
//				}
//
//			}
//			// for (SafeenInvoiceGenerationBean rbean : invdtlList) {
//			// exrate = jdbcTemplate.queryForObject("select * from
//			// vw_get_safeen_invoice_dtl_exrate(?)", Double.class,
//			// bean.getSafeenInvoiceDate());
//			// jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_INVOICE_DTL_temp,
//			// new Object[] { rbean.getSafeenInvoiceDate(), rbean.getSlNo(),
//			// "20020032",
//			// rbean.getDescription(), rbean.getBcAmount(), rbean.getTcAmount()
//			// * exrate, rbean.getSafeenInvoiceReferenceNo() });
//			//
//			// }
//			for (int i = 0; i < invoicecontainerlist.length(); i++) {
//				SafeenInvoiceGenerationBean savebean = new SafeenInvoiceGenerationBean();
//				JSONObject jsonObj1 = invoicecontainerlist.getJSONObject(i);
//
//				savebean.setInvoiceNo(jsonObj1.getString("invoiceno"));
//				savebean.setSlNo(jsonObj1.getString("slNo"));
//				savebean.setType(jsonObj1.getString("type"));
//				savebean.setContainerno(jsonObj1.getString("containerno"));
//				savebean.setWeight(jsonObj1.getString("weight"));
//				savebean.setMlocode(jsonObj1.getString("mlocode"));
//				savebean.setSlot(jsonObj1.getString("slot"));
//				savebean.setSlotsize(jsonObj1.getString("slotsize"));
//				savebean.setStatus(jsonObj1.getString("status"));
//				savebean.setPol(jsonObj1.getString("pol"));
//				savebean.setPod(jsonObj1.getString("pod"));
//				savebean.setContrtype(jsonObj1.getString("contrtype"));
//				savebean.setPolseq(jsonObj1.getString("polseq"));
//				savebean.setVgm(jsonObj1.getString("vgm"));
//				savebean.setContainertype(jsonObj1.getString("contrtype"));
//				savebean.setSubslot(jsonObj1.getString("subslot"));
//				savebean.setSafeenInvoiceReferenceNo(jsonObj1.getString("safeeninvoicereferenceno"));
//
//				invcontainerList.add(savebean);
//				int accountCount = jdbcTemplate.queryForObject("select count(*)::int from safeen_slot_msg_dtl_temp where safeen_invoice=? and container_no=?",
//						new Object[] { savebean.getSafeenInvoiceReferenceNo(), savebean.getContainerno() }, Integer.class);
//
//				if (accountCount == 0) {
//					
////					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
////					LocalDateTime now = LocalDateTime.now();
////					dtf.format(now);
////					String str = dtf.format(now);
////					savebean.setSafeenInvoiceDate(str);
//
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_INVOICE_CONTAINER_temp,
//							new Object[] { savebean.getSafeenInvoiceReferenceNo(), savebean.getType(), savebean.getMlocode(), savebean.getSlot(), savebean.getSlotsize(),
//									savebean.getContainerno(), savebean.getStatus(), savebean.getWeight(), savebean.getPolseq(), savebean.getPol(), savebean.getPod(),
//									savebean.getContrtype(), savebean.getSubslot(), savebean.getSafeenInvoiceDate(), savebean.getVgm(), savebean.getContainertype() });
//
//				}
//
//			}
//			// for (SafeenInvoiceGenerationBean rbean : invcontainerList) {
//			// jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_INVOICE_CONTAINER_temp,
//			// new Object[] { rbean.getSafeenInvoiceReferenceNo(),
//			// rbean.getType(), rbean.getMlocode(), rbean.getSlot(),
//			// rbean.getSlotsize(), rbean.getContainerno(),
//			// rbean.getStatus(), rbean.getWeight(), rbean.getPolseq(),
//			// rbean.getPol(), rbean.getPod(), rbean.getContrtype(),
//			// rbean.getSubslot(),
//			// rbean.getSafeenInvoiceDate(), rbean.getVgm(),
//			// rbean.getContainertype() });
//			// }
//
//			for (int i = 0; i < invconlist.length(); i++) {
//				SafeenInvoiceGenerationBean savebean = new SafeenInvoiceGenerationBean();
//				JSONObject jsonObj1 = invconlist.getJSONObject(i);
//
//				savebean.setInvoiceNo(jsonObj1.getString("invoiceno"));
//				savebean.setSafeenInvoiceReferenceNo(jsonObj1.getString("safeeninvoicereferenceno"));
//				savebean.setContainerno(jsonObj1.getString("containerid"));
//				savebean.setSurid(jsonObj1.getString("surid"));
//				savebean.setQty(Double.parseDouble(jsonObj1.getString("qty")));
//				savebean.setRate(Double.parseDouble(jsonObj1.getString("rate")));
//				savebean.setPol(jsonObj1.getString("pol"));
//				savebean.setPod(jsonObj1.getString("pod"));
//				savebean.setLumpsumrate(Double.parseDouble(jsonObj1.getString("lumpsumrate")));
//				savebean.setAmountBC(Double.parseDouble(jsonObj1.getString("amountBC")));
//				savebean.setAmountTC(Double.parseDouble(jsonObj1.getString("amountTC")));
//				savebean.setVattype(jsonObj1.getString("vattype"));
//				savebean.setVatperc(Double.parseDouble(String.valueOf(jsonObj1.getString("vatperc"))));
//				savebean.setVatexgrate(Double.parseDouble(jsonObj1.getString("vatexgrate")));
//				savebean.setOfamountaed(Double.parseDouble(jsonObj1.getString("ofamountaed")));
//				savebean.setQuotcurrencyrate(Double.parseDouble(jsonObj1.getString("quotcurrencyrate")));
//				invinvList.add(savebean);
//
//				int accountCount = jdbcTemplate.queryForObject("select count(*)::int from safeen_invoice_con_dtl_temp where safeen_invoice=? and container_id=?::int and sur_id=?",
//						new Object[] { savebean.getSafeenInvoiceReferenceNo(), savebean.getContainerno(), savebean.getSurid() }, Integer.class);
//
//				if (accountCount == 0) {
//
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_INVOICE_CON_DTL,
//							new Object[] { savebean.getSafeenInvoiceReferenceNo(), savebean.getContainerno(), savebean.getSurid(), savebean.getQty(), savebean.getRate(),
//									savebean.getPol(), savebean.getPod(), savebean.getLumpsumrate(), savebean.getAmountBC(), savebean.getAmountTC() * exrate, savebean.getVattype(),
//									savebean.getVatperc(), savebean.getVatexgrate(), savebean.getOfamountaed(), savebean.getQuotcurrencyrate() });
//
//				}
//
//			}
//			// for (SafeenInvoiceGenerationBean rbean : invinvList) {
//			//
//			// jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_INVOICE_CON_DTL,
//			// new Object[] { rbean.getSafeenInvoiceReferenceNo(),
//			// rbean.getContainerno(), rbean.getSurid(), rbean.getQty(),
//			// rbean.getRate(), rbean.getPol(),
//			// rbean.getPod(), rbean.getLumpsumrate(), rbean.getAmountBC(),
//			// rbean.getAmountTC()*exrate, rbean.getVattype(),
//			// rbean.getVatperc(), rbean.getVatexgrate(),
//			// rbean.getOfamountaed(), rbean.getQuotcurrencyrate() });
//			// }
//			
//			for (int b=0;b<blList.length();b++) {
//				BillOfLaddingBean blBean = new BillOfLaddingBean();
//				JSONObject jsonObj1 = blList.getJSONObject(b);
//				
//				System.out.print(jsonObj1.toString());
//				
//				blBean.setInvoiceno(jsonObj1.getString("invoiceno"));
//				blBean.setBillNo(jsonObj1.getString("billNo"));
//				blBean.setSailDate(jsonObj1.getString("sailDate"));
//				blBean.setBillDate(jsonObj1.getString("billDate"));
//				// blBean.setMloName(jsonObj1.getString("mlo"));
//				blBean.setShipper1(checkData(jsonObj1.getString("shipper1")));
//				blBean.setMloName(checkData(jsonObj1.getString("mloName")));
//				blBean.setNotify(checkData(jsonObj1.getString("notify")));
//				blBean.setLoading(jsonObj1.getString("loading"));
//				blBean.setShipper(checkData(jsonObj1.getString("shipper")));
//				blBean.setShipperCode(checkData(jsonObj1.getString("shipperCode")));
//				blBean.setConsignee(checkData(jsonObj1.getString("consignee")));
//				blBean.setVessel(checkData(jsonObj1.getString("vessel")));
//				blBean.setVoyage(checkData(jsonObj1.getString("voyage")));
//				blBean.setPol(checkData(jsonObj1.getString("pol")));
//				blBean.setPod(jsonObj1.getString("pod"));
//				blBean.setPlace(checkData(jsonObj1.getString("pol")));
//				blBean.setNobillofladding(checkData(jsonObj1.getString("nobillofladding")));
//				blBean.setMarksandnumbers(checkData(jsonObj1.getString("marksandnumbers")));
//				blBean.setNoofpackers(checkData(jsonObj1.getString("noofpackers")));
//				blBean.setDescofgoods(checkData(jsonObj1.getString("descofgoods")));
//				blBean.setGrossweight(checkData(jsonObj1.getString("grossweight")));
//				blBean.setFright(checkData(jsonObj1.getString("fright")));
//				blBean.setService(checkData(jsonObj1.getString("service")));
//				blBean.setMesurement(checkData(jsonObj1.getString("mesurement")));
//				blBean.setAgent(checkData(jsonObj1.getString("agent")));
//				blBean.setValueReceipt(checkData(jsonObj1.getString("valueReceipt")));
//				blBean.setCarriage(checkData(jsonObj1.getString("carriage")));
//				blBean.setFpod(checkData(jsonObj1.getString("fpod")));
//				blBean.setShipment(checkData(jsonObj1.getString("shipment")));
//				
//				blBean.setConsigneeMloAddr(checkData(jsonObj1.getString("consigneeMloAddr")));
//				blBean.setConsigneeMloAddr1(checkData(jsonObj1.getString("consigneeMloAddr1")));
//				blBean.setConsigneeMloArea(checkData(jsonObj1.getString("consigneeMloArea")));
//				blBean.setConsigneeMloCountry(checkData(jsonObj1.getString("consigneeMloCountry")));
//				blBean.setConsigneeMloTelex(checkData(jsonObj1.getString("consigneeMloTelex")));
//				blBean.setConsigneeMloAddrsDtl(checkData(jsonObj1.getString("consigneeMloAddrsDtl")));
//				
//				invBlList.add(blBean);
//				
//				int accountCount = jdbcTemplate.queryForObject("select count(*)::int from safeen_invoice_bl_temp where safeen_bl = ?",new Object[] { blBean.getBillNo() }, Integer.class);
//
//				if (accountCount == 0) {
//					
//					int value = jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_BL, new Object[] {blBean.getInvoiceno(),blBean.getBillNo(), blBean.getLoading(), blBean.getMloName(), blBean.getShipper1(), blBean.getConsignee(), blBean.getVoyage(),
//							blBean.getPol(), blBean.getPod(), "", blBean.getFpod(), blBean.getPlace(), "",
//							blBean.getNotify(),blBean.getNoofpackers(),blBean.getDescofgoods(), blBean.getGrossweight(), blBean.getVoyage(), userId, blBean.getVessel(),"",blBean.getSailDate(),blBean.getConsigneeMloAddr(),
//							blBean.getConsigneeMloAddr1(),blBean.getConsigneeMloCountry(),blBean.getConsigneeMloArea(),blBean.getConsigneeMloTelex(),blBean.getConsigneeMloAddrsDtl()});
//
//				}
//				
//			}
//			
//			
//			for (int i = 0; i < lCNHDRList.length(); i++) {
//				CreditNoteSyncBean creditHdrBean = new CreditNoteSyncBean();
//
//				JSONObject jsonObj1 = lCNHDRList.getJSONObject(i);
//
//				creditHdrBean.setCreditnoteno(checkData(jsonObj1.getString("creditnoteno")));
//				creditHdrBean.setCreditnotedate(checkData(jsonObj1.getString("creditnotedate")));
//				creditHdrBean.setSafeeninvoiceno(checkData(jsonObj1.getString("safeeninvoiceno")));
//				creditHdrBean.setCreditnoteinvoiceno(checkData(jsonObj1.getString("creditnoteinvoiceno")));
//				creditHdrBean.setPayercode(checkData(jsonObj1.getString("payercode")));
//				creditHdrBean.setCreditnoteaccounthead(checkData(jsonObj1.getString("creditnoteaccounthead")));
//				creditHdrBean.setCreditnotecurrency(checkData(jsonObj1.getString("creditnotecurrency")));
//				creditHdrBean.setCreditnoteexchangerate(Double.parseDouble(jsonObj1.getString("creditnoteexchangerate")));
//				creditHdrBean.setCreditnotenarration(checkData(jsonObj1.getString("creditnotenarration")));
//				creditHdrBean.setCompanycode(checkData(jsonObj1.getString("companycode")));
//				creditHdrBean.setQuotationno(checkData(jsonObj1.getString("quotationno")));
//				creditHdrBean.setApprovedsign(checkData(jsonObj1.getString("approvedsign")));
//				creditHdrBean.setRejectedremarks(checkData(jsonObj1.getString("rejectedremarks")));
//				creditHdrBean.setBcamount(Double.parseDouble(jsonObj1.getString("bcamount")));
//				creditHdrBean.setTcamount(Double.parseDouble(jsonObj1.getString("tcamount")));
//				creditHdrBean.setWithoutinvno(checkData(jsonObj1.getString("withoutinvno")));
//				creditHdrBean.setSflocation(checkData(jsonObj1.getString("location")));
//				creditHdrBean.setInvoicedt(checkData(jsonObj1.getString("invoicedt")));
//
//				lCnHDRList.add(creditHdrBean);
//
//				int cnCount = jdbcTemplate.queryForObject("select count(*) from  safeen_creditnote_hdr where safeen_creditnote_no=? and creditnote_invoice_no=?",
//						new Object[] { creditHdrBean.getCreditnoteno(), creditHdrBean.getCreditnoteinvoiceno() }, Integer.class);
//
////				if (cnCount ==0) {
////					int value = jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_CNHDR_,
////							new Object[] { creditHdrBean.getCreditnoteno(), creditHdrBean.getCreditnotedate(), creditHdrBean.getSafeeninvoiceno(),
////									 creditHdrBean.getCreditnoteaccounthead(),creditHdrBean.getCreditnotecurrency(), creditHdrBean.getCreditnoteexchangerate(), 
////									 creditHdrBean.getCreditnotenarration(),creditHdrBean.getCompanycode(),creditHdrBean.getBcamount(), creditHdrBean.getTcamount(),
////									 creditHdrBean.getWithoutinvno(),creditHdrBean.getInvoicedt(),creditHdrBean.getSflocation() });
////
////				}
//
//			}
//			
//			for (int i = 0; i < lCNDTLList.length(); i++) {
//				CreditNoteSyncBean creditDtlBean = new CreditNoteSyncBean();
//
//				JSONObject jsonObj1 = lCNDTLList.getJSONObject(i);
//
//				creditDtlBean.setDtlcreditnoteno(checkData(jsonObj1.getString("dtlcreditnoteno")));
//				creditDtlBean.setDtlcreditnoteaccounthead(checkData(jsonObj1.getString("dtlcreditnoteaccounthead")));
//				creditDtlBean.setDtlcreditnotecurrency(checkData(jsonObj1.getString("dtlcreditnotecurrency")));
//				creditDtlBean.setDtlcreditnoteexchnagerate(Double.parseDouble(jsonObj1.getString("dtlcreditnoteexchnagerate")));
//				creditDtlBean.setDtlcreditnotenarration(checkData(jsonObj1.getString("dtlcreditnotenarration")));
//				creditDtlBean.setDtlcreditnoteslno(Integer.parseInt(jsonObj1.getString("dtlcreditnoteslno")));
//				creditDtlBean.setDtlcreditnoteamountusd(Double.parseDouble(jsonObj1.getString("dtlcreditnoteamountusd")));
//				creditDtlBean.setDtlcreditnoteamount(Double.parseDouble(jsonObj1.getString("dtlcreditnoteamount")));
//
//				lCnDTLList.add(creditDtlBean);
//
//				int cnCount = jdbcTemplate.queryForObject("select count(*) from   safeen_creditnote_dtl where safeen_creditnote_no=? and creditnote_account_head=?",
//						new Object[] { creditDtlBean.getDtlcreditnoteno(), creditDtlBean.getDtlcreditnoteaccounthead() }, Integer.class);
//
////				if (cnCount ==0) {
////					int value = jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_CNDTL_,
////							new Object[] { creditDtlBean.getDtlcreditnoteno(), creditDtlBean.getDtlcreditnoteaccounthead(), creditDtlBean.getDtlcreditnotecurrency(),
////									creditDtlBean.getDtlcreditnoteexchnagerate(),creditDtlBean.getDtlcreditnoteamount(), creditDtlBean.getDtlcreditnotenarration(), 
////									creditDtlBean.getDtlcreditnoteamountusd(),creditDtlBean.getDtlcreditnoteslno(),creditDtlBean.getDtlsubaccountcode()});
////
////				}
//
//			}
//			
//			for (int i = 0; i < ltemphdrcn.length(); i++) {
//				CreditNoteSyncBean creditHdrBean = new CreditNoteSyncBean();
//
//				JSONObject jsonObj1 = ltemphdrcn.getJSONObject(i);
//
//				creditHdrBean.setCreditnoteno(checkData(jsonObj1.getString("creditnoteno")));
//				creditHdrBean.setCreditnotedate(checkData(jsonObj1.getString("creditnotedate")));
//				creditHdrBean.setSafeeninvoiceno(checkData(jsonObj1.getString("safeeninvoiceno")));
//				creditHdrBean.setCreditnoteinvoiceno(checkData(jsonObj1.getString("creditnoteinvoiceno")));
//				creditHdrBean.setPayercode(checkData(jsonObj1.getString("payercode")));
//				creditHdrBean.setCreditnoteaccounthead(checkData(jsonObj1.getString("creditnoteaccounthead")));
//				creditHdrBean.setCreditnotecurrency(checkData(jsonObj1.getString("creditnotecurrency")));
//				creditHdrBean.setCreditnoteexchangerate(Double.parseDouble(jsonObj1.getString("creditnoteexchangerate")));
//				creditHdrBean.setCreditnotenarration(checkData(jsonObj1.getString("creditnotenarration")));
//				creditHdrBean.setCompanycode(checkData(jsonObj1.getString("companycode")));
//				creditHdrBean.setBcamount(Double.parseDouble(jsonObj1.getString("bcamount")));
//				creditHdrBean.setTcamount(Double.parseDouble(jsonObj1.getString("tcamount")));
//				creditHdrBean.setWithoutinvno(checkData(jsonObj1.getString("withoutinvno")));
//				creditHdrBean.setPayername(checkData(jsonObj1.getString("payername")));
//				creditHdrBean.setInvoicedt(checkData(jsonObj1.getString("invoicedt")));
//				creditHdrBean.setSflocation(checkData(jsonObj1.getString("location")));
//				creditHdrBean.setPayershortname(checkData(jsonObj1.getString("payershortname")));
//
//				lCnHDRList.add(creditHdrBean);
//
//				int cnCount = jdbcTemplate.queryForObject("select count(*) from  safeen_creditnote_temp_hdr where creditnote_no=? and creditnote_invoice_no=?",
//						new Object[] { creditHdrBean.getCreditnoteno(), creditHdrBean.getCreditnoteinvoiceno() }, Integer.class);
//
//				if (cnCount == 0) {
//					int value = jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_TEMP_CNHDR_,
//							new Object[] { creditHdrBean.getCreditnoteno(), creditHdrBean.getCreditnotedate(), creditHdrBean.getSafeeninvoiceno(),
//									creditHdrBean.getCreditnoteaccounthead(), creditHdrBean.getCreditnotecurrency(), creditHdrBean.getCreditnoteexchangerate(),
//									creditHdrBean.getCreditnotenarration(), creditHdrBean.getCompanycode(), creditHdrBean.getBcamount(), creditHdrBean.getTcamount(),
//									creditHdrBean.getWithoutinvno(),creditHdrBean.getPayercode(),creditHdrBean.getPayershortname(),creditHdrBean.getPayername(),creditHdrBean.getInvoicedt(),creditHdrBean.getSflocation() });
//
//				}
//
//			}
//			
//			for (int i = 0; i < ltempdtlcn.length(); i++) {
//				CreditNoteSyncBean creditDtlBean = new CreditNoteSyncBean();
//
//				JSONObject jsonObj1 = ltempdtlcn.getJSONObject(i);
//
//				creditDtlBean.setDtlcreditnoteno(checkData(jsonObj1.getString("dtlcreditnoteno")));
//				creditDtlBean.setDtlcreditnoteaccounthead(checkData(jsonObj1.getString("dtlcreditnoteaccountheaddetail")));
//				creditDtlBean.setDtlcreditnotecurrency(checkData(jsonObj1.getString("dtlcreditnotecurrency")));
//				creditDtlBean.setDtlcreditnoteexchnagerate(Double.parseDouble(jsonObj1.getString("dtlcreditnoteexchnagerate")));
//				creditDtlBean.setDtlcreditnotenarration(checkData(jsonObj1.getString("dtlcreditnotenarration")));
//				creditDtlBean.setDtlcreditnoteslno(Integer.parseInt(jsonObj1.getString("dtlcreditnoteslno")));
//				creditDtlBean.setDtlcreditnoteamountusd(Double.parseDouble(jsonObj1.getString("dtlcreditnoteamountusd")));
//				creditDtlBean.setDtlcreditnoteamount(Double.parseDouble(jsonObj1.getString("dtlcreditnoteamount")));
//				
//				creditDtlBean.setVoyage(checkData(jsonObj1.getString("voyage")));
//				creditDtlBean.setVessel(checkData(jsonObj1.getString("vessel")));
//				creditDtlBean.setSector(checkData(jsonObj1.getString("sector")));
//				creditDtlBean.setVatcode(checkData(jsonObj1.getString("vatcode")));
//				creditDtlBean.setVatusd(Double.parseDouble(jsonObj1.getString("vatusd")));
//				creditDtlBean.setVataed(Double.parseDouble(jsonObj1.getString("vataed")));
//				creditDtlBean.setVatperc(Double.parseDouble(jsonObj1.getString("vatperc")));
//				
//
//				lCnDTLList.add(creditDtlBean);
//
//				int cnCount = jdbcTemplate.queryForObject("select count(*) from   safeen_creditnote_temp_dtl where creditnote_no=? and creditnote_account_head=?",
//						new Object[] { creditDtlBean.getDtlcreditnoteno(), creditDtlBean.getDtlcreditnoteaccounthead() }, Integer.class);
//
//				if (cnCount == 0) {
//					int value = jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_TEMP_CNDTL_,
//							new Object[] { creditDtlBean.getDtlcreditnoteno(), creditDtlBean.getDtlcreditnoteaccounthead(), creditDtlBean.getDtlcreditnotecurrency(),
//									creditDtlBean.getDtlcreditnoteexchnagerate(), creditDtlBean.getDtlcreditnoteamount(), creditDtlBean.getDtlcreditnotenarration(),
//									creditDtlBean.getDtlcreditnoteamountusd(), creditDtlBean.getDtlcreditnoteslno(), creditDtlBean.getDtlsubaccountcode(),
//									creditDtlBean.getVoyage(), creditDtlBean.getVessel(), creditDtlBean.getSector(), creditDtlBean.getVatcode(), creditDtlBean.getVatusd(),
//									creditDtlBean.getVataed(), creditDtlBean.getVatperc() });
//
//				}
//
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<SafeenInvoiceGenerationBean> getInvoiceList(int limit, int offset) {
		List<SafeenInvoiceGenerationBean> lInvoiceBean = new ArrayList<>();
		try {

			//String query = "select safeen_invoice invoiceno,bl_no BlNo,pol,pod,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,customer_name customername,pm.payer_short_name  agent,currency,vessel,voyage,exchange_rate exchangerate,total bcAmount,amttotal tcAmount from  safeen_invoice_hdr_temp left join payer_master pm on pm.acct_head_code =agent where  invoice_no IS NULL OR invoice_no = '' order by invoice_dt desc ";
            String query =" select  safeen_invoice invoiceNo,to_char(sihd.invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
            		+ " 'USD' as safeencurrency , bl_no blno,sihd.pol,sihd.pod,sihd.total bcAmount, sihd.vessel vessel, sihd.voyage voyage,"
            		+ " COALESCE(scth.creditnote_no, '') creditnoteno from safeen_invoice_hdr_temp sihd "
            		+ " left join safeen_creditnote_temp_hdr scth on scth.creditnote_invoice_no =sihd.safeen_invoice "
            		+ " where sihd.invoice_no IS NULL OR sihd.invoice_no = '' order by sihd.invoice_dt asc";
			lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(SafeenInvoiceGenerationBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}

	@Override
	public List<SafeenInvoiceGenerationInvoiceBean> editDraftInvoiceDetails(String invoiceNO) throws Exception {
		SafeenInvoiceGenerationInvoiceBean draftInvoiceBean = new SafeenInvoiceGenerationInvoiceBean();
		List<SafeenInvoiceGenerationInvoiceBean> list = new ArrayList<>();

		try {
			//List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.getDraftHeaderList, new Object[] { invoiceNO });
			
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDateTime now = LocalDateTime.now();
			dtf.format(now);
			String str = dtf.format(now);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.getDraftHeaderListNew, new Object[] { invoiceNO });
			
			for (Map row : rows) {

				draftInvoiceBean.setInvoiceNo(checkData((String) row.get("invoiceNo")));
				draftInvoiceBean.setInvoicedate(checkData((String) row.get("invoicedate")));
				draftInvoiceBean.setSailingdate(checkData((String) row.get("sailingdate")));
				draftInvoiceBean.setCustomer(checkData((String) row.get("acctheadcode")));
				draftInvoiceBean.setPayercode(checkData((String) row.get("payeracctheadcode")));
				//draftInvoiceBean.setCurrency(checkData((String) row.get("currency")));
				//draftInvoiceBean.setExchangerate(checkData((String)row.get("exchangerate")));
				draftInvoiceBean.setTotbcAmount(Double.parseDouble(row.get("total").toString()));
				draftInvoiceBean.setTottcAmount(Double.parseDouble(row.get("amttotal").toString()));
				draftInvoiceBean.setBlno(checkData((String) row.get("blno")));
				draftInvoiceBean.setPol(checkData((String) row.get("pol")));
				draftInvoiceBean.setPod(checkData((String) row.get("pod")));
				draftInvoiceBean.setVesselid(checkData((String) row.get("vesselid")));
				draftInvoiceBean.setVoyage(checkData((String) row.get("voyage")));
				draftInvoiceBean.setCompanycode(checkData((String) row.get("companycode")));
			}
			list.add(draftInvoiceBean);

			editInvoiceDraftDetails(invoiceNO, draftInvoiceBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	private void editInvoiceDraftDetails(String invoiceNO, SafeenInvoiceGenerationInvoiceBean invoicebean) {
		ArrayList<SafeenInvoiceGenerationInvoiceBean> list = new ArrayList<>();
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.getDraftDetailList, new Object[] { invoiceNO });
			for (Map row : rows1) {

				SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
				bean.setInvoiceNo(checkData((String) row.get("invoiceNo")));
				bean.setQty(Double.parseDouble(row.get("qty").toString()));
				bean.setRate(Double.parseDouble(row.get("rate").toString()));
				bean.setDtlpol(checkData((String) row.get("pol")));
				bean.setDtlpod(checkData((String) row.get("pod")));
				bean.setChargesname(checkData((String) row.get("sur_name")));
				bean.setConatainername(checkData((String) row.get("conatainername")));
				bean.setExchangerate(invoicebean.getExchangerate());
//				bean.setExchangerate(row.get("vat_exg_rate").toString());
				bean.setSubject(row.get("subject").toString());
				bean.setBcAmount(Double.parseDouble(row.get("amount_bc").toString()));
				bean.setTcAmount(Double.parseDouble(row.get("amount_tc").toString()));
				bean.setVatAccount(checkData((String) row.get("vatAccount")));
				bean.setVatType(checkData((String) row.get("vatType")));
				bean.setVatPerc(checkData((String) row.get("vatPerc")));
				bean.setVatBcAmount(Double.parseDouble(row.get("vatBcAmount").toString()));
				bean.setVatTcAmount(Double.parseDouble(row.get("vatTcAmount").toString())); 
				list.add(bean);
			}
			invoicebean.setInvoiceDraftDetailList(list);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public String checkData(String value) {
		value = value == null || value.equals("null") || value.isEmpty() ? "" : value;
		return value;
	}

	@Override
	public SafeenInvoiceGenerationResultBean safeenInvoiceGenerate(SafeenInvoiceGenerationInvoiceBean bean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SafeenInvoiceGenerationResultBean returnbean = new SafeenInvoiceGenerationResultBean();
		try {

//			int accountCount = jdbcTemplate.queryForObject(
//					"select count(*)  from  mlo_master_dtl where mlo_code =get_customer_account_code(?) and port_code =? and pod=? and payer_id=get_payer_account_code(?) ",
//					new Object[] { bean.getCustomer(), bean.getPol(), bean.getPod(), bean.getPayercode() }, Integer.class);
//			if (accountCount > 0) {
				String userId = userDetails.getUserId();
				
				String[] str = bean.getCompanycode().split("-");
				
				String invoiceno = generateInvoiceNo(str[0],bean.getInvoicedate());

				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertInvoiceHDR, new Object[] { invoiceno,bean.getInvoicedate(), bean.getPayercode(),bean.getExchangerate(),bean.getTotbcAmount(),bean.getTottcAmount(), userId, bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertInvoiceDTL, new Object[] { invoiceno,bean.getInvoicedate(),bean.getTottcAmount(),bean.getTotbcAmount(), bean.getInvoiceNo() });
				
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				Date taxDate = sdf.parse("01/04/2024");
				Date sailingDate = sdf.parse(bean.getSailingdate());
				if (sailingDate.after(taxDate) || sailingDate.equals(taxDate)) {
				
				for (SafeenInvoiceGenerationInvoiceBean invDtl : bean.getInvoiceDraftDetailList()) {
					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertVatTaxDTL, new Object[] { invoiceno,bean.getInvoiceNo(),bean.getInvoicedate(),2,invDtl.getVatAccount(),"Safeen Invoice' ||' - '|| "+bean.getInvoiceNo()+"",bean.getVatTcAmount(),bean.getVatBcAmount()});
				}
				}
				// saveSafeenInvoiceSubDetails(invoiceno, bean,
				// bean.getInvoiceDraftDetailList(), bean.getInvoiceNo());
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertInvoiceSlotMsg, new Object[] { invoiceno,bean.getInvoicedate(), bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertInvCon, new Object[] { invoiceno,bean.getTotbcAmount(),bean.getTottcAmount(), bean.getInvoiceNo() });

				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvoiceHDR, new Object[] { invoiceno, bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvoiceDTL, new Object[] { invoiceno, bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvoiceSlotMsg, new Object[] { invoiceno, bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvCon, new Object[] { invoiceno, bean.getInvoiceNo() });
				String payer = jdbcTemplate.queryForObject("select payer_code from  payer_master where acct_head_code=?", String.class, bean.getPayercode());
				String sector = jdbcTemplate.queryForObject("select sector from  safeen_invoice_hdr_temp where safeen_invoice=?", String.class, bean.getInvoiceNo());
				bean.setPayercode(payer);
				callGLHeader(bean, invoiceno,str[0],sector);
				returnbean.setSuccess(true);
//			} else {
//				returnbean.setMessage("payer is empty.payer not linked with customer");
//				returnbean.setSuccess(false);
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return returnbean;
	}
	
	
	private String generateSINCNno(String company, String invoicedate) {
		String invoiceno = "";
		try {
			String location = fetchingLocation(company);
			String [] strYear = invoicedate.split("/");

			String year = strYear[2].substring(2);
			String sIndexWithPer = "SINCN" + year + "%";
			String sIndex = "SINCN" + year;
			invoiceno = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.GENERATE_SINCN_INVOICE_NO, new Object[] { sIndex, sIndexWithPer }, String.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceno;
	}
	
	
	private String generateSINGeneralInvoiceNo(String company, String invoicedate) {
		String invoiceno = "";
		try {
			String location = fetchingLocation(company);
			String [] strYear = invoicedate.split("/");

			String year = strYear[2].substring(2);
			String sIndexWithPer = "SINSG" + year + "%";
			String sIndex = "SINSG" + year;
			invoiceno = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.GENERATE_SINSG_INVOICE_NO, new Object[] { sIndex, sIndexWithPer }, String.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceno;
	}

	private String generateSINInvoiceNo(String company, String invoicedate) {
		String invoiceno = "";
		try {
			String location = fetchingLocation(company);
			String [] strYear = invoicedate.split("/");
//			String year = gettingYear();
			String year = strYear[2].substring(2);
			String sIndexWithPer = "SINSF" + year + "%";
			String sIndex = "SINSF" + year;
			invoiceno = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.GENERATE_SIN_INVOICE_NO, new Object[] { sIndex, sIndexWithPer }, String.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceno;
	}
	
	private String generateInvoiceNo(String company, String invoiceDate) {
		String invoiceno = "";
		try {
			String location = fetchingLocation(company);
			String [] strYear = invoiceDate.split("/");
//			String year = gettingYear();
			String year = strYear[2].substring(2);
			String sIndexWithPer = "GINSF" + year + "%";
			String sIndex = "GINSF" + year;
			invoiceno = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.GENERATE_INVOICE_NO, new Object[] { sIndex, sIndexWithPer }, String.class);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return invoiceno;
	}

	private void saveSafeenInvoiceSubDetails(String invoiceno, SafeenInvoiceGenerationInvoiceBean bean2, List<SafeenInvoiceGenerationInvoiceBean> list, String invno) {
		SafeenInvoiceGenerationInvoiceBean bean1 = new SafeenInvoiceGenerationInvoiceBean();
		double exrate = 0.0;
		try {

			exrate = jdbcTemplate.queryForObject("select * from vw_get_safeen_invoice_dtl_exrate(?)", Double.class, bean2.getInvoicedate());
			double totalTc = bean2.getTottcAmount();
			double totalBc = bean2.getTotbcAmount();
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertInvoiceDTL, new Object[] { invoiceno, bean2.getInvoicedate(), 1, "20020032", "1", totalTc, totalBc, invno });

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void callGLHeader(SafeenInvoiceGenerationInvoiceBean bean, String invoiceno, String str, String sector) {
		try {
			double totLocal = 0;
			double totUSD = 0;
             
			totLocal = Double.parseDouble(bean.getExchangerate()) * bean.getTotbcAmount();
			totUSD = bean.getTotbcAmount();

			double exrate = Double.parseDouble(bean.getExchangerate());

			String setcurrency = bean.getCurrency();

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(trim(invoiceno));
			objGeneralLedgerProcedureBean.setCurrencyCode(trim(bean.getCurrency()));
			objGeneralLedgerProcedureBean.setExchangeRate(exrate);
			objGeneralLedgerProcedureBean.setBcAmount(totUSD);
			objGeneralLedgerProcedureBean.setTcAmount(totLocal);
			objGeneralLedgerProcedureBean.setNarration("Safeen Invoice - "+ bean.getInvoiceNo());
//			objGeneralLedgerProcedureBean.setLedgerDate(CommonUtil.getCurrentDate());
			objGeneralLedgerProcedureBean.setLedgerDate(bean.getInvoicedate());
			objGeneralLedgerProcedureBean.setCompanyCode(str);
			objGeneralLedgerProcedureBean.setRefNo("");
			objGeneralLedgerProcedureBean.setSubAccountCode(bean.getPayercode());

			jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(),
					objGeneralLedgerProcedureBean.getSubGroupCode(), objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(), objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), 0, "INSERT",
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0, objGeneralLedgerProcedureBean.getCompanyCode(),
					objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(), null, null, objGeneralLedgerProcedureBean.getRefNo(),sector,bean.getVoyage(),bean.getVesselid() });

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	protected String trim(String str) {
		String returnString = "";
		if (str != null)
			returnString = str.trim();
		else
			returnString = "-";
		return returnString;
	}

	

	private String fetchingLocation(String company) throws SQLException {
		String locationName = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.fetchingLocation, company);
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
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.gettingYear);

			for (Map<String, Object> row : rows) {
				year = row.get("year").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return year;
	}

	@Override
	public List<SafeenInvoiceGenerationBean> getSafeenInvoiceList(int limit, int offset) throws Exception {
		List<SafeenInvoiceGenerationBean> lInvoiceBean = new ArrayList<>();
		try {

//			String query = "select invoice_no invoiceno,bl_no BlNo,pol,pod,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,customer_name customername,pm.payer_short_name  agent,currency,vessel,voyage,exchange_rate exchangerate,total bcAmount,amttotal tcAmount,(case when invoice_no in "
//					+ "(select invoice_no from safeen_invoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast from  safeen_invoice_hdr left join payer_master pm on pm.acct_head_code =agent order by invoice_no desc ";
             String query=" select  invoice_no invoiceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
             		+ "	sihd.currency as currency ,pm.payer_name as agent, "
             		+ "	bl_no BlNo,sihd.pol,sihd.pod,sihd.total bcAmount,sihd.amttotal tcAmount, sihd.vessel vessel, sihd.voyage voyage,(case when invoice_no in "
             		+ "(select invoice_no from safeen_invoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast "
             		+ "	from safeen_invoice_hdr sihd "
//             		+ "	inner join safeen_mlo_map smm on smm.safeen_mlo_code=sihd.mlo_code "
//             		+ "  inner join mlo_master mm on mm.mlo_code = smm.gfs_mlo_code "
             		+ "  left join payer_master pm on pm.acct_head_code = sihd.agent order by invoice_no desc";
			
			lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(SafeenInvoiceGenerationBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean invoiceView(String invoiceNo) throws Exception {
		SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
		try {

			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.getSafeenInvoiceView, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<SafeenInvoiceGenerationInvoiceBean> printInvoiceListNew(String invoiceNo) throws Exception {

		String prevAccountHead = "";
		String quotNo = "";
		String billNo = "";
		String pol = "";
		String pod = "";
		int quantity = 0;
		float rate = 0;
		double exrate = 0;
		float lumpsum_rate = 0;
		List<SafeenInvoiceGenerationInvoiceBean> lInvoiceBean = new ArrayList();
		try {

			List<Map<String, Object>> rowsObj = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_INVOICE_VIEW_DTL, new Object[] { invoiceNo });
			for (Map row1 : rowsObj) {

				exrate = Double.parseDouble(row1.get("exchange_rate").toString());
			}
			ArrayList surchargeList = surchargeList(invoiceNo);
			ArrayList container_List = containerList();
			ArrayList containerIdList = (ArrayList) container_List.get(0);
			ArrayList containerNameList = (ArrayList) container_List.get(1);

			for (int i = 0; i < surchargeList.size(); i++) {

				float total = 0;
				float tot = 0;
				int mtQty = 0;
				int ldnQty = 0;
				float mtAmt = 0;
				float ldnAmt = 0;

				SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
				bean.setSurName(surchargeName(surchargeList.get(i).toString()));

				for (int j = 0; j < containerIdList.size(); j++) {

					quantity = 0;
					rate = 0;

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_INVOICE_RATE_QTY, invoiceNo,
							Integer.parseInt(containerIdList.get(j).toString()), surchargeList.get(i).toString());
					DecimalFormat df = new DecimalFormat("#.##");

					for (Map<String, Object> row : rows) {
						if (row.get("RATE") != null)
							rate = Float.parseFloat(row.get("RATE").toString());
						if (row.get("QTY") != null)
							quantity = Integer.parseInt(row.get("QTY").toString());
						if (row.get("lumpsum_rate") != null)
							lumpsum_rate = Float.parseFloat(row.get("lumpsum_rate").toString());

						BigDecimal bd = new BigDecimal(Float.toString(rate));
						bd = bd.setScale(2, BigDecimal.ROUND_HALF_UP);
						rate = bd.floatValue();

						System.out.println("NEW RATE = " + rate + " - " + quantity);
					}

					bean.setLumpsum_rate(String.valueOf(lumpsum_rate));

					if (containerNameList.get(j).toString().equals("M20")) {
						bean.setM20(quantity);

						bean.setM20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M40")) {
						bean.setM40(quantity);

						bean.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M45")) {
						bean.setM45(quantity);

						bean.setM45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("D20")) {
						bean.setD20(quantity);

						bean.setD20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));

					}
					if (containerNameList.get(j).toString().equals("D40")) {
						bean.setD40(quantity);

						bean.setD40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("D45")) {
						bean.setD45(quantity);

						bean.setD45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("R20")) {
						bean.setR20(quantity);

						bean.setR20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("R40")) {
						bean.setR40(quantity);

						bean.setR40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG20")) {
						bean.setOog20(quantity);

						bean.setOog20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG40")) {
						bean.setOog40(quantity);

						bean.setOog40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI20")) {
						bean.setrI20(quantity);

						bean.setrI20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI40")) {
						bean.setrI40(quantity);

						bean.setrI40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_20")) {
						bean.setFlexi20(quantity);

						bean.setFlexi20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_40")) {
						bean.setFlexi40(quantity);

						bean.setFlexi40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_20")) {
						bean.setIm5120(quantity);

						bean.setIm5120rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_40")) {
						bean.setIm5140(quantity);

						bean.setIm5140rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG_SLOT_LOSS")) {
						bean.setOogSl(quantity);
						bean.setOogSlrate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (lumpsum_rate == 0) {
						total = quantity * rate;
						tot = tot + total;
					} else {
						tot = lumpsum_rate;
					}

					if (containerNameList.get(j).toString().matches("M20|M40|M45")) {
						mtQty = mtQty + quantity;
						mtAmt = mtAmt + total;
					} else if (containerNameList.get(j).toString().matches("D20|D40|D45")) {
						ldnQty = ldnQty + quantity;
						ldnAmt = ldnAmt + total;
					}

				}

				bean.setMtQty(mtQty);
				bean.setMtAmt(fractionTruncating(mtAmt));

				bean.setLdnQty(ldnQty);
				bean.setLdnAmt(fractionTruncating(ldnAmt));

				bean.setTotQty(mtQty + ldnQty);
				bean.setTotalAmt(fractionTruncating(tot));
				bean.setTotalLocalAmt(fractionTruncating(tot * exrate));

				lInvoiceBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lInvoiceBean;

	}

	private String fractionTruncating(double tot) {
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

	private String surchargeName(String surId) {
		String surName = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_SURCHARGE_NAME, surId);

			for (Map<String, Object> row : rows) {

				surName = row.get("SUR_SHORT_NAME").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surName;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private ArrayList containerList() {

		ArrayList list = new ArrayList();
		ArrayList idList = new ArrayList();
		ArrayList nameList = new ArrayList();

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getContainerDetailsNew);

			for (Map<String, Object> row : rows) {
				idList.add(row.get("container_type_id").toString());
				nameList.add(row.get("container_type").toString());
			}
			list.add(idList);
			list.add(nameList);
		} catch (Exception e) {
		}
		return list;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	private ArrayList surchargeList(String invoiceNo) {
		ArrayList surchargeList = new ArrayList();
		try {
			List<Map<String, Object>> rows = new ArrayList<>();

			if (invoiceNo.substring(0).contains("SFIN")) {
				rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_INVOICE_DRAFT_SURCHARGE, invoiceNo);

			} else {
				rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_INVOICE_SURCHARGE, invoiceNo);

			}

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("SUR_ID").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean printInvoice(String invoice, String compLoc, String selectedDropDown) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String checkPayerForIndiaBankDetails(String invoice) throws Exception {
		String paymentCountry = "";
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_PAYER_PAYMENT_CENTER, new Object[] { invoice });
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

	@Override
	public SafeenInvoiceGenerationInvoiceBean getSafeenInvoiceForView(String invoice) throws Exception {

		String leg = "";
		SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
		SafeenInvoiceGenerationInvoiceBean legBean = new SafeenInvoiceGenerationInvoiceBean();

		List<SafeenInvoiceGenerationInvoiceBean> safeeninvQtyList = new ArrayList<>();
		List<BillOfLaddingBean> safeenBlList = new ArrayList<>();
		List<SafeenInvoiceGenerationInvoiceBean> slotMsgList = new ArrayList<>();

		double totalbc = 0, totaltc = 0;
		try {
			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.GET_SAFEEN_Invoice_VIEW_DATA, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

			List<SafeenInvoiceGenerationInvoiceBean> blList = new ArrayList<>();

			safeeninvQtyList = getSafeenInvQtyDtlForView(invoice, bean);

			slotMsgList = getPHCInvoiceSlotMessageDtl(invoice, bean.getSfpol());
			bean.setSlotMsgList(slotMsgList);
			
			safeenBlList = getSafeenBl(bean.getSafeeninvoice(), bean.getSfblno());
			bean.setPrintBLListDyn(safeenBlList);
			
			for (SafeenInvoiceGenerationInvoiceBean noteBean : safeeninvQtyList) {
				totaltc = totaltc + noteBean.getTcamount();
				totalbc = totalbc + noteBean.getBcamount();
			}
			bean.setSafeeninvQtyList(safeeninvQtyList);

			double totalTcRoundOff = Math.round((totaltc * 100) / 100);
			double totalBcRoundOff = Math.round((totalbc * 100) / 100);
			
			BigDecimal totaltcDecimal = new BigDecimal(totaltc);
			totaltcDecimal = totaltcDecimal.setScale(2, BigDecimal.ROUND_HALF_UP);
			double roundedTotaltc = totaltcDecimal.doubleValue();
			
			
			bean.setTcamountWords(currencyInWords(totaltc, "Amount(MYR)"));
			bean.setBcamountWords(currencyInWords(totalbc, "Amount(USD)"));
			bean.setTotalbc(totalbc);
			bean.setTotaltc(roundedTotaltc);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	private List<BillOfLaddingBean> getSINSafeenBl(String invoice, String sfblno) {
		// TODO Auto-generated method stub
		List<BillOfLaddingBean> newList = new ArrayList<>();
		try {
			newList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.SIN_get_safeen_bl_temp, new Object[] { invoice,sfblno},
					new BeanPropertyRowMapper<>(BillOfLaddingBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return newList;
	}

	private List<SafeenInvoiceGenerationInvoiceBean> getPHCInvoiceSINSlotMessageDtl(String invoice, String sfpol) {
		List<SafeenInvoiceGenerationInvoiceBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.SIN_GET_IN_OUT_BOUND_CONTAINER_DETAILS, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return dtlList;
	}

	private List<SafeenInvoiceGenerationInvoiceBean> getSafeenSINInvQtyDtlForView(String invoice, SafeenInvoiceGenerationInvoiceBean bean) {
		List<SafeenInvoiceGenerationInvoiceBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_SAFEEN_SIN_INVOICE_QTY_DESC, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

		} catch (DataAccessException e) {
             e.printStackTrace();
		}

		return dtlList;
	}
	
	private List<SafeenInvoiceGenerationInvoiceBean> getSafeenGeneralInvoiceDescriptionView(String invoice, SafeenInvoiceGenerationInvoiceBean bean) {
		List<SafeenInvoiceGenerationInvoiceBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_SAFEEN_GI_DESC_VIEW, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

		} catch (DataAccessException e) {
             e.printStackTrace();
		}

		return dtlList;
	}

	private List<BillOfLaddingBean> getSafeenBl(String invoice, String sfblno) {
		// TODO Auto-generated method stub
		List<BillOfLaddingBean> newList = new ArrayList<>();
		try {
			newList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.get_safeen_bl_temp, new Object[] { invoice,sfblno},
					new BeanPropertyRowMapper<>(BillOfLaddingBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return newList;
	}

	private List<SafeenInvoiceGenerationInvoiceBean> getSafeenInvQtyDtlForView(String invoice, SafeenInvoiceGenerationInvoiceBean bean) {
		List<SafeenInvoiceGenerationInvoiceBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_SAFEEN_INVOICE_QTY_DESC, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

		} catch (DataAccessException e) {
             e.printStackTrace();
		}

		return dtlList;
	}

	private List<SafeenInvoiceGenerationInvoiceBean> getPHCInvoiceSlotMessageDtl(String invoice, String sfpol) {
		List<SafeenInvoiceGenerationInvoiceBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_IN_OUT_BOUND_CONTAINER_DETAILS, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return dtlList;
	}

//	@SuppressWarnings("unused")
//	public String currencyInWords(double amount, String curr) {
//
//		String return_str = "";
//		// If the amount is zero then return string as 'zero'
//		if (amount == 0) {
//			return_str = "Zero";
//		}
//		double dupAmount = amount;
//		long intAmount = (long) amount;
//		//int fils = 0;
//		String str_amount = inWords(intAmount);
//		int fils = (int) Math.round((amount - intAmount) * 100);
//		String str_fils = inWords(fils);
//
//		if (intAmount == 0) {
//
//			if (fils == 0) {
//				return_str = "Zero";
//			} else {
//				return_str = str_fils + "";
//			}
//
//		} else {
//			if (fils == 0) {
//				return_str = "(" + curr + str_amount + ")";
//			} else {
//				return_str = "(" + curr + str_amount + " and " + fils + "/100 only)";
//			}
//		}
//		return return_str;
//
//	}
	@SuppressWarnings("unused")
	public String currencyInWords(double amount, String curr) {

		

			String return_str = "";

			if (amount == 0) {
				return_str = "Zero";
			} else {
				long intAmount = (long) amount;
				int fils = (int) Math.round((amount - intAmount) * 100);

				String str_amount = inWords(intAmount);
				String str_fils = inWords(fils);

				if (intAmount == 0) {
					if (fils != 0) {
						return_str = curr + str_fils ;
					} else {
						return_str = "Zero";
					}
				} else {
					if (fils == 0) {
						return_str = "(" + curr + str_amount + ")";
					} else {
						return_str =  "(" +  curr + str_amount + " and " + str_fils + " cents "+ ")";
					}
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

		// Check whether currency value is greater than thousand
		if (thousand != 0) {
			String str_thousand = convert1(thousand);

			if (return_str == "")
				return_str = str_thousand + " Thousand";
			else
				return_str = str_thousand + " Thousand  " + return_str;

		}

		// Check whether currency value is greater than million
		if (million != 0) {

			String str_million = convert1(million);
			if (return_str == "")
				return_str = str_million + " million";
			else
				return_str = str_million + " Million  " + return_str;

		}

		// Check whether currency value is greater than billion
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

		// Check if the amount is greater than hundred
		// if true append a string equalent to currency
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

				// Append string equalent to currency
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

				// Append string equalent to currency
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

	@Override
	public SafeenInvoiceGenerationInvoiceBean invoiceEditList(String invoiceNO) throws Exception {
		SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
		String prevAccountHead = "";
		String quotNo = "";
		String billNo = "";
		String pol = "";
		String pod = "";
		int quantity = 0;
		float rate = 0;
		double exrate = 0;
		float lumpsum_rate = 0;
		double totalbcamount = 0;
		double totaltcamount = 0;
		List<SafeenInvoiceGenerationInvoiceBean> lInvoiceBean = new ArrayList();
		try {

			String date = jdbcTemplate.queryForObject("select to_char(invoice_dt,'dd-mm-yyyy')  from  safeen_invoice_hdr_temp where safeen_invoice =?", String.class, invoiceNO);

			exrate = jdbcTemplate.queryForObject("select * from vw_get_safeen_invoice_dtl_exrate(?)", Double.class, date);

			ArrayList surchargeList = surchargeList(invoiceNO);
			ArrayList container_List = containerList();
			ArrayList containerIdList = (ArrayList) container_List.get(0);
			ArrayList containerNameList = (ArrayList) container_List.get(1);

			for (int i = 0; i < surchargeList.size(); i++) {

				float total = 0;
				float tot = 0;
				int mtQty = 0;
				int ldnQty = 0;
				float mtAmt = 0;
				float ldnAmt = 0;

				bean.setSurName(surchargeName(surchargeList.get(i).toString()));

				for (int j = 0; j < containerIdList.size(); j++) {

					quantity = 0;
					rate = 0;

					List<Map<String, Object>> rows = new ArrayList<>();

					rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_INVOICE_DRAFT_RATE_QTY, invoiceNO, Integer.parseInt(containerIdList.get(j).toString()),
							surchargeList.get(i).toString());

					DecimalFormat df = new DecimalFormat("#.##");

					for (Map<String, Object> row : rows) {
						if (row.get("RATE") != null)
							rate = Float.parseFloat(row.get("RATE").toString());
						if (row.get("QTY") != null)
							quantity = Integer.parseInt(row.get("QTY").toString());
						if (row.get("lumpsum_rate") != null)
							lumpsum_rate = Float.parseFloat(row.get("lumpsum_rate").toString());

						BigDecimal bd = new BigDecimal(Float.toString(rate));
						bd = bd.setScale(2, BigDecimal.ROUND_HALF_UP);
						rate = bd.floatValue();

						System.out.println("NEW RATE = " + rate + " - " + quantity);
					}

					bean.setLumpsum_rate(String.valueOf(lumpsum_rate));

					if (containerNameList.get(j).toString().equals("M20")) {
						bean.setM20(quantity);

						bean.setM20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M40")) {
						bean.setM40(quantity);

						bean.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M45")) {
						bean.setM45(quantity);

						bean.setM45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("D20")) {
						bean.setD20(quantity);

						bean.setD20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));

					}
					if (containerNameList.get(j).toString().equals("D40")) {
						bean.setD40(quantity);

						bean.setD40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("D45")) {
						bean.setD45(quantity);

						bean.setD45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("R20")) {
						bean.setR20(quantity);

						bean.setR20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("R40")) {
						bean.setR40(quantity);

						bean.setR40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG20")) {
						bean.setOog20(quantity);

						bean.setOog20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG40")) {
						bean.setOog40(quantity);

						bean.setOog40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI20")) {
						bean.setrI20(quantity);

						bean.setrI20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI40")) {
						bean.setrI40(quantity);

						bean.setrI40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_20")) {
						bean.setFlexi20(quantity);

						bean.setFlexi20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_40")) {
						bean.setFlexi40(quantity);

						bean.setFlexi40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_20")) {
						bean.setIm5120(quantity);

						bean.setIm5120rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_40")) {
						bean.setIm5140(quantity);

						bean.setIm5140rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG_SLOT_LOSS")) {
						bean.setOogSl(quantity);
						bean.setOogSlrate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (lumpsum_rate == 0) {
						total = quantity * rate;
						tot = tot + total;
					} else {
						tot = lumpsum_rate;
					}

					if (containerNameList.get(j).toString().matches("M20|M40|M45")) {
						mtQty = mtQty + quantity;
						mtAmt = mtAmt + total;
					} else if (containerNameList.get(j).toString().matches("D20|D40|D45")) {
						ldnQty = ldnQty + quantity;
						ldnAmt = ldnAmt + total;
					}

				}

				bean.setMtQty(mtQty);
				bean.setMtAmt(fractionTruncating(mtAmt));

				bean.setLdnQty(ldnQty);
				bean.setLdnAmt(fractionTruncating(ldnAmt));

				bean.setTotQty(mtQty + ldnQty);
				bean.setTotalAmt(fractionTruncating(tot));
				bean.setTotalLocalAmt(fractionTruncating(tot * exrate));

				totalbcamount += tot;
				totaltcamount += tot * exrate;
				System.out.print(totalbcamount);
				System.out.print(totaltcamount);

				lInvoiceBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return bean;

	}

	@Override
	public boolean deleteInvoice(String invoiceNo) {
		boolean flag = false;
		try {
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteGL, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteinvConDtl, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteSlotMsg, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteInvDtl, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteInvHdr, new Object[] { invoiceNo });

			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateConDtl, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateSlotMsg, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvDtl, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvHdr, new Object[] { invoiceNo });
			flag = true;

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public List<CommonUtilityBean> getCustomerList() {
		List<CommonUtilityBean> lCustomerList = new ArrayList<>();
		try {

			lCustomerList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_CUSTOMER_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lCustomerList;
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean getExchangeRate(String date) {
		// TODO Auto-generated method stub
		SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
		try {
			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.getExchangeRate,new Object[] {date},new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<CreditNoteSyncBean> getCNInvoiceList(int limit, int offset) throws Exception {
		List<CreditNoteSyncBean> lInvoiceBean = new ArrayList<>();
		try { 

      String query=" select creditnote_no creditnoteno,to_char(sch.creditnote_date,'dd-mm-yyyy') creditnotedate,sch.creditnote_account_head ||'-'||sch.payer_short_name creditnoteaccounthead,"
      		+ " sch.creditnote_currency creditnotecurrency,sch.creditnote_exchange_rate creditnoteexchangerate,sch.creditnote_invoice_no creditnoteinvoiceno,"
      		+ " sch.creditnote_narration creditnotenarration,substring(sch.company_code, position('-' in sch.company_code) + 1) companycode,sch.bc_amount bcamount,"
      		+ " sch.tc_amount tcamount,sch.without_inv_no withoutinvno,sch.sflocation sflocation from  safeen_creditnote_temp_hdr sch "
      		+ " order by sch.creditnote_date desc ";
			
			lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(CreditNoteSyncBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}

	@Override
	public List<CreditNoteSyncBean> safeenCNInvoiceView(String cnNo) throws Exception {
		List<CreditNoteSyncBean> lInvoiceBean = new ArrayList();
		try {

			String query=" select scd.creditnote_no dtlsafeencreditnoteno,scd.creditnote_account_head as dtlcreditnoteaccounthead,scd.creditnote_currency dtlcreditnotecurrency,"
					+ " scd.creditnote_exchnage_rate dtlcreditnoteexchnagerate,scd.creditnote_amount dtlcreditnoteamount,scd.creditnote_narration dtlcreditnotenarration,"
					+ " scd.creditnote_amountusd dtlcreditnoteamountusd,scd.vessel,scd.voyage,scd.sector,"
					+ " scd.creditnote_slno dtlcreditnoteslno,scd.sub_account_code dtlsubaccountcode "
					+ " from  safeen_creditnote_temp_dtl scd"
					+ " where creditnote_no =? order by scd.creditnote_slno asc";
					
	        lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(CreditNoteSyncBean.class), cnNo);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}

	@Override
	public CreditNoteSyncBean safeenCNHDRInvoiceView(String cnNo) throws Exception {
		CreditNoteSyncBean bean = new CreditNoteSyncBean();
		try {

			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.getSafeenInvoiceHDRView, new Object[] { cnNo },
					new BeanPropertyRowMapper<>(CreditNoteSyncBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public SafeenInvoiceGenerationBean getsyncSINList(String userId) throws Exception {
		SafeenInvoiceGenerationBean bean = new SafeenInvoiceGenerationBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			Double twentyRateUsd = 0.0, fourtyRateUsd = 0.0, totalRate = 0.0, exrate = 0.0, totalsubdetail = 0.0, grandTotal = 0.0;

			// URL url = new
			// URL("https://sfms.adports.ae/SAFEEN/app/invoice/costalservice");

		   //URL url = new URL("http://192.168.5.79:8060/SAFEEN/app/invoice/safeensinservice?NoOfDays=15&Payer=('PGLO0042')");

//			 URL url = new URL("https://sfms.adports.ae/SAFEEN/app/invoice/safeensinservice?NoOfDays=15&Payer=('PGLO0042')");
//
//			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//			connection.setRequestMethod("GET");
//
//			BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//			String inputLine;
//			StringBuilder content = new StringBuilder();
//			while ((inputLine = in.readLine()) != null) {
//				content.append(inputLine);
//			}
//			in.close();
//			String data = "";
//
//			System.out.println("Response Content: " + content.toString());
//			JSONObject jsonObj = new JSONObject(content.toString());
//			JSONArray invoicehdrlist = jsonObj.getJSONArray("invoiceHeaderList");
//			JSONArray invoicedtllist = jsonObj.getJSONArray("invoiceDetailList");
//			JSONArray invoicecontainerlist = jsonObj.getJSONArray("invoiceContainerList");
//			JSONArray invconlist = jsonObj.getJSONArray("invConList");
//			JSONArray generalFetchInvoiceHeaderList = jsonObj.getJSONArray("generalFetchInvoiceHeaderBean");
//			JSONArray generalFetchInvoiceInvoiceDetailList = jsonObj.getJSONArray("generalFetchInvoiceInvoiceDetailBean");
//			JSONArray generalFetchInvoiceInvoiceContainerDetailBean = jsonObj.getJSONArray("generalFetchInvoiceInvoiceContainerDetailBean");
//			
//			JSONArray blList = jsonObj.getJSONArray("blList");
//			JSONArray lCNHDRList = jsonObj.getJSONArray("lCNHDRlist");
//			JSONArray lCNDTLList = jsonObj.getJSONArray("lCNDTLlist");
//			JSONArray ltemphdrcn = jsonObj.getJSONArray("lTEMPCNHDRlist");
//			JSONArray ltempdtlcn = jsonObj.getJSONArray("lTEMPCNDTLlist");
//			
//			JSONArray voyageList = jsonObj.getJSONArray("voyageList");
//			JSONArray voyagePortList = jsonObj.getJSONArray("voyagePortList");
//
//			List<SafeenInvoiceGenerationBean> invheaderList = new ArrayList<>();
//			List<SafeenInvoiceGenerationBean> invdtlList = new ArrayList<>();
//			List<SafeenInvoiceGenerationBean> invcontainerList = new ArrayList<>();
//			List<SafeenInvoiceGenerationBean> invinvList = new ArrayList<>();
//			List<BillOfLaddingBean> invBlList = new ArrayList<>();
//			List<CreditNoteSyncBean> lCnHDRList = new ArrayList<>();
//			List<CreditNoteSyncBean> lCnDTLList = new ArrayList<>();
//
//			List<CreditNoteSyncBean> ltempHDRList = new ArrayList<>();
//			List<CreditNoteSyncBean> ltempDTLList = new ArrayList<>();
//			
//			List<PhcInvoiceBean> voyagelist = new ArrayList<>();
//			List<PhcInvoiceBean> voyageportlist = new ArrayList<>();
//			
//			List<GeneralInvoiceBean> genaralInvoiceheaderList = new ArrayList<>();
//			List<GeneralInvoiceBean> genaralInvoiceList = new ArrayList<>();
//			List<GeneralInvoiceBean> genaralInvoiceContainerList = new ArrayList<>();
//			
//			System.out.print(generalFetchInvoiceHeaderList);
//			//System.out.print(invoicehdrlist);
//			
//			for (int i = 0; i < generalFetchInvoiceHeaderList.length(); i++) {
//
//				GeneralInvoiceBean hdrbean = new GeneralInvoiceBean();
//				JSONObject jsonObj1 = generalFetchInvoiceHeaderList.getJSONObject(i);
//
//				hdrbean.setInvoiceno(jsonObj1.getString("invoiceno"));
//				hdrbean.setInvoicedt(jsonObj1.getString("invoicedt"));
//				hdrbean.setBcamount(Double.parseDouble(jsonObj1.getString("bcamount")));
//				hdrbean.setTcamount(Double.parseDouble(jsonObj1.getString("tcamount")));
//				hdrbean.setMlocode(jsonObj1.getString("mlocode"));
//				hdrbean.setMloname(jsonObj1.getString("mloname"));
//				hdrbean.setMloshortname(jsonObj1.getString("mloshortname"));
//				hdrbean.setCustomeracctheadcode(jsonObj1.getString("customeracctheadcode"));
//				hdrbean.setSubject(jsonObj1.getString("subject"));
//				hdrbean.setCurrency(jsonObj1.getString("currency"));
//				hdrbean.setExchangerate(jsonObj1.getString("exchangerate"));
//				hdrbean.setPayercode(jsonObj1.getString("payercode"));
//				hdrbean.setPayername(jsonObj1.getString("payername"));
//				hdrbean.setPayershortname(jsonObj1.getString("payershortname"));
//				hdrbean.setPayeracctheadcode(jsonObj1.getString("payeracctheadcode"));
//				hdrbean.setSector(jsonObj1.getString("sector"));
//				hdrbean.setTues20(Integer.parseInt(jsonObj1.getString("tues20")));
//				hdrbean.setTues40(Integer.parseInt(jsonObj1.getString("tues40")));
//				hdrbean.setVessel(jsonObj1.getString("vessel"));
//				hdrbean.setVoyage(jsonObj1.getString("voyage"));
//				hdrbean.setPol(jsonObj1.getString("pol"));
//				hdrbean.setPod(jsonObj1.getString("pod"));
//				hdrbean.setCompany(jsonObj1.getString("company"));
//				hdrbean.setQuotationno(jsonObj1.getString("quotationno"));
//				hdrbean.setMainaccountcode(jsonObj1.getString("mainaccountcode"));
//				hdrbean.setSubgroupcode(jsonObj1.getString("subgroupcode"));
//			
//				genaralInvoiceheaderList.add(hdrbean);
//
//			}
//			
//			for (GeneralInvoiceBean hdrbean : genaralInvoiceheaderList) {
//
//				Integer Count = jdbcTemplate.queryForObject("select count(reference_inv_no) from safeen_sin_generalinvoice_hdr_temp where reference_inv_no =?", Integer.class,
//						hdrbean.getInvoiceno());
//
//				if (Count == 0) {
//
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SaveGeneralinvoiceHdrTemp,
//							new Object[] { hdrbean.getInvoiceno(), hdrbean.getInvoicedt(), hdrbean.getMlocode(), hdrbean.getSubject(), hdrbean.getCurrency(),
//									hdrbean.getExchangerate(), hdrbean.getVoyage(), hdrbean.getSector(), hdrbean.getTues20(), hdrbean.getTues40(), hdrbean.getBcamount(),
//									hdrbean.getTcamount(), hdrbean.getPayeracctheadcode(), hdrbean.getVessel(), hdrbean.getPol(), hdrbean.getPod(), hdrbean.getCompany(),
//									hdrbean.getQuotationno(), hdrbean.getMainaccountcode(), hdrbean.getSubgroupcode(), hdrbean.getMloname(), hdrbean.getMloshortname(),
//									hdrbean.getPayername(), hdrbean.getPayercode(), hdrbean.getPayershortname(), userDetails.getUserId() });
//
//				}
//
//			}
//
//			
//			for (int i = 0; i < generalFetchInvoiceInvoiceDetailList.length(); i++) {
//
//				GeneralInvoiceBean dtlbean = new GeneralInvoiceBean();
//				JSONObject jsonObj1 = generalFetchInvoiceInvoiceDetailList.getJSONObject(i);
//
//				dtlbean.setInvoiceno(jsonObj1.getString("invoiceno"));
//				dtlbean.setSlNo(jsonObj1.getString("slNo"));
//				dtlbean.setBcamount(Double.parseDouble(jsonObj1.getString("bcamount")));
//				dtlbean.setTcamount(Double.parseDouble(jsonObj1.getString("tcamount")));
//				dtlbean.setParticulars(jsonObj1.getString("particulars"));
//				dtlbean.setDescription(jsonObj1.getString("description"));
//				dtlbean.setSubgroupcode(jsonObj1.getString("subgroupcode"));
//				dtlbean.setPol(jsonObj1.getString("pol"));
//				dtlbean.setVessel(jsonObj1.getString("vessel"));
//				dtlbean.setVoyage(jsonObj1.getString("voyage"));
//				dtlbean.setSector(jsonObj1.getString("sector"));
//				dtlbean.setVattype(jsonObj1.getString("vattype"));
//				dtlbean.setVatperc(Double.parseDouble(String.valueOf(jsonObj1.getString("vatperc"))));
//				dtlbean.setVatexrate(Double.parseDouble(String.valueOf(jsonObj1.getString("vatexrate"))));
//				dtlbean.setVatbc(Double.parseDouble(String.valueOf(jsonObj1.getString("vatbc"))));
//				dtlbean.setVattc(Double.parseDouble(String.valueOf(jsonObj1.getString("vattc"))));
//				dtlbean.setVataed(Double.parseDouble(String.valueOf(jsonObj1.getString("vataed"))));
//				genaralInvoiceList.add(dtlbean);
//
//			}
//			for (GeneralInvoiceBean dtlbean : genaralInvoiceList) {
//
//				Integer Count = jdbcTemplate.queryForObject("select count(*)::int from safeen_sin_generalinvoice_dtl_temp where reference_inv_no=? and particulars=? and description=? and sl_no =?::int", Integer.class,
//						dtlbean.getInvoiceno(),dtlbean.getParticulars(),dtlbean.getDescription(),dtlbean.getSlNo());
//
//				if (Count == 0) {
//					
//
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SaveGeneralinvoiceDtlTemp,
//							new Object[] { dtlbean.getInvoiceno(), dtlbean.getSlNo(), dtlbean.getParticulars(), dtlbean.getDescription(), dtlbean.getTcamount(),
//									dtlbean.getBcamount(), dtlbean.getVessel(), dtlbean.getVoyage(), dtlbean.getSector(), dtlbean.getVattype(), dtlbean.getVatperc(),dtlbean.getVatexrate(),
//									dtlbean.getVattc(), dtlbean.getVatbc(), dtlbean.getVataed() });
//
//				}
//
//			}
//			
//			for (int i = 0; i < generalFetchInvoiceInvoiceContainerDetailBean.length(); i++) {
//
//				GeneralInvoiceBean dtlbean = new GeneralInvoiceBean();
//				JSONObject jsonObj1 = generalFetchInvoiceInvoiceContainerDetailBean.getJSONObject(i);
//
//				dtlbean.setInvoiceno(jsonObj1.getString("invoiceno"));
//				dtlbean.setQuotationno(jsonObj1.getString("quotationno"));
//				dtlbean.setSafeeninvoicereferenceno(jsonObj1.getString("safeeninvoicereferenceno"));
//				dtlbean.setVoyage(jsonObj1.getString("voyage"));
//				dtlbean.setMloname(jsonObj1.getString("mloname"));
//				dtlbean.setPol(jsonObj1.getString("pol"));
//				dtlbean.setPod(jsonObj1.getString("pod"));
//				dtlbean.setContainerType(jsonObj1.getString("containerType"));
//				dtlbean.setContainerNO(jsonObj1.getString("containerNO"));
//				dtlbean.setSlotsize(jsonObj1.getString("slotsize"));
//				dtlbean.setWeight(jsonObj1.getString("weight"));
//				dtlbean.setImco(jsonObj1.getString("imco"));
//				dtlbean.setRefer(jsonObj1.getString("refer"));
//				dtlbean.setRemarks(jsonObj1.getString("remarks"));
//				genaralInvoiceContainerList.add(dtlbean);
//
//			}
//
//			for (GeneralInvoiceBean dtlbean : genaralInvoiceContainerList) {
//
//				Integer Count = jdbcTemplate.queryForObject("select count(*)::int from safeen_sin_generalinvoice_container where reference_inv_no=? and containerno=?",
//						Integer.class, dtlbean.getInvoiceno(), dtlbean.getContainerNO());
//
//				if (Count == 0) {
//
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SaveGeneralinvoiceContainerDtl,
//							new Object[] { dtlbean.getInvoiceno(), dtlbean.getMloname(), dtlbean.getPol(), dtlbean.getPod(), dtlbean.getContainerType(), dtlbean.getContainerNO(),
//									dtlbean.getSlotsize(), dtlbean.getWeight(), dtlbean.getImco(), dtlbean.getRefer(), dtlbean.getRemarks() });
//
//				}
//
//			}
//			
//			
//			
//			
//			
//			for (int i = 0; i < voyageList.length(); i++) {
//
//				PhcInvoiceBean savebean = new PhcInvoiceBean();
//				JSONObject jsonObj1 = voyageList.getJSONObject(i);
//
//				savebean.setVoyageid(jsonObj1.getString("voyageid"));
//				savebean.setVesselid(jsonObj1.getString("vesselid"));
//				savebean.setSectorid(jsonObj1.getString("sectorid"));
//				savebean.setVesseloptr(jsonObj1.getString("vesseloptr"));
//				savebean.setSectorname(jsonObj1.getString("sectorname"));
//				savebean.setVesselname(jsonObj1.getString("vesselname"));
//				
//
//				voyagelist.add(savebean);
//
//			}
//
//			for (PhcInvoiceBean lbean : voyagelist) {
//
//				Integer Count = jdbcTemplate.queryForObject("select count(*) from  safeen_voyage where vessel_id=? and voyage_id=?", Integer.class, lbean.getVesselid(),
//						lbean.getVoyageid());
//				if (Count == 0) {
//
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.Savevoyage,
//							new Object[] { lbean.getVoyageid(), lbean.getVesselid(), lbean.getSectorid(), lbean.getVesseloptr(), lbean.getSectorname(), lbean.getVesselname() });
//				}
//			}
//
//			for (int i = 0; i < voyagePortList.length(); i++) {
//
//				PhcInvoiceBean isavebean = new PhcInvoiceBean();
//				JSONObject jsonObj1 = voyagePortList.getJSONObject(i);
//
//				isavebean.setVoyageid(jsonObj1.getString("voyageid"));
//				isavebean.setPortsequence(jsonObj1.getString("portsequence"));
//				isavebean.setFromportid(jsonObj1.getString("fromportid"));
//				isavebean.setToportid(jsonObj1.getString("toportid"));
//				isavebean.setEta(jsonObj1.getString("eta"));
//				isavebean.setEtd(jsonObj1.getString("etd"));
//
//				voyageportlist.add(isavebean);
//
//			}
//
//			for (PhcInvoiceBean llbean : voyageportlist) {
//
//				Integer count = jdbcTemplate.queryForObject("select count(*) from  safeen_voyage_port where voyage_id=? and port_sequence=? and from_port_id=? ", Integer.class,
//						llbean.getVoyageid(), llbean.getPortsequence(), llbean.getFromportid());
//				if (count == 0) {
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SaveVoyagePort, new Object[] { llbean.getVoyageid(), llbean.getPortsequence(), llbean.getFromportid(), llbean.getToportid()
//							, llbean.getEta()});
//				}
//			}
//			
//			
//			
//			
//			for (int i = 0; i < invoicehdrlist.length(); i++) {
//				SafeenInvoiceGenerationBean savebean = new SafeenInvoiceGenerationBean();
//				JSONObject jsonObj1 = invoicehdrlist.getJSONObject(i);
//
//				savebean.setInvoiceNo(jsonObj1.getString("invoiceno"));
//				savebean.setSafeenInvoiceDate(jsonObj1.getString("safeeninvoicedate"));
//				savebean.setCustomer(jsonObj1.getString("customer"));
//				savebean.setAgent(jsonObj1.getString("agent"));
//				savebean.setPayercode(jsonObj1.getString("payercode"));
//				savebean.setMlocode(jsonObj1.getString("mlocode"));
//				savebean.setSubject(jsonObj1.getString("subject"));
//				savebean.setBlNo(jsonObj1.getString("blno"));
//				savebean.setLine(jsonObj1.getString("line"));
//				savebean.setCurrency(jsonObj1.getString("currency"));
//				savebean.setExchangerate(Double.parseDouble(jsonObj1.getString("exchangerate")));
//				savebean.setVoyage(jsonObj1.getString("voyage"));
//				savebean.setBcAmount(Double.parseDouble(jsonObj1.getString("bcamount")));
//				savebean.setTcAmount(Double.parseDouble(jsonObj1.getString("tcamount")));
//				savebean.setVessel(jsonObj1.getString("vessel"));
//				savebean.setVesselname(jsonObj1.getString("vesselname"));
//				savebean.setPol(jsonObj1.getString("pol"));
//				savebean.setPod(jsonObj1.getString("pod"));
//				savebean.setCompany(jsonObj1.getString("company"));
//				savebean.setSkipIRN(Boolean.parseBoolean(jsonObj1.getString("skipIRN")));
//				savebean.setSailingdate(jsonObj1.getString("sailingdate"));
//				savebean.setSafeenInvoiceReferenceNo(jsonObj1.getString("safeeninvoicereferenceno"));
//				savebean.setCustomerName(jsonObj1.getString("customername"));
//				savebean.setSector(jsonObj1.getString("sector"));
//				invheaderList.add(savebean);
//
//			}
//
//			for (SafeenInvoiceGenerationBean rbean : invheaderList) {
//
//				Integer invoiceCount = jdbcTemplate.queryForObject("select count(safeen_invoice) from safeen_sin_invoice_hdr_temp where safeen_invoice=?", Integer.class,
//						rbean.getSafeenInvoiceReferenceNo());
//				if (invoiceCount == 0) {
//
//					String currency = "SGD";
//
//					DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//					LocalDateTime now = LocalDateTime.now();
//					dtf.format(now);
//					String str = dtf.format(now);
//					// rbean.setSafeenInvoiceDate(str);
//
//					exrate = jdbcTemplate.queryForObject("select * from vw_get_safeen_SIN_invoice_dtl_exrate(?)", Double.class, rbean.getSailingdate());
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_SIN_INVOICE_HDR_temp,
//							new Object[] { rbean.getSafeenInvoiceReferenceNo(), rbean.getSafeenInvoiceDate(), rbean.getCustomer(), rbean.getCustomerName(), rbean.getAgent(),
//									currency, exrate, rbean.getStatus(), rbean.getBlNo(), rbean.getPol(), rbean.getPod(), rbean.getSubject(), rbean.getBcAmount(),
//									rbean.getTcAmount() * exrate, rbean.getVessel(), rbean.getVoyage(), rbean.getSailingdate(), userId, 0, rbean.getCompany(), rbean.getPayercode(),
//									rbean.getMlocode(),rbean.getVesselname(),rbean.getSector() });
//					data = "1";
//				}
//
//			}
//			for (int i = 0; i < invoicedtllist.length(); i++) {
//				SafeenInvoiceGenerationBean savebean = new SafeenInvoiceGenerationBean();
//				JSONObject jsonObj1 = invoicedtllist.getJSONObject(i);
//
//				savebean.setInvoiceNo(jsonObj1.getString("invoiceno"));
//				savebean.setSlNo(jsonObj1.getString("slNo"));
//				savebean.setDescription(jsonObj1.getString("description"));
//				savebean.setParticulars(jsonObj1.getString("particulars"));
//				savebean.setSafeenInvoiceReferenceNo(jsonObj1.getString("safeeninvoicereferenceno"));
//				savebean.setSafeenInvoiceDate(jsonObj1.getString("invoicedate"));
//				savebean.setBcAmount(Double.parseDouble(jsonObj1.getString("amountBC")));
//				savebean.setTcAmount(Double.parseDouble(jsonObj1.getString("amountTC")));
//
//				invdtlList.add(savebean);
//
//				int accountCount = jdbcTemplate.queryForObject(
//						"select count(*)::int from safeen_sin_invoice_dtl_temp where safeen_invoice=? and particulars=? and description=? and sl_no =?::int ",
//						new Object[] { savebean.getSafeenInvoiceReferenceNo(), "20020032", savebean.getDescription(), savebean.getSlNo() }, Integer.class);
//
//				DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//				LocalDateTime now = LocalDateTime.now();
//				dtf.format(now);
//				String str = dtf.format(now);
//
//				if (accountCount == 0) {
//
//					exrate = jdbcTemplate.queryForObject("select * from vw_get_safeen_SIN_invoice_dtl_exrate(?)", Double.class,str);
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_SIN_INVOICE_DTL_temp, new Object[] { savebean.getSafeenInvoiceDate(), savebean.getSlNo(),
//							"20020032", savebean.getDescription(), savebean.getBcAmount(), savebean.getTcAmount() * exrate, savebean.getSafeenInvoiceReferenceNo() });
//
//				}
//
//			}
//
//			for (int i = 0; i < invoicecontainerlist.length(); i++) {
//				SafeenInvoiceGenerationBean savebean = new SafeenInvoiceGenerationBean();
//				JSONObject jsonObj1 = invoicecontainerlist.getJSONObject(i);
//
//				savebean.setInvoiceNo(jsonObj1.getString("invoiceno"));
//				savebean.setSlNo(jsonObj1.getString("slNo"));
//				savebean.setType(jsonObj1.getString("type"));
//				savebean.setContainerno(jsonObj1.getString("containerno"));
//				savebean.setWeight(jsonObj1.getString("weight"));
//				savebean.setMlocode(jsonObj1.getString("mlocode"));
//				savebean.setSlot(jsonObj1.getString("slot"));
//				savebean.setSlotsize(jsonObj1.getString("slotsize"));
//				savebean.setStatus(jsonObj1.getString("status"));
//				savebean.setPol(jsonObj1.getString("pol"));
//				savebean.setPod(jsonObj1.getString("pod"));
//				savebean.setContrtype(jsonObj1.getString("contrtype"));
//				savebean.setPolseq(jsonObj1.getString("polseq"));
//				savebean.setVgm(jsonObj1.getString("vgm"));
//				savebean.setContainertype(jsonObj1.getString("contrtype"));
//				savebean.setSubslot(jsonObj1.getString("subslot"));
//				savebean.setSafeenInvoiceReferenceNo(jsonObj1.getString("safeeninvoicereferenceno"));
//
//				invcontainerList.add(savebean);
//				int accountCount = jdbcTemplate.queryForObject("select count(*)::int from safeen_sin_slot_msg_dtl_temp where safeen_invoice=? and container_no=?",
//						new Object[] { savebean.getSafeenInvoiceReferenceNo(), savebean.getContainerno() }, Integer.class);
//
//				if (accountCount == 0) {
//
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_SIN_INVOICE_CONTAINER_temp,
//							new Object[] { savebean.getSafeenInvoiceReferenceNo(), savebean.getType(), savebean.getMlocode(), savebean.getSlot(), savebean.getSlotsize(),
//									savebean.getContainerno(), savebean.getStatus(), savebean.getWeight(), savebean.getPolseq(), savebean.getPol(), savebean.getPod(),
//									savebean.getContrtype(), savebean.getSubslot(), savebean.getSafeenInvoiceDate(), savebean.getVgm(), savebean.getContainertype() });
//
//				}
//
//			}
//
//			for (int i = 0; i < invconlist.length(); i++) {
//				SafeenInvoiceGenerationBean savebean = new SafeenInvoiceGenerationBean();
//				JSONObject jsonObj1 = invconlist.getJSONObject(i);
//
//				savebean.setInvoiceNo(jsonObj1.getString("invoiceno"));
//				savebean.setSafeenInvoiceReferenceNo(jsonObj1.getString("safeeninvoicereferenceno"));
//				savebean.setContainerno(jsonObj1.getString("containerid"));
//				savebean.setSurid(jsonObj1.getString("surid"));
//				savebean.setQty(Double.parseDouble(jsonObj1.getString("qty")));
//				savebean.setRate(Double.parseDouble(jsonObj1.getString("rate")));
//				savebean.setPol(jsonObj1.getString("pol"));
//				savebean.setPod(jsonObj1.getString("pod"));
//				savebean.setLumpsumrate(Double.parseDouble(jsonObj1.getString("lumpsumrate")));
//				savebean.setAmountBC(Double.parseDouble(jsonObj1.getString("amountBC")));
//				savebean.setAmountTC(Double.parseDouble(jsonObj1.getString("amountTC")));
//				savebean.setVattype(jsonObj1.getString("vattype"));
//				savebean.setVatperc(Double.parseDouble(String.valueOf(jsonObj1.getString("vatperc"))));
//				savebean.setVatexgrate(Double.parseDouble(jsonObj1.getString("vatexgrate")));
//				savebean.setOfamountaed(Double.parseDouble(jsonObj1.getString("ofamountaed")));
//				savebean.setQuotcurrencyrate(Double.parseDouble(jsonObj1.getString("quotcurrencyrate")));
//				invinvList.add(savebean);
//
//				int accountCount = jdbcTemplate.queryForObject("select count(*)::int from safeen_sin_invoice_con_dtl_temp where safeen_invoice=? and container_id=?::int and sur_id=?",
//						new Object[] { savebean.getSafeenInvoiceReferenceNo(), savebean.getContainerno(), savebean.getSurid() }, Integer.class);
//
//				if (accountCount == 0) {
//
//					jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_SIN_INVOICE_CON_DTL,
//							new Object[] { savebean.getSafeenInvoiceReferenceNo(), savebean.getContainerno(), savebean.getSurid(), savebean.getQty(), savebean.getRate(),
//									savebean.getPol(), savebean.getPod(), savebean.getLumpsumrate(), savebean.getAmountBC(), savebean.getAmountTC() * exrate, savebean.getVattype(),
//									savebean.getVatperc(), savebean.getVatexgrate(), savebean.getOfamountaed(), savebean.getQuotcurrencyrate() });
//
//				}
//
//			}
//
//			for (int b = 0; b < blList.length(); b++) {
//				BillOfLaddingBean blBean = new BillOfLaddingBean();
//				JSONObject jsonObj1 = blList.getJSONObject(b);
//
//				System.out.print(jsonObj1.toString());
//
//				blBean.setInvoiceno(jsonObj1.getString("invoiceno"));
//				blBean.setBillNo(jsonObj1.getString("billNo"));
//				blBean.setSailDate(jsonObj1.getString("sailDate"));
//				blBean.setBillDate(jsonObj1.getString("billDate"));
//				// blBean.setMloName(jsonObj1.getString("mlo"));
//				blBean.setShipper1(checkData(jsonObj1.getString("shipper1")));
//				blBean.setMloName(checkData(jsonObj1.getString("mloName")));
//				blBean.setNotify(checkData(jsonObj1.getString("notify")));
//				blBean.setLoading(jsonObj1.getString("loading"));
//				blBean.setShipper(checkData(jsonObj1.getString("shipper")));
//				blBean.setShipperCode(checkData(jsonObj1.getString("shipperCode")));
//				blBean.setConsignee(checkData(jsonObj1.getString("consignee")));
//				blBean.setVessel(checkData(jsonObj1.getString("vessel")));
//				blBean.setVoyage(checkData(jsonObj1.getString("voyage")));
//				blBean.setPol(checkData(jsonObj1.getString("pol")));
//				blBean.setPod(jsonObj1.getString("pod"));
//				blBean.setPlace(checkData(jsonObj1.getString("pol")));
//				blBean.setNobillofladding(checkData(jsonObj1.getString("nobillofladding")));
//				blBean.setMarksandnumbers(checkData(jsonObj1.getString("marksandnumbers")));
//				blBean.setNoofpackers(checkData(jsonObj1.getString("noofpackers")));
//				blBean.setDescofgoods(checkData(jsonObj1.getString("descofgoods")));
//				blBean.setGrossweight(checkData(jsonObj1.getString("grossweight")));
//				blBean.setFright(checkData(jsonObj1.getString("fright")));
//				blBean.setService(checkData(jsonObj1.getString("service")));
//				blBean.setMesurement(checkData(jsonObj1.getString("mesurement")));
//				blBean.setAgent(checkData(jsonObj1.getString("agent")));
//				blBean.setValueReceipt(checkData(jsonObj1.getString("valueReceipt")));
//				blBean.setCarriage(checkData(jsonObj1.getString("carriage")));
//				blBean.setFpod(checkData(jsonObj1.getString("fpod")));
//				blBean.setShipment(checkData(jsonObj1.getString("shipment")));
//
//				blBean.setConsigneeMloAddr(checkData(jsonObj1.getString("consigneeMloAddr")));
//				blBean.setConsigneeMloAddr1(checkData(jsonObj1.getString("consigneeMloAddr1")));
//				blBean.setConsigneeMloArea(checkData(jsonObj1.getString("consigneeMloArea")));
//				blBean.setConsigneeMloCountry(checkData(jsonObj1.getString("consigneeMloCountry")));
//				blBean.setConsigneeMloTelex(checkData(jsonObj1.getString("consigneeMloTelex")));
//				blBean.setConsigneeMloAddrsDtl(checkData(jsonObj1.getString("consigneeMloAddrsDtl")));
//
//				invBlList.add(blBean);
//
//				int accountCount = jdbcTemplate.queryForObject("select count(*)::int from safeen_sin_invoice_bl_temp where safeen_bl = ?", new Object[] { blBean.getBillNo() },
//						Integer.class);
//
//				if (accountCount == 0) {
//
//					int value = jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SAFEEN_SIN_BL,
//							new Object[] { blBean.getInvoiceno(), blBean.getBillNo(), blBean.getLoading(), blBean.getMloName(), blBean.getShipper1(), blBean.getConsignee(),
//									blBean.getVoyage(), blBean.getPol(), blBean.getPod(), "", blBean.getFpod(), blBean.getPlace(), "", blBean.getNotify(), blBean.getNoofpackers(),
//									blBean.getDescofgoods(), blBean.getGrossweight(), blBean.getVoyage(), userId, blBean.getVessel(), "", blBean.getSailDate(),
//									blBean.getConsigneeMloAddr(), blBean.getConsigneeMloAddr1(), blBean.getConsigneeMloCountry(), blBean.getConsigneeMloArea(),
//									blBean.getConsigneeMloTelex(), blBean.getConsigneeMloAddrsDtl() });
//
//				}
//
//			}
//
//			for (int i = 0; i < lCNHDRList.length(); i++) {
//				CreditNoteSyncBean creditHdrBean = new CreditNoteSyncBean();
//
//				JSONObject jsonObj1 = lCNHDRList.getJSONObject(i);
//
//				creditHdrBean.setCreditnoteno(checkData(jsonObj1.getString("creditnoteno")));
//				creditHdrBean.setCreditnotedate(checkData(jsonObj1.getString("creditnotedate")));
//				creditHdrBean.setSafeeninvoiceno(checkData(jsonObj1.getString("safeeninvoiceno")));
//				creditHdrBean.setCreditnoteinvoiceno(checkData(jsonObj1.getString("creditnoteinvoiceno")));
//				creditHdrBean.setPayercode(checkData(jsonObj1.getString("payercode")));
//				creditHdrBean.setCreditnoteaccounthead(checkData(jsonObj1.getString("creditnoteaccounthead")));
//				creditHdrBean.setCreditnotecurrency(checkData(jsonObj1.getString("creditnotecurrency")));
//				creditHdrBean.setCreditnoteexchangerate(Double.parseDouble(jsonObj1.getString("creditnoteexchangerate")));
//				creditHdrBean.setCreditnotenarration(checkData(jsonObj1.getString("creditnotenarration")));
//				creditHdrBean.setCompanycode(checkData(jsonObj1.getString("companycode")));
//				creditHdrBean.setQuotationno(checkData(jsonObj1.getString("quotationno")));
//				creditHdrBean.setApprovedsign(checkData(jsonObj1.getString("approvedsign")));
//				creditHdrBean.setRejectedremarks(checkData(jsonObj1.getString("rejectedremarks")));
//				creditHdrBean.setBcamount(Double.parseDouble(jsonObj1.getString("bcamount")));
//				creditHdrBean.setTcamount(Double.parseDouble(jsonObj1.getString("tcamount")));
//				creditHdrBean.setWithoutinvno(checkData(jsonObj1.getString("withoutinvno")));
//				creditHdrBean.setSflocation(checkData(jsonObj1.getString("location")));
//				creditHdrBean.setInvoicedt(checkData(jsonObj1.getString("invoicedt")));
//
//				lCnHDRList.add(creditHdrBean);
//
////				int cnCount = jdbcTemplate.queryForObject("select count(*) from  safeen_creditnote_hdr where safeen_creditnote_no=? and creditnote_invoice_no=?",
////						new Object[] { creditHdrBean.getCreditnoteno(), creditHdrBean.getCreditnoteinvoiceno() }, Integer.class);
//
//			}
//
//			for (int i = 0; i < lCNDTLList.length(); i++) {
//				CreditNoteSyncBean creditDtlBean = new CreditNoteSyncBean();
//
//				JSONObject jsonObj1 = lCNDTLList.getJSONObject(i);
//
//				creditDtlBean.setDtlcreditnoteno(checkData(jsonObj1.getString("dtlcreditnoteno")));
//				creditDtlBean.setDtlcreditnoteaccounthead(checkData(jsonObj1.getString("dtlcreditnoteaccounthead")));
//				creditDtlBean.setDtlcreditnotecurrency(checkData(jsonObj1.getString("dtlcreditnotecurrency")));
//				creditDtlBean.setDtlcreditnoteexchnagerate(Double.parseDouble(jsonObj1.getString("dtlcreditnoteexchnagerate")));
//				creditDtlBean.setDtlcreditnotenarration(checkData(jsonObj1.getString("dtlcreditnotenarration")));
//				creditDtlBean.setDtlcreditnoteslno(Integer.parseInt(jsonObj1.getString("dtlcreditnoteslno")));
//				creditDtlBean.setDtlcreditnoteamountusd(Double.parseDouble(jsonObj1.getString("dtlcreditnoteamountusd")));
//				creditDtlBean.setDtlcreditnoteamount(Double.parseDouble(jsonObj1.getString("dtlcreditnoteamount")));
//
//				lCnDTLList.add(creditDtlBean);
//
////				int cnCount = jdbcTemplate.queryForObject("select count(*) from   safeen_creditnote_dtl where safeen_creditnote_no=? and creditnote_account_head=?",
////						new Object[] { creditDtlBean.getDtlcreditnoteno(), creditDtlBean.getDtlcreditnoteaccounthead() }, Integer.class);
//
//			}
//
//			for (int i = 0; i < ltemphdrcn.length(); i++) {
//				CreditNoteSyncBean creditHdrBean = new CreditNoteSyncBean();
//
//				JSONObject jsonObj1 = ltemphdrcn.getJSONObject(i);
//
//				creditHdrBean.setCreditnoteno(checkData(jsonObj1.getString("creditnoteno")));
//				creditHdrBean.setCreditnotedate(checkData(jsonObj1.getString("creditnotedate")));
//				creditHdrBean.setSafeeninvoiceno(checkData(jsonObj1.getString("safeeninvoiceno")));
//				creditHdrBean.setCreditnoteinvoiceno(checkData(jsonObj1.getString("creditnoteinvoiceno")));
//				creditHdrBean.setPayercode(checkData(jsonObj1.getString("payercode")));
//				creditHdrBean.setCreditnoteaccounthead(checkData(jsonObj1.getString("creditnoteaccounthead")));
//				creditHdrBean.setCreditnotecurrency(checkData(jsonObj1.getString("creditnotecurrency")));
//				creditHdrBean.setCreditnoteexchangerate(Double.parseDouble(jsonObj1.getString("creditnoteexchangerate")));
//				creditHdrBean.setCreditnotenarration(checkData(jsonObj1.getString("creditnotenarration")));
//				creditHdrBean.setCompanycode(checkData(jsonObj1.getString("companycode")));
//				creditHdrBean.setBcamount(Double.parseDouble(jsonObj1.getString("bcamount")));
//				creditHdrBean.setTcamount(Double.parseDouble(jsonObj1.getString("tcamount")));
//				creditHdrBean.setWithoutinvno(checkData(jsonObj1.getString("withoutinvno")));
//				creditHdrBean.setPayername(checkData(jsonObj1.getString("payername")));
//				creditHdrBean.setInvoicedt(checkData(jsonObj1.getString("invoicedt")));
//				creditHdrBean.setSflocation(checkData(jsonObj1.getString("location")));
//				creditHdrBean.setPayershortname(checkData(jsonObj1.getString("payershortname")));
//
//				lCnHDRList.add(creditHdrBean);
//
//				int cnCount = jdbcTemplate.queryForObject("select count(*) from  safeen_sin_creditnote_temp_hdr where creditnote_no=? and creditnote_invoice_no=?",
//						new Object[] { creditHdrBean.getCreditnoteno(), creditHdrBean.getCreditnoteinvoiceno() }, Integer.class);
//
//				if (cnCount == 0) {
//					int value = jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_TEMP_SIN_CNHDR_,
//							new Object[] { creditHdrBean.getCreditnoteno(), creditHdrBean.getCreditnotedate(), creditHdrBean.getSafeeninvoiceno(),
//									creditHdrBean.getCreditnoteaccounthead(), creditHdrBean.getCreditnotecurrency(), creditHdrBean.getCreditnoteexchangerate(),
//									creditHdrBean.getCreditnotenarration(), creditHdrBean.getCompanycode(), creditHdrBean.getBcamount(), creditHdrBean.getTcamount(),
//									creditHdrBean.getWithoutinvno(), creditHdrBean.getPayercode(), creditHdrBean.getPayershortname(), creditHdrBean.getPayername(),
//									creditHdrBean.getInvoicedt(), creditHdrBean.getSflocation() });
//
//				}
//
//			}
//
//			for (int i = 0; i < ltempdtlcn.length(); i++) {
//				CreditNoteSyncBean creditDtlBean = new CreditNoteSyncBean();
//
//				JSONObject jsonObj1 = ltempdtlcn.getJSONObject(i);
//
//				creditDtlBean.setDtlcreditnoteno(checkData(jsonObj1.getString("dtlcreditnoteno")));
//				creditDtlBean.setDtlcreditnoteaccounthead(checkData(jsonObj1.getString("dtlcreditnoteaccountheaddetail")));
//				creditDtlBean.setDtlcreditnotecurrency(checkData(jsonObj1.getString("dtlcreditnotecurrency")));
//				creditDtlBean.setDtlcreditnoteexchnagerate(Double.parseDouble(jsonObj1.getString("dtlcreditnoteexchnagerate")));
//				creditDtlBean.setDtlcreditnotenarration(checkData(jsonObj1.getString("dtlcreditnotenarration")));
//				creditDtlBean.setDtlcreditnoteslno(Integer.parseInt(jsonObj1.getString("dtlcreditnoteslno")));
//				creditDtlBean.setDtlcreditnoteamountusd(Double.parseDouble(jsonObj1.getString("dtlcreditnoteamountusd")));
//				creditDtlBean.setDtlcreditnoteamount(Double.parseDouble(jsonObj1.getString("dtlcreditnoteamount")));
//
//				creditDtlBean.setVoyage(checkData(jsonObj1.getString("voyage")));
//				creditDtlBean.setVessel(checkData(jsonObj1.getString("vessel")));
//				creditDtlBean.setSector(checkData(jsonObj1.getString("sector")));
//				creditDtlBean.setVatcode(checkData(jsonObj1.getString("vatcode")));
//				creditDtlBean.setVatusd(Double.parseDouble(jsonObj1.getString("vatusd")));
//				creditDtlBean.setVataed(Double.parseDouble(jsonObj1.getString("vataed")));
//				creditDtlBean.setVatperc(Double.parseDouble(jsonObj1.getString("vatperc")));
//
//				lCnDTLList.add(creditDtlBean);
//
//				int cnCount = jdbcTemplate.queryForObject("select count(*) from   safeen_sin_creditnote_temp_dtl where creditnote_no=? and creditnote_account_head=?",
//						new Object[] { creditDtlBean.getDtlcreditnoteno(), creditDtlBean.getDtlcreditnoteaccounthead() }, Integer.class);
//
//				if (cnCount == 0) {
//					int value = jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.SAVE_SIN_CNDTL_,
//							new Object[] { creditDtlBean.getDtlcreditnoteno(), creditDtlBean.getDtlcreditnoteaccounthead(), creditDtlBean.getDtlcreditnotecurrency(),
//									creditDtlBean.getDtlcreditnoteexchnagerate(), creditDtlBean.getDtlcreditnoteamount(), creditDtlBean.getDtlcreditnotenarration(),
//									creditDtlBean.getDtlcreditnoteamountusd(), creditDtlBean.getDtlcreditnoteslno(), creditDtlBean.getDtlsubaccountcode(),
//									creditDtlBean.getVoyage(), creditDtlBean.getVessel(), creditDtlBean.getSector(), creditDtlBean.getVatcode(), creditDtlBean.getVatusd(),
//									creditDtlBean.getVataed(), creditDtlBean.getVatperc() });
//
//				}
//
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<SafeenInvoiceGenerationBean> getdraftSINlist(int limit, int offset) throws Exception {
		List<SafeenInvoiceGenerationBean> lInvoiceBean = new ArrayList<>();
		try {

            String query ="select  safeen_invoice invoiceNo,to_char(sihd.invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
            		+ "	sihd.customer_name  customerName, 'USD' as safeencurrency , "
            		+ "	bl_no blno,sihd.pol,sihd.pod,sihd.total bcAmount, sihd.vessel vessel, sihd.voyage voyage,COALESCE(scth.creditnote_no, '') creditnoteno "
            		+ "	from safeen_sin_invoice_hdr_temp sihd "
//            		+ "	inner join safeen_mlo_map smm on smm.safeen_mlo_code=sihd.mlo_code "
//            		+ " inner join mlo_master mm on mm.mlo_code = smm.gfs_mlo_code "
            		+ " left join safeen_sin_creditnote_temp_hdr scth on scth.creditnote_invoice_no =sihd.safeen_invoice "
            		+ "	where sihd.invoice_no IS NULL OR sihd.invoice_no = '' order by sihd.invoice_dt asc";
			lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(SafeenInvoiceGenerationBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}
	
	
	@Override
	public List<GeneralInvoiceBean> generalInvoicedraftSINlist(int limit, int offset) {
		List<GeneralInvoiceBean> lInvoiceBean = new ArrayList<>();
		try {

            String query =" select  reference_inv_no  invoiceNo,to_char(ssght.invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,ssght.mlo_code safeenmlocode,"
            		+ " ssght.mlo_name  customerName,ssght.payer_name  payerName, 'USD' as safeencurrency , quotation_no  blno,ssght.pol,ssght.pod,"
            		+ " ssght.bc_amount bcAmount,ssght.tc_amount tcAmount, ssght.vessel vessel, ssght.voyage_code  voyage "
            		+ " from safeen_sin_generalinvoice_hdr_temp ssght "
            		+ " where ssght.invoice_no IS NULL OR ssght.invoice_no = '' order by ssght.invoice_dt asc  ";
			lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}

	@Override
	public List<SafeenInvoiceGenerationBean> getinvoiceSINlist(int limit, int offset) throws Exception {
		List<SafeenInvoiceGenerationBean> lInvoiceBean = new ArrayList<>();
		try {

//			String query = " select  invoice_no invoiceNo,safeen_invoice safeenInvoiceReferenceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
//					+ " sihd.customer_name  customername, sihd.currency as currency ,pm.payer_name as agent, "
//					+ " bl_no BlNo,sihd.pol,sihd.pod,sihd.total bcAmount,sihd.amttotal tcAmount, sihd.vessel vessel, sihd.voyage voyage,(case when invoice_no in "
//					+ " (select invoice_no from safeen_sin_invoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast from safeen_sin_invoice_hdr sihd "
//					+ " left join payer_master pm on pm.acct_head_code = sihd.agent order by invoice_no desc ";
			
			String query =" select  invoice_no invoiceNo,safeen_invoice safeenInvoiceReferenceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
					+ " sihd.customer_name  customername, sihd.currency as currency ,pm.payer_name as agent, "
					+ " bl_no BlNo,sihd.pol,sihd.pod,sihd.total bcAmount,sihd.amttotal tcAmount, sihd.vessel vessel, sihd.voyage voyage,(case when invoice_no in "
					+ " (select invoice_no from safeen_sin_invoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast from safeen_sin_invoice_hdr sihd "
					+ " left join payer_master pm on pm.acct_head_code = sihd.agent  "
					+ " union "
					+ " select  invoice_no invoiceNo,reference_inv_no safeenInvoiceReferenceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
					+ " sihd.mlo_name  customername, sihd.currency as currency ,pm.payer_name as agent, "
					+ " quotation_no BlNo,sihd.pol,sihd.pod,sihd.bc_amount  bcAmount,sihd.tc_amount  tcAmount, sihd.vessel vessel, sihd.voyage_code  voyage,"
					+ " (case when invoice_no in "
					+ " (select invoice_no from safeen_sin_generalinvoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast "
					+ " from safeen_sin_generalinvoice_hdr sihd "
					+ " left join payer_master pm on pm.acct_head_code = sihd.mlo "
					+ " union "
					+ "	select ssch.invoice_no invoiceNo,ssch.creditnote_no safeenInvoiceReferenceNo,to_char(ssch.creditnote_date,'DD-MM-YYYY') safeenInvoiceDate,'' safeenmlocode,"
					+ "	''  customername,ssch.creditnote_currency as currency,pm.payer_name as agent,bl_no BlNo,ssih.pol,ssih.pod,ssch.bc_amount bcAmount,"
					+ "	ssch.tc_amount  tcAmount, sscd.vessel vessel, sscd.voyage  voyage, "
					+ "	(case when ssch.invoice_no in "
					+ "	(select invoice_no from safeen_sin_creditnote_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast"
					+ "	from  safeen_sin_creditnote_hdr ssch "
					+ " left join safeen_sin_creditnote_dtl sscd on sscd.invoice_no=ssch.invoice_no "
					+ "	left join safeen_sin_invoice_hdr_temp ssih on ssih.safeen_invoice=ssch.creditnote_invoice_no"
					+ "	left join payer_master pm on pm.acct_head_code = ssch.creditnote_account_head order by invoiceNo desc";
			

			lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(SafeenInvoiceGenerationBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}
	
	
	@Override
	public List<GeneralInvoiceBean> invoiceGeneralInvoiceSINlist(int limit, int offset) {
		List<GeneralInvoiceBean> lInvoiceBean = new ArrayList<>();
		try {

			String query = " select  invoice_no invoiceno,reference_inv_no safeenInvoiceReferenceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
					+ " sihd.mlo_name  customername, sihd.currency as currency ,pm.payer_name as agent, "
					+ " quotation_no blno,sihd.pol,sihd.pod,sihd.bc_amount  bcAmount,sihd.tc_amount  tcAmount, sihd.vessel vessel, sihd.voyage_code  voyage,"
					+ " (case when invoice_no in "
					+ " (select invoice_no from safeen_sin_generalinvoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast "
					+ " from safeen_sin_generalinvoice_hdr sihd "
					+ " left join payer_master pm on pm.acct_head_code = sihd.mlo order by invoice_no desc ";

			lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean invoiceSINEditList(String invoiceNO) throws Exception {
		SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
		String prevAccountHead = "";
		String quotNo = "";
		String billNo = "";
		String pol = "";
		String pod = "";
		int quantity = 0;
		float rate = 0;
		double exrate = 0;
		float lumpsum_rate = 0;
		double totalbcamount = 0;
		double totaltcamount = 0;
		List<SafeenInvoiceGenerationInvoiceBean> lInvoiceBean = new ArrayList();
		try {

			String date = jdbcTemplate.queryForObject("select to_char(invoice_dt,'dd-mm-yyyy')  from  safeen_sin_invoice_hdr_temp where safeen_invoice =?", String.class, invoiceNO);

			exrate = jdbcTemplate.queryForObject("select * from vw_get_safeen_SIN_invoice_dtl_exrate(?)", Double.class, date);

			ArrayList surchargeList = surchargeList(invoiceNO);
			ArrayList container_List = containerList();
			ArrayList containerIdList = (ArrayList) container_List.get(0);
			ArrayList containerNameList = (ArrayList) container_List.get(1);

			for (int i = 0; i < surchargeList.size(); i++) {

				float total = 0;
				float tot = 0;
				int mtQty = 0;
				int ldnQty = 0;
				float mtAmt = 0;
				float ldnAmt = 0;

				bean.setSurName(surchargeName(surchargeList.get(i).toString()));

				for (int j = 0; j < containerIdList.size(); j++) {

					quantity = 0;
					rate = 0;

					List<Map<String, Object>> rows = new ArrayList<>();

					rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_INVOICE_DRAFT_RATE_QTY, invoiceNO, Integer.parseInt(containerIdList.get(j).toString()),
							surchargeList.get(i).toString());

					DecimalFormat df = new DecimalFormat("#.##");

					for (Map<String, Object> row : rows) {
						if (row.get("RATE") != null)
							rate = Float.parseFloat(row.get("RATE").toString());
						if (row.get("QTY") != null)
							quantity = Integer.parseInt(row.get("QTY").toString());
						if (row.get("lumpsum_rate") != null)
							lumpsum_rate = Float.parseFloat(row.get("lumpsum_rate").toString());

						BigDecimal bd = new BigDecimal(Float.toString(rate));
						bd = bd.setScale(2, BigDecimal.ROUND_HALF_UP);
						rate = bd.floatValue();

						System.out.println("NEW RATE = " + rate + " - " + quantity);
					}

					bean.setLumpsum_rate(String.valueOf(lumpsum_rate));

					if (containerNameList.get(j).toString().equals("M20")) {
						bean.setM20(quantity);

						bean.setM20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M40")) {
						bean.setM40(quantity);

						bean.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M45")) {
						bean.setM45(quantity);

						bean.setM45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("D20")) {
						bean.setD20(quantity);

						bean.setD20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));

					}
					if (containerNameList.get(j).toString().equals("D40")) {
						bean.setD40(quantity);

						bean.setD40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("D45")) {
						bean.setD45(quantity);

						bean.setD45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("R20")) {
						bean.setR20(quantity);

						bean.setR20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("R40")) {
						bean.setR40(quantity);

						bean.setR40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG20")) {
						bean.setOog20(quantity);

						bean.setOog20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG40")) {
						bean.setOog40(quantity);

						bean.setOog40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI20")) {
						bean.setrI20(quantity);

						bean.setrI20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI40")) {
						bean.setrI40(quantity);

						bean.setrI40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_20")) {
						bean.setFlexi20(quantity);

						bean.setFlexi20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_40")) {
						bean.setFlexi40(quantity);

						bean.setFlexi40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_20")) {
						bean.setIm5120(quantity);

						bean.setIm5120rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_40")) {
						bean.setIm5140(quantity);

						bean.setIm5140rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG_SLOT_LOSS")) {
						bean.setOogSl(quantity);
						bean.setOogSlrate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (lumpsum_rate == 0) {
						total = quantity * rate;
						tot = tot + total;
					} else {
						tot = lumpsum_rate;
					}

					if (containerNameList.get(j).toString().matches("M20|M40|M45")) {
						mtQty = mtQty + quantity;
						mtAmt = mtAmt + total;
					} else if (containerNameList.get(j).toString().matches("D20|D40|D45")) {
						ldnQty = ldnQty + quantity;
						ldnAmt = ldnAmt + total;
					}

				}

				bean.setMtQty(mtQty);
				bean.setMtAmt(fractionTruncating(mtAmt));

				bean.setLdnQty(ldnQty);
				bean.setLdnAmt(fractionTruncating(ldnAmt));

				bean.setTotQty(mtQty + ldnQty);
				bean.setTotalAmt(fractionTruncating(tot));
				bean.setTotalLocalAmt(fractionTruncating(tot * exrate));

				totalbcamount += tot;
				totaltcamount += tot * exrate;
				System.out.print(totalbcamount);
				System.out.print(totaltcamount);

				lInvoiceBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return bean;

	}

	@Override
	public List<SafeenInvoiceGenerationInvoiceBean> editDraftSINInvoiceDetails(String invoiceNO) throws Exception {
		SafeenInvoiceGenerationInvoiceBean draftInvoiceBean = new SafeenInvoiceGenerationInvoiceBean();
		List<SafeenInvoiceGenerationInvoiceBean> list = new ArrayList<>();

		try {
			
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDateTime now = LocalDateTime.now();
			dtf.format(now);
			String str = dtf.format(now);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.getDraftSINHeaderListNew, new Object[] { invoiceNO });
			
			for (Map row : rows) {

				draftInvoiceBean.setInvoiceNo(checkData((String) row.get("invoiceNo")));
				draftInvoiceBean.setInvoicedate(checkData((String) row.get("invoicedate")));
				draftInvoiceBean.setSailingdate(checkData((String) row.get("sailingdate")));
				draftInvoiceBean.setCustomer(checkData((String) row.get("customername")));
				draftInvoiceBean.setPayercode(checkData((String) row.get("payeracctheadcode")));
				//draftInvoiceBean.setCurrency(checkData((String) row.get("currency")));
				//draftInvoiceBean.setExchangerate(checkData((String)row.get("exchangerate")));
				draftInvoiceBean.setTotbcAmount(Double.parseDouble(row.get("total").toString()));
				draftInvoiceBean.setTottcAmount(Double.parseDouble(row.get("amttotal").toString()));
				draftInvoiceBean.setBlno(checkData((String) row.get("blno")));
				draftInvoiceBean.setPol(checkData((String) row.get("pol")));
				draftInvoiceBean.setPod(checkData((String) row.get("pod")));
				draftInvoiceBean.setVesselid(checkData((String) row.get("vesselid")));
				draftInvoiceBean.setVoyage(checkData((String) row.get("voyage")));
				draftInvoiceBean.setCompanycode(checkData((String) row.get("companycode")));
			}
			list.add(draftInvoiceBean);

			editInvoiceSINDraftDetails(invoiceNO, draftInvoiceBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	
	@Override
	public List<GeneralInvoiceBean> editDraftGeneralInvoiceDetails(String invoiceNO) {
		GeneralInvoiceBean draftInvoiceBean = new GeneralInvoiceBean();
		List<GeneralInvoiceBean> list = new ArrayList<>();

		try {
			
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDateTime now = LocalDateTime.now();
			dtf.format(now);
			String str = dtf.format(now);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.getDraftGeneralInvoiceEdit, new Object[] { invoiceNO });
			
			for (Map row : rows) {

				draftInvoiceBean.setInvoiceNo(checkData((String) row.get("invoiceNo")));
				draftInvoiceBean.setInvoicedate(checkData((String) row.get("invoicedate")));
				draftInvoiceBean.setSailingdate(checkData((String) row.get("sailingdate")));
				draftInvoiceBean.setCustomer(checkData((String) row.get("customername")));
				draftInvoiceBean.setPayercode(checkData((String) row.get("payeracctheadcode")));
				draftInvoiceBean.setTues20(Integer.parseInt(row.get("tues20").toString()));
				draftInvoiceBean.setTues40(Integer.parseInt(row.get("tues40").toString()));
				draftInvoiceBean.setPayercode(checkData((String) row.get("payeracctheadcode")));
				draftInvoiceBean.setSubject(checkData((String) row.get("subject")));
				draftInvoiceBean.setBlno(checkData((String) row.get("blno")));
				draftInvoiceBean.setPol(checkData((String) row.get("pol")));
				draftInvoiceBean.setPod(checkData((String) row.get("pod")));
				draftInvoiceBean.setVoyage(checkData((String) row.get("voyage")));
				draftInvoiceBean.setVesselid(checkData((String) row.get("vesselid")));
				draftInvoiceBean.setCompanycode(checkData((String) row.get("companycode")));
				draftInvoiceBean.setSector(checkData((String) row.get("sector")));
				draftInvoiceBean.setTcamount(Double.parseDouble(row.get("tc_amount").toString()));
				draftInvoiceBean.setBcamount(Double.parseDouble(row.get("bc_amount").toString()));
				
				//draftInvoiceBean.setCurrency(checkData((String) row.get("currency")));
				//draftInvoiceBean.setExchangerate(checkData((String)row.get("exchangerate")));
				//draftInvoiceBean.setTotbcAmount(Double.parseDouble(row.get("total").toString()));
				//draftInvoiceBean.setTottcAmount(Double.parseDouble(row.get("amttotal").toString()));
			}
			list.add(draftInvoiceBean);

			editDraftGeneralInvoiceDetailsList(invoiceNO, draftInvoiceBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	private void editDraftGeneralInvoiceDetailsList(String invoiceNO, GeneralInvoiceBean draftInvoiceBean) {

		ArrayList<GeneralInvoiceBean> list = new ArrayList<>();
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.getGenaralInvoiceDraftDetailsList, new Object[] { invoiceNO });
			for (Map row : rows1) {

				GeneralInvoiceBean bean = new GeneralInvoiceBean();
				bean.setInvoiceNo(checkData((String) row.get("invoiceNo")));
				bean.setDtlpol(checkData((String) row.get("particulars")));
				bean.setParticulars(checkData((String) row.get("particulars")));
				bean.setAcctheadname(checkData((String) row.get("acctheadname")));
				bean.setDescription(checkData((String) row.get("description")));
				//bean.setExchangerate(draftInvoiceBean.getExchangerate());
				bean.setSector(checkData((String) row.get("sector")));
				bean.setVoyage(checkData((String) row.get("voyage")));
				bean.setVesselid(checkData((String) row.get("vessel")));
				bean.setSlNo(checkData((String) row.get("sl_no")));
				bean.setBcamount(Double.parseDouble(row.get("bcamount").toString()));
				bean.setTcamount(Double.parseDouble(row.get("tcamount").toString()));
				list.add(bean);
			}
			draftInvoiceBean.setGeneralInvoiceDetailList(list);
		} catch (Exception e) {
			e.printStackTrace();
		}

	
		
	}

	private void editInvoiceSINDraftDetails(String invoiceNO, SafeenInvoiceGenerationInvoiceBean draftInvoiceBean) {
		ArrayList<SafeenInvoiceGenerationInvoiceBean> list = new ArrayList<>();
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.getDraftSINDetailList, new Object[] { invoiceNO });
			for (Map row : rows1) {

				SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
				bean.setInvoiceNo(checkData((String) row.get("invoiceNo")));
				bean.setQty(Double.parseDouble(row.get("qty").toString()));
				bean.setRate(Double.parseDouble(row.get("rate").toString()));
				bean.setDtlpol(checkData((String) row.get("pol")));
				bean.setDtlpod(checkData((String) row.get("pod")));
				bean.setChargesname(checkData((String) row.get("sur_name")));
				bean.setConatainername(checkData((String) row.get("conatainername")));
				bean.setExchangerate(draftInvoiceBean.getExchangerate());
//				bean.setExchangerate(row.get("vat_exg_rate").toString());
				bean.setSubject(row.get("subject").toString());
				bean.setBcAmount(Double.parseDouble(row.get("amount_bc").toString()));
				bean.setTcAmount(Double.parseDouble(row.get("amount_tc").toString()));
				list.add(bean);
			}
			draftInvoiceBean.setInvoiceDraftDetailList(list);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public SafeenInvoiceGenerationResultBean safeenSINInvoiceGenerate(SafeenInvoiceGenerationInvoiceBean bean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SafeenInvoiceGenerationResultBean returnbean = new SafeenInvoiceGenerationResultBean();
		try {

//			int accountCount = jdbcTemplate.queryForObject(
//					"select count(*)  from  mlo_master_dtl where mlo_code =get_customer_account_code(?) and port_code =? and pod=? and payer_id=get_payer_account_code(?) ",
//					new Object[] { bean.getCustomer(), bean.getPol(), bean.getPod(), bean.getPayercode() }, Integer.class);
//			if (accountCount > 0) {
				String userId = userDetails.getUserId();

				String[] str = bean.getCompanycode().split("-");

				String invoiceno = generateSINInvoiceNo(str[0], bean.getInvoicedate());

				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertInvoiceSINHDR,
						new Object[] { invoiceno, bean.getInvoicedate(), bean.getPayercode(),bean.getExchangerate(), bean.getTotbcAmount(), bean.getTottcAmount(), userId, bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertInvoiceSINDTL,
						new Object[] { invoiceno, bean.getInvoicedate(), bean.getTottcAmount(), bean.getTotbcAmount(), bean.getInvoiceNo() });

				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertInvoiceSINSlotMsg, new Object[] { invoiceno, bean.getInvoicedate(), bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.insertInvSINCon, new Object[] { invoiceno, bean.getTotbcAmount(), bean.getTottcAmount(), bean.getInvoiceNo() });

				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvoiceSINHDR, new Object[] { invoiceno, bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvoiceSINDTL, new Object[] { invoiceno, bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvoiceSINSlotMsg, new Object[] { invoiceno, bean.getInvoiceNo() });
				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvSINCon, new Object[] { invoiceno, bean.getInvoiceNo() });
				String payer = jdbcTemplate.queryForObject("select payer_code from  payer_master where acct_head_code=?", String.class, bean.getPayercode());
				String sector = jdbcTemplate.queryForObject("select sector from  safeen_sin_invoice_hdr_temp where safeen_invoice=?", String.class, bean.getInvoiceNo());
				
				
				bean.setPayercode(payer);
				callGLHeader(bean, invoiceno, str[0],sector);
				returnbean.setSuccess(true);
//			} else {
//				returnbean.setMessage("payer is empty.payer not linked with customer");
//				returnbean.setSuccess(false);
//			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return returnbean;
	}
	
	
	@Override
	public SafeenInvoiceGenerationResultBean generalInvoiceSINApprove(GeneralInvoiceBean bean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SafeenInvoiceGenerationResultBean returnbean = new SafeenInvoiceGenerationResultBean();
		try {

			String[] str = bean.getCompanycode().split("-");
			
			String company=str[0];
			
			String sector="";

			String invoiceno = generateSINGeneralInvoiceNo(str[0], bean.getInvoicedate());

			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.INSERT_GENERAL_INVOICE_HDR, new Object[] { invoiceno, bean.getInvoicedate(), bean.getCurrency(),
					bean.getExchangerate(), bean.getTotbcAmount(), bean.getTottcAmount(), bean.getPayercode(), userDetails.getUserId(), bean.getInvoiceNo() });
			
			
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.INSERT_GENERAL_INVOICE_DTL_TEMP, new Object[] { invoiceno, bean.getTottcAmount(),bean.getTotbcAmount(),bean.getInvoiceNo()});

			int slno = 1;
			for (GeneralInvoiceBean dtlbean : bean.getInvoiceDraftDetailList()) {

				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.INSERT_GENERAL_INVOICE_DTL,
						new Object[] { invoiceno, bean.getInvoiceNo(), slno, "20020032", dtlbean.getDescription(), dtlbean.getTcamount(), dtlbean.getBcamount(),
								dtlbean.getVesselid(), dtlbean.getVoyage(), dtlbean.getSector(), dtlbean.getVattype(), dtlbean.getVatperc(), dtlbean.getVatexrate(),
								dtlbean.getVattc(), dtlbean.getVatbc(), dtlbean.getVataed() });
				slno++;

			}

			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.update_gerenal_invoice_hdr_temp, new Object[] { invoiceno, bean.getInvoiceNo() });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.update_gerenal_invoice_dtl_temp, new Object[] { invoiceno, bean.getInvoiceNo() });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.update_gerenal_invoice_container, new Object[] { invoiceno, bean.getInvoiceNo() });

			GeneralInvoicecallGLHeader(bean, invoiceno, str[0],sector);
			returnbean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return returnbean;
	}
	
	@Override
	public SafeenInvoiceGenerationResultBean generateCN(CreditNoteSyncBean cnBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		SafeenInvoiceGenerationResultBean returnbean = new SafeenInvoiceGenerationResultBean();
		try {

			String[] str = cnBean.getCompanycode().split("-");
			
			String company=str[0];
			
			String sector="";

			String creditNo = generateSINCNno(company, cnBean.getCreditnotedate());
			
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.INSERT_CN_INVOICE_HDR, new Object[] {creditNo,cnBean.getCreditnoteno(),cnBean.getCreditnoteinvoiceno(),cnBean.getPayercode(),cnBean.getCreditnotecurrency(),
					cnBean.getCreditnoteexchangerate(),cnBean.getCreditnotedate(),cnBean.getInvoicedt(),cnBean.getBcamount(),cnBean.getTcamount(),company,userDetails.getUserId(),cnBean.getCreditnoteno()});
			
			
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.INSERT_CN__DTL_TEMP, new Object[] {creditNo,cnBean.getCreditnotecurrency(),cnBean.getCreditnoteexchangerate(),cnBean.getTcamount(),cnBean.getBcamount(),cnBean.getCreditnoteno() });

			int slno = 1;
			for (CreditNoteSyncBean dtlbean : cnBean.getCreditNoteInvoiceViewdetails()) {

				jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.INSERT_CN_INVOICE_DTL,
						new Object[] {creditNo,cnBean.getCreditnoteno(),slno,dtlbean.getDtlcreditnoteaccounthead(),dtlbean.getDtlcreditnotenarration(),dtlbean.getDtlcreditnotecurrency(),dtlbean.getDtlcreditnoteexchnagerate(),dtlbean.getDtlcreditnoteamount(),
								dtlbean.getDtlcreditnoteamountusd(),dtlbean.getVessel(),dtlbean.getVoyage(),dtlbean.getSector(),dtlbean.getVatcode(),dtlbean.getVatusd(),dtlbean.getVataed(),dtlbean.getVatperc()});
				slno++;

			}

			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.update_cn_invoice_hdr_temp, new Object[] { creditNo, cnBean.getCreditnoteno()});
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.update_cn_invoice_dtl_temp, new Object[] { creditNo, cnBean.getCreditnoteno()});


			cngeneraeInvoicecallGLHeader(cnBean, creditNo, company,sector);
			returnbean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return returnbean;
	}

	private void cngeneraeInvoicecallGLHeader(CreditNoteSyncBean bean, String creditNo, String company, String sector) {
		try {
			double totLocal = 0;
			double totUSD = 0;
			
			double exrate = bean.getCreditnoteexchangerate(); // Directly using the double value

			double bcamount = bean.getBcamount();
		     totLocal = exrate * bcamount;
			 totUSD = bcamount;
             
//			totLocal = Double.parseDouble(bean.getCreditnoteexchangerate()) * bean.getBcamount();
//			totUSD = bean.getBcamount();

			//double exrate = Double.parseDouble(exchangerate);


			String setcurrency = bean.getCreditnotecurrency();

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(trim(creditNo));
			objGeneralLedgerProcedureBean.setCurrencyCode(trim(bean.getCreditnotecurrency()));
			objGeneralLedgerProcedureBean.setExchangeRate(exrate);
			objGeneralLedgerProcedureBean.setBcAmount(totUSD);
			objGeneralLedgerProcedureBean.setTcAmount(totLocal);
			objGeneralLedgerProcedureBean.setNarration("Safeen Invoice Credit Note- "+ bean.getCreditnoteno());
//			objGeneralLedgerProcedureBean.setLedgerDate(CommonUtil.getCurrentDate());
			objGeneralLedgerProcedureBean.setLedgerDate(bean.getCreditnotedate());
			objGeneralLedgerProcedureBean.setCompanyCode(company);
			objGeneralLedgerProcedureBean.setRefNo("");
			objGeneralLedgerProcedureBean.setSubAccountCode(getpayer(bean.getPayercode()));

			jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(),
					objGeneralLedgerProcedureBean.getSubGroupCode(), objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(), 0,objGeneralLedgerProcedureBean.getTcAmount(), 0,objGeneralLedgerProcedureBean.getBcAmount(),  "INSERT",
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0, objGeneralLedgerProcedureBean.getCompanyCode(),
					objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(), null, null, objGeneralLedgerProcedureBean.getRefNo(),sector,bean.getVoyage(),bean.getVessel() });

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private String getpayer(String payercode) {

		String accountheadcode = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.get_acct_code, new Object[] { payercode }, String.class);

		return accountheadcode;
	}

	private void GeneralInvoicecallGLHeader(GeneralInvoiceBean bean, String invoiceno, String company, String sector) {
		try {
			double totLocal = 0;
			double totUSD = 0;
             
			totLocal = Double.parseDouble(bean.getExchangerate()) * bean.getTotbcAmount();
			totUSD = bean.getTotbcAmount();

			double exrate = Double.parseDouble(bean.getExchangerate());

			String setcurrency = bean.getCurrency();

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_DEBTORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_DEBTORS_SG);
			objGeneralLedgerProcedureBean.setTransactionNo(trim(invoiceno));
			objGeneralLedgerProcedureBean.setCurrencyCode(trim(bean.getCurrency()));
			objGeneralLedgerProcedureBean.setExchangeRate(exrate);
			objGeneralLedgerProcedureBean.setBcAmount(totUSD);
			objGeneralLedgerProcedureBean.setTcAmount(totLocal);
			objGeneralLedgerProcedureBean.setNarration("Safeen Invoice - "+ bean.getInvoiceNo());
//			objGeneralLedgerProcedureBean.setLedgerDate(CommonUtil.getCurrentDate());
			objGeneralLedgerProcedureBean.setLedgerDate(bean.getInvoicedate());
			objGeneralLedgerProcedureBean.setCompanyCode(company);
			objGeneralLedgerProcedureBean.setRefNo("");
			objGeneralLedgerProcedureBean.setSubAccountCode(getpayer(bean.getPayercode()));

			jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[] { objGeneralLedgerProcedureBean.getAccountHeadCode(),
					objGeneralLedgerProcedureBean.getSubGroupCode(), objGeneralLedgerProcedureBean.getTransactionNo(), objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(), objGeneralLedgerProcedureBean.getTcAmount(), 0, objGeneralLedgerProcedureBean.getBcAmount(), 0, "INSERT",
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(), CommonUtil.DISPLAY_DATE_FORMAT1), 0, objGeneralLedgerProcedureBean.getCompanyCode(),
					objGeneralLedgerProcedureBean.getSubAccountCode(), objGeneralLedgerProcedureBean.getNarration(), null, null, objGeneralLedgerProcedureBean.getRefNo(),sector,bean.getVoyage(),bean.getVesselid() });

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	@Override
	public SafeenInvoiceGenerationInvoiceBean invoiceSINView(String invoiceno) throws Exception {
		SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
		try {

			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.getSafeenSINInvoiceView, new Object[] { invoiceno },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	
	@Override
	public GeneralInvoiceBean safeenGeneralInvoiceSINView(String invoiceno) {
		GeneralInvoiceBean bean = new GeneralInvoiceBean();
		try {

			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.getSafeenGeneralInvoiceView, new Object[] { invoiceno },
					new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));
		
			editGeneralInvoiceDetailsList(invoiceno,bean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	private void editGeneralInvoiceDetailsList(String invoiceno, GeneralInvoiceBean bean) {

		ArrayList<GeneralInvoiceBean> list = new ArrayList<>();
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.getGeneralInvoiceDetailsList, new Object[] { invoiceno });
			for (Map row : rows1) {

				GeneralInvoiceBean bean1 = new GeneralInvoiceBean();
				bean1.setInvoiceNo(checkData((String) row.get("invoiceNo")));
				bean1.setDtlpol(checkData((String) row.get("particulars")));
				bean1.setParticulars(checkData((String) row.get("particulars")));
				bean1.setAcctheadname(checkData((String) row.get("acctheadname")));
				bean1.setDescription(checkData((String) row.get("description")));
				bean1.setSector(checkData((String) row.get("sector")));
				bean1.setVoyage(checkData((String) row.get("voyage")));
				bean1.setVesselid(checkData((String) row.get("vessel")));
				bean1.setSlNo(checkData((String) row.get("sl_no")));
				bean1.setBcamount(Double.parseDouble(row.get("bcamount").toString()));
				bean1.setTcamount(Double.parseDouble(row.get("tcamount").toString()));
				list.add(bean1);
			}
			bean.setGeneralInvoiceDetailList(list);
		} catch (Exception e) {
			e.printStackTrace();
		}

	
		
	}

	@Override
	public List<SafeenInvoiceGenerationInvoiceBean> printSINInvoiceListNew(String invoiceNo) throws Exception {

		String prevAccountHead = "";
		String quotNo = "";
		String billNo = "";
		String pol = "";
		String pod = "";
		int quantity = 0;
		float rate = 0;
		double exrate = 0;
		float lumpsum_rate = 0;
		List<SafeenInvoiceGenerationInvoiceBean> lInvoiceBean = new ArrayList();
		try {

			List<Map<String, Object>> rowsObj = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_SIN_INVOICE_VIEW_DTL, new Object[] { invoiceNo });
			for (Map row1 : rowsObj) {

				exrate = Double.parseDouble(row1.get("exchange_rate").toString());
			}
			ArrayList surchargeList = surchargeListSIN(invoiceNo);
			ArrayList container_List = containerList();
			ArrayList containerIdList = (ArrayList) container_List.get(0);
			ArrayList containerNameList = (ArrayList) container_List.get(1);

			for (int i = 0; i < surchargeList.size(); i++) {

				float total = 0;
				float tot = 0;
				int mtQty = 0;
				int ldnQty = 0;
				float mtAmt = 0;
				float ldnAmt = 0;

				SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
				bean.setSurName(surchargeName(surchargeList.get(i).toString()));

				for (int j = 0; j < containerIdList.size(); j++) {

					quantity = 0;
					rate = 0;

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_SIN_INVOICE_RATE_QTY, invoiceNo,
							Integer.parseInt(containerIdList.get(j).toString()), surchargeList.get(i).toString());
					DecimalFormat df = new DecimalFormat("#.##");

					for (Map<String, Object> row : rows) {
						if (row.get("RATE") != null)
							rate = Float.parseFloat(row.get("RATE").toString());
						if (row.get("QTY") != null)
							quantity = Integer.parseInt(row.get("QTY").toString());
						if (row.get("lumpsum_rate") != null)
							lumpsum_rate = Float.parseFloat(row.get("lumpsum_rate").toString());

						BigDecimal bd = new BigDecimal(Float.toString(rate));
						bd = bd.setScale(2, BigDecimal.ROUND_HALF_UP);
						rate = bd.floatValue();

						System.out.println("NEW RATE = " + rate + " - " + quantity);
					}

					bean.setLumpsum_rate(String.valueOf(lumpsum_rate));

					if (containerNameList.get(j).toString().equals("M20")) {
						bean.setM20(quantity);

						bean.setM20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M40")) {
						bean.setM40(quantity);

						bean.setM40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("M45")) {
						bean.setM45(quantity);

						bean.setM45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("D20")) {
						bean.setD20(quantity);

						bean.setD20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));

					}
					if (containerNameList.get(j).toString().equals("D40")) {
						bean.setD40(quantity);

						bean.setD40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("D45")) {
						bean.setD45(quantity);

						bean.setD45rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("R20")) {
						bean.setR20(quantity);

						bean.setR20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (containerNameList.get(j).toString().equals("R40")) {
						bean.setR40(quantity);

						bean.setR40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG20")) {
						bean.setOog20(quantity);

						bean.setOog20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG40")) {
						bean.setOog40(quantity);

						bean.setOog40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI20")) {
						bean.setrI20(quantity);

						bean.setrI20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("RI40")) {
						bean.setrI40(quantity);

						bean.setrI40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_20")) {
						bean.setFlexi20(quantity);

						bean.setFlexi20rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("FLEXI_40")) {
						bean.setFlexi40(quantity);

						bean.setFlexi40rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_20")) {
						bean.setIm5120(quantity);

						bean.setIm5120rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("IMCO_40")) {
						bean.setIm5140(quantity);

						bean.setIm5140rate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}

					if (containerNameList.get(j).toString().equals("OOG_SLOT_LOSS")) {
						bean.setOogSl(quantity);
						bean.setOogSlrate(BigDecimal.valueOf(rate).setScale(2, BigDecimal.ROUND_HALF_UP));
					}
					if (lumpsum_rate == 0) {
						total = quantity * rate;
						tot = tot + total;
					} else {
						tot = lumpsum_rate;
					}

					if (containerNameList.get(j).toString().matches("M20|M40|M45")) {
						mtQty = mtQty + quantity;
						mtAmt = mtAmt + total;
					} else if (containerNameList.get(j).toString().matches("D20|D40|D45")) {
						ldnQty = ldnQty + quantity;
						ldnAmt = ldnAmt + total;
					}

				}

				bean.setMtQty(mtQty);
				bean.setMtAmt(fractionTruncating(mtAmt));

				bean.setLdnQty(ldnQty);
				bean.setLdnAmt(fractionTruncating(ldnAmt));

				bean.setTotQty(mtQty + ldnQty);
				bean.setTotalAmt(fractionTruncating(tot));
				bean.setTotalLocalAmt(fractionTruncating(tot * exrate));

				lInvoiceBean.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lInvoiceBean;

	}

	private ArrayList surchargeListSIN(String invoiceNo) {
		ArrayList surchargeList = new ArrayList();
		try {
			List<Map<String, Object>> rows = new ArrayList<>();

			if (invoiceNo.substring(0).contains("SFIN")) {
				rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_INVOICE_DRAFT_SURCHARGE, invoiceNo);

			} else {
				rows = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_SIN_INVOICE_SURCHARGE, invoiceNo);

			}

			for (Map<String, Object> row : rows) {

				surchargeList.add(row.get("SUR_ID").toString());
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return surchargeList;
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean getSafeenSINInvoiceForView(String invoice) throws Exception {

		String leg = "";
		SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
		SafeenInvoiceGenerationInvoiceBean legBean = new SafeenInvoiceGenerationInvoiceBean();

		List<SafeenInvoiceGenerationInvoiceBean> safeeninvQtyList = new ArrayList<>();
		List<BillOfLaddingBean> safeenBlList = new ArrayList<>();
		List<SafeenInvoiceGenerationInvoiceBean> slotMsgList = new ArrayList<>();

		double totalbc = 0, totaltc = 0;
		try {
			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.GET_SIN_SAFEEN_Invoice_VIEW_DATA, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

			List<SafeenInvoiceGenerationInvoiceBean> blList = new ArrayList<>();

			safeeninvQtyList = getSafeenSINInvQtyDtlForView(invoice, bean);

			slotMsgList = getPHCInvoiceSINSlotMessageDtl(invoice, bean.getSfpol());
			bean.setSlotMsgList(slotMsgList);
			
			safeenBlList = getSINSafeenBl(bean.getSafeeninvoice(), bean.getSfblno());
			bean.setPrintBLListDyn(safeenBlList);
			
			for (SafeenInvoiceGenerationInvoiceBean noteBean : safeeninvQtyList) {
				totaltc = totaltc + noteBean.getTcamount();
				totalbc = totalbc + noteBean.getBcamount();
			}
			bean.setSafeeninvQtyList(safeeninvQtyList);

			double totalTcRoundOff = Math.round((totaltc * 100) / 100);
			double totalBcRoundOff = Math.round((totalbc * 100) / 100);
			
			BigDecimal totaltcDecimal = new BigDecimal(totaltc);
			totaltcDecimal = totaltcDecimal.setScale(2, BigDecimal.ROUND_HALF_UP);
			double roundedTotaltc = totaltcDecimal.doubleValue();
			
			
			bean.setTcamountWords(currencyInWords(totaltc, "Amount(SGD)"));
			bean.setBcamountWords(currencyInWords(totalbc, "Amount(USD)"));
			bean.setTotalbc(totalbc);
			bean.setTotaltc(roundedTotaltc);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<CreditNoteSyncBean> getcreditNoteSINList(int limit, int offset) throws Exception {
		List<CreditNoteSyncBean> lInvoiceBean = new ArrayList<>();
		try { 

      String query=" select creditnote_no creditnoteno,to_char(sch.creditnote_date,'dd-mm-yyyy') creditnotedate,sch.creditnote_account_head ||'-'||sch.payer_short_name creditnoteaccounthead,"
      		+ " sch.creditnote_currency creditnotecurrency,sch.creditnote_exchange_rate creditnoteexchangerate,sch.creditnote_invoice_no creditnoteinvoiceno,"
      		+ " sch.creditnote_narration creditnotenarration,substring(sch.company_code, position('-' in sch.company_code) + 1) companycode,sch.bc_amount bcamount,"
      		+ " sch.tc_amount tcamount,sch.without_inv_no withoutinvno,sch.sflocation sflocation from  safeen_sin_creditnote_temp_hdr sch "
      		+ " where sch.invoice_no IS NULL OR sch.invoice_no = '' "
      		+ " order by sch.creditnote_date desc ";
			
			lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(CreditNoteSyncBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}

	@Override
	public String checkPayerSINForIndiaBankDetails(String invoice) throws Exception {
		String paymentCountry = "";
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SafeenInvoiceGenerationQueryUtil.GET_SIN_PAYER_PAYMENT_CENTER, new Object[] { invoice });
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

	@Override
	public CreditNoteSyncBean safeenSINCNHDRInvoiceView(String cnNo) throws Exception {
		CreditNoteSyncBean bean = new CreditNoteSyncBean();
		try {

			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.getSafeenInvoiceSINHDRView, new Object[] { cnNo },
					new BeanPropertyRowMapper<>(CreditNoteSyncBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	@Override
	public CreditNoteSyncBean safeenSINCNHDRInvoiceEdit(String cnNo) throws Exception {
		CreditNoteSyncBean bean = new CreditNoteSyncBean();
		try {

			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.getSafeenInvoiceSINHDRView, new Object[] { cnNo },
					new BeanPropertyRowMapper<>(CreditNoteSyncBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<CreditNoteSyncBean> safeenSINCNInvoiceView(String cnNo) throws Exception {
		List<CreditNoteSyncBean> lInvoiceBean = new ArrayList();
		try {

			String query=" select scd.creditnote_no dtlsafeencreditnoteno,scd.creditnote_account_head as dtlcreditnoteaccounthead,scd.creditnote_currency dtlcreditnotecurrency,"
					+ " scd.creditnote_exchnage_rate dtlcreditnoteexchnagerate,scd.creditnote_amount dtlcreditnoteamount,scd.creditnote_narration dtlcreditnotenarration,"
					+ " scd.creditnote_amountusd dtlcreditnoteamountusd,scd.vessel,scd.voyage,scd.sector,"
					+ " scd.creditnote_slno dtlcreditnoteslno,scd.sub_account_code dtlsubaccountcode,vat_code vatcode,vat_usd vatusd,vat_aed vataed,vat_perc vatperc"
					+ " from  safeen_sin_creditnote_temp_dtl scd"
					+ " where creditnote_no =? order by scd.creditnote_slno asc";
					
	        lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(CreditNoteSyncBean.class), cnNo);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}
	
	@Override
	public List<CreditNoteSyncBean> safeenSINCNInvoiceEdit(String cnNo) throws Exception {
		List<CreditNoteSyncBean> lInvoiceBean = new ArrayList();
		try {

			String query=" select scd.creditnote_no dtlsafeencreditnoteno,scd.creditnote_account_head as dtlcreditnoteaccounthead,scd.creditnote_currency dtlcreditnotecurrency,"
					+ " scd.creditnote_exchnage_rate dtlcreditnoteexchnagerate,scd.creditnote_amount dtlcreditnoteamount,scd.creditnote_narration dtlcreditnotenarration,"
					+ " scd.creditnote_amountusd dtlcreditnoteamountusd,scd.vessel,scd.voyage,scd.sector,"
					+ " scd.creditnote_slno dtlcreditnoteslno,scd.sub_account_code dtlsubaccountcode,vat_code vatcode,vat_usd  vatusd,vat_aed vataed,vat_perc vatperc "
					+ " from  safeen_sin_creditnote_temp_dtl scd"
					+ " where creditnote_no =? and creditnote_amount !=0 order by scd.creditnote_slno asc";
					
	        lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(CreditNoteSyncBean.class), cnNo);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}

	@Override
	public List<CommonUtilityBean> getPayerList() throws Exception {
		List<CommonUtilityBean> lpayerList = new ArrayList<>();
		try {

			lpayerList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_PAYER_LIST,
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lpayerList;
	}

	@Override
	public boolean deleteSINInvoice(String invoiceNo) {
		boolean flag = false;
		try {
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteSINGL, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteinvConSINDtl, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteSlotMsgSIN, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteInvDtlSIN, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.deleteInvHdrSIN, new Object[] { invoiceNo });

			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateConDtlSIN, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateSlotMsgSIN, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvDtlSIN, new Object[] { invoiceNo });
			jdbcTemplate.update(SafeenInvoiceGenerationQueryUtil.updateInvHdrSIN, new Object[] { invoiceNo });
			flag = true;

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return flag;
	}

	@Override
	public List<CommonUtilityBean> getVatTypeList() {
		List<CommonUtilityBean>	vendorList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_VAT_TYPE,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return vendorList;
	}

	@Override
	public List<CommonUtilityBean> getVatAccountListInv() {
		List<CommonUtilityBean>	vendorList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.VAT_ACCOUNT_LIST_INV,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return vendorList;
	}

	@Override
	public List<CommonUtilityBean> getVatPercList() {
		List<CommonUtilityBean>	vendorList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_VAT_PERC,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return vendorList;
	}

	@Override
	public List<CommonUtilityBean> getSafeenVessel() {
		List<CommonUtilityBean>	vendorList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_SAFEEN_VESSEL,
				new BeanPropertyRowMapper<>(CommonUtilityBean.class));
	return vendorList;
	}

	@Override
	public List getVoyageList(String vesselCode) {

		List<CommonUtilityBean> voyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			String Query = "";
			Query = SafeenInvoiceGenerationQueryUtil.GET_SAFEEN_VOYAGE_LIST;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { vesselCode});

			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				voyageList.add(objbean);
			}

		} catch (Exception e) {
			// LOGGER.error("Error in getVoyageList", e);
			e.printStackTrace();
			
		}
		return voyageList;
	}

	@Override
	public List getPortList(String voyage) {

		List<CommonUtilityBean> voyageList = new ArrayList<>();
		CommonUtilityBean objbean = null;
		try {

			String Query = "";
			Query = SafeenInvoiceGenerationQueryUtil.GET_SAFEEN_PORT_LIST;

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query, new Object[] { voyage});

			for (Map<String, Object> row : rows) {
				objbean = new CommonUtilityBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				voyageList.add(objbean);
			}

		} catch (Exception e) {
			// LOGGER.error("Error in getVoyageList", e);
			e.printStackTrace();
			
		}
		return voyageList;
	}



	@Override
	public List<SafeenInvoiceGenerationBean> searchportDtl(SafeenInvoiceGenerationBean bean) {
		List<SafeenInvoiceGenerationBean> searchList = new ArrayList<>();
		String whereCond = "";
		String whereCond1 = "";

		try {

			if (bean.getVessel() != null && !bean.getVessel().isEmpty()) {
				whereCond = whereCond + " and sihd.vessel='" + bean.getVessel().trim() + "'";
			}

			if (bean.getVessel() != null && !bean.getVessel().isEmpty()) {
				whereCond1 = whereCond1 + " and sihd.vessel='" + bean.getVessel().trim() + "'";
			}

			if (bean.getVoyage() != null && !bean.getVoyage().isEmpty()) {
				whereCond = whereCond + " and sihd.voyage='" + bean.getVoyage().trim() + "'";
			}

			if (bean.getVoyage() != null && !bean.getVoyage().isEmpty()) {
				whereCond1 = whereCond1 + " and sihd.voyage_code='" + bean.getVoyage().trim() + "'";
			}

			if (bean.getPol() != null && !bean.getPol().isEmpty()) {
				whereCond = whereCond + " and sihd.pol ='" + bean.getPol().trim() + "'";
			}
			if (bean.getPol() != null && !bean.getPol().isEmpty()) {
				whereCond1 = whereCond1 + " and sihd.pol ='" + bean.getPol().trim() + "'";
			}
			if (bean.getPod() != null && !bean.getPod().isEmpty()) {
				whereCond = whereCond + " and sihd.pod='" + bean.getPod().trim() + "'";
			}
			if (bean.getPod() != null && !bean.getPod().isEmpty()) {
				whereCond1 = whereCond1 + " and sihd.pod='" + bean.getPod().trim() + "'";
			}
			if (bean.getInvoiceNo() != null && !bean.getInvoiceNo().isEmpty()) {
				whereCond = whereCond + " and invoice_no='" + bean.getInvoiceNo() + "'";
			}
			if (bean.getInvoiceNo() != null && !bean.getInvoiceNo().isEmpty()) {
				whereCond1 = whereCond1 + " and invoice_no='" + bean.getInvoiceNo() + "'";
			}

			// String dynamicquery =
			// SafeenInvoiceGenerationQueryUtil.SEARCHLISTNEW + whereCond;

			String dynamicquery = "  select  invoice_no invoiceNo,safeen_invoice safeenInvoiceReferenceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,sihd.mlo_code safeenmlocode, "
					+ " sihd.customer_name  customername, sihd.currency as currency ,pm.payer_name as agent,"
					+ " bl_no BlNo,sihd.pol,sihd.pod,sihd.total bcAmount,sihd.amttotal tcAmount, sihd.vessel vessel, sihd.voyage voyage,(case when invoice_no in "
					+ " (select invoice_no from safeen_sin_invoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast from safeen_sin_invoice_hdr sihd "
					+ " left join payer_master pm on pm.acct_head_code = sihd.agent where 1=1 ";

			String query1 = dynamicquery + whereCond;

			String dynamicquery2 = " union  select  invoice_no invoiceNo,reference_inv_no safeenInvoiceReferenceNo,to_char(invoice_dt,'DD-MM-YYYY') safeenInvoiceDate,"
					+ " sihd.mlo_code safeenmlocode,sihd.mlo_name  customername, sihd.currency as currency ,pm.payer_name as agent,quotation_no BlNo,sihd.pol,sihd.pod,"
					+ " sihd.bc_amount  bcAmount,sihd.tc_amount  tcAmount, sihd.vessel vessel, sihd.voyage_code  voyage,(case when invoice_no in (select invoice_no "
					+ " from safeen_sin_generalinvoice_hdr order by invoice_no desc limit 1 ) then 'Y' Else 'N' End) as isLast from safeen_sin_generalinvoice_hdr sihd "
					+ "	left join payer_master pm on pm.acct_head_code = sihd.mlo where 1=1 ";

			String query2 = dynamicquery2 + whereCond1;

			String query = " order by invoiceNo desc ";

			String excuteQyery = query1 + query2 + query;

			System.out.println(excuteQyery);
			searchList = jdbcTemplate.query(excuteQyery, new BeanPropertyRowMapper<>(SafeenInvoiceGenerationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return searchList;
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean getSafeenGeneralInvoicePrintView(String invoice) {

		String leg = "";
		SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
		List<SafeenInvoiceGenerationInvoiceBean> safeeninvQtyList = new ArrayList<>();
		List<GeneralInvoiceBean> containerList = new ArrayList<>();

		double totalbc = 0, totaltc = 0;
		try {
			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.GET_SAFEEN_GENERAL_INVOICE_PRINT_VIEW, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

			List<SafeenInvoiceGenerationInvoiceBean> blList = new ArrayList<>();

			safeeninvQtyList = getSafeenGeneralInvoiceDescriptionView(invoice, bean);
			
			containerList = getcontainerListView(invoice, bean);

			
			
			for (SafeenInvoiceGenerationInvoiceBean noteBean : safeeninvQtyList) {
				totaltc = totaltc + noteBean.getTcamount();
				totalbc = totalbc + noteBean.getBcamount();
			}
			bean.setSafeeninvQtyList(safeeninvQtyList);
			bean.setContainerList(containerList);

			double totalTcRoundOff = Math.round((totaltc * 100) / 100);
			double totalBcRoundOff = Math.round((totalbc * 100) / 100);
			
			BigDecimal totaltcDecimal = new BigDecimal(totaltc);
			totaltcDecimal = totaltcDecimal.setScale(2, BigDecimal.ROUND_HALF_UP);
			double roundedTotaltc = totaltcDecimal.doubleValue();
			
			
			bean.setTcamountWords(currencyInWords(totaltc, "Amount(SGD)"));
			bean.setBcamountWords(currencyInWords(totalbc, "Amount(USD)"));
			bean.setTotalbc(totalbc);
			bean.setTotaltc(roundedTotaltc);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	private List<GeneralInvoiceBean> getcontainerListView(String invoice, SafeenInvoiceGenerationInvoiceBean bean) {
		List<GeneralInvoiceBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.GET_SAFEEN_INVOICE_CONTAINER_LIST, new Object[] { invoice },
					new BeanPropertyRowMapper<>(GeneralInvoiceBean.class));

		} catch (DataAccessException e) {
             e.printStackTrace();
		}

		return dtlList;
	}

	@Override
	public CreditNoteSyncBean safeenCNView(String cnNo) {
		CreditNoteSyncBean bean = new CreditNoteSyncBean();
		try {

			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.safeenCNView, new Object[] { cnNo },
					new BeanPropertyRowMapper<>(CreditNoteSyncBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public List<CreditNoteSyncBean> safeenCNdetailView(String cnNo) {
		List<CreditNoteSyncBean> lInvoiceBean = new ArrayList();
		try {

			String query=" select scd.creditnote_no dtlsafeencreditnoteno,scd.creditnote_account_head as dtlcreditnoteaccounthead,scd.creditnote_currency dtlcreditnotecurrency,"
					+ " scd.creditnote_exchnage_rate dtlcreditnoteexchnagerate,scd.creditnote_amount dtlcreditnoteamount,scd.creditnote_narration dtlcreditnotenarration,"
					+ " scd.creditnote_amountusd dtlcreditnoteamountusd,scd.vessel,scd.voyage,scd.sector,"
					+ " scd.creditnote_slno dtlcreditnoteslno,scd.sub_account_code dtlsubaccountcode,vat_code vatcode,vat_usd vatusd,vat_aed vataed,vat_perc vatperc"
					+ " from  safeen_sin_credit_note_dtl scd"
					+ " where invoice_no =? order by scd.creditnote_slno asc";
					
	        lInvoiceBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(CreditNoteSyncBean.class), cnNo);
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lInvoiceBean;
	}

	@Override
	public SafeenInvoiceGenerationInvoiceBean printCNPrintView(String invoice) {

		String leg = "";
		SafeenInvoiceGenerationInvoiceBean bean = new SafeenInvoiceGenerationInvoiceBean();
		List<SafeenInvoiceGenerationInvoiceBean> safeeninvQtyList = new ArrayList<>();
		List<GeneralInvoiceBean> containerList = new ArrayList<>();

		double totalbc = 0, totaltc = 0;
		try {
			bean = jdbcTemplate.queryForObject(SafeenInvoiceGenerationQueryUtil.printCNPrintView, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

			List<SafeenInvoiceGenerationInvoiceBean> blList = new ArrayList<>();

			safeeninvQtyList = printCNPrintDetailView(invoice, bean);
			
			//containerList = getcontainerListView(invoice, bean);

			
			
			for (SafeenInvoiceGenerationInvoiceBean noteBean : safeeninvQtyList) {
				totaltc = totaltc + noteBean.getTcamount();
				totalbc = totalbc + noteBean.getBcamount();
			}
			bean.setSafeeninvQtyList(safeeninvQtyList);
			//bean.setContainerList(containerList);

			double totalTcRoundOff = Math.round((totaltc * 100) / 100);
			double totalBcRoundOff = Math.round((totalbc * 100) / 100);
			
			BigDecimal totaltcDecimal = new BigDecimal(totaltc);
			totaltcDecimal = totaltcDecimal.setScale(2, BigDecimal.ROUND_HALF_UP);
			double roundedTotaltc = totaltcDecimal.doubleValue();
			
			
			bean.setTcamountWords(currencyInWords(totaltc, "Amount(SGD)"));
			bean.setBcamountWords(currencyInWords(totalbc, "Amount(USD)"));
			bean.setTotalbc(totalbc);
			bean.setTotaltc(roundedTotaltc);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	private List<SafeenInvoiceGenerationInvoiceBean> printCNPrintDetailView(String invoice, SafeenInvoiceGenerationInvoiceBean bean) {
		List<SafeenInvoiceGenerationInvoiceBean> dtlList = new ArrayList<>();
		try {

			dtlList = jdbcTemplate.query(SafeenInvoiceGenerationQueryUtil.CN_detail_View, new Object[] { invoice },
					new BeanPropertyRowMapper<>(SafeenInvoiceGenerationInvoiceBean.class));

		} catch (DataAccessException e) {
             e.printStackTrace();
		}

		return dtlList;
	}

}
