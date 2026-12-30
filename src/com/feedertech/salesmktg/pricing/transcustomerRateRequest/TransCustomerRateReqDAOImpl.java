package com.feedertech.salesmktg.pricing.transcustomerRateRequest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqQueryUtil;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.transquotnew.TransQuotSelBean;
import com.feedertech.salesmktg.transquotnew.TransQuotSelQueryUtil;

@Repository
public class TransCustomerRateReqDAOImpl implements TransCustomerRateReqDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransCustomerRateReqDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public List<HashMap<String,Object>> getTSTHCCOST() {

		List<HashMap<String,Object>> list=new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_TRANS_THC_DATA);
			

			for (Map row : rows) {
				HashMap<String,Object> mapdata = new HashMap<>();
				mapdata.put("ACCOUNT_HEAD",String.valueOf(row.get("account_head")));
				mapdata.put("m20",Double.parseDouble(checkDoubleData((String.valueOf(row.get("M20"))))));
				mapdata.put("m40",Double.parseDouble(checkDoubleData(String.valueOf(row.get("M40")))));
				mapdata.put("m45",Double.parseDouble(checkDoubleData(String.valueOf(row.get("M45")))));
				mapdata.put("d20",Double.parseDouble(checkDoubleData(String.valueOf(row.get("D20")))));
				mapdata.put("d40",Double.parseDouble(checkDoubleData(String.valueOf(row.get("D40")))));
				mapdata.put("d45",Double.parseDouble(checkDoubleData(String.valueOf(row.get("D45")))));
				list.add(mapdata);
			}

		} catch (Exception e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public List<CommonUtilityBean>  getSinPort(){
		List<CommonUtilityBean> lCommonUtilityBean=new ArrayList<>();
		try {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);	
		
		lCommonUtilityBean = jdbcTemplate.query(TransCustomerRateReqQueryUtil.SIN_PORTS, new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		
		} catch (Exception e) {
			//LOGGER.error("Error in getPort", e);
			e.printStackTrace();
		}
		return lCommonUtilityBean;
	}
	@Override
	public List<QuotationBean> getTransCRRList(int limit, int offset) {
		List<QuotationBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String query=TransCustomerRateReqQueryUtil.GET_CUSTOMER_RATE_REQ_LIST;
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
				 query= query+ " and a.created_by in ('"+userId+"')";
				 }
			 } 
			 
			 if(userId.equals("E171") || userId.equals("E512") || userId.equals("E511") || userId.equals("E172"))
			 {
				 query= query+ " and  a.created_by in ('E171','E511','E512','E172')";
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
			 
			 query =query+" order by QPP.VALID_TILL desc nulls first ) a  limit 100";
			 
			 //System.out.println(query);
			lQuotationBean = jdbcTemplate.query(query,new Object[]{userId}, new BeanPropertyRowMapper<>(
					QuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getTransQuotList", e);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3498","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lQuotationBean;
	}
	
	@Override
	public synchronized List<TransQuotSelBean> save(TransQuotSelBean lTransQuotBean,int flag) throws Exception {

		String quotationNo = generateQuotationNo();
		System.out.println("--------------" + quotationNo);
		List<TransQuotSelBean> list = new ArrayList<>();
		try {
			String issueDate = lTransQuotBean.getDataOfIssues();
			String mloId = lTransQuotBean.getMlo();
			String remarks = lTransQuotBean.getRemarks();
			String currencyCode = lTransQuotBean.getCurrencyCode();
			String exchangeRate = "1.0";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String payerCode = lTransQuotBean.getPayerName();
			String quotationType = lTransQuotBean.getQuotationType();
			String vessel = lTransQuotBean.getVessel();
			String voyage = lTransQuotBean.getVoyage();
			String teus = lTransQuotBean.getTeus();
			int projVolume = checkIntegerData(lTransQuotBean.getProjVolume());
			String oldQuotation = lTransQuotBean.getOldQuotation();
			String containerType = lTransQuotBean.getContainerType();
			String containerTypeBilling = lTransQuotBean.getContainerTypeBilling();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String allinrate = lTransQuotBean.isAllinrate() ? "Y" : "N";
			String prmoc = lTransQuotBean.isPrmoc()? "Y" : "N";
			String t_s_jal_act = lTransQuotBean.isTsJalAc() ? "Y" : "N";
			String strDate = sm.format(new Date());
			String phcpayer = lTransQuotBean.getPhcPayer();
			lTransQuotBean.setCustEmailId(userDetails.getEmail());
			String email =lTransQuotBean.getCustEmailId();
			String subslot = lTransQuotBean.getSubslot();
			String refQuotationNo = lTransQuotBean.getRefQuotationNo();
			remarks = checkData(remarks) + " " + " <> C.D:" + strDate + " C.B:" + userId;
		 
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ, new Object[] { quotationNo, issueDate, mloId, remarks, currencyCode, 1,
					userId, "Y", vessel, voyage, quotationType, email,payerCode,phcpayer,prmoc,allinrate,teus,containerType,containerTypeBilling,subslot,t_s_jal_act,lTransQuotBean.getWoNo(),projVolume});
			
			if(refQuotationNo != null) {
				jdbcTemplate.update(TransCustomerRateReqQueryUtil.UPDATE_REF_CONVERTED_QUOTE, new Object[] {refQuotationNo, quotationNo});
			}

			saveQuotationPortPair(lTransQuotBean, quotationNo, payerCode,phcpayer,flag);

			/*List<TransQuotSelBean> listport = editQuotationSummary(quotationNo);

			String json = new Gson().toJson(listport);

			lTransQuotBean.setTsData(json);

			UserLog userLog = userlogDao.userLogForInsert(lTransQuotBean, quotationNo, userId);
			auditLogDao.auditLogForInsert(lTransQuotBean, userLog, null);
			lTransQuotBean.setQuotationNo(quotationNo);*/
			String checkrateCom="";
			/*if(userDetails.getCompanyCode().equals("C0003")){
				checkrateCom= rateQuotComSin(quotationNo); 
			}*/
			lTransQuotBean.setCompareRQ(checkrateCom);
			lTransQuotBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			 
			throw e;
		}
		list.add(lTransQuotBean);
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
	public List<TransQuotSelBean> update(TransQuotSelBean lTransQuotBean,int savetype) throws Exception {

		String quotationNo = lTransQuotBean.getQuotationNo();
		System.out.println("--------------" + quotationNo);
		List<TransQuotSelBean> list = new ArrayList<>();
		try {
			 
			String mloId = lTransQuotBean.getMlo();
			String remarks = lTransQuotBean.getRemarks();
			 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String payerCode = lTransQuotBean.getPayerName();
			String quotationType = lTransQuotBean.getQuotationType();
			String updatehistory = lTransQuotBean.getUpdateHistory();
			String vessel = lTransQuotBean.getVessel();
			String voyage = lTransQuotBean.getVoyage();		
			String currencyCode = lTransQuotBean.getCurrencyCode();
			String prmoc = lTransQuotBean.isPrmoc()? "Y" : "N";
			String t_s_jal_act = lTransQuotBean.isTsJalAc() ? "Y" : "N";
			String containerType=lTransQuotBean.getContainerType();
			String containerTypeBilling = lTransQuotBean.getContainerTypeBilling();
			String teus=lTransQuotBean.getTeus();
			int projVolume = checkIntegerData(lTransQuotBean.getProjVolume());
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");			 
			String strDate = sm.format(new Date());
			String phcpayer = lTransQuotBean.getPhcPayer();
			lTransQuotBean.setCustEmailId(userDetails.getEmail());
			String email =lTransQuotBean.getCustEmailId();
			String allinrate = lTransQuotBean.isAllinrate() ? "Y" : "N";
			String subslot = lTransQuotBean.getSubslot();
			String woNo = lTransQuotBean.getWoNo();
			String customerdate = lTransQuotBean.getCustomerapprovedate();
			
			if(customerdate ==null || customerdate.isEmpty()) {
				customerdate=null;
			}
			
			
			remarks = checkData(remarks) +" "+checkData(updatehistory)+ " " + " <> M.D:" + strDate + " M.B:" + userId;
		 
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.UPDATE_CUST_RATE_REQ, new Object[] {  mloId, remarks, currencyCode, 1,
					userId, "Y", vessel, voyage, quotationType, email,payerCode,phcpayer,prmoc,allinrate,teus,containerType,containerTypeBilling,subslot,t_s_jal_act,woNo,customerdate,projVolume,quotationNo});
			
			

			jdbcTemplate.update(TransCustomerRateReqQueryUtil.DELETE_SERVICE, new Object[] { quotationNo });
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.DELETE_CHARGES, new Object[] { quotationNo });
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.DELETE_TOTAL_CHARGES, new Object[] { quotationNo });
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.DELETE_PORT_PAIR, new Object[] { quotationNo });
			


			saveQuotationPortPair(lTransQuotBean, quotationNo, payerCode,phcpayer,savetype);

			String checkrateCom="";
			/*if(userDetails.getCompanyCode().equals("C0003")){
				checkrateCom= rateQuotComSin(quotationNo); 
			}*/
			lTransQuotBean.setCompareRQ(checkrateCom);	
			lTransQuotBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			 
			throw e;
		}
		list.add(lTransQuotBean);
		return list;
	}
	public void saveQuotationPortPair(TransQuotSelBean lTransQuotBean, String quotationNo, String payer,String phcpayer,int saveType)  throws Exception  {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList chargesDetails = lTransQuotBean.getChargesDetails();

			if(saveType==1){
				////ISO based///
				
				for (int j = 0; j < chargesDetails.size(); j++) {
					String polPorts ="",podPorts =""; 
					int k = j;
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					if( objchargesDetails.get("pol").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") && ((ArrayList)objchargesDetails.get("pol")).size()>=1 ){
						for(int sb=0;sb<((ArrayList)objchargesDetails.get("pol")).size();sb++){
							HashMap polsub = (HashMap) (((ArrayList)objchargesDetails.get("pol")).get(sb));
							polPorts = polPorts.isEmpty() ? (polsub.get("id")).toString():polPorts+","+(polsub.get("id"));					
						}
					}
					String[] portquotegen = null;
					if(!polPorts.isEmpty()){
						portquotegen = polPorts.split(",");	
					}
					
					
					////for pod multiple
					if( objchargesDetails.get("fpod").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") && ((ArrayList)objchargesDetails.get("fpod")).size()>=1 ){
						for(int sb=0;sb<((ArrayList)objchargesDetails.get("fpod")).size();sb++){
							HashMap podsub = (HashMap) (((ArrayList)objchargesDetails.get("fpod")).get(sb));
							podPorts = podPorts.isEmpty() ? (podsub.get("id")).toString():podPorts+","+(podsub.get("id"));					
						}
					}
					String[] podquotegen = null;
					if(!podPorts.isEmpty()){
						podquotegen = podPorts.split(",");	
					}
					if( (portquotegen!=null && portquotegen.length>=1) || (podquotegen!=null && podquotegen.length>=1) ){
						for(String polgen : portquotegen){
							for(String podgen : podquotegen){
								HashMap tmpObj = (HashMap) ((HashMap) chargesDetails.get(j)).clone() ;
								tmpObj.put("pol", polgen );
								tmpObj.put("fpod", podgen);
								chargesDetails.add(tmpObj);								
							}
						}	
					}
				}
				
				////removal of multiple port pair obj////
				for (int j = chargesDetails.size()-1; j >=0; j--) {
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					if( ( objchargesDetails.get("pol").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") || objchargesDetails.get("fpod").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") ) &&
							(((ArrayList)objchargesDetails.get("pol")).size()>=1 || ((ArrayList)objchargesDetails.get("fpod")).size()>=1)  ){
						chargesDetails.remove(j);
					}
//					if( ( objchargesDetails.get("pol").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") && objchargesDetails.get("fpod").getClass().toString().equalsIgnoreCase("class java.util.ArrayList") ) &&
//							(((ArrayList)objchargesDetails.get("pol")).size()==1 || ((ArrayList)objchargesDetails.get("fpod")).size()==1)  ){
//						HashMap tmpObj = (HashMap) ((HashMap) chargesDetails.get(j)).clone() ;
//						tmpObj.put("pol", ((HashMap)(((ArrayList)objchargesDetails.get("pol")).get(0))).get("id") );
//						tmpObj.put("fpod", ((HashMap)(((ArrayList)objchargesDetails.get("fpod")).get(0))).get("id"));
//						chargesDetails.remove(j);
//						chargesDetails.add(tmpObj);
//					}
				}
				
				//////handson data////
				for (int j = 0; j <chargesDetails.size(); j++) {
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson00");
					ArrayList handsonData1 = (ArrayList) objchargesDetails.get("handson10");
					ArrayList handsonresult = (ArrayList) objchargesDetails.get("handsonresult0");
					for (int sj = 0; sj <chargesDetails.size(); sj++) {
						if(handsonData==null){
							handsonData = (ArrayList) objchargesDetails.get("handson0"+sj);
						}else{
							///if handlson available loops breaks 
							break;
						}
					}
					for (int sj = 0; sj <chargesDetails.size(); sj++) {
						if(handsonData1==null){
							handsonData1 = (ArrayList) objchargesDetails.get("handson1"+sj);
						}else{
							///if handlson available loops breaks 
							break;
						}
					}
					for (int sj = 0; sj <chargesDetails.size(); sj++) {
						if(handsonresult==null){
							handsonresult = (ArrayList) objchargesDetails.get("handsonresult"+sj);
						}else{
							///if handlson available loops breaks 
							break;
						}
					}
					
					objchargesDetails.put("handson"+0+j, handsonData );
					objchargesDetails.put("handson"+1+j, handsonData1 );
					objchargesDetails.put("handsonresult"+j, handsonresult );
				}

			}
			
			for (int j = 0; j < chargesDetails.size(); j++) {
	
				int k = j;
				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
			//	if(checkData(String.valueOf(objchargesDetails.get("status"))).equals("WAITING")){
				ArrayList pot = (ArrayList) objchargesDetails.get("potList");
				ArrayList handsonData = (ArrayList) objchargesDetails.get("handson0" + j);
				ArrayList handsonresult = (ArrayList) objchargesDetails.get("handsonresult" + j);

				ArrayList service = (ArrayList) objchargesDetails.get("service");
				boolean flag = insertQuotationCharges(quotationNo, k + 1, handsonData, 1);
				
				jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_SERVICE, new Object[] { quotationNo, k + 1, service.get(0), 1 });
				ArrayList lflag = new ArrayList();
				lflag.add(flag);
				for (int p = 0; p < pot.size(); p++) {
					HashMap objpot = (HashMap) pot.get(p);
					 
					int s = p + 1;
					ArrayList handsonDatas = (ArrayList) objchargesDetails.get("handson" + s + j);
					flag = insertQuotationCharges(quotationNo, k + 1, handsonDatas, p + 2);
					jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_SERVICE, new Object[] { quotationNo, k + 1, service.get(p + 1),
							p + 2 });
					lflag.add(flag);

				}
				
				flag = insertQuotationTotalCharges(quotationNo, k + 1, handsonresult, 1);

				System.out.println(lflag.contains(true));
				if (lflag.contains(true)) {
					
					

					insertQuotationPortPair(objchargesDetails, quotationNo, k + 1, payer,phcpayer);
			//	}
				}
			}

		} catch (Exception e) {
			 
			 throw e;
		}
	}
	
	private boolean insertQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception {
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
						int count = StringUtils.countMatches(surName, "-");
						String arr[] = surName.split("-");
						if (count>1 && (checkData(surName).contains("DISCHARGE") || checkData(surName).contains("LOADING"))) {
							String lastToken = surName.substring( 0,surName.lastIndexOf("-"));
							surchargeCode = findAccountHead(lastToken);
							type = "-" + arr[2];
						} else {
							surchargeCode = findAccountHead(arr[0]);
							type = "-" + arr[1];
						}
					}

				} else if (!checkData(surName).isEmpty()) {
					surchargeCode = findSurchargeCode(surName);
				}

				double quantityValue = 0.0;
				if (surName != null && !surchargeCode.isEmpty()) {
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					double quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20"))));
					double quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40"))));
					double quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45"))));
					double quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20"))));
					double quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40"))));
					double quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45"))));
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

					jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_CHARGES, new Object[] { quotationNumber, qppId, surchargeCode,
							quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
							quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20, quantityValue_RI40,
							transId, type, nilvalue });

				 
				}
				

			}

		} catch (Exception se) {
			
			 throw se;
		}
		return flag;
	}
	
	private boolean insertQuotationTotalCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception{
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");

				double quantityValue = 0.0;
				if (!checkData(surName).isEmpty() && !checkData(surName).startsWith("OF")
						&& !checkData(surName).contains("T/S THC")) {

					surchargeCode = checkData(surName).equals("TOTAL OF AND TRANSHIPMENT THC") ? findSurchargeCode("OF")
							: findSurchargeCode(checkData(surName));

					surName = checkData(surName).equals("OF AND TRANSHIPMENT THC") ? "OF" : surName;
					if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {
						

						double quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20"))));
						double quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40"))));
						double quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45"))));
						double quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20"))));
						double quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40"))));
						double quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45"))));
						double quantityValue_OOG20 = 0.0;
						double quantityValue_OOG40 = 0.0;
						double quantityValue_R20 = 0.0;
						double quantityValue_R40 = 0.0;
						double quantityValue_RI20 = 0.0;
						double quantityValue_RI40 = 0.0;
					 
						String nilvalue = checkData(String.valueOf(handMap.get("nilvalues")));

						if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0)
								|| (quantityValue_D40 != 0.0) || (quantityValue_D45 != 0.0) || nilvalue.equals("NIL")) {

							if (nilvalue.equals("NIL")) {
								quantityValue_M20 = -1;
								quantityValue_M40 = -1;
								quantityValue_M45 = -1;
								quantityValue_D20 = -1;
								quantityValue_D40 = -1;
								quantityValue_D45 = -1;
							}
							flag = true;

						/*	jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_TOTAL_CHARGES, new Object[] { quotationNumber,
									qppId, surchargeCode, quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20,
									quantityValue_D40, quantityValue_D45, quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20,
									quantityValue_R40, quantityValue_RI20, quantityValue_RI40, transId, nilvalue });
							*/
							

						}

					}
				}

			}
			
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_TOTAL_CHARGES_OF, new Object[] { quotationNumber,
					qppId   });
			jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_TOTAL_CHARGES_OTHER, new Object[] { quotationNumber,
					qppId   });


			jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.UPDATE_CRR_NIL_VALUE, new Object[] { quotationNumber, qppId });
		} catch (Exception se) {
			
			throw se;
		}
		return flag;
	}
	
	private void insertQuotationPortPair(HashMap quotationDetail, String quotationNo, int qppId, String payer,String phcpayer)  throws Exception {

		String validFromDate = null;

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String subValidTo=null,subValidFrom=null;
			if(!checkData((String) quotationDetail.get("subValidfroms")).isEmpty()){
				subValidFrom=(String) quotationDetail.get("subValidfroms");
			}
			if(!checkData((String) quotationDetail.get("subValidTos")).isEmpty()){
				subValidTo=(String) quotationDetail.get("subValidTos");
			}
			
			
		 
		 	jdbcTemplate.update(TransCustomerRateReqQueryUtil.INSERT_CUST_RATE_REQ_PORTPAIR, new Object[] { qppId, quotationNo, 1,
					(String) quotationDetail.get("pol"), (String) quotationDetail.get("fpod"), (String) quotationDetail.get("pot1"), null, "SOC",
					subValidFrom, subValidTo, (String) quotationDetail.get("payer"),
					(String) quotationDetail.get("termsofshipment"), null, checkData(String.valueOf(quotationDetail.get("remarks"))),checkData(String.valueOf(quotationDetail.get("status"))),checkData(phcpayer),
					(String) quotationDetail.get("pot2"), (String) quotationDetail.get("pot3"), (String) quotationDetail.get("pot4"),(String)quotationDetail.get("autoapprove"),
					getDoubleData(String.valueOf(quotationDetail.get("qty1"))),
					getDoubleData(String.valueOf(quotationDetail.get("qty2"))),
					getDoubleData(String.valueOf(quotationDetail.get("qty3"))),
					getDoubleData(String.valueOf(quotationDetail.get("rate1"))),
					getDoubleData(String.valueOf(quotationDetail.get("rate2"))),
					getDoubleData(String.valueOf(quotationDetail.get("rate3"))),(String) quotationDetail.get("pricingremarks") });
			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE, new Object[] { checkData(String.valueOf(quotationDetail.get("status"))), quotationNo });
		} catch (Exception e) {
		 
			 throw e;
		}
	}
	
	@Override
	public List<TransQuotSelBean> edit(String quotation) {
		List<TransQuotSelBean> list = new ArrayList<>();
		TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CUSTOMER_RATE_REQ, new Object[] { quotation });

			for (Map row : rows) {
				lTransQuotBean.setQuotationNo(quotation);
				lTransQuotBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lTransQuotBean.setMloName(checkData((String) row.get("mlo_name")));
				lTransQuotBean.setMlo(checkData((String) row.get("mlo_code")));
				lTransQuotBean.setRemarks(checkData((String) row.get("remarks")));
				lTransQuotBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lTransQuotBean.setExchangeRate(checkData((String) row.get("RATE")));
				lTransQuotBean.setPayerName(checkData((String) row.get("payer_code")));
				lTransQuotBean.setQuotationType((checkData((String) row.get("quotation_type"))));
				lTransQuotBean.setVessel(checkData((String) row.get("Vessel")));
				lTransQuotBean.setVoyage(checkData((String) row.get("voyage")));
				lTransQuotBean.setApproveby(checkData((String) row.get("APPROVED_BY")));
				lTransQuotBean.setUpdateHistory(checkData((String) row.get("updation_history")));
				lTransQuotBean.setPhcPayer(checkData((String) row.get("phc_payer")));	
				lTransQuotBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("call_in_rate"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setCustEmailId(checkData((String) row.get("EMAIL_ID")));
				lTransQuotBean.setPayername(checkData((String) row.get("payer_code")));
				lTransQuotBean.setPrmoc(Boolean.valueOf(checkData(String.valueOf(row.get("is_prmoc"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setTsJalAc(Boolean.valueOf(checkData(String.valueOf(row.get("t_s_jal_actc"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setTeus(checkData((String) row.get("crr_teus")));
				lTransQuotBean.setProjVolume(checkData((String) row.get("crr_proj_volume")));
				lTransQuotBean.setContainerType(checkData((String) row.get("container_type"))); 
				lTransQuotBean.setContainerTypeBilling(checkData((String) row.get("container_type_billing"))); 
				lTransQuotBean.setSubslot(checkData((String) row.get("sub_slot")));
				lTransQuotBean.setSlotname(checkData((String) row.get("slotname")));
				lTransQuotBean.setCustomerapprovedate(checkData((String) row.get("customerapprovedate")));
				lTransQuotBean.setFiles(fetchFileName(quotation));
			}
			editDetails(quotation, lTransQuotBean);
			list.add(lTransQuotBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	public void editDetails(String quotation, TransQuotSelBean bean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TransQuotSelBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CUST_RATE_REQ_PORT_PAIR, new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
				lTransQuotBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lTransQuotBean.setPod(checkData((String) row.get("pod")));
				lTransQuotBean.setPol(checkData((String) row.get("pol")));
				lTransQuotBean.setValidFrom(checkData((String) row.get("validfrom")));
				lTransQuotBean.setValidTill(checkData((String) row.get("validtill")));
				lTransQuotBean.setActive(checkData((String) row.get("active")));
				lTransQuotBean.setSectorCode(checkData((String) row.get("sector")));
				lTransQuotBean.setSectorName(checkData((String) row.get("sector_name")));
				lTransQuotBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				lTransQuotBean.setReqStatus(checkData((String) row.get("status")));
				lTransQuotBean.setCreated_quot_no(checkData((String) row.get("created_quot_no")));
				lTransQuotBean.setPricingremarks(checkData((String) row.get("cust_pricing_remarks")));
			 
				ArrayList<Object> pot = new ArrayList<>();
				if(!checkData((String) row.get("pot")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot")));
					lTransQuotBean.setPot(checkData((String) row.get("pot")));
					pot.add(map);
				}if(!checkData((String) row.get("pot_2")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot_2")));
					lTransQuotBean.setPot2(checkData((String) row.get("pot_2")));
					pot.add(map);
				}if(!checkData((String) row.get("pot_3")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot_3")));
					lTransQuotBean.setPot3(checkData((String) row.get("pot_3")));
					pot.add(map);
				}if(!checkData((String) row.get("pot_4")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot_4")));
					lTransQuotBean.setPot4(checkData((String) row.get("pot_4")));
					pot.add(map);
				}
				lTransQuotBean.setQty1(getDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lTransQuotBean.setRate1(getDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lTransQuotBean.setQty2(getDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lTransQuotBean.setRate2(getDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lTransQuotBean.setQty3(getDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lTransQuotBean.setRate3(getDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				
				ArrayList service = getQuotationService(quotation, lTransQuotBean);
				ArrayList hadson = new ArrayList();

				ArrayList hanson = editCharges(quotation, lTransQuotBean, i, pot);
				lTransQuotBean.setServiceList(service);
				lTransQuotBean.setPotList(pot);
				lTransQuotBean.setHandson(hanson);

				list.add(lTransQuotBean);
				TransQuotSelBean be = new TransQuotSelBean();
				be.setChargesDetails(list);
				ArrayList<TransQuotSelBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	private ArrayList editCharges(String quotation, TransQuotSelBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		HashMap map = new HashMap();

		ArrayList list = editQuotationHandSon(quotation, lTransQuotBean, 1);
		map.put("handson0" + chargedet, list);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			list = editQuotationHandSon(quotation, lTransQuotBean, i + 2);
			map.put("handson" + j + chargedet, list);
		}

		list = getQuotationHandSon(quotation, lTransQuotBean);
		map.put("handsonresult" + chargedet, list);
		result.add(map);
		return result;

	}
	
	public ArrayList editQuotationHandSon(String quotation, TransQuotSelBean lTransQuotBean, int transId) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";
			HashMap map = new HashMap();
			if (lTransQuotBean.getTermsofshipment().equals("FIFO")) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CHARGES_SUR, new Object[] { quotation,
						lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(),
						String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();
					if(checkData((String) row.get("NIL_VAL")).equals("NIL")){
						map.put("Type", row.get("sur_name"));
						map.put("M20", 0);
						map.put("M40", 0);
						map.put("M45", 0);
						map.put("D45", 0);
						map.put("D20", 0);
						map.put("D40", 0);
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}else{
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
					

					hanson.add(map);
				}
			} else {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CHARGES_FICY, new Object[] { quotation,
						lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(),
						String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();
					if(checkData((String) row.get("NIL_VAL")).equals("NIL")){
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", 0);
						map.put("M40", 0);
						map.put("M45", 0);
						map.put("D45", 0);
						map.put("D20", 0);
						map.put("D40", 0);
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}else{
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
				

					hanson.add(map);
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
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
	public String checkDoubleData(String value) {
		try {

			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "0.0" : value;

			if (value.equals("NIL")) {
				value = "-1";
			}
		} catch (Exception e) {

			return "0.0";
		}

		return value;
	}
	
	public double getDoubleData(String value) {
		double val=0.0;
		try {

			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
 
		} catch (Exception e) {

			return 0.0;
		}

		return val;
	}
	private String findSurchargeCode(String containerKey) {

		String surchargeCode = "";

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println(TransQuotSelQueryUtil.findSurchargeCode + "where sur_name like '" + containerKey.toUpperCase() + "'");
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.findSurchargeCode + "where trim(sur_name) like trim('"
					+ containerKey.toUpperCase() + "')");

			for (Map row : rows) {
				surchargeCode = (String) row.get("sur_code");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return surchargeCode;
	}
	public String generateQuotationNo() {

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
	public List<QuotationBean> search(QuotationBean quotationBean) {
		List<QuotationBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
			String query = "select q.ACTIVE active,qpp.auto_approve autoapprove,case when ? in ('E151','E268','E458','E459','E461','E640','E1447','E224','E111','E527','E276','E557','E640','M001','E464','E760','E792','E807','E812','E825','E883','E894','E895','E907','E931','E1026','E990','E1081','E1083','E1086','E1093','E1098','E1099','E1431','E1138','E1139','E1156','E1196','E1197','E1227','E1230','E1276','E1299','E1313','E1339','E1434','E1342','E1358','E1373','E1382','E1384','E1405','E1459') then true else false end tradeteam,q.quotation_no quotationNo,q.quotation_dt,q.quotation_type as quotationType,QPP.terms_of_shipment as termsOfShipment,coalesce(null_or_empty(Q.container_type,'-'),'-') as containerType, to_char(q.quotation_dt,'dd/mm/yyyy') quotatondt,qpp.pol,qpp.pod,"
					+ "			 b.mlo_name mloName,b.mlo_category as mloCategory,get_payer_shortname(null_or_empty(qpp.shipper_id , q.shipper_id)) payername,q.created_by createdby,q.created_dt createDate,substr(q.remarks,0,(case WHEN strpos(substr(coalesce(q.remarks,''), 1),'<>')=0 THEN length(q.remarks) ELSE strpos(substr(coalesce(q.remarks,''), 1),'<>')-1 END)+1) remarks, TO_CHAR(QPP.VALID_FROM,'DD/MM/YYYY')  validFrom,  "
					+ "		     TO_CHAR(QPP.VALID_TILL,'DD/MM/YYYY')   validTill,null_or_empty(q.tendor_share,'0') as tendershare,  qpp.STATUS reqStatus,Q.EMAIL_ID custEmailId,qpp.CREATED_QUOT_NO custQuotation,get_empname(accept_or_reject) acceptreject ,case when qfcount>0 then 'Y' else 'N' end attachedfile  "
					+ "			 from CUST_RATE_REQ q join CUST_RATE_REQ_PORT_PAIR QPP on q.QUOTATION_NO=QPP.QUOTATION_NO join mlo_master b on mlo_id = mlo_code "
					+ "			 left join quotation qs on qs.old_quotation_no=q.quotation_no "
					+ "			 left join (select count(*) qfcount,quotation_no from quotation_files group by quotation_no) qf on qf.quotation_no=q.quotation_no"
					+ "			 where q.quotation_no  like  'RRT%' and null_or_empty(qs.old_quotation_no )=true    ";// and Q.QUOTATION_NO
															// like 'QO%'

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			 String userid=userDetails.getUserId();
			 if(isagent){
				 query= query+ " and QPP.POL in ("+portstr+")"; 
				 if(userid.equals("E554") || userid.equals("E286"))
				 {
					 query= query+ " and q.created_by in ('E554','E286')";
				 }else{
				 query= query+ " and q.created_by in ('"+userid+"')";
				 }
			 } 
			 if(!isactive){
					query = query + " AND q.ACTIVE='N'";
				}else{
					query = query + " AND q.ACTIVE='Y'";
				}
			 if(userid.equals("E171") || userid.equals("E512") || userid.equals("E511") || userid.equals("E172"))
			 {
				 query= query+ " and  q.created_by in ('E171','E511','E512','E172')";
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
			String podiso = quotationBean.getPodiso();
			String poliso = quotationBean.getPoliso();
			if (!"".equals(poliso) && poliso != null) {
				query = query + " AND QPP.POL in (select pm.port_code from port_master pm where pm.port_iso_code in ('" + poliso + "'))";
				//query = query + " AND get_port_iso(QPP.POL) in ('" + poliso + "') ";
			}

			if (!"".equals(podiso) && podiso != null) {
				query = query + " AND QPP.POD in (select pm.port_code from port_master pm where pm.port_iso_code in ('" + podiso + "'))";
				//query = query + " AND get_port_iso(QPP.POD)  in ('" + podiso + "' ) ";
			}
			if (!"".equals(mloshtname) && mloshtname != null) {
				query = query + " AND upper(B.MLO_NAME) LIKE  '" + mloshtname.toUpperCase() + "%'";

			}

			if (!"".equals(validFrom) && validFrom != null) {
				query = query + " and qpp.VALID_FROM::date >= " + "to_date('" + validFrom + "','dd/mm/yyyy')";
			}

			if (!"".equals(validTo) && validTo != null) {
				query = query + " and qpp.VALID_TILL::date <= " + "to_date('" + validTo + "','dd/mm/yyyy')";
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
					query = query + " AND (case when Q.QUOTATION_NO like '%RRT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ','JYS','JAS') end) ";
				} else {
					query = query + " AND (case when Q.QUOTATION_NO like '%RRT%' then true else QPP.SECTOR in ('JJS','SYS','BMS','UAE-UMQ') end) ";
				}
			} else if (userid.equalsIgnoreCase("E1096")) {
				query = query + " AND (case when Q.QUOTATION_NO like '%RRT%' then true else QPP.SECTOR in ('SPM','STS','ECS 1','ECS 2') end) ";
			}
				
			query = query + "   order by QPP.VALID_TILL desc nulls first  ";
			
//			System.out.println(query);

			lQuotationBean = jdbcTemplate.query(query,new Object[]{userid}, new BeanPropertyRowMapper<>(QuotationBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}
	@Override
	public List<TransQuotSelBean> getSummary(String quotation) {
		List<TransQuotSelBean> list = new ArrayList<>();
		TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CUSTOMER_RATE_REQ, new Object[] { quotation });

			for (Map row : rows) {
				lTransQuotBean.setQuotationNo(quotation);
				lTransQuotBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lTransQuotBean.setMloCode(checkData((String) row.get("mlo_name")));
				lTransQuotBean.setRemarks(checkData((String) row.get("remarks")));
				lTransQuotBean.setUpdateHistory(checkData((String) row.get("updation_history")));
				lTransQuotBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lTransQuotBean.setExchangeRate(checkData((String) row.get("RATE")));
				lTransQuotBean.setPayerCode(checkData((String) row.get("payer")));
				lTransQuotBean.setQuotationType((checkData((String) row.get("quotation_type"))));
				lTransQuotBean.setVessel(checkData((String) row.get("Vessel")));
				lTransQuotBean.setVoyage(checkData((String) row.get("voyage")));
				lTransQuotBean.setPayerAddress(checkData((String) row.get("payeraddress")));
				lTransQuotBean.setMloAddress(checkData((String) row.get("mloaddress")));
				lTransQuotBean.setOldQuotation(checkData((String) row.get("created_quot_no")));
				lTransQuotBean.setMlo(checkData(String.valueOf(row.get("mlo_code"))));
				lTransQuotBean.setCreatedby(checkData((String) row.get("CREATED_BY")));
				lTransQuotBean.setCreateddt(checkData((String) row.get("CREATED_DT")));
				lTransQuotBean.setModifiedby(checkData((String) row.get("MODIFIED_BY")));
				lTransQuotBean.setModifieddt(checkData((String) row.get("MODIFIED_DT")));				
				lTransQuotBean.setPhcPayer(checkData((String) row.get("phc_payer")));
				lTransQuotBean.setPhcPayerName(checkData((String) row.get("phcpayername")));
				lTransQuotBean.setCustEmailId(checkData((String) row.get("EMAIL_ID")));
				lTransQuotBean.setPayername(checkData((String) row.get("payer_code")));
				lTransQuotBean.setPayerName(checkData((String) row.get("payer_code")));
				lTransQuotBean.setPrmoc(Boolean.valueOf(checkData(String.valueOf(row.get("is_prmoc"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("call_in_rate"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setTeus(checkData((String) row.get("crr_teus")));
				lTransQuotBean.setProjVolume(checkData((String) row.get("crr_proj_volume")));
				lTransQuotBean.setContainerType(checkData((String) row.get("container_type"))); 
				lTransQuotBean.setContainerTypeBilling(checkData((String) row.get("container_type_billing"))); 
				lTransQuotBean.setSubslot(checkData((String) row.get("sub_slot")));
				lTransQuotBean.setSlotname(checkData((String) row.get("slotname")));
				lTransQuotBean.setCustomerapprovedate(checkData((String) row.get("customerapprovedate")));

				lTransQuotBean.setFiles(fetchFileName(quotation));
			}
			
			
			getDetails(quotation, lTransQuotBean);
			list.add(lTransQuotBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	private List<QuotationFileBean> fetchFileName(String quotationNo) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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

	public void getDetails(String quotation, TransQuotSelBean bean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TransQuotSelBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CUST_RATE_REQ_PORT_PAIR, new Object[] { quotation });
			int i = 0;
			for (Map row : rows) {

				TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
				lTransQuotBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lTransQuotBean.setPod(checkData((String) row.get("pod")));
				lTransQuotBean.setPol(checkData((String) row.get("pol")));
				lTransQuotBean.setValidFrom(checkData((String) row.get("validfrom")));
				lTransQuotBean.setValidTill(checkData((String) row.get("validtill")));
				lTransQuotBean.setActive(checkData((String) row.get("active")));
				lTransQuotBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				lTransQuotBean.setReqStatus(checkData((String) row.get("status")));
				lTransQuotBean.setCreated_quot_no(checkData((String) row.get("created_quot_no")));
				lTransQuotBean.setPricingremarks(checkData((String) row.get("cust_pricing_remarks")));

				ArrayList<Object> pot = new ArrayList<>();
				if(!checkData((String) row.get("pot")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot")));
					pot.add(map);
				}if(!checkData((String) row.get("pot_2")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot_2")));
					pot.add(map);
				}if(!checkData((String) row.get("pot_3")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot_3")));
					pot.add(map);
				}if(!checkData((String) row.get("pot_4")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot_4")));
					pot.add(map);
				}
				lTransQuotBean.setPotList(pot);	 
				ArrayList hanson = sumCharges(quotation, lTransQuotBean, i, pot);
				ArrayList service = getQuotationService(quotation, lTransQuotBean);
				ArrayList head = headingCharges(quotation, lTransQuotBean, i, pot);
		
				lTransQuotBean.setHandson(hanson);

				lTransQuotBean.setHeading(head);
				
				lTransQuotBean.setServiceList(service);
			 

				list.add(lTransQuotBean);
				TransQuotSelBean be = new TransQuotSelBean();
				be.setChargesDetails(list);
				ArrayList<TransQuotSelBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	public ArrayList getQuotationService(String quotation, TransQuotSelBean lTransQuotBean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList service = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GetServiceQuotation, new Object[] { quotation,
					lTransQuotBean.getQpp_id() });
			for (Map row : rows) {
				service.add(row.get("service"));
			}
		} catch (Exception e) {

			e.printStackTrace();
		}
		return service;
	}
	private ArrayList sumCharges(String quotation, TransQuotSelBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		HashMap map = new HashMap();

		ArrayList list = getQuotationHandSon(quotation, lTransQuotBean);
		map.put("handsonresult" + chargedet, list);
		result.add(list);

		list = viewQuotationHandSon(quotation, lTransQuotBean, 1);
	 

		result.add(list);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			list = viewQuotationHandSon(quotation, lTransQuotBean, i + 2);
			map.put("handson" + j + chargedet, list);
			result.add(list);
		}

		return result;

	}
	
	private ArrayList headingCharges(String quotation, TransQuotSelBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		String head = lTransQuotBean.getPol();
		result.add("TOTAL");
		if (pot.size() == 0) {
			head = lTransQuotBean.getPol() + "-" + lTransQuotBean.getPod();
		} else {
			HashMap map = (HashMap) pot.get(0);
			head = lTransQuotBean.getPol() + "-" + map.get("pot");
		}

		result.add(head);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			if (i == pot.size() - 1) {
				HashMap map = (HashMap) pot.get(i);
				head = map.get("pot") + "-" + lTransQuotBean.getPod();
			} else {
				HashMap map1 = (HashMap) pot.get(j - 1);
				HashMap map2 = (HashMap) pot.get(j);
				head = map1.get("pot") + "-" + map2.get("pot");
			}

			result.add(head);
		}

		return result;

	}
	public ArrayList getQuotationHandSon(String quotation, TransQuotSelBean lTransQuotBean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			List<Map<String, Object>> crows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_TOTAL_CHARGES, new Object[] { quotation,
					lTransQuotBean.getQpp_id() });
			for (Map row : crows) {
				HashMap map = new HashMap();

				map = new HashMap();
				surname = (String) row.get("sur_name");
				if (checkData(String.valueOf(row.get("sur_name"))).equals("OF")) {
					surname = "TOTAL OF AND TRANSHIPMENT THC";

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
						map.put("Type", surname);
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));

					} else {
						map.put("Type", surname);
						map.put("M20", checkDoubleData(String.valueOf(row.get("M20"))));
						map.put("M40", checkDoubleData(String.valueOf(row.get("M40"))));
						map.put("M45", checkDoubleData(String.valueOf(row.get("M45"))));
						map.put("D45", checkDoubleData(String.valueOf(row.get("D45"))));
						map.put("D20", checkDoubleData(String.valueOf(row.get("D20"))));
						map.put("D40", checkDoubleData(String.valueOf(row.get("D40"))));
						map.put("nilvalues", checkData(String.valueOf(row.get("NIL_VAL"))));
					}
					hanson.add(map);

				} else {

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {

						map.put("Type", surname);
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {

						map.put("Type", surname);
						map.put("M20", checkDoubleData(String.valueOf(row.get("M20"))));
						map.put("M40", checkDoubleData(String.valueOf(row.get("M40"))));
						map.put("M45", checkDoubleData(String.valueOf(row.get("M45"))));
						map.put("D45", checkDoubleData(String.valueOf(row.get("D45"))));
						map.put("D20", checkDoubleData(String.valueOf(row.get("D20"))));
						map.put("D40", checkDoubleData(String.valueOf(row.get("D40"))));
						map.put("nilvalues", checkData(String.valueOf(row.get("NIL_VAL"))));
					}
					hanson.add(map);

				}

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public ArrayList viewQuotationHandSon(String quotation, TransQuotSelBean lTransQuotBean, int transId) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";
			HashMap map = new HashMap();
			if (lTransQuotBean.getTermsofshipment().equals("FIFO")) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CHARGES_SUR, new Object[] { quotation,
						lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(),
						String.valueOf(transId) });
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
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
					hanson.add(map);
				}
			} else {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CHARGES_FICY, new Object[] { quotation,
						lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(),
								String.valueOf(transId) });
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
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
					hanson.add(map);
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

	public String checkData(String value) {
		value = value == null || value.isEmpty() || value == "null" ? "" : value;
		return value;
	}
	
	@Override
	public List<TransQuotSelBean> updateCustomerResponse(TransQuotSelBean lTransQuotSelBean) {

		String quotationNo = lTransQuotSelBean.getQuotationNo();
		List<TransQuotSelBean> list = new ArrayList<>();
		try {

			String custResponse = lTransQuotSelBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_RESPONSE, new Object[] { custResponse, quotationNo });
			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_ALL_PORT_PAIR_RESPONSE, new Object[] { custResponse, quotationNo});

			lTransQuotSelBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		list.add(lTransQuotSelBean);
		return list;
	}
	@Override
	public List<TransQuotSelBean> updateCustomereachportpairResponse(TransQuotSelBean lTransQuotSelBean) {


		String quotationNo = lTransQuotSelBean.getQuotationNo();
		List<TransQuotSelBean> list = new ArrayList<>();
		try {

			String custResponse = lTransQuotSelBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
		
			jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_CUST_PORT_PAIR_RESPONSE, new Object[] { custResponse,userId, quotationNo,lTransQuotSelBean.getQpp_id() });

			lTransQuotSelBean.setQuotationNo(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
		}
		list.add(lTransQuotSelBean);
		return list;
	
	}
	
	@Override
	public List<TransQuotSelBean> saveQuotationHeader(TransQuotSelBean lTransQuotBean) throws Exception {

		String quotationNo = generateTransQuotationNo();
		System.out.println("--------------" + quotationNo);
		List<TransQuotSelBean> list = new ArrayList<>();
		try {
			String issueDate = lTransQuotBean.getDataOfIssues();
			String mloId = lTransQuotBean.getMlo();
			String remarks = lTransQuotBean.getRemarks();
			String currencyCode =lTransQuotBean.getCurrencyCode();
			String exchangeRate = "1.0";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String payerCode = lTransQuotBean.getPayername();
			String quotationType = lTransQuotBean.getQuotationType();
			String vessel = lTransQuotBean.getVessel();
			String voyage = lTransQuotBean.getVoyage();
			String containerType = lTransQuotBean.getContainerType();
			String containerTypeBilling = lTransQuotBean.getContainerTypeBilling();
			String oldQuotation = lTransQuotBean.getOldQuotation();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			String allinrate = lTransQuotBean.isAllinrate() ? "Y" : "N";
			String t_s_jal_act = lTransQuotBean.isTsJalAc() ? "Y" : "N";
			//String prmoc = lTransQuotBean.isPrmoc()? "Y" : "N";
			String strDate = sm.format(new Date());
			String phcpayer = lTransQuotBean.getPhcPayer();
			String subslot = lTransQuotBean.getSubslot();
			String teus=lTransQuotBean.getTeus();
			int projVolume=checkIntegerData(lTransQuotBean.getProjVolume());
			String customerapproedate =lTransQuotBean.getCustomerapprovedate();
			remarks = checkData(remarks) + " " + " <> C.D:" + strDate + " C.B:" + userId;

			jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationQuerynew, new Object[] { quotationNo, strDate, mloId, remarks, currencyCode,
					exchangeRate, userId, "Y", payerCode, quotationType, vessel, voyage, oldQuotation, allinrate,phcpayer,null,null,'N',containerType,containerTypeBilling,subslot,teus,t_s_jal_act,false,customerapproedate,projVolume});
			saveTarnsQuotationPortPair(lTransQuotBean, quotationNo, payerCode,phcpayer);

			fetchFileName(oldQuotation,quotationNo);
		 lTransQuotBean.setNewQuot(quotationNo);
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		list.add(lTransQuotBean);
		return list;
	}
	private List<QuotationFileBean> fetchFileName(String quotationNo,String originQuotation) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
	public String generateTransQuotationNo() {

		String quotationNoValue = "";

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.quotationNoQuery);
			for (Map row : rows) {
				quotationNoValue = (String) row.get("Quotation");
			}

		} catch (Exception sqle) {
			sqle.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", sqle);
		}
		return quotationNoValue;
	}
	public void saveTarnsQuotationPortPair(TransQuotSelBean lTransQuotBean, String quotationNo, String payer,String phcpayer)  throws Exception  {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			ArrayList chargesDetails = lTransQuotBean.getChargesDetails();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String location = userDetails.getCompanyCode();
			String userId=userDetails.getUserId();
			for (int j = 0; j < chargesDetails.size(); j++) {
				int k = j;
				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				ArrayList pot = (ArrayList) objchargesDetails.get("potList");
				ArrayList handson=(ArrayList)objchargesDetails.get("handson");
				HashMap handsonmap=(HashMap) handson.get(0);
				ArrayList handsonData = (ArrayList) handsonmap.get("handson0" + (Integer.parseInt(checkData(String.valueOf(objchargesDetails.get("qpp_id")))) -1));
				ArrayList handsonresult = (ArrayList) handsonmap.get("handsonresult" + (Integer.parseInt(checkData(String.valueOf(objchargesDetails.get("qpp_id")))) -1));

				ArrayList service = (ArrayList) objchargesDetails.get("serviceList");
				boolean flag = insertTransQuotationCharges(quotationNo, k + 1, handsonData, 1);
				flag = insertTransQuotationTotalCharges(quotationNo, k + 1, handsonresult, 1);
				jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationServiceQuery, new Object[] { quotationNo, k + 1, service.get(0), 1,false,userId });
				ArrayList lflag = new ArrayList();
				lflag.add(flag);
				for (int p = 0; p < pot.size(); p++) {
					HashMap objpot = (HashMap) pot.get(p);
					insertTransQuotationPot(quotationNo, k + 1, (String) objpot.get("pot"));
					int s = p + 1;
					ArrayList handsonDatas = (ArrayList) handsonmap.get("handson" + s + (Integer.parseInt(checkData(String.valueOf(objchargesDetails.get("qpp_id"))))-1));

					flag = insertTransQuotationCharges(quotationNo, k + 1, handsonDatas, p + 2);
					jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationServiceQuery, new Object[] { quotationNo, k + 1, service.get(p + 1),
							p + 2,false,userId });
					lflag.add(flag);

				}

				System.out.println(lflag.contains(true));
				if (lflag.contains(true)) {
					
					
					
					System.out.println(location);
					if(!location.equals("C0001")){
						blockOldQuotation(checkData((String) objchargesDetails.get("subValidTo")),
					 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
					 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
					 					checkData((String) objchargesDetails.get("pod")),payer
					 			,lTransQuotBean.getMlo(),lTransQuotBean.getQuotationType(),quotationNo,
					 			lTransQuotBean.getVessel(),lTransQuotBean.getVoyage(),
					 			checkData((String) objchargesDetails.get("validFrom")),checkData((String) objchargesDetails.get("validTill")),
					 			(String) objchargesDetails.get("pot"),(String) objchargesDetails.get("pot2"), (String) objchargesDetails.get("pot3"),lTransQuotBean.isPrmoc());

					}
					insertTransQuotationPortPair(objchargesDetails, quotationNo, k + 1, payer,phcpayer);
				 
					jdbcTemplate.update(CustomerRateReqQueryUtil.UPDATE_QUOTATION_PORT, new Object[] { quotationNo,userId,
							lTransQuotBean.getOldQuotation(),Integer.parseInt(checkData(String.valueOf(objchargesDetails.get("qpp_id")))  )});
				}

			}
			
		} catch (Exception e) {
			e.printStackTrace();
			 throw e;
		}
	}
	
	private void blockOldQuotation(String valid_from,String remarks,String shipment,String pol,String pod,String shipperId,
			String mlo,String quotationType,String quotationno,String vessel,String voyage,String validfrom,String validtill,String pot1,String pot2,String pot3,boolean isprmoc)
	{
		try{
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String strDate = sm.format(new Date());
			remarks = " <> M.D:" + strDate + " M.B:" + userId  +" Auto Deactivated"; 
			String wherecondition="";
			if(quotationType.equals("ONEOFF")){
				wherecondition=" AND quotation.voyage='"+voyage+"'";
			}else if(!quotationType.equals("ONGOING")){
				wherecondition=" AND quotation_port_pair.terms_of_shipment='"+shipment+"'"   ;
			}
			String prmoc = isprmoc? "Y" : "N";
			String subValidTo=null,subValidFrom=null;
			if(!checkData(validfrom).isEmpty()){
				subValidFrom=validfrom;
			}
			if(!checkData(validfrom).isEmpty()){
				subValidTo=validtill;
			}
			
			if(!checkData(pot1).isEmpty()){
				wherecondition=wherecondition+" AND quotation_port_pair.pot='"+pot1+"'";
			}
			if(!checkData(pot2).isEmpty()){
				wherecondition=wherecondition+" AND quotation_port_pair.pot_2='"+pot2+"'";
			}
			if(!checkData(pot3).isEmpty()){
				wherecondition=wherecondition+" AND quotation_port_pair.pot_3='"+pot3+"'";
			}
			
			
			
			wherecondition =wherecondition + ") ";
			
//			System.out.println(TransQuotSelQueryUtil.UPDATE_PREVIOUS_QUOTATION +wherecondition);
			jdbcTemplate.update(TransQuotSelQueryUtil.UPDATE_PREVIOUS_QUOTATION +wherecondition, new Object[] {quotationno,remarks,  pol,
					pod, shipperId, mlo, quotationType, quotationno,subValidFrom,subValidTo,prmoc  });
			
		}catch(Exception e){
			e.printStackTrace();
		}
	 
	}
	private boolean insertTransQuotationTotalCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception{
		String surchargeCode = "";
		String surName = "";
		boolean flag = false;

		try {

			for (int i = 0; i < handsonData.size(); i++) {

				HashMap handMap = (HashMap) handsonData.get(i);

				surName = (String) handMap.get("Type");

				double quantityValue = 0.0;
				if (!checkData(surName).isEmpty() && !checkData(surName).startsWith("OF")
						&& !checkData(surName).contains("T/S THC")) {

					surchargeCode = checkData(surName).equals("TOTAL OF AND TRANSHIPMENT THC") ? findSurchargeCode("OF")
							: findSurchargeCode(checkData(surName));

					surName = checkData(surName).equals("OF AND TRANSHIPMENT THC") ? "OF" : surName;
					if (!checkData(surName).isEmpty() && !checkData(surchargeCode).isEmpty()) {
//						JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

						double quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20"))));
						double quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40"))));
						double quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45"))));
						double quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20"))));
						double quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40"))));
						double quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45"))));
						double quantityValue_OOG20 = 0.0;
						double quantityValue_OOG40 = 0.0;
						double quantityValue_R20 = 0.0;
						double quantityValue_R40 = 0.0;
						double quantityValue_RI20 = 0.0;
						double quantityValue_RI40 = 0.0;
						/*
						 * if (surName.toUpperCase().contains("OOG")) {
						 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
						 * quantityValue_D45 = 0.0; quantityValue_OOG20 =
						 * (Integer) handMap.get("D20"); quantityValue_OOG40 =
						 * (Integer) handMap.get("D40"); } if
						 * (surName.toUpperCase().contains("REEFER")) {
						 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
						 * quantityValue_D45 = 0.0; quantityValue_R20 =
						 * (Integer) handMap.get("D20"); quantityValue_R40 =
						 * (Integer) handMap.get("D40"); }
						 * 
						 * if (surName.toUpperCase().contains("REEFER") &&
						 * surName.toUpperCase().contains("IMCO")) {
						 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
						 * quantityValue_D45 = 0.0; quantityValue_R20 = 0.0;
						 * quantityValue_R40 = 0.0; quantityValue_RI20 =
						 * (Integer) handMap.get("D20"); quantityValue_RI40 =
						 * (Integer) handMap.get("D40"); }
						 */
						String nilvalue = checkData(String.valueOf(handMap.get("nilvalues")));

						if ((quantityValue_M20 != 0.0) || (quantityValue_M40 != 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20 != 0.0)
								|| (quantityValue_D40 != 0.0) || (quantityValue_D45 != 0.0) || nilvalue.equals("NIL")) {

							if (nilvalue.equals("NIL")) {
								quantityValue_M20 = -1;
								quantityValue_M40 = -1;
								quantityValue_M45 = -1;
								quantityValue_D20 = -1;
								quantityValue_D40 = -1;
								quantityValue_D45 = -1;
							}
							flag = true;

							jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationChargesQuery_TOTAL_CHARGES, new Object[] { quotationNumber,
									qppId, surchargeCode, quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20,
									quantityValue_D40, quantityValue_D45, quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20,
									quantityValue_R40, quantityValue_RI20, quantityValue_RI40, transId, nilvalue });

							jdbcTemplate.queryForList(TransQuotSelQueryUtil.UPDATE_NIL_VALUE, new Object[] { quotationNumber, qppId });
						}

					}
				}

			}

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		return flag;
	}

	private void insertTransQuotationPot(String quotationNo, int qppId, String pot) throws Exception  {

		String validFromDate = null;

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationPot, new Object[] { qppId, quotationNo, pot });

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	private void insertTransQuotationPortPair(HashMap quotationDetail, String quotationNo, int qppId, String payer,String phcpayer)  throws Exception {

		String validFromDate = null;

		try {

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String subValidTo=null,subValidFrom=null;
			if(!checkData((String) quotationDetail.get("validFrom")).isEmpty()){
				subValidFrom=(String) quotationDetail.get("validFrom");
			}
			if(!checkData((String) quotationDetail.get("validTill")).isEmpty()){
				subValidTo=(String) quotationDetail.get("validTill");
			}
			
			
			jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationPortPair,
					new Object[] { qppId, quotationNo, 1, (String) quotationDetail.get("pol"), (String) quotationDetail.get("pod"),
							(String) quotationDetail.get("pot"), null, "SOC", subValidFrom,
							subValidTo, (String) quotationDetail.get("termsofshipment"), payer,
							(String) quotationDetail.get("pot2"), (String) quotationDetail.get("pot3"), (String) quotationDetail.get("pot4"),
							phcpayer,null,null,
							getDoubleData(String.valueOf(quotationDetail.get("qty1"))),
							getDoubleData(String.valueOf(quotationDetail.get("qty2"))),
							getDoubleData(String.valueOf(quotationDetail.get("qty3"))),
							getDoubleData(String.valueOf(quotationDetail.get("rate1"))),
							getDoubleData(String.valueOf(quotationDetail.get("rate2"))),
							getDoubleData(String.valueOf(quotationDetail.get("rate3"))),(String) quotationDetail.get("pricingremarks"),null});

		} catch (Exception e) {
			e.printStackTrace();
			 throw e;
		}
	}

	private boolean insertTransQuotationCharges(String quotationNumber, int qppId, ArrayList handsonData, int transId) throws Exception {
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
						int count = StringUtils.countMatches(surName, "-");
						String arr[] = surName.split("-");
						if (count>1 && (checkData(surName).contains("DISCHARGE") || checkData(surName).contains("LOADING"))) {
							String lastToken = surName.substring( 0,surName.lastIndexOf("-"));
							surchargeCode = findAccountHead(lastToken);
							type = "-" + arr[2];
						} else {
							surchargeCode = findAccountHead(arr[0]);
							type = "-" + arr[1];
						}
					}

				} else if (!checkData(surName).isEmpty()) {
					surchargeCode = findSurchargeCode(surName);
				}

				double quantityValue = 0.0;
				if (surName != null && !surchargeCode.isEmpty()) {
//					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					double quantityValue_M20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M20"))));
					double quantityValue_M40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M40"))));
					double quantityValue_M45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("M45"))));
					double quantityValue_D20 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D20"))));
					double quantityValue_D40 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D40"))));
					double quantityValue_D45 = Double.parseDouble(checkDoubleData(String.valueOf(handMap.get("D45"))));
					double quantityValue_OOG20 = 0.0;
					double quantityValue_OOG40 = 0.0;
					double quantityValue_R20 = 0.0;
					double quantityValue_R40 = 0.0;
					double quantityValue_RI20 = 0.0;
					double quantityValue_RI40 = 0.0;
					String nilvalue = checkData(String.valueOf(handMap.get("nilvalues")));
					/*
					 * if (surName.toUpperCase().contains("OOG")) {
					 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
					 * quantityValue_D45 = 0.0; quantityValue_OOG20 = (Integer)
					 * handMap.get("D20"); quantityValue_OOG40 = (Integer)
					 * handMap.get("D40"); } if
					 * (surName.toUpperCase().contains("REEFER")) {
					 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
					 * quantityValue_D45 = 0.0; quantityValue_R20 = (Integer)
					 * handMap.get("D20"); quantityValue_R40 = (Integer)
					 * handMap.get("D40"); }
					 * 
					 * if (surName.toUpperCase().contains("REEFER") &&
					 * surName.toUpperCase().contains("IMCO")) {
					 * quantityValue_D20 = 0.0; quantityValue_D40 = 0.0;
					 * quantityValue_D45 = 0.0; quantityValue_R20 = 0.0;
					 * quantityValue_R40 = 0.0; quantityValue_RI20 = (Integer)
					 * handMap.get("D20"); quantityValue_RI40 = (Integer)
					 * handMap.get("D40"); }
					 */
					/*
					 * if ((quantityValue_M20 != 0.0) || (quantityValue_M40 !=
					 * 0.0) || (quantityValue_M45 != 0.0) || (quantityValue_D20
					 * != 0.0) || (quantityValue_D40 != 0.0) ||
					 * (quantityValue_D45 != 0.0)) {
					 */
					flag = true;
					if (nilvalue.equals("NIL")) {
						quantityValue_M20 = -1;
						quantityValue_M40 = -1;
						quantityValue_M45 = -1;
						quantityValue_D20 = -1;
						quantityValue_D40 = -1;
						quantityValue_D45 = -1;
					}

					jdbcTemplate.update(TransQuotSelQueryUtil.insertQuotationChargesQuery_New, new Object[] { quotationNumber, qppId, surchargeCode,
							quantityValue_M20, quantityValue_M40, quantityValue_M45, quantityValue_D20, quantityValue_D40, quantityValue_D45,
							quantityValue_OOG20, quantityValue_OOG40, quantityValue_R20, quantityValue_R40, quantityValue_RI20, quantityValue_RI40,
							transId, type, nilvalue });

					// }

				}
				// }

			}

		} catch (Exception se) {
			se.printStackTrace();
			 throw se;
		}
		return flag;
	}
	@Override
	public void deleteQuotation(String quotation) {
		try{
		
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
		 

		jdbcTemplate.update(TransCustomerRateReqQueryUtil.deleteQuotation, new Object[] {  userId,quotation });
		
		}catch(Exception e){
			e.printStackTrace();
		}
	}

	@Override
	public List<QuotationBean> getQuotation(String quotation) {


		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<QuotationBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			boolean agentId=userDetails.isAgent();
			String query =CustomerRateReqQueryUtil.GET_QUOTATION ;
			 String location=userDetails.getCompanyCode();
			 
			if(agentId){
				query = query + " AND created_by ='"+userId+"'";
			} 
			if(!location.equalsIgnoreCase("C0001")){
				if(!agentId){
					query = query + " AND created_by in (select emp_id from employee_master where company_code ='"+location+"') ";
				}
			}
			query =query + " order by a.created_dt desc) a where  quotationNo   like 'RRT%' and quotationNo like '%"
					+ quotation.toUpperCase() + "%'  limit 50";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);

			for (Map row : rows) {
				QuotationBean bean = new QuotationBean();
				bean.setId((String) row.get("quotationNo"));
				bean.setText((String) row.get("quotationNo"));
				bean.setQuotationNo((String) row.get("quotationNo"));
				lQuotationBean.add(bean);

			}

		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(TransModuleMailFormat.convertExcepToString(e));
			//LOGGER.error("Error in getQuotation"+userId, e);
		}
		return lQuotationBean;
	
	
	}

	public String rateQuotComSin(String quotation) {
		String html = "";
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.QUOTATION_PORTS, new Object[] { quotation });
			for (Map row1 : rows1) {
				String ports = checkData(String.valueOf(row1.get("ports")));
				int  qpp_id=Integer.parseInt(String.valueOf(row1.get("qpp_id")));
				String ports_rotation = checkData(String.valueOf(row1.get("ports_rotation")));
				String Fp[] = ports.split(",");
				for (int f = 0; f < Fp.length; f++) {
					String Sp[] = Fp[f].split("-");
  				    int i=f+1;
						List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransQuotSelQueryUtil.RATE_QUOT_COMP_SIN, new Object[] { quotation,Sp[0],Sp[1],qpp_id,i });
						for (Map row : rows) {
							if (!checkData(String.valueOf(row.get("D20_com"))).isEmpty() || !checkData(String.valueOf(row.get("D40_com"))).isEmpty()
									|| !checkData(String.valueOf(row.get("D45_com"))).isEmpty() || !checkData(String.valueOf(row.get("M20_com"))).isEmpty()
									|| !checkData(String.valueOf(row.get("M40_com"))).isEmpty() || !checkData(String.valueOf(row.get("M45_com"))).isEmpty()) {
								html = html + "<tbody  style=\"border: 1px solid black;\"><tr>";
								html = html + "<td><b>Quotation No:</b></td><td>" + row.get("quotation_no") + "</td></tr> ";
								html = html + "<tr><td> <b>PORT ROTATION : </b></td><td>" + ports_rotation + "</td></tr>";
								html = html + "<tr><td> <b>FROM PORT : </b></td><td>" + Sp[0] + "</td></tr>";
								html = html + "<tr><td><b> TO PORT  : </b></td><td>" + Sp[1] + "</td></tr>";
								html = html + "<tr><td> <b>Customer :</b> </td><td>" + row.get("Customer") + "</td></tr>";
								html = html + "<tr><td colspan=2> <b>Quotation Rate and Rate Control Comparison</b> </td></tr><tr><td colspan=2>";

								html = html + "<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">";
								html = html + "<tr style='background: rgb(211, 190, 214)'>";
								html = html + "<th style=\"border: 1px solid black;\"  >Type/Size</th>";
								html = html + "<th style=\"border: 1px solid black;\"  >Quot</th>";
								html = html + "<th style=\"border: 1px solid black;\"  >RATE CONTROL FLOOR</th>";
								html = html + "</tr>";

								if (!checkData(String.valueOf(row.get("D20_com"))).isEmpty()) {

									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">D20</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d20") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d20_floor_rate") + "</td>";
									html = html + "</tr>";

								}
								if (!checkData(String.valueOf(row.get("D40_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">D40</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d40") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d40_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								if (!checkData(String.valueOf(row.get("D45_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">D45</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d45") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("d45_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								if (!checkData(String.valueOf(row.get("M20_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">M20</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m20") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m20_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								if (!checkData(String.valueOf(row.get("M40_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">M40</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m40") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m40_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								if (!checkData(String.valueOf(row.get("M45_com"))).isEmpty()) {
									html = html + "<tr >";
									html = html + "<td style=\"border: 1px solid black;\">M45</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m45") + "</td>";
									html = html + "<td style=\"border: 1px solid black;text-align:right;\">" + row.get("m45_floor_rate") + "</td>";
									html = html + "</tr>";
								}
								html=html+"</table><td></tr>";
								 
								html=html+"<br></tbody>";
								html=html+" </table>";
							}

						}
					 
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return html;
	}

	@Override
	public void updateRemarks(List<TransQuotSelBean> list) {

		 try{
//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 for(TransQuotSelBean bean:list){
				 
					 
						 jdbcTemplate.update(TransCustomerRateReqQueryUtil.UPDATE_REMARKS, new Object[] { bean.getRemarks() , bean.getQuotationNo()  });
				 
				
			 }
		
		 }catch(Exception e){
				e.printStackTrace();
			}
		

		
	}
	
	@Override
	public String checkTranspayerinrateReq(String quotation) {
		String alertmsg="";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int count=0;
		String wherecon="";
		 
		count = jdbcTemplate.queryForObject(TransCustomerRateReqQueryUtil.GETPAYEREIST,new Object[]{quotation}, Integer.class);
			 if(count>0){
				 alertmsg="Payer not updated in T/S customer rate req";
			 }
		return alertmsg;
	}


	@Override
	public List<TransQuotSelBean> selectQuoation(TransQuotSelBean quotationBean) {
		List<TransQuotSelBean> lQuotationBean = new ArrayList<>();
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
			String sectorcompany=quotationBean.getSector();
			String quotType = quotationBean.getQuotationType();
			String location="";
			location=userDetails.getCompanyCode();
			
			String query = "select "
			+ " distinct QPP.SECTOR sectorname,Q.shipper_id as payerCode,pa.payer_short_name as payername, to_char(current_date,'dd/mm/yyyy') as endDate,case when qpp.CREATED_QUOT_NO is null or qpp.CREATED_QUOT_NO ='' then '' else (select case when active='Y' then 'Valid' else 'Invalid' end from quotation where quotation_no=qpp.CREATED_QUOT_NO) end validQuot,qpp.auto_approve autoapprove,case when ? in ('E151','E268','E458','E459','E461','E640','E224','E111','M001','E527','E276','E557','E640','E1447','E464','E792','E807','E812','E825','E883','E894','E895','E907','E931','E1026','E990','E1081','E1083','E1086','E1093','E1098','E1099','E1431','E1138','E1139','E1156','E1196','E1197','E1227','E1230','E1276','E1299','E1313','E1339','E1434','E1342','E1358','E1373','E1382','E1384','E1405','E1459') then true else false end tradeteam,q.created_by createdby ,q.quotation_no quotationNo,q.quotation_dt, to_char(q.quotation_dt,'dd/mm/yyyy') quotatondt,qpp.pol,qpp.pod,"
			+ " b.mlo_name mloName,q.created_dt createDate,substr(QPP.remarks,0,(case WHEN strpos(substr(coalesce(QPP.remarks,''), 1),'<>')=0 THEN length(QPP.remarks) ELSE strpos(substr(coalesce(QPP.remarks,''), 1),'<>')-1 END)) remarks, qpp.STATUS reqStatus,Q.EMAIL_ID custEmailId,qpp.CREATED_QUOT_NO custQuotation "
			+ " ,to_char(qpp.VALID_FROM,'dd/mm/yyyy') validFrom,to_char(qpp.VALID_TILL,'dd/mm/yyyy') validTill,get_empname(accept_or_reject) acceptreject,case when qpp.STATUS='ACCEPTED' and null_or_empty(qpp.CREATED_QUOT_NO)=false then false else true end as jv, (case WHEN strpos(substr(QPP.remarks, 1),'<>')=0 or QPP.remarks is null THEN '' ELSE substr(QPP.remarks,strpos(substr(QPP.remarks, 1),'<>')) END) updatedhistory,qpp_id from CUST_RATE_REQ q inner join MLO_MASTER b on b.MLO_CODE =q.mlo_id inner join CUST_RATE_REQ_PORT_PAIR QPP on Q.QUOTATION_NO=QPP.QUOTATION_NO  inner join payer_master pa on    pa.payer_code= Q.shipper_id  left join sector_master on sector_master.sector_code= QPP.SECTOR where q.quotation_no like 'RR%' and"
			+ " q.active='Y' and mlo_id = mlo_code " + " AND q.QUOTATION_NO=QPP.QUOTATION_NO AND q.quotation_no like  'RRT%'  and qpp.STATUS not like 'REJECTED' ";// and Q.QUOTATION_NO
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
			 }else if(portstr != null && !checkData(portstr).isEmpty() && !checkData(portstr).equalsIgnoreCase("''")){
				 query= query+ " and QPP.POL in ("+portstr+")";
			 }

			 System.out.println(location);
			 if (!location.equalsIgnoreCase("C0001")) {
				 query = query + " AND q.created_by in (select emp_id from employee_master where company_code ='" + location + "')";
				 query = query + " AND q.quotation_type not in ('TENDER','ONEOFF')";
			 }
			 if (!userId.equalsIgnoreCase("M001") && !userId.equalsIgnoreCase("E002") && !userId.equalsIgnoreCase("E427") && !userId.equalsIgnoreCase("E046")) {

				 query = query + " and (is_private is null or is_private ='' or is_private ='N')";

			 }
			 if(!userId.equalsIgnoreCase("E276") && 
					 !userId.equalsIgnoreCase("E046") && location.equalsIgnoreCase("C0001")){
				 query = query + " and Q.QUOTATION_TYPE not in  ('TENDER') ";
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
				query = query + " AND get_port_iso(QPP.POL) in ('" + poliso + "')";
			}

			if (!checkData(podiso).isEmpty()) {
				query = query + " AND get_port_iso(QPP.POD) in ('" + podiso + "' )";
			}
				
			query = query + " order by q.quotation_dt  desc";
			
//			System.out.println(query);

			lQuotationBean = jdbcTemplate.query(query,new Object[]{userid}, new BeanPropertyRowMapper<>(TransQuotSelBean.class));

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return lQuotationBean;

	}
	
	
	@Override
	public List<TransQuotSelBean> getTransQuotData(String quotation) {
		List<TransQuotSelBean> list = new ArrayList<>();
		TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CUSTOMER_RATE_REQ_FOR_QUOTE, new Object[] { quotation });
			System.out.println("VALUES INSIDE 1 : " + rows.size());
			for (Map row : rows) {
				lTransQuotBean.setQuotationNo(quotation);
				lTransQuotBean.setDataOfIssue(checkData((String) row.get("quotation_dt")));
				lTransQuotBean.setMloName(checkData((String) row.get("mlo_name")));
				lTransQuotBean.setMlo(checkData((String) row.get("mlo_code")));
				lTransQuotBean.setRemarks(checkData((String) row.get("remarks")));
				lTransQuotBean.setCurrencyCode(checkData((String) row.get("currency_code")));
				lTransQuotBean.setExchangeRate(checkData((String) row.get("RATE")));
				lTransQuotBean.setPayerName(checkData((String) row.get("payer_code")));
				lTransQuotBean.setQuotationType((checkData((String) row.get("quotation_type"))));
				lTransQuotBean.setVessel(checkData((String) row.get("Vessel")));
				lTransQuotBean.setVoyage(checkData((String) row.get("voyage")));
				lTransQuotBean.setApproveby(checkData((String) row.get("APPROVED_BY")));
				lTransQuotBean.setUpdateHistory(checkData((String) row.get("updation_history")));
				lTransQuotBean.setPhcPayer(checkData((String) row.get("phc_payer")));	
				lTransQuotBean.setAllinrate(Boolean.valueOf(checkData(String.valueOf(row.get("call_in_rate"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setCustEmailId(checkData((String) row.get("EMAIL_ID")));
				lTransQuotBean.setPayername(checkData((String) row.get("payer_code")));
				lTransQuotBean.setPrmoc(Boolean.valueOf(checkData(String.valueOf(row.get("is_prmoc"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setTsJalAc(Boolean.valueOf(checkData(String.valueOf(row.get("t_s_jal_actc"))).equals("Y") ? "true" : "false"));
				lTransQuotBean.setTeus(checkData((String) row.get("crr_teus")));
				lTransQuotBean.setProjVolume(checkData((String) row.get("crr_proj_volume")));
				lTransQuotBean.setContainerType(checkData((String) row.get("container_type"))); 
				lTransQuotBean.setContainerTypeBilling(checkData((String) row.get("container_type_billing"))); 
				lTransQuotBean.setSubslot(checkData((String) row.get("sub_slot")));
				lTransQuotBean.setSlotname(checkData((String) row.get("slotname")));
				lTransQuotBean.setCustomerapprovedate(checkData((String) row.get("customerapprovedate")));
				lTransQuotBean.setFiles(fetchFileName(quotation));
			}
			editDetails1(quotation, lTransQuotBean);
			list.add(lTransQuotBean);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return list;
	}
	
	public void editDetails1(String quotation, TransQuotSelBean bean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList<TransQuotSelBean> list = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CUST_RATE_REQ_PORT_PAIR_FOR_QUOTE, new Object[] { quotation });
			System.out.println("VALUES INSIDE 2 : " + rows.size());
			int i = 0;
			for (Map row : rows) {

				TransQuotSelBean lTransQuotBean = new TransQuotSelBean();
				lTransQuotBean.setQpp_id(Integer.parseInt(String.valueOf(row.get("qpp_id"))));
				lTransQuotBean.setPod(checkData((String) row.get("pod")));
				lTransQuotBean.setPol(checkData((String) row.get("pol")));
				lTransQuotBean.setValidFrom(checkData((String) row.get("validfrom")));
				lTransQuotBean.setValidTill(checkData((String) row.get("validtill")));
				lTransQuotBean.setActive(checkData((String) row.get("active")));
				lTransQuotBean.setSectorCode(checkData((String) row.get("sector")));
				lTransQuotBean.setSectorName(checkData((String) row.get("sector_name")));
				lTransQuotBean.setTermsofshipment(checkData((String) row.get("terms_of_shipment")));
				lTransQuotBean.setReqStatus(checkData((String) row.get("status")));
				lTransQuotBean.setCreated_quot_no(checkData((String) row.get("created_quot_no")));
				lTransQuotBean.setPricingremarks(checkData((String) row.get("cust_pricing_remarks")));
			 
				ArrayList<Object> pot = new ArrayList<>();
				if(!checkData((String) row.get("pot")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot")));
					lTransQuotBean.setPot(checkData((String) row.get("pot")));
					pot.add(map);
				}if(!checkData((String) row.get("pot_2")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot_2")));
					lTransQuotBean.setPot2(checkData((String) row.get("pot_2")));
					pot.add(map);
				}if(!checkData((String) row.get("pot_3")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot_3")));
					lTransQuotBean.setPot3(checkData((String) row.get("pot_3")));
					pot.add(map);
				}if(!checkData((String) row.get("pot_4")).isEmpty()){
					HashMap<String, String> map=new HashMap<>();
					map.put("pot", checkData((String) row.get("pot_4")));
					lTransQuotBean.setPot4(checkData((String) row.get("pot_4")));
					pot.add(map);
				}
				lTransQuotBean.setQty1(getDoubleData(String.valueOf(row.get("lumpsum_qty1"))));
				lTransQuotBean.setRate1(getDoubleData(String.valueOf(row.get("lumpsum_rate1"))));
				lTransQuotBean.setQty2(getDoubleData(String.valueOf(row.get("lumpsum_qty2"))));
				lTransQuotBean.setRate2(getDoubleData(String.valueOf(row.get("lumpsum_rate2"))));
				lTransQuotBean.setQty3(getDoubleData(String.valueOf(row.get("lumpsum_qty3"))));
				lTransQuotBean.setRate3(getDoubleData(String.valueOf(row.get("lumpsum_rate3"))));
				
				ArrayList service = getQuotationServiceForQuotation(quotation, lTransQuotBean);
				ArrayList hadson = new ArrayList();

				ArrayList hanson = editChargesForQuotation(quotation, lTransQuotBean, i, pot);
				lTransQuotBean.setServiceList(service);
				lTransQuotBean.setPotList(pot);
				lTransQuotBean.setHandson(hanson);

				list.add(lTransQuotBean);
				TransQuotSelBean be = new TransQuotSelBean();
				be.setChargesDetails(list);
				ArrayList<TransQuotSelBean> rowd = new ArrayList<>();
				rowd.add(be);
				bean.setCharges(rowd);
				i++;
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
	
	private ArrayList editChargesForQuotation(String quotation, TransQuotSelBean lTransQuotBean, int chargedet, ArrayList pot) {
		ArrayList result = new ArrayList();
		HashMap map = new HashMap();

		ArrayList list = editQuotationHandSonForQuotation(quotation, lTransQuotBean, 1);
		map.put("handson0" + chargedet, list);

		for (int i = 0; i < pot.size(); i++) {
			int j = i + 1;
			list = editQuotationHandSonForQuotation(quotation, lTransQuotBean, i + 2);
			map.put("handson" + j + chargedet, list);
		}

		list = getQuotationHandSonForQuotation(quotation, lTransQuotBean);
		map.put("handsonresult" + chargedet, list);
		result.add(map);
		return result;

	}
	
	public ArrayList getQuotationServiceForQuotation(String quotation, TransQuotSelBean lTransQuotBean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList service = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GetServiceQuotation_FOR_QUOTE, new Object[] { quotation,
					lTransQuotBean.getQpp_id() });
			for (Map row : rows) {
				service.add(row.get("service"));
			}
		} catch (Exception e) {

			e.printStackTrace();
		}
		return service;
	}
	
	public ArrayList editQuotationHandSonForQuotation(String quotation, TransQuotSelBean lTransQuotBean, int transId) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";
			HashMap map = new HashMap();
			if (lTransQuotBean.getTermsofshipment().equals("FIFO")) {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CHARGES_SUR_FOR_QUOTE, new Object[] { quotation,
						lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(),
						String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();
					if(checkData((String) row.get("NIL_VAL")).equals("NIL")){
						map.put("Type", row.get("sur_name"));
						map.put("M20", 0);
						map.put("M40", 0);
						map.put("M45", 0);
						map.put("D45", 0);
						map.put("D20", 0);
						map.put("D40", 0);
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}else{
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
					

					hanson.add(map);
				}
			} else {
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_CHARGES_FICY_FOR_QUOTE, new Object[] { quotation,
						lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(), String.valueOf(transId), quotation, lTransQuotBean.getQpp_id(),
						String.valueOf(transId) });
				for (Map row : rows1) {
					map = new HashMap();
					if(checkData((String) row.get("NIL_VAL")).equals("NIL")){
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", 0);
						map.put("M40", 0);
						map.put("M45", 0);
						map.put("D45", 0);
						map.put("D20", 0);
						map.put("D40", 0);
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}else{
						surname = (String) row.get("sur_name");
						map.put("Type", row.get("sur_name"));
						map.put("M20", row.get("M20"));
						map.put("M40", row.get("M40"));
						map.put("M45", row.get("M45"));
						map.put("D45", row.get("D45"));
						map.put("D20", row.get("D20"));
						map.put("D40", row.get("D40"));
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					}
				

					hanson.add(map);
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}
	
	public ArrayList getQuotationHandSonForQuotation(String quotation, TransQuotSelBean lTransQuotBean) {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ArrayList hanson = new ArrayList();
		try {

			String surname = "";

			List<Map<String, Object>> crows = jdbcTemplate.queryForList(TransCustomerRateReqQueryUtil.GET_TOTAL_CHARGES_FOR_QUOTE, new Object[] { quotation,
					lTransQuotBean.getQpp_id() });
			for (Map row : crows) {
				HashMap map = new HashMap();

				map = new HashMap();
				surname = (String) row.get("sur_name");
				if (checkData(String.valueOf(row.get("sur_name"))).equals("OF")) {
					surname = "TOTAL OF AND TRANSHIPMENT THC";

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {
						map.put("Type", surname);
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));

					} else {
						map.put("Type", surname);
						map.put("M20", checkDoubleData(String.valueOf(row.get("M20"))));
						map.put("M40", checkDoubleData(String.valueOf(row.get("M40"))));
						map.put("M45", checkDoubleData(String.valueOf(row.get("M45"))));
						map.put("D45", checkDoubleData(String.valueOf(row.get("D45"))));
						map.put("D20", checkDoubleData(String.valueOf(row.get("D20"))));
						map.put("D40", checkDoubleData(String.valueOf(row.get("D40"))));
						map.put("nilvalues", checkData(String.valueOf(row.get("NIL_VAL"))));
					}
					hanson.add(map);

				} else {

					if (checkData(String.valueOf(row.get("NIL_VAL"))).trim().equalsIgnoreCase("NIL")) {

						map.put("Type", surname);
						map.put("M20", "NIL");
						map.put("M40", "NIL");
						map.put("M45", "NIL");
						map.put("D45", "NIL");
						map.put("D20", "NIL");
						map.put("D40", "NIL");
						map.put("nilvalues", checkData((String) row.get("NIL_VAL")));
					} else {

						map.put("Type", surname);
						map.put("M20", checkDoubleData(String.valueOf(row.get("M20"))));
						map.put("M40", checkDoubleData(String.valueOf(row.get("M40"))));
						map.put("M45", checkDoubleData(String.valueOf(row.get("M45"))));
						map.put("D45", checkDoubleData(String.valueOf(row.get("D45"))));
						map.put("D20", checkDoubleData(String.valueOf(row.get("D20"))));
						map.put("D40", checkDoubleData(String.valueOf(row.get("D40"))));
						map.put("nilvalues", checkData(String.valueOf(row.get("NIL_VAL"))));
					}
					hanson.add(map);

				}

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return hanson;
	}

}
