package com.feedertech.salesmktg.reports.freightReport;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.dashboardscreen.AdministratorBean;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustRateReqHeaderBean;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqChargesBean;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqQueryUtil;
import com.feedertech.salesmktg.pricing.transcustomerRateRequest.TransCustomerRateReqQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelQueryUtil;

@Repository
public class FreightReportDAOImpl implements FreightReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FreightReportDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<FreightReportBean> getFreightReportList(FreightReportBean bean) {
		List<FreightReportBean> lFreightReportBean = new ArrayList<>();
		try {

			String mlo = bean.getMloshtname();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String quotationNo = bean.getQuotationNo();
			String voyage = bean.getVoyage();
			String vessel = bean.getVessel();
			String sector = bean.getSector();
			String quotationtype = bean.getQuotationtype();
			String wherecondi = "",Query = "";

//			if (!"".equals(vessel) && vessel != null) {
//
//				wherecondi = wherecondi + " and VOYAGE_ID SIMILAR TO (" + vessel + ")";
//
//			}

//			if (!"".equals(voyage) && voyage != null) {
//
////				wherecondi = wherecondi + " and VOYAGE_ID ='" + voyage + "'";
//				wherecondi = wherecondi + " and VOYAGE_ID in (" + voyage + ") ";
//
//			}
			if (!"".equals(mlo) && mlo != null) {

				wherecondi = wherecondi + " and SIMCOMPANYNAME(MLO)  ='" + mlo + "'";

			}
			if (!"".equals(pol) && pol != null) {

				wherecondi = wherecondi + " and pol ='" + pol + "'";

			}
			if (!"".equals(pod) && pod != null) {

				wherecondi = wherecondi + " and pod ='" + pod + "'";

			}
//			if (!"".equals(validFrom) && validFrom != null) {
//
//				wherecondi = wherecondi + "  and VALID_FROM >= to_date('" + validFrom + "','dd/mm/yyyy')";
//
//			}
//
//			if (!"".equals(validTo) && validTo != null) {
//
//				wherecondi = wherecondi + "  and VALID_TILL <= to_date('" + validTo + "','dd/mm/yyyy')";
//
//			}
			
//			if (!"".equals(sector) && sector != null) {
//
////				wherecondi = wherecondi + " and sector ='" + sector + "'";
//				wherecondi = wherecondi + " and sector in (" + sector + ") ";
//
//			}
			
			if (!"".equals(quotationtype) && quotationtype != null) {

				wherecondi = wherecondi + " and quotation_type ='" + quotationtype + "'";

			}
			
			if(bean.isInvQuotes()) {
			
				if((!"".equals(voyage) && voyage != null) && (!"".equals(sector) && sector != null) ) {
			
					Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode,D20qty,d40qty,d45qty, "
					+ " m20qty,m40qty,m45qty,r20qty,r40qty,ri20qty,ri40qty,oog20qty,oog40qty,flexi20qty,flexi40qty,total amount,D20rate,d40rate,d45rate, "
					+ " m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,bafd20 bafd20rate,etsd20 etsd20rate,fuel_eud20 fueleud20rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo, bound from fn_freight_report_new(ARRAY["+voyage+"],'"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"',ARRAY["+sector+"],'"+quotationtype+"') where VOYAGE_ID is not null";
			
				} else if (("".equals(voyage) || voyage == null) && (!"".equals(sector) && sector != null)) {
					
					Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode,D20qty,d40qty,d45qty, "
							+ " m20qty,m40qty,m45qty,r20qty,r40qty,ri20qty,ri40qty,oog20qty,oog40qty,flexi20qty,flexi40qty,total amount,D20rate,d40rate,d45rate, "
							+ " m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,bafd20 bafd20rate,etsd20 etsd20rate,fuel_eud20 fueleud20rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo, bound from fn_freight_report_new(null,'"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"',ARRAY["+sector+"],'"+quotationtype+"') where VOYAGE_ID is not null";
					
				} else if ((!"".equals(voyage) && voyage != null) && ("".equals(sector) || sector == null)) {
					
					Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode,D20qty,d40qty,d45qty, "
							+ " m20qty,m40qty,m45qty,r20qty,r40qty,ri20qty,ri40qty,oog20qty,oog40qty,flexi20qty,flexi40qty,total amount,D20rate,d40rate,d45rate, "
							+ " m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,bafd20 bafd20rate,etsd20 etsd20rate,fuel_eud20 fueleud20rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo, bound from fn_freight_report_new(ARRAY["+voyage+"],'"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"',null,'"+quotationtype+"') where VOYAGE_ID is not null";
					
				} else {
					
					Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode,D20qty,d40qty,d45qty, "
							+ " m20qty,m40qty,m45qty,r20qty,r40qty,ri20qty,ri40qty,oog20qty,oog40qty,flexi20qty,flexi40qty,total amount,D20rate,d40rate,d45rate, "
							+ " m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,bafd20 bafd20rate,etsd20 etsd20rate,fuel_eud20 fueleud20rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo, bound from fn_freight_report_new(null,'"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"',null,'"+quotationtype+"') where VOYAGE_ID is not null";
					
				}
			
			} else {

				if((!"".equals(voyage) && voyage != null) && (!"".equals(sector) && sector != null) ) {
					
					Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode,D20qty,d40qty,d45qty, "
					+ " m20qty,m40qty,m45qty,r20qty,r40qty,ri20qty,ri40qty,oog20qty,oog40qty,flexi20qty,flexi40qty,total amount,D20rate,d40rate,d45rate, "
					+ " m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,bafd20 bafd20rate,etsd20 etsd20rate,fuel_eud20 fueleud20rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo, bound from fn_freight_report_new(ARRAY["+voyage+"],'"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"',ARRAY["+sector+"],'"+quotationtype+"') where 1=1 ";
			
				} else if (("".equals(voyage) || voyage == null) && (!"".equals(sector) && sector != null)) {
					
					Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode,D20qty,d40qty,d45qty, "
							+ " m20qty,m40qty,m45qty,r20qty,r40qty,ri20qty,ri40qty,oog20qty,oog40qty,flexi20qty,flexi40qty,total amount,D20rate,d40rate,d45rate, "
							+ " m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,bafd20 bafd20rate,etsd20 etsd20rate,fuel_eud20 fueleud20rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo, bound from fn_freight_report_new(null,'"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"',ARRAY["+sector+"],'"+quotationtype+"') where 1=1 ";
					
				} else if ((!"".equals(voyage) && voyage != null) && ("".equals(sector) || sector == null)) {
					
					Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode,D20qty,d40qty,d45qty, "
							+ " m20qty,m40qty,m45qty,r20qty,r40qty,ri20qty,ri40qty,oog20qty,oog40qty,flexi20qty,flexi40qty,total amount,D20rate,d40rate,d45rate, "
							+ " m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,bafd20 bafd20rate,etsd20 etsd20rate,fuel_eud20 fueleud20rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo, bound from fn_freight_report_new(ARRAY["+voyage+"],'"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"',null,'"+quotationtype+"') where 1=1 ";
					
				} else {
					
					Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode,D20qty,d40qty,d45qty, "
							+ " m20qty,m40qty,m45qty,r20qty,r40qty,ri20qty,ri40qty,oog20qty,oog40qty,flexi20qty,flexi40qty,total amount,D20rate,d40rate,d45rate, "
							+ " m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,bafd20 bafd20rate,etsd20 etsd20rate,fuel_eud20 fueleud20rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo, bound from fn_freight_report_new(null,'"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"',null,'"+quotationtype+"') where 1=1 ";
					
				}
				
			}
			
			//System.out.print(FreightReportQueryUtil.GET_DATA + " " + wherecondi + " order by voyage_id,mloshortname");
//			lFreightReportBean = jdbcTemplate.query(FreightReportQueryUtil.GET_DATA + " " + wherecondi + " order by voyage_id,mloshortname ",
//					new BeanPropertyRowMapper<>(FreightReportBean.class));
			
			String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("Query Start "+timeStamp);
			
			System.out.print(Query + wherecondi);
			
			lFreightReportBean = jdbcTemplate.query(Query + wherecondi + " order by voyage_id,mloshortname ",
					new BeanPropertyRowMapper<>(FreightReportBean.class));
			
			timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("Query End "+timeStamp);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return lFreightReportBean;
	}
	
	@Override
	public List<CustomerTariffReportBean> getCustTariffList(FreightReportBean bean) {
		List<CustomerTariffReportBean> lFreightReportBean = new ArrayList<>();
		String pol = "";
		String pod = "";
		String polIso = "";
		String podIso = "";
		String Sector = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		try {
		
			String polarr[] = bean.getPol().split(",");
			for(int i=0;i<polarr.length;i++) {
				if(pol == "") {
					pol = polarr[i];					
				}else {
					pol += ","+polarr[i];
				}
			}
			
			pol = pol.replaceAll("'", "");
			
			String podarr[] = bean.getPod().split(",");
			for(int i=0;i<podarr.length;i++) {
				if(pod == "") {
					pod = podarr[i];					
				}else {
					pod += ","+podarr[i];
				}
			}
			
			pod = pod.replaceAll("'", "");
			
			String polIsoarr[] = bean.getPoliso().split(",");
			for(int i=0;i<polIsoarr.length;i++) {
				if(polIso == "") {
					polIso = polIsoarr[i];					
				}else {
					polIso += ","+polIsoarr[i];
				}
			}
			
			polIso = polIso.replaceAll("'", "");
			
			String podIsoarr[] = bean.getPodiso().split(",");
			for(int i=0;i<podIsoarr.length;i++) {
				if(podIso == "") {
					podIso = podIsoarr[i];					
				}else {
					podIso += ","+podIsoarr[i];
				}
			}
			
			podIso = podIso.replaceAll("'", "");
		
			String sectorarr[] = bean.getSector().split(",");
			for(int i=0;i<sectorarr.length;i++) {
				if(Sector == "") {
					Sector = sectorarr[i];					
				}else {
					Sector += ","+sectorarr[i];
				}
			}
			
			Sector = Sector.replaceAll("'", "");
			
			String mlo = bean.getMloshtname();
			String formdate=bean.getFrmDate();
			String todate=bean.getToDate();
//			lFreightReportBean = jdbcTemplate.query(FreightReportQueryUtil.GET_CUST_TARIFFF,
//					new BeanPropertyRowMapper<>(CustomerTariffReportBean.class),mlo,pol,pod,polIso,podIso,formdate,todate);

			lFreightReportBean = jdbcTemplate.query(FreightReportQueryUtil.GET_CUST_TARIFFF_USER_BASED,
					new BeanPropertyRowMapper<>(CustomerTariffReportBean.class),mlo,pol,pod,polIso,podIso,formdate,todate,userId,isagent,portstr,Sector);
		} catch (Exception e) {
			//LOGGER.error("Error in getTransQuotList", e);
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3707","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lFreightReportBean;
	}

	@Override
	public FreightReportResultBean generateQuot(FreightReportBean bean, String userId) throws Exception {
		// TODO Auto-generated method stub
		FreightReportResultBean rbean = new FreightReportResultBean();
		FreightReportResultBean check = new FreightReportResultBean();
		try {
		    String quotationNo = generateReqNo();
		    System.out.println(quotationNo);
			String issueDate = bean.getSelQuotation().get(0).getDataOfIssue();
			String mloId = bean.getSelQuotation().get(0).getMloCode();
			String remarks = bean.getSelQuotation().get(0).getRemarks(); 
//			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//			String userId = userDetails.getUserId();
			String vessel = bean.getSelQuotation().get(0).getVessel();
			String voyage = bean.getSelQuotation().get(0).getVoyage();
			String currencyCode = checkData(bean.getSelQuotation().get(0).getCurrencyCode());
			if(currencyCode==null || currencyCode.isEmpty() || currencyCode=="") {
				currencyCode="USD";
			}
			String quotationType = bean.getSelQuotation().get(0).getQuotationType();	
			double tendorshare=getDoubleData(bean.getSelQuotation().get(0).getTendershare());
			String email = bean.getSelQuotation().get(0).getCustEmailId();
			String teus= bean.getSelQuotation().get(0).getTeus();
			String subslot = bean.getSelQuotation().get(0).getSubslot();
			int id=checkCustExists(quotationNo);
			String containertype=bean.getSelQuotation().get(0).getContainerType();
			String containertypeBilling=bean.getSelQuotation().get(0).getContainerTypeBilling();
			System.out.println("id"+id);
			if(!checkData(quotationType).equals("ONEOFF")){
				vessel="";
				voyage="";
			}
			if(!checkData(quotationType).equals("TENDER")){
				tendorshare=0;
			}
			jdbcTemplate.update(CustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ, new Object[] { quotationNo, issueDate, mloId, remarks, currencyCode, 1,
					userId, "Y", vessel, voyage, quotationType, email,tendorshare,containertype,containertypeBilling,teus,subslot,bean.getWoNo(),null,"CTR" });

			CustRateReqHeaderBean objBean =new CustRateReqHeaderBean();
			objBean.setCustomer(mloId);
			objBean.setQuotationType(quotationType);
			objBean.setEmail(email);
			objBean.setQuotation(quotationNo);
			objBean.setVessel(vessel);
			objBean.setVoyage(voyage);
			UserLog userLog = userlogDao.userLogForInsert(objBean, quotationNo+"-INSERT", userId);
			auditLogDao.auditLogForInsert(objBean, userLog, null);

			check = saveCustReqPortPair(bean.getSelQuotation().get(0), quotationNo);
			
			if (check.isSuccess()) {
				rbean.setSuccess(true);
				rbean.setMessage("sucess");
			} else {
				rbean.setSuccess(false);
				rbean.setMessage("Error");
			}
			
		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
			throw e;
		}
		
		return rbean;
	}
//
//	private String getdate(String dataOfIssue) {
//		// TODO Auto-generated method stub
//		DateFormat formatter;
//	    String date = null;
//	    try {
//			 formatter = new SimpleDateFormat("yyyy-MM-dd");
//			    date = formatter.parse(dataOfIssue).toString();
//			   
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//	    return date;
//	}

	private FreightReportResultBean saveCustReqPortPair(QuotationBean quotationBean, String quotationNo) {
		// TODO Auto-generated method stub
		FreightReportResultBean bean = new FreightReportResultBean();
		String status = "";
		try {
			ArrayList tableData = quotationBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				QuotationBean map = (QuotationBean) tableData.get(i);
				List<QuotationBean> chargesDetails = map.getChargesDetails();

				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					QuotationBean objchargesDetails = chargesDetails.get(j);
					objchargesDetails.setStatus("WAITING");
					ArrayList handsonData = objchargesDetails.getHandson();
					boolean flag = insertcustomerCharges(quotationNo, k + 1, handsonData, 1, objchargesDetails);

					insertCustReqPortPair(objchargesDetails, quotationNo, k + 1);
					bean.setSuccess(true);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			throw e;
		}
		return bean;
	}

	private void insertCustReqPortPair(QuotationBean objchargesDetails, String quotationNo, int qppId) {
		// TODO Auto-generated method stub
		try {
			String remarks = "";
			String service  = "";
			remarks = remarks + "  V.F: " + objchargesDetails.getValidFrom() + " V.T: " + objchargesDetails.getValidTill()+ "  ";
			
			String subValidTo=null,subValidFrom=null;
			if(!checkData(objchargesDetails.getValidFrom()).isEmpty()){
				subValidFrom=objchargesDetails.getValidFrom();
			}
			if(!checkData(objchargesDetails.getValidTill()).isEmpty()){
				subValidTo=objchargesDetails.getValidTill();
			}
			String isTrans =objchargesDetails.isTrans()? "Y" : "N";
			
			if(objchargesDetails.getSectorCode() != null && !objchargesDetails.getSectorCode().isEmpty() && objchargesDetails.getSectorCode() != "") {
				 service  = objchargesDetails.getSectorCode();
			}
			
			
			
			jdbcTemplate.update(CustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ_PORTPAIR, new Object[] { qppId, quotationNo, 0,
					objchargesDetails.getPol(), objchargesDetails.getPod(), null,  service, "SOC",
					subValidFrom, subValidTo, objchargesDetails.getPayerCode(),
					objchargesDetails.getTermsofshipment(), null, checkData(String.valueOf(objchargesDetails.getRemarks()))
					,checkData(String.valueOf(objchargesDetails.getStatus())),checkData(String.valueOf(objchargesDetails.getPhcpayer()))
					,checkData(String.valueOf(objchargesDetails.getThcqahmdpayer()))
					,checkData(String.valueOf(objchargesDetails.getThcuqrpayer()))
					,checkData(String.valueOf(objchargesDetails.getThcjeapayer())),
					checkData(String.valueOf(objchargesDetails.getAutoapprove())),
					getDoubleData(String.valueOf(objchargesDetails.getQty1())),
					getDoubleData(String.valueOf(objchargesDetails.getQty2())),
					getDoubleData(String.valueOf(objchargesDetails.getQty3())),
					getDoubleData(String.valueOf(objchargesDetails.getRate1())),
					getDoubleData(String.valueOf(objchargesDetails.getRate2())),
					getDoubleData(String.valueOf(objchargesDetails.getRate3())),isTrans,String.valueOf(objchargesDetails.getPricingremarks()),String.valueOf(objchargesDetails.getIpapayer()) });
			
			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE, new Object[] { checkData(String.valueOf(objchargesDetails.getStatus())), quotationNo });
						
		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			throw e;
		}
	}

	private boolean insertcustomerCharges(String quotationNo, int qppId, ArrayList handsonData, int transId, QuotationBean objchargesDetails) {
		// TODO Auto-generated method stub
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {
				
				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(checkData(surName));

				if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {

					double quantityValue_M20 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("M20"))));
					double quantityValue_M40 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("M40"))));
					double quantityValue_M45 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("M45"))));
					double quantityValue_D20 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("D20"))));
					double quantityValue_D40 =getDoubleData(checkDoubleData(String.valueOf(handMap.get("D40"))));
					double quantityValue_D45 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("D45"))));

					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;

					String nilvalue = checkData(String.valueOf(handMap.get("nilvalues")));

					if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0)
							|| (quantityValue_D40 != 0.0) || (quantityValue_D45 != 0.0) || (quantityValue_OOG20 != 0.0)
							|| (quantityValue_OOG40 != 0.0) || (quantityValue_R20 != 0.0) || (quantityValue_R40 != 0.0)
							|| (quantityValue_RI20 != 0.0) || (quantityValue_RI20 != 0.0) || nilvalue.equals("NIL")) {

						if (nilvalue.equals("NIL")) {

							String bafPolChk=objchargesDetails.getPol();
							String bafPodChk=objchargesDetails.getPod();
							
							if( surchargeCode.equalsIgnoreCase("SC0011")  ){
								quantityValue_M20 = -999;
								quantityValue_M40 = -999;
								quantityValue_M45 = -999;
								quantityValue_D20 = -999;
								quantityValue_D40 = -999;
								quantityValue_D45 = -999;
							}else{
								quantityValue_M20 = -1;
								quantityValue_M40 = -1;
								quantityValue_M45 = -1;
								quantityValue_D20 = -1;
								quantityValue_D40 = -1;
								quantityValue_D45 = -1;
							}
						}

						flag = true;

						jdbcTemplate.update(CustomerRateReqQueryUtil.insertQuotationChargesQuery_New, new Object[] { quotationNo, qppId,
								surchargeCode, quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40,
								quantityValue_D45, quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40,
								quantityValue_RI20, quantityValue_RI40, qppId, nilvalue });
						CustomerRateReqChargesBean cbean=new CustomerRateReqChargesBean();
						cbean.setQppId(qppId);
						cbean.setQuotationNo(quotationNo);
						cbean.setSurchargeId(surchargeCode);
						cbean.setSurchargeName(surName);
						cbean.setM20(quantityValue_M20);
						cbean.setM40(quantityValue_M40);
						cbean.setM45(quantityValue_M45);
						cbean.setD20(quantityValue_D20);
						cbean.setD40(quantityValue_D40);
						cbean.setD45(quantityValue_D45);
						
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						String userId = userDetails.getUserId();
						
						UserLog userLog = userlogDao.userLogForInsert(cbean, quotationNo, userId);
						auditLogDao.auditLogForInsert(cbean, userLog, null);
					}

				}
				// }

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.findSurchargeCode, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}
	
	public String checkDoubleData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;
		} catch (Exception e) {

			return "0.0";
		}

		return value;
	}

	private String generateReqNo() {
		// TODO Auto-generated method stub
		String quotationNoValue = "";

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CUST_RATE_REQ_ID);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}

		} catch (DataAccessException sqle) {
			TransModuleMailFormat.sendErrorMailCRR(sqle.getMessage());
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}
	
	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() || value.trim() == "null" || value.trim().equals("''")  ? "" : value.trim();
		} catch (Exception e) {
			return "";
		}
		return value;
	}
	
	public Double getDoubleData(String value) {
		double val=0.0;
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ?  "0.0"  : value;
			 val=Double.parseDouble(value);
		} catch (Exception e) {

			return 0.0;
		}

		return val;
	}
	
	public int checkCustExists(String quotationNoValue) {
		int id = 0;
		try {
		    id = jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.CHECK_QUOTATION_EXISTS,new Object[]{quotationNoValue}, Integer.class);
		   
	} catch (DataAccessException sqle) {
		//LOGGER.error("Error in searchTransQuot", sqle);
	}
		return id;
	}

	@Override
	public FreightReportResultBean generateTransQuot(FreightReportBean lTransQuotBean,int flag) {
		// TODO Auto-generated method stub
		FreightReportResultBean rbean = new FreightReportResultBean();
		List<TransQuotSelBean> list = new ArrayList<>();
		try {
			String quotationNo = generateQuotationNo();
			System.out.println("--------------" + quotationNo);
			String issueDate = lTransQuotBean.getSelTransQuotation().get(0).getDataOfIssues();
			String mloId = lTransQuotBean.getSelTransQuotation().get(0).getMlo();
			String remarks = lTransQuotBean.getSelTransQuotation().get(0).getRemarks();
			String currencyCode = lTransQuotBean.getSelTransQuotation().get(0).getCurrencyCode();
			String exchangeRate = "1.0";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String payerCode = lTransQuotBean.getSelTransQuotation().get(0).getPayerName();
			String quotationType = lTransQuotBean.getSelTransQuotation().get(0).getQuotationType();
			String vessel = lTransQuotBean.getSelTransQuotation().get(0).getVessel();
			String voyage = lTransQuotBean.getSelTransQuotation().get(0).getVoyage();
			String teus = lTransQuotBean.getSelTransQuotation().get(0).getTeus();
			//String oldQuotation = lTransQuotBean.getSelTransQuotation().get(0).getOldQuotation();
			String containerType = lTransQuotBean.getSelTransQuotation().get(0).getContainerType();
			String containerTypeBilling = lTransQuotBean.getSelTransQuotation().get(0).getContainerTypeBilling();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String allinrate = lTransQuotBean.getSelTransQuotation().get(0).isAllinrate() ? "Y" : "N";
			String prmoc = lTransQuotBean.getSelTransQuotation().get(0).isPrmoc()? "Y" : "N";
			String t_s_jal_act = lTransQuotBean.getSelTransQuotation().get(0).isTsJalAc() ? "Y" : "N";
			String strDate = sm.format(new Date());
			String phcpayer = lTransQuotBean.getSelTransQuotation().get(0).getPhcPayer();
			String email =lTransQuotBean.getSelTransQuotation().get(0).getCustEmailId();
			String subslot = lTransQuotBean.getSelTransQuotation().get(0).getSubslot();
			String woNo = lTransQuotBean.getSelTransQuotation().get(0).getWoNo();
			remarks = checkData(remarks) + " " + " <> C.D:" + strDate + " C.B:" + userId;
		 
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ, new Object[] { quotationNo, issueDate, mloId, remarks, currencyCode, 1,
					userId, "Y", vessel, voyage, quotationType, email,payerCode,phcpayer,prmoc,allinrate,teus,containerType,containerTypeBilling,subslot,t_s_jal_act,woNo,null});

			saveQuotationPortPair(lTransQuotBean.getSelTransQuotation().get(0), quotationNo, payerCode,phcpayer,flag);
			
			rbean.setSuccess(true);
			rbean.setMessage("success");
			
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		
		return rbean;
	}

	private void saveQuotationPortPair(TransQuotSelBean transQuotSelBean, String quotationNo, String payerCode, String phcpayer, int saveType) {
		// TODO Auto-generated method stub
		boolean flag = false;
		try {
			List<TransQuotSelBean> chargesDetails = transQuotSelBean.getChargesDetails();
			ArrayList service = new ArrayList<>();

			TransQuotSelBean objchargesDetails = chargesDetails.get(0);
			List<TransQuotSelBean> map = objchargesDetails.getChargesDetails();
			ArrayList handsonData = map.get(0).getHandson();
			ArrayList potList = map.get(0).getPotList();
			service = map.get(0).getServiceList();
			for (int i = 0; i < potList.size(); i++) {

				if (i == 0) {
					String[] po1 = potList.get(i).toString().split("="); 
					map.get(0).setPot1(po1[1].replaceAll("}", ""));
				} else if (i == 1) {
					String[] po2 = potList.get(i).toString().split("="); 
					map.get(0).setPot2(po2[1].replaceAll("}", ""));
				} else if (i == 2) {
					String[] po3 = potList.get(i).toString().split("="); 
					map.get(0).setPot3(po3[1].replaceAll("}", ""));
				} else {
					String[] po4 = potList.get(i).toString().split("="); 
					map.get(0).setPot4(po4[1].replaceAll("}", ""));
				}

			}

			int k = 0;
			for (int j = 0; j < map.get(0).getHandson().size(); j++) {

				if (j != 0) {
					k = k + 1;
					flag = insertQuotationCharges(quotationNo, map.get(0).getQpp_id(), (ArrayList) handsonData.get(j), k);
				}
				
				if (service != null && !service.isEmpty() && service.size() != 0 && !service.contains(null)) {
					jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_SERVICE, new Object[] { quotationNo, map.get(0).getQpp_id(), service.get(j), k });
				}

			}

			insertQuotationTotalCharges(quotationNo, map.get(0).getQpp_id());
			
			if (flag) {
				insertQuotationPortPair(map, quotationNo, map.get(0).getQpp_id(), payerCode, phcpayer);
			}

		} catch (Exception e) {
			e.printStackTrace();
			 throw e;
		}
	}

	private void insertQuotationTotalCharges(String quotationNo, int qppId) {
		// TODO Auto-generated method stub
		
		try {
			
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_TOTAL_CHARGES_OF, new Object[] { quotationNo,
					qppId   });
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_TOTAL_CHARGES_OTHER, new Object[] { quotationNo,
					qppId   });
			

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}

	private void insertQuotationPortPair(List<TransQuotSelBean> map, String quotationNo, int qppId, String payerCode, String phcpayer) {
		// TODO Auto-generated method stub
		try {
			String subValidTo=null,subValidFrom=null;
			if(!checkData(map.get(0).getValidFrom()).isEmpty()){
				subValidFrom=map.get(0).getValidFrom();
			}
			if(!checkData(map.get(0).getValidTill()).isEmpty()){
				subValidTo=map.get(0).getValidTill();
			}
					 
		 	jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ_PORTPAIR, new Object[] { qppId, quotationNo, 1,
					map.get(0).getPol(), map.get(0).getPod(), map.get(0).getPot1(), null, "SOC",
					subValidFrom, subValidTo, map.get(0).getPayerName(),
					map.get(0).getTermsofshipment(), null, checkData(String.valueOf(map.get(0).getRemarks())),"WAITING",checkData(phcpayer),
					map.get(0).getPot2(), map.get(0).getPot3(), map.get(0).getPot4(),'N',
					getDoubleData(String.valueOf(map.get(0).getQty1())),
					getDoubleData(String.valueOf(map.get(0).getQty2())),
					getDoubleData(String.valueOf(map.get(0).getQty3())),
					getDoubleData(String.valueOf(map.get(0).getRate1())),
					getDoubleData(String.valueOf(map.get(0).getRate2())),
					getDoubleData(String.valueOf(map.get(0).getRate3())),map.get(0).getPricingremarks() });
			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE, new Object[] { "WAITING", quotationNo });
		} catch (Exception e) {
			e.printStackTrace();
			 throw e;
		}
	}

	private boolean insertQuotationCharges(String quotationNo, int qppId, ArrayList handsonData, int transId) {
		// TODO Auto-generated method stub
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);
				
				String type = "";
				surName = (String) handMap.get("Type");
				if (checkData(surName).contains("T/S THC") && (checkData(surName).contains("DISCHARGE") || checkData(surName).contains("LOADING"))) {
					if (surName.indexOf("-") != -1) {
						//int count = StringUtils.countMatches(surName, "-");
						String arr[] = surName.split("-");
						if ((checkData(surName).contains("DISCHARGE") || checkData(surName).contains("LOADING"))) {
							String lastToken = surName.substring( 0,surName.lastIndexOf("-"));
							surchargeCode = findAccountHead(lastToken);
							if (arr.length > 2) {
								type = "-" + arr[arr.length - 1];
							} else {
								type = "-" + arr[1];
							}
						} else {
							surchargeCode = findAccountHead(arr[0]);
							if (arr.length > 2) {
								type = "-" + arr[arr.length - 1];
							} else {
								type = "-" + arr[1];
							}
						}
					}

				} else if (!checkData(surName).isEmpty()) {
					surchargeCode = findSurchargeCode(surName);
				}

				double quantityValue = 0.0;
				if (surName != null && !surchargeCode.isEmpty()) {
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					
					double quantityValue_M20 = 0.0;
					double quantityValue_M40 = 0.0;
					double quantityValue_M45 = 0.0;
					double quantityValue_D20 = 0.0;
					double quantityValue_D40 = 0.0;
					double quantityValue_D45 = 0.0;
					
					if (String.valueOf(handMap.get("M20")) != "NIL") {
						quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20"))));
					} else {
						quantityValue_M20 = 0.0;
					}

					if (String.valueOf(handMap.get("M40")) != "NIL") {
						quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40"))));
					} else {
						quantityValue_M40 = 0.0;
					}

					if (String.valueOf(handMap.get("M45")) != "NIL") {
						quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45"))));
					} else {
						quantityValue_M45 = 0.0;
					}

					if (String.valueOf(handMap.get("D20")) != "NIL") {
						quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20"))));
					} else {
						quantityValue_D20 = 0.0;
					}

					if (String.valueOf(handMap.get("D40")) != "NIL") {
						quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40"))));
					} else {
						quantityValue_D40 = 0.0;
					}

					if (String.valueOf(handMap.get("D45")) != "NIL") {
						quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45"))));
					} else {
						quantityValue_D45 = 0.0;
					}

					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;
					String nilvalue = checkData(String.valueOf(handMap.get("nilvalues")));

					flag = true;
					if (nilvalue.equals("NIL")) {
						quantityValue_M20 = -1;
						quantityValue_M40 = -1;
						quantityValue_M45 = -1;
						quantityValue_D20 = -1;
						quantityValue_D40 = -1;
						quantityValue_D45 = -1;
					}

					jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_CHARGES, new Object[] { quotationNo, qppId, surchargeCode,
							quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
							quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20, quantityValue_RI40,
							transId, type, nilvalue });

				 
				}
				
				

			}

		} catch (Exception se) {
			se.printStackTrace();
			 throw se;
		}
		return flag;
	}

	private String findAccountHead(String containerKey) {

		String surchargeCode = "";

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.findAccountHead, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("ACCT_HEAD_CODE");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}
	
	private String generateQuotationNo() {
		// TODO Auto-generated method stub
		String quotationNoValue = "";

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}

		} catch (Exception sqle) {
			sqle.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}

	@Override
	public List<FreightReportBean> getFreightReportDFList(FreightReportBean bean) {
		List<FreightReportBean> lFreightReportBean = new ArrayList<>();
		try {

			String mlo = bean.getMloshtname();
			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			String quotationNo = bean.getQuotationNo();
			String voyage = bean.getVoyage();
			String vessel = bean.getVessel();
			String sector = bean.getSector();
			String quotationtype = bean.getQuotationtype();
			String wherecondi = "",Query = "";

			if (!"".equals(vessel) && vessel != null) {

				wherecondi = wherecondi + " and VOYAGE_ID SIMILAR TO (" + vessel + ") ";

			}

			if (!"".equals(voyage) && voyage != null) {

				wherecondi = wherecondi + " and VOYAGE_ID in (" + voyage + ") ";

			}
			if (!"".equals(mlo) && mlo != null) {

				wherecondi = wherecondi + " and SIMCOMPANYNAME(MLO)  ='" + mlo + "'";

			}
			if (!"".equals(pol) && pol != null) {

				wherecondi = wherecondi + " and pol ='" + pol + "'";

			}
			if (!"".equals(pod) && pod != null) {

				wherecondi = wherecondi + " and pod ='" + pod + "'";

			}
			if (!"".equals(validFrom) && validFrom != null) {

				wherecondi = wherecondi + "  and VALID_FROM >= to_date('" + validFrom + "','dd/mm/yyyy')";

			}

			if (!"".equals(validTo) && validTo != null) {

				wherecondi = wherecondi + "  and VALID_TILL <= to_date('" + validTo + "','dd/mm/yyyy')";

			}
			
			if (!"".equals(sector) && sector != null) {

				wherecondi = wherecondi + " and sector in (" + sector + ") ";

			}
			
			if (!"".equals(quotationtype) && quotationtype != null) {

				wherecondi = wherecondi + " and quotation_type ='" + quotationtype + "'";

			}
			
			if(bean.isInvQuotes()) {
			
			Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode, "
					+ " total amount,D20rate,d40rate,d45rate,m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo from fn_freight_report_df('"+vessel+"','"+voyage+"','"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"','"+sector+"','"+quotationtype+"') where VOYAGE_ID is not null";
			
			} else {

				Query = "select VOYAGE_ID VOYAGE,SIMCOMPANYNAME(MLO) mloshortname,POL,POD,sector,null_or_empty(INVOICE_NO,'-') invoice,TO_CHAR(INVOICE_DT,'DD/MM/YYYY') INVOICEDT,quotationno quotationNo,quotation_type quotationtype,get_payer_shortname(quotpayer) payerCode, "
						+ " total amount,D20rate,d40rate,d45rate,m20rate,m40rate,m45rate,r20rate,r40rate,ri20rate,ri40rate,oog20rate,oog40rate,flexid20 flexi20rate,flexid40 flexi40rate,TO_CHAR(valid_from,'DD/MM/YYYY') validFrom,TO_CHAR(valid_till,'DD/MM/YYYY') validTo from fn_freight_report_df('"+vessel+"','"+voyage+"','"+mlo+"','"+pol+"','"+pod+"','"+validFrom+"','"+validTo+"','"+sector+"','"+quotationtype+"') where VOYAGE_ID is not null";
					
			}
			
			String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("Query Start "+timeStamp);
			
			System.out.print(Query);
			
			lFreightReportBean = jdbcTemplate.query(Query + " order by voyage_id,mloshortname ",
					new BeanPropertyRowMapper<>(FreightReportBean.class));
			
			timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("Query End "+timeStamp);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return lFreightReportBean;
	}

	@Override
	public ChartBean getVoyageListMultiselect(String vesselCode) {
		ChartBean chartBean = new ChartBean();
		List<CommonUtilityBean> voyageList = new ArrayList<>();
		List<String> chartLabel = new ArrayList<>();
		String voyageId = "";
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			String Query = "";
			if(vesselCode != null && !vesselCode.isEmpty()) {
			
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
				Query = " SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname "
						+ " FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and "
						+ " vessel_id in ("+vesselCode+")   AND voyage_id is not null  ORDER BY voyage_id ";
				
				
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
				if (userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E743") || userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347") ||  userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E829") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416") || userDetails.getUserId().equalsIgnoreCase("E980") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245") || userDetails.getUserId().equalsIgnoreCase("E1452") ||userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1144") || userDetails.getUserId().equalsIgnoreCase("E1352") || userDetails.getUserId().equalsIgnoreCase("E1401")) {
					
					Query ="SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr ,vm.vessel_name as vesselname "
							+ " FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id "
							+ " inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and  vessel_id in ("+vesselCode+")  "
							+ " AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
							+ " join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA', 'MYPKG')) or from_port_id in (select port_code from port_master "
							+ "	where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) or "
							+ "	to_port_id in  (select port_code from port_master where port_iso_code in ('KRPUS','KRKAN','CNTAG','CNSHK','CNTAO','CNNGB','CNSHA','CNDCB','CNXMN')) "
							+ "	or (voy.vessel_id = 'NWIN') or (sector_id in ('CIX','GALEX','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','COSMOS','ADHOC','COSMOS','SMX','FMS','FAD','FAM','FAS'))  or null_or_empty(mktg_flag,'')='SIN-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id ";
				} else {
					Query = " SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname  FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id  inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and vessel_id in ("+vesselCode+") "
							+ "	AND voyage_id in (select distinct voy.voyage_id from voyage_port vp "
							+ "	join voyage voy on voy.voyage_id=vp.voyage_id where ((from_port_id in ('PSA', 'MYPKG') or to_port_id in  ('PSA','MYPKG')) or (voy.vessel_id = 'NWIN') or (sector_id in('GALEX','AES','ADHOC (SIN)','SGS'))  or null_or_empty(mktg_flag,'')='SIN-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id" ;
				}
			}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				Query = " SELECT  voyage_id AS id,  voyage_id AS text, sector_id AS sectorId,vessel_optr cvslOptr,vm.vessel_name as vesselname FROM  voyage v left join vessel_master vm on vm.vessel_code=v.vessel_id  inner join sector_master sm on sm.sector_code=v.sector_id where sm.sector_active ='Y' and  "
						+ "vessel_id in ("+vesselCode+")  AND voyage_id in (select distinct voy.voyage_id from voyage_port vp join voyage voy on voy.voyage_id=vp.voyage_id where (from_port_id in ('MYPKL','MYPKG','MYKCH','MYTPP','MYPGU') or to_port_id in  ('MYPKL','MYPKG','MYKCH','MYTPP','MYPGU')  or null_or_empty(mktg_flag,'')='PKG-MKTG' ) union select 'MISC.VOYAGES' )  ORDER BY voyage_id  ";
			}
			
			voyageList = jdbcTemplate.query(Query, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
			
			for (CommonUtilityBean voyageBean : voyageList) {

				voyageId = voyageBean.getId();
				chartLabel.add(voyageId);

			}
			chartBean.setChartLabel(chartLabel);

		}

		} catch (DataAccessException e) {
			
			e.printStackTrace();;
		}
		return chartBean;
	

}
	
}
