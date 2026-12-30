package com.feedertech.finance.transaction.presentation;

import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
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
public class ChqPresentationDAOImpl implements ChqPresentationDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ChqPresentationDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<ChqPresentationBean> getPresentationHdrList(int limit, int offset, String formCode, String userId) {

		List<ChqPresentationBean> lJVAHdrList = new ArrayList<>();
		try {
			System.out.println(formCode);
			jdbcTemplate = new JdbcTemplate(dataSource);

			lJVAHdrList = jdbcTemplate.query(ChqPresentationQueryUtil.GET_PRESNTATION_HDR_LIST, new Object[] { formCode, userId }, new BeanPropertyRowMapper<>(
					ChqPresentationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Swap Accounting List", e);
		}
		return lJVAHdrList;
	}

	@Override
	public ChqPresentationResultBean savePresentation(ChqPresentationBean chqPresentationBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ChqPresentationResultBean objChqPresentationBean = new ChqPresentationResultBean();
		boolean success = false;
		try {
			String userId = userDetails.getUserId(), prCode = generatePresentationCode();
			String chqDate = null;
			String ChqRcvdDate= null;
			if (chqPresentationBean.getChqDate() == "") {

				 chqDate = null;

			} else {
				 chqDate = chqPresentationBean.getChqDate();

			}

			if (chqPresentationBean.getChqRcvdDate() == "") {

				 ChqRcvdDate= null;

			} else {
				ChqRcvdDate=chqPresentationBean.getChqRcvdDate();

			}

			jdbcTemplate = new JdbcTemplate(dataSource);
			int saved = jdbcTemplate.update(
					ChqPresentationQueryUtil.SAVE_PRESENTATION,
					new Object[] { prCode, chqPresentationBean.getCustomerCode(), chqPresentationBean.getChqNo(), chqDate,
							chqPresentationBean.getChqAmnt(), "YES", userId, chqPresentationBean.getCompanyCode(), chqPresentationBean.getPresentDate(),
							chqPresentationBean.getDrwnBank(), chqPresentationBean.getDepositBank(), ChqRcvdDate,chqPresentationBean.getExgrate() });

			if (saved > 0) {
				success = true;
				UserLog userLog = userlogDao.userLogForInsert(chqPresentationBean, prCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(chqPresentationBean, userLog, null);
			}
			
			objChqPresentationBean.setsReceiptCode(prCode);
			objChqPresentationBean.setSuccess(success);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Presentation", e);
		}
		return objChqPresentationBean;
	}

	private String generatePresentationCode() {
		// TODO Auto-generated method stub
		String prCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			String startingNo = "PR" + sYear.substring(2);
			String sLike = "PR" + sYear.substring(2) + "%";

			prCode = jdbcTemplate.queryForObject(ChqPresentationQueryUtil.PRESENTATION_CODE, new Object[] { startingNo, startingNo, sLike }, String.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in prCode Generation", e);
		}
		return prCode;
	}

	@Override
	public List<ChqPresentationBean> getRealisationList(int limit, int offset) {

		List<ChqPresentationBean> lJVAHdrList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			lJVAHdrList = jdbcTemplate.query(ChqPresentationQueryUtil.GET_REALISATION_HDR_LIST, new BeanPropertyRowMapper<>(ChqPresentationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Realisation List", e);
		}
		return lJVAHdrList;
	}

	@Override
	public List<ChqPresentationBean> getPresentationList() {

		List<ChqPresentationBean> lPresentationList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			lPresentationList = jdbcTemplate.query(ChqPresentationQueryUtil.PRESENTATION_COMBO, new BeanPropertyRowMapper<>(ChqPresentationBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in PresentationList LIST", e);
		}
		return lPresentationList;

	}

	@Override
	public boolean saveRealisation(ChqPresentationBean chqPresentationBean) {
		boolean success = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId(), prCode = generatePresentationCode();

			jdbcTemplate = new JdbcTemplate(dataSource);
			int saved = jdbcTemplate.update(ChqPresentationQueryUtil.SAVE_REALISATION, new Object[] { chqPresentationBean.getStatus(), chqPresentationBean.getRealisedDate(),
					userId, chqPresentationBean.getPrCode() });

			if (saved > 0)
				success = true;
			UserLog userLog = userlogDao.userLogForInsert(chqPresentationBean, prCode, userDetails.getUserId());
			auditLogDao.auditLogForInsert(chqPresentationBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Presentation", e);
		}
		return success;
	}

	@Override
	public ChqPresentationBean getCreditNoteForEdit(String prCode) {
		ChqPresentationBean bean = new ChqPresentationBean();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(ChqPresentationQueryUtil.GET_PRESENTATION_EDIT, new Object[] { prCode }, new BeanPropertyRowMapper<>(ChqPresentationBean.class));
			bean.setComapnyList(getCompanyList());
			bean.setCustomerList(getCustomerList());
			bean.setFiles(fetchFileName(prCode));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Debit Note Records!", e);
		}

		return bean;
	}
	
	
	private List<QuotationFileBean> fetchFileName(String invoiceno) {
		List<QuotationFileBean> quotCharges = new ArrayList<>();
	 
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+invoiceno;
			  File folder = new File(filepath);
			  if(folder.listFiles()!=null){ 
			  for (File fileEntry : folder.listFiles()) {
			        if (fileEntry.isDirectory()) {
			           
			        } else {
			        	QuotationFileBean bean=new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
                        //bean.setFilepath(filepath);
						bean.setFilepath("/MARSALINER/"+filepath);

						bean.setInvoice(invoiceno);;
						quotCharges.add(bean);
			           
			        }
			    }
		}
			 
			
 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	public List<ChqPresentationBean> getCompanyList() {
		List<ChqPresentationBean> companyList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			companyList = jdbcTemplate.query(ChqPresentationQueryUtil.sCompanyDropDown, new BeanPropertyRowMapper<>(ChqPresentationBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return companyList;

	}

	public List<ChqPresentationBean> getCustomerList() {
		List<ChqPresentationBean> lCustomerList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lCustomerList = jdbcTemplate.query(ChqPresentationQueryUtil.GETCUSTOMERLIST, new BeanPropertyRowMapper<>(ChqPresentationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lCustomerList;
	}

	@Override
	public boolean updatePresentationOld(ChqPresentationBean chqPresentationBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean success = false;
		try {
			String userId = userDetails.getUserId();
			ChqPresentationBean oldChqPresentationBean = getCreditNoteForEdit(chqPresentationBean.getPrCode());
			jdbcTemplate = new JdbcTemplate(dataSource);
			int saved = jdbcTemplate.update(ChqPresentationQueryUtil.UPDATE_PRESENTATION, new Object[] { chqPresentationBean.getCustomerCode(), chqPresentationBean.getChqNo(),
					chqPresentationBean.getChqDate(), chqPresentationBean.getChqAmnt(), null, userId, chqPresentationBean.getPresentDate(), chqPresentationBean.getCompanyCode(),
					chqPresentationBean.getDrwnBank(), chqPresentationBean.getDepositBank(), chqPresentationBean.getChqRcvdDate(), chqPresentationBean.getExgrate(),chqPresentationBean.getPrCode() });

			if (saved > 0) {
				success = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldChqPresentationBean, chqPresentationBean, chqPresentationBean.getPrCode(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldChqPresentationBean, chqPresentationBean, userLog, null);
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Presentation", e);
		}
		return success;
	}
	
	@Override
	public ChqPresentationResultBean updatePresentation(ChqPresentationBean chqPresentationBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean success = false;
		ChqPresentationResultBean objChqPresentationBean = new ChqPresentationResultBean();
		try {
			String userId = userDetails.getUserId();
			ChqPresentationBean oldChqPresentationBean = getCreditNoteForEdit(chqPresentationBean.getPrCode());
			jdbcTemplate = new JdbcTemplate(dataSource);
			int saved = jdbcTemplate.update(ChqPresentationQueryUtil.UPDATE_PRESENTATION, new Object[] { chqPresentationBean.getCustomerCode(), chqPresentationBean.getChqNo(),
					chqPresentationBean.getChqDate(), chqPresentationBean.getChqAmnt(), null, userId, chqPresentationBean.getPresentDate(), chqPresentationBean.getCompanyCode(),
					chqPresentationBean.getDrwnBank(), chqPresentationBean.getDepositBank(), chqPresentationBean.getChqRcvdDate(),chqPresentationBean.getExgrate(), chqPresentationBean.getPrCode() });

			if (saved > 0) {
				success = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldChqPresentationBean, chqPresentationBean, chqPresentationBean.getPrCode(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldChqPresentationBean, chqPresentationBean, userLog, null);
			}
			
			objChqPresentationBean.setsReceiptCode(chqPresentationBean.getPrCode());
			
			objChqPresentationBean.setSuccess(success);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Save Presentation", e);
		}
		return objChqPresentationBean;
	}

	@Override
	public boolean deletePresentation(String prCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0, valueDtl = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ChqPresentationBean oldChqPresentationBean = getCreditNoteForEdit(prCode);
			value = jdbcTemplate.update(ChqPresentationQueryUtil.sDeletePresentation, prCode);

			if (value > 0) {
				issucces = true;
				UserLog userLog = userlogDao.userLogForDelete(oldChqPresentationBean, prCode, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldChqPresentationBean, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			try {
				throw new CustomException(CodeStandardMsgUtil.ERROR_DELETE);
			} catch (CustomException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		return issucces;

	}

	@Override
	public List<ChqPresentationBean> getPresentationListEdit() {

		List<ChqPresentationBean> lPresentationList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			lPresentationList = jdbcTemplate.query(ChqPresentationQueryUtil.PRESENTATION_COMBO_EDIT, new BeanPropertyRowMapper<>(ChqPresentationBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in PresentationList LIST", e);
		}
		return lPresentationList;

	}

	@Override
	public List<ChqPresentationBean> getPresentationHdrListEx(String userId) {

		List<ChqPresentationBean> listex = new ArrayList<>();
		try {

			jdbcTemplate = new JdbcTemplate(dataSource);

			listex = jdbcTemplate.query(ChqPresentationQueryUtil.GET_PRESNTATION_HDR_LIST, new Object[] { "F0252",userId }, new BeanPropertyRowMapper<>(ChqPresentationBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in JV Swap Accounting List", e);
		}
		return listex;
	}
}
