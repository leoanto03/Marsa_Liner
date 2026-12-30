package com.feedertech.operations.loading.robCodRequestForm;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.vessel.VesselMasterMsgUtil;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Repository
public class RobDAOImpl implements RobDAO {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(RobDAOImpl.class);

//	@Autowired
//	DataSource dataSource;

	@SuppressWarnings("deprecation")
	@Override
	public RobResultBean addDistance(RobBean objDistanceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		boolean isSuccess = false;
		RobResultBean objrob = new RobResultBean();
		try {
//			jdbcTemplate = new JdbcTemplate(dataSource);
			try{
			
			
			String createdBy = userDetails.getUserId();
            String robcode = "";
            String vesselOperator = jdbcTemplate.queryForObject("select get_vessel_optr('"+objDistanceBean.getVoyageNo()+"');", String.class);
            if ((vesselOperator != null && !vesselOperator.isEmpty() && objDistanceBean.getSlot() != null && !objDistanceBean.getSlot().isEmpty()) && (objDistanceBean.getPayer() != null && !objDistanceBean.getPayer().isEmpty()) 
            		&& ((vesselOperator.equalsIgnoreCase("BA1000") && objDistanceBean.getSlot().equalsIgnoreCase("C01224")) && (!objDistanceBean.getPayer().equalsIgnoreCase("P03697") && !objDistanceBean.getPayer().equalsIgnoreCase("P02849")))) {
    			objrob.setSuccess(false);
    			objrob.setRobNo(0);
    			objrob.setMessage("Payer should be TWF-LANKA or TRANSWORLD-DXB for this Vessel Operator and Slot Account!");
            } else if ((vesselOperator != null && !vesselOperator.isEmpty() && objDistanceBean.getSlot() != null && !objDistanceBean.getSlot().isEmpty())  && (objDistanceBean.getPayer() != null && !objDistanceBean.getPayer().isEmpty()) 
            		&& ((vesselOperator.equalsIgnoreCase("BA1000") && objDistanceBean.getSlot().equalsIgnoreCase("C01225")) && !objDistanceBean.getPayer().equalsIgnoreCase("P03243"))) {
            	objrob.setSuccess(false);
    			objrob.setRobNo(0);
    			objrob.setMessage("Payer should be XPF - DXB for this Vessel Operator and Slot Account!");
            } else {
            robcode = jdbcTemplate.queryForObject(RobQueryUtil.robcode, String.class);
            Integer	val= jdbcTemplate.queryForInt(RobQueryUtil.sAddRob,new Object[] {objDistanceBean.getVesselId(), objDistanceBean.getUnit20(),
            		objDistanceBean.getUnit40(),objDistanceBean.getContainer(),objDistanceBean.getCharge(),objDistanceBean.getRobReason(),objDistanceBean.getRobCost(),
            		objDistanceBean.getTrade(),objDistanceBean.getComments(),objDistanceBean.getCustomer(),createdBy,robcode ,objDistanceBean.getFromPort(),objDistanceBean.getToPort(),objDistanceBean.getEmptyLaden(),objDistanceBean.getVoyageNo(),objDistanceBean.getCodFee(),objDistanceBean.getSailingDate(),objDistanceBean.getPayer(),objDistanceBean.getSlot(),objDistanceBean.getWoNo()});

          if(val>0)
            {
        	  if (!objDistanceBean.getTrade().isEmpty())
  			{
  			 jdbcTemplate.update(RobQueryUtil.update_approved_by, userDetails.getUserId(),robcode);
  			
  			}
        	   if(objDistanceBean.getTrade()!= "" && objDistanceBean.getTrade() == "1" && objDistanceBean.getRobCost() != 0)
        	   {
        		   sendCostUpdateMail(objDistanceBean,robcode);
        	   }
            	sendMail(objDistanceBean,robcode);
            }
      	/*if (val>0 && !objDistanceBean.getTrade().isEmpty())
		{
			
				jdbcTemplate.update(RobQueryUtil.update_approved_by, userDetails.getUserId(),robcode);
		
		}*/
            
			objrob.setSuccess(true);
			objrob.setRobNo(val);
			objrob.setRobCode(robcode);
			}
			}catch(DuplicateKeyException de){
				isSuccess=false;
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objrob;
	}

	private Integer getId() {
		// TODO Auto-generated method stub
		Integer prCode = 0;
		try {
//			jdbcTemplate = new JdbcTemplate(dataSource);
			prCode = jdbcTemplate.queryForObject(RobQueryUtil.getAutoIncrement, Integer.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in FY_CODE Generation", e);
		}
		return prCode;
	}
	@Override
	public RobResultBean updateRob(RobBean objDistanceBean) throws CustomException {
		boolean issuccess = false;
		RobResultBean objrob = new RobResultBean();
		int value = 0;
		try {
        	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String robcode=objDistanceBean.getRobCode();
//			jdbcTemplate = new JdbcTemplate(dataSource);
			 String vesselOperator = jdbcTemplate.queryForObject("select get_vessel_optr('"+objDistanceBean.getVoyageNo()+"');", String.class);
	            if ((vesselOperator != null && !vesselOperator.isEmpty() && objDistanceBean.getSlot() != null && !objDistanceBean.getSlot().isEmpty()) && (objDistanceBean.getPayer() != null && !objDistanceBean.getPayer().isEmpty()) 
	            		&& ((vesselOperator.equalsIgnoreCase("BA1000") && objDistanceBean.getSlot().equalsIgnoreCase("C01224")) && (!objDistanceBean.getPayer().equalsIgnoreCase("P03697") && !objDistanceBean.getPayer().equalsIgnoreCase("P02849")))) {
	    			objrob.setSuccess(false);
	    			objrob.setMessage("Payer should be TWF-LANKA or TRANSWORLD-DXB for this Vessel Operator and Slot Account!");
	            } else if ((vesselOperator != null && !vesselOperator.isEmpty() && objDistanceBean.getSlot() != null && !objDistanceBean.getSlot().isEmpty())  && (objDistanceBean.getPayer() != null && !objDistanceBean.getPayer().isEmpty()) 
	            		&& ((vesselOperator.equalsIgnoreCase("BA1000") && objDistanceBean.getSlot().equalsIgnoreCase("C01225")) && !objDistanceBean.getPayer().equalsIgnoreCase("P03243"))) {
	            	objrob.setSuccess(false);
	    			objrob.setMessage("Payer should be XPF - DXB for this Vessel Operator and Slot Account!");
	            } else {
	            	RobBean oldbeanlog = getrobValues(String.valueOf(objDistanceBean.getRobNo())); 
	            	value = jdbcTemplate.update(RobQueryUtil.sUpdateRob, objDistanceBean.getVesselId(),objDistanceBean.getUnit20(),objDistanceBean.getUnit40(),objDistanceBean.getContainer(),objDistanceBean.getCharge(),
	            			objDistanceBean.getRobReason(),objDistanceBean.getRobCost(),objDistanceBean.getTrade(),objDistanceBean.getComments(),objDistanceBean.getCustomer(),
	            			userDetails.getUserId(),objDistanceBean.getFromPort(),objDistanceBean.getToPort(),objDistanceBean.getEmptyLaden(),objDistanceBean.getVoyageNo(),objDistanceBean.getCodFee(),objDistanceBean.getSailingDate(),objDistanceBean.getPayer(),objDistanceBean.getSlot(),objDistanceBean.getWoNo(),objDistanceBean.getRobNo());
	            	if(value>0)
	            	{
	            		if (!objDistanceBean.getTrade().isEmpty())
	            		{
	            			if(oldbeanlog.getTrade() == objDistanceBean.getTrade())
	            			{
					
	            			}
	            			else
	            			{
	            				value = jdbcTemplate.update(RobQueryUtil.update_approved_by, userDetails.getUserId(),robcode);
	            			}
	            		}
			if(userDetails.getUserId().equals("E046") || userDetails.getUserId().equals("E367") || userDetails.getUserId().equals("E402") || userDetails.getUserId().equals("1134") || userDetails.getUserId().equals("E868")|| userDetails.getUserId().equals("M001")) //"Sherry" or "Vinish.T.Mathew" or "CAPT. SUHAIL MUKADAM" or "ANTONY PUTHUSSERY"
			{
				if(objDistanceBean.getTrade()!= "" && objDistanceBean.getTrade().equals("1") && objDistanceBean.getRobCost() != 0 && objDistanceBean.getCodFee() !=0)
	        	   {
					if(oldbeanlog.getRobCost() == objDistanceBean.getRobCost() && oldbeanlog.getCodFee() == objDistanceBean.getCodFee() )
					{
	        		  System.out.println("Same cost Exists already");
					}
					else
					{
						 sendCostUpdateMail(objDistanceBean,robcode);
					}
	        	   }
			/*if(oldbeanlog.getRobCost() == objDistanceBean.getRobCost())
			{
				
			}*/
			
				
			sendUpdateMail(objDistanceBean,robcode);
				
			
			}
			}
		/*if (value>0 && !objDistanceBean.getTrade().isEmpty())
		{
			if(oldbeanlog.getTrade() == objDistanceBean.getTrade())
			{
				
			}
			else
			{
			value = jdbcTemplate.update(RobQueryUtil.update_approved_by, userDetails.getUserId(),robcode);
			
		}
		}*/
			objrob.setSuccess(true);
			objrob.setRobNo(objDistanceBean.getRobNo());
			objrob.setRobCode(robcode);
			
	            }
		
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return objrob;
	}
	
	
	@Override
	public RobBean getrobValues(String robNo) throws CustomException {
		RobBean objBean = new RobBean();
		List<RobBean> robList = new ArrayList<>();

		try {
			
//			jdbcTemplate = new JdbcTemplate(DATASOURCE);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { Integer.parseInt(robNo) };
			//Map row = jdbcTemplate.queryForMap(DistanceQueryUtil.sEditDistance, params, types);
			Map row = jdbcTemplate.queryForMap(RobQueryUtil.sEditRob, new Object[] { Integer.parseInt(robNo) });
			String robCode=(String)row.get("robCode");
			objBean.setRobNo((Integer) row.get("robNo"));
			objBean.setRobCode((String) row.get("robCode"));
			objBean.setVesselId((String) row.get("vessel"));
			objBean.setUnit20(((Long) row.get("unit20")).intValue());
			objBean.setUnit40(((Long) row.get("unit40")).intValue());
			objBean.setContainer((String) row.get("container"));
			objBean.setCharge((String) row.get("charge"));
			objBean.setRobReason((String) row.get("robReason"));
			objBean.setRobCost(((BigDecimal) row.get("robCost")).doubleValue());
			objBean.setTrade((String) row.get("trade"));
			objBean.setComments((String) row.get("comments"));
			objBean.setCustomer((String) row.get("customer"));
			objBean.setCreatedBy((String) row.get("createdBy"));
			objBean.setFromPort((String) row.get("fromPort"));
			objBean.setToPort((String) row.get("toPort"));
			objBean.setEmptyLaden((String) row.get("emptyLaden"));
			objBean.setVoyageNo((String) row.get("voyageNo"));
			objBean.setPayer((String) row.get("payer"));
			objBean.setSlot((String) row.get("slot"));
			objBean.setWoNo((String) row.get("woNo"));
//			Double d = new Double ((double) row.get("codFee"));
			if(row.get("codFee") != null){
				objBean.setCodFee(((BigDecimal) row.get("codFee")).doubleValue());
			}
			/*if (row.get("codFee") != null || row.get("codFee") != "" )
			{
			objBean.setCodFee(((BigDecimal) row.get("codFee")).doubleValue());
			}*/
			objBean.setSailingDate((String) row.get("sailingDate"));
			objBean.setEdit(true);
			robList.add(objBean);
			objBean.setFiles(fetchFileName(robCode));;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getList", e);
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}

	@Override
	public List<RobBean> getRobList(int limit, int offset) throws CustomException {
		try {
//			jdbcTemplate = new JdbcTemplate(dataSource);
			List<RobBean> lRobBean = jdbcTemplate.query(RobQueryUtil.sGetRobValues, new BeanPropertyRowMapper<>(RobBean.class));
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F3566", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			return lRobBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public boolean deleteRob(String robNo) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
//			jdbcTemplate = new JdbcTemplate(dataSource);
			//RobBean oldData = getOldData(dNo);
			value = jdbcTemplate.update(RobQueryUtil.sDeleteRob, Integer.parseInt(robNo));
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				/*UserLog userLog = userlogDao.userLogForDelete(oldData,dNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldData, userLog, null);*/
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	
	@Override
	public void insertFiles(String id, String filename, String path) {
		try {
//			jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(RobQueryUtil.INSERT_FILES, new Object[] { id, filename, path });

		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}

	}
	
	
	
	public List<QuotationFileBean> fetchFileName(String id) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		List<RobBean> files = new ArrayList<>();
		try {
//			jdbcTemplate = new JdbcTemplate(dataSource);
			files = jdbcTemplate.query(RobQueryUtil.getRobFilePath, new Object[]{id},new BeanPropertyRowMapper<>(RobBean.class));
			if(files != null)
			{
				
				for(int i=0;i<files.size();i++)
				{
					
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilepath(files.get(i).getRobpath() + "/" +files.get(i).getFilename());
						bean.setFilename(files.get(i).getFilename());
						bean.setRobCode(id);
						quotCharges.add(bean);

					}
				}
			
			
			/*String filepath = ConfigurationProps.exportFilesPath ;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(ConfigurationProps.exportFilesPath +  id + "/");
						bean.setRobCode(id);
						quotCharges.add(bean);

					}
				}
			}*/


	
			
 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}
	
	
	public synchronized boolean sendMail(RobBean objDistanceBean,String robcode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String toEmailIds[] = {"appsupport@marsaocean.com"};
//			String toEmailIds[] = {"paragondynamicsfeeeders@gmail.com"};
			Email email = new Email();
			
			String emailEmp =   jdbcTemplate.queryForObject(RobQueryUtil.email,new Object[] {userDetails.getUserId()},String.class);

			String sFromAddress = emailEmp;
			
			email.setFromEmailAddress(sFromAddress);
			
			String ccMail = null;
			ccMail = emailEmp;
//			ccMail = ccMail + "," +"paragondynamicsfeeeders@gmail.com";
//			ccMail = "sharmilaaamec@outlook.com";
//			ccMail = ccMail + "," +"paragondynamicsfeeeders@gmail.com";
			String[] ccMail1 = ccMail.split(",");
			email.setCcEmailAddress(ccMail1);
			String[] bccMail = { "support@paragondynamics.in","paragondynamicsfeeeders@gmail.com" };
			email.setBccEmailAddress(bccMail);

			
			

			String container = null;
			if (objDistanceBean.getContainer()== null) {
				container = "";
			} else {
				container = objDistanceBean.getContainer();
			}
			String vessel = null;
			if (objDistanceBean.getVesselId() == null) {
				vessel = "";
			} else {
				vessel = objDistanceBean.getVesselId();
			}

			email.setToEmailAddress(toEmailIds);

//			String bccMail = null;
//			bccMail = "paragondynamicsfeeeders@gmail.com";
		
			
//			 String[] bccEmailAddress = bccMail.split(",");
//			 email.setBccEmailAddress(bccEmailAddress);
			 
			/* DateFormat dateFormat = new SimpleDateFormat("dd/mm/yyyy");
				Date date = new Date();
				String requestedDate = dateFormat.format(date);
				System.out.println(dateFormat.format(date)); */

			String customer =   jdbcTemplate.queryForObject(RobQueryUtil.get_customer,new Object[] {objDistanceBean.getCustomer()},String.class);
			String payer =   jdbcTemplate.queryForObject(RobQueryUtil.get_payer_name,new Object[] {objDistanceBean.getPayer()},String.class);
			String requestedDate =   jdbcTemplate.queryForObject(RobQueryUtil.current_date,new Object[] {},String.class);
			email.setSubject("ROB/COD ("+ robcode + ") Requested for Updation Of Cost "  );
			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>");
			sb.append("<div>Dear Team,</div><br><br>");

			sb.append("<div style=\"width:100%\"> Please respond and update the cost of ROB Request immediately." + "</b></div><br><br>");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			//sb.append("<table align='center' border='0' style=\"width: 1398px; max-width: 100%;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">ROB Code</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Customer</td>" 
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Vessel</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Voyage</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Sailing Date</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Container Number</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Payer</td>" 
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Units 20</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Units 40</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">ROB Cost</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">COD Fee</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Requested Date</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Requested By</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Approved Status</td>"
					+ "</tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			// sTrHtml +=
			// "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > "
			// + "<a href=\"";
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + robcode + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + customer + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getVesselId() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getVoyageNo() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getSailingDate() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getContainer() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + payer + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getUnit20() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getUnit40() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getRobCost() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getCodFee() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + requestedDate + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + userDetails.getUserId() +" - "+ userDetails.getUsername()  + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + "PENDING" + "</td>");
			sb.append("<td style=\"padding: 1px;text-align: center;color: #000;\"></td>");
			sb.append("</tr> ");

			// trTag = trTag + sTrHtml;

			// sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = jdbcTemplate.queryForObject(RobQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());
			MailUtility.sendMail(email, "");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}

	
  public boolean sendUpdateMail(RobBean objDistanceBean,String robCode) {
				
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);


		try {
			Email email = new Email();
			// get payer email
			String emailID =   jdbcTemplate.queryForObject(RobQueryUtil.email,  new Object[] {objDistanceBean.getCreatedBy()},String.class);
			
			String emailEmp =   jdbcTemplate.queryForObject(RobQueryUtil.email,  new Object[] {userDetails.getUserId()},String.class);

			
			String sCreated = emailID ;
			sCreated = sCreated +",appsupport@marsaocean.com";
			
			String sFromAddress = emailEmp;
			
			email.setFromEmailAddress(sFromAddress);
			String ccMail = null;
			ccMail =emailID+","+emailEmp;
			//ccMail = ccMail + "," +"sharmilasarathi1795.com";
//			ccMail = "sharmilaaamec@outlook.com";
//			ccMail = ccMail + "," +"paragondynamicsfeeeders@gmail.com";
			String[] ccMail1 = ccMail.split(",");
			email.setCcEmailAddress(ccMail1);

			Double robCost = objDistanceBean.getRobCost();
			if ( robCost.isNaN() ) {
				robCost = 0.0;
			}

			String robcode = null;
			if (objDistanceBean.getRobCode() == null) {
				robcode = "";
			} else {
				robcode = objDistanceBean.getRobCode();
			}
			String customer = null;
			if (objDistanceBean.getCustomer() == null) {
				customer = "";
			} else {
				customer = objDistanceBean.getCustomer();
			}
//			String toEmailIds[] ={"paragondynamicsfeeeders@gmail.com"};
			String[] toEmailIds = sCreated.split(",");

		//	String toEmailIds[] ={emailID};
			email.setToEmailAddress(toEmailIds);
			String[] bccMail = { "support@paragondynamics.in","paragondynamicsfeeeders@gmail.com" };
			email.setBccEmailAddress(bccMail);
//			String bccMail = null;
//			bccMail = "paragondynamicsfeeeders@gmail.com";
		
			
//			 String[] bccEmailAddress = bccMail.split(",");
//			 email.setBccEmailAddress(bccEmailAddress);
			 
			String customerName =   jdbcTemplate.queryForObject(RobQueryUtil.get_customer,new Object[] {objDistanceBean.getCustomer()},String.class);
			String payerName =   jdbcTemplate.queryForObject(RobQueryUtil.get_payer_name,new Object[] {objDistanceBean.getPayer()},String.class);
			email.setSubject("ROB/COD ("+ robcode + ") Updated Alert ");
			StringBuffer sb = new StringBuffer();
			String approvedDate ="";
			String approvedBy ="";
			if (objDistanceBean.getTrade() != null && !objDistanceBean.getTrade().isEmpty() && objDistanceBean.getTrade().equals("1"))
			{
				approvedBy = userDetails.getUserId();
			
				 approvedDate = jdbcTemplate.queryForObject(RobQueryUtil.approved_date, new Object[] {robcode }, String.class);
				
				approvedBy =jdbcTemplate.queryForObject(RobQueryUtil.approved_by, new Object[] { robcode }, String.class);
			}
			
			String createdDate = jdbcTemplate.queryForObject(RobQueryUtil.created_date, new Object[] { robcode }, String.class);
			String createdBy = jdbcTemplate.queryForObject(RobQueryUtil.emp, new Object[] { objDistanceBean.getCreatedBy() }, String.class);
			String approvedStatus = jdbcTemplate.queryForObject(RobQueryUtil.approved_status, new Object[] { robcode }, String.class);

			sb.append("<html><body>");
			sb.append("<div>Dear " + "\t" + createdBy + "</div><br><br>");

			sb.append("<div style=\"width:100%\"> Response for ROB/COD Request ("+ robcode + ")" + "</b></div><br><br>");
			//sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;max-width: 100%;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">ROB Code</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Customer</td>" 
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Vessel</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Voyage</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Sailing Date</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Container Number</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Payer</td>" 
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Units 20</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Units 40</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">ROB Cost</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">COD Fee</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Requested Date</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Requested By</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Approved By</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Approved Date</td>"
					+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Approved Status</td>"
					+ "</tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			String sTrHtml = "<tr>";
			// sTrHtml +=
			// "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > "
			// + "<a href=\"";
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + robcode + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + customerName + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objDistanceBean.getVesselId() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objDistanceBean.getVoyageNo() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objDistanceBean.getSailingDate() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objDistanceBean.getContainer() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + payerName + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objDistanceBean.getUnit20() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objDistanceBean.getUnit40() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objDistanceBean.getRobCost() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + objDistanceBean.getCodFee() + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + createdDate  + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + createdBy  + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" +   approvedBy + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + approvedDate  + "</td>");
			sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + approvedStatus  + "</td>");

			sb.append("</tr> ");

			// trTag = trTag + sTrHtml;

			// sb.append(trTag);
			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html><br>");

			sb.append("<br>");
			sb.append("<div>Best Regards,</div>");
			String emp = jdbcTemplate.queryForObject(RobQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

			sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

			email.setBodyHtml(sb.toString());
			MailUtility.sendMail(email, "");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}
	


@Override
	public RobResultBean getdropdown() throws Exception {
		List<SelectivityBean> selectivity = new ArrayList<>();
		List<SelectivityBean> portList = new ArrayList<>();
		List<SelectivityBean> payerList = new ArrayList<>();
		List<SelectivityBean> slotList = new ArrayList<>();
		RobResultBean resultbean = new RobResultBean();
		try{
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			selectivity = jdbcTemplate.query(RobQueryUtil.get_mlo, new BeanPropertyRowMapper<>(SelectivityBean.class));
			portList = jdbcTemplate.query(RobQueryUtil.get_port, new BeanPropertyRowMapper<>(SelectivityBean.class));
			payerList = jdbcTemplate.query(RobQueryUtil.get_payer, new BeanPropertyRowMapper<>(SelectivityBean.class));
			slotList = jdbcTemplate.query(RobQueryUtil.get_slot_account, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultbean.setPortbean(portList);
			resultbean.setSelectivitybean(selectivity);
			resultbean.setPayerbean(payerList);
			resultbean.setSlotbean(slotList);
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		
		return resultbean;
	}


public synchronized boolean sendCostUpdateMail(RobBean objDistanceBean,String robcode) {
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	

	try {
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		String toEmailIds[] = {"appsupport@marsaocean.com"};
//		String toEmailIds[] = {"paragondynamicsfeeeders@gmail.com"};
		Email email = new Email();
		
		String emailEmp =   jdbcTemplate.queryForObject(RobQueryUtil.email,new Object[] {userDetails.getUserId()},String.class);

		String sFromAddress = emailEmp;
		
		email.setFromEmailAddress(sFromAddress);
		
//		String ccMail = null;
//		ccMail = "support@paragondynamics.in";
		// ccMail = ccMail + "," +"paragondynamicsfeeeders@gmail.com";
//		ccMail = "sharmilaaamec@outlook.com";
//		ccMail = ccMail + "," +"paragondynamicsfeeeders@gmail.com";
//		String[] ccMail1 = ccMail.split(",");
//		email.setCcEmailAddress(ccMail1);

		
		

		String container = null;
		if (objDistanceBean.getContainer()== null) {
			container = "";
		} else {
			container = objDistanceBean.getContainer();
		}
		String vessel = null;
		if (objDistanceBean.getVesselId() == null) {
			vessel = "";
		} else {
			vessel = objDistanceBean.getVesselId();
		}

		email.setToEmailAddress(toEmailIds);

		String[] bccMail = { "support@paragondynamics.in","paragondynamicsfeeeders@gmail.com" };
		email.setBccEmailAddress(bccMail);
//		String bccMail = null;
//		bccMail = "paragondynamicsfeeeders@gmail.com";
//	
//		
//		 String[] bccEmailAddress = bccMail.split(",");
//		 email.setBccEmailAddress(bccEmailAddress);
		 
		 String createdDate = jdbcTemplate.queryForObject(RobQueryUtil.created_date, new Object[] { robcode }, String.class);
			String createdBy = jdbcTemplate.queryForObject(RobQueryUtil.emp, new Object[] { objDistanceBean.getCreatedBy() }, String.class);
			String approvedStatus = jdbcTemplate.queryForObject(RobQueryUtil.approved_status, new Object[] { robcode }, String.class);

		String approvedDate = jdbcTemplate.queryForObject(RobQueryUtil.approved_date, new Object[] {robcode }, String.class);
				
		String	approvedBy =jdbcTemplate.queryForObject(RobQueryUtil.approved_by, new Object[] { robcode }, String.class);
		String customerName =   jdbcTemplate.queryForObject(RobQueryUtil.get_customer,new Object[] {objDistanceBean.getCustomer()},String.class);
		String payerName =   jdbcTemplate.queryForObject(RobQueryUtil.get_payer_name,new Object[] {objDistanceBean.getPayer()},String.class);

		email.setSubject("ROB/COD ("+ robcode + ") Cost Approved Alert "  );
		StringBuffer sb = new StringBuffer();

		sb.append("<html><body>");
		sb.append("<div>Dear Team,</div><br><br>");

		sb.append("<div style=\"width:100%\"> ROB/COD request approved with ROB cost  " + objDistanceBean.getRobCost()   + " and COD Fee " + objDistanceBean.getCodFee() + " </b></div><br><br>");
		sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
		//sb.append("<table align='center' border='0' style=\"width: 1398px; max-width: 100%;\">");
		sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">ROB Code</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Customer</td>" 
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Vessel</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Voyage</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Sailing Date</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Container Number</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Payer</td>" 
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Units 20</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Units 40</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">ROB Cost</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">COD Fee</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Requested Date</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Requested By</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Approved By</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Approved Date</td>"
				+ "<td style=\"padding: 10px; width:10%;background-color: #42A5F5;\">Approved Status</td>"
				+ "<td>"
				+ "</tr></tbody>");

		sb.append("<tbody style=\"background: #efeded;\">");
		String trTag = "";
		String sTrHtml = "<tr>";
		// sTrHtml +=
		// "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > "
		// + "<a href=\"";
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + robcode + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + customerName + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getVesselId() + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getVoyageNo() + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getSailingDate() + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getContainer() + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + payerName + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getUnit20() + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getUnit40() + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getRobCost() + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objDistanceBean.getCodFee() + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + createdDate + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + createdBy + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + approvedBy + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + approvedDate + "</td>");
		sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + approvedStatus + "</td>");

		sb.append("<td style=\"padding: 1px;text-align: center;color: #000;\"></td>");
		sb.append("</tr> ");

		// trTag = trTag + sTrHtml;

		// sb.append(trTag);
		sb.append("</tbody>");
		sb.append("</table>");
		sb.append("</body>");

		sb.append("</table></body></html><br>");

		sb.append("<br>");
		sb.append("<div>Best Regards,</div>");
		String emp = jdbcTemplate.queryForObject(RobQueryUtil.emp, new Object[] { userDetails.getUserId() }, String.class);

		sb.append(CommonUtil.returnEmptyForNull(emp) + "<br><br>");

		email.setBodyHtml(sb.toString());
		MailUtility.sendMail(email, "");
	} catch (Exception e) {
		e.printStackTrace();
	}

	return true;

}


@Override
public List<RobReportBean> requestForCorrection(RobReportBean objs) throws SQLException, DataAccessException, NumberFormatException {
	
	List<RobReportBean> reportBean =  new ArrayList<>();
	String whereCond = "";
	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	try
	{
		try {
			if(objs.getStatus() != null){
				whereCond = search(objs);

			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(isNullOrEmpty(whereCond) )
		{
		
			String sql=RobQueryUtil.GET_ROB_REPORT_WITHOUT_FILTER;
//			System.out.println("print the query ++++++++++++++++++++++++===" + sql);

			reportBean = jdbcTemplate.query(sql,
					new BeanPropertyRowMapper<>(RobReportBean.class));
		}
		else
		{
		String sql=RobQueryUtil.GET_ROB_REPORT +""+ whereCond   ;
//		System.out.println("print the query ++++++++++++++++++++++++===" + sql);

		reportBean = jdbcTemplate.query(sql,
				new BeanPropertyRowMapper<>(RobReportBean.class));
		
		}
		
		try {
			
			auditLogDao.auditLogForInsertList("", "F3572", "", "Search");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	 catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", e);

		}

	
	return reportBean;
	
}

public static boolean isNullOrEmpty(String str) {
    if(str != null && !str.isEmpty())
        return false;
    return true;
}
public String search(RobReportBean objs) throws SQLException {
	

	String whereCond = "";
//	System.out.println("Print the value of customer type");
	
	try {
		if((objs.getFromDate() != null && !objs.getFromDate().isEmpty())&&
				(objs.getToDate() != null && !objs.getToDate().isEmpty())){
			if (whereCond == "")
			{
				whereCond += "  (created_dt::date >= to_date('" + objs.getFromDate() + "','dd/mm/yyyy')";
				whereCond += " and created_dt::date <= to_date('" + objs.getToDate() + "','dd/mm/yyyy'))";

			}
			else
			{
				whereCond += " and (created_dt::date >= to_date('" + objs.getFromDate() + "','dd/mm/yyyy')";
				whereCond += " and created_dt::date <= to_date('" + objs.getToDate() + "','dd/mm/yyyy'))";

			}
			
		}else if (objs.getFromDate() != null && !objs.getFromDate().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
				whereCond += " and created_dt::date >= to_date('" + objs.getFromDate() + "','dd/mm/yyyy')";

			}
			else
			{
			whereCond += "  created_dt::date >= to_date('" + objs.getFromDate() + "','dd/mm/yyyy')";
			}
			
		}else if (objs.getToDate() != null && !objs.getToDate().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
			whereCond += " and created_dt::date <= to_date('" + objs.getToDate() + "','dd/mm/yyyy')";
		}
			else
			{
				whereCond += "  created_dt::date <= to_date('" + objs.getToDate() + "','dd/mm/yyyy')";

			}
		}
		
		if (objs.getVesselId() != null && !objs.getVesselId().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
			whereCond += " and vessel = '"+ objs.getVesselId() + "'";
			
			}
			else
			{
				whereCond += "  vessel = '"+ objs.getVesselId() + "'";
			}
		}
		

		if (objs.getVoyageNo() != null && !objs.getVoyageNo().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
				whereCond += " and  voyage = '"+ objs.getVoyageNo()+ "'";
			}
			else
			{
				whereCond += "  voyage = '"+ objs.getVoyageNo()+ "'";

			}
		}
	
		
		if (objs.getPol() != null && !objs.getPol().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
			whereCond += " and from_port = '"+ objs.getPol()+ "'";
			}
			else
			{
				whereCond += " from_port = '"+ objs.getPol()+ "'";
			}
		}
		
		if (objs.getPod() != null && !objs.getPod().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
			whereCond += " and to_port = '"+ objs.getPod()+ "'";
			}
			else
			{
			whereCond += "  to_port = '"+ objs.getPod()+ "'";

			}
		}
		
		/*if (objs.getStatus() != null && !objs.getStatus().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
			whereCond += " and trade = '"+ objs.getStatus()+ "'";
			}
			else
			{
			whereCond += "  trade = '"+ objs.getStatus()+ "'";

			}
		}*/
		
		
		if (objs.getStatus() != null && !objs.getStatus().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty()) {

				if (objs.getStatus().equals("0")) {

					whereCond += " and null_or_empty(trade)";

					
				} else {
					whereCond += " and trade = '" + objs.getStatus() + "'";
				}
			} else {
				if (objs.getStatus().equals("0")) {
					whereCond += " null_or_empty(trade) ";
				} 					

				else {
				whereCond += "  trade = '" + objs.getStatus() + "'";
				}
			}
		}
		
		if (objs.getRobCode() != null && !objs.getRobCode().isEmpty()) {
			if (whereCond != "" && !whereCond.isEmpty())
			{
				whereCond += " and rob_code = '"+ objs.getRobCode()+ "'";

			}
			else
			{
				whereCond += "  rob_code = '"+ objs.getRobCode()+ "'";

			}
		}
	
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	return whereCond;
	
	}


	@Override
	public boolean update_robInvoice(String robNo,String invoiceNo) {

		boolean issucces = false;
		int value = 0;
		try {
			value = jdbcTemplate.update(RobQueryUtil.update_ROB_invoice, invoiceNo,robNo );
		} catch (Exception e) {
			//LOGGER.error("Error in Delete", e);
			e.printStackTrace();
		}
		return issucces;
	}

	@Override
	public RobResultBean getVoyagePortList(String voyageCode, boolean isAgent, String portList) {
		RobResultBean objResultBean = new RobResultBean();
		RobBean polobjbean = null;
		RobBean podobjbean = null;
		List<Map<String, Object>> polrows = null;
		List<Map<String, Object>> podrows = null;
		List<RobBean> alPolList = new ArrayList<>();
		List<RobBean> alPodList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			if (!isAgent ){
				if( portList!=null  && !portList.isEmpty() && !portList.equalsIgnoreCase("''") ){
					if(userDetails.getCompanyCode().matches("C0028")){
						String query = "and (case when (select count(*) from voyage vt where vt.sector_id in('CIX','GALEX') and vt.voyage_id= '"+voyageCode+"')>0 then 1=1 else  ( from_port_id in (" + portList + ") ) end)";
						polrows = jdbcTemplate.queryForList(RobQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
					}else{
						String query = "and  ( from_port_id in (" + portList + ") ) ";
						polrows = jdbcTemplate.queryForList(RobQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
					}
				}else{
					if (userDetails.getUserId().equalsIgnoreCase("E668")) {
						String query = "and  ( from_port_id in ('AEJE1','AEJE2','AEJE3','AEJE4','JEA ANCH') ) ";
						polrows = jdbcTemplate.queryForList(RobQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });		
					} else {
						polrows = jdbcTemplate.queryForList(RobQueryUtil.getPortByVoyageId(null), new Object[] { voyageCode });							
					}
				}
				podrows = jdbcTemplate.queryForList(RobQueryUtil.GET_POD, new Object[] { voyageCode });	
				
				
			} else if (isAgent && !portList.equalsIgnoreCase(null) ) {
				String query = "and (case when (select count(*) from voyage vt where vt.sector_id in('CSC','GALEX') and vt.voyage_id= '"+voyageCode+"')>0 then 1=1 else  ( from_port_id in (" + portList + ") ) end)";
				polrows = jdbcTemplate.queryForList(RobQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
				podrows = jdbcTemplate.queryForList(RobQueryUtil.GET_POD, new Object[] { voyageCode });
			}

			for (Map row : polrows) {
				polobjbean = new RobBean();
				String from_port_id = String.valueOf(row.get("from_port_id"));
				String port_sequence = String.valueOf(row.get("port_sequence"));
				String port = port_sequence + "-" + from_port_id;
				polobjbean.setId(port);
				polobjbean.setText(port);
				polobjbean.setPortSeqid(port);
				alPolList.add(polobjbean);
			}
			objResultBean.setListPolList(alPolList);

			for (Map row1 : podrows) {
				podobjbean = new RobBean();
				String from_port_id = String.valueOf(row1.get("from_port_id"));
				String port_sequence = String.valueOf(row1.get("port_sequence"));
				String port = port_sequence + "-" + from_port_id;
				podobjbean.setId(port);
				podobjbean.setText(port);
				podobjbean.setPortSeqid(port);
				alPodList.add(podobjbean);
			}

			objResultBean.setListPodList(alPodList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyagePortList", e);
		}
		return objResultBean;

	}
}
