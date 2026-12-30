package com.feedertech.commercial.DataBank;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;
@Repository
public class DataBankDAOImpl implements DataBankDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TenderCalendarDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public List<DataBankBean> getTenderList() throws CustomException {
		List<DataBankBean> tenderCalendarList = new ArrayList<>();
		try {
			tenderCalendarList = jdbcTemplate.query(DataBankQueryUtil.GET_TENDER_LIST, new BeanPropertyRowMapper<>(DataBankBean.class));

			try {
				auditLogDao.auditLogForInsertList("", "F3599", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return tenderCalendarList;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);

		}
	}

	@Override
	public DataBankBean addTender(DataBankBean DataBankBean, String userId) throws CustomException {
		boolean isAdded = false;
		//DataBankBean bean = new DataBankBean();
//		int row1 = 1;
		
	//	String tenderContract = DataBankBean.getTenderContract();

		String customer = DataBankBean.getCustomer();

		String startDate = DataBankBean.getSector();
		String endDate = DataBankBean.getValidFrom();
		String revalidDate = DataBankBean.getValidTo();
		
		String contactPerson = DataBankBean.getRemarks();
		String company=DataBankBean.getCompanyCode();
		
		DataBankBean bean = new DataBankBean();	
		

		try {
			String DBcode="";
			
			
			DBcode = jdbcTemplate.queryForObject(DataBankQueryUtil.GENERATE_CODE,
					String.class);
			//DBcode = "DB" + DBcode;
			Object[] params = new Object[] {DBcode,customer, startDate, endDate, revalidDate, contactPerson,company,userId };
			int row = jdbcTemplate.update(DataBankQueryUtil.ADD_TENDER_CALENDAR, params);
			
	/*		int tenderContractId = jdbcTemplate.queryForObject(DataBankQueryUtil.select_previous_id, Integer.class);
			String tenderId = Integer.toString(tenderContractId);*/
			isAdded = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(DataBankBean, DBcode, userDetails.getUserId());
		//	auditLogDao.auditLogForInsert(DataBankBean, userLog, null);
			bean.setDbCode(DBcode);
			bean.setSuccess(true);

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			
		}

		return bean;

	}

	@Override
	public DataBankResultBean getTenderCalendar(String tenderCalendarId) {
		Integer value = null;
		DataBankResultBean DataBankResultBean = new DataBankResultBean();
		try {
			DataBankBean bean = new DataBankBean();
			bean=jdbcTemplate.queryForObject(DataBankQueryUtil.EDIT, new Object[] { tenderCalendarId },
					new BeanPropertyRowMapper<>(DataBankBean.class));
			//String fileNames=jdbcTemplate.queryForObject(DataBankQueryUtil.Editfilename,new Object[]{tenderCalendarId},String.class);
			//bean.setFileNames(fileNames);
			DataBankResultBean.setFiles(fetchFileName(tenderCalendarId));
			DataBankResultBean.setDataBankBean(bean);
			

			DataBankResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Exchange Rate List", e);
		}
		return DataBankResultBean;
	}

	
	public static List<DataBankBean> fetchFileName(String id) {

		List<DataBankBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.exportFilesPath + "/" + id;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						DataBankBean bean = new DataBankBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(ConfigurationProps.exportFilesPath + "/" + id);
						bean.setDbCode(id);
						quotCharges.add(bean);

					}
				}
			}

			/*
			 * List<Map<String, Object>> rows =
			 * jdbcTemplate.queryForList(QuotationQueryUtil.GET_Files, new
			 * Object[] { quotationNo }); for (Map row : rows) {
			 * QuotationFileBean bean=new QuotationFileBean();
			 * bean.setFilename(String.valueOf(row.get("file_name")).trim());
			 * bean.setQuotation(quotationNo); quotCharges.add(bean); }
			 */

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	@Override
	public DataBankBean updateTenderCalendar(DataBankBean DataBankBean, String userId) throws CustomException {
		
		boolean isAdded = false;
		//int tendercalendarid = 0;

		String DbCode = DataBankBean.getDbCode();

		String customer = DataBankBean.getCustomer();

		String startDate = DataBankBean.getSector();
		String endDate = DataBankBean.getValidFrom();
		String revalidDate = DataBankBean.getValidTo();
		String contactPerson = DataBankBean.getRemarks();
		String company = DataBankBean.getCompanyCode();
		DataBankBean bean =new  DataBankBean();
		try {
		//	tendercalendarid = DataBankBean.getTenderCalendarId();
			//DataBankResultBean tenderCalendarOld = getD(tendercalendarid);
			Object[] params = new Object[] {DbCode,  customer, startDate, endDate, revalidDate, contactPerson,userId, company,DbCode };
			int row = jdbcTemplate.update(DataBankQueryUtil.UPDATE_TENDER_CALENDAR, params);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		UserLog userLog = userlogDao.userLogForUpdate(bean, DataBankBean, DbCode, userDetails.getUserId());
		bean.setDbCode(DbCode);
		bean.setSuccess(true);
		//	auditLogDao.auditLogForUpdate(tenderCalendarOld, DataBankBean, userLog, null);*/

		} catch (DataAccessException e) {
			bean.setSuccess(false);
			//LOGGER.error("Error in Update PortMaster", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			
		}

		return bean;

	}

	@Override
	public boolean deleteTenderCalendar(String tenderCalendarId) {
		boolean isDeleted = false;
	//	DataBankResultBean tenderCalendar = getTenderCalendar(tenderCalendarId);
		int value = 0;
		DataBankBean bean =new  DataBankBean();
		try {
			//String tenderId = Integer.toString(tenderCalendarId);

			int row = jdbcTemplate.update(DataBankQueryUtil.delete, tenderCalendarId);
			int row1 = jdbcTemplate.update(DataBankQueryUtil.deletedatabankfile, tenderCalendarId);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(bean, tenderCalendarId, userDetails.getUserId());
			//auditLogDao.auditLogForDelete(tenderCalendar, userLog, null);*/
			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);

		}

		return isDeleted;
	}

	@Override
	public void insertFiles(String dbCode,String filename, String path) {
	
			try {
//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				//jdbcTemplate.update(CashBankPaymentQueryUtil.deleteuploadfiles, new Object[] { journal_no });

				jdbcTemplate.update(DataBankQueryUtil.INSERT_FILES, new Object[] {  dbCode,filename, path });

			} catch (Exception se) {
				se.printStackTrace();
				throw se;
			}

		}
	}


