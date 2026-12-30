package com.feedertech.Schedulers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.InvoiceService;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewDetailBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewQueryUtil;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewService;
import com.feedertech.finance.phcinvoice.PHCInvoiceBeanNew;
import com.feedertech.finance.phcinvoice.PHCInvoiceServiceNew;

@Component("PHCInvoiceGenerateCron")
public class PHCInvoiceGenerateAutomation extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	private PHCInvoiceServiceNew objPhcInvoiceServiceNew;

	@Autowired
	private InvoiceService invoiceService;

	@Autowired
	private PHCInvoiceNewService objPHCInvoiceService;

	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	@Value("${export.files.path.schedulers}")
	public String path;

	public static String invDate;
	
	private static String scheduleId;
	@Value("${scheduler.PHCInvoiceGenerateAutomation}")
	public void setScheduleId(String val) {
		PHCInvoiceGenerateAutomation.scheduleId = val;
	}

	public void runScheduleJob() throws Exception {
		// Connection conn = null;

		System.out.println("PHC Invoice Automation Start-" + System.currentTimeMillis());
		List<PHCInvoiceBeanNew> VesselMaster = new ArrayList<PHCInvoiceBeanNew>();

		try {
			String date = null;
			date = jdbcTemplate.queryForObject("select to_char(now(),'dd/mm/yyyy hh24:mi') ", new Object[] {}, String.class);
			String[] invDate = date.split(" ");
			PHCInvoiceGenerateAutomation.invDate = invDate[0];
			VesselMaster = jdbcTemplate.query(PHCInvoiceNewQueryUtil.INV_VOYAGE_TO_BE_INVOICED, new BeanPropertyRowMapper<PHCInvoiceBeanNew>(PHCInvoiceBeanNew.class));

			for (PHCInvoiceBeanNew obj : VesselMaster) {
				PHCFilterBean objPHCInvoiceBean = new PHCFilterBean();
				System.out.println("PHC INV FOR VOYAGE-" + obj.getVoyageId());
				objPHCInvoiceBean.setVoyage(obj.getVoyageId());
				// ///for outbound////////////////
				objPHCInvoiceBean.setPol("PSA");
				objPHCInvoiceBean.setPod("");
				generatePHCInvoice(objPHCInvoiceBean);
				System.out.println("PHC INV GENERATED FOR OUTBOUND -" + obj.getVoyageId());
				// ///for inbound////////////////
				objPHCInvoiceBean.setPol("");
				objPHCInvoiceBean.setPod("PSA");
				generatePHCInvoice(objPHCInvoiceBean);
				System.out.println("PHC INV GENERATED FOR INBOUND -" + obj.getVoyageId());
			}

			// //////MAIL SENDING/////////////////
			String invoiceList = "";
			try {
				List<PHCInvoiceNewBean> invoice1 = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_TODAY_INV_LIST, new BeanPropertyRowMapper<PHCInvoiceNewBean>(
						PHCInvoiceNewBean.class));
				for (PHCInvoiceNewBean invNo : invoice1) {
					PHCInvoiceNewResultBean rsBean = objPHCInvoiceService.sendMailForPHCInvoice(invNo.getInvoiceNo(), "C0001", "support@paragondynamics.in", "M001", "both");
					if (rsBean.isSuccess()) {
						invoiceList = (invoiceList == "" || invoiceList.isEmpty()) ? invNo.getInvoiceNo() : invoiceList + "," + invNo.getInvoiceNo();
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			try {

				List<PHCInvoiceNewBean> lInvoiceBean = jdbcTemplate.query(PHCInvoiceNewQueryUtil.GET_AUTOMATED_INVOICE_LIST, new BeanPropertyRowMapper<PHCInvoiceNewBean>(
						PHCInvoiceNewBean.class));

				Email email = new Email();

				email.setBodyHtml(generateEmailBody(lInvoiceBean, date).toString());
				String from = "appsupport@marsaocean.com";
				String[] to = { "support@paragondynamics.in" };
				String[] bcc = {"sgopes@gmail.com" };
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setBccEmailAddress(bcc);
				email.setSubject("MARSALINER PHC Automated Invoice List - " + date);
				sendMail (email, "");
			} catch (Exception e) {
				e.printStackTrace();
			}
			try {
				jdbcTemplate.update(PHCInvoiceNewQueryUtil.INSERT_INV_AUTOMATION_MAIL, invoiceList);
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			System.out.println("PHC Invoice Automation Exception End-" + System.currentTimeMillis());
			e.printStackTrace();
			throw e;
		}
		System.out.println("PHC Invoice Automation End-" + System.currentTimeMillis());
	}

	public void generatePHCInvoice(PHCFilterBean objPHCInvoiceBean) {
		List<PHCInvoiceNewBean> invList = new ArrayList<PHCInvoiceNewBean>();
		try {
			List<PHCInvoiceBeanNew> blList = objPhcInvoiceServiceNew.viewPendingPhcToInvoiceList(objPHCInvoiceBean,"A");
			// ///whole list print//////
			for (PHCInvoiceBeanNew lis : blList) {
				System.out.println(lis.getBlNo());
			}

			// ////SELECTING ONLY VALID LOADINGS//////
			for (int i = blList.size() - 1; i >= 0; i--) {
				if ( (!blList.get(i).isAvailable()) || (blList.get(i).getPayer()==null) || (blList.get(i).getPayer().isEmpty()) ) {
					blList.remove(i);
				}
			}

			// /////////Final BL List GETTING AMOUNT//////////
			for (PHCInvoiceBeanNew finalBlList : blList) {
				PHCInvoiceNewResultBean objPhcInvoiceNewResultBean = objPhcInvoiceServiceNew.viewPhcDetail(finalBlList.getBlNo(), Integer.valueOf(finalBlList.getFlag()),
						finalBlList.getBookdtlid(), finalBlList.getSlNo(), finalBlList.getPayer(), finalBlList.getShipment(),"A");
				objPhcInvoiceNewResultBean.getPhcInvoice().setQuotationNo(finalBlList.getQuotationNo());
				PHCInvoiceNewBean tmpBean = FeeAmountCalculation(objPhcInvoiceNewResultBean.getPhcInvoice());
				tmpBean.setSlotStatus(objPHCInvoiceService.getSlotstatus(finalBlList.getBlNo()));
				if (tmpBean != null && ( (tmpBean.getCredittables() != null && tmpBean.getCredittables().size() > 0)  ) && tmpBean.getTotalTCAmount() > 0
						&& tmpBean.getSlotStatus().equals("Y")) {
					invList.add(tmpBean);
				}
			}

			// ////////////Removing the duplicate BL///////////
			List<PHCInvoiceNewBean> tmpList = new ArrayList<PHCInvoiceNewBean>();
			for (int i = 0; i < invList.size(); i++) {
				int count = 0;
				for (int j = invList.size() - 1; j >= 0; j--) {
					if (invList.get(i).getDtlSlNo().equals(invList.get(j).getDtlSlNo()) && i != j) {
						count++;
						// if (count > 0 ) {
						invList.remove(j);
						// }
					}
				}
				if (count > 0) {
					tmpList.add(invList.get(i));
				}
			}

			// ////whole to be delete list ////////
			for (PHCInvoiceNewBean tp : tmpList) {
				System.out.println("Delete list");
				System.out.println(tp.getBlNo() + "-slno-" + tp.getDtlSlNo());
			}

			// //////removing the HEAD BL that are duplicated/////////
			for (int k = tmpList.size() - 1; k >= 0; k--) {
				for (int j = invList.size() - 1; j >= 0; j--) {
					if (tmpList.get(k).getDtlSlNo().equals(invList.get(j).getDtlSlNo())) {
						invList.remove(j);
					}
				}
			}
			
			// //////GENERATE INVOICE/////////////////
			for (PHCInvoiceNewBean inv : invList) {
				boolean isExist = objPhcInvoiceServiceNew.checkBlExistWthSamePayer(inv.getBlNo(), inv.getAccountName(), inv.getVoyage());
				try {
					inv.setCurrencyCode("SGD");
					inv.setPot(inv.getPot().equals("-") ? inv.getFpod() : inv.getPot());
					inv.setFlag(inv.getFlag().equals("0") ? "1" : inv.getFlag());
				} catch (Exception e) {
					e.printStackTrace();
				}
				if (!isExist) {
					objPHCInvoiceService.saveTempData(inv, "M001", "A");
				} else {
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public PHCInvoiceNewBean FeeAmountCalculation(PHCInvoiceNewBean bean) {
		try {
			bean.setCustomerCode(bean.getMlo());
			bean.setInvoiceDate(PHCInvoiceGenerateAutomation.invDate);
			Double tcamount = bean.getFeeRate() * Integer.parseInt(bean.getNoOfBill());
			bean.setTotalTCFee(tcamount);
			if (bean.getExchangeRate() != 0) {
				Double bcAmt = ((tcamount) / bean.getExchangeRate()) * 100 / 100;
				bean.setTotalBCFee(bcAmt);
				bean = totalAmountCalculation(bean);
			} else {
				bean.setExchangeRate(1);
				Double bcAmt = ((tcamount) / bean.getExchangeRate()) * 100 / 100;
				bean.setTotalBCFee(bcAmt);
				bean = totalAmountCalculation(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	public PHCInvoiceNewBean totalAmountCalculation(PHCInvoiceNewBean bean) {
		try {
			List<PHCInvoiceNewDetailBean> crDtlRowDatas = bean.getCredittables();
			Double bcAmt = 0.0, tcAmt = 0.0;
			bean.setTotalBCAmount(0);
			bean.setTotalTCAmount(0);
			for (PHCInvoiceNewDetailBean bn : crDtlRowDatas) {
				bcAmt += bn.getBcamount();
				tcAmt += bn.getTcamount();
				bean.setTotalBCAmount(bcAmt);
				bean.setTotalTCAmount(tcAmt);
			}
			for (PHCInvoiceNewDetailBean bn : bean.getDoorOpenTable()) {
				bcAmt += bn.getBcamount();
				tcAmt += bn.getTcamount();
				bean.setTotalBCAmount(bcAmt);
				bean.setTotalTCAmount(tcAmt);
			}

			bean.setTotalBCAmount((bean.getTotalBCAmount() + bean.getTotalBCFee()) * 100 / 100);
			bean.setTotalTCAmount((bean.getTotalTCAmount() + bean.getTotalTCFee()) * 100 / 100);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	public StringBuffer generateEmailBody(List<PHCInvoiceNewBean> invBeanList, String date) {
		StringBuffer sbq = new StringBuffer();
		sbq.append("<html><body >");
		sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "MARSALINER Automated PHC Invoice List -" + date + " </b></FONT></td></tr></TABLE><br> ");

		sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0'	cellspacing='0' width='100%'>	" + "<TR style='background-color: rgb(66, 165, 245);'>	"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>S No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Invoice No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Invoice Date</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Vessel</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Voyage</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>BL NO.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Customer</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Payer Name</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Amount</b></font></TD>" + "</tr>");

		for (int i = 0; i < invBeanList.size(); i++) {
			PHCInvoiceNewBean lsq = invBeanList.get(i);
			String style = true ? "style='background-color: lightgray;'" : "style='background-color: #ff9999;'";
			sbq.append("<tr " + style + ">");
			sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + (i + 1) + "." + "</font></TD>");
			sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getInvoiceNo() + "</font></TD>");
			sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getInvoiceDate() + "</font></TD>");
			sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getVesselName() + "</font></TD>");
			sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getVoyage() + "</font></TD>");
			sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getBlNo() + "</font></TD>");
			sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getMloName() + "</font></TD>");
			sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPayerPHC() + "</font></TD>");
			sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getTotalTCAmount() + "</font></TD>");
			sbq.append("</tr>");
		}
		sbq.append("</table></body></html>");
		return sbq;
	}

}
