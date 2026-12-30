package com.feedertech.commercial.insurance.clapproval;

import java.io.File;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections4.map.HashedMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.HMApproval.HMApprovalQueryUtil;
import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.commercial.insurance.lohapproval.LohApprovalQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.transaction.purchaseCreditNote.PuchaseCreditNoteDetailBean;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteBean;
import com.feedertech.finance.transaction.purchaseCreditNote.PurchaseCreditNoteQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class ClApprovalDaoImpl implements ClApprovalDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired	
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public ClApprovalResultBean getClList(String year, String ownerType,String vessel) {
		ClApprovalResultBean resultBean = new ClApprovalResultBean();
		List<ClApproval> insuraneLohList = new ArrayList<>();
		List<ClApprovalDtl> lohApprovedDtlList = new ArrayList<>();
		List<ClApproval> insuraneLohListByVessel = new ArrayList<>();
		List<ClApprovalDtl> lohApprovedDtlListByVessel = new ArrayList<>();
		try {
			System.out.println("year :"+year);
			
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(year))){
				  year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}

			insuraneLohList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_LIST, new BeanPropertyRowMapper<>(ClApproval.class), year);
			lohApprovedDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_dtls, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year);

			insuraneLohListByVessel = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_LIST + " and upper(vessel_name) like '%"+vessel.toUpperCase()+"%' ", new BeanPropertyRowMapper<>(ClApproval.class), year);
			lohApprovedDtlListByVessel = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_dtls +" and upper(vessel_name) like '%"+vessel.toUpperCase()+"%' " , new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year);

			resultBean.setInsuraneLohList(insuraneLohListByVessel);
			resultBean.setLohAprdDetailList(lohApprovedDtlListByVessel);

			resultBean.setInsuraneLohListNew(insuraneLohList);
			resultBean.setLohAprdDetailListNew(lohApprovedDtlList);
			
			resultBean.setYear(year);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		try {
			auditLogDao.auditLogForInsertList("","F3518","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public ClApprovalResultBean getClFullList(String year, String vessel) {
		ClApprovalResultBean resultBean = new ClApprovalResultBean();
		List<ClApproval> insuraneLohList = new ArrayList<>();
		List<ClApprovalDtl> lohApprovedDtlList = new ArrayList<>();
		List<ClApproval> insuraneLohListByVessel = new ArrayList<>();
		List<ClApproval> insuraneCreditListByVessel = new ArrayList<>();
		List<ClApprovalDtl> lohApprovedDtlListByVessel = new ArrayList<>();

		List<ClApprovalDtl> lohPendingPIDtlList = new ArrayList<>();
		List<ClApprovalDtl> lohPendingFDDDtlList = new ArrayList<>();
		List<ClApprovalDtl> lohPendingDTHtlList = new ArrayList<>();
		List<ClApprovalDtl> lohPendingBunkerDtlList = new ArrayList<>();
		List<ClApprovalDtl> lohPendingCNDtlList = new ArrayList<>();
		List<ClApprovalDtl> lohPendingOtherDtlList = new ArrayList<>();
		try {
			System.out.println("year :"+year);
			
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(year))){
				  year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			String conditionInsu = "";
			if (vessel != null && !vessel.isEmpty() && !vessel.equalsIgnoreCase("undefined")) {
				conditionInsu =" and upper(vessel_name) like '%"+vessel.toUpperCase()+"%'";
			}
			
			String condition = "";
			if (vessel != null && !vessel.isEmpty() && !vessel.equalsIgnoreCase("undefined")) {
				condition =" and upper(vessel_name) like '%"+vessel.toUpperCase()+"%'";
			}
			condition += "group by vessel_name,year";

			insuraneLohList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_LIST, new BeanPropertyRowMapper<>(ClApproval.class), year);
			lohApprovedDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_dtls, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year);

			insuraneLohListByVessel = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_LIST + conditionInsu, new BeanPropertyRowMapper<>(ClApproval.class), year);

			lohApprovedDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_DTL_LIST_GROUP + condition, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year);

			if (vessel != null && !vessel.isEmpty() && !vessel.equalsIgnoreCase("undefined")) {
				Integer checkingCond = jdbcTemplate.queryForObject(ClApprovalQueryUtil.check_credit_exist, new Object[] { year, vessel }, Integer.class);
				if (checkingCond > 0) {
					insuraneCreditListByVessel = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_CREDIT_TYPE_LIST + conditionInsu,
							new BeanPropertyRowMapper<>(ClApproval.class), year);
					insuraneLohListByVessel.addAll(insuraneCreditListByVessel);
				}
				Double getTotalPremium = jdbcTemplate.queryForObject(ClApprovalQueryUtil.get_total_premium, new Object[] { year, vessel }, Double.class);
				Double getCNPremium = jdbcTemplate.queryForObject(ClApprovalQueryUtil.get_credit_total_premium, new Object[] { year, vessel }, Double.class);
				resultBean.setTotalPremium(getTotalPremium);
				resultBean.setTotalCNPremium(getCNPremium);
			}
			
			for (ClApprovalDtl row : lohApprovedDtlList) {
				String conditionInsuInnsd = "";
				if (row.getVesselName() != null && !row.getVesselName().isEmpty() && !row.getVesselName().equalsIgnoreCase("undefined")) {
					conditionInsuInnsd =" and upper(vessel_name) like '%"+row.getVesselName().toUpperCase()+"%'";
				}
				List<ClApprovalDtl> subBunkerRateList = new ArrayList<>();
				subBunkerRateList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_dtls + conditionInsuInnsd, new Object[] { row.getYear(),row.getYear(),row.getYear() },
						new BeanPropertyRowMapper<>(ClApprovalDtl.class));
				row.setSubListStatus(false);		
				if (subBunkerRateList.size() > 0) {
					for (ClApprovalDtl rowFiles : subBunkerRateList) {
						rowFiles.setFiles(fetchFileName(rowFiles.getId()));
					}
				}
				row.setSubList(subBunkerRateList);
			}

			lohPendingPIDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_Type + conditionInsu, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year, "P&I");	
			if (lohPendingPIDtlList.size() > 0) {
				for (ClApprovalDtl rowPIFiles : lohPendingPIDtlList) {
					rowPIFiles.setFiles(fetchFileName(rowPIFiles.getId()));
				}
			}
			resultBean.setPendingDtlPIList(lohPendingPIDtlList);

			lohPendingFDDDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_Type + conditionInsu, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year, "FD&D");	
			if (lohPendingFDDDtlList.size() > 0) {
				for (ClApprovalDtl rowFDDtlFiles : lohPendingFDDDtlList) {
					rowFDDtlFiles.setFiles(fetchFileName(rowFDDtlFiles.getId()));
				}
			}
			resultBean.setPendingDtlFDDList(lohPendingFDDDtlList);

			lohPendingDTHtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_Type + conditionInsu, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year, "DTH");	
			if (lohPendingDTHtlList.size() > 0) {
				for (ClApprovalDtl rowDTHFiles : lohPendingDTHtlList) {
					rowDTHFiles.setFiles(fetchFileName(rowDTHFiles.getId()));
				}
			}
			resultBean.setPendingDtlDTHList(lohPendingDTHtlList);

			lohPendingBunkerDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_Type + conditionInsu, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year, "Bunker");	
			if (lohPendingBunkerDtlList.size() > 0) {
				for (ClApprovalDtl rowBunkerFiles : lohPendingBunkerDtlList) {
					rowBunkerFiles.setFiles(fetchFileName(rowBunkerFiles.getId()));
				}
			}
			resultBean.setPendingDtlBunkerList(lohPendingBunkerDtlList);

			lohPendingCNDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_Type + conditionInsu, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year, "Credit Note");
			if (lohPendingCNDtlList.size() > 0) {
				for (ClApprovalDtl rowOtherFiles : lohPendingCNDtlList) {
					rowOtherFiles.setFiles(fetchFileName(rowOtherFiles.getId()));
				}
			}
			resultBean.setPendingDtlCNList(lohPendingCNDtlList);

			lohPendingOtherDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST_dtls_others + conditionInsu, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year,year,year);	
			if (lohPendingOtherDtlList.size() > 0) {
				for (ClApprovalDtl rowOtherFiles : lohPendingOtherDtlList) {
					rowOtherFiles.setFiles(fetchFileName(rowOtherFiles.getId()));
				}
			}
			resultBean.setPendingDtlOtherList(lohPendingOtherDtlList);
			
			
			resultBean.setInsuraneLohList(insuraneLohListByVessel);
			resultBean.setLohAprdDetailList(lohApprovedDtlList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		try {
			auditLogDao.auditLogForInsertList("","F3755","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return resultBean;
	}
	
	private List<ClApprovalDtl> fetchFileName(Integer insuranceDtlId) {

		List<ClApprovalDtl> bean = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/CLINSURANCE/"+insuranceDtlId;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	ClApprovalDtl bean1=new ClApprovalDtl();
			        	bean1.setFilename(fileEntry.getName());
			        	bean1.setFilepath("/MARSALINER/"+filepath);
			        	bean1.setInsDtlId(insuranceDtlId);
						bean.add(bean1);
			           
			        }
			    }
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	
	
	@Override
	public ClApprovalResultBean ApprovedList(String year,String vessel) {
		ClApprovalResultBean resultBean = new ClApprovalResultBean();

		List<ClApprovalDtl> lohApprovedDtlList = new ArrayList<>();
		try {
			System.out.println("year :"+year);
			
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(year))){
				  year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			if (vessel != null && !vessel.isEmpty() && !vessel.equalsIgnoreCase("undefined")) {
				lohApprovedDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_APPROVED_LIST+" and upper(vessel_name)= upper('"+vessel+"') ", new BeanPropertyRowMapper<>(ClApprovalDtl.class), year);
			} else {
				lohApprovedDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_APPROVED_LIST, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year);
			}
			resultBean.setApprovedList(lohApprovedDtlList);
			resultBean.setApprovedListVsl(lohApprovedDtlList);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public ClApprovalResultBean ApprovedListWithFilter(String year,String vessel,String fromDate,String toDate) {
		ClApprovalResultBean resultBean = new ClApprovalResultBean();

		List<ClApprovalDtl> lohApprovedDtlList = new ArrayList<>();
		try {
			System.out.println("year :"+year);
			
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(year))){
				  year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			
			String condition = "";
			if (vessel != null && !vessel.isEmpty() && !vessel.equalsIgnoreCase("undefined")) {
				condition += "and upper(vessel_name)= upper('"+vessel+"')";
			}
			if (fromDate != null && !fromDate.isEmpty() && !fromDate.equalsIgnoreCase("undefined")) {
				condition += "and cl_date::date>=to_date('"+fromDate+"','DD/MM/YYY')";
			}
			if (toDate != null && !toDate.isEmpty() && !toDate.equalsIgnoreCase("undefined")) {
				condition += "and cl_date::date<=to_date('"+toDate+"','DD/MM/YYY')";
			}
			
			lohApprovedDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_APPROVED_LIST+condition, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year);
			
			resultBean.setApprovedList(lohApprovedDtlList);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public ClApprovalResultBean getClPeriodList(String year, int period) {
		ClApprovalResultBean resultBean = new ClApprovalResultBean();
		List<ClApprovalDtl> lohPeriodList = new ArrayList<>();
		List<ClApprovalDtl> lohApprovedDtlList = new ArrayList<>();
		try {
			//
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(year))){
				  year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			
			lohApprovedDtlList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_INSURANCE_TYPE_DTL_LIST, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year);
			lohPeriodList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_PERIOD_LIST, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year, period, year);
			resultBean.setLohPeriodList(lohPeriodList);
			resultBean.setLohAprdDetailList(lohApprovedDtlList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public ClApprovalResultBean getClVslPeriodList(String year, int period,String vessel) {
		ClApprovalResultBean resultBean = new ClApprovalResultBean();
		List<ClApprovalDtl> lohPeriodList = new ArrayList<>();
		try {
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(year))){
				  year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			lohPeriodList = jdbcTemplate.query(ClApprovalQueryUtil.SELECT_CL_VSL_PERIOD_LIST, new BeanPropertyRowMapper<>(ClApprovalDtl.class), year, vessel, period, year);
			String totalDtlAmt = jdbcTemplate.queryForObject(LohApprovalQueryUtil.GET_TOTAL_AMT_DTL,new Object[]{period,year,vessel},String.class);
			lohPeriodList.get(0).setTotalDtlAmt(totalDtlAmt);
			System.out.println(lohPeriodList.size());
			
			resultBean.setLohPeriodList(lohPeriodList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public ClApprovalResultBean saveClDetailList(ClApproval lohApproval) {
		ClApprovalResultBean resultBean = new ClApprovalResultBean();
		//////Comments added////////
		List <Map<String,Double>> insertlist = new ArrayList<>();
		Map<String,Double> insTmp = new HashedMap<>();
		try {
			resultBean.setSuccess(false);
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(lohApproval.getYear()))){
				lohApproval.setYear( String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
			}
			Integer lohAppId = null;
			boolean is_save = false;
			////////is_save = false - > then not allowed to save///// 
			try{
				lohAppId = jdbcTemplate.queryForInt(ClApprovalQueryUtil.COUNT_CL, lohApproval.getPeriod(), lohApproval.getYear());
			}catch(EmptyResultDataAccessException ex){
				
			}
			System.out.println(lohApproval.getPeriod());
			if (lohAppId == null || lohAppId==0) {
				//////To allow direct save instead of checking detail table as it is  new header created////
				is_save = true;
				lohAppId = jdbcTemplate.queryForInt(ClApprovalQueryUtil.INSERT_CL_APPROVE, lohApproval.getPeriod(), lohApproval.getYear());
			}
			
			for (ClApprovalDtl lohApprovalDtl : lohApproval.getClDetailList()) {
				if(lohApprovalDtl.isSelect()){
					if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
						if(insTmp== null || insTmp.isEmpty()){
							insTmp = new HashedMap<>();
							insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), lohApprovalDtl.getAmount());
						}else{
							if(insTmp.containsKey(lohApprovalDtl.getVesselName().toUpperCase())){
								insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), (insTmp.get(lohApprovalDtl.getVesselName().toUpperCase())+lohApprovalDtl.getAmount() )  );
							}else{
								insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), lohApprovalDtl.getAmount());	
							}
						}
					}
				}						
			}
			
			List<Map<String, Object>> vslAmtList = jdbcTemplate.queryForList(ClApprovalQueryUtil.GET_VESSEL_AMOUNT, lohApproval.getYear(),Double.parseDouble(lohApproval.getYear()) );
			
			if(is_save==false){
			/////this is checked if header already exists//////
							/////initializing as true////
				is_save = true;
				for (Entry<String, Double> entry : insTmp.entrySet()) {
					for (Map<String, Object> row3 : vslAmtList) {
						if(row3.get("vesselname") != null && row3.get("vesselname").toString().equals(entry.getKey()) && entry.getValue()>Double.parseDouble(row3.get("tobepaid").toString()) ){
							is_save = false;
							break;
						}
					}
				}
				
				if(is_save==true){
					for (ClApprovalDtl lohApprovalDtl : lohApproval.getClDetailList()) {
						if(lohApprovalDtl.isSelect()){
							if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
								//////checking count////
								int count = jdbcTemplate.queryForObject(ClApprovalQueryUtil.CHECK_CL_COUNT,new Object[]{lohAppId,lohApprovalDtl.getInsuranceTypeId(),lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName()},Integer.class);
								if(count>0){
									///////breaking the loop if any of the detail is already available in system/////
									is_save = false;
									break;
								}
							}
						}						
					}
				}
			}
			
			if(is_save){
				for (ClApprovalDtl lohApprovalDtl : lohApproval.getClDetailList()) {
					if(lohApprovalDtl.isSelect()){
							if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
								jdbcTemplate.update(ClApprovalQueryUtil.INSERT_CL_APPROVE_DTL, lohAppId, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getClDate(),
										lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName(),lohApproval.getYear(), lohApprovalDtl.getRemarks(), lohApproval.getPeriod(),lohApprovalDtl.getQuarter(),lohApprovalDtl.getInstalment());
								System.out.println("INSERT_LOH_APPROVE_DTL");
						}
						
						System.out.println("SAVE");
						resultBean.setSuccess(true);
					}						
				}
			}else{
				resultBean.setMessage("Already exists for the same!");
				resultBean.setSuccess(false);
			}

		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("Failed!");
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	@Override
	public ClApprovalResultBean saveClDetailNewScreen(ClApproval lohApproval) {
		ClApprovalResultBean resultBean = new ClApprovalResultBean();
		//////Comments added////////
		List <Map<String,Double>> insertlist = new ArrayList<>();
		Map<String,Double> insTmp = new HashedMap<>();
		try {
			resultBean.setSuccess(false);
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(lohApproval.getYear()))){
				lohApproval.setYear( String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
			}
			Integer lohAppId = null;
			Integer lohAppDtlId = null;
			boolean is_save = false;
			////////is_save = false - > then not allowed to save///// 
			try{
				lohAppId = jdbcTemplate.queryForInt(ClApprovalQueryUtil.COUNT_CL, lohApproval.getPeriod(), lohApproval.getYear());
			}catch(EmptyResultDataAccessException ex){
				
			}
			System.out.println(lohApproval.getPeriod());
			if (lohAppId == null || lohAppId==0) {
				//////To allow direct save instead of checking detail table as it is  new header created////
				is_save = true;
				lohAppId = jdbcTemplate.queryForInt(ClApprovalQueryUtil.INSERT_CL_APPROVE, lohApproval.getPeriod(), lohApproval.getYear());
			}
			
			for (ClApprovalDtl lohApprovalDtl : lohApproval.getClDetailList()) {
					if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
						if(insTmp== null || insTmp.isEmpty()){
							insTmp = new HashedMap<>();
							insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), lohApprovalDtl.getAmount());
						}else{
							if(insTmp.containsKey(lohApprovalDtl.getVesselName().toUpperCase())){
								insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), (insTmp.get(lohApprovalDtl.getVesselName().toUpperCase())+lohApprovalDtl.getAmount() )  );
							}else{
								insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), lohApprovalDtl.getAmount());	
							}
						}
					}					
			}

			for (ClApprovalDtl validationBean : lohApproval.getClDetailList()) {
			if (validationBean.getQuarter().equalsIgnoreCase("Credit Note") ) {

				List<Map<String, Object>> vslAmtList = jdbcTemplate.queryForList(ClApprovalQueryUtil.GET_VESSEL_AMOUNT_CN, lohApproval.getYear(),Double.parseDouble(lohApproval.getYear()) );
				
				if(is_save==false){
					is_save = true;
					for (Entry<String, Double> entry : insTmp.entrySet()) {
						for (Map<String, Object> row3 : vslAmtList) {
							if(row3.get("vesselname") != null && row3.get("vesselname").toString().equals(entry.getKey()) && entry.getValue()>Double.parseDouble(row3.get("tobepaid").toString()) ){
								is_save = false;
								resultBean.setMessage("Amount exceeding more than total premium for this type!");
								break;
							}
						}
					}
					
					if(is_save==true){
						for (ClApprovalDtl lohApprovalDtl : lohApproval.getClDetailList()) {
								if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
									//////checking count////
									int count = jdbcTemplate.queryForObject(ClApprovalQueryUtil.CHECK_CL_COUNT,new Object[]{lohAppId,lohApprovalDtl.getInsuranceTypeId(),lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName()},Integer.class);
									if(count>0){
										///////breaking the loop if any of the detail is already available in system/////
										is_save = false;
										resultBean.setMessage("Already exists for the same!");
										break;
									}
								}
							}						
						}
				}
				
				if(is_save){
					for (ClApprovalDtl lohApprovalDtl : lohApproval.getClDetailList()) {
								if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
									lohAppDtlId = jdbcTemplate.queryForInt(ClApprovalQueryUtil.INSERT_CL_APPROVE_DTL, lohAppId, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getClDate(),
											lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName(),lohApproval.getYear(), lohApprovalDtl.getRemarks(), lohApproval.getPeriod(),lohApprovalDtl.getQuarter(),lohApprovalDtl.getInstalment());
//									jdbcTemplate.update(ClApprovalQueryUtil.INSERT_CL_APPROVE_DTL, lohAppId, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getClDate(),
//											lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName(),lohApproval.getYear(), lohApprovalDtl.getRemarks(), lohApproval.getPeriod(),lohApprovalDtl.getQuarter(),lohApprovalDtl.getInstalment());
									System.out.println("INSERT_LOH_APPROVE_DTL");
							}
							System.out.println("SAVE");
							resultBean.setSuccess(true);
							resultBean.setInsDtlID(lohAppDtlId);
					}
				}else{
					resultBean.setSuccess(false);
				}
								
			} else {
			List<Map<String, Object>> vslAmtList = jdbcTemplate.queryForList(ClApprovalQueryUtil.GET_VESSEL_AMOUNT, lohApproval.getYear(),Double.parseDouble(lohApproval.getYear()) );
			
			if(is_save==false){
				is_save = true;
				for (Entry<String, Double> entry : insTmp.entrySet()) {
					for (Map<String, Object> row3 : vslAmtList) {
						if(row3.get("vesselname") != null && row3.get("vesselname").toString().equals(entry.getKey()) && entry.getValue()>Double.parseDouble(row3.get("tobepaid").toString()) ){
							is_save = false;
							resultBean.setMessage("Amount exceeding more than total premium!");
							break;
						}
					}
				}
				
				if(is_save==true){
					for (ClApprovalDtl lohApprovalDtl : lohApproval.getClDetailList()) {
							if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
								//////checking count////
								int count = jdbcTemplate.queryForObject(ClApprovalQueryUtil.CHECK_CL_COUNT,new Object[]{lohAppId,lohApprovalDtl.getInsuranceTypeId(),lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName()},Integer.class);
								if(count>0){
									///////breaking the loop if any of the detail is already available in system/////
									is_save = false;
									resultBean.setMessage("Already exists for the same!");
									break;
								}
							}
						}						
					}
			}
			
			if(is_save){
				for (ClApprovalDtl lohApprovalDtl : lohApproval.getClDetailList()) {
							if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
								lohAppDtlId = jdbcTemplate.queryForInt(ClApprovalQueryUtil.INSERT_CL_APPROVE_DTL, lohAppId, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getClDate(),
										lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName(),lohApproval.getYear(), lohApprovalDtl.getRemarks(), lohApproval.getPeriod(),lohApprovalDtl.getQuarter(),lohApprovalDtl.getInstalment());
//								jdbcTemplate.update(ClApprovalQueryUtil.INSERT_CL_APPROVE_DTL, lohAppId, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getClDate(),
//										lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName(),lohApproval.getYear(), lohApprovalDtl.getRemarks(), lohApproval.getPeriod(),lohApprovalDtl.getQuarter(),lohApprovalDtl.getInstalment());
								System.out.println("INSERT_LOH_APPROVE_DTL");
						}
						System.out.println("SAVE");
						resultBean.setSuccess(true);
						resultBean.setInsDtlID(lohAppDtlId);
				}
			}else{
				resultBean.setSuccess(false);
			}
			}
			}
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("Failed!");
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	

	@Override	
	public void insertFiles(String insuranceNo, String  filename,String  path)  {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
			 	jdbcTemplate.update(ClApprovalQueryUtil.INSERT_FILES, new Object[] { insuranceNo, filename,path });
			 
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}
	
	@Override
	public String insertUploadData(List<ClApprovalDtl> listbean){
		String alrtMsg ="";
		int value=0;
		try{
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String HmIVBroker = "",HmWarRiskBroker = "",HmIVPeriod = "",HmWarRiskPeriod = "";
			Map<String,Double> insTmp = new HashedMap<>();
			for (ClApprovalDtl lohApprovalDtl : listbean) {
				if(lohApprovalDtl.isSelect()){
					if(lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
						if(insTmp== null || insTmp.isEmpty()){
							insTmp = new HashedMap<>();
							insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), lohApprovalDtl.getAmount());
						}else{
							if(insTmp.containsKey(lohApprovalDtl.getVesselName().toUpperCase())){
								insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), (insTmp.get(lohApprovalDtl.getVesselName().toUpperCase())+lohApprovalDtl.getAmount() )  );
							}else{
								insTmp.put(lohApprovalDtl.getVesselName().toUpperCase(), lohApprovalDtl.getAmount());	
							}
						}
					}
				}						
			}
			
			for (ClApprovalDtl dtlbean : listbean) {
				boolean is_save = false;
				String fDate = "", tDate = "", HMAmt = "", WARAmt = "", InsType = "", insurance_master_id = "";
				List<Map<String, Object>> vslAmtList = jdbcTemplate.queryForList(ClApprovalQueryUtil.GET_VESSEL_AMOUNT, dtlbean.getYear(), Double.parseDouble(dtlbean.getYear()));

				List<Map<String, Object>> getRow = jdbcTemplate.queryForList(
						" select to_char(hm.from_date,'DD/MM/YYYY') as fdate,to_char(hm.to_Date,'DD/MM/YYYY') as tdate, total_premium::text as hmamt, insurance_type_id::text as instypeid,hm.insurance_master_id::text as insurance_master_id,hm.broker_code::text HmIVBroker,hm.club_code as clubCode  FROM INSURANCE_TYPE_CL hm join insurance_master im on im.insurance_master_id=hm.insurance_master_id join vessel_master v  on v.vessel_code=im.vessel_code    WHERE im.for_year = ? and upper(v.vessel_name) = upper( ? )",
						new Object[] { dtlbean.getYear(), dtlbean.getVesselName() });
				for (Map<String, Object> getData : getRow) {
					fDate = ((String) getData.get("fdate"));
					tDate = ((String) getData.get("tdate"));
					HMAmt = ((String) getData.get("hmamt"));
					InsType = ((String) getData.get("instypeid"));
					insurance_master_id = ((String) getData.get("insurance_master_id"));
					HmIVBroker = ((String) getData.get("HmIVBroker"));
				}

				Integer lohAppId = null;
				try {
					lohAppId = jdbcTemplate.queryForInt(ClApprovalQueryUtil.COUNT_CL, "1", dtlbean.getYear());
				} catch (EmptyResultDataAccessException ex) {
				}
				if (lohAppId == null || lohAppId == 0) {
					////// To allow direct save instead of checking detail table as
					////// it is new header created////
					is_save = true;
					lohAppId = jdbcTemplate.queryForInt(ClApprovalQueryUtil.INSERT_CL_APPROVE, "1", dtlbean.getYear());
				}

				if (is_save == false) {
					///// this is checked if header already exists//////
					///// initializing as true////
					is_save = true;
					for (Entry<String, Double> entry : insTmp.entrySet()) {
						for (Map<String, Object> row3 : vslAmtList) {
							if (row3.get("vesselname") != null && row3.get("vesselname").toString().equals(entry.getKey())
									&& entry.getValue() > Double.parseDouble(row3.get("tobepaid").toString())) {
								is_save = false;
								break;
							}
						}
					}

					if (is_save == true) {
						for (ClApprovalDtl lohApprovalDtl : listbean) {
							if (lohApprovalDtl.isSelect()) {
								if (lohApprovalDtl.getLohDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null) {
									////// checking count////
									int count = jdbcTemplate.queryForObject(ClApprovalQueryUtil.CHECK_CL_COUNT,
											new Object[] { lohAppId, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getAmount(), lohApprovalDtl.getVesselName() }, Integer.class);
									if (count > 0) {
										/////// breaking the loop if any of the
										/////// detail is already available in
										/////// system/////
										is_save = false;
										break;
									}
								}
							}
						}
					}
				}

				if (is_save) {
					value = jdbcTemplate.queryForInt(ClApprovalQueryUtil.INSERT_CL_APPROVE_DTL, lohAppId, InsType, dtlbean.getClDate(), dtlbean.getInvoiceNo(), dtlbean.getPamount(),
							dtlbean.getVesselName(), dtlbean.getYear(), dtlbean.getRemarks(), null, dtlbean.getQuarter(), dtlbean.getInstalment());
					System.out.println("INSERT_CL_APPROVE_DTL");

					if (value != 0) {
						alrtMsg = listbean.size() + " Rows uploaded successfully!";
					} else {
						alrtMsg = "File Upload Failed!";
					}
				}

			}
		}catch(Exception e){
			e.printStackTrace();
			alrtMsg = "File Upload Failed!";
		}
		return alrtMsg;
	}

	
	@Override
	public ClApprovalResultBean editClDetailList(ClApproval lohApproval) {
		ClApprovalResultBean resultBean = new ClApprovalResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Integer lohAppId = null;

				for (ClApprovalDtl lohApprovalDtl : lohApproval.getClDetailList()) {
							if(lohApprovalDtl.getClDate() != null || lohApprovalDtl.getInvoiceNo() != null || lohApprovalDtl.getAmount() != null){
								jdbcTemplate.update(ClApprovalQueryUtil.UPDATE_CL_APPROVE_DTL, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getClDate(),
										lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(),lohApprovalDtl.getVesselName(),lohApproval.getYear(), lohApprovalDtl.getRemarks(), lohApproval.getPeriod(), lohApprovalDtl.getClApprovalDtlId());
								System.out.println("UPDATE_Cl_APPROVE_DTL");
						}
				}
			

			resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	@Transactional
	public ClApprovalResultBean approveClDetailList(ClApprovalResultBean resultBean) {
		try{
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		SimpleDateFormat sm = new SimpleDateFormat("dd/MM/yyyy");
		String strDate = sm.format(new Date());
		
		for (ClApprovalDtl lohApprovalDtl : resultBean.getClDetailList()) {
			String agentAcctCode = "";
			String location = objPurchaseInvoiceDAO.getLocationForCompany(userDetails.getCompanyCode());
			System.out.println(String.valueOf(Calendar.getInstance().get(Calendar.YEAR)));
			// String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate,
			// location);
			// String sInvoice =objPurchaseInvoiceDAO.getInvoiceNo(strDate,
			// location);
			// String sRefNo =objPurchaseInvoiceDAO.getRefernceNo("C0001",
			// sInvoice);
			Double getTotalPremium = jdbcTemplate.queryForObject(ClApprovalQueryUtil.get_total_premium, new Object[] { lohApprovalDtl.getYear(), lohApprovalDtl.getVesselName() },
					Double.class);
			Double getTotalCNPremium = jdbcTemplate.queryForObject(ClApprovalQueryUtil.get_credit_total_premium,
					new Object[] { lohApprovalDtl.getYear(), lohApprovalDtl.getVesselName() }, Double.class);
			Double getTotalPremiumwithCN = jdbcTemplate.queryForObject(ClApprovalQueryUtil.get_to_be_paid_amount,
					new Object[] { lohApprovalDtl.getYear(), lohApprovalDtl.getVesselName(), lohApprovalDtl.getYear(), lohApprovalDtl.getVesselName() }, Double.class);

			if (lohApprovalDtl.getQuarter().equalsIgnoreCase("Credit Note")) {
				if (lohApprovalDtl.getAmount() > getTotalCNPremium) {
					resultBean.setSuccess(false);
					resultBean.setMessage("Amount exceeding total CN pending premium amount!");
					break;
				} else {

					String sLocnName = "";
					String creditNoteNo = "";

					List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.sGetLocationWithInvoiceNo,
							new Object[] { userDetails.getCompanyCode() });
					for (Map row : locnNameRows) {
						sLocnName = (String) row.get("LOCATION");
					}
					creditNoteNo = generateCreditNoteDraftNumber_Direct(sLocnName, lohApprovalDtl.getClDate());
					
					int iTempUD = jdbcTemplate.update(ClApprovalQueryUtil.UPDATE_CL_APPROVE_STATUS, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getClDate(),
							lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(), userDetails.getUserId(), lohApprovalDtl.getVesselName(), creditNoteNo,
							lohApprovalDtl.getRemarks(), lohApprovalDtl.getClApprovalDtlId());

					if (iTempUD > 0) {

						String vendorAcctCode = jdbcTemplate.queryForObject(ClApprovalQueryUtil.GET_vendor_acct_code, new Object[] { lohApprovalDtl.getVesselName(), lohApprovalDtl.getYear() }, String.class);
						
						String creditNoteDate = lohApprovalDtl.getClDate();
						String acctHeadCode = vendorAcctCode;
						String invoiceNo = lohApprovalDtl.getInvoiceNo();
						String invoiceDt = lohApprovalDtl.getClDate();
						String currencyCode = "USD";
						double exchangeRate = 1;
						String narration = lohApprovalDtl.getRemarks();
						String voyage = "";
						String creditNoteRefNo = "";
						String mainAcctCode = "20050028";
						String mainSubGroupCode = "2005";
						System.out.println(creditNoteNo);

						String sRefNo = getRefernceNo(userDetails.getCompanyCode(), creditNoteNo);
						int iCNHdr = jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteData_Draft,
								new Object[] { creditNoteNo, creditNoteDate, acctHeadCode, currencyCode, exchangeRate, invoiceNo, narration, userDetails.getCompanyCode(), userId, "N", voyage,
										lohApprovalDtl.getAmount(), lohApprovalDtl.getAmount(), mainAcctCode, mainSubGroupCode, creditNoteRefNo,
										sRefNo });

						if (iCNHdr > 0) {
							// UserLog userLog =
							// userlogDao.userLogForInsert(objCreditNoteBean,
							// creditNoteNo, userDetails.getUserId());
							// auditLogDao.auditLogForInsert(objCreditNoteBean,
							// userLog, null);
							// savecreditHeaderProcedureCall(objCreditNoteBean,
							// "save");

							jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetail_DraftData,
									new Object[] { creditNoteNo, mainAcctCode, "USD",
											1, lohApprovalDtl.getAmount(), "System Generated Credit Note against CL Insurance - " + narration,
											lohApprovalDtl.getAmount(), 1, mainSubGroupCode,
											acctHeadCode, userId, "",
											"", "", "",
											"", "", userDetails.getCompanyCode(),
											"", "", "",
											"", "", voyage,
											lohApprovalDtl.getVesselName(), "", userDetails.getCompanyCode(),
											sRefNo });
						}
						lohApprovalDtl.setPurchaseInvNO(creditNoteNo);
						System.out.println(creditNoteNo);

						sendApprovalMail(lohApprovalDtl);
						resultBean.setSuccess(true);
					}
				}
			} else {
				if (lohApprovalDtl.getAmount() > getTotalPremium) {
					resultBean.setSuccess(false);
					resultBean.setMessage("Amount exceeding total pending premium amount!");
					break;
				} else {
					String sInvoice = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_INSURANCE, String.class);
					lohApprovalDtl.setPurchaseInvNO(sInvoice);
					String sRefNo = objPurchaseInvoiceDAO.getRefernceNo(userDetails.getCompanyCode(), sInvoice);

					int iTempUD = jdbcTemplate.update(ClApprovalQueryUtil.UPDATE_CL_APPROVE_STATUS, lohApprovalDtl.getInsuranceTypeId(), lohApprovalDtl.getClDate(),
							lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getAmount(), userDetails.getUserId(), lohApprovalDtl.getVesselName(), sInvoice,
							lohApprovalDtl.getRemarks(), lohApprovalDtl.getClApprovalDtlId());
					if (iTempUD > 0) {
						int iTemp = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_HDR_draft,
								new Object[] { sInvoice, agentAcctCode, "", lohApprovalDtl.getClDate(), "USD", 1, userId, lohApprovalDtl.getInvoiceNo(), lohApprovalDtl.getClDate(),
										lohApprovalDtl.getAmount(), lohApprovalDtl.getAmount(), userDetails.getCompanyCode(), lohApprovalDtl.getVesselName() + " - CL invoices",
										AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo, "D" });

						int iTemp2 = jdbcTemplate.update(HMApprovalQueryUtil.sAddPurchaseInvoice_DTL_draft,
								new Object[] { sInvoice, AccountsConstants.TRADE_CREDITORS_AH, lohApprovalDtl.getVesselName() + " - CL invoices", "USD", 1,
										lohApprovalDtl.getAmount(), lohApprovalDtl.getAmount(), AccountsConstants.TRADE_CREDITORS_SG, 1, agentAcctCode, userDetails.getUserId(),
										sRefNo });
					}
					lohApprovalDtl.setPurchaseInvNO(sInvoice);

					System.out.println(sInvoice);

					sendApprovalMail(lohApprovalDtl);
					resultBean.setSuccess(true);
				}
			}
		}
	} catch (Exception e) {
		//LOGGER.error("Error in ", e);
		e.printStackTrace();
		resultBean.setMessage("Error while approving CL invoice");
	}
		return resultBean;
	}

	public String generateCreditNoteDraftNumber_Direct(String sLocnName , String recDate ) throws ParseException {

		String creditNoteNoValue = "";
		String sCNYear = "", sCNLocn = "",sCNStartingNo="";
		try {
			//String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sLocnName = sLocnName.substring(0, 2);
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(recDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
		     String sCurrentYear = receiptDateyear.substring(2);
			if (!sLocnName.equalsIgnoreCase("DU")) {
			//	sCurrentYear = sCurrentYear.substring(2);
				//sCNYear = "PCN" + sLocnName + sCurrentYear + "%";
				//sCNLocn = "PCN" + sLocnName + sCurrentYear;
				
				sCNYear = "DPCN" + sCurrentYear + "%";
				sCNLocn =  "DPCN";
				sCNStartingNo= "DPCN" + sCurrentYear+"00001";
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DRAFT,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			} else {
				//sCurrentYear = sCurrentYear.substring(2);
				sCNYear = "DPCN" + sCurrentYear + "%";
				sCNLocn = "DPCN";
				sCNStartingNo="DPCN" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(PurchaseCreditNoteQueryUtil.AUTO_GEN_FOR_PG_CREDITNOTE_NO_DRAFT_DUBAI,
						new Object[] { sCNStartingNo, sCNLocn, sCNYear });
				for (Map row : rows) {
					creditNoteNoValue = (String) row.get("PUR_CREDITNOTE_NO");
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate Credit Note Number", e);
		}
		return creditNoteNoValue;
	}
	
	public String getRefernceNo(String sCompanyCode, String sInvoiceNo) {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = sInvoiceNo;
		}

		return refno;
	}
	public boolean savePurchaseCreditNoteDetailDraft(PurchaseCreditNoteBean objCreditNoteBean, String creditNoteNo, JdbcTemplate jdbcTemplate, String currencyCode,
			double exchangeRate) {

		int iCounter = 0;
		String acctHead = "";
		int siNo=1;
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			List<PuchaseCreditNoteDetailBean> crTableData = objCreditNoteBean.getCredittables();
			
			String refNo = jdbcTemplate.queryForObject(PurchaseCreditNoteQueryUtil.getRefNo,new Object[] { creditNoteNo }, String.class);
			
			try {
				
				for (PuchaseCreditNoteDetailBean objCreditNoteDetailBean : crTableData) {
					
					jdbcTemplate.update(PurchaseCreditNoteQueryUtil.saveCreditNoteDetail_DraftData,
							new Object[] { creditNoteNo, objCreditNoteDetailBean.getCrdtlAccountHead(), objCreditNoteDetailBean.getCurrency(),
									objCreditNoteDetailBean.getExchangeRate(), objCreditNoteDetailBean.getTcAmount(), objCreditNoteDetailBean.getNarration(),
									objCreditNoteDetailBean.getBcAmount(), objCreditNoteDetailBean.getSlNo(), objCreditNoteDetailBean.getCrdtlAccountHead().substring(0, 4),
									objCreditNoteDetailBean.getSubAcctCode(), objCreditNoteDetailBean.getEmployeeCode(), objCreditNoteDetailBean.getPortCode(),
									objCreditNoteDetailBean.getAgentCode(), objCreditNoteDetailBean.getCountryCode(), objCreditNoteDetailBean.getCustomerCode(),
									objCreditNoteDetailBean.getSupplierCode(), objCreditNoteDetailBean.getDesignationCode(), objCreditNoteDetailBean.getCompanyCode(),
									objCreditNoteDetailBean.getCostCenter(), objCreditNoteDetailBean.getQuantityGO(), objCreditNoteDetailBean.getQuantityFO(),
									objCreditNoteDetailBean.getPortSequence(), objCreditNoteDetailBean.getDepartmentCode(), objCreditNoteDetailBean.getVoyageCode(),
									objCreditNoteDetailBean.getVesselCode(), objCreditNoteDetailBean.getSectorCode(), objCreditNoteDetailBean.getCompany_id_dtl(),
									refNo });

//					UserLog userLog = userlogDao.userLogForInsert(objCreditNoteDetailBean, creditNoteNo, userDetails.getUserId());
//					auditLogDao.auditLogForInsert(objCreditNoteDetailBean, userLog, null);

				}
					
			} catch (DuplicateKeyException de) {
				isSuccess = false;
			}

		} catch ( Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	

	public static String returnEmptyForNull(String s1) {
		if (s1 == null || s1.equalsIgnoreCase("null")) {
			return "";
		} else {
			return s1;
		}
	}
	
	
	@Override
	public ClApprovalDtl sendMail(ClApprovalDtl lohApprovalDtl) {
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ClApprovalDtl objLohApprovalDtl =new ClApprovalDtl();
		try {
			 
			
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			email.setFromEmailAddress(fromEmailId);
			System.out.println("fromEmailId :" + fromEmailId);
			
			String toMailIds = "appsupport@marsaocean.com";
 			String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setToEmailAddress(toMailAddress);
			
			String toCCMailIds = "appsupport@marsaocean.com";
			String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
			 email.setCcEmailAddress(ccEmailAddress);

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("<div>Dear " + " All " + ",</div>Good day<br><br>");

			sb.append("<div style=\"width:100%\">" + CommonUtil.returnEmptyForNull(lohApprovalDtl.getVesselName())  +" - "+"CL Insurance"
					 + "</b> </div><br>");

			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#9b0b0b;color: #fff;font-size: 12px;\">" + "<tr>"

			+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Invoice No</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Due Date</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Quarter</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">instalment</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Supp inv no</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			System.out.println(lohApprovalDtl.getVesselName() + " "+lohApprovalDtl.getClDate()+ " "+lohApprovalDtl.getQuarter()+ " "+lohApprovalDtl.getAmount()+ " "+lohApprovalDtl.getInstalment()+ " "+lohApprovalDtl.getInvoiceNo()+ " "+"CL Insurance");
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + lohApprovalDtl.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(lohApprovalDtl.getPurchaseInvNO()) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getClDate()	+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getQuarter() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getAmount()  + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getInstalment() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getInvoiceNo()   + "</td>";

			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;
			sb.append(trTag);

			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");

			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
					+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "<br>F: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "<br>Email: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");

			email.setBodyHtml(sb.toString());
			email.setSubject(CommonUtil.returnEmptyForNull(lohApprovalDtl.getVesselName()) + " - "+ "CL Insurance" + " - "+lohApprovalDtl.getQuarter());

			try {
				MailUtility.sendMail(email, path);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			objLohApprovalDtl.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objLohApprovalDtl;
	}
	
	public ClApprovalDtl sendApprovalMail(ClApprovalDtl lohApprovalDtl) {
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ClApprovalDtl objLohApprovalDtl =new ClApprovalDtl();
		try {
			 
			
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			email.setFromEmailAddress(fromEmailId);
			System.out.println("fromEmailId :" + fromEmailId);
			
			String toMailIds = "appsupport@marsaocean.com";
			String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setToEmailAddress(toMailAddress);
			
			String toCCMailIds = "appsupport@marsaocean.com,support@paragondynamics.in";
			String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
			 email.setCcEmailAddress(ccEmailAddress);

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("<div>Dear " + " All " + ",</div>Good day<br><br>");

			sb.append("<div style=\"width:100%\">" + CommonUtil.returnEmptyForNull(lohApprovalDtl.getVesselName())  +" - "+"CL Insurance"
					 + "</b> </div><br>");
			
			sb.append(
					"<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
							+ "<tr><td align='center' ><FONT face=Verdana size=2 color='#00879e'><b>"
							+ "THE FOLLOWING INSURANCE WAS APPROVED</b></FONT></td></tr></TABLE><br> ");

			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#9b0b0b;color: #fff;font-size: 12px;\">" + "<tr>"

			+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Invoice No</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Due Date</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Type</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">instalment</th>"
					+ "<th style=\"padding: 10px; background-color: #9b0b0b;\">Supp inv no</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";
			System.out.println(lohApprovalDtl.getVesselName() + " "+lohApprovalDtl.getClDate()+ " "+lohApprovalDtl.getQuarter()+ " "+lohApprovalDtl.getAmount()+ " "+lohApprovalDtl.getInstalment()+ " "+lohApprovalDtl.getInvoiceNo()+ " "+"CL Insurance");
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + lohApprovalDtl.getVesselName() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(lohApprovalDtl.getPurchaseInvNO()) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getClDate()	+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getQuarter() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getAmount()  + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getInstalment() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + lohApprovalDtl.getInvoiceNo()   + "</td>";

			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;
			sb.append(trTag);

			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");

			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
					+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "<br>F: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "<br>Email: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");

			email.setBodyHtml(sb.toString());
			email.setSubject("VESSEL - " + CommonUtil.returnEmptyForNull(lohApprovalDtl.getVesselName()) + " - "+ "CL INSURANCE" + " - "+lohApprovalDtl.getQuarter() + " APPROVED");

			try {
				MailUtility.sendMail(email, path);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			objLohApprovalDtl.setSuccess(true);
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return objLohApprovalDtl;
	}
	
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}
	

	@Override
	public Integer getVesselCount(String vesselNamed) {

		String check="";
		Integer count = 0;
		
		try{
			
			check = jdbcTemplate.queryForObject(ClApprovalQueryUtil.GET_VESSEL_COUNT, new Object[] {vesselNamed}, String.class);
			count = Integer.parseInt(check);
			
		}catch (Exception e){
			
			e.printStackTrace();
		}
		
		return count;
	}
	
	
	@Override
	public Integer getInsuranceCount(String vesselNamed,String year) {

		String check="";
		Integer count = 0;
		
		try{
			
			List<Map<String,Object>> getRow = jdbcTemplate.queryForList(" select to_char(hm.from_date,'DD/MM/YYYY') as fdate,to_char(hm.to_Date,'DD/MM/YYYY') as tdate, total_premium::text as hmamt, insurance_type_id::text as instypeid,hm.insurance_master_id::text as insurance_master_id,hm.broker_code::text HmIVBroker,hm.club_code as clubCode  FROM INSURANCE_TYPE_CL hm join insurance_master im on im.insurance_master_id=hm.insurance_master_id join vessel_master v  on v.vessel_code=im.vessel_code    WHERE im.for_year = ? and upper(v.vessel_name) = upper( ? )", new Object[] { year,vesselNamed});
			
			if(getRow.size() > 0){
				
				count = getRow.size();
			}
		}catch (Exception e){
			
			e.printStackTrace();
		}
		
		return count;
	}

	@Override
	public	CommonUtilityResultBean getCLVessel(){
		CommonUtilityResultBean rsbean = new CommonUtilityResultBean();
		try{
			rsbean.setCommonUtilityBean(  jdbcTemplate.query(ClApprovalQueryUtil.GET_CL_VESSEL_LIST  , new BeanPropertyRowMapper<>(CommonUtilityBean.class),new Object[]{}) );
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsbean;
	}


	@Override
	public boolean deleteStmt(String clApprovalDtlId) {
		boolean isDelete = false;
		try{
			int val = jdbcTemplate.update(ClApprovalQueryUtil.deleteCL, clApprovalDtlId);
			if( val==1){
				isDelete = true;
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return isDelete;
	}
	
}
