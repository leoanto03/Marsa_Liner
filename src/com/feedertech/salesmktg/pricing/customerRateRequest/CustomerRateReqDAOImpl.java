package com.feedertech.salesmktg.pricing.customerRateRequest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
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
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.salesmktg.pricing.transcustomerRateRequest.TransCustomerRateReqQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationChargesBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationPortPairBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationResultBean;
import com.google.gson.Gson;

@Repository
public class CustomerRateReqDAOImpl implements CustomerRateReqDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CustomerRateReqDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	// Save Quotation
	@Override
	public List<String> getTradeTeamData() {
		List<String> list = new ArrayList<>();
		try {
		      String  tradeteam="E151,E268,E458,E459,M001,M012,E527,E640,E1447,E464,E825,E883,E894,E895,E907,E931,E1026,E990,E1081,E1083,E1086,E1093,E1098,E1099,E1431,E1138,E1139,E1156,E1196,E1197,E1227,E1230,E1276,E1299,E1313,E1339,E1434,E1342,E1373,E1382,E1384,E1405,E1444,E1459,M011,M019";//"E460,E469,E459,E468,E458,E151,E218,E470";			  
			  list = new ArrayList<>(Arrays.asList(tradeteam.split(",")));
			 
			  
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<CommonUtilityBean>  getQuotType(){
		List<CommonUtilityBean> lCommonUtilityBean=new ArrayList<>();
		try {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isagent=userDetails.isAgent();
		String query=CustomerRateReqQueryUtil.GET_QUOT_TYPE;
		if(isagent){
			query=query+" where upper(quot_type) in ('ONGOING','ONEOFF') ";
		}else {
			query=query+" where quot_type in ('Tender','Contract','OnGoing','OneOff') ";
		}
		lCommonUtilityBean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}
	
	
	@Override
	public List<String> getDubaiTeamData() {
		List<String> list = new ArrayList<>();
		try {
		      String  tradeteam="M011,E461,E640,E224,E111,M012,E478,M001,E276,E557,E640,E1447,E464,E760,E792,E807,E812,E825,E883,E894,E895,E907,E931,E1026,E990,E1081,E1083,E1086,E1093,E1098,E1099,E1431,E1138,E1139,E1156,E1196,E1197,E1227,E1230,E1276,E1299,E1313,E1339,E1434,E1342,E1358,E1373,E1382,E1384,E1405,E1459,M019";			  
			  list = new ArrayList<>(Arrays.asList(tradeteam.split(",")));
			 

			 
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}
	@Override
	public String getServiceCompanyCode(String service) {
		String companycode="";
		try {
		      
				
				companycode = jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.SERVICE_COMPANY, new String[]{service},String.class);

			 
		}catch(Exception e){
			e.printStackTrace();
		}
		return companycode;
	}

	@Override
	public String getCustomerRateCompCode(String rateId) {
		String companycode="";
		try {
		      
				
				companycode = jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.GET_COMPANY_SECTOR, new String[]{rateId},String.class);

			 
		}catch(Exception e){
			e.printStackTrace();
		}
		return companycode;
	}
	@Override
	public List getSector() {
		List lCommonUtilityBean = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.serviceIdandName);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("sector_code"));
				bean.setText((String) row.get("sector_code")+"-"+(String) row.get("sector_name"));
				bean.setSectorCode((String) row.get("sector_code"));
				bean.setSectorName((String) row.get("sector_name"));
				bean.setBaseCompany((String) row.get("sec_company_code"));
				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lCommonUtilityBean;
	}
	@Override
	public List<CommonUtilityBean> getPort() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<>();
		try {
		
			String query = "select port_code from port_master where port_status ='Y'"; 

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 if(isagent){
				 query= query+ " and port_code in ("+portstr+") ";
			 }
			 String companyLocation=userDetails.getCompanyCode();
			 if(!isagent && (checkData(companyLocation).equals("C0003") ||  checkData(companyLocation).equals("C0017"))){
			 	 query= query+ " and port_code in (select distinct port_id from sector_master,sector_port where sector_port.sector_id=sector_master.sector_code and  sec_company_code ='C0003') and port_status ='Y'";
			 }
			 if (userDetails.getUserId().equalsIgnoreCase("E682") || userDetails.getUserId().equalsIgnoreCase("E740") || userDetails.getUserId().equalsIgnoreCase("E824")) {
				 query= query+ "and port_code in ('MYPKL','MYPKG') ";
			 }
			 query= query+ "  order by port_code asc";
			 
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] { });

				for (Map row : rows) {
					CommonUtilityBean bean=new CommonUtilityBean();
				 
					bean.setId(String.valueOf(row.get("port_code")));
					bean.setText(String.valueOf(row.get("port_code")));
					bean.setPortCode(String.valueOf(row.get("port_code")));
					lCommonUtilityBean.add(bean);
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}

	@Override
	public List getServicePort(String service) {
		List lQuotationBean = new ArrayList();
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 
			 
			 
			if (service.equals("ALL")  || service.contains("ADHOC")) {
				String query =QuotationQueryUtil.ports;
				 if(isagent){
					 query= query+ " and port_code in ("+portstr+")";
				 }  
				 
				 String companyLocation=userDetails.getCompanyCode();
				 if(!isagent && (checkData(companyLocation).equals("C0003") ||  checkData(companyLocation).equals("C0017"))){
				 	 query= query+ " and port_code in (select distinct port_id from sector_master,sector_port where sector_port.sector_id=sector_master.sector_code and  sec_company_code ='C0003')";
				 }
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

				for (Map row : rows) {
					QuotationBean bean = new QuotationBean();
					bean.setId((String) row.get("port_code"));
					bean.setText((String) row.get("port_code"));
					bean.setPortCode((String) row.get("port_code"));
					lQuotationBean.add(bean);

				}
			} else {
				String query =QuotationQueryUtil.portPairQuery;
				 if(isagent){
					 query= query+ " and port_id in ("+portstr+")";
				 }  
				 String companyLocation=userDetails.getCompanyCode();
				 if(!isagent && (checkData(companyLocation).equals("C0003") ||  checkData(companyLocation).equals("C0017"))){
				 	 query= query+ " and port_id in (select distinct port_id from sector_master,sector_port where sector_port.sector_id=sector_master.sector_code and  sec_company_code ='C0003')";
				 }
				 query= query+ " order by sl_no asc";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] { service });
				
				for (Map row : rows) {
					QuotationBean bean = new QuotationBean();
					bean.setId((String) row.get("port_id"));
					bean.setText((String) row.get("port_id"));
					bean.setPortCode((String) row.get("port_id"));
					lQuotationBean.add(bean);

				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}
	private List<QuotationFileBean> fetchFileName(String quotationNo,String originQuotation) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+quotationNo;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	System.out.println(fileEntry.getName());
			        	
			        	String originfilepath = ConfigurationProps.quotationFilesPath+"/"+originQuotation;
						String path = originfilepath+"/"+ fileEntry.getName();

						File checkfile = new File(originfilepath);
						if (!checkfile.exists())
							checkfile.mkdir();

					 
						FileInputStream is = new FileInputStream(filepath+"/"+ fileEntry.getName());

						
						FileOutputStream fos = new FileOutputStream(path);
						
						            byte[] buffer = new byte[1024];
						
						            int length;						
						            while ((length = is.read(buffer)) > 0) {
						
						            	fos.write(buffer, 0, length);
						
						            }

						
						jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { originQuotation, fileEntry.getName(),originfilepath });
						 
			           
			        }
			    }
		}
			 
			
 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	
	
	@Override
	public List<CommonUtilityBean> getPodPorts(String service, String pol) {

	  

	    List<CommonUtilityBean> list = new ArrayList<>();

	    String sql =
	            "SELECT DISTINCT sp.sl_no, sp.port_id " +
	            "FROM sector_port sp " +
	            "WHERE sp.sector_id = ? " +
	            "AND sp.sl_no > ( " +
	            "   SELECT sl_no " +
	            "   FROM sector_port " +
	            "   WHERE sector_id = ? " +
	            "   AND port_id = ? " +
	            ") " +
	            "ORDER BY sp.sl_no ASC";

	    List<Map<String, Object>> rows = jdbcTemplate.queryForList(
	            sql,
	            new Object[] { service, service, pol }
	    );

	    for (Map<String, Object> row : rows) {

	        CommonUtilityBean bean = new CommonUtilityBean();

	        bean.setId(row.get("port_id").toString());
	        bean.setText(row.get("port_id").toString());

	        list.add(bean);
	    }

	    return list;
	}
	
	
	@Override
	@Transactional
	public synchronized List<QuotationBean> saveQuotationHeader(QuotationBean lQuotationBean) throws Exception {

		String quotationNo = generateQuotationNo();
		System.out.println("--------------" + quotationNo);
		List<QuotationBean> list = new ArrayList<>();
		try {
			String issueDate = lQuotationBean.getDataOfIssue();
			String mloId = lQuotationBean.getMloCode();
			String remarks = lQuotationBean.getRemarks();
			String currencyCode = checkData(lQuotationBean.getCurrencyCode());
			if(currencyCode==null || currencyCode.isEmpty() || currencyCode=="") {
				currencyCode="USD";
			}
			String exchangeRate = lQuotationBean.getExchangeRate();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String vessel = lQuotationBean.getVessel();
			String voyage = lQuotationBean.getVoyage();
			String quotationType = lQuotationBean.getQuotationType();
			String oldQuotationNo = lQuotationBean.getOldQuotationNo();
			lQuotationBean.setQuotationNo(quotationNo);
			String allinrate = lQuotationBean.isAllinrate() ? "Y" : "N";
			String issprivate = lQuotationBean.isIsprivate() ? "Y" : "N";
			//String prmoc = lQuotationBean.isPrmoc() ? "Y" : "N";	

			String subslot = lQuotationBean.getSubslot();
			double tendorshare=getDoubleData(lQuotationBean.getTendershare());
			double teus=getDoubleData(lQuotationBean.getTeus());
			int projVolume = checkIntegerData(lQuotationBean.getProjVolume());
			String containertype=lQuotationBean.getContainerType();
			String containertypeBilling=lQuotationBean.getContainerTypeBilling();
			String woNo =lQuotationBean.getWoNo();
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());
			int id=checkQuoExists(quotationNo);
			if(id>0){
				  saveQuotationHeader(lQuotationBean);
			}
			if(!checkData(quotationType).equals("ONEOFF")){
				vessel="";
				voyage="";
				teus=0;
				projVolume=0;
			}
			if(!checkData(quotationType).equals("TENDER")){
				tendorshare=0;
			}
			jdbcTemplate.update(QuotationQueryUtil.insertQuotationcurrQuery, new Object[] { quotationNo, strDate, mloId, remarks, currencyCode, 1, userId,
					"Y", vessel, voyage, quotationType, oldQuotationNo, allinrate,issprivate,tendorshare,containertype ,containertypeBilling,subslot,teus,false,woNo,lQuotationBean.getCustomerapprovedate(),projVolume});

			
			remarks = " <> C.D:" + strDate + " C.B:" + userId;

			List<QuotationPortPairBean> listport = saveQuotationPortPair(lQuotationBean, quotationNo, remarks);


	 

			String json = new Gson().toJson(listport);

			lQuotationBean.setPortPair(json);
			fetchFileName(oldQuotationNo,quotationNo);
			UserLog userLog = userlogDao.userLogForInsert(lQuotationBean, quotationNo, userId);
			auditLogDao.auditLogForInsert(lQuotationBean, userLog, null);

			String checkrateCom="";
			/*if(userDetails.getCompanyCode().equals("C0001")){
				checkrateCom= rateQuotCom(quotationNo); 
			}else if(userDetails.getCompanyCode().equals("C0003")){
				checkrateCom= rateQuotComSin(quotationNo); 
			}*/
			System.out.println(checkrateCom);
			lQuotationBean.setCompareRQ(checkrateCom);
			lQuotationBean.setQuotationNo(quotationNo);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lQuotationBean);
		return list;
	}
	
	public int checkIntegerData(String value) {
		int val=0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 :Integer.parseInt(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	@Override
	public String saveQuotationHeaderBulk(QuotationResultBean lQuotationBean) {
		String alertmsg = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String oldquotation = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			for (QuotationBean bean : lQuotationBean.getlQuotationBean()) {
				String quotationNo = generateReqNo();
				oldquotation = bean.getQuotationNo();
				SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
				String strDate = sm.format(new Date());
				String remarks = "<>C.D:" + strDate + "C.B:" + userId;
				jdbcTemplate.update(CustomerRateReqQueryUtil.BULK_NEW_CREAT_QUOT, new Object[] { quotationNo,remarks, userId, bean.getQuotationNo() });
				jdbcTemplate.update(CustomerRateReqQueryUtil.BULK_NEW_CREAT_QUOT_PORT_PAIR,
						new Object[] { quotationNo, bean.getStartDate(), bean.getEndDate(), bean.getQuotationNo() });
				jdbcTemplate.update(CustomerRateReqQueryUtil.BULK_NEW_CREAT_QUOT_CHARGE,
						new Object[] { quotationNo, bean.getQuotationNo() });

				alertmsg = alertmsg + "<li> Created new quotation " + quotationNo + " for " + bean.getQuotationNo() + "</li>";
			}

		} catch (Exception e) {
			e.printStackTrace();
			alertmsg = alertmsg + "<li> Unable create quotation " + oldquotation + "</li>";

		}
		return alertmsg;
	}

	public List<QuotationPortPairBean> saveQuotationPortPair(QuotationBean lQuotationBean, String quotationNo, String remarks) throws Exception  {
		List<QuotationPortPairBean> list = new ArrayList<>();
		try {
			ArrayList tableData = lQuotationBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				QuotationPortPairBean portpair = new QuotationPortPairBean();
				
				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");

					List<QuotationChargesBean> chargelist = new ArrayList<>();

					boolean flag = insertQuotationCharges(quotationNo, k + 1, handsonData, 1, chargelist,objchargesDetails);

					 
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();
					String isTrans =(Boolean) objchargesDetails.get("trans")? "Y" : "N";
					String location = userDetails.getCompanyCode();
					  if(!location.equals("C0001") && lQuotationBean.getQuotationType().equals("ONGOING")){
				 	blockOldQuotation(checkData((String) objchargesDetails.get("validFrom")),
				 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
				 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
				 					checkData((String) objchargesDetails.get("pod")),checkData((String) objchargesDetails.get("payerCode"))
				 			,lQuotationBean.getMloCode(),lQuotationBean.getQuotationType(),lQuotationBean.getQuotationNo(),
				 			lQuotationBean.getVessel(),lQuotationBean.getVoyage(),(String) objchargesDetails.get("sectorCode"),
				 			checkData((String) objchargesDetails.get("validFrom")),
				 			checkData((String) objchargesDetails.get("validTill")),isTrans);
					}

					
					insertQuotationPortPair(objchargesDetails, quotationNo, k + 1, remarks, portpair);
					
					
				 	jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_QUOTATION_PORT, new Object[] { quotationNo,userId,
							lQuotationBean.getOldQuotationNo(),Integer.parseInt(checkData(String.valueOf(objchargesDetails.get("qpp_id")))  )});
					 
				 	
				
				 
					portpair.setCharges(chargelist);
					list.add(portpair);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e; 
		}
		return list;
	}
	

private void blockOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
		String mlo,String quotationType,String quotationno,String vessel,String voyage,String sector,String validfrom,String validtill,String isTrans)
{
	try{
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String strDate = sm.format(new Date());
		remarks = " <> M.D:" + strDate + " M.B:" + userId  +" Auto Deactivated";
//valid_from,remarks, 
		String wherecondition="";
		wherecondition=" AND (is_private is null or is_private ='' or is_private ='N')";
		if(quotationType.equals("ONEOFF")){
			wherecondition=" AND quotation.voyage='"+voyage+"'";
		}else if(!quotationType.equals("ONGOING")){
			wherecondition=" AND quotation_port_pair.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validfrom).isEmpty()){
			subValidTo=validtill;
		}
		
		wherecondition =wherecondition + ") ";
		
		
		jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_PREVIOUS_QUOTATION +wherecondition, new Object[] {quotationno,remarks , sector, pol,
				pod, shipperId, mlo, quotationType, quotationno,subValidFrom,subValidTo ,isTrans });
		
	}catch(Exception e){
		e.printStackTrace();
	}
 
}
@Override
public String SINOldQuotation(String quotation ,int qppid)
{
	String result="";
	try{
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		 

String query ="select cust_rate_req_port_pair.terms_of_shipment,cust_rate_req_port_pair.sector,pol,pod,cust_rate_req_port_pair.shipper_id,mlo_id,"
		+ " quotation_type,voyage,vessel,"+
" to_char(valid_from,'dd-mm-yyyy') valid_from,to_char(valid_till,'dd-mm-yyyy') valid_till,is_trans from cust_rate_req,cust_rate_req_port_pair"+ 
" where cust_rate_req.quotation_no=cust_rate_req_port_pair.quotation_no and cust_rate_req_port_pair.quotation_no=?";
if(qppid>0){
	query=query+" and cust_rate_req_port_pair.qpp_id="+qppid;
}
List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query , new Object[] {quotation});
for (Map row1 : rows1) { 
	String quotationType=checkData(String.valueOf(row1.get("quotation_type")));
	String validfrom=checkData(String.valueOf(row1.get("valid_from")));
	String validtill=checkData(String.valueOf(row1.get("valid_till")));
	String voyage=checkData(String.valueOf(row1.get("voyage")));
	String shipment=checkData(String.valueOf(row1.get("terms_of_shipment")));
	String shipperId=checkData(String.valueOf(row1.get("shipper_id")));
	String pod=checkData(String.valueOf(row1.get("pod")));
	String pol=checkData(String.valueOf(row1.get("pol")));
	String mlo=checkData(String.valueOf(row1.get("mlo_id")));
	String trans=checkData(String.valueOf(row1.get("is_trans")));
	String sallinrate="N";
	String sector=checkData(String.valueOf(row1.get("sector")));
	String wherecondition="";
	wherecondition=" AND (is_private is null or is_private ='' or is_private ='N')";
	if(quotationType.equals("ONEOFF")){
		wherecondition=" AND quotation.voyage='"+voyage+"'";
	}else if(!quotationType.equals("ONGOING")){
		wherecondition=" AND quotation_port_pair.terms_of_shipment='"+shipment+"'"   ;
	}
	String subValidTo=null,subValidFrom=null;
	if(!checkData(validfrom).isEmpty()){
		subValidFrom=validfrom;
	}
	if(!checkData(validfrom).isEmpty()){
		subValidTo=validtill;
	}
	
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.QUOTATION_VALIDITY_SIN +wherecondition , new Object[] {  sector, pol,
				pod, shipperId, mlo, quotationType, subValidFrom,subValidTo,trans, sallinrate  });
		if(rows.size()>0){
			for (Map row : rows) { 
				result = row.get("quotation_no")+" Valid Quotation is Available for ( Valid From: " +row.get("valid_from")+ "- Valid Till:"+row.get("valid_till") +") for customer "+row.get("customer")+" .Kindly amend validity date for or deactivate this quotation";
			}
		}else{
			result="";
		}

}
		 
	}catch(Exception e){
		e.printStackTrace();
	}
	
	return result;
 
}
	private void insertQuotationPortPair(HashMap quotationDetail, String quotationNo, int qppId, String remarks, QuotationPortPairBean portpair) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			String updatedhistory = checkData(String.valueOf(quotationDetail.get("updatedhistory")));
			if (!checkData(remarks).isEmpty()) {
				remarks = remarks + "  V.F: " + checkData(String.valueOf(quotationDetail.get("subValidfrom"))) + " V.T: " + checkData(String.valueOf(quotationDetail.get("subValidTo")))
						+ "  ";
			}
			portpair=new QuotationPortPairBean();
			String subValidTo=null,subValidFrom=null;
			if(!checkData((String) quotationDetail.get("validFrom")).isEmpty()){
				subValidFrom=(String) quotationDetail.get("validFrom");
			}
			if(!checkData((String) quotationDetail.get("validTill")).isEmpty()){
				subValidTo=(String) quotationDetail.get("validTill");
			}
			String isTrans =(Boolean) quotationDetail.get("trans")? "Y" : "N";
			jdbcTemplate.update(QuotationQueryUtil.insertQuotationPortPair, new Object[] { qppId, quotationNo, 0,
					(String) quotationDetail.get("pol"), (String) quotationDetail.get("pod"), null, (String) quotationDetail.get("sectorCode"), "SOC",
					subValidFrom,subValidTo, (String) quotationDetail.get("payerCode"),
					(String) quotationDetail.get("termsofshipment"), null,
					checkData(String.valueOf(quotationDetail.get("remarks"))) + " " + checkData(updatedhistory) + " " + checkData(remarks),
					getDoubleData(checkDoubleData(String.valueOf(quotationDetail.get("slotloss")))),checkData(String.valueOf(quotationDetail.get("phcpayer")))
					,checkData(String.valueOf(quotationDetail.get("thcjeapayer"))),
					checkData(String.valueOf(quotationDetail.get("thcuqrpayer"))),null,
					getDoubleData(String.valueOf(quotationDetail.get("qty1"))),
					getDoubleData(String.valueOf(quotationDetail.get("qty2"))),
					getDoubleData(String.valueOf(quotationDetail.get("qty3"))),
					getDoubleData(String.valueOf(quotationDetail.get("rate1"))),
					getDoubleData(String.valueOf(quotationDetail.get("rate2"))),
					getDoubleData(String.valueOf(quotationDetail.get("rate3"))),isTrans,checkData(String.valueOf(quotationDetail.get("pricingremarks"))),
					checkData(String.valueOf(quotationDetail.get("mtmonitoring"))),checkData(String.valueOf(quotationDetail.get("ipapayer")))});

			portpair.setQppId(qppId);
			portpair.setPol((String) quotationDetail.get("pol"));
			portpair.setPod((String) quotationDetail.get("pod"));
			portpair.setService((String) quotationDetail.get("service"));
			portpair.setSubValidfrom((String) quotationDetail.get("subValidfrom"));
			portpair.setSubValidTo((String) quotationDetail.get("subValidTo"));
			portpair.setPayer((String) quotationDetail.get("payer"));
			portpair.setShipment((String) quotationDetail.get("termsofshipment"));
			portpair.setPhcpayer((String) quotationDetail.get("phcpayer"));
			portpair.setThcjeapayer((String) quotationDetail.get("thcjeapayer"));
			portpair.setThcuqrpayer((String) quotationDetail.get("thcuqrpayer"));
			portpair.setQty1(getDoubleData(String.valueOf(quotationDetail.get("qty1"))));
			portpair.setQty2(getDoubleData(String.valueOf(quotationDetail.get("qty2"))));
			portpair.setQty3(getDoubleData(String.valueOf(quotationDetail.get("qty3"))));
			portpair.setRate1(getDoubleData(String.valueOf(quotationDetail.get("rate1"))));
			portpair.setRate2(getDoubleData(String.valueOf(quotationDetail.get("rate2"))));
			portpair.setRate3(getDoubleData(String.valueOf(quotationDetail.get("rate3"))));
			portpair.setPricingremarks(String.valueOf(quotationDetail.get("pricingremarks")));
			portpair.setTrans((Boolean) quotationDetail.get("trans"));
			UserLog userLog = userlogDao.userLogForInsert(portpair, quotationNo, userId);
			auditLogDao.auditLogForInsert(portpair, userLog, null);
			
		 
		} catch (Exception e) {
			e.printStackTrace();
			throw e ;
		}
	}
	private boolean insertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId,
			List<QuotationChargesBean> chargelist, HashMap quotationDetail) throws Exception  {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {
				QuotationChargesBean bean = new QuotationChargesBean();
				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findSurchargeCode(checkData(surName));

				if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {

					double quantityValue_M20 =getDoubleData(checkDoubleData(String.valueOf(handMap.get("M20"))));
					double quantityValue_M40 =getDoubleData(checkDoubleData(String.valueOf(handMap.get("M40"))));
					double quantityValue_M45 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("M45"))));
					double quantityValue_D20 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("D20"))));
					double quantityValue_D40 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("D40"))));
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
							
							String bafPolChk=(String) quotationDetail.get("pol");
							String bafPodChk=(String) quotationDetail.get("pod");
							
							if( surchargeCode.equalsIgnoreCase("SC0011") 
//									&& 								(	( (bafPolChk.contains("JEA") && bafPodChk.matches("AESHJ|AEKHL|AEAJM|AEQIW") ) || (bafPolChk.matches("AESHJ|AEKHL|AEAJM|AEQIW") && bafPodChk.contains("JEA") ) ) ||
//									( (bafPolChk.matches("AEKHL") && bafPodChk.matches("AEAJM") ) || (bafPolChk.matches("AEAJM") && bafPodChk.matches("AEKHL") ) )  || 
//									(  (bafPolChk.matches("AEKHL") && bafPodChk.matches("AESHJ") ) || (bafPolChk.matches("AESHJ") && bafPodChk.matches("AEKHL") ) )
//									 )
									 ){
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

						jdbcTemplate.update(QuotationQueryUtil.insertQuotationChargesQuery_New, new Object[] { quotationNumber, qppId, surchargeCode,
								quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
								quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20,
								quantityValue_RI40, qppId, nilvalue });

						bean.setType(surchargeCode);
						bean.setD20(quantityValue_D20);
						bean.setD40(quantityValue_D40);
						bean.setD45(quantityValue_D45);
						bean.setM20(quantityValue_M20);
						bean.setM40(quantityValue_M40);
						bean.setM45(quantityValue_M45);
						bean.setNilValue(nilvalue);
						chargelist.add(bean);
						UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
						String userId = userDetails.getUserId();
						
						UserLog userLog = userlogDao.userLogForInsert(bean, quotationNumber, userId);
						auditLogDao.auditLogForInsert(bean, userLog, null);
					 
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

	private void insertQuotationPortPair(HashMap quotationDetail, String quotationNo, int qppId) {

		String validFromDate = null;

		try {

			jdbcTemplate.update(
					QuotationQueryUtil.insertQuotationPortPair,
					new Object[] { qppId, quotationNo, 1, (String) quotationDetail.get("pol"), (String) quotationDetail.get("pod"),
							(String) quotationDetail.get("pot"), (String) quotationDetail.get("service"), "SOC",
							(String) quotationDetail.get("subValidfrom"), (String) quotationDetail.get("subValidTo"), });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public void insertMailLog(String mailsubject,String emailfrom,String emailto) {
 
		try {
			 
			jdbcTemplate.update(
					CustomerRateReqQueryUtil.INSERT_MAIL_LOG,
					new Object[] {mailsubject,emailfrom,emailto,'N'});

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	


	@Override
	public boolean updateCustomerQy(QuotationBean bean) {

		boolean result = false;

		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_QUOTATION, new Object[] { bean.getQuotationNo(),userId, bean.getOldQuotationNo() });
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public String checkDoubleData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;
		} catch (Exception e) {

			return "0.0";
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


	private boolean insertcustomerCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId,HashMap quotationDetail) throws Exception {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {
				QuotationChargesBean bean = new QuotationChargesBean();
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

							String bafPolChk=(String) quotationDetail.get("pol");
							String bafPodChk=(String) quotationDetail.get("pod");
							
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

						jdbcTemplate.update(CustomerRateReqQueryUtil.insertQuotationChargesQuery_New, new Object[] { quotationNumber, qppId,
								surchargeCode, quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40,
								quantityValue_D45, quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40,
								quantityValue_RI20, quantityValue_RI40, qppId, nilvalue });
						CustomerRateReqChargesBean cbean=new CustomerRateReqChargesBean();
						cbean.setQppId(qppId);
						cbean.setQuotationNo(quotationNumber);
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
						
						UserLog userLog = userlogDao.userLogForInsert(cbean, quotationNumber, userId);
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

	private void chargesInsert(String quotationNumber, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {
			jdbcTemplate.update(QuotationQueryUtil.insertQuotationChargesQuery, new Object[] { quotationNumber, qppId, containerId, surchargeCode,
					quantityValue });

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String generateQuotationNo() {

		String quotationNoValue = "";

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}
			int id = checkQuoExists(quotationNoValue) ;
			
			if(id>0){
				generateQuotationNo();
			}
			
		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}
	public int checkQuoExists(String quotationNoValue) {
		int id = 0;
		try {
		    id = jdbcTemplate.queryForObject(QuotationQueryUtil.CHECK_QUOTATION_EXISTS,new Object[]{quotationNoValue}, Integer.class);
		   
	} catch (DataAccessException sqle) {
		//LOGGER.error("Error in searchTransQuot", sqle);
	}
		return id;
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
	// Customer rate request List

	@Override
	public List<QuotationBean> getCustomerRateReqList(int limit, int offset) {
		List<QuotationBean> lQuotationBean = new ArrayList<>();
		try {
			String query=CustomerRateReqQueryUtil.GET_CUSTOMER_RATE_REQ_LIST;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 String userId=userDetails.getUserId();
			 if(isagent){
				 query= query+ " and QPP.POL in ("+portstr+")";
				 if(userId.equals("E554") || userId.equals("E286"))
				 {
					 query= query+ " and a.created_by in ('E554','E286')";
				 }else{
					 if (userId.equalsIgnoreCase("E681")) {
						 query= query+ " and (a.created_by in ('"+userId+"') or QPP.POL in ('MYPKG','MYPKL'))";
					 } else {
						 query= query+ " and a.created_by in ('"+userId+"')";						 
					 }
				 }
			 }else if(!checkData(portstr).isEmpty()){
				 query= query+ " and QPP.POL in ("+portstr+")";
			 }
			 if(userId.equals("E171") || userId.equals("E512") || userId.equals("E511") || userId.equals("E172"))
			 {
				 query= query+ " and a.created_by in ('E171','E511','E512','E172')";
			 }
			 
			 String location=userDetails.getCompanyCode();
			 System.out.println(location);
			 if(location.equalsIgnoreCase("C0003")){
					if(!isagent){
						query = query + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1')  and (qpp.CREATED_QUOT_NO is null or qpp.CREATED_QUOT_NO='') ";
					}
		     }			 
			 if(location.equalsIgnoreCase("C0001") && !isagent){
					query = query + " AND ((sec_company_code in ('C0001','C0028','C0029')) or (QPP.SECTOR ='AGI' and get_port_iso(QPP.pol)  in ('AEJEA','LKCMB')) or null_or_empty(QPP.SECTOR)=true ) ";
			 }
				//Sector based filter for Yuvaraj & M. Shanid
				if (userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E435") || userId.equalsIgnoreCase("E899")) {
					if (userId.equalsIgnoreCase("E364") || userId.equalsIgnoreCase("E899")) {
						query = query + " AND (case when a.QUOTATION_NO like '%RRT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ','JYS','JAS') end) ";
					} else {
						query = query + " AND (case when a.QUOTATION_NO like '%RRT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ') end) ";
					}
				} else if (userId.equalsIgnoreCase("E1096")) {
					query = query + " AND (case when a.QUOTATION_NO like '%RRT%' then true else QPP.SECTOR in ('SPM','STS','ECS 1','ECS 2') end) ";					
				}
			 
			 query =query+" and null_or_empty(qs.old_quotation_no )=true order by QPP.VALID_TILL desc nulls first ) a   " + " ";
//			 System.out.println("CRR QUERY : " + query);
			 
			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(
					QuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getTransQuotList", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0224","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lQuotationBean;
	}

	// Save Customer Rate Requst

	@Override
	public List<QuotationBean> saveCustomerRateReqHeader(QuotationBean lQuotationBean) throws Exception {

		String quotationNo = generateReqNo();
		 
		List<QuotationBean> list = new ArrayList<>();
		try {
			String issueDate = lQuotationBean.getDataOfIssue();
			String mloId = lQuotationBean.getMloCode();
			String remarks = lQuotationBean.getRemarks(); 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String vessel = lQuotationBean.getVessel();
			String voyage = lQuotationBean.getVoyage();
			String currencyCode = checkData(lQuotationBean.getCurrencyCode());
			if(currencyCode==null || currencyCode.isEmpty() || currencyCode=="") {
				currencyCode="USD";
			}
			String quotationType = lQuotationBean.getQuotationType();	
			double tendorshare=getDoubleData(lQuotationBean.getTendershare());
			//String email = lQuotationBean.getCustEmailId();
			lQuotationBean.setCustEmailId(userDetails.getEmail());
			String email = userDetails.getEmail();
			String teus= lQuotationBean.getTeus();			
			int projVolume = checkIntegerData(lQuotationBean.getProjVolume());
			String subslot = lQuotationBean.getSubslot();
			int id=checkCustExists(quotationNo);
			String containertype=lQuotationBean.getContainerType();
			String refQuotationNo = lQuotationBean.getRefQuotationNo();
			String containertypeBilling=lQuotationBean.getContainerTypeBilling();
			String modeofcrr=lQuotationBean.getModeofcrr();
			System.out.println("id"+id);
			if(id>0){
				saveCustomerRateReqHeader(lQuotationBean);
			}
			if(!checkData(quotationType).equals("ONEOFF")){
				vessel="";
				voyage="";
			}
			if(!checkData(quotationType).equals("TENDER")){
				tendorshare=0;
			}
			jdbcTemplate.update(CustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ, new Object[] { quotationNo, issueDate, mloId, remarks, currencyCode, 1,
					userId, "Y", vessel, voyage, quotationType, email,tendorshare,containertype,containertypeBilling,teus,subslot,lQuotationBean.getWoNo(),projVolume,modeofcrr });
			
			if(refQuotationNo != null) {
				jdbcTemplate.update(TransCustomerRateReqQueryUtil.UPDATE_REF_CONVERTED_QUOTE, new Object[] {refQuotationNo, quotationNo});
			}

			CustRateReqHeaderBean bean =new CustRateReqHeaderBean();
			bean.setCustomer(mloId);
			bean.setQuotationType(quotationType);
			bean.setEmail(email);
			bean.setQuotation(quotationNo);
			bean.setVessel(vessel);
			bean.setVoyage(voyage);
			UserLog userLog = userlogDao.userLogForInsert(bean, quotationNo+"-INSERT", userId);
			auditLogDao.auditLogForInsert(bean, userLog, null);

			saveCustReqPortPair(lQuotationBean, quotationNo);
			String checkrateCom="";
			/*if(userDetails.getCompanyCode().equals("C0001")){
				checkrateCom= rateQuotCom(quotationNo); 
			}else if(userDetails.getCompanyCode().equals("C0003")){
				checkrateCom= rateQuotComSin(quotationNo); 
			}*/
			lQuotationBean.setCompareRQ(checkrateCom);


			lQuotationBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
			throw e;
		}
		list.add(lQuotationBean);
		return list;
	}
	@Override
	public String extendRate(QuotationBean bean) throws Exception{
		String ratereq="";
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();			
			String oldratereqNumber=bean.getQuotationNo();
			String validtill=bean.getValidTill();
			
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String strDate = sm.format(new Date());
			
			ratereq= generateReqNo();
			String quotationNo = generateQuotationNo();
			
			jdbcTemplate.update(CustomerRateReqQueryUtil.SEL_INSERT_CUST_HDR,new Object[]{ratereq,strDate,userId,oldratereqNumber});
			jdbcTemplate.update(CustomerRateReqQueryUtil.SEL_INSERT_CUST_PORT,new Object[]{ratereq,validtill,userId,oldratereqNumber});
			jdbcTemplate.update(CustomerRateReqQueryUtil.SEL_INSERT_CUST_CHARGE,new Object[]{ratereq,oldratereqNumber});
			
			jdbcTemplate.update(CustomerRateReqQueryUtil.SEL_INSERT_QUOT_HDR,new Object[]{quotationNo,strDate,userId,oldratereqNumber});
			jdbcTemplate.update(CustomerRateReqQueryUtil.SEL_INSERT_QUOT_PORT,new Object[]{quotationNo,validtill,oldratereqNumber});
			jdbcTemplate.update(CustomerRateReqQueryUtil.SEL_INSERT_QUOT_CHARGE,new Object[]{quotationNo,oldratereqNumber});
			
			
		}catch(Exception e){
			e.printStackTrace();
			throw e;
		}
		return ratereq;
	}

	@Override
	public String updateExtendCRR(QuotationResultBean lQuotationBean) {
		String alertmsg = "";
		//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String oldquotation = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			for (QuotationBean bean : lQuotationBean.getlQuotationBean()) {
				String quotationNo = generateQuotationNo();
				oldquotation = bean.getQuotationNo();
				SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
				String strDate = sm.format(new Date());
				String modified = " <> M.D:" + strDate + " M.B: " + userId;
				String updatehistorty=checkData(bean.getUpdatedhistory());
				String remarks=checkData(bean.getRemarks()) +"  " +checkData(lQuotationBean.getComments()) + ""+updatehistorty+"" +modified;
				String existingresult="";

				if(userDetails.getCompanyCode().equals("C0003")){
					existingresult=SINOldQuotation(bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate());
				}
				if(checkData(existingresult).isEmpty()){
					if(!userDetails.getCompanyCode().equals("C0003")){
						jdbcTemplate
						.update(CustomerRateReqQueryUtil.BULK_MODIFICATION, new Object[] { bean.getEndDate(),remarks , bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate()});

						System.out.println(remarks +"  " +lQuotationBean.getComments());
						/*jdbcTemplate
						.update(QuotationQueryUtil.Update_BULK_Comment, new Object[] {  lQuotationBean.getComments(), bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate()});
						 */	
						jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_REMARKS_BULK, new Object[] { remarks,userId , bean.getQuotationNo() });

					}else{
						remarks=checkData(bean.getRemarks())+" ";
						jdbcTemplate
						.update(CustomerRateReqQueryUtil.BULK_MODIFICATION_SIN, new Object[] { bean.getEndDate(),remarks, bean.getQuotationNo(), bean.getQpp_id(),bean.getEndDate()});

						jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_REMARKS_BULK_SIN, new Object[] { remarks,userId , bean.getQuotationNo() });
					}
					alertmsg = alertmsg + "<li>   Quotation " + bean.getQuotationNo() + ",POL:"+bean.getPol()+",POD:"+bean.getPod()+" valid till date changed from "+bean.getValidTill()+" to "+bean.getEndDate()+"</li>";
				} else{
					alertmsg = alertmsg + "<li> "+bean.getQuotationNo()+" :   Another Valid Quotation " + existingresult + "</li>";
				}


			}

		} catch (Exception e) {
			e.printStackTrace();
			alertmsg = alertmsg + "<li>Unable Extend quotation " + oldquotation + "</li>";
		}
		return alertmsg;
	}
	

	public String SINOldQuotation(String quotation ,int qppid,String validtill)
	{
		String result="";
		try{
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			 

	String query ="select crrp.terms_of_shipment,crrp.sector,pol,pod,crrp.shipper_id,mlo_id,quotation_type,voyage,vessel, to_char(valid_from,'dd-mm-yyyy') valid_from,to_char(valid_till,'dd-mm-yyyy') valid_till,is_trans from CUST_RATE_REQ crr,CUST_RATE_REQ_PORT_PAIR crrp where crr.quotation_no=crrp.quotation_no and crrp.quotation_no=?";
	if(qppid>0){
		query=query+" and crrp.qpp_id="+qppid;
	}
	List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query , new Object[] {quotation});
	for (Map row1 : rows1) { 
		String quotationType=checkData(String.valueOf(row1.get("quotation_type")));
		String validfrom=checkData(String.valueOf(row1.get("valid_from")));	 
		String voyage=checkData(String.valueOf(row1.get("voyage")));
		String shipment=checkData(String.valueOf(row1.get("terms_of_shipment")));
		String shipperId=checkData(String.valueOf(row1.get("shipper_id")));
		String pod=checkData(String.valueOf(row1.get("pod")));
		String pol=checkData(String.valueOf(row1.get("pol")));
		String mlo=checkData(String.valueOf(row1.get("mlo_id")));
		String trans=checkData(String.valueOf(row1.get("is_trans")));
		String sallinrate="N";
		String sector=checkData(String.valueOf(row1.get("sector")));
		String wherecondition="";
		wherecondition=" AND (is_private is null or is_private ='' or is_private ='N')";
		if(quotationType.equals("ONEOFF")){
			wherecondition=" AND cust_rate_req.voyage='"+voyage+"'";
		}else if(!quotationType.equals("ONGOING")){
			wherecondition=" AND CUST_RATE_REQ_PORT_PAIR.terms_of_shipment='"+shipment+"'"   ;
		}
		String subValidTo=null,subValidFrom=null;
		if(!checkData(validfrom).isEmpty()){
			subValidFrom=validfrom;
		}
		if(!checkData(validtill).isEmpty()){
			subValidTo=validtill;
		}
		
		wherecondition=wherecondition+" and CUST_RATE_REQ.quotation_no<>'"+quotation+"'";
		
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.QUOTATION_VALIDITY_SIN +wherecondition , new Object[] {  sector, pol,
					pod, shipperId, mlo, quotationType, subValidFrom,subValidTo,trans, sallinrate  });
			if(rows.size()>0){
				for (Map row : rows) { 
					result = row.get("quotation_no")+" is Available for ( Valid From: " +row.get("valid_from")+ "- Valid Till:"+row.get("valid_till") +") for customer "+row.get("customer")+" .Kindly amend validity date for or deactivate this CRR";
				}
			}else{
				result="";
			}

	}
			 
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return result;
	 
	}
	
	
	public void saveCustReqPortPair(QuotationBean lQuotationBean, String quotationNo) throws Exception {

		try {
			ArrayList tableData = lQuotationBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				
				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					String status=(String) objchargesDetails.get("reqStatus");
					if(status.equals("WAITING")){					
						ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
						boolean flag = insertcustomerCharges(quotationNo, k + 1, handsonData, 1,objchargesDetails); 
						/*int count=comparisionRatecustomerCharges(handsonData,String.valueOf(objchargesDetails.get("subValidfrom")),
								String.valueOf(objchargesDetails.get("subValidTo")),checkData(String.valueOf(objchargesDetails.get("pol"))),checkData(String.valueOf(objchargesDetails.get("pod"))),
								lQuotationBean.getMloCode(),checkData(String.valueOf(objchargesDetails.get("service"))));
						if(count>0){
							
							objchargesDetails.put("status", "ACCEPTED");
							objchargesDetails.put("autoapprove", "Y");
						 
						}*/
						insertCustReqPortPair(objchargesDetails, quotationNo, k + 1);
					}
				
					 

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			throw e;
		}
	}
	@Override
	public int comparisionRatecustomerCharges(List handsonData,String validFrom,String validTill,String pol,String pod,String mloid,String sector){
		int count=0;
		try{
		for (int i = 0; i < handsonData.size(); i++) {
			HashMap handMap = (HashMap) handsonData.get(i);
			String surName = (String) handMap.get("Type");
		if (!checkData(surName).isEmpty() && checkData(surName).equals("OF")) {
			double quantityValue_M20 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("M20"))));
			double quantityValue_M40 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("M40"))));
			double quantityValue_M45 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("M45"))));
			double quantityValue_D20 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("D20"))));
			double quantityValue_D40 =getDoubleData(checkDoubleData(String.valueOf(handMap.get("D40"))));
			double quantityValue_D45 = getDoubleData(checkDoubleData(String.valueOf(handMap.get("D45"))));
			String subValidTo=null,subValidFrom=null;
			if(!checkData(validFrom).isEmpty()){
				subValidFrom=validFrom;
			}
			if(!checkData(validTill).isEmpty()){
				subValidTo=validTill;
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String companycode=userDetails.getCompanyCode();//getServiceCompanyCode(sector);
			String query=CustomerRateReqQueryUtil.CHECK_RATE_REQ_COMPARISION;
			if(companycode.equals("C0001")){
				query = query +" and mlo_code='"+mloid+"'";
			}
			   count = jdbcTemplate.queryForObject(query ,
						new Object[] { subValidFrom, subValidTo,
					   quantityValue_M20, quantityValue_M20, quantityValue_M40, quantityValue_M40,quantityValue_M45,quantityValue_M45,
					   quantityValue_D20,quantityValue_D20,quantityValue_D40,quantityValue_D40,quantityValue_D45,quantityValue_D45,pol,pod },Integer.class); 
		}
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return count;
	}
	private void insertCustReqPortPair(HashMap quotationDetail, String quotationNo, int qppId) throws Exception{
 

		try {
			String remarks = "";
			remarks = remarks + "  V.F: " + (String) quotationDetail.get("subValidfrom") + " V.T: " + (String) quotationDetail.get("subValidTo")
					+ "  ";

			 
			String subValidTo=null,subValidFrom=null;
			if(!checkData((String) quotationDetail.get("subValidfrom")).isEmpty()){
				subValidFrom=(String) quotationDetail.get("subValidfrom");
			}
			if(!checkData((String) quotationDetail.get("subValidTo")).isEmpty()){
				subValidTo=(String) quotationDetail.get("subValidTo");
			}
			String isTrans =(Boolean) quotationDetail.get("trans")? "Y" : "N";
			jdbcTemplate.update(CustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ_PORTPAIR, new Object[] { qppId, quotationNo, 0,
					(String) quotationDetail.get("pol"), (String) quotationDetail.get("pod"), null, (String) quotationDetail.get("service"), "SOC",
					subValidFrom, subValidTo, (String) quotationDetail.get("payer"),
					(String) quotationDetail.get("termsofshipment"), null, checkData(String.valueOf(quotationDetail.get("remarks")))
					,checkData(String.valueOf(quotationDetail.get("status"))),checkData(String.valueOf(quotationDetail.get("phcpayer")))
					,checkData(String.valueOf(quotationDetail.get("thcqahmdpayer")))
					,checkData(String.valueOf(quotationDetail.get("thcuqrpayer")))
					,checkData(String.valueOf(quotationDetail.get("thcjeapayer"))),
					checkData(String.valueOf(quotationDetail.get("autoapprove"))),
					getDoubleData(String.valueOf(quotationDetail.get("qty1"))),
					getDoubleData(String.valueOf(quotationDetail.get("qty2"))),
					getDoubleData(String.valueOf(quotationDetail.get("qty3"))),
					getDoubleData(String.valueOf(quotationDetail.get("rate1"))),
					getDoubleData(String.valueOf(quotationDetail.get("rate2"))),
					getDoubleData(String.valueOf(quotationDetail.get("rate3"))),isTrans,String.valueOf(quotationDetail.get("pricingremarks")),String.valueOf(quotationDetail.get("ipapayer")) });
			
			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE, new Object[] { checkData(String.valueOf(quotationDetail.get("status"))), quotationNo });
			
			CustomerRateReqPortPairBean bean=new CustomerRateReqPortPairBean();
			bean.setQppId(qppId);
			bean.setQuotation(quotationNo);
			bean.setPol((String) quotationDetail.get("pol"));
			bean.setPod((String) quotationDetail.get("pod"));			
			bean.setSector((String) quotationDetail.get("service"));
			bean.setPayer((String) quotationDetail.get("payer"));
			bean.setShipmentterms((String) quotationDetail.get("termsofshipment"));
			bean.setRemarks((String) quotationDetail.get("remarks"));
			bean.setStatus((String) quotationDetail.get("status"));
			bean.setPhcpayer((String) quotationDetail.get("phcpayer"));
			bean.setThcqahmdpayer((String) quotationDetail.get("thcqahmdpayer"));
			bean.setThcuqrpayer((String) quotationDetail.get("thcuqrpayer"));
			bean.setThcjeapayer((String) quotationDetail.get("thcjeapayer"));
			bean.setAutoapprove(checkData(String.valueOf(quotationDetail.get("autoapprove"))));
			bean.setValidfrom(subValidFrom);
			bean.setValidtill(subValidTo);
			bean.setQty1(getDoubleData(String.valueOf(quotationDetail.get("qty1"))));
			bean.setQty2(getDoubleData(String.valueOf(quotationDetail.get("qty2"))));
			bean.setQty3(getDoubleData(String.valueOf(quotationDetail.get("qty3"))));
			bean.setRate1(getDoubleData(String.valueOf(quotationDetail.get("rate1"))));
			bean.setRate2(getDoubleData(String.valueOf(quotationDetail.get("rate2"))));
			bean.setRate3(getDoubleData(String.valueOf(quotationDetail.get("rate3"))));
			bean.setPricingremarks(String.valueOf(quotationDetail.get("pricingremarks")));
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			UserLog userLog = userlogDao.userLogForInsert(bean, quotationNo, userId);
			auditLogDao.auditLogForInsert(bean, userLog, null);

		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			throw e;
		}
	}

	public void updateCustReqPortPair(QuotationBean lQuotationBean, String quotationNo) {

		try {
			ArrayList tableData = lQuotationBean.getCharges();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");

				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					boolean flag = insertCustReqCharges(quotationNo, k + 1, handsonData, 1);

					if (flag) {

						updateCustReqPortPair(objchargesDetails, quotationNo, k + 1);
					}

				}
			}

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
	}

	private void updateCustReqPortPair(HashMap quotationDetail, String quotationNo, int qppId) {

		String validFromDate = null;

		try {

			jdbcTemplate.update(
					CustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ_PORTPAIR,
					new Object[] { qppId, quotationNo, 1, (String) quotationDetail.get("pol"), (String) quotationDetail.get("pod"),
							(String) quotationDetail.get("pot"), (String) quotationDetail.get("service"), "SOC",
							(String) quotationDetail.get("subValidfrom"), (String) quotationDetail.get("subValidTo") });

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
	}

	private boolean insertCustReqCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) {
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");
				surchargeCode = findCustSurchargeCode(surName);
				double quantityValue = 0.0;
				if (surName != null && !surchargeCode.isEmpty()) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CONTAINER_TYPES);
					for (Map row : rows) {

						quantityValue = (Integer) handMap.get(row.get("container_type"));

						if ((quantityValue != 0.0)) {
							String containerId = String.valueOf(row.get("container_type_id"));
							flag = true;
							custReqchargesInsert(quotationNumber, surchargeCode, containerId, quantityValue, qppId, transId);
						}

					}
				}

			}

		} catch (Exception se) {
			TransModuleMailFormat.sendErrorMailCRR(se.getMessage());
			se.printStackTrace();
		}
		return flag;
	}

	private String findCustSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_SURCHARGE_CODE, new Object[] { containerKey });

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
		return surchargeCode;
	}

	private void custReqchargesInsert(String quotationNumber, String surchargeCode, String containerId, double quantityValue, int qppId, int transId) {

		try {
			jdbcTemplate.update(CustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ_CHARGES, new Object[] { quotationNumber, qppId, containerId,
					surchargeCode, quantityValue });

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
	}

	public String generateReqNo() {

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

	// View Cust rate request Summary

	@Override
	public List<QuotationBean> getQuotationSummary(String quotation) {
		List<QuotationBean> list = new ArrayList<>();
		QuotationBean lQuotationBean = new QuotationBean();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CUST_RATE_REQ_HEADER, new Object[] { quotation });

			for (Map row : rows) {
				lQuotationBean.setQuotationNo(quotation);
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lQuotationBean.setMloName(checkData((String) row.get("mlo_short_name")) + "-" + checkData((String) row.get("mlo_name")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setMloCode(checkData((String) row.get("mlo_code")));
				lQuotationBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lQuotationBean.setExchangeRate(checkData((String) row.get("RATE")));
				lQuotationBean.setPayerCode(checkData((String) row.get("payer")));
				lQuotationBean.setAddress(checkData((String) row.get("mloaddress")));
				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lQuotationBean.setVessel(checkData((String) row.get("vessel")));
				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));
				lQuotationBean.setMlo(checkData((String) row.get("mlo_code")));
				lQuotationBean.setCreatedby(checkData((String) row.get("CREATED_BY")));
				lQuotationBean.setCreateddt(checkData((String) row.get("CREATED_DT")));
				lQuotationBean.setModifiedby(checkData((String) row.get("MODIFIED_BY")));
				lQuotationBean.setModifieddt(checkData((String) row.get("MODIFIED_DT")));
				lQuotationBean.setCustEmailId(checkData((String) row.get("EMAIL_ID")));
				lQuotationBean.setReqStatus(checkData((String) row.get("EMAIL_ID")));
				lQuotationBean.setTendershare(checkData(String.valueOf(row.get("tendor_share"))));
				lQuotationBean.setTeus(checkData(String.valueOf(row.get("crr_teus"))));
				lQuotationBean.setProjVolume(checkData(String.valueOf(row.get("crr_proj_volume"))));
				lQuotationBean.setContainerType(checkData(String.valueOf(row.get("container_type"))));
				lQuotationBean.setContainerTypeBilling(checkData(String.valueOf(row.get("container_type_billing"))));
				lQuotationBean.setSubslot(checkData((String) row.get("sub_slot")));
				lQuotationBean.setSlotname(checkData((String) row.get("slotname")));
				lQuotationBean.setWoNo(checkData((String) row.get("woNo")));
				lQuotationBean.setCustomerapprovedate(checkData((String) row.get("customerapprovedate")));
				   lQuotationBean.setFiles(fetchFileName(quotation));
			}
			getQuotationDetails(quotation, lQuotationBean);
			list.add(lQuotationBean);

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
		return list;
	}
	private List<QuotationFileBean> fetchFileName(String quotationNo) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+quotationNo;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	QuotationFileBean bean=new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath("/MARSALINER/"+filepath);
						bean.setQuotation(quotationNo);
						quotCharges.add(bean);
			           
			        }
			    }
		}
			 
			


		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	@Override
	public List<QuotationBean> searchQuoation(QuotationBean quotationBean) {
		List<QuotationBean> lQuotationBean = new ArrayList<>();
		try {
			String quotationNo = quotationBean.getQuotationNo();
			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String mlo = quotationBean.getMlo();
			String validTo = quotationBean.getValidTo();
			String payer = quotationBean.getPayerCode();
			String status = quotationBean.getStatus();
			boolean isactive = quotationBean.isIsactive();
			String quotationType = quotationBean.getQuotationType();
			String vessel = quotationBean.getVessel();
			String voyage = quotationBean.getVoyage();

			String servicecompany=quotationBean.getSectorcompany();
			String query = "select  q.ACTIVE active,qpp.sector,get_company_master_location(sec_company_code) sectorcompany,case when qpp.CREATED_QUOT_NO is null or qpp.CREATED_QUOT_NO ='' then '' else (select case when quotation_port_pair.active='Y' then 'Valid' else 'Invalid' end from quotation,quotation_port_pair  where"
					+ "			  quotation.quotation_no=quotation_port_pair.quotation_no and  quotation_port_pair.quotation_no=qpp.CREATED_QUOT_NO and quotation_port_pair.pol=qpp.pol and quotation_port_pair.pod=qpp.pod and quotation_port_pair.sector=qpp.sector and  quotation_port_pair.terms_of_shipment=qpp.terms_of_shipment limit 1)  end validQuot,qpp.auto_approve autoapprove,case when ? in ('M011','M012','E151','E268','E458','E459','E461','E640','E1447','E224','E111','M001','E527','E276','E557','E640','E1447','E464','E760','E792','E807','E812','E825','E883','E894','E895','E907','E931','E1026','E990','E1081','E1083','E1086','E1093','E1098','E1099','E1431','E1138','E1139','E1156','E1196','E1197','E1227','E1230','E1276','E1299','E1313','E1339','E1434','E1342','E1358','E1373','E1382','E1384','E1405','E1459','M019') then true else false end tradeteam,q.created_by createdby ,q.quotation_no quotationNo,q.quotation_type as quotationType,QPP.terms_of_shipment as termsOfShipment,coalesce(null_or_empty(Q.container_type,'-'),'-') as containerType,q.quotation_dt, to_char(q.quotation_dt,'dd/mm/yyyy') quotatondt,qpp.pol,qpp.pod,"
					+ "			 b.mlo_name mloName,b.mlo_category as mloCategory,get_payer_shortname(null_or_empty(qpp.shipper_id ,q.shipper_id)) payerName,q.created_dt createDate,substr(QPP.remarks,0,(case WHEN strpos(substr(coalesce(QPP.remarks,''), 1),'<>')=0 THEN length(QPP.remarks) ELSE strpos(substr(coalesce(QPP.remarks,''), 1),'<>')-1 END)+1) remarks, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,  "
					+ "			 TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill,  case when qpp.CREATED_QUOT_NO is null or qpp.CREATED_QUOT_NO='' then 'WAITING' else qpp.STATUS end  reqStatus,Q.EMAIL_ID custEmailId,qpp.CREATED_QUOT_NO custQuotation "
					+ "			 ,get_empname(accept_or_reject) acceptreject,case when qfcount>0 then 'Y' else 'N' end attachedfile,null_or_empty(Q.tendor_share,'0') as tendershare "
					+ "			  from CUST_RATE_REQ q"
					+ "			 inner join mlo_master b on mlo_id = mlo_code  Inner join  CUST_RATE_REQ_PORT_PAIR QPP  on q.QUOTATION_NO=QPP.QUOTATION_NO "
					+ "			left join sector_master on sector_master.sector_code=QPP.SECTOR left join quotation qs on qs.old_quotation_no=q.quotation_no  left join (select count(*) qfcount,quotation_no from quotation_files group by quotation_no) qf on qf.quotation_no=q.quotation_no "
					+ "			where  null_or_empty(qs.old_quotation_no )=true   ";// and Q.QUOTATION_NO
															// like 'QO%'

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 String userid=userDetails.getUserId();
			 String location=userDetails.getCompanyCode();
			 if(!isactive){
					query = query + " AND q.ACTIVE='N'";
				}else{
					query = query + " AND q.ACTIVE='Y'";
				}
			 if(isagent){
				 query= query+ " and QPP.POL in ("+portstr+")";
				 if(userid.equals("E554") || userid.equals("E286"))
				 {
					 query= query+ " and q.created_by in ('E554','E286')";
				 }else{
				 query= query+ " and q.created_by in ('"+userid+"')";
				 }
			 }else if(location.equalsIgnoreCase("C0003") && !checkData(portstr).isEmpty()){
				 query= query+ " and QPP.POL in ("+portstr+")";
			 }
			 
			 if(userid.equals("E171") || userid.equals("E512") || userid.equals("E511") || userid.equals("E172"))
			 {
				 query= query+ " and  q.created_by in ('E171','E511','E512','E172')";
			 }
			 
			
			 System.out.println(location);
			 if(location.equalsIgnoreCase("C0003")){
					if(!isagent){
						query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003') or QPP.SECTOR='ADHOC1')";
					}
				} 
			 if(!"".equals(servicecompany) && servicecompany != null){
					query = query + " AND sec_company_code='" + servicecompany + "' ";
				}
			    if(location.equalsIgnoreCase("C0001") && !isagent){
					query = query + " AND ((sec_company_code in ('C0001','C0028','C0029')) or (QPP.SECTOR ='AGI' and get_port_iso(QPP.pol)  in ('AEJEA','LKCMB')) or null_or_empty(QPP.SECTOR)=true) ";
			 }
			 
			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}
			
			if (!"".equals(quotationType) && quotationType != null) {
				query = query + " and Q.quotation_type= '" + quotationType +"'";
			}
			
			if (!"".equals(vessel) && vessel != null) {
				query = query + " and Q.vessel= '" + vessel +"'";
			}
			
			if (!"".equals(voyage) && voyage != null) {
				query = query + " and Q.voyage= '" + voyage +"'";
			}
			
			String podiso = quotationBean.getPodiso();
			String poliso = quotationBean.getPoliso();
			String service = quotationBean.getService();
			
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND QPP.POL in (select pm.port_code from port_master pm where pm.port_iso_code in ('" + poliso + "'))";
				//query = query + " AND get_port_iso(QPP.POL) in ('" + poliso + "')";
			}

			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND QPP.POD in (select pm.port_code from port_master pm where pm.port_iso_code in ('" + podiso + "'))";
				//query = query + " AND get_port_iso(QPP.POD) in ('" + podiso + "') ";
			}
			
			if (!"".equals(service) && service != null) {
				query = query + " AND QPP.sector in ('" + service + "') ";
			}
			
			if (!"".equals(mloshtname) && mloshtname != null) {
				query = query + " AND upper(B.MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				query = query + " and upper(QPP.shipper_id)  LIKE  '%" + payer + "%'";
			}
			if(!"".equals(status) && status != null){
				query = query + " and upper(QPP.STATUS)  LIKE  '%" + status + "%'";
			}else{
				query = query + " and upper(QPP.STATUS) not LIKE  'REJECTED'";   
			}
			//Sector based filter for Yuvaraj & M. Shanid
			if (userid.equalsIgnoreCase("E364") || userid.equalsIgnoreCase("E435") || userid.equalsIgnoreCase("E899")) {
				if (userid.equalsIgnoreCase("E364") || userid.equalsIgnoreCase("E899")) {
					query = query + " AND (case when q.QUOTATION_NO like '%RRT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ','JYS','JAS') end) ";
				} else {
					query = query + " AND (case when q.QUOTATION_NO like '%RRT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ') end) ";
				}
			} else if (userid.equalsIgnoreCase("E1096")) {
				query = query + " AND (case when q.QUOTATION_NO like '%RRT%' then true else QPP.SECTOR in ('SPM','STS','ECS 1','ECS 2') end) ";					
			}
				
			query = query + "  order by qpp.VALID_TILL desc nulls first ";
			
			System.out.println(query);

			lQuotationBean = jdbcTemplate.query(query,new Object[]{userid}, new BeanPropertyRowMapper<>(QuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(TransModuleMailFormat.convertExcepToString(e));
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}
	
	@Override
	public List<QuotationBean> selectQuoation(QuotationBean quotationBean) {
		List<QuotationBean> lQuotationBean = new ArrayList<>();
		try {
			String quotationNo = quotationBean.getQuotationNo();
			String validFrom = checkData(quotationBean.getValidFrom());
			String mlo = checkData(quotationBean.getMlo());
			String status = checkData(quotationBean.getStatus());

			String mloshtname = checkData(quotationBean.getMloshtname());
			String pod = checkData(quotationBean.getPod());
			String pol = checkData(quotationBean.getPol());
			String validTo = checkData(quotationBean.getValidTo());
			String payer = checkData(quotationBean.getPayerCode());
			String service = checkData(quotationBean.getSector());
			String typeupdate = checkData(quotationBean.getTypeupdate());
			String poliso=quotationBean.getPoliso();
			String podiso=quotationBean.getPodiso();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			String sCurrentdate = sdf.format(new Date());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			boolean agentId=userDetails.isAgent();
			String sectorcompany=quotationBean.getSectorcompany();
			String quotType = quotationBean.getQuotationType();
			String location="";
			location=userDetails.getCompanyCode();
			
			String query = "select "
			+ " distinct QPP.SECTOR sectorname,QPP.shipper_id as payerCode,pa.payer_short_name as payername, to_char(current_date,'dd/mm/yyyy') as endDate,case when qpp.CREATED_QUOT_NO is null or qpp.CREATED_QUOT_NO ='' then '' else (select case when active='Y' then 'Valid' else 'Invalid' end from quotation where quotation_no=qpp.CREATED_QUOT_NO) end validQuot,qpp.auto_approve autoapprove,case when ? in ('E151','E268','E458','E459','E461','E640','E1447','E224','E111','M001','E527','E276','E557','E640','E464','E792','E807','E812','E825','E883','E894','E895','E907','E931','E1026','E990','E1081','E1083','E1086','E1093','E1098','E1099','E1431','E1138','E1139','E1156','E1196','E1197','E1227','E1230','E1276','E1299','E1313','E1339','E1434','E1342','E1358','E1373','E1382','E1384','E1405','E1459') then true else false end tradeteam,q.created_by createdby ,q.quotation_no quotationNo,q.quotation_dt, to_char(q.quotation_dt,'dd/mm/yyyy') quotatondt,qpp.pol,qpp.pod,"
			+ " b.mlo_name mloName,q.created_dt createDate,substr(QPP.remarks,0,(case WHEN strpos(substr(coalesce(QPP.remarks,''), 1),'<>')=0 THEN length(QPP.remarks) ELSE strpos(substr(coalesce(QPP.remarks,''), 1),'<>')-1 END)) remarks, qpp.STATUS reqStatus,Q.EMAIL_ID custEmailId,qpp.CREATED_QUOT_NO custQuotation "
			+ " ,to_char(qpp.VALID_FROM,'dd/mm/yyyy') validFrom,to_char(qpp.VALID_TILL,'dd/mm/yyyy') validTill,get_empname(accept_or_reject) acceptreject,case when qpp.STATUS='ACCEPTED' and null_or_empty(qpp.CREATED_QUOT_NO)=false then false else true end as jv, (case WHEN strpos(substr(QPP.remarks, 1),'<>')=0 or QPP.remarks is null THEN '' ELSE substr(QPP.remarks,strpos(substr(QPP.remarks, 1),'<>')) END) updatedhistory,qpp_id from CUST_RATE_REQ q inner join MLO_MASTER b on b.MLO_CODE =q.mlo_id inner join CUST_RATE_REQ_PORT_PAIR QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO  inner join payer_master pa on    pa.payer_code= QPP.shipper_id  left join sector_master on sector_master.sector_code= QPP.SECTOR where q.quotation_no like 'RR%' and"
			+ " q.active='Y' and mlo_id = mlo_code " + " AND q.QUOTATION_NO=QPP.QUOTATION_NO AND q.quotation_no not like  'RRT%'  and qpp.STATUS not like 'REJECTED' ";// and Q.QUOTATION_NO
															// like 'QO%'

			if(!"".equals(quotType) && quotType != null){
				query = query + " AND Q.QUOTATION_TYPE='" + quotType + "' ";
			}
			
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 String userid=userDetails.getUserId();
			 if(isagent){
				 query= query+ " and QPP.POL in ("+portstr+")";
				 query= query+ " and q.created_by in ('"+userid+"')";
			 }else if(portstr != null && !checkData(portstr).isEmpty()){
				 query= query+ " and QPP.POL in ("+portstr+")";
			 }
			 
			 if(userid.equals("E171") || userid.equals("E512") || userid.equals("E511") || userid.equals("E172"))
			 {
				 query= query+ " and  q.created_by in ('E171','E511','E512','E172')";
			 }
			 System.out.println(location);
			 if(location.equalsIgnoreCase("C0003")){
					if(!isagent){
						query = query + " AND QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') ";
					}
				} 
			
			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + "AND upper(Q.QUOTATION_NO) like '%" + quotationNo.toUpperCase() + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND QPP.POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND QPP.POD='" + pod + "' ";
			}

			if (!"".equals(mloshtname) && mloshtname != null) {
				query = query + " AND (upper(Q.MLO_ID) LIKE  '" + mloshtname.toUpperCase() + "%')";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}
			if (!"".equals(payer) && payer != null) {
				query = query + " and upper(QPP.shipper_id)  LIKE  '%" + payer + "%'";
			}
			if(!"".equals(status) && status != null){
				query = query + " and upper(QPP.STATUS)  LIKE  '%" + status + "%'";
			}
			if (!checkData(poliso).isEmpty()) {
				query = query + " AND QPP.POL in (select pm.port_code from port_master pm where pm.port_iso_code in ('" + poliso + "'))";
				//query = query + " AND get_port_iso(QPP.POL) in ('" + poliso + "')";
			}

			if (!checkData(podiso).isEmpty()) {
				query = query + " AND QPP.POD in (select pm.port_code from port_master pm where pm.port_iso_code in ('" + podiso + "'))";
				//query = query + " AND get_port_iso(QPP.POD) in ('" + podiso + "' )";
			}
				
			query = query + " order by q.quotation_dt  desc";
			
//			System.out.println(query);

			lQuotationBean = jdbcTemplate.query(query,new Object[]{userid}, new BeanPropertyRowMapper<>(QuotationBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}
	@Override
	public List<Map<String, Object>> excelexport(QuotationBean quotationBean) {
		List<Map<String, Object>> rows = new ArrayList<> ();
		try {
			String quotationNo = quotationBean.getQuotationNo();
			String mloshtname = quotationBean.getMloshtname();
			String validFrom = quotationBean.getValidFrom();
			String pod = quotationBean.getPod();
			String pol = quotationBean.getPol();
			String mlo = quotationBean.getMlo();
			String validTo = quotationBean.getValidTo();
			String payer = quotationBean.getPayerCode();
			String status = quotationBean.getStatus();
			String type=quotationBean.getType();
			
			boolean isactive = quotationBean.isIsactive();
	
			String query = CustomerRateReqQueryUtil.EXCEL_DATA;
			
			
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 String userid=userDetails.getUserId();
			 if(isagent){
				 query= query+ " and POL in ("+portstr+")";
				 if(userid.equals("E554") || userid.equals("E286"))
				 {
					 query= query+ " and created_by in ('E554','E286')";
				 }else{
					 if (userid.equalsIgnoreCase("E681")) {
						 query= query+ " and (created_by in ('"+userid+"') or POL in ('MYPKG','MYPKL'))";
					 } else {
						 query= query+ " and created_by in ('"+userid+"')";						 
					 }
				 }
	
				 
			 }else if(!checkData(portstr).isEmpty()){
				 query= query+ " and POL in ("+portstr+")";
			 } 
			 
			 if(userid.equals("E171") || userid.equals("E512") || userid.equals("E511") || userid.equals("E172"))
			 {
				 query= query+ " and  created_by in ('E171','E511','E512','E172')";
			 }
			 
			 String location=userDetails.getCompanyCode();
			 System.out.println(location);
			 if(location.equalsIgnoreCase("C0003")){
					if(!isagent){
						query = query + " AND ( (SECTOR in (select sector_code from sector_master where sec_company_code ='C0003' or sector_code='ADHOC1') and quotation_no like 'RR%'  and quotation_no not like 'RRT%') or (null_or_empty(SECTOR,'')='' and quotation_no   like 'RRT%') )";
					}
				} /*else{
				 String location="";
				 List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.GET_EMP_LOCATION,new Object[]{userid});
					
					for (Map row : rows) {
						location=checkData(String.valueOf(row.get("company_code"))).trim();			
					}
					 
						query = query + " AND q.created_by in (select emp_id from employee_master where company_code ='"+location+"')";
					 
			 }*/
			 
			 
			 if(!isactive){
					query = query + " AND ACTIVE='N'";
				}else{
					query = query + " AND ACTIVE='Y'";
				}
			 if(location.equalsIgnoreCase("C0001") && !isagent){
					query = query + " AND (SECTOR in (select sector_code from sector_master where sec_company_code ='C0001' or sec_company_code ='C0028' or sec_company_code ='C0029')"
							+ " or (SECTOR ='AGI' and get_port_iso(pol)  in ('AEJEA','LKCMB')) or  SECTOR is null or  SECTOR='') ";
			 }
			/* if( type.equals("RR")){
					query = query + " AND quotation_no like 'RR%'  and quotation_no not like 'RRT%' "; 
			 }else  if(type.equals("RRT")){
					query = query + "  and quotation_no  like 'RRT%' "; 
			 }*/
			 if(type.equals("RRT")){
					query = query + "  and quotation_no  like 'RRT%' "; 
			 }
			 
			if (!"".equals(pol) && pol != null) {
				query = query + " AND POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND POD='" + pod + "' ";
			}
			if (quotationNo != null && !"".equals(quotationNo) ) {
				query = query + " AND quotation_no='" + quotationNo + "' ";
			}
			
			String podiso = quotationBean.getPodiso();
			String poliso = quotationBean.getPoliso();
			String service = quotationBean.getService();
			
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND POL in (select pm.port_code from port_master pm where pm.port_iso_code in ('" + poliso + "'))";
				//query = query + " AND get_port_iso(POL) in ('" + poliso + "')";
			}

			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND POD in (select pm.port_code from port_master pm where pm.port_iso_code in ('" + podiso + "'))";
				//query = query + " AND get_port_iso(POD) in ('" + podiso + "')";
			}
			
			if (!"".equals(service) && service != null) {
				query = query + " AND SECTOR in ('" + service + "') ";
			}

			if (!"".equals(mloshtname) && mloshtname != null) {
				query = query + " AND upper(MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and VALID_FROM >= " + "to_date('" + validFrom + "','dd-mm-yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and VALID_TILL <= " + "to_date('" + validTo + "','dd-mm-yyyy')";
			}			
			if(!"".equals(status) && status != null){
				query = query + " and upper(STATUS)  LIKE  '%" + status + "%'";
			}else{
				query = query + " and upper(STATUS) not LIKE  'REJECTED'";   
			}
			//Sector based filter for Yuvaraj & M. Shanid
			if (userid.equalsIgnoreCase("E364") || userid.equalsIgnoreCase("E435") || userid.equalsIgnoreCase("E899")) {
				if (userid.equalsIgnoreCase("E364") || userid.equalsIgnoreCase("E899")) {
					query = query + " AND (case when QUOTATION_NO like '%RRT%' then true else SECTOR in ('JJS','SYS','BMS','UAE-UMQ','JYS','JAS') end) ";
				} else {
					query = query + " AND (case when QUOTATION_NO like '%RRT%' then true else SECTOR in ('JJS','SYS','BMS','UAE-UMQ') end) ";
				}
			} else if (userid.equalsIgnoreCase("E1096")) {
				query = query + " AND (case when QUOTATION_NO like '%RRT%' then true else SECTOR in ('SPM','STS','ECS 1','ECS 2') end) ";					
			}
				
			query = query + " and quotation_no not in (select old_quotation_no from quotation where old_quotation_no is not null ) order by quotation_dt  desc";
							
			//System.out.println(query);

			 
		  rows = jdbcTemplate.queryForList(query);
		} catch (DataAccessException e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return rows;

	}

	public void getQuotationDetails(String quotation, QuotationBean bean) {
		ArrayList<QuotationBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CUST_RATE_REQ_PORT_PAIR,
					new Object[] { quotation });

			for (Map row : rows) {

				QuotationBean lQuotationBean = new QuotationBean();
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setSectorCode(checkData((String) row.get("sector")));
				lQuotationBean.setSectorName(checkData((String) row.get("sector_name")));
				lQuotationBean.setPayerName(checkData((String) row.get("payer")) + "-" + checkData((String) row.get("payername")));
				lQuotationBean.setPayerCode(checkData((String) row.get("shipper_id")));
				lQuotationBean.setPayment(checkData((String) row.get("location")));
				lQuotationBean.setAddress(checkData((String) row.get("payeraddress")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setCreateNewQuot(checkData((String) row.get("created_quot_no")));

				lQuotationBean.setQty1(getDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lQuotationBean.setRate1(getDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lQuotationBean.setQty2(getDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lQuotationBean.setRate2(getDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lQuotationBean.setQty3(getDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lQuotationBean.setRate3(getDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				lQuotationBean.setPricingremarks(checkData(String.valueOf(row.get("cust_pricing_remarks"))));
				
				lQuotationBean.setTrans(Boolean.valueOf(checkData(String.valueOf(row.get("is_trans"))).equals("Y") ? "true" : "false"));
				
				lQuotationBean.setPayerList(getPayer(bean));
				if(!lQuotationBean.getPayerCode().isEmpty()){
					if(lQuotationBean.getPayerList().size() ==1){
						QuotationBean pa=(QuotationBean) lQuotationBean.getPayerList().get(0);
						lQuotationBean.setPayerCode(checkData(pa.getId()));
					}else {
					List lpa=	getPayerFromPort(bean);
						if(lpa.size() ==1){
							QuotationBean pa=(QuotationBean) lpa.get(0);
							lQuotationBean.setPayerCode(checkData(pa.getId()));
						}
						
					}
				}
			
				lQuotationBean.setMloCode(bean.getMlo());
				lQuotationBean.setTermsofshipment(checkData((String) row.get("TERMS_OF_SHIPMENT")));
				lQuotationBean.setReqStatus(checkData((String) row.get("reqStatus")));
				lQuotationBean.setPhcpayer(checkData((String) row.get("phc_payer")));
				lQuotationBean.setPhcpayerName(checkData((String) row.get("phcname")));
				lQuotationBean.setThcqahmdpayer(checkData((String) row.get("thc_qahmd_payer")));
				lQuotationBean.setThcqahmdpayerName(checkData((String) row.get("thcqahmdpayername")));
				lQuotationBean.setThcuqrpayer(checkData((String) row.get("thc_uqr_payer")));
				lQuotationBean.setThcuqrpayerName(checkData((String) row.get("thcuqrpayername")));
				lQuotationBean.setThcjeapayer(checkData((String) row.get("thc_jea_payer")));
				lQuotationBean.setThcjeapayerName(checkData((String) row.get("thcjeapayername")));
				lQuotationBean.setCreateNewQuot(checkData((String) row.get("created_quot_no")));
				lQuotationBean.setPhcpayerName(checkData((String) row.get("phcname")));	
				lQuotationBean.setIpapayer(checkData((String) row.get("ipa_payer_name")));	
				ArrayList hanson = getQuotationHandSon(quotation, lQuotationBean);

				lQuotationBean.setHandson(hanson);

				list.add(lQuotationBean);
				QuotationBean be = new QuotationBean();
				be.setChargesDetails(list);
				ArrayList<QuotationBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);

			}

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
	}

	public List getPayerFromPort(QuotationBean bean) {
		List list = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_PAYER_POL_POD_CUST +" and port_code=? and pod=?", new Object[] { bean.getMloCode(),bean.getPol(), bean.getPod()});
			// bean.getPol(), bean.getPod(),
			for (Map row : rows) {
				QuotationBean lQuotationBean = new QuotationBean();
				lQuotationBean.setId(String.valueOf(row.get("payer_code")));
				lQuotationBean.setText(String.valueOf(row.get("payer_short_name")) + "-" + String.valueOf(row.get("payer_name")));
				lQuotationBean.setPayername(String.valueOf(row.get("payer_name")));
				lQuotationBean.setAddress(String.valueOf(row.get("payeraddress")));
				lQuotationBean.setPayment(checkData(String.valueOf(row.get("payment_center"))));
				list.add(lQuotationBean);

			}

		} catch (DataAccessException e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			//LOGGER.error("Error in getPort", e);
		}
		return list;
	}
	
	
	public List getPayer(QuotationBean bean) {
		List list = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_PAYER_POL_POD_CUST, new Object[] { bean.getMloCode()});
			// bean.getPol(), bean.getPod(),
			for (Map row : rows) {
				QuotationBean lQuotationBean = new QuotationBean();
				lQuotationBean.setId(String.valueOf(row.get("payer_code")));
				lQuotationBean.setText(String.valueOf(row.get("payer_short_name")) + "-" + String.valueOf(row.get("payer_name")));
				lQuotationBean.setPayername(String.valueOf(row.get("payer_name")));
				lQuotationBean.setAddress(String.valueOf(row.get("payeraddress")));
				lQuotationBean.setPayment(checkData(String.valueOf(row.get("payment_center"))));
				list.add(lQuotationBean);

			}

		} catch (DataAccessException e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			//LOGGER.error("Error in getPort", e);
		}
		return list;
	}


	public ArrayList getQuotationHandSon(String quotation, QuotationBean lQuotationBean) {
		ArrayList hanson = new ArrayList();
		try {

			// HashMap chargesMap = fetchCharges(quotation);

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CHARGES_SUR, new Object[] { quotation,
					lQuotationBean.getQpp_id() });
			for (Map row : rows1) {

				map = new HashMap();
				if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
					surname = (String) row.get("sur_name");
					map.put("Type", row.get("sur_name"));
					map.put("M20", "NIL");
					map.put("M40", "NIL");
					map.put("M45", "NIL");
					map.put("D45", "NIL");
					map.put("D20", "NIL");
					map.put("D40", "NIL");
					map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
				} else {
					surname = (String) row.get("sur_name");
					map.put("Type", row.get("sur_name"));
					map.put("M20", row.get("M20"));
					map.put("M40", row.get("M40"));
					map.put("M45", row.get("M45"));
					map.put("D45", row.get("D45"));
					map.put("D20", row.get("D20"));
					map.put("D40", row.get("D40"));
					map.put("nilvalues", checkData(String.valueOf(row.get("NIL_VAL"))));
				}

				hanson.add(map);

			}

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
		return hanson;
	}

	private HashMap fetchCharges(String quotationNo) {

		HashMap quotCharges = new HashMap();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CUST_RATE_REQ_CHARGES,
					new Object[] { quotationNo });
			for (Map row : rows) {

				quotCharges.put(((String) row.get("chargekey")).trim(), (Integer.parseInt(String.valueOf(row.get("value")).trim())));
			}

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
		return quotCharges;
	}

	// Delete Cust rate request

	@Override
	public void deleteCustomerRateReq(String quotation) {
		try{

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		jdbcTemplate.update(CustomerRateReqQueryUtil.DELETE_CUST_RATE_REQ, new Object[] { userId,quotation });
		UserLog userLog = userlogDao.userLogForDelete(null, quotation, userId);
		auditLogDao.auditLogForInsert(null, userLog, null);
		}catch(Exception e){
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
		}
	}

	// Modify Rates for Customer

	@Override
	public List<QuotationBean> modifyRateSummary(String quotation) {
		List<QuotationBean> list = new ArrayList<>();
		QuotationBean lQuotationBean = new QuotationBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CUST_RATE_REQ_HEADER, new Object[] { quotation });

			for (Map row : rows) {

				lQuotationBean.setQuotationNo(checkData(quotation));
				lQuotationBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lQuotationBean.setMloName(checkData((String) row.get("mlo_short_name")));
				lQuotationBean.setMloCode(checkData((String) row.get("mlo_code")));
				lQuotationBean.setPaymentTerms(checkData(String.valueOf(row.get("MLO_CREDIT_LIMIT")).trim()));
				lQuotationBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lQuotationBean.setExchangeRate(checkData((String) row.get("RATE")));
				lQuotationBean.setPayerCode(checkData((String) row.get("payer")));
				lQuotationBean.setVessel(checkData((String) row.get("vessel")));
				lQuotationBean.setVoyage(checkData((String) row.get("voyage")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setQuotationType(checkData((String) row.get("quotation_type")));
				lQuotationBean.setApproveby(checkData((String) row.get("APPROVED_BY")));
				lQuotationBean.setCustEmailId(checkData((String) row.get("EMAIL_ID")));	
				lQuotationBean.setTendershare(checkData(String.valueOf(row.get("tendor_share"))));
				lQuotationBean.setTeus(checkData(String.valueOf(row.get("crr_teus"))));	
				lQuotationBean.setProjVolume(checkData(String.valueOf(row.get("crr_proj_volume"))));
				lQuotationBean.setContainerType(checkData(String.valueOf(row.get("container_type"))));
				lQuotationBean.setContainerTypeBilling(checkData(String.valueOf(row.get("container_type_billing"))));
				lQuotationBean.setSubslot(checkData((String) row.get("sub_slot")));
				lQuotationBean.setSlotname(checkData((String) row.get("slotname")));
				lQuotationBean.setWoNo(checkData((String) row.get("woNo")));
				lQuotationBean.setCustomerapprovedate(checkData((String) row.get("customerapprovedate")));
				lQuotationBean.setFiles(fetchFileName(quotation));
			}
			modifyRateforCustomer(quotation, lQuotationBean);
			list.add(lQuotationBean);
		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
		return list;
	}
 
	public void modifyRateforCustomer(String quotation, QuotationBean bean) {
		ArrayList<QuotationBean> list = new ArrayList<>();
		try {
			// List<QuotationBean> portlist = getPort();
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CUST_RATE_REQ_PORT_PAIR, new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				QuotationBean lQuotationBean = new QuotationBean();
				lQuotationBean.setMloCode(bean.getMloCode());
				lQuotationBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lQuotationBean.setPod(checkData((String) row.get("pod")));
				lQuotationBean.setPol(checkData((String) row.get("pol")));
				lQuotationBean.setValidFrom(checkData((String) row.get("validfrom")));
				lQuotationBean.setValidTill(checkData((String) row.get("validtill")));
				lQuotationBean.setActive(checkData((String) row.get("active")));
				lQuotationBean.setSectorCode(checkData((String) row.get("sector")));
				lQuotationBean.setSectorName(checkData((String) row.get("sector_name")));
				lQuotationBean.setPayerCode(checkData((String) row.get("shipper_id")));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setPayment(checkData((String) row.get("location")));
				lQuotationBean.setTermsofshipment(checkData((String) row.get("TERMS_OF_SHIPMENT")));
				lQuotationBean.setSlotloss(String.valueOf(row.get("SLOTLOSS")));	
				lQuotationBean.setReqStatus(String.valueOf(row.get("reqStatus")));	
				lQuotationBean.setPhcpayer(String.valueOf(row.get("phc_payer")));	
				lQuotationBean.setIpapayer(String.valueOf(row.get("ipa_payer")));
				lQuotationBean.setThcqahmdpayer(String.valueOf(row.get("thc_qahmd_payer")));
				lQuotationBean.setThcuqrpayer(String.valueOf(row.get("thc_uqr_payer")));
				lQuotationBean.setThcjeapayer(String.valueOf(row.get("thc_jea_payer")));
				 

				lQuotationBean.setQty1(getDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lQuotationBean.setRate1(getDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lQuotationBean.setQty2(getDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lQuotationBean.setRate2(getDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lQuotationBean.setQty3(getDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lQuotationBean.setRate3(getDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				lQuotationBean.setRemarks(checkData((String) row.get("remarks")));
				lQuotationBean.setPricingremarks(checkData(String.valueOf(row.get("cust_pricing_remarks"))));
				lQuotationBean.setTrans(Boolean.valueOf(checkData(String.valueOf(row.get("is_trans"))).equals("Y") ? "true" : "false"));
				ArrayList hadson = new ArrayList();

				ArrayList hanson = editCharges(quotation, lQuotationBean, i);

				lQuotationBean.setHandson(hanson);

				list.add(lQuotationBean);
				QuotationBean be = new QuotationBean();
				be.setChargesDetails(list);
				ArrayList<QuotationBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
	}
	

	private ArrayList editCharges(String quotation, QuotationBean lQuotationBean, int chargedet) {
		ArrayList result = new ArrayList();
		result = editQuotationHandSon(quotation, lQuotationBean, 1);

		return result;

	}
	
	public ArrayList editQuotationHandSon(String quotation, QuotationBean lQuotationBean, int transId) {
		ArrayList hanson = new ArrayList();
		try {

			// HashMap chargesMap = fetchCharges(quotation);

			String surname = "";

			HashMap map = new HashMap();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CHARGES_SUR,
					new Object[] { quotation, lQuotationBean.getQpp_id() });
			for (Map row : rows1) {
				map = new HashMap();

				surname = (String) row.get("sur_name");
				map.put("Type", row.get("sur_name"));
				map.put("M20", row.get("M20"));
				map.put("M40", row.get("M40"));
				map.put("M45", row.get("M45"));
				map.put("D45", row.get("D45"));
				map.put("D20", row.get("D20"));
				map.put("D40", row.get("D40"));
				map.put("nilvalues", checkData((String) row.get("NIL_VAL")));

				hanson.add(map);

			}

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
		return hanson;
	}
	public String checkData(String value) {
		try {
			value = value == null || value.isEmpty() || value.trim() == "null" || value.trim().equals("''")  ? "" : value.trim();
		} catch (Exception e) {
			return "";
		}
		return value;
	}

 
 

	// Update Customer Rates

	@Override
	public List<QuotationBean> updateCustomerRateReqHeader(QuotationBean lQuotationBean) throws Exception{
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quotationNo = lQuotationBean.getQuotationNo();
		List<QuotationBean> list = new ArrayList<>();
		try {
			String issueDate = lQuotationBean.getDataOfIssue();
			String mloId = lQuotationBean.getMloCode();
			String paymentTerms = lQuotationBean.getPaymentTerms();
			String paymentMode = lQuotationBean.getPaymentMode();
			String remarks = lQuotationBean.getRemarks();
			String currencyCode = lQuotationBean.getCurrencyCode();
			String exchangeRate = lQuotationBean.getExchangeRate();
			String userId = userDetails.getUserId();
			String payerCode = lQuotationBean.getPayerCode();
			String transhipPort = lQuotationBean.getTranshipPort(); 			 
			String quotationType = lQuotationBean.getQuotationType();
			String vessel = lQuotationBean.getVessel();
			String voyage = lQuotationBean.getVoyage();
//			String email = lQuotationBean.getCustEmailId();
			lQuotationBean.setCustEmailId(userDetails.getEmail());
			String email = userDetails.getEmail();
			String containertype=lQuotationBean.getContainerType();
			String containertypeBilling=lQuotationBean.getContainerTypeBilling();
			String subslot = lQuotationBean.getSubslot();
			String woNo = lQuotationBean.getWoNo();
			String approvedate = lQuotationBean.getCustomerapprovedate();
			double tendorshare=getDoubleData(lQuotationBean.getTendershare());
			String teus=lQuotationBean.getTeus();
			int projVolume = checkIntegerData(lQuotationBean.getProjVolume());
			
			if(approvedate ==null || approvedate.isEmpty() || approvedate=="") {
				approvedate=null;
			}else {
				approvedate=lQuotationBean.getCustomerapprovedate();
			}

			if(!checkData(quotationType).equals("ONEOFF")){
				vessel="";
				voyage="";
				teus="0";
				projVolume=0;
			}
			if(!checkData(quotationType).equals("TENDER")){
				tendorshare=0;
			}
			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RATE_REQ, new Object[] { issueDate, mloId,   remarks,
					 userId, "Y", payerCode,email,quotationType,vessel,voyage,tendorshare,containertype,containertypeBilling,teus,subslot,currencyCode,woNo,approvedate,projVolume, quotationNo });
			
			
			CustRateReqHeaderBean bean =new CustRateReqHeaderBean();
			bean.setCustomer(mloId);
			bean.setQuotationType(quotationType);
			bean.setEmail(email);
			bean.setQuotation(quotationNo);
			bean.setVessel(vessel);
			bean.setVoyage(voyage);
			UserLog userLog = userlogDao.userLogForInsert(bean, quotationNo +"-Update", userId);
			auditLogDao.auditLogForInsert(bean, userLog, null);
			

			jdbcTemplate.update(CustomerRateReqQueryUtil.DELETE_CHARGES, new Object[] { quotationNo });

			jdbcTemplate.update(CustomerRateReqQueryUtil.DELETE_PORTPAIR, new Object[] { quotationNo });

			saveCustReqPortPair(lQuotationBean, quotationNo);

			String checkrateCom="";
			/*if(userDetails.getCompanyCode().equals("C0001")){
				checkrateCom= rateQuotCom(quotationNo); 
			}*/
			lQuotationBean.setCompareRQ(checkrateCom);
			lQuotationBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
			throw e;
		}
		list.add(lQuotationBean);
		return list;
	}
	
	
	//update whilw Accept
	@Transactional
	@Override
	public List<QuotationBean> updateCustomerRateReqHeaderAccept(QuotationBean lQuotationBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String quotationNo = lQuotationBean.getQuotationNo();
		List<QuotationBean> list = new ArrayList<>();
		try {
			String issueDate = lQuotationBean.getDataOfIssue();
			String mloId = lQuotationBean.getMloCode();
			String paymentTerms = lQuotationBean.getPaymentTerms();
			String paymentMode = lQuotationBean.getPaymentMode();
			String remarks = lQuotationBean.getRemarks();
			String currencyCode = lQuotationBean.getCurrencyCode();
			String exchangeRate = lQuotationBean.getExchangeRate();
			String userId = userDetails.getUserId();
			String payerCode = lQuotationBean.getPayerCode();
			String transhipPort = lQuotationBean.getTranshipPort(); 			 
			String quotationType = lQuotationBean.getQuotationType();
			String vessel = lQuotationBean.getVessel();
			String voyage = lQuotationBean.getVoyage();
//			String email = lQuotationBean.getCustEmailId();
//			lQuotationBean.setCustEmailId(userDetails.getEmail());
		String email = userDetails.getEmail();
			String containertype=lQuotationBean.getContainerType();
			String containertypeBilling=lQuotationBean.getContainerTypeBilling();
			String subslot = lQuotationBean.getSubslot();
			String woNo = lQuotationBean.getWoNo();
			String approvedate = lQuotationBean.getCustomerapprovedate();
			double tendorshare=getDoubleData(lQuotationBean.getTendershare());
			String teus=lQuotationBean.getTeus();
			int projVolume=checkIntegerData(lQuotationBean.getProjVolume());

			if(!checkData(quotationType).equals("ONEOFF")){
				vessel="";
				voyage="";
				teus="0";
				projVolume=0;
			}
			if(!checkData(quotationType).equals("TENDER")){
				tendorshare=0;
			}
			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RATE_REQ, new Object[] { issueDate, mloId,   remarks,
					 userId, "Y", payerCode,email,quotationType,vessel,voyage,tendorshare,containertype,containertypeBilling,teus,subslot,currencyCode,woNo,lQuotationBean.getCustomerapprovedate(),projVolume, quotationNo });
			
			
			CustRateReqHeaderBean bean =new CustRateReqHeaderBean();
			bean.setCustomer(mloId);
			bean.setQuotationType(quotationType);
			bean.setEmail(email);
			bean.setQuotation(quotationNo);
			bean.setVessel(vessel);
			bean.setVoyage(voyage);
			UserLog userLog = userlogDao.userLogForInsert(bean, quotationNo +"-Update(Accept)", userId);
			auditLogDao.auditLogForInsert(bean, userLog, null);
			

			jdbcTemplate.update(CustomerRateReqQueryUtil.DELETE_CHARGES, new Object[] { quotationNo });

			jdbcTemplate.update(CustomerRateReqQueryUtil.DELETE_PORTPAIR, new Object[] { quotationNo });

			saveCustReqPortPair(lQuotationBean, quotationNo);

			String checkrateCom="";
			/*if(userDetails.getCompanyCode().equals("C0001")){
				checkrateCom= rateQuotCom(quotationNo); 
			}*/
			lQuotationBean.setCompareRQ(checkrateCom);
			lQuotationBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
			throw e;
		}
		list.add(lQuotationBean);
		return list;
	}	

	// Update Customer response

	@Override
	public List<QuotationBean> updateCustomerResponse(QuotationBean lQuotationBean) {

		String quotationNo = lQuotationBean.getQuotationNo();
		List<QuotationBean> list = new ArrayList<>();
		try {

			String custResponse = lQuotationBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";

		 
		
			 UserDetail userDetails = new UserDetail();
			 String customer="";
			 try{
				  userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 }catch(Exception userex){
				 customer= (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 }
		 	if(customer.equals("anonymousUser")){
		 		jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE, new Object[] { custResponse, quotationNo });
				jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_ALL_PORT_PAIR_RESPONSE, new Object[] { custResponse, quotationNo});


		 	}else{
		 		String userId = userDetails.getUserId();
		 		jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE, new Object[] { custResponse, quotationNo });
				jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_ALL_PORT_PAIR_RESPONSE, new Object[] { custResponse, quotationNo});

		 	}

			
			lQuotationBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
		list.add(lQuotationBean);
		return list;
	}

	//

	public void updateCustomerQuotation(String CustRateReqNo, String QuotationNo) {

		try {


			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_QUOT_DETAIL, new Object[] { QuotationNo, CustRateReqNo });

		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public List getDropDownValue() {
		List lQuotationBean = new ArrayList<QuotationBean>();
		try {
			HashMap<String, List<QuotationBean>> map = new HashMap<>();
			map.put("surchargeDefault", getSurchargeDefault());
			map.put("surcharge", getSurcharge());
			map.put("container", getContainer());
			lQuotationBean.add(map);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
		}

		return lQuotationBean;
	}

	public List getSurchargeDefault() {

		List lQuotationBean1 = new ArrayList();
		List lQuotationBean5 = new ArrayList();
		try {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CONTAINER_TYPES);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.getSurcharge_Defalut);
			HashMap map = new HashMap();

			for (Map row : rows) {

				map = new HashMap();
				map.put("Type", row.get("sur_name"));

				for (Map row1 : rows1) {
					map.put(row1.get("container_type"), 0.0);
				}
				lQuotationBean5.add(map);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
		}
		return lQuotationBean5;
	}

	public List getSurcharge() {

		List lQuotationBean1 = new ArrayList();

		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.getSurcharge);
			HashMap map = new HashMap();

			for (Map row : rows) {
				lQuotationBean1.add(row.get("sur_name"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
		}
		return lQuotationBean1;
	}

	public List getContainer() {
		List lQuotationBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CONTAINER_TYPES);

			lQuotationBean.add("TYPE OF CHARGES");
			for (Map row : rows) {

				lQuotationBean.add(row.get("container_type"));

			}

		} catch (DataAccessException e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			//LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}
	@Override
	public CustomerRateReqBean checkRateControl(QuotationBean ibean){
		CustomerRateReqBean bean=new CustomerRateReqBean();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_CONTAINER_DATA,new Object[]{ibean.getPol(),ibean.getPod(),ibean.getMlo()});
			bean.setM20(0);
			bean.setM40(0);
			bean.setM45(0);
			bean.setD20(0);
			bean.setD40(0);
			bean.setD45(0);
		 
			for (Map row : rows) {

				bean.setM20(getDoubleData(checkDoubleData(String.valueOf(row.get("M20")))));
				bean.setM40(getDoubleData(checkDoubleData(String.valueOf(row.get("M40")))));
				bean.setM45(getDoubleData(checkDoubleData(String.valueOf(row.get("M45")))));
				bean.setD20(getDoubleData(checkDoubleData(String.valueOf(row.get("D20")))));
				bean.setD40(getDoubleData(checkDoubleData(String.valueOf(row.get("D40")))));
				bean.setD45(getDoubleData(checkDoubleData(String.valueOf(row.get("D45")))));

			}

		} catch (DataAccessException e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			//LOGGER.error("Error in getPort", e);
		}
		return bean;
	}

	@Override
	public List<QuotationBean> updateCustomereachportpairResponse(QuotationBean lQuotationBean) {


		String quotationNo = lQuotationBean.getQuotationNo();
		List<QuotationBean> list = new ArrayList<>();
		try {

			String custResponse = lQuotationBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";

			
			 UserDetail userDetails = new UserDetail();
			 String customer="";
			 try{
				  userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 }catch(Exception userex){
				 customer= (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 }
		 	if(customer.equals("anonymousUser")){
		 		jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_PORT_PAIR_RESPONSE, new Object[] { custResponse,customer, quotationNo,lQuotationBean.getQpp_id() });

		 	}else{
		 	   String userId = userDetails.getUserId();
		 	  jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_PORT_PAIR_RESPONSE, new Object[] { custResponse,userId, quotationNo,lQuotationBean.getQpp_id() });

		 	}

			 
			
			lQuotationBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			e.printStackTrace();
		}
		list.add(lQuotationBean);
		return list;
	
	}

	@Override
	public List getPerviousCustomerRateReq(QuotationBean bean) {
		List list = new ArrayList();
		try {
		
			if(checkData(bean.getQuotationNo()).isEmpty()){
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_LAST_QUOTATION,
						new Object[] { bean.getPol(), bean.getPod(), bean.getMloCode(), bean.getPol(), bean.getPod(), bean.getMloCode() });
				for (Map row : rows) {

					HashMap map = new HashMap();
					String surname = (String) row.get("sur_name");
					map.put("Type", row.get("sur_name"));
					map.put("QUOT", row.get("QUOTATION_NO"));
					map.put("M20", row.get("M20"));
					map.put("M40", row.get("M40"));
					map.put("M45", row.get("M45"));
					map.put("D45", row.get("D45"));
					map.put("D20", row.get("D20"));
					map.put("D40", row.get("D40"));

					list.add(map);

				}

			}else{

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_LAST_QUOTATION_EDIT,
						new Object[] { bean.getPol(), bean.getPod(), bean.getMloCode(), bean.getPol(), bean.getPod(), bean.getMloCode(),bean.getQuotationNo() });
				for (Map row : rows) {

					HashMap map = new HashMap();
					String surname = (String) row.get("sur_name");
					map.put("Type", row.get("sur_name"));
					map.put("QUOT", row.get("QUOTATION_NO"));
					map.put("M20", row.get("M20"));
					map.put("M40", row.get("M40"));
					map.put("M45", row.get("M45"));
					map.put("D45", row.get("D45"));
					map.put("D20", row.get("D20"));
					map.put("D40", row.get("D40"));

					list.add(map);

				}

			
			}
			
		} catch (DataAccessException e) {
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
			//LOGGER.error("Error in getPort", e);
		}
		return list;
	}



	@Override
	public List<QuotationBean> getQuotation(String quotation) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<QuotationBean> lQuotationBean = new ArrayList<>();
		try {
			
			
			boolean agentId=userDetails.isAgent();
			String query =CustomerRateReqQueryUtil.GET_QUOTATION ;
			 String location=userDetails.getCompanyCode();
			 
			if(agentId){
				query = query + " AND created_by in (select emp_id from employee_master where company_code ='"+location+"')";
			} 
			if(location.equalsIgnoreCase("C0003")){
				if(!agentId){
					query = query + " AND (QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0003') or QPP.SECTOR='ADHOC1') ";
				}
			}
			if(location.equalsIgnoreCase("C0001") && !agentId){
				query = query + " AND ((QPP.SECTOR in (select sector_code from sector_master where sec_company_code ='C0001' or sec_company_code ='C0028' or sec_company_code ='C0029'))"
						+ " or (QPP.SECTOR ='AGI' and get_port_iso(a.pol)  in ('AEJEA','LKCMB')) or QPP.SECTOR is null or QPP.SECTOR='') ";
		 }
			query =query + " order by a.created_dt desc) a where quotationNo like trim('%"+ quotation.toUpperCase() + "%')  limit 50";
					

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				QuotationBean bean = new QuotationBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotationNo((String) row.get("quotationNo"));
				lQuotationBean.add(bean);

			}

		} catch (DataAccessException e) {
			TransModuleMailFormat.sendErrorMailCRR(TransModuleMailFormat.convertExcepToString(e));
			//LOGGER.error("Error in getQuotation"+userId, e);
		}
		return lQuotationBean;
	
	}

	@Override
	public List<QuotationBean> getPhcPort(String customer) {
		List<QuotationBean> list = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CustomerRateReqQueryUtil.GET_PHC_PAYER, new Object[] { customer  });
			// bean.getPol(), bean.getPod(),
			for (Map row : rows) {
				QuotationBean lQuotationBean = new QuotationBean();
				lQuotationBean.setId(String.valueOf(row.get("payer_code")));
				lQuotationBean.setText(String.valueOf(row.get("payer_short_name")) + "-" + String.valueOf(row.get("payer_name")));
				lQuotationBean.setPayername(String.valueOf(row.get("payer_name")));
				lQuotationBean.setAddress(String.valueOf(row.get("payeraddress")));
				lQuotationBean.setPayment(checkData(String.valueOf(row.get("payment_center"))));
				list.add(lQuotationBean);

			}
			if(list.size()==0){
				 rows = jdbcTemplate.queryForList(QuotationQueryUtil.getPayerList, new Object[] {});

				for (Map row : rows) {
					QuotationBean bean = new QuotationBean();
					bean.setId((String) row.get("payer_code"));
					bean.setText((String) row.get("payer_short_name") + "-" + (String) row.get("payer_name"));  

					list.add(bean);

				}
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
	
		}
		return list;
	}

	@Override
	public String checkpayerinrateReq(String quotation, int qppid) {
		String alertmsg="";
		int count=0;
		String wherecon="";
		if(qppid!=0){
			wherecon =" qpp_id="+qppid;
		}
		count = jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.GETPAYEREIST,new Object[]{quotation}, Integer.class);
			 if(count>0){
				 alertmsg="Payer not updated in customer rate req";
			 }
		return alertmsg;
	}

	
	public String rateQuotCom(String quotation) {
		String html="";
		try{
		     List<Map<String, Object>>	 rows = jdbcTemplate.queryForList(QuotationQueryUtil.RATE_QUOT_COMP, new Object[] {quotation});
				for (Map row : rows) {
				
					if(!checkData(String.valueOf(row.get("D20_com"))).isEmpty() || 
							!checkData(String.valueOf(row.get("D40_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("D45_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M20_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M40_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M45_com"))).isEmpty()
							){
						html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tbody  style=\"border: 1px solid black;\"><tr>";
					html=html+"<td  colspan=2><b>Quotation No:</b></td><td  colspan=2>"+row.get("quotation_no")+"</td></tr> ";
					html=html+"<tr><td  colspan=2> <b>POL : </b></td><td  colspan=2>"+row.get("pol")+"</td></tr>";
					html=html+"<tr><td  colspan=2><b> POD : </b></td><td  colspan=2>"+row.get("pod")+"</td></tr>";
					html=html+"<tr><td  colspan=2> <b>Customer :</b> </td><td  colspan=2>"+row.get("Customer")+"</td></tr>";
					html=html+"<tr><td colspan=4> <b>Quotation Rate and Rate Control Comparison</b> </td></tr><tr><td colspan=2>";
					
					html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tr style='background: rgb(211, 190, 214)'>";
					html=html+"<th style=\"border: 1px solid black;\">Type/Size</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >Quot</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >RATE CONTROL FLOOR</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >RATE CONTROL CEIL</th>";
					html=html+"</tr>";
					
					
					if(!checkData(String.valueOf(row.get("D20_com"))).isEmpty()){
						html=html+"<tr>";
						html=html+"<td style=\"border: 1px solid black;\">D20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("D40_com"))).isEmpty()){
						html=html+"<tr>";
						html=html+"<td style=\"border: 1px solid black;\">D40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("D45_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M20_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M40_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40_ceil")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M45_com"))).isEmpty()){
						html=html+"<tr>";
						html=html+"<td style=\"border: 1px solid black;\">M45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45_floor")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45_ceil")+"</td>";
						html=html+"</tr>";
					}
					 
					html=html+"</table><td></tr>";
					html=html+" </tbody></table>";
				
					html=html+" </table>";
					html=html+" <br><br>";
					}
					
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return html;
	}
	
	public String rateQuotComSin(String quotation) {
		String html="";
		try{
		     List<Map<String, Object>>	 rows = jdbcTemplate.queryForList(QuotationQueryUtil.RATE_QUOT_COMP_SIN, new Object[] {quotation});
				for (Map row : rows) {
					if(!checkData(String.valueOf(row.get("D20_com"))).isEmpty() || 
							!checkData(String.valueOf(row.get("D40_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("D45_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M20_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M40_com"))).isEmpty() ||
							!checkData(String.valueOf(row.get("M45_com"))).isEmpty()
							){
						html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tbody  style=\"border: 1px solid black;\"><tr>";
					html=html+"<td><b>Quotation No:</b></td><td>"+row.get("quotation_no")+"</td></tr> ";
					html=html+"<tr><td> <b>POL : </b></td><td>"+row.get("pol")+"</td></tr>";
					html=html+"<tr><td><b> POD : </b></td><td>"+row.get("pod")+"</td></tr>";
					html=html+"<tr><td> <b>Customer :</b> </td><td>"+row.get("Customer")+"</td></tr>";
					html=html+"<tr><td> <b>Quotation Type :</b> </td><td>"+row.get("quotation_type")+"</td></tr>";
					if(checkData(String.valueOf(row.get("quotation_type"))).equals("ONEOFF")){
						html=html+"<tr><td> <b>Vessel :</b> </td><td>"+row.get("Vessel")+"</td></tr>";
						html=html+"<tr><td> <b>Voyage :</b> </td><td>"+row.get("voyage")+"</td></tr>";
					}
					html=html+"<tr><td colspan=2> <b>Quotation Rate and Rate Control Comparison</b> </td></tr><tr><td colspan=2>";
					
					html=html+"<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
					html=html+"<tr style='background: rgb(211, 190, 214)'>";
					html=html+"<th style=\"border: 1px solid black;\"  >Type/Size</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >Quot</th>";
					html=html+"<th style=\"border: 1px solid black;\"  >RATE CONTROL FLOOR</th>";
					html=html+"</tr>";
				
					
							
					if(!checkData(String.valueOf(row.get("D20_com"))).isEmpty()){
					 
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d20_floor_rate")+"</td>";
						html=html+"</tr>";
						
					}
					if(!checkData(String.valueOf(row.get("D40_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d40_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("D45_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">D45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("d45_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M20_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M20</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m20_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M40_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M40</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m40_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					if(!checkData(String.valueOf(row.get("M45_com"))).isEmpty()){
						html=html+"<tr >";
						html=html+"<td style=\"border: 1px solid black;\">M45</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45")+"</td>";
						html=html+"<td style=\"border: 1px solid black;text-align:right;\">"+row.get("m45_floor_rate")+"</td>";
						html=html+"</tr>";
					}
					html=html+"</table><td></tr>";
					html=html+" </table>";
					html=html+"<br>";
					html=html+"<br></tbody>";
					html=html+"</table> <br><br>";
					}
				}
		}catch(Exception e){
			e.printStackTrace();
		}
		return html;
	}

@Override
public String SINQuotationPayer(String quotation ,int qppid)
{
	String result="";
	try{
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		 

String query ="select cust_rate_req_port_pair.terms_of_shipment,cust_rate_req_port_pair.sector,pol,pod,cust_rate_req_port_pair.shipper_id,mlo_id,"
		+ " quotation_type,voyage,vessel,"+
" to_char(valid_from,'dd-mm-yyyy') valid_from,to_char(valid_till,'dd-mm-yyyy') valid_till,is_trans from cust_rate_req,cust_rate_req_port_pair"+ 
" where cust_rate_req.quotation_no=cust_rate_req_port_pair.quotation_no and cust_rate_req_port_pair.quotation_no=?";
if(qppid>0){
	query=query+" and cust_rate_req_port_pair.qpp_id="+qppid;
}
List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query , new Object[] {quotation});
for (Map row1 : rows1) { 
	String quotationType=checkData(String.valueOf(row1.get("quotation_type")));
	String validfrom=checkData(String.valueOf(row1.get("valid_from")));
	String validtill=checkData(String.valueOf(row1.get("valid_till")));
	String voyage=checkData(String.valueOf(row1.get("voyage")));
	String shipment=checkData(String.valueOf(row1.get("terms_of_shipment")));
	String shipperId=checkData(String.valueOf(row1.get("shipper_id")));
	String pod=checkData(String.valueOf(row1.get("pod")));
	String pol=checkData(String.valueOf(row1.get("pol")));
	String mlo=checkData(String.valueOf(row1.get("mlo_id")));
	String trans=checkData(String.valueOf(row1.get("is_trans")));
	String sallinrate="N";
	String sector=checkData(String.valueOf(row1.get("sector")));
	String wherecondition="";
	wherecondition=" AND (is_private is null or is_private ='' or is_private ='N')";
	if(quotationType.equals("ONEOFF")){
		wherecondition=" AND quotation.voyage='"+voyage+"'";
	}else if(!quotationType.equals("ONGOING")){
		wherecondition=" AND quotation_port_pair.terms_of_shipment='"+shipment+"'"   ;
	}
	String subValidTo=null,subValidFrom=null;
	if(!checkData(validfrom).isEmpty()){
		subValidFrom=validfrom;
	}
	if(!checkData(validfrom).isEmpty()){
		subValidTo=validtill;
	}
	
	wherecondition =wherecondition + " ";
	List<Map<String, Object>> rows = jdbcTemplate.queryForList(QuotationQueryUtil.QUOTATION_PAYER_SIN +wherecondition, new Object[] {  sector, pol,
			pod, shipperId, mlo, quotationType, trans, sallinrate  });
	if(rows.size()>0){
		for (Map row : rows) { 
			result = row.get("quotation_no")+"  Quotation is Available  with customer "+row.get("customer")+" and payer "+row.get("payer")+". ";
		}
	}else{
		result="";
	}

}
		 
	}catch(Exception e){
		e.printStackTrace();
	}
	
	return result;
 
}

@Override
public void updateRemarks(List<QuotationBean> list) {
	 try{
		 for(QuotationBean bean:list){
			 for(int i=0;i<bean.getCharges().size();i++){
			
					HashMap map = (HashMap) bean.getCharges().get(i);
					ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
					
				 for(int j=0;j<chargesDetails.size();j++){
					 HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					 
					 jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_REMARKS, new Object[] { objchargesDetails.get("remarks") , bean.getQuotationNo(),objchargesDetails.get("qpp_id")  });
				 }
				 
			 }
			
		 }
	
	 }catch(Exception e){
			e.printStackTrace();
		}
	
}

@Override
public boolean getCustCategory(String customer) {
	boolean cat =false;
	try {

		int j =jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.get_cust_category, new Object[] {customer},Integer.class);

		if (j>0)
		{
			cat = true;
		}
	} catch (DataAccessException e) {
		//LOGGER.error("Error in getPort", e);

	}
	return cat;
}

@Override
public int getcentralizedmlo(String mloCode) {
	// TODO Auto-generated method stub
	int count = 0;
	try {
		count = jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.GetcenteralizedMloCount, new Object[] {mloCode},Integer.class);
	} catch(Exception e) {
		e.printStackTrace();
	}
	return count;
}

@Override
public int getcentralizedUser(String userId) {
	// TODO Auto-generated method stub
	int count = 0;
	try {
		count = jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.GetcenteralizedUserCount, new Object[] {userId},Integer.class);
	} catch(Exception e) {
		e.printStackTrace();
	}
	return count;
}

@Override
public String getOneoffCheckUser(String quotationNo, String quotationType) {
	// TODO Auto-generated method stub
	String user = "";

	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	String userId = userDetails.getUserId();
	try {

		if (!(userId.equals("E1086") || userId.equals("E1342") || userId.equals("E1098") || userId.equals("E1230") || userId.equals("E1156")
		   || userId.equals("E907") || userId.equals("E1447") || userId.equals("E1384") || userId.equals("E1197") || userId.equals("E1276")
		   || userId.equals("E807") || userId.equals("E1227") || userId.equals("E1382") || userId.equals("E1339") || userId.equals("E1405")
		   || userId.equals("E1434") || userId.equals("E1373") || userId.equals("E1081") || userId.equals("E1196") || userId.equals("E1459")
		   || userId.equals("E640") || userId.equals("E276") || userId.equals("M001"))) {
			user = jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.getOneoffCheckUser,
					new Object[] { quotationNo, quotationType }, String.class);

			if (user.equals(userId)) {
				user = "";
			} else {
				user = "The creator and updater of the ONEOFF CRR are different users; the CRR was not updated";
			}
		}

	} catch (Exception e) {
		e.printStackTrace();
	}
	return user;
}


@Override
public CustomerRateReqBean getValidDateRange(String voyageCode,String pol) {
	CustomerRateReqBean resultbean = new CustomerRateReqBean();
	try {

		resultbean = jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.getValidDateRange,new Object[] {voyageCode,pol}, new BeanPropertyRowMapper<>(CustomerRateReqBean.class));
	} catch (DataAccessException e) {
		e.printStackTrace();
	}
	return resultbean;
}

@Override
public CustomerRateReqBean getSector(String voyage) {
	CustomerRateReqBean resultbean = new CustomerRateReqBean();
	try {

		resultbean = jdbcTemplate.queryForObject(CustomerRateReqQueryUtil.getSector,new Object[] {voyage}, new BeanPropertyRowMapper<>(CustomerRateReqBean.class));
	} catch (DataAccessException e) {
		e.printStackTrace();
	}
	return resultbean;
}


}
