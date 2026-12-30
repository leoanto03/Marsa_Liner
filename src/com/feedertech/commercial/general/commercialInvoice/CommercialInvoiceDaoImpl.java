package com.feedertech.commercial.general.commercialInvoice;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class CommercialInvoiceDaoImpl implements CommercialInvoiceDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CommercialInvoiceDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<CommercialInvoiceBean> getList(String finYear) {
		List<CommercialInvoiceBean> lInsClaimBean = new ArrayList<CommercialInvoiceBean>();
		try {
			lInsClaimBean = jdbcTemplate.query(CommercialInvoiceQueryUtil.GET_LIST, new Object[] { finYear }, new BeanPropertyRowMapper<CommercialInvoiceBean>(CommercialInvoiceBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F0358","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lInsClaimBean;
	}

	
	
	@Override
	public boolean updateCommercialInvData(CommercialInvoiceBean commercialInvoiceBean) {
		boolean isupdate = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.update(
					CommercialInvoiceQueryUtil.UPDATE_COMMERCIAL_INV,
					new Object[] { commercialInvoiceBean.getFinYear(), commercialInvoiceBean.getInvoiceNo(),
							CommonUtil.stringToSqlDate(commercialInvoiceBean.getDateReceived(), CommonUtil.DISPLAY_DATE_FORMAT1),
							commercialInvoiceBean.getCompany(), commercialInvoiceBean.getVessel(), commercialInvoiceBean.getSection(),
							Double.parseDouble(commercialInvoiceBean.getAmount()), commercialInvoiceBean.getDetails(), commercialInvoiceBean.getRemarks(),
							userDetails.getUserId(),commercialInvoiceBean.getCiNo() });
			isupdate= count > 0 ? true : false;
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return isupdate;
	}

	@Override
	public boolean insertCommercialInvData(CommercialInvoiceBean commercialInvoiceBean) {
		boolean isSaved = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			String commercialInvNo=jdbcTemplate.queryForObject(CommercialInvoiceQueryUtil.GENERATE_AUTO_NUMBER,String.class);
			int rAffected = jdbcTemplate.update(
					CommercialInvoiceQueryUtil.ADD_COMMERCIAL_INV,
					new Object[] { commercialInvNo, commercialInvoiceBean.getFinYear(), commercialInvoiceBean.getInvoiceNo(),
							CommonUtil.stringToSqlDate(commercialInvoiceBean.getDateReceived(), CommonUtil.DISPLAY_DATE_FORMAT1),
							commercialInvoiceBean.getCompany(), commercialInvoiceBean.getVessel(), commercialInvoiceBean.getSection(),
							Double.parseDouble(commercialInvoiceBean.getAmount()), commercialInvoiceBean.getDetails(), commercialInvoiceBean.getRemarks(),userDetails.getUserId() });
			isSaved= rAffected > 0 ? true : false;
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();;
		}
		return isSaved;
	}

	
	@Override
	public boolean deleteCommercialInvData(String commercialNo) {
		boolean isDeleted = false;
		try {
			int rAffected = jdbcTemplate.update(CommercialInvoiceQueryUtil.DELETE_COMMERCIAL_INV, new Object[] { commercialNo });
			isDeleted= rAffected > 0 ? true : false;
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return isDeleted;
		
	}
}
