package com.feedertech.salesmktg.stackcost;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Repository
public class StackCostDAOImpl implements StackCostDAO {

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(StackCostDAOImpl.class);

	@Override
	public List<StackCostBean> viewData(int limit, int offset) throws Exception {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<StackCostBean> lStackCostBean = jdbcTemplate.query(StackCostQueryUtil.VIEW_DATA, new BeanPropertyRowMapper<>(
					StackCostBean.class));
			try {
				auditLogDao.auditLogForInsertList("","F0375","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return lStackCostBean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				StackCostBean beanLog = new StackCostBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	@Override
	public StackCostResultBean addStackCost(StackCostBean listbean, String userId) throws Exception {
		boolean isSuccess = false;
		StackCostResultBean ObjBean = new StackCostResultBean();
		String stackCostId="";
		try {
			listbean.setStackCostId(listbean.getStackCostId());
			String stackUsageId = jdbcTemplate.queryForObject(StackCostQueryUtil.getBillIdAutoIncrement, new Object[] {}, String.class);

			jdbcTemplate.update(
					StackCostQueryUtil.sAddStackCost,
					new Object[] { stackUsageId, listbean.getMlo(), listbean.getValidfrom(), listbean.getValidto(), listbean.getD20(),
							listbean.getD40(), listbean.getD45(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getR20(),
							listbean.getR40(), listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(), userId,
							listbean.getImco5120(), listbean.getImco5140(), listbean.getPayer(),listbean.getImco20(), listbean.getImco40(),listbean.getActivitytype() });

			isSuccess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(listbean, stackUsageId, userDetails.getUserId());
			auditLogDao.auditLogForInsert(listbean, userLog, null);
			ObjBean.setSuccess(isSuccess);
			ObjBean.setCode(stackUsageId);
		} catch (Exception ex) {

			ex.printStackTrace();
		}
		return ObjBean;
	}

	public double checkDoubleData(String value) {
		double v = 0;
		try {
			v = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 : Double.parseDouble(value);
		} catch (Exception e) {

			return 0;
		}

		return v;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public StackCostBean editStackCost(String stackCostId) {
		StackCostBean objStackCostBean = new StackCostBean();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> row = jdbcTemplate.queryForList(StackCostQueryUtil.EDIT_DATA, new Object[] { stackCostId });
			for (Map<String, Object> rows : row) {

				objStackCostBean = new StackCostBean();
				objStackCostBean.setStackCostId(checkData(String.valueOf(rows.get("stackCostId"))));
				objStackCostBean.setMlo(checkData(String.valueOf(rows.get("mlo"))));
				objStackCostBean.setValidfrom(checkData(String.valueOf(rows.get("fromDate"))));
				objStackCostBean.setValidto(checkData(String.valueOf(rows.get("toDate"))));
				objStackCostBean.setPayer(checkData(String.valueOf(rows.get("payer"))));
				objStackCostBean.setD20(checkDoubleData(String.valueOf(String.valueOf(rows.get("D20")))));
				objStackCostBean.setD40(checkDoubleData(String.valueOf(String.valueOf(rows.get("D40")))));

				objStackCostBean.setD45(checkDoubleData(String.valueOf(String.valueOf(rows.get("D45")))));
				objStackCostBean.setM20(checkDoubleData(String.valueOf(String.valueOf(rows.get("M20")))));

				objStackCostBean.setM40(checkDoubleData(String.valueOf(String.valueOf(rows.get("M40")))));
				objStackCostBean.setM45(checkDoubleData(String.valueOf(String.valueOf(rows.get("M45")))));

				objStackCostBean.setR20(checkDoubleData(String.valueOf(String.valueOf(rows.get("R20")))));
				objStackCostBean.setR40(checkDoubleData(String.valueOf(String.valueOf(rows.get("R40")))));

				objStackCostBean.setOog20(checkDoubleData(String.valueOf(String.valueOf(rows.get("OOG20")))));
				objStackCostBean.setOog40(checkDoubleData(String.valueOf(String.valueOf(rows.get("OOG40")))));

				objStackCostBean.setRi20(checkDoubleData(String.valueOf(String.valueOf(rows.get("RI20")))));
				objStackCostBean.setRi40(checkDoubleData(String.valueOf(String.valueOf(rows.get("RI40")))));

				objStackCostBean.setImco5120(checkDoubleData(String.valueOf(String.valueOf(rows.get("IMCO5120")))));
				objStackCostBean.setImco5140(checkDoubleData(String.valueOf(String.valueOf(rows.get("IMCO5140")))));
				objStackCostBean.setImco20(checkDoubleData(String.valueOf(String.valueOf(rows.get("IMCO20")))));
				objStackCostBean.setImco40(checkDoubleData(String.valueOf(String.valueOf(rows.get("IMCO40")))));
				objStackCostBean.setActivitytype(checkData(String.valueOf(String.valueOf(rows.get("activitytype")))));
		
			}
			objStackCostBean.setFiles(fetchFileName(stackCostId));
			getInvoiceDt(objStackCostBean) ;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselSectorList", e);
		}
		return objStackCostBean;
	}
	private List<QuotationFileBean> fetchFileName(String quotationNo) {

		List<QuotationFileBean> quotCharges = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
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
	 
	public void getInvoiceDt(StackCostBean objStackCostBean) {
	 

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> row = jdbcTemplate.queryForList(StackCostQueryUtil.GET_MAX_INVOICEDT,new Object[]{objStackCostBean.getStackCostId()});
			for (Map<String, Object> rows : row) {
				objStackCostBean.setInvoiceDt(checkData(String.valueOf(rows.get("created_dt"))));
			}

		} catch (DataAccessException e) {

		}
	 
	}

	
	@Override
	public List<StackCostBean> getCustomerList() {
		StackCostResultBean objStackCostResultBean = null;
		List alresult = new ArrayList();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> row = jdbcTemplate.queryForList(StackCostQueryUtil.getCustomerList);
			for (Map<String, Object> rows : row) {
				objStackCostResultBean = new StackCostResultBean();
				objStackCostResultBean.setId(rows.get("id").toString());
				objStackCostResultBean.setText(rows.get("text").toString());
				alresult.add(objStackCostResultBean);
			}

		} catch (DataAccessException e) {

		}
		return alresult;
	}

	@Override
	public boolean updateStackCost(StackCostBean listbean, String userId) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		StackCostResultBean ObjBean = new StackCostResultBean();
		try {
			StackCostBean oldBean =editStackCost(listbean.getStackCostId());
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(
					StackCostQueryUtil.sUpdateStackCost,
					new Object[] { listbean.getMlo(), listbean.getValidfrom(), listbean.getValidto(), listbean.getD20(), listbean.getD40(),
							listbean.getD45(), listbean.getM20(), listbean.getM40(), listbean.getM45(), listbean.getR20(), listbean.getR40(),
							listbean.getOog20(), listbean.getOog40(), listbean.getRi20(), listbean.getRi40(), userId, listbean.getImco5120(),
							listbean.getImco5140(), listbean.getPayer(), listbean.getImco20(),listbean.getImco40(),listbean.getActivitytype(),listbean.getStackCostId() });

			isSuccess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, listbean, listbean.getStackCostId(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, listbean, userLog, null);
		} catch (Exception ex) {

			ex.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public StackCostResultBean delete(String stackCostId) {
		StackCostResultBean bean = new StackCostResultBean();

		try {
		
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int id = jdbcTemplate.queryForObject(StackCostQueryUtil.GET_STACK_COUNT,new Object[]{stackCostId}, Integer.class);
			if(id==0){
			StackCostBean stackCostBean = editStackCost(stackCostId);
			int row = jdbcTemplate.update(StackCostQueryUtil.DELPORT, stackCostId);
			bean.setSuccess(true);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(stackCostBean, stackCostId, userDetails.getUserId());
			auditLogDao.auditLogForDelete(stackCostBean, userLog, null);
			}else{
				bean.setSuccess(false);
				bean.setMessage("Invoice generated using stack cost");
			}
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setMessage("Error in Delete Stack cost");	

		}
		return bean;
	}
	
	
	@Override
	public List<Map<String, Object>> generateExcelExport() {
		List<Map<String, Object>> rows = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		rows = jdbcTemplate.queryForList(StackCostQueryUtil.VIEW_DATA, new Object[] { });
		return rows;
	}

	@Override
	public boolean deactivate(StackCostBean bean, String userId) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		try {
		
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(StackCostQueryUtil.updateActivate,new Object[] {bean.getDeactive(),bean.getStackCostId() });

			isSuccess = true;
			
		} catch (Exception ex) {

			ex.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public List<StackCostBean> getMailId(String userId) {
		// TODO Auto-generated method stub
		List<StackCostBean> MailId = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			MailId = jdbcTemplate.query(StackCostQueryUtil.getMailId,new Object[] {userId},new BeanPropertyRowMapper<>(
					StackCostBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return MailId;
	}

	@Override
	public String getText(String MloorPayer) {
		// TODO Auto-generated method stub
		String name = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if(MloorPayer.startsWith("C")) {
			name = jdbcTemplate.queryForObject(StackCostQueryUtil.getMlo,new Object[] {MloorPayer},String.class);
			} else if(MloorPayer.startsWith("P")) {
				name = jdbcTemplate.queryForObject(StackCostQueryUtil.getPayer,new Object[] {MloorPayer},String.class);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return name;
	}
	
	
}
