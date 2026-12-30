package com.feedertech.commercial.bunkerRateSurvayor.surveyorInvoice;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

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
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDetailBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class SurveyorInvoiceDAOImpl implements SurveyorInvoiceDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SurveyorInvoiceDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Override
	public List<SelectivityBean> getArrangedBunkerConfirmList() {
		List<SelectivityBean> lList = new ArrayList<SelectivityBean>();
		try {
			lList = jdbcTemplate.query(SurveyorInvoiceQueryUtil.GET_ARRANGED_BUNKER_CONF_LIST, new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in GetlAttributeList", e);
		}
		return lList;
	}

	@Override
	public List<SurveyorInvoiceBean> saveSurInvoiceData(SurveyorInvoiceBean objSurveyorInvoiceBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<SurveyorInvoiceBean> alList = new ArrayList<SurveyorInvoiceBean>();
		boolean isSuccess = false;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			String sSurveyorInvNo = generateSurveyorInvoiceNumber();
			String status = "Pending";
			objSurveyorInvoiceBean.setSurveyorInvoiceNo(sSurveyorInvNo);
			objSurveyorInvoiceBean.setStatus(status);
			int iSaveHdr = jdbcTemplate
					.update(SurveyorInvoiceQueryUtil.SAVE_SI_ENTRY_HDR,
							new Object[] { objSurveyorInvoiceBean.getSurveyorInvoiceNo(), objSurveyorInvoiceBean.getSurveyorInvoiceDate(),
									objSurveyorInvoiceBean.getPurchaseOrderNo(), objSurveyorInvoiceBean.getSupplierCode(),
									objSurveyorInvoiceBean.getDueDate(), objSurveyorInvoiceBean.getCurrency(),
									objSurveyorInvoiceBean.getExchangeRate(), objSurveyorInvoiceBean.getBunkerConfNo(),
									objSurveyorInvoiceBean.getPartyInvoiceNo(), objSurveyorInvoiceBean.getPartyInvoiceDate(),
									objSurveyorInvoiceBean.getBcAmount(), objSurveyorInvoiceBean.getTcAmount(), objSurveyorInvoiceBean.getStatus(),
									objSurveyorInvoiceBean.getCompany(), objSurveyorInvoiceBean.getDescription(), userId });

			UserLog userLog = userlogDao.userLogForInsert(objSurveyorInvoiceBean, sSurveyorInvNo, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objSurveyorInvoiceBean, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Surveyor Report Entry Records!", e);
		}

		alList.add(objSurveyorInvoiceBean);

		return alList;
	}

	private String generateSurveyorInvoiceNumber() {

		String surInvNo = "", sSURINYearLike = "", sSURINYear = "", sDefaultSurNo = "";
		int length = 0;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);

			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);
			sSURINYearLike = "SURIN" + sCurrentYear + "%";
			sSURINYear = "SURIN" + sCurrentYear;
			sDefaultSurNo = "SURIN" + sCurrentYear + "00001";
			length = sSURINYear.length();
			System.out.println("length:::::::::::::" + length);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SurveyorInvoiceQueryUtil.AUTO_GEN_SUR_INV_NO, new Object[] { sDefaultSurNo,
					sSURINYear, sSURINYearLike });
			for (Map row : rows) {
				surInvNo = (String) row.get("SURVEYOR_INVOICE_NO");
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Generate SURVEYOR_INVOICE_NO", e);
		}
		return surInvNo;
	}

	@Override
	public List<SurveyorInvoiceBean> getSurveyorInvoiceHdrList(int limit, int offset) {
		List<SurveyorInvoiceBean> lList = new ArrayList<SurveyorInvoiceBean>();
		try {
			lList = jdbcTemplate.query(SurveyorInvoiceQueryUtil.GET_SURVEYINVOICE_HDR_LIST, new BeanPropertyRowMapper<SurveyorInvoiceBean>(
					SurveyorInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Surveyor Invoice List", e);
		}
		try {
			SurveyorInvoiceBean beanLog = new SurveyorInvoiceBean();
			auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lList;
	}

	@Override
	public SurveyorInvoiceBean getSurveyInvoiceDetailforEdit(String surveyorInvoiceNo) {
		SurveyorInvoiceBean objBean = new SurveyorInvoiceBean();
		try {
			objBean = jdbcTemplate.queryForObject(SurveyorInvoiceQueryUtil.GET_SURVEYOR_INVOICE_DETAILS_FOR_EDIT, new Object[] { surveyorInvoiceNo },
					new BeanPropertyRowMapper<SurveyorInvoiceBean>(SurveyorInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Survey Report Entry Detail for Edit List", e);
		}

		return objBean;
	}

	@Override
	public boolean updateSurInvoiceData(SurveyorInvoiceBean objSurveyorInvoiceBean, String userId) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<SurveyorInvoiceBean> alList = new ArrayList<SurveyorInvoiceBean>();
		boolean isSuccess = false;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			String status = "Pending";
			SurveyorInvoiceBean oldSurveyorInvoiceBean = getSurveyInvoiceDetailforEdit(objSurveyorInvoiceBean.getSurveyorInvoiceNo());
			objSurveyorInvoiceBean.setStatus(status);
			System.out.println("objSurveyorInvoiceBean.getSupplierCode():::::" + objSurveyorInvoiceBean.getSupplierCode());
			int iUpdateHdr = jdbcTemplate.update(
					SurveyorInvoiceQueryUtil.UPDATE_SI_ENTRY_HDR,
					new Object[] { objSurveyorInvoiceBean.getSurveyorInvoiceDate(), objSurveyorInvoiceBean.getPurchaseOrderNo(),
							objSurveyorInvoiceBean.getSupplierCode(), objSurveyorInvoiceBean.getDueDate(), objSurveyorInvoiceBean.getCurrency(),
							objSurveyorInvoiceBean.getExchangeRate(), objSurveyorInvoiceBean.getBunkerConfNo(),
							objSurveyorInvoiceBean.getPartyInvoiceNo(), objSurveyorInvoiceBean.getPartyInvoiceDate(),
							objSurveyorInvoiceBean.getBcAmount(), objSurveyorInvoiceBean.getTcAmount(), objSurveyorInvoiceBean.getStatus().trim(),
							objSurveyorInvoiceBean.getCompany(), objSurveyorInvoiceBean.getDescription(), userId,
							objSurveyorInvoiceBean.getSurveyorInvoiceNo() });
			if (iUpdateHdr > 0){
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForUpdate(oldSurveyorInvoiceBean, objSurveyorInvoiceBean, objSurveyorInvoiceBean.getSurveyorInvoiceNo(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldSurveyorInvoiceBean, objSurveyorInvoiceBean, userLog, null);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Surveyor Report Entry Records!", e);
		}

		alList.add(objSurveyorInvoiceBean);

		return isSuccess;
	}

	@Override
	public PurchaseInvoiceResultBean approveSurInvoiceData(SurveyorInvoiceBean objSurveyorInvoiceBean, String userId) throws CustomException, ParseException {
		List<SurveyorInvoiceBean> alList = new ArrayList<SurveyorInvoiceBean>();
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		boolean isSuccess = false;
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			String status = "Approved";
			objSurveyorInvoiceBean.setStatus(status);

			int iUpdateStatus = jdbcTemplate.update(SurveyorInvoiceQueryUtil.UPDATE_SI_ENTRY_STATUS,
					new Object[] { objSurveyorInvoiceBean.getStatus(), userId, objSurveyorInvoiceBean.getSurveyorInvoiceNo() });

			// create Purchase Invoice for Surveyor Invoice
			if (iUpdateStatus > 0) {

				PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();

				objPurchaseInvoiceListBean.setPuchaseInvoiceDate(objSurveyorInvoiceBean.getSurveyorInvoiceDate());
				objPurchaseInvoiceListBean.setPurchaseOrderNo(objSurveyorInvoiceBean.getPurchaseOrderNo());
				objPurchaseInvoiceListBean.setSupplier(objSurveyorInvoiceBean.getSupplierCode());
				objPurchaseInvoiceListBean.setDueDate(objSurveyorInvoiceBean.getDueDate());
				objPurchaseInvoiceListBean.setCurrency(objSurveyorInvoiceBean.getCurrency());
				objPurchaseInvoiceListBean.setExchangeRate(objSurveyorInvoiceBean.getExchangeRate());
				objPurchaseInvoiceListBean.setPartyInvoiceNo(objSurveyorInvoiceBean.getPartyInvoiceNo());
				objPurchaseInvoiceListBean.setPartyInvoiceDate(objSurveyorInvoiceBean.getPartyInvoiceDate());
				objPurchaseInvoiceListBean.setBcAmount(objSurveyorInvoiceBean.getBcAmount());
				objPurchaseInvoiceListBean.setTcAmount(objSurveyorInvoiceBean.getTcAmount());
				objPurchaseInvoiceListBean.setCompany(objSurveyorInvoiceBean.getCompany());
				objPurchaseInvoiceListBean.setDescription(objSurveyorInvoiceBean.getDescription());

				List<PurchaseInvoiceDetailBean> lDetail = new ArrayList<PurchaseInvoiceDetailBean>();
				PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean = new PurchaseInvoiceDetailBean();
				objPurchaseInvoiceDetailBean.setAccountHeadCode(AccountsConstants.SURVEYOR_FEES); // 50110001
				objPurchaseInvoiceDetailBean.setShortDetail(objSurveyorInvoiceBean.getBunkerConfNo());
				objPurchaseInvoiceDetailBean.setCurrency(objSurveyorInvoiceBean.getCurrency());
				objPurchaseInvoiceDetailBean.setExchangeRate(objSurveyorInvoiceBean.getExchangeRate());
				objPurchaseInvoiceDetailBean.setBcAmount(objSurveyorInvoiceBean.getBcAmount());
				objPurchaseInvoiceDetailBean.setTcAmount(objSurveyorInvoiceBean.getTcAmount());
				objPurchaseInvoiceDetailBean.setCompanyCode(objSurveyorInvoiceBean.getCompany());

				objPurchaseInvoiceDetailBean.setSiNo(1);

				lDetail.add(objPurchaseInvoiceDetailBean);
				objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(lDetail);
				objResultBean = objPurchaseInvoiceDAO.addPurchaseInvoice(objPurchaseInvoiceListBean);
				objResultBean.setSuccess(true);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Surveyor Report Entry Records!", e);
		}

		alList.add(objSurveyorInvoiceBean);

		return objResultBean;
	}

	@Override
	public boolean deleteSurInvDatas(String surveyorInvoiceNo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = true;
		try {
			SurveyorInvoiceBean oldSurveyorInvoiceBean = getSurveyInvoiceDetailforEdit(surveyorInvoiceNo);
			int iDelHdr = jdbcTemplate.update(SurveyorInvoiceQueryUtil.DELETE_SUR_INVOICES, new Object[] { surveyorInvoiceNo });

			if (iDelHdr > 0){
				isSuccess = true;
				UserLog userLog = userlogDao.userLogForDelete(oldSurveyorInvoiceBean, surveyorInvoiceNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldSurveyorInvoiceBean, userLog, null);
			}

		} catch (Exception e) {
			isSuccess = false;
			e.printStackTrace();
		}

		return isSuccess;
	}
}
