package com.feedertech.Schedulers;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPrintSetup;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.Region;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceDAO;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.InvoiceService;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;
import com.feedertech.finance.invoice.generalInvoice.PrintGeneralInvoiceBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateResultBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateService;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationList;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerationValue;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.stackinvoice.StackInvoiceBean;
import com.feedertech.finance.invoice.stackinvoice.StackInvoiceQueryUtil;
import com.feedertech.finance.invoice.stackinvoice.StackInvoiceResultBean;
import com.feedertech.finance.invoice.stackinvoice.StackInvoiceService;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;

@Component("InvoiceGenerateCron")
public class InvoiceGenerateAutomation extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	InvoiceGenerateService invoiceGenerateService;

	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;

	@Autowired
	InvoiceDAO invoicedao;
	
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	@Value("${export.files.path.schedulers}")
	public String path;
	@Autowired
	private StackInvoiceService stackInvoiceService;

	public void runScheduleJob() throws Exception {
		// Connection conn = null;

		System.out.println("Invoice Automation Start check-" + System.currentTimeMillis());
		List<InvoiceGenerationValue> VesselMaster = new ArrayList<>();
		List<InvoiceBean> invoice1 = new ArrayList<>();
		// List<InvoiceGenerateResultBean> List = new
		// ArrayList<InvoiceGenerateResultBean>();
		List<InvoiceGenerationList> List1 = new ArrayList<>();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		ArrayList totList = new ArrayList();

		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		try {
			Integer automationOnOff = jdbcTemplate.queryForObject(	"select count(*) from exclude_voyage_inv_automation where automation_on_off =true",new Object[] { }, Integer.class);
			Integer automationCount = jdbcTemplate.queryForObject(	"select distinct inv_count from exclude_voyage_inv_automation where automation_on_off =true",new Object[] { }, Integer.class);
			if(automationOnOff!=null && automationOnOff>0){
				System.out.println("Automation ON check");
				 int invCount = 0;
				StringBuffer sb = new StringBuffer();
//				System.out.println("Invoice Automation Before pending-" + System.currentTimeMillis());
				VesselMaster = jdbcTemplate.query(InvoiceGenerateQuery.INV_VOYAGE_TO_BE_INVOICED, new BeanPropertyRowMapper<>(InvoiceGenerationValue.class));
//				System.out.println("Invoice Automation after pending-" + System.currentTimeMillis());
				for (InvoiceGenerationValue obj : VesselMaster) {
					 if (invCount < automationCount) {

					List1 = new ArrayList<>();
					InvoiceGenerationValue bean = new InvoiceGenerationValue();
					InvoiceGenerateResultBean bean1 = new InvoiceGenerateResultBean();
					System.out.println(obj.getVesselCode());
					bean.setVesselCode(obj.getVesselCode());
					bean.setVoyageId(obj.getVoyageId());
					// String s=obj.getVoyage();
					System.out.println("Invoice Automation each voyage-" +obj.getVoyageId() + System.currentTimeMillis());
					ArrayList invoiceList = (ArrayList) invoiceGenerateService.showInvoiceList(bean, "A").get(0);
					System.out.println("Invoice Automation each voyage end-" +obj.getVoyageId() + System.currentTimeMillis());
					Iterator ite = invoiceList.iterator();
					while (ite.hasNext()) {
						InvoiceGenerateResultBean obj1 = (InvoiceGenerateResultBean) ite.next();
						InvoiceGenerationList newObj = new InvoiceGenerationList();
						if (obj1.getCheckalt() == false && obj1.getSubmitDisableMode() != null && obj1.getSubmitDisableMode().equalsIgnoreCase("No")) {
							// newObj.setCheckalt1(true);
							// obj1.setVesselcode("vesselCode");
							// obj1.setVoyage("voyage");
							newObj.setSubmitVesselName(obj.getVesselCode());
							newObj.setSubmitVoyageId(obj.getVoyageId());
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
							newObj.setQuoteCurrency(obj1.getQuoteCurrency());
							newObj.setQuoteCurrencyExRate(obj1.getQuoteCurrencyExRate());
							newObj.setSubmitLpo("");

							List1.add(newObj);

						} else {
							sb.append(obj1.getSubmitHidBlno() + "----" + obj1.getSubmitDisableMode() + "\n");

						}
						System.out.println(sb.toString());
					}
					// ///whole list print//////
					for (InvoiceGenerationList lis : List1) {
						System.out.println(lis.getSubmitBlno());
					}

					// ////////////Removing the duplicate BL///////////
					List<InvoiceGenerationList> tmpList = new ArrayList<>();
					for (int i = 0; i < List1.size(); i++) {
						int count = 0;
						for (int j = List1.size() - 1; j >= 0; j--) {
							if (List1.get(i).getSubmitBlno().equals(List1.get(j).getSubmitBlno()) && i != j) {
								count++;
								// if (count > 0 ) {
								List1.remove(j);
								// }
							}
						}
						if (count > 0) {
							tmpList.add(List1.get(i));
						}
					}

					// ////whole to be delete list ////////
					for (InvoiceGenerationList tp : tmpList) {
						System.out.println(tp.getSubmitBlno());
					}

					// //////removing the HEAD BL that are duplicated/////////
					for (int k = tmpList.size() - 1; k >= 0; k--) {
						for (int j = List1.size() - 1; j >= 0; j--) {
							if (tmpList.get(k).getSubmitBlno().equals(List1.get(j).getSubmitBlno())) {
								List1.remove(j);
							}
						}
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
					for (int j = List1.size() - 1; j >= 0; j--) {
						// ///////////Removing EMC customer with IWCS sector
						// List///////////////
						// if (List1.get(j).getSubmitShortMlo().equals("EMC") &&
						// List1.get(j).getSectorCode().equals("IWCS")) {
						// List1.remove(j);
						// }

						// ///////////Removing CMA customer with BMS sector JEA
						// to SOBBo List///////////////
//						if (List1.get(j).getSubmitShortMlo().equals("CMA") && List1.get(j).getSectorCode().equals("BMS") && List1.get(j).getSubmitPol().matches("AEJE1|AEJE2|AEJE3")
//								&& List1.get(j).getSubmitPod().equals("SOBBO")) {
//							List1.remove(j);
//						}

						// ///////////Removing APL customer///////////////
						// if (List1.get(j).getSubmitShortMlo().equals("APL")) {
						// List1.remove(j);
						// }
					}

					for (InvoiceGenerationList generateList : List1) {
						String userId = "M001";
						int i = 0;
						System.out.println("Loop-" + i + "-" + generateList.getSubmitVoyageId());
						String companycode = invoiceGenerateService.getcompcodebyVoyage(generateList.getSubmitVoyageId());
						System.out.println("comanycode" + companycode);
						invoiceGenerateResultBean.setCompany(companycode);
						System.out.println(generateList.getCompanyCode());
						try {
							 if (invCount < automationCount) {
								 invoiceList = invoiceGenerateService.showListOfInvoices(generateList, userId, generateList.getSubmitVoyageId(), generateList.getSubmitVesselName(),
									companycode, invoiceGenerateResultBean.getChecked(), "A");
								 i++;
								 invCount++;
								 if (invoiceList.size() > 0) {
									 totList.add(invoiceList);
								 }
							 }
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
					 }
				}
				
				
				////////////////Start of subslot group Invoicing/////////////////
				try{
					System.out.println("Group invoice start");
//					subslotWiseInvoicing();
					System.out.println("Group invoice end");
				}catch(Exception e){
					e.printStackTrace();
				}
				////////////////End of subslot group Invoicing/////////////////
				
				invoice1 = jdbcTemplate.query(InvoiceGenerateQuery.GET_TODAY_INV_LIST, new BeanPropertyRowMapper<>(InvoiceBean.class));
				// List <String> genInvoiceList = new ArrayList<String>();
				String genInvoice = "";
				for (InvoiceBean obj : invoice1) {
					String invoice = obj.getInvoiceNo();
					// genInvoiceList.add(invoice);
					genInvoice = (genInvoice == "" || genInvoice.isEmpty()) ? invoice : genInvoice + "," + invoice;

					if (!invoice.contains("MGI")) {
						String[] emailIds = null;
						String attach_file_format;
						String compLoc = "M001";
						String selectedDropDown = "BOTH";

						invoiceResultBean.setSuccess(false);
						invoiceResultBean.setInvoice(invoiceService.printInvoice(invoice, compLoc, selectedDropDown));
						invoiceResultBean.setSearchList(invoiceService.printInvoiceList(invoice, selectedDropDown));

						String paymentCenter = invoiceService.checkPayerForIndiaBankDetails(invoice);
						String payerNameId = invoiceService.getUserPayerId(invoiceResultBean.getInvoice().getPayerId(), "payer");
						String customerId = invoiceResultBean.getInvoice().getCustomerId();
						File fc = null;
						String path = ConfigurationProps.exportFilesPath;

						Email email = null;
						attach_file_format = invoiceService.getattachedformat(invoice);
						// fc = new File(path);

						BufferedWriter fileOut = null;

						String userMailId = invoiceService.getUserMailId(compLoc, "user");
						String fromEmail = userMailId;
						// String userMailId = "appsupport@marsaocean.com";
						System.out.println("Payer Id = " + invoiceResultBean.getInvoice().getPayerId());

						String payerMailId = invoiceService.getUserMailId(invoiceResultBean.getInvoice().getPayerId(), "payer");
						// String payerMailId =
						// "md.abbasworld@gmail.com,ilsmuthu@gmail.com";//
						Calendar calendar = Calendar.getInstance();
						String day = String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
						String year = String.valueOf(calendar.get(Calendar.YEAR));
						String month = String.valueOf(calendar.get(Calendar.MONTH) + 1);
						if (Integer.parseInt(month) < 9) {
							month = "0" + month;
						}
						if (Integer.parseInt(day) < 9) {
							day = "0" + day;
						}

						String currentdate = year + "" + month + "" + day;

						if (!payerMailId.isEmpty()) {

							payerMailId = payerMailId + "," + userMailId + "," + "appsupport@marsaocean.com";

							if(invoiceResultBean.getInvoice().getPayerCountryId().equals("C0002")){
								payerMailId = payerMailId+",appsupport@marsaocean.com" ;
							}
							if(invoiceResultBean.getSearchList().get(0).getPol().matches("CNCWN|CNYTN|CNSHK|CNDLC|CNLYG|CNYNT|CNHUA|CNXGG|CNXGA|CNTSN|CNNGB|CNXMN|CNDCB|CNTAO|CNSHA|CNNSA")){
								payerMailId = payerMailId+",appsupport@marsaocean.com" ;
							}
							 
							String id = new String(userMailId);

							int index = id.indexOf('@');

							String ext = id.substring(index + 1);

							System.out.println(ext);
 
								userMailId = "appsupport@marsaocean.com";
							 
							emailIds = payerMailId.split(",");
							email = new Email();
							email.setFromEmailAddress(userMailId);
							email.setToEmailAddress(emailIds);

 							String toCCMailIds = "";
							if (invoice.contains("MIN")) {
								toCCMailIds = "appsupport@marsaocean.com";
							} else {
								toCCMailIds = "appsupport@marsaocean.com";
							}
							if (paymentCenter.equals("C0002")) {
								toCCMailIds = toCCMailIds + "," + "appsupport@marsaocean.com";
							}
							//IDJKT PORTS CC MAILS
							if(invoiceResultBean.getSearchList().get(0).getPol().matches("IDJKT")||paymentCenter.equals("C0016")){
								toCCMailIds = toCCMailIds+",appsupport@marsaocean.com" ;
							}
							String[] ccEmailAddress = toCCMailIds.split(",");
							System.out.println("ccEmailAddress:::::::::::::::" + ccEmailAddress);
							email.setCcEmailAddress(ccEmailAddress);

						}
						String refNo =invoiceResultBean.getInvoice().getReferenceNo();
						if ("EDI".equals(attach_file_format)) {

							email.setSubject("AESIM-" + currentdate + " Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ " Customer :" +invoiceResultBean.getInvoice().getCustomer());

							email.setBodyText("Invoice NO: " + invoice + "\nInvoice details :");
							if ("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())) {
								email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel() + "\n Voyage :"
										+ invoiceResultBean.getInvoice().getVoyage() + "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
							}
						} else {

							 if(refNo !=null && !refNo.isEmpty()){
								 email.setSubject("Invoice NO: " + refNo + " Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ " Customer :" +invoiceResultBean.getInvoice().getCustomer());
									email.setBodyText("Invoice details :"); 
							 }
							 else{
								 email.setSubject("Invoice NO: " + invoice + " Voyage :" + invoiceResultBean.getInvoice().getVoyage()+ " Customer :" +invoiceResultBean.getInvoice().getCustomer());
									email.setBodyText("Invoice details :"); 
							 }
							
							if ("CEVE0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())) {
								email.setBodyText(" Invoice NO: " + invoice + "\n Vessel :" + invoiceResultBean.getInvoice().getVessel() + "\n Voyage :"
										+ invoiceResultBean.getInvoice().getVoyage() + "\n Invoice Amount (USD) :" + invoiceResultBean.getInvoice().getStrTotalUSD());
							}
							if ("CGOO0001".equalsIgnoreCase(invoiceResultBean.getInvoice().getCustomerId())) {
								email.setBodyText("Invoice details :\n\n Payee Name : " + invoiceResultBean.getInvoice().getAgent());
							}

							// email.setSubject("Invoice NO: " + invoice +
							// " Voyage :" +
							// invoiceResultBean.getInvoice().getVoyage() +
							// " - Resending");
							// email.setBodyText("Hi,\n\nWe are resending the Invoice as particulars was missing in our earlier sent Invoice.\n\nRegards,\nFeedertech Support");
						}
						System.out.println(customerId + "---" + payerNameId + "----" + attach_file_format);
						if (!"".equals(userMailId) && !"".equals(emailIds)) {

							if ("HTML".equals(attach_file_format)) {
								int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
								invoiceService.GeneratedHTMLFormat(invoice, compLoc, selectedDropDown, email, seq);
								// invoiceService.GeneratedHTMLFormat(invoice,
								// compLoc,
								// selectedDropDown, email, seq,request,response);

								invoiceResultBean.setSuccess(true);

							} else if ("EDI".equals(attach_file_format) && payerNameId.equals("WHL")) {
								int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
								invoiceService.GeneratedEDIformat(invoice, path);
								path = path + "/" + invoice + ".edi";

								invoiceService.sendmail(email, seq, path);
								invoiceResultBean.setSuccess(true);

							} else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && (payerNameId.equals("TRIDENT") || payerNameId.equals("HMM-DUBAI"))
									&& paymentCenter.equals("C0001")) {
								int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
								invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
								String fullPath = invoiceService.generateInvoicDINEdiTextDocument(invoiceResultBean, path);
								path = path + "/" + fullPath;

								invoiceService.sendmail(email, seq, path);
								invoiceResultBean.setSuccess(true);

							} else if ("EDI".equals(attach_file_format) && customerId.equals("CHYU0001") && (payerNameId.equals("HMM") || payerNameId.equals("HMM-SIN"))) {
								if (!invoice.substring(0, 3).equals("SIN")) {
									int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
									invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
									String fullPath = invoiceService.generateInvoicEdiTextDocument(invoiceResultBean, path);
									path = path + "/" + fullPath;

									invoiceService.sendmail(email, seq, path);
								}
								invoiceResultBean.setSuccess(true);
							} else if ("EDI".equals(attach_file_format) && payerNameId.equals("LOTTE-SIN")) {
								int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId,
										payerMailId);
								invoiceResultBean.setInvoiceList(invoiceService.getCustomerInvoiceList("CHYU0001", invoice));
								String fullPath = invoiceService.generateInvoicEdiTextDocumentDyn(invoiceResultBean, path,payerNameId);
								path = path + "/" +fullPath;
								invoiceService.sendmail(email, seq, path);
								invoiceResultBean.setSuccess(true);

							} else if ("EDI".equals(attach_file_format) && !payerNameId.equals("WHL")) {
								int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
								path = invoiceService.GeneratedinvoiceEDIformat(invoice);

								invoiceService.sendmail(email, seq, path);
								invoiceResultBean.setSuccess(true);

							} else if ("PDF".equals(attach_file_format)) {
								if (!(customerId.equals("CMAE0001") && invoiceResultBean.getSearchList().get(0).getPolcheck().matches("EGPSE|EGPSD") && invoiceResultBean.getSearchList().get(0).getPodcheck().matches("EGPSE|EGPSD"))) {
								int seq = invoiceService.insertMailSentDetails(invoice, compLoc, attach_file_format + selectedDropDown, userMailId, payerMailId);
								invoiceService.sendMailPDF(invoice, compLoc, selectedDropDown, email, seq);
								invoiceResultBean.setSuccess(true);
								}
								if (customerId.equals("CHYU0001") && !invoice.substring(0, 3).equals("SIN")) {/*
									
								*/
								}

							}

						}

						// return invoiceResultBean;
						invoiceGenerateResultBean.setSuccess(true);
					} else {
						generalInvoiceMailSend(invoice);
						System.out.println("AUTO GI INSERT DONE!");
					}

				}

				try {
					String date = null;
					date = jdbcTemplate.queryForObject("select to_char(now(),'dd-mm-yy hh24:mi') ", new Object[] {}, String.class);
					List<InvoiceBean> lInvoiceBean = jdbcTemplate.query(InvoiceGenerateQuery.GET_AUTOMATED_INVOICE_LIST, new BeanPropertyRowMapper<>(InvoiceBean.class));

					Email email = new Email();

					// String filename = "";
					// String filename = createExceltomail(lInvoiceBean, date,
					// path);

					email.setBodyHtml(generateEmailBody(lInvoiceBean, date).toString());
					String from = "support@paragondynamics.in";

					String[] to = { "appsupport@marsaocean.com" };
					String[] bcc = { "support@paragondynamics.in" };
					email.setFromEmailAddress(from);
					email.setToEmailAddress(to);
					email.setBccEmailAddress(bcc);

					email.setSubject("MARSALINER Automated Invoice List - " + date);
					sendMail(email, "");
				} catch (Exception e) {
					e.printStackTrace();
				}

				try {
					jdbcTemplate.update(InvoiceGenerateQuery.INSERT_INV_AUTOMATION_MAIL, genInvoice);
				} catch (Exception e) {
					e.printStackTrace();
				}
				try {
					stackInvoiceAutomation();
				} catch (Exception e) {
					e.printStackTrace();
					TransModuleMailFormat.sendErrorMail("Stack Invoice automationn" + e.getMessage());
				}
			}else{
				System.out.println("Automation OFF");
			}
		} catch (Exception e) {
			System.out.println("Invoice Automation Exception End-" + System.currentTimeMillis());
			e.printStackTrace();
			throw e;
		}
		System.out.println("Invoice Automation End-" + System.currentTimeMillis());
	}

	public void stackInvoiceAutomation() {
		Integer invCount = 0;
		try {
			System.out.println("stack automation start-----");
			String userId = "M001";
			List<Map<String, Object>> srow = jdbcTemplate.queryForList(
					" select array_to_string(array_agg(distinct null_or_empty(stack_cost_id,'')), ',') stackcost,stack_usage_id from vw_stack_invoice"
							+ " where null_or_empty(stack_invoice_id) and created_dt  ::date>to_date('01/10/2019','dd/mm/yyyy') and approved='Y'   group by stack_usage_id ", new Object[] {});
			for (Map<String, Object> rows : srow) {
				String stackCost = String.valueOf(rows.get("stackcost"));
				String stack_usage_id = String.valueOf(rows.get("stack_usage_id"));

				if(invCount<250){
					System.out.println("stack automation -----"+invCount);
					if (CommonUtil.returnEmptyForNull(stackCost).indexOf(",") == -1) {
						List<StackInvoiceBean> lStackInvoiceBean = new ArrayList<>();
						lStackInvoiceBean = jdbcTemplate.query(StackInvoiceQueryUtil.GET_PENDING_STACK_INVOICE + " AND upper(s.stack_usage_id) like '%" + stack_usage_id.toUpperCase()
								+ "%'", new Object[] {}, new BeanPropertyRowMapper<>(StackInvoiceBean.class));
						boolean isValid = true;
						for (StackInvoiceBean row : lStackInvoiceBean) {
							isValid = true;
							if (CommonUtil.returnEmptyForNull(row.getStack_cost_id()).isEmpty() || row.getStackCount()!=row.getTdlCount() ) {
								isValid = false;
							} else {
								if (row.getD20() != 0 && row.getD20RATE() == 0) {
									isValid = false;
								} else if (row.getD40() != 0 && row.getD40RATE() == 0) {
									isValid = false;
								} else if (row.getD45() != 0 && row.getD45RATE() == 0) {
									isValid = false;
								} else if (row.getM20() != 0 && row.getM20RATE() == 0) {
									isValid = false;
								} else if (row.getM40() != 0 && row.getM40RATE() == 0) {
									isValid = false;
								} else if (row.getM45() != 0 && row.getM45RATE() == 0) {
									isValid = false;
								} else if (row.getR20() != 0 && row.getR20RATE() == 0) {
									isValid = false;
								} else if (row.getR40() != 0 && row.getR40RATE() == 0) {
									isValid = false;
								} else if (row.getRi20() != 0 && row.getRi20RATE() == 0) {
									isValid = false;
								} else if (row.getRi40() != 0 && (row.getRi40RATE() == 0 || row.getD40RATE() == 0) ) {
									isValid = false;
								} else if (row.getImco_20() != 0 && row.getImco_20RATE() == 0) {
									isValid = false;
								} else if (row.getImco_40() != 0 && row.getImco_40RATE() == 0) {
									isValid = false;
								} else if (row.getOog20() != 0 && row.getOog20RATE() == 0) {
									isValid = false;
								} else if (row.getOog40() != 0 && row.getOog40RATE() == 0) {
									isValid = false;
								}

							}

							if (isValid) {
								Integer cntt = jdbcTemplate.queryForObject(" with tdl as(select stack_usage_id ,mlo,rotation_number,string_agg(replace(upper( container_no||check_digit),' ',''),'@') as container_nos from trans_discharge_load group by stack_usage_id ,mlo,rotation_number ), "
										+ " stck_cnt as( select tdl.rotation_number, string_agg(container_nos,'@') as cntno from stack_usage su inner join tdl on tdl.stack_usage_id =su.stack_usage_id where null_or_empty(su.reversal_approved_by)=true and ( tdl.rotation_number ) in(select tdl.rotation_number from stack_usage s1 join tdl on tdl.stack_usage_id=s1.stack_usage_id where s1.stack_usage_id = ? ) group by tdl.rotation_number), "
										+ " final as(select *,(select count(*) from (select unnest(string_to_array( cntno, '@')) )ct1)ct1, (select count(*) from (select distinct unnest(string_to_array( cntno, '@')) )ct1)disct1 from stck_cnt ) "
										+ " select case when ct1= disct1 then 1 else 0 end as cnt from final ", new Object[] {row.getStackusageId() }, Integer.class);
								if(cntt !=null && cntt==1){
									System.out.println("stack automation ---Before service--"+invCount+stack_usage_id);
									StackInvoiceResultBean bean=stackInvoiceService.saveGeneralInvoice(row, userId,"A");
									invCount++;
									System.out.println("stack automation ---end service--"+invCount);
									//IF INVOICE(bean.getCode) IS NULL, STACK INVOICE WONT'T GENERATE //
									if(bean.getCode() != null && !bean.getCode().isEmpty()){
										generalInvoiceMailSend(bean.getCode());
									}
								}
							}

						}

					}
				}

			}

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMail("Stack Invoice automationn" + e.getMessage());
		}
	}

	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	public static String createExceltomail(List<InvoiceBean> lInvoiceBean, String date, String path) throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet1 = wb.createSheet("MARSALINER Automated Invoice List");
		sheet1.setZoom(4, 5);
		HSSFRow header = sheet1.createRow((short) 0);
		HSSFCellStyle style = wb.createCellStyle();
		HSSFFont font = wb.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		style.setFont(font);
		style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		HSSFCell cell = header.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("MARSALINER Automated Invoice List");

		sheet1.addMergedRegion(new Region(0, (short) 0, 0, (short) 11));

		// HSSFFooter footer = sheet1.getFooter();
		sheet1.setFitToPage(true);
		sheet1.setMargin((short) 0, 0.20);
		sheet1.setMargin((short) 1, 0.20);
		sheet1.setMargin((short) 2, 0.20);
		sheet1.setMargin((short) 3, 0.20);
		// iSheet.setMargin(HSSFSheet.LeftMargin, 0);
		HSSFPrintSetup ps = sheet1.getPrintSetup();

		// sheet1.setAutobreaks(true);

		ps.setFitHeight((short) 1);
		ps.setFitWidth((short) 1);
		ps.setFooterMargin(0);
		ps.setLandscape(true);
		ps.setLeftToRight(true);
		ps.setScale((short) 75);
		ps.setPaperSize((short) 9);
		ps.setHeaderMargin(0);
		getheadings(sheet1, wb);
		HSSFRow hssfRow = null;

		int p1 = 2;

		// CellStyle dateCellStyle = wb.createCellStyle();

		HSSFCellStyle dateCellStyle = wb.createCellStyle();

		HSSFDataFormat dataFormat = wb.createDataFormat();
		short format = dataFormat.getFormat("dd/MM/yyyy");
		dateCellStyle.setDataFormat(format);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

		for (InvoiceBean bean : lInvoiceBean) {

			hssfRow = sheet1.createRow((short) p1);

			cell = hssfRow.createCell((short) 0);
			cell.setCellValue(bean.getInvoiceNo());

			cell = hssfRow.createCell((short) 1);
			cell.setCellValue(bean.getInvoiceDate());

			cell = hssfRow.createCell((short) 2);
			cell.setCellValue(bean.getVessel());

			cell = hssfRow.createCell((short) 3);
			cell.setCellValue(bean.getVoyage());

			cell = hssfRow.createCell((short) 4);
			cell.setCellValue(bean.getBlno());

			cell = hssfRow.createCell((short) 5);
			cell.setCellValue(bean.getQuotationNo());

			cell = hssfRow.createCell((short) 6);
			cell.setCellValue(bean.getCustomer());

			cell = hssfRow.createCell((short) 7);
			cell.setCellValue(bean.getPayerName());

			cell = hssfRow.createCell((short) 8);
			cell.setCellValue(bean.getPol());

			cell = hssfRow.createCell((short) 9);
			cell.setCellValue(bean.getPod());

			cell = hssfRow.createCell((short) 10);
			cell.setCellValue(bean.getFlsCont());

			cell = hssfRow.createCell((short) 11);
			cell.setCellValue(bean.getSlotCont());

			p1++;
		}

		FileOutputStream fileOut = new FileOutputStream(path + "MARSALINER Automated Invoice List -" + date + ".xls");
		// BufferedOutputStream buffout = new BufferedOutputStream(new
		// FileOutputStream(path + "Raterpt.xls"));
		wb.write(fileOut);
		fileOut.close();
		return "MARSALINER Automated Invoice List -" + date + ".xls";
	}

	private static void getheadings(HSSFSheet sheet1, HSSFWorkbook wb) {

		HSSFRow row1 = sheet1.createRow((short) 1);
		// Or do it on one line.
		HSSFCellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		HSSFCell cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("Invoice No.");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("Invoice Date");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("Vessel");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("Voyage");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("BL No.");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("Quotation No.");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style);
		cell.setCellValue("Customer");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style);
		cell.setCellValue("Payer Name");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style);
		cell.setCellValue("FLS Count");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style);
		cell.setCellValue("Slot Count");

	}

	private static void setHeading(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
		HSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);

	}

	private static void setHeadingborder(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
		HSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		cellStyle.setBottomBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setRightBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		cellStyle.setTopBorderColor(HSSFColor.BLACK.index);

	}

	public StringBuffer generateEmailBody(List<InvoiceBean> invBeanList, String date) {
		StringBuffer sbq = new StringBuffer();
		sbq.append("<html><body >");
		sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "MARSALINER Automated Invoice List -" + date + " </b></FONT></td></tr></TABLE><br> ");

		sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0'	cellspacing='0' width='100%'>	" + "<TR style='background-color: rgb(66, 165, 245);'>	"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Sl No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Invoice No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Invoice Date</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Voyage</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>BL No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Quotation No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Customer</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Payer Name</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POL</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POD</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>FLS Count</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Slot Count</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Amount</b></font></TD>" + "</tr>");

		if (invBeanList.size() == 0) {
			// String style= true ? "style=" : "style=''";
			sbq.append("<tr>");
			sbq.append("<TD align='left'  width='10%' height='22' style='border:0;'> <FONT face=Verdana size=2 color='Red'>No Records Found!</font></TD>");
			sbq.append("</tr>");
		} else {
			for (int i = 0; i < invBeanList.size(); i++) {
				InvoiceBean lsq = invBeanList.get(i);
				String style = true ? "style='background-color: lightgray;'" : "style='background-color: #ff9999;'";
				sbq.append("<tr " + style + ">");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + (i + 1) + "." + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getInvoiceNo() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getInvoiceDate() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getVessel() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getVoyage() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getBlno() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getQuotationNo() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getCustomer() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPayerName() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPol() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPod() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFlsCont() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSlotCont() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getTotal() + "</font></TD>");
				sbq.append("</tr>");
			}
		}
		sbq.append("</table></body></html>");
		return sbq;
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
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && (blPol.matches("INCOK") && (blPod.matches("SAGT|JCT|CICT"))) && sector
							.equalsIgnoreCase("CCG SERVICE"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector
							.equalsIgnoreCase("CCG SERVICE"))
					|| (subSlotOFLoading.equalsIgnoreCase("BOX") && (blPol.matches("INCOK") && (blPod.matches("SAGT|JCT|CICT"))) && sector
							.equalsIgnoreCase("WIS"))
					|| (subSlotOFLoading.equalsIgnoreCase("BOX") && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector
							.equalsIgnoreCase("WIS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && (blPol.matches("SAGT|JCT|CICT") && (blPod.matches("INCOK"))) && sector
							.equalsIgnoreCase("IWCS"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL") || subSlotOFLoading.equalsIgnoreCase("XPF") || subSlotOFLoading.equalsIgnoreCase("TWF")) && ((blPol.matches("INKRI") && (blPod.matches("SAGT|JCT|CICT"))) || (blPod.matches("INKRI") && (blPol.matches("SAGT|JCT|CICT")))) && sector
								.equalsIgnoreCase("CCG SERVICE"))
					|| ((subSlotOFLoading.equalsIgnoreCase("BOX") || subSlotOFLoading.equalsIgnoreCase("BTL")) && ((blPol.matches("INIXE") && (blPod.matches("SAGT|JCT|CICT"))) || (blPod.matches("INIXE") && (blPol.matches("SAGT|JCT|CICT")))) && sector
								.matches("IWCS|CCG SERVICE"))
					|| ((subSlotOFLoading.equalsIgnoreCase("XPF"))
							&& ((blPol.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST") && blPod.matches("AEJE1|AEJE2|AEJE3|AEJE4")) || (blPol.matches("AEJE1|AEJE2|AEJE3|AEJE4") && blPod
									.matches("IQSG|IQSP|UQR|IQUQC|IQSK|IQSS|ICT|IQBGT|IQSJ|IQIST"))) && (  sector.equalsIgnoreCase("BMS") || sector.equalsIgnoreCase("JJS"))) 
					|| ((subSlotOFLoading.equalsIgnoreCase("XPF")) && ((blPol.matches("INVTZ") && blPod.matches("SAGT|JCT|CICT")) || (blPol.matches("SAGT|JCT|CICT") && blPod.matches("INVTZ")))) 
					|| (( subSlotOFLoading.equalsIgnoreCase("XPF")  ) && ((blPol.matches("INKRI") && (blPod.matches("AEJE1|AEJE2|AEJE3|AEJE4"))) || (blPod.matches("INKRI") && (blPol.matches("AEJE1|AEJE2|AEJE3|AEJE4")))) && sector
							.matches("CCG SERVICE|PIX2")) )
					|| (subSlotOFLoading.equalsIgnoreCase("FPL"))) {
				groupInvoice = true;
			}
			if(blPol.matches("AEJE1|AEJE2|AEJE3|AEJE4") && invBean.getSubmitShortMlo().equals("HAP") ){
				String woNo = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getWoNo,new Object[]{invBean.getSubmitBlno()},String.class);
				if(!woNo.equals("")){
					List<Map<String, Object>> altrRows = jdbcTemplate.queryForList(InvoiceGenerateQuery.ALTR_BL_NUMBER_WO(invBean.getSubmitVoyageId(),invBean.getSubmitBlno(),invBean.getSubmitMlo(),woNo));
					if(altrRows!=null && !altrRows.isEmpty()){
						groupInvoice = true;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return groupInvoice;
	}

	public void generalInvoiceMailSend(String invoice) throws Exception {
		Email email = new Email();
		GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();
		PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
		objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoice);
		objGeneralInvoiceResultBean.setPrintGLInvoice(objGeneralInvoiceBean);
		// get user mail
		BunkerRateEmployeeBean objEmployeeBean = objGeneralInvoiceService.getUserMail("M001");
		// get payer email
		String userMailId = objEmployeeBean.getEmployeeEmailId();
		String sPayerMailId = objGeneralInvoiceService.getPayerMail(objGeneralInvoiceBean.getMloCode());
		String path = ConfigurationProps.exportFilesPath;

		String[] toEmailIds = null;
		email.setSubject("Invoice NO:" + invoice);
		if (!sPayerMailId.isEmpty()) {
			sPayerMailId = sPayerMailId + "," + userMailId + "," + "appsupport@marsaocean.com";
			String id = new String(userMailId);
			int index = id.indexOf('@');
			String ext = id.substring(index + 1);
			System.out.println(ext);
 
				userMailId = "appsupport@marsaocean.com";
			 

			toEmailIds = sPayerMailId.split(",");
			// email = new Email();
			email.setFromEmailAddress(userMailId);
			email.setToEmailAddress(toEmailIds);
		}

		StringBuffer sb1 = new StringBuffer();

		sb1.append("Dear " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()) + "\n\n");
		sb1.append("Please find the attachment for Invoice details:\n\n");
		if (objGeneralInvoiceBean.getCustomerName().startsWith("EVERGREEN")) {
			sb1.append("Vessel :" + objGeneralInvoiceBean.getVesselName() + "\n");
			sb1.append("Voyage :" + objGeneralInvoiceBean.getVoyage() + "\n");
			sb1.append("Amount :" + objGeneralInvoiceBean.getTotalBCamount() + "\n\n");
		}

		sb1.append("Best Regards" + "\n\n");

		sb1.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n\n" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
		sb1.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n\n");
		sb1.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n\n");
		sb1.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\n\nF: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
				+ "\n\nEmail: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));

		email.setBodyText(sb1.toString());

		List<String> files = new ArrayList<>();

		String sFilePath1="";
		String sFilePath = objGeneralInvoiceService.generatePDF(objGeneralInvoiceBean, path);
		if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y") && (objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PFRM0012")  || objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PFRM0011"))) {
			 sFilePath1 = objGeneralInvoiceService.generatedcontainerdoc1(  path, path,objGeneralInvoiceBean,objGeneralInvoiceBean.getSlotMsgContainerList());
		} else if (objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N") && (objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PFRM0012")  || objGeneralInvoiceBean.getMloCode().equalsIgnoreCase("PFRM0011"))) {
			 sFilePath1 = objGeneralInvoiceService.generatedcontainerdoc1(  path, path,objGeneralInvoiceBean,objGeneralInvoiceBean.getStackUsageContList());

		}
		
		if (sFilePath != null) {
			files.add(sFilePath);
		}

		try {
			String filepathdoc = ConfigurationProps.quotationFilesPath + "/" + invoice;
			File folder = new File(filepathdoc);

			File[] listfiles = folder.listFiles();
			String filePath = "";
			int i = 0;
			if (folder.listFiles() != null) {

				for (File fileEntry : folder.listFiles()) {

					if (fileEntry.isDirectory()) {

					} else {
						filePath = listfiles[i].toString();
						files.add(filePath);

					}

					i++;
				}
			  }            
			files.add(sFilePath1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		int seq =0;
		try {
			seq = invoiceService.insertMailSentDetails(invoice, "M001", path, userMailId,	sPayerMailId);
			MailUtility.sendMailMultipleAttachments(email, files);
			if (seq != 0) {
				invoicedao.updateMailSentDetails(seq);
			}
		} catch (Exception e) {
			invoicedao.updateMailSentErrorDetails(seq, "Mail not sent");
			e.printStackTrace();
		}
	}
	
	public void subslotWiseInvoicing(){

		// Connection conn = null;

		System.out.println("Invoice Subslot Automation Start-" + System.currentTimeMillis());
		List<InvoiceGenerationValue> VesselMaster = new ArrayList<>();
		List<InvoiceBean> invoice1 = new ArrayList<>();
		// List<InvoiceGenerateResultBean> List = new
		// ArrayList<InvoiceGenerateResultBean>();
		List<InvoiceGenerationList> List1 = new ArrayList<>();
		InvoiceResultBean invoiceResultBean = new InvoiceResultBean();
		ArrayList totList = new ArrayList();

		InvoiceGenerateResultBean invoiceGenerateResultBean = new InvoiceGenerateResultBean();
		try {
			// int invCount = 1;
			StringBuffer sb = new StringBuffer();
			VesselMaster = jdbcTemplate.query(InvoiceGenerateQuery.INV_VOYAGE_SUBSLOT_WISE_TO_BE_INVOICED, new BeanPropertyRowMapper<>(InvoiceGenerationValue.class));
			for (InvoiceGenerationValue obj : VesselMaster) {

				List1 = new ArrayList<>();
				InvoiceGenerationValue bean = new InvoiceGenerationValue();
				InvoiceGenerateResultBean bean1 = new InvoiceGenerateResultBean();
				System.out.println(obj.getVesselCode());
				bean.setVesselCode(obj.getVesselCode());
				bean.setVoyageId(obj.getVoyageId());
				// String s=obj.getVoyage();
				ArrayList invoiceList = (ArrayList) invoiceGenerateService.showInvoiceList(bean, "A").get(0);
				Iterator ite = invoiceList.iterator();
				while (ite.hasNext()) {
					InvoiceGenerateResultBean obj1 = (InvoiceGenerateResultBean) ite.next();
					InvoiceGenerationList newObj = new InvoiceGenerationList();
						newObj.setSubmitVesselName(obj.getVesselCode());
						newObj.setSubmitVoyageId(obj.getVoyageId());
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

					System.out.println(sb.toString());
				}
				// ///whole list print//////
				for (InvoiceGenerationList lis : List1) {
					System.out.println(lis.getSubmitBlno());
				}

				// ///////////Removing other than Group invoice List///////////////
				for (int j = List1.size() - 1; j >= 0; j--) {
					Boolean groupInvoice = checkGroupInvoice(List1.get(j));
					if (!groupInvoice) {
						List1.remove(j);
					}
				}
				
				// ///////////POL GETTING///////////////
				String pol="";
				for (int j = 0; j < List1.size() ; j++) {
					if(!pol.contains(List1.get(j).getSubmitPol())){
						pol = pol.isEmpty() ? List1.get(j).getSubmitPol() : pol+","+List1.get(j).getSubmitPol();
					}
				}

				////////Generating pol wise List///////////////
				String[] polArr = pol.split(",");
				Map<String, List<InvoiceGenerationList>> polWiseListmp = new HashMap<>(); 
				for(String polTmp : polArr){
					List<InvoiceGenerationList> tmpPolWiseList = new ArrayList<>();
					for (int j = 0; j < List1.size() ; j++) {
						if(polTmp.equals(List1.get(j).getSubmitPol())){
							tmpPolWiseList.add(List1.get(j));
						}
					}
					polWiseListmp.put(polTmp, tmpPolWiseList);
				}
				
				///////////////////POL WISE ITERATION//////////////////
				for (Map.Entry<String, List<InvoiceGenerationList>> entry : polWiseListmp.entrySet())
				{
					List<InvoiceGenerationList> polWiseInvList = entry.getValue();
					
					// ///////////BL GETTING///////////////
					String bl="";
					for (int j = 0; j < polWiseInvList.size() ; j++) {
						if(!bl.contains(polWiseInvList.get(j).getSubmitBlno())){
							bl = bl.isEmpty() ? polWiseInvList.get(j).getSubmitBlno() : bl+","+polWiseInvList.get(j).getSubmitBlno();
						}
					}
					
					// ///////////QUOTE GETTING///////////////
					String quote="";
					for (int j = 0; j < polWiseInvList.size() ; j++) {
						if(!quote.contains(polWiseInvList.get(j).getQuotationNo())){
							quote = quote.isEmpty() ? polWiseInvList.get(j).getQuotationNo() : quote+","+polWiseInvList.get(j).getQuotationNo();
						}
					}
					
					//////checking quote matching/////////////
					String[] quoteArr = quote.split(",");
					String[] blArr = bl.split(",");
					Map<String, Integer> quotCount = new HashMap<>(); 
					for(String quoteTmp : quoteArr){
						int quoteMatchCount=0;
						for(String bleTmp : blArr){
							for (int j = 0; j < polWiseInvList.size() ; j++) {
								InvoiceGenerationList invBean = polWiseInvList.get(j);
								if(invBean.getsubmitDisableMode().equalsIgnoreCase("No") && invBean.getQuotationNo().equals(quoteTmp) && invBean.getSubmitBlno().equals(bleTmp)){
									quoteMatchCount++;
								}
							}
						}
						quotCount.put(quoteTmp, quoteMatchCount);
					}
					
					////////Getting the quote that matches BL count of particular POL////////////
					Map<String, Integer> invoiceableQuote = new HashMap<>(); 
					for (Map.Entry<String, Integer> subEntry : quotCount.entrySet())
					{
						if(blArr.length==subEntry.getValue()){
							invoiceableQuote.put(subEntry.getKey(), subEntry.getValue());
						}
					}
					
					if(invoiceableQuote.size()==1){
						////////////pushing invoice list matching for single quote /////////////
						List<InvoiceGenerationList> finalPolWiseInvList = new ArrayList<>();
						for (Map.Entry<String, Integer> subEntry : invoiceableQuote.entrySet()){
							for (int j = 0; j < polWiseInvList.size() ; j++) {
								InvoiceGenerationList invBean = polWiseInvList.get(j);
								if(subEntry.getKey().equals(invBean.getQuotationNo()) && invBean.getsubmitDisableMode()!=null && invBean.getsubmitDisableMode().equalsIgnoreCase("No")){
									finalPolWiseInvList.add(polWiseInvList.get(j));
								}
							}
						}
						
						///////////Invoice generation start///////////////////////
						Boolean invoiceGen = true;
						for(int i=0;i<finalPolWiseInvList.size();i++){
							if(finalPolWiseInvList.get(i).getSubmitSubSlot().equalsIgnoreCase("BTL") && invoiceGen){
//								String bl= finalPolWiseInvList.get(i).getSubmitBlno();
								String relBl = "";
								for(int j=finalPolWiseInvList.size()-1;j>=0;j--){
									if(finalPolWiseInvList.get(j).getSubmitSubSlot().equalsIgnoreCase("BTL") && finalPolWiseInvList.get(i).getSubmitPol().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPol()) &&
											finalPolWiseInvList.get(i).getSubmitPod().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPod()) &&
											finalPolWiseInvList.get(i).getSubmitPayer().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPayer()) &&
											!finalPolWiseInvList.get(i).getSubmitBlno().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitBlno())){
												if(relBl.contains(finalPolWiseInvList.get(j).getSubmitBlno())){
													invoiceGen = false;
													break;
												}else{
													relBl= relBl.equalsIgnoreCase("")? finalPolWiseInvList.get(j).getSubmitBlno():relBl+","+finalPolWiseInvList.get(j).getSubmitBlno();
													finalPolWiseInvList.remove(j);
											}
									}
								}
								finalPolWiseInvList.get(i).setReverseBlno(relBl);
							}
						}
						for(int i=0;i<finalPolWiseInvList.size();i++){
							if(finalPolWiseInvList.get(i).getSubmitSubSlot().equalsIgnoreCase("BOX") && invoiceGen){
//								String bl= finalPolWiseInvList.get(i).getSubmitBlno();
								String relBl = "";
								for(int j=finalPolWiseInvList.size()-1;j>=0;j--){
									if(finalPolWiseInvList.get(j).getSubmitSubSlot().equalsIgnoreCase("BOX") && finalPolWiseInvList.get(i).getSubmitPol().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPol()) &&
											finalPolWiseInvList.get(i).getSubmitPod().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPod()) &&
											finalPolWiseInvList.get(i).getSubmitPayer().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPayer()) &&
											!finalPolWiseInvList.get(i).getSubmitBlno().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitBlno())){
												if(relBl.contains(finalPolWiseInvList.get(j).getSubmitBlno())){
													invoiceGen = false;
													break;
												}else{
													relBl= relBl.equalsIgnoreCase("")? finalPolWiseInvList.get(j).getSubmitBlno():relBl+","+finalPolWiseInvList.get(j).getSubmitBlno();
													finalPolWiseInvList.remove(j);
											}
									}
								}
								finalPolWiseInvList.get(i).setReverseBlno(relBl);
							}
						}
						for(int i=0;i<finalPolWiseInvList.size();i++){
							if(finalPolWiseInvList.get(i).getSubmitSubSlot().equalsIgnoreCase("XPF") && invoiceGen){
//								String bl= finalPolWiseInvList.get(i).getSubmitBlno();
								String relBl = "";
								for(int j=finalPolWiseInvList.size()-1;j>=0;j--){
									if(finalPolWiseInvList.get(j).getSubmitSubSlot().equalsIgnoreCase("XPF") && finalPolWiseInvList.get(i).getSubmitPol().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPol()) &&
											finalPolWiseInvList.get(i).getSubmitPod().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPod()) &&
											finalPolWiseInvList.get(i).getSubmitPayer().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPayer()) &&
											!finalPolWiseInvList.get(i).getSubmitBlno().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitBlno())){
												if(relBl.contains(finalPolWiseInvList.get(j).getSubmitBlno())){
													invoiceGen = false;
													break;
												}else{
													relBl= relBl.equalsIgnoreCase("")? finalPolWiseInvList.get(j).getSubmitBlno():relBl+","+finalPolWiseInvList.get(j).getSubmitBlno();
													finalPolWiseInvList.remove(j);
											}
									}
								}
								finalPolWiseInvList.get(i).setReverseBlno(relBl);
							}
						}
						for(int i=0;i<finalPolWiseInvList.size();i++){
							if(finalPolWiseInvList.get(i).getSubmitSubSlot().equalsIgnoreCase("FPL") && invoiceGen){
//								String bl= finalPolWiseInvList.get(i).getSubmitBlno();
								String relBl = "";
								for(int j=finalPolWiseInvList.size()-1;j>=0;j--){
									if(finalPolWiseInvList.get(j).getSubmitSubSlot().equalsIgnoreCase("FPL") && finalPolWiseInvList.get(i).getSubmitPol().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPol()) &&
											finalPolWiseInvList.get(i).getSubmitPod().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPod()) &&
											finalPolWiseInvList.get(i).getSubmitPayer().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPayer()) &&
											!finalPolWiseInvList.get(i).getSubmitBlno().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitBlno())){
												if(relBl.contains(finalPolWiseInvList.get(j).getSubmitBlno())){
													invoiceGen = false;
													break;
												}else{
													relBl= relBl.equalsIgnoreCase("")? finalPolWiseInvList.get(j).getSubmitBlno():relBl+","+finalPolWiseInvList.get(j).getSubmitBlno();
													finalPolWiseInvList.remove(j);
											}
									}
								}
								finalPolWiseInvList.get(i).setReverseBlno(relBl);
							}
						}
						for(int i=0;i<finalPolWiseInvList.size();i++){
							if(finalPolWiseInvList.get(i).getSubmitSubSlot().equalsIgnoreCase("TWF") && invoiceGen){
//								String bl= finalPolWiseInvList.get(i).getSubmitBlno();
								String relBl = "";
								for(int j=finalPolWiseInvList.size()-1;j>=0;j--){
									if(finalPolWiseInvList.get(j).getSubmitSubSlot().equalsIgnoreCase("TWF") && finalPolWiseInvList.get(i).getSubmitPol().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPol()) &&
											finalPolWiseInvList.get(i).getSubmitPod().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPod()) &&
											finalPolWiseInvList.get(i).getSubmitPayer().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitPayer()) &&
											!finalPolWiseInvList.get(i).getSubmitBlno().equalsIgnoreCase(finalPolWiseInvList.get(j).getSubmitBlno())){
												if(relBl.contains(finalPolWiseInvList.get(j).getSubmitBlno())){
													invoiceGen = false;
													break;
												}else{
													relBl= relBl.equalsIgnoreCase("")? finalPolWiseInvList.get(j).getSubmitBlno():relBl+","+finalPolWiseInvList.get(j).getSubmitBlno();
													finalPolWiseInvList.remove(j);
											}
									}
								}
								finalPolWiseInvList.get(i).setReverseBlno(relBl);
							}
						}
						if(invoiceGen){
						System.out.println("Invoice start-" +System.currentTimeMillis());
						for (InvoiceGenerationList generateList : finalPolWiseInvList) {
							String userId = "M001";int i =0;
							System.out.println("Loop-"+i+"-"+generateList.getSubmitVoyageId());
							String comanycode = invoiceGenerateService.getcompcodebyVoyage(generateList.getSubmitVoyageId());
							System.out.println("comanycode" + comanycode);
							invoiceGenerateResultBean.setCompany(comanycode);
							System.out.println(generateList.getCompanyCode());
							invoiceList = invoiceGenerateService.showListOfInvoices(generateList, userId, generateList.getSubmitVoyageId(),
									generateList.getSubmitVesselName(), comanycode,	invoiceGenerateResultBean.getChecked(),"A");
							i++;
							if(invoiceList.size() >0){
								totList.add(invoiceList);
							}
						}
						System.out.println("Invoice end-" +System.currentTimeMillis());
						/////////////////////////////
						}
					}else{
						System.out.println("Multiple quote not invoiceable for the POL-"+entry.getKey());
					}
					
					
				}
				
			}
			

		} catch (Exception e) {
			System.out.println("Invoice Automation SUBSLOT Exception End-" + System.currentTimeMillis());
			e.printStackTrace();
		}
		System.out.println("Invoice Automation SUBSLOT End-" + System.currentTimeMillis());
	
	}
	
}
