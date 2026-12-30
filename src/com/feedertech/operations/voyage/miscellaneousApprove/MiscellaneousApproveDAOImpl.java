package com.feedertech.operations.voyage.miscellaneousApprove;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;

@Repository
public class MiscellaneousApproveDAOImpl implements MiscellaneousApproveDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<MiscellaneousApproveBean> getMiscellaneousApproveList(int limit, int offset) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<MiscellaneousApproveBean> lMiscellaneousApproveBean = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lMiscellaneousApproveBean = jdbcTemplate.query(MiscellaneousApproveQueryUtil.GET_MISCELLANEOUS_APPROVE_LIST,
					new BeanPropertyRowMapper<>(MiscellaneousApproveBean.class));
			String maxMiscNo = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_MAX_MISC_NO, new Object[] {}, String.class);
			for (MiscellaneousApproveBean objMiscellaneousApproveBean : lMiscellaneousApproveBean) {
				if (objMiscellaneousApproveBean.getFilecount() >= 0) {
					List<MiscellaneousApproveBean> fileList = jdbcTemplate.query(MiscellaneousApproveQueryUtil.getFileListMiscellaneousApprove,
							new Object[] { objMiscellaneousApproveBean.getMiscNo() }, new BeanPropertyRowMapper<>(MiscellaneousApproveBean.class));
					objMiscellaneousApproveBean.setFileList(fileList);
				}
				if (objMiscellaneousApproveBean.getMiscNo().equals(maxMiscNo) && objMiscellaneousApproveBean.getCreatedBy().equalsIgnoreCase(userDetails.getUserId())) {
					objMiscellaneousApproveBean.setDelete(true);
				} else {
					objMiscellaneousApproveBean.setDelete(false);
				}
			}
			auditLogDao.auditLogForInsertList(new Object(), "F3786", "", "LIST");
		} catch (DataAccessException e) {
			
			e.printStackTrace();
		}
		return lMiscellaneousApproveBean;
	}

	@Override
	public MiscellaneousApproveResultBean getVesselList() {
		MiscellaneousApproveResultBean resultBean = new MiscellaneousApproveResultBean();
		List<MiscellaneousApproveBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(MiscellaneousApproveQueryUtil.GET_VESSEL_LIST, new BeanPropertyRowMapper<>(MiscellaneousApproveBean.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public List<MiscellaneousApproveBean> getVoyageList(String vessel) {
		List<MiscellaneousApproveBean> MiscellaneousApproveBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MiscellaneousApproveQueryUtil.GET_VOYAGE_LIST, new Object[] { vessel.trim() });
			for (Map row : rows) {
				MiscellaneousApproveBean bean = new MiscellaneousApproveBean();
				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));
				bean.setVoyageCode((String) row.get("voyage_id"));
				bean.setVesselCode(vessel);
				MiscellaneousApproveBean.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return MiscellaneousApproveBean;
	}

	@Override
	public List<MiscellaneousApproveBean> getPortList(String voyage) {
		List<MiscellaneousApproveBean> coastalCommissionBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MiscellaneousApproveQueryUtil.GET_PORT_LIST, new Object[] { voyage.trim() });
			for (Map row : rows) {
				MiscellaneousApproveBean bean = new MiscellaneousApproveBean();
				bean.setId(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setText(String.valueOf(row.get("portseq")) + "-" + (String) row.get("portCode"));
				bean.setPortCode((String) row.get("portCode"));
				bean.setPortSeq(String.valueOf(row.get("portseq")));
				coastalCommissionBean.add(bean);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return coastalCommissionBean;
	}

	@Override
	@Transactional
	public MiscellaneousApproveResultBean saveMiscApprove(MiscellaneousApproveBean objMiscellaneousApproveBean, HttpServletRequest request) {
		MiscellaneousApproveResultBean MiscellaneousApproveResultBean = new MiscellaneousApproveResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String miscNo = "";
		Integer approvedCount = 0;
		try {
			int firstLevelApprovedCount = 0, firstLevelNonApprovedCount = 0, secondLevelApprovedCount = 0, secondLevelRejectCount = 0, firstLevelRejectCount = 0;
			secondLevelApprovedCount = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_EXPENSE_SECOND_LEVEL_APPROVED_COUNT,
					new Object[] { objMiscellaneousApproveBean.getVesselCode(), objMiscellaneousApproveBean.getVoyageCode(),
							objMiscellaneousApproveBean.getPortCode().split("-")[1], objMiscellaneousApproveBean.getPortCode().split("-")[0],
							objMiscellaneousApproveBean.getExpenseCode() },
					Integer.class);
			firstLevelApprovedCount = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_EXPENSE_FIRST_LEVEL_APPROVED_COUNT,
					new Object[] { objMiscellaneousApproveBean.getVesselCode(), objMiscellaneousApproveBean.getVoyageCode(),
							objMiscellaneousApproveBean.getPortCode().split("-")[1], objMiscellaneousApproveBean.getPortCode().split("-")[0],
							objMiscellaneousApproveBean.getExpenseCode() },
					Integer.class);
			firstLevelNonApprovedCount = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_EXPENSE_FIRST_LEVEL_NON_APPROVED_COUNT,
					new Object[] { objMiscellaneousApproveBean.getVesselCode(), objMiscellaneousApproveBean.getVoyageCode(),
							objMiscellaneousApproveBean.getPortCode().split("-")[1], objMiscellaneousApproveBean.getPortCode().split("-")[0],
							objMiscellaneousApproveBean.getExpenseCode() },
					Integer.class);
			secondLevelRejectCount = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_SECOND_LEVEL_REJECTED_COUNT,
					new Object[] { objMiscellaneousApproveBean.getVoyageCode(), objMiscellaneousApproveBean.getPortCode().split("-")[1],
							objMiscellaneousApproveBean.getPortCode().split("-")[0], objMiscellaneousApproveBean.getExpenseCode() },
					Integer.class);
			firstLevelRejectCount = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_FIRST_LEVEL_REJECTED_COUNT,
					new Object[] { objMiscellaneousApproveBean.getVoyageCode(), objMiscellaneousApproveBean.getPortCode().split("-")[1],
							objMiscellaneousApproveBean.getPortCode().split("-")[0], objMiscellaneousApproveBean.getExpenseCode() },
					Integer.class);
			if (secondLevelApprovedCount > 0) {
				approvedCount = 1;
			} else if (firstLevelApprovedCount > 0 && secondLevelRejectCount == 0) {
				approvedCount = 1;
			} else if (firstLevelNonApprovedCount > 0 && firstLevelRejectCount == 0) {
				approvedCount = 1;
			}
			if (approvedCount == 0) {
				miscNo = generateMiscNumber();
				jdbcTemplate.update(MiscellaneousApproveQueryUtil.SAVE_MISC_APPROVE,
						new Object[] { miscNo, objMiscellaneousApproveBean.getVesselCode(), objMiscellaneousApproveBean.getVoyageCode(),
								objMiscellaneousApproveBean.getPortCode().split("-")[1], objMiscellaneousApproveBean.getPortCode().split("-")[0],
								objMiscellaneousApproveBean.getExpenseCode(), objMiscellaneousApproveBean.getCurrencyCode(), objMiscellaneousApproveBean.getExchangeRate(),
								objMiscellaneousApproveBean.getTcAmount(), objMiscellaneousApproveBean.getBcAmount(), userDetails.getUserId() });
				MiscellaneousApproveResultBean.setSuccess(true);
				MiscellaneousApproveResultBean.setMiscNo(miscNo);

				String url = "", approve = "Approve";
				Email email = new Email();
				String sFromAddress = userDetails.getEmail();
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = { "appsupport@marsaocean.com" };
				email.setToEmailAddress(toEmailIds);
				String[] ccMails = { "support@paragondynamics.in" };
				email.setCcEmailAddress(ccMails);
				email.setSubject("Misc Approve - Level 1 Approval - " + miscNo);
				StringBuffer sb1 = new StringBuffer();
				sb1.append("<html><body>");
				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/operations/voyage/miscellaneousapprove/view?miscNo=" + miscNo;
				Date date = new Date();
				sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
						+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Misc Approve Details</b></FONT></td></tr></TABLE><br> ");
				sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>" + "</TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Vessel</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMiscellaneousApproveBean.getVesselCode() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Voyage</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMiscellaneousApproveBean.getVoyageCode() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Port Code</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMiscellaneousApproveBean.getPortCode() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Expense Type</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMiscellaneousApproveBean.getExpenseCode() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Currency</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMiscellaneousApproveBean.getCurrencyCode() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>TC Amount</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMiscellaneousApproveBean.getTcAmount() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>BC Amount</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + objMiscellaneousApproveBean.getBcAmount() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Submitted By</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + userDetails.getUsername() + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Submitted Date & Time</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");
				sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>First Level Approve</font></TD>"
						+ "<TD align='center'  width='10%' height='22'> <a href=\"" + url
						+ "\" style=\"background-color: #4CAF50; border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\">"
						+ approve + "</a></TD></TR>");
				sb1.append("</table>");
				sb1.append("</body></html>");
				email.setBodyHtml(sb1.toString());
				try {
					MailUtility.sendMail(email, "");
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {
				MiscellaneousApproveResultBean.setMessage("The Same Expense Details Already Saved!!!");
				MiscellaneousApproveResultBean.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return MiscellaneousApproveResultBean;
	}

	@Override
	@Transactional
	public MiscellaneousApproveResultBean approveFirstLevel(MiscellaneousApproveBean bean, HttpServletRequest request) {
		MiscellaneousApproveResultBean resultBean = new MiscellaneousApproveResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			jdbcTemplate.update(MiscellaneousApproveQueryUtil.UPDATE_FIRST_LEVEL, bean.getReview(), bean.getCommand(), 'Y', userDetails.getUserId(), bean.getVoyageCode(),
					bean.getPortCode().split("-")[1], bean.getPortCode().split("-")[0], bean.getExpenseCode(), bean.getMiscNo());
			resultBean.setMessage("success");
			resultBean.setSuccess(true);

			String url = "", approve = "Approve";
			Email email = new Email();
			String sFromAddress = userDetails.getEmail();
			email.setFromEmailAddress(sFromAddress);
			String[] toEmailIds = { "appsupport@marsaocean.com",
					"appsupport@marsaocean.com" };
			email.setToEmailAddress(toEmailIds);
			String[] ccMails = { "support@paragondynamics.in" };
			email.setCcEmailAddress(ccMails);
			email.setSubject("Misc Approve - Level 2 Approval - " + bean.getMiscNo());
			StringBuffer sb1 = new StringBuffer();
			sb1.append("<html><body>");
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/#/operations/voyage/miscellaneousapprove/view?miscNo="
					+ bean.getMiscNo();
			Date date = new Date();
			sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Misc Approve Details (First Level)</b></FONT></td></tr></TABLE><br> ");
			sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>" + "</TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Vessel</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVesselCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Voyage</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoyageCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Port Code</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPortCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Expense Type</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getExpenseCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Currency</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCurrencyCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>TC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getTcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>BC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getBcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>First Level Approved By</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + userDetails.getUsername() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>First Level Approved Date & Time</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Second Level Approve</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <a href=\"" + url
					+ "\" style=\"background-color: #4CAF50; border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\">"
					+ approve + "</a></TD></TR>");
			sb1.append("</table>");
			sb1.append("</body></html>");
			email.setBodyHtml(sb1.toString());
			try {
				MailUtility.sendMail(email, "");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	@Override
	@Transactional
	public MiscellaneousApproveResultBean approveSecondLevel(MiscellaneousApproveBean bean) {
		MiscellaneousApproveResultBean resultBean = new MiscellaneousApproveResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			jdbcTemplate.update(MiscellaneousApproveQueryUtil.UPDATE_SECOND_LEVEL, bean.getReview(), bean.getCommand(), 'Y', userDetails.getUserId(), bean.getVoyageCode(),
					bean.getPortCode().split("-")[1], bean.getPortCode().split("-")[0], bean.getExpenseCode(), bean.getMiscNo());
			resultBean.setMessage("success");
			resultBean.setSuccess(true);
			String emp_id = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_MISC_CREATED_EMP_ID, new Object[] { bean.getMiscNo() }, String.class);
			Email email = new Email();
			String sFromAddress = userDetails.getEmail();
			email.setFromEmailAddress(sFromAddress);
			String[] toEmailIds = { "appsupport@marsaocean.com", emp_id };
			email.setToEmailAddress(toEmailIds);
			String[] ccMails = { "support@paragondynamics.in" };
			email.setCcEmailAddress(ccMails);
			email.setSubject("Misc Approve - Both Levels Approved - " + bean.getMiscNo());
			StringBuffer sb1 = new StringBuffer();
			sb1.append("<html><body>");
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date date = new Date();
			sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Misc Approve Details (Both Level)</b></FONT></td></tr></TABLE><br> ");
			sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SUBMITTED DETAILS</b></font></TD>" + "</TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Vessel</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVesselCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Voyage</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoyageCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Port Code</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPortCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Expense Type</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getExpenseCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Currency</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCurrencyCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>TC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getTcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>BC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getBcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Second & Final Level Approved By</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + userDetails.getUsername() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Second & Final Level Approved Date & Time</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");
			sb1.append("</table>");
			sb1.append("</body></html>");
			email.setBodyHtml(sb1.toString());
			try {
				MailUtility.sendMail(email, "");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	private String generateMiscNumber() {
		String miscNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		String sCurrentYear = "";
		try {
			String query1 = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_CURRENT_YEAR, new Object[] {}, String.class);
			sCurrentYear = query1.substring(2);
			sJVYearWithLike = "MISC" + sCurrentYear + "%";
			sJVYear = "MISC" + sCurrentYear;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(MiscellaneousApproveQueryUtil.AUTO_GEN_MISC_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
			for (Map row : rows) {
				miscNo = (String) row.get("MISC_NO");
				System.out.println("Misc Number:" + miscNo);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return miscNo;
	}

	@Override
	public void insertFiles(String quotationNumber, String filename, String path) {
		try {
			jdbcTemplate.update(MiscellaneousApproveQueryUtil.INSERT_FILES, new Object[] { quotationNumber, filename, path });
		} catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
	}

	@Override
	public MiscellaneousApproveBean getMiscView(String miscNo) {
		MiscellaneousApproveBean bean = new MiscellaneousApproveBean();
		List<MiscellaneousApproveBean> fileList = new ArrayList<>();
		try {
			jdbcTemplate = new JdbcTemplate(dataSource);
			bean = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_MISC_VIEW, new Object[] { miscNo }, new BeanPropertyRowMapper<>(MiscellaneousApproveBean.class));
			fileList = jdbcTemplate.query(MiscellaneousApproveQueryUtil.getFileListMiscellaneousApprove, new Object[] { miscNo },
					new BeanPropertyRowMapper<>(MiscellaneousApproveBean.class));
			bean.setFileList(fileList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@Override
	public MiscellaneousApproveBean deleteMiscEntry(String miscNo) throws CustomException {
		String maxMiscNo = "";
		MiscellaneousApproveBean newbean1 = new MiscellaneousApproveBean();
		try {
			maxMiscNo = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_MAX_MISC_NO, new Object[] {}, String.class);
			if (maxMiscNo.equalsIgnoreCase(miscNo)) {
				jdbcTemplate.update(MiscellaneousApproveQueryUtil.DELETE_MISC_ENTRY, new Object[] { miscNo.trim() });
				int filesCount = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_MISC_FILES_CNT, new Object[] { miscNo.trim() }, Integer.class);
				if (filesCount > 0) {
					jdbcTemplate.update(MiscellaneousApproveQueryUtil.DELETE_MISC_ATTACHMENT_FILES, new Object[] { miscNo.trim() });
					deleteSavedFile(miscNo.trim());
				}
			} else {
				newbean1.setMessage("Currently this is not the last Misc Entry. Hence not deleted.");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return newbean1;
	}

	public void deleteSavedFile(String miscNo) {
		try {
			String filepath = ConfigurationProps.miscApproveFilesPath + "/" + miscNo;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {
					} else {
						fileEntry.delete();
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	@Transactional
	public MiscellaneousApproveResultBean rejectFirstLevel(MiscellaneousApproveBean bean, HttpServletRequest request) {
		MiscellaneousApproveResultBean resultBean = new MiscellaneousApproveResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			jdbcTemplate.update(MiscellaneousApproveQueryUtil.REJECT_FIRST_LEVEL, bean.getReview(), bean.getCommand(), 'Y', userDetails.getUserId(), bean.getVoyageCode(),
					bean.getPortCode().split("-")[1], bean.getPortCode().split("-")[0], bean.getExpenseCode(), bean.getMiscNo());
			resultBean.setMessage("success");
			resultBean.setSuccess(true);
			String emp_id = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_MISC_CREATED_EMP_ID, new Object[] { bean.getMiscNo() }, String.class);
			Email email = new Email();
			String sFromAddress = userDetails.getEmail();
			email.setFromEmailAddress(sFromAddress);
			String[] toEmailIds = { emp_id };
			email.setToEmailAddress(toEmailIds);
			String[] ccMails = { "support@paragondynamics.in" };
			email.setCcEmailAddress(ccMails);
			email.setSubject("Misc Approve - Level 1 Rejection - " + bean.getMiscNo());
			StringBuffer sb1 = new StringBuffer();
			sb1.append("<html><body>");
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date date = new Date();
			sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Misc Rejected Details (First Level)</b></FONT></td></tr></TABLE><br> ");
			sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>FIRST LEVEL REJECTED DETAILS</b></font></TD>" + "</TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Vessel</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVesselCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Voyage</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoyageCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Port Code</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPortCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Expense Type</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getExpenseCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Currency</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCurrencyCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>TC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getTcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>BC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getBcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>First Level Rejected Review</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getReview() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>First Level Rejected Comment</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCommand() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>First Level Rejected By</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + userDetails.getUsername() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>First Level Rejected Date & Time</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");
			sb1.append("</table>");
			sb1.append("</body></html>");
			email.setBodyHtml(sb1.toString());
			try {
				MailUtility.sendMail(email, "");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	@Override
	@Transactional
	public MiscellaneousApproveResultBean rejectSecondLevel(MiscellaneousApproveBean bean, HttpServletRequest request) {
		MiscellaneousApproveResultBean resultBean = new MiscellaneousApproveResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			jdbcTemplate.update(MiscellaneousApproveQueryUtil.REJECT_SECOND_LEVEL, bean.getReview(), bean.getCommand(), 'Y', userDetails.getUserId(), bean.getVoyageCode(),
					bean.getPortCode().split("-")[1], bean.getPortCode().split("-")[0], bean.getExpenseCode(), bean.getMiscNo());
			resultBean.setMessage("success");
			resultBean.setSuccess(true);
			String emp_id = jdbcTemplate.queryForObject(MiscellaneousApproveQueryUtil.GET_MISC_CREATED_EMP_ID, new Object[] { bean.getMiscNo() }, String.class);
			Email email = new Email();
			String sFromAddress = userDetails.getEmail();
			email.setFromEmailAddress(sFromAddress);
			String[] toEmailIds = { "appsupport@marsaocean.com", emp_id };
			email.setToEmailAddress(toEmailIds);
			String[] ccMails = { "support@paragondynamics.in" };
			email.setCcEmailAddress(ccMails);
			email.setSubject("Misc Approve - Level 2 Rejection - " + bean.getMiscNo());
			StringBuffer sb1 = new StringBuffer();
			sb1.append("<html><body>");
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date date = new Date();
			sb1.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>" + "Misc Rejected Details (Second Level)</b></FONT></td></tr></TABLE><br> ");
			sb1.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: YELLOW;'>"
					+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b></b></font></TD>"
					+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>SECOND & FINAL LEVEL REJECTED DETAILS</b></font></TD>" + "</TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Vessel</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVesselCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Voyage</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getVoyageCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Port Code</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getPortCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Expense Type</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getExpenseCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Currency</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCurrencyCode() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>TC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getTcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>BC Amount</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getBcAmount() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Second Level Rejected Review</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getReview() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Second Level Rejected Comment</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + bean.getCommand() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Second Level Rejected By</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + userDetails.getUsername() + "</font></TD></TR>");
			sb1.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>Second Level Rejected Date & Time</font></TD>"
					+ "<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + formatter.format(date) + "</font></TD></TR>");
			sb1.append("</table>");
			sb1.append("</body></html>");
			email.setBodyHtml(sb1.toString());
			try {
				MailUtility.sendMail(email, "");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e1) {
			e1.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	@Override
	public List<MiscellaneousApproveBean> getAllocatedInfo(MiscellaneousApproveBean miscellaneousApproveBean) {
		List<MiscellaneousApproveBean> chargesList = new ArrayList<>();
		try {
			chargesList = jdbcTemplate.query(MiscellaneousApproveQueryUtil.GET_MISC_LIST, new BeanPropertyRowMapper<>(MiscellaneousApproveBean.class),
					miscellaneousApproveBean.getMiscNo().trim());
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return chargesList;
	}

}
