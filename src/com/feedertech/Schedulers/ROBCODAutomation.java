package com.feedertech.Schedulers;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.operations.loading.robCodRequestForm.RobQueryUtil;
import com.feedertech.operations.loading.robCodRequestForm.RobReportBean;
import com.feedertech.operations.loading.robCodRequestForm.RobService;

@Component("ROBCODCron")
public class ROBCODAutomation extends MailUtility {

	//////Author/////Gowtham.T/////
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;

	@Autowired
	RobService robService;
	
	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	@Value("${export.files.path.schedulers}")
	public String path;

	@Autowired
	GeneralInvoiceDao objGeneralInvoiceDao;
	
//	Integer invGenCnt =0;
	
	public void runScheduleJob() throws Exception {
		// Connection conn = null;
		
		System.out.println("ROB Invoice Automation Start-" + System.currentTimeMillis());
		List<RobReportBean> robInvoiceList =  new ArrayList<>();
		
		try {
			Integer automationOnOff = jdbcTemplate.queryForObject(	"select count(*) from exclude_voyage_inv_automation where rob_automation_status =true",new Object[] { }, Integer.class);
			
			if(automationOnOff!=null && automationOnOff>0){
				System.out.println("ROBCOD Automation ON");
				robInvoiceList = jdbcTemplate.query(RobQueryUtil.GET_PENDING_INV_ROBCOB, new BeanPropertyRowMapper<>(RobReportBean.class));
				DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");		 
				String currentdate=dateFormat.format(new Date());
				for(RobReportBean obj : robInvoiceList){
					List<GeneralInvoiceDetailBean> giDtlList=new ArrayList<>();
					////Payer mandatory along with either ROB or COD cost to be present/////
					String  payer=CommonUtil.returnEmptyForNull(obj.getPayer());
					Double  ex_rate = 1.0;
					String  payer_curr ="";
					if( (!payer.isEmpty()) &&  (obj.getCodFee()>0 || obj.getRobCost() >0) ){
						List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(RobQueryUtil.getExrate,  payer);
						for (Map<String, Object> row2 : rows2) {
							if(row2.get("round")!= null){
								ex_rate = Double.parseDouble(row2.get("round").toString());
							}
							payer_curr = row2.get("currency").toString();
							if("USD".equals(payer_curr)){
								ex_rate=1.0;	
							}
						}
						
						if(ex_rate!=0) {
							if(obj.getCodFee()>0){
								GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
								giDtlBean.setAccountHead("40050003");
								giDtlBean.setNarration("COD FEE @ USD "+obj.getCodFee()+ "for "+obj.getContainer());
								giDtlBean.setBcAmount( obj.getCodFee());
								giDtlBean.setTcAmount( obj.getCodFee()*ex_rate);
								giDtlBean.setSubAccountCode("");
								giDtlBean.setVoyageCode(obj.getVoyage());
								giDtlBean.setSectorCode(obj.getSectorId());
								giDtlBean.setVesselCode(obj.getVessel());
								findVatAccount( payer, "40050003", obj.getPol().split("-")[1], obj.getPod().split("-")[1], giDtlBean);
								giDtlList.add(giDtlBean);		
							}
							if(obj.getRobCost()>0){
								GeneralInvoiceDetailBean giDtlBean=new GeneralInvoiceDetailBean();
								giDtlBean.setAccountHead("40000028");
								giDtlBean.setNarration("ROB FEE @ USD "+obj.getRobCost()+ "for "+obj.getContainer());
								giDtlBean.setBcAmount( obj.getRobCost());
								giDtlBean.setTcAmount( obj.getRobCost()*ex_rate);
								giDtlBean.setSubAccountCode("");
								giDtlBean.setVoyageCode(obj.getVoyage());
								giDtlBean.setSectorCode(obj.getSectorId());
								giDtlBean.setVesselCode(obj.getVessel());
								findVatAccount( payer, "40050003", obj.getPol().split("-")[1], obj.getPod().split("-")[1], giDtlBean);
								giDtlList.add(giDtlBean);
							}
//							if(invGenCnt<5){
								GIGenrate(obj, currentdate,giDtlList,"M001",payer_curr, ex_rate,"A");
//							}
						}else {
							System.out.println("ROBCOD excharate is Zero"+payer);			
						}
					}
				}
				
			}else{
				System.out.println("ROBCOD Automation OFF");
			}
		} catch (Exception e) {
			System.out.println("ROBCOD Automation Exception End-" + System.currentTimeMillis());
			e.printStackTrace();
			throw e;
		}
		System.out.println("ROBCOD Automation End-" + System.currentTimeMillis());
//		invGenCnt = 0;
	}

	private void findVatAccount(String payer, String surNum, String pol, String pod, GeneralInvoiceDetailBean bean) {
		String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE, new Object[] { payer }, String.class);

		String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE, new Object[] { surNum }, String.class);

		String serviceProvided = "";

		if (pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")
				&& pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) { 
			// UAE
			// PORTS
			// check..

			serviceProvided = "domestic";

		} else {

			if ("Freight Service".equalsIgnoreCase(serviceType.trim())) {
				serviceProvided = "Both";

			} else {

				if (pod.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")
						|| pol.matches("AEJE1|AEAJM|AEJE3|AEJE4|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")) // UAE
																															// PORTS
																															// check..
					serviceProvided = "domestic";
				else
					serviceProvided = "international";
			}
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX, new Object[] { serviceType, serviceProvided, clientType });
		for (Map row : rows) {
			if (row.get("tax_type") != null) {
				bean.setVatType(row.get("tax_type").toString().trim());
				bean.setVatPerc(row.get("tax_perc").toString().trim());
				bean.setVatAccount(row.get("tax_account_id").toString().trim());
			}
		}
	}

	private void GIGenrate(RobReportBean obj, String currentdate,  List<GeneralInvoiceDetailBean> giDtlList,String userId,String currency,Double exRate,String mode) {
		try{
			String containerNo = "";
			GeneralInvoiceBean giHdrBean=new GeneralInvoiceBean();
			String[] containerwithSpace = obj.getContainer().split("\\s+");
			for(int i =0;i<containerwithSpace.length;i++){
				if(containerNo!=null && containerNo.isEmpty()){
					String[] containerwithcomma = obj.getContainer().split(",");
					for(int j =0;j<containerwithcomma.length;j++){
						if(!containerwithcomma[j].replaceAll("\\s+", "").isEmpty()){
							containerNo = containerwithcomma[j].replaceAll("\\s+", "");	
							break;
						}
					}
				}else{
					break;
				}
			}
			
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList("select bl_no,fpod from slot_msg_dtl sd inner join singleinvoice_bl_dtl  sbd on sbd.invoice_no = sd. status  inner join slot_msg_hdr sh on sh.slot_msg_id=sd.slot_msg_id  where voyage_no='"+obj.getVoyage()+"' and pol='"+obj.getPol().split("-")[1]+"' and container_no  like '%"+containerNo+"%'", new Object[] { });
			
	//		List<Map<String, Object>> rows = jdbcTemplate.queryForList("select (case when (select count(*) from slot_msg_dtl smd join slot_msg_hdr smh using(slot_msg_id)  where smh.voyage_no='"+obj.getVoyage()+"' and smd.mlo_code='"+obj.getMlo()+"' and smh.port='"+obj.getPol().split("-")[1]+"'  and smd.container_no  like '%"+containerNo+"%' )=1 then bl_no else '' end) as bl_no,fpod from bill_of_lading_hdr  where loading_no in (select loading_id from loading_summary where voyage_id ='"+obj.getVoyage()+"' and mlo='"+obj.getMlo()+"' and pol  ='"+obj.getPol().split("-")[1]+"'  )" , new Object[] { });
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("select bl_no,fpod from bill_of_lading_hdr  where loading_no in (select loading_id from loading_summary where voyage_id ='"+obj.getVoyage()+"' and mlo='"+obj.getMlo()+"' and pol  ='"+obj.getPol().split("-")[1]+"' and special like '%ROB%' )" , new Object[] { });
			for (Map row : rows) {
				if (row.get("bl_no") != null && row.get("fpod")!=null) {
					giHdrBean.setBl(row.get("bl_no").toString().trim());
					giHdrBean.setFpod(row.get("fpod").toString().trim());
				}
			}
			String  payerAcctHead = getAccountHead(obj.getPayer());
			giHdrBean.setBlRelated("");
			giHdrBean.setInvoiceDate(currentdate);
			giHdrBean.setQuotationNumber("NIL");
			giHdrBean.setCustomerName(obj.getMlo());
			giHdrBean.setSubject("ROB/COD FEE - "+obj.getContainer());
			giHdrBean.setCurrencyName(currency);
			giHdrBean.setExchangeRate(exRate+"");			
			giHdrBean.setVoyage(obj.getVoyage());
			giHdrBean.setServiceName(obj.getSectorId());		 
			giHdrBean.setMloName(payerAcctHead);
			giHdrBean.setVesselName(obj.getVessel());
			giHdrBean.setPol(obj.getPol().split("-")[1]); 
			giHdrBean.setPod(obj.getPod().split("-")[1]);
			giHdrBean.setUnit20(obj.getUnit20()); 
			giHdrBean.setUnit40(obj.getUnit40());
//			String companyCode = "";
//			List<Map<String, Object>> rowDtl = jdbcTemplate.queryForList(InvoiceGenerateQuery.getcompanycode_by_voyage, obj.getVoyage());
//			for (Map<String, Object> rowd : rowDtl) {
//				companyCode = rowd.get("company_wise").toString();
//			}
			if("CSC".equals(obj.getSectorId()) ){
				giHdrBean.setCompanyCode("C0028");
			}else{
				giHdrBean.setCompanyCode("C0001");				
			}
			giHdrBean.setGIDtl(giDtlList);
//			if(giHdrBean.getBl() !=null && !giHdrBean.getBl().isEmpty()){
				GeneralInvoiceResultBean rsbean = objGeneralInvoiceDao.saveGeneralInvoice(giHdrBean,userId,mode);
				robService.update_robInvoice(obj.getRobCode(), rsbean.getCode());
//				invGenCnt++;
//				System.out.println("invoiced");
//			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String getAccountHead(String payerid) {
		String accountHead = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.getAccount, payerid);

			for (Map<String, Object> row : rows) {
				accountHead = row.get("ACCT_HEAD_CODE").toString();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return accountHead;
	}
	
}
