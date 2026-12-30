package com.feedertech.operations.dangerousGoods;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.service.ServiceMasterBean;
import com.feedertech.master.service.ServiceMasterQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageQueryUtil;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;

@Repository
public class DangerousGoodsDAOImpl implements DangerousGoodsDAO {
	// private final static Logger LOGGER =
	// LoggerFactory.getLogger(DangerousGoodsDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	
	
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public List<DangerousGoodsBean> getDangerousGoodsList() {
		List<DangerousGoodsBean> lBillOfLaddingBean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lBillOfLaddingBean = jdbcTemplate.query(DangerousGoodsQueryUtill.GetDangerousGoodsList,

					new BeanPropertyRowMapper<>(DangerousGoodsBean.class));
			;

		} catch (DataAccessException e) {
			// LOGGER.error("Error in edit of billof ladding", e);
		}
		return lBillOfLaddingBean;

	}

	@Override
	public List<DangerousGoodsFileUploadBean> getdetaillist(String voyage) {
		List<DangerousGoodsFileUploadBean> dangerousGoodsFileUploadBeanList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			dangerousGoodsFileUploadBeanList = jdbcTemplate.query(DangerousGoodsQueryUtill.Get_Dg_container_List,

					new BeanPropertyRowMapper<>(DangerousGoodsFileUploadBean.class), voyage, voyage);

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return dangerousGoodsFileUploadBeanList;

	}

	@Override
	public DangerousGoodsResultBean getAutoGenNo() {
		DangerousGoodsResultBean lBillOfLaddingBean = new DangerousGoodsResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String dgNo = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GetCount, (String.class));
			lBillOfLaddingBean.setDgNo(dgNo);

		} catch (DataAccessException e) {
			// LOGGER.error("Error in edit of billof ladding", e);
		}
		return lBillOfLaddingBean;

	}

	@Override
	public DangerousGoodsResultBean saveDG(DangerousGoodsBean dgBean, HttpServletRequest request) {
		DangerousGoodsResultBean dgResultBean = new DangerousGoodsResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 0;
		boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try {
				val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.SaveDG_REQ,
						new Object[] { dgBean.getDgReqNo(), dgBean.getVessel(), dgBean.getVoyage(), dgBean.getContainerType(), dgBean.getPol(), dgBean.getPod(),
								dgBean.getDestination(), dgBean.getBookingNo(), dgBean.getOuterPacking(), dgBean.getInnerPacking(), dgBean.getTestMarked(), dgBean.getUnNo(),
								dgBean.getShippingName(), dgBean.getDgClass(), dgBean.getPackingGroup(), dgBean.getFlashPoint(), dgBean.getSubsidaryLevel(), dgBean.getEmsMfagNo(),
								dgBean.getMarinePollutant(), dgBean.getSolidLiquid(), dgBean.getDrumCapacity(), dgBean.getEmergencyContact(), userDetails.getUserId(),
								dgBean.getStatus(), dgBean.getNetWeight(), dgBean.getGrossWeight(), dgBean.getRemarks(), dgBean.getLimitedQty(), dgBean.getExceptedQty(),
								dgBean.getContainerSeq(), dgBean.getTechnicalName(), userDetails.getUserId() },
						Integer.class);
				// UserDetail userDetails = (UserDetail)
				// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				// UserLog userLog = userlogDao.userLogForInsert(dgBean, val,
				// userDetails.getUserId());
				// auditLogDao.auditLogForInsert(objDistanceBean, userLog,
				// null);
				if (val > 0) {

					String date = "";

					String mailid = "appsupport@marsaocean.com";

					String[] to = { "dhamovijay11@gmail.com","sumanSundara8@gmail.com","sgopes@gmail.com" };

					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/dangerousGoods/approve?id=" + val;

					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/dangerousGoods/reject?id=" + val;
					System.out.println("url :" + url);
					System.out.println("url :" + url1);

					String path = "";
					Email email = new Email();
					email.setFromEmailAddress(mailid);
					email.setToEmailAddress(to);
					// email.setCcEmailAddress(toCCMailIds);
					// email.setBccEmailAddress(BCC);
					email.setSubject("DG Request");

					DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
					Date date1 = new Date();
					String currDate = dateFormat.format(date1);

					StringBuffer sb = new StringBuffer();
					String path1 = "";

					sb.append("<html><body>");
					sb.append("<div style=\"width:100%\">Here is an approval request for Dangerous Goods. Details as below, kindly take an action." + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Requested Date</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">POL</th>"
							+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POD</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Requested By</th>"
							+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Status</th>"
							+ "<th style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Action</th>" + "</thead>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + currDate + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + dgBean.getPol() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + dgBean.getPod() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + userDetails.getUserId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + "Requested" + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: white;\" href=\"";
					sTrHtml = sTrHtml.concat(url);
					sTrHtml += "\">" + "Approve"
							+ "</a></button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: white;\" href=\"";
					sTrHtml = sTrHtml.concat(url1);
					sTrHtml += "\">" + "Reject" + "</a></button></td>";
					sTrHtml += "</tr> ";
					trTag = trTag + sTrHtml;

					sb.append(trTag);
					sb.append("</tbody>");
					sb.append("</table>");

					sb.append("</body>");

					sb.append("</table></body></html>");

					email.setBodyHtml(sb.toString());
					try {
						MailUtility.sendMail(email, path);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				dgResultBean.setSuccess(true);
			} catch (DuplicateKeyException de) {
				de.printStackTrace();
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			// LOGGER.error("Error in addCostCentre", e);
			e.printStackTrace();

		}
		return dgResultBean;
	}

	@Override
	public String approve(String id) {
		Integer reject;
		String bool = "true";
		// UserDetail userDetails = (UserDetail)
		// SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			reject = jdbcTemplate.update(DangerousGoodsQueryUtill.Update_Request, new Object[] { "A", Integer.parseInt(id) });

		} catch (Exception e) {
			e.printStackTrace();
		}

		return bool;
	}

	@Override
	public String reject(String id) {
		Integer reject;
		String bool = "true";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			reject = jdbcTemplate.update(DangerousGoodsQueryUtill.Update_Request, new Object[] { "C", Integer.parseInt(id) });

		} catch (Exception e) {
			e.printStackTrace();
		}

		return bool;
	}

	@Override
	public DangerousGoodsBean getdgDetail(int parseInt) {
		DangerousGoodsBean lBillOfLaddingBean = new DangerousGoodsBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map row = jdbcTemplate.queryForMap(DangerousGoodsQueryUtill.GetDangerousGoodsList_Edit, new Object[] { parseInt });
			lBillOfLaddingBean.setStatus((String) row.get("status"));
			lBillOfLaddingBean.setReqDate((String) row.get("reqDate"));
			lBillOfLaddingBean.setPol((String) row.get("pol"));
			lBillOfLaddingBean.setPod(((String) row.get("pod")));
			lBillOfLaddingBean.setReqBy((String) row.get("reqBy"));

		} catch (DataAccessException e) {
			// LOGGER.error("Error in getting list", e);
		}
		return lBillOfLaddingBean;

	}

	@Override
	public DangerousGoodsBean edit(Integer dgId) {
		DangerousGoodsBean lBillOfLaddingBean = new DangerousGoodsBean();
		List<DangerousGoodsBean> listbean = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map row = jdbcTemplate.queryForMap(DangerousGoodsQueryUtill.Edit, new Object[] { dgId });
			lBillOfLaddingBean.setStatus((String) row.get("status"));
			lBillOfLaddingBean.setStatusView((String) row.get("statusView"));
			lBillOfLaddingBean.setRequestedBy((String) row.get("requestedBy"));
			lBillOfLaddingBean.setRequestedDt((String) row.get("requestedDt"));
			lBillOfLaddingBean.setRejectedBy((String) row.get("rejectedBy"));
			lBillOfLaddingBean.setRejectedDt((String) row.get("rejectedDt"));
			lBillOfLaddingBean.setReject_remarks((String) row.get("reject_remarks"));
			lBillOfLaddingBean.setApprovedBy((String) row.get("approvedBy"));
			lBillOfLaddingBean.setApprovedDt((String) row.get("approvedDt"));
			lBillOfLaddingBean.setPol((String) row.get("pol"));
			lBillOfLaddingBean.setPod(((String) row.get("pod")));
			lBillOfLaddingBean.setDgId((Integer) row.get("dgId"));
			lBillOfLaddingBean.setDgReqNo((String) row.get("dgReqNo"));
			lBillOfLaddingBean.setBookingNo((String) row.get("bookingNo"));
			lBillOfLaddingBean.setContainerType((String) row.get("containerType"));
			lBillOfLaddingBean.setDestination((String) row.get("destination"));
			lBillOfLaddingBean.setDgClass((String) row.get("dgClass"));
			lBillOfLaddingBean.setDrumCapacity((String) row.get("drumCapacity"));
			lBillOfLaddingBean.setEmergencyContact((String) row.get("emergencyContact"));
			lBillOfLaddingBean.setEmsMfagNo((String) row.get("emsMfagNo"));
			lBillOfLaddingBean.setFlashPoint((String) row.get("flashPoint"));
			lBillOfLaddingBean.setInnerPacking((String) row.get("innerPacking"));
			lBillOfLaddingBean.setMarinePollutant((String) row.get("marinePollutant"));
			lBillOfLaddingBean.setNetWeight((String) row.get("netWeight"));
			lBillOfLaddingBean.setOuterPacking((String) row.get("outerPacking"));
			lBillOfLaddingBean.setPackingGroup((String) row.get("packingGroup"));
			lBillOfLaddingBean.setShippingName((String) row.get("shippingName"));
			lBillOfLaddingBean.setSolidLiquid((String) row.get("solidLiquid"));
			lBillOfLaddingBean.setSubsidaryLevel((String) row.get("subsidaryLevel"));
			lBillOfLaddingBean.setTestMarked((String) row.get("testMarked"));
			lBillOfLaddingBean.setUnNo((String) row.get("unNo"));
			lBillOfLaddingBean.setVessel((String) row.get("vessel"));
			lBillOfLaddingBean.setVoyage((String) row.get("voyage"));
			lBillOfLaddingBean.setRemarks((String) row.get("remarks"));
			lBillOfLaddingBean.setLimitedQty((String) row.get("limitedQty"));
			lBillOfLaddingBean.setExceptedQty((String) row.get("exceptedQty"));
			lBillOfLaddingBean.setGrossWeight((String) row.get("grossWeight"));
			lBillOfLaddingBean.setContainerSeq((String) row.get("containerSeq"));
			lBillOfLaddingBean.setTechnicalName((String) row.get("technicalName"));
			listbean = jdbcTemplate.query(DangerousGoodsQueryUtill.GetDangerousGoodsfiles, new Object[] { lBillOfLaddingBean.getDgReqNo() },
					new BeanPropertyRowMapper<>(DangerousGoodsBean.class));
			lBillOfLaddingBean.setFiles(listbean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lBillOfLaddingBean;

	}

	@Override
	public DangerousGoodsResultBean edit(DangerousGoodsBean dgBean, HttpServletRequest request) {
		DangerousGoodsResultBean dgResultBean = new DangerousGoodsResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 0;
		boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try {
				val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UpdateDG,
						new Object[] { dgBean.getDgReqNo(), dgBean.getVessel(), dgBean.getVoyage(), dgBean.getContainerType(), dgBean.getPol(), dgBean.getPod(),
								dgBean.getDestination(), dgBean.getBookingNo(), dgBean.getOuterPacking(), dgBean.getInnerPacking(), dgBean.getTestMarked(), dgBean.getUnNo(),
								dgBean.getShippingName(), dgBean.getDgClass(), dgBean.getPackingGroup(), dgBean.getNetWeight(), dgBean.getFlashPoint(), dgBean.getSubsidaryLevel(),
								dgBean.getEmsMfagNo(), dgBean.getMarinePollutant(), dgBean.getSolidLiquid(), dgBean.getDrumCapacity(), dgBean.getEmergencyContact(),
								userDetails.getUserId(), dgBean.getStatus(), dgBean.getGrossWeight(), dgBean.getRemarks(), dgBean.getLimitedQty(), dgBean.getExceptedQty(),
								dgBean.getContainerSeq(), dgBean.getTechnicalName(), dgBean.getDgId() },
						Integer.class);
				// UserDetail userDetails = (UserDetail)
				// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				// UserLog userLog = userlogDao.userLogForInsert(dgBean, val,
				// userDetails.getUserId());
				// auditLogDao.auditLogForInsert(objDistanceBean, userLog,
				// null);
				dgResultBean.setSuccess(true);
			} catch (DuplicateKeyException de) {
				isSuccess = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dgResultBean;
	}

	@Override
	public DangerousGoodsResultBean saveasDraftDG(DangerousGoodsBean dgBean, HttpServletRequest request) {
		DangerousGoodsResultBean dgResultBean = new DangerousGoodsResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 0;
		boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try {
				val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.SaveDG,
						new Object[] { dgBean.getDgReqNo(), dgBean.getVessel(), dgBean.getVoyage(), dgBean.getContainerType(), dgBean.getPol(), dgBean.getPod(),
								dgBean.getDestination(), dgBean.getBookingNo(), dgBean.getOuterPacking(), dgBean.getInnerPacking(), dgBean.getTestMarked(), dgBean.getUnNo(),
								dgBean.getShippingName(), dgBean.getDgClass(), dgBean.getPackingGroup(), dgBean.getFlashPoint(), dgBean.getSubsidaryLevel(), dgBean.getEmsMfagNo(),
								dgBean.getMarinePollutant(), dgBean.getSolidLiquid(), dgBean.getDrumCapacity(), dgBean.getEmergencyContact(), userDetails.getUserId(),
								dgBean.getStatus(), dgBean.getNetWeight(), dgBean.getGrossWeight(), dgBean.getRemarks(), dgBean.getLimitedQty(), dgBean.getExceptedQty(),
								dgBean.getContainerSeq(), dgBean.getTechnicalName() },
						Integer.class);
				// UserDetail userDetails = (UserDetail)
				// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				// UserLog userLog = userlogDao.userLogForInsert(dgBean, val,
				// userDetails.getUserId());
				// auditLogDao.auditLogForInsert(objDistanceBean, userLog,
				// null);
				dgResultBean.setSuccess(true);
			} catch (DuplicateKeyException de) {
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return dgResultBean;
	}

	@Override
	public DangerousGoodsResultBean updateasreq(DangerousGoodsBean dgBean, HttpServletRequest request) {
		DangerousGoodsResultBean dgResultBean = new DangerousGoodsResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 0;
		boolean isSuccess = false;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try {

				if (dgBean.getStatus().equalsIgnoreCase("R")) {

					val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UpdateDG_R,
							new Object[] { dgBean.getDgReqNo(), dgBean.getVessel(), dgBean.getVoyage(), dgBean.getContainerType(), dgBean.getPol(), dgBean.getPod(),
									dgBean.getDestination(), dgBean.getBookingNo(), dgBean.getOuterPacking(), dgBean.getInnerPacking(), dgBean.getTestMarked(), dgBean.getUnNo(),
									dgBean.getShippingName(), dgBean.getDgClass(), dgBean.getPackingGroup(), dgBean.getNetWeight(), dgBean.getFlashPoint(),
									dgBean.getSubsidaryLevel(), dgBean.getEmsMfagNo(), dgBean.getMarinePollutant(), dgBean.getSolidLiquid(), dgBean.getDrumCapacity(),
									dgBean.getEmergencyContact(), userDetails.getUserId(), dgBean.getStatus(), dgBean.getGrossWeight(), dgBean.getRemarks(), dgBean.getLimitedQty(),
									dgBean.getExceptedQty(), dgBean.getContainerSeq(), dgBean.getTechnicalName(), userDetails.getUserId(), dgBean.getDgId() },
							Integer.class);

				} else {
					val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UpdateDG,
							new Object[] { dgBean.getDgReqNo(), dgBean.getVessel(), dgBean.getVoyage(), dgBean.getContainerType(), dgBean.getPol(), dgBean.getPod(),
									dgBean.getDestination(), dgBean.getBookingNo(), dgBean.getOuterPacking(), dgBean.getInnerPacking(), dgBean.getTestMarked(), dgBean.getUnNo(),
									dgBean.getShippingName(), dgBean.getDgClass(), dgBean.getPackingGroup(), dgBean.getNetWeight(), dgBean.getFlashPoint(),
									dgBean.getSubsidaryLevel(), dgBean.getEmsMfagNo(), dgBean.getMarinePollutant(), dgBean.getSolidLiquid(), dgBean.getDrumCapacity(),
									dgBean.getEmergencyContact(), userDetails.getUserId(), dgBean.getStatus(), dgBean.getGrossWeight(), dgBean.getRemarks(), dgBean.getLimitedQty(),
									dgBean.getExceptedQty(), dgBean.getContainerSeq(), dgBean.getTechnicalName(), dgBean.getDgId() },
							Integer.class);

				}

				// UserDetail userDetails = (UserDetail)
				// SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				// UserLog userLog = userlogDao.userLogForInsert(dgBean, val,
				// userDetails.getUserId());
				// auditLogDao.auditLogForInsert(objDistanceBean, userLog,
				// null);
				if (val > 0) {

					String date = "";

					String mailid = "appsupport@marsaocean.com";

					String[] to = { "dhamovijay11@gmail.com","sumanSundara8@gmail.com","sgopes@gmail.com" };

					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/dangerousGoods/approve?id=" + val;

					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/dangerousGoods/reject?id=" + val;
					System.out.println("url :" + url);
					System.out.println("url :" + url1);

					String path = "";
					Email email = new Email();
					email.setFromEmailAddress(mailid);
					email.setToEmailAddress(to);
					// email.setCcEmailAddress(toCCMailIds);
					// email.setBccEmailAddress(BCC);
					email.setSubject("DG Request");

					DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
					Date date1 = new Date();
					String currDate = dateFormat.format(date1);

					StringBuffer sb = new StringBuffer();
					String path1 = "";

					sb.append("<html><body>");
					sb.append("<div>Hi,</div><br><br>");
					sb.append("<div style=\"width:100%\">Here is an approval request for Dangerous Goods. Details as below, kindly take an action." + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Requested Date</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">POL</th>"
							+ "<th style=\"padding: 10px; background-color: #42A5F5;\">POD</th>" + "<th style=\"padding: 10px; background-color: #42A5F5;\">Requested By</th>"
							+ "<th style=\"padding: 10px; background-color: #42A5F5;\">Status</th>"
							+ "<th style=\"padding: 10px; width:14%; background-color: #42A5F5;\">Action</th>" + "</thead>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + currDate + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + dgBean.getPol() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + dgBean.getPod() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + userDetails.getUserId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + "Requested" + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: white;\" href=\"";
					sTrHtml = sTrHtml.concat(url);
					sTrHtml += "\">" + "Approve"
							+ "</a></button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: white;\" href=\"";
					sTrHtml = sTrHtml.concat(url1);
					sTrHtml += "\">" + "Reject" + "</a></button></td>";
					sTrHtml += "</tr> ";
					trTag = trTag + sTrHtml;

					sb.append(trTag);
					sb.append("</tbody>");
					sb.append("</table>");

					sb.append("</body>");

					sb.append("</table></body></html>");

					email.setBodyHtml(sb.toString());
					try {
						MailUtility.sendMail(email, path);
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				dgResultBean.setSuccess(true);
			} catch (DuplicateKeyException de) {
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			// LOGGER.error("Error in addCostCentre", e);

		}
		return dgResultBean;
	}

	public boolean isEmpty(String str) {

		if (str != null && !str.trim().isEmpty() && !str.equalsIgnoreCase("null")) {
			return false;
		} else {
			return true;
		}
	}

	public String getContainerType(SlotMessageFileUploadBean slotMsg) {
		String contType = null;
		try {
			switch (slotMsg.getSize()) {
			case "20": {
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting())
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI")) && (isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1"))
						&& (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "D20";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting())
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI")) && !isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1")
						&& !slotMsg.getClas().startsWith("0") && (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "DI20";
				}
				if (!isEmpty(slotMsg.getSetting()) && isEmpty(slotMsg.getClas())) {
					return contType = "R20";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("MT")) {
					return contType = "M20";
				}
				if (!isEmpty(slotMsg.getSetting()) && !isEmpty(slotMsg.getClas())) {
					return contType = "RI20";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) && !isEmpty(slotMsg.getClas()) && slotMsg.getClas().equals("5.1")
						&& !slotMsg.getClas().startsWith("0") && (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "IM51_20";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) && slotMsg.getRemarks().contains("FLEXI")
						&& (isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1")) && (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "FLEXI_20";
				}
				if (!slotMsg.getSlotloss().startsWith("0") && (!isEmpty(slotMsg.getSlotloss()))) {
					return contType = "OOG20";
				}
				break;

			}
			case "40": {
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting())
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI")) && (isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1"))
						&& (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "D40";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting())
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI")) && !isEmpty(slotMsg.getClas()) && !slotMsg.getClas().equals("5.1")
						&& !slotMsg.getClas().startsWith("0") && (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "DI40";
				}
				if (!isEmpty(slotMsg.getSetting()) && isEmpty(slotMsg.getClas())) {
					return contType = "R40";
				}
				if (!slotMsg.getSlotloss().startsWith("0") && (!isEmpty(slotMsg.getSlotloss()))) {
					return contType = "OOG40";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("MT")) {
					return contType = "M40";
				}
				if (!isEmpty(slotMsg.getSetting()) && !isEmpty(slotMsg.getClas())) {
					return contType = "RI40";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) && !isEmpty(slotMsg.getClas()) && slotMsg.getClas().equals("5.1")
						&& !slotMsg.getClas().startsWith("0") && (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "IM51_40";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) && slotMsg.getRemarks().contains("FLEXI")
						&& (isEmpty(slotMsg.getClas()) || !slotMsg.getClas().equals("5.1")) && (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "FLEXI_40";
				}

			}
			case "45": {
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting())
						&& (isEmpty(slotMsg.getRemarks()) || !slotMsg.getRemarks().contains("FLEXI")) && (isEmpty(slotMsg.getClas()) || !slotMsg.getClas().equals("5.1"))
						&& (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "D40";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("MT")) {
					return contType = "M40";
				}
				if (slotMsg.getContainerType().equalsIgnoreCase("FULL") && isEmpty(slotMsg.getSetting()) && slotMsg.getRemarks().contains("FLEXI")
						&& (isEmpty(slotMsg.getClas()) || !slotMsg.getClas().equals("5.1")) && (isEmpty(slotMsg.getSlotloss()))) {
					return contType = "FLEXI_40";
				}
				break;
			}
			default: {
				contType = null;
			}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return contType;

	}

	@Override
	public String uploadFile(ArrayList<DangerousGoodsBean> slotList, DangerousGoodsBean objFileUploadBean) throws Exception {

 		String msg = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

 		try {
			
 			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
 			
 			for(DangerousGoodsBean dgBean : slotList) {
 				
 				String dgNo = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GetCount, (String.class));
 				
 				 String vessel = "";
 			 	if (dgBean.getVoyage().contains("-")) {
 
						String array1[] = dgBean.getVoyage().split("-");
						 vessel = array1[0];
 				}
  				
 				int	val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.SaveDG_REQ,
						new Object[] { dgNo, vessel, dgBean.getVoyage(), dgBean.getContainerType(), dgBean.getPol(), dgBean.getPod(),
								dgBean.getDestination(), dgBean.getBookingNo(), dgBean.getOuterPacking(), dgBean.getInnerPacking(), dgBean.getTestMarked(), dgBean.getUnNo(),
								dgBean.getShippingName(), dgBean.getDgClass(), dgBean.getPackingGroup(), dgBean.getFlashPoint(), dgBean.getSubsidaryLevel(), dgBean.getEmsMfagNo(),
								dgBean.getMarinePollutant(), dgBean.getSolidLiquid(), dgBean.getDrumCapacity(), dgBean.getEmergencyContact(), userDetails.getUserId(),
								"R", dgBean.getNetWeight(), dgBean.getGrossWeight(), dgBean.getRemarks(), dgBean.getLimitedQty(), dgBean.getExceptedQty(),
								dgBean.getContainerSeq(), dgBean.getTechnicalName(), userDetails.getUserId() },
						Integer.class);
 			}
 			
 			  msg = "Uploaded";
 			  
 			 } catch (Exception e) {
			msg = e.getMessage();
			e.printStackTrace();
		}

		return msg;

	}

	private String getMloIsoMapping(String mloshortname, String pol, String slot) throws SQLException {
		String mlo_code = null;
		String mlo = "";
		// boolean flag = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// System.out.println("" + mloshortname + pol + slot);

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(SlotMessageQueryUtil.getmlobabli, new Object[] { mloshortname, pol, slot });
		for (Map row : rows) {
			mlo_code = String.valueOf(row.get("mlo_code"));
		}
		if (rows.size() == 0) {
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SlotMessageQueryUtil.getMlocode, new Object[] { mloshortname });
			for (Map row1 : rows1) {
				mlo_code = String.valueOf(row1.get("mlo_code"));
			}
		}

		return mlo_code;
	}

	@Override
	public String saveDGRecordUpload(List<DangerousGoodsFileUploadBean> dangerousGoodsFileUploadBeanList) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String alertMsg = "";
		try {
			for (DangerousGoodsFileUploadBean bean : dangerousGoodsFileUploadBeanList) {

				Integer val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.Bulk_Mail_Save,
						new Object[] { bean.getContainerNo(), bean.getVessel(), bean.getLineOperator(), bean.getContainerType(), bean.getPol(), bean.getPod(),
								bean.getBoxOperator(), bean.getBookingNo(), bean.getCount(), bean.getImo(), bean.getLtq(), bean.getMp(), bean.getPg(), bean.getUnno(),
								bean.getApprovalRefNo(), "R", userDetails.getUserId(), bean.getDgClass() },
						Integer.class);
			}
			alertMsg = "uploaded successfully!";
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");

			sb.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
					+ "<tr><td align='center' ><FONT face=Verdana size=2 color='BLUE'><b>"
					+ "Approval request for Dangerous Goods are below, kindly take an action.</b></FONT></td> " + "</tr></TABLE><br> ");

			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>Container No</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>Line Operator</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>Box Operator</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>Booking No</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>Approval Reference No</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>POL</b></font></TD>" + "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>POD</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>Type</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>Count</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>IMO</b></font></TD><TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>UNNO</b></font></TD>"
					+ "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>PG</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>LTQ</b></font></TD>" + "<TD align='center' width='5%' height='22' >" + "<FONT face=Verdana size=2><b>MP</b></font></TD></tr>");

			for (DangerousGoodsFileUploadBean bean : dangerousGoodsFileUploadBeanList) {

				sb.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getContainerNo())) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getLineOperator())) + "</TD>" + "<TD align='center' width='5%' height='22' >"
						+ "" + (String.valueOf(bean.getBoxOperator())) + "</TD>" + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getBookingNo()))
						+ "</TD>" + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getApprovalRefNo())) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getPol())) + "</TD>" + "<TD align='center' width='5%' height='22' >" + ""
						+ (String.valueOf(bean.getPod())) + "</TD>" + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getContainerType())) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getCount())) + "</TD>" + "<TD align='center' width='5%' height='22' >" + ""
						+ (String.valueOf(bean.getImo())) + "</TD>" + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getUnno())) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getPg())) + "</TD>" + "<TD align='center' width='5%' height='22' >" + ""
						+ (String.valueOf(bean.getLtq())) + "</TD>" + "<TD align='center' width='5%' height='22' >" + "" + (String.valueOf(bean.getMp())) + "</TD></tr>");
			}
			sb.append("</table>");
			sb.append("<br>");

			sb.append("<br>");
			sb.append("Best Regards,");
			sb.append("<br>");
			/*
			 * sb.append("TRANSHIPMENT DESK,"); sb.append("<br>");
			 */
			sb.append("Team-CSR.");

			sb.append("<br>");

			String emailId = "dhamovijay11@gmail.com";
			TransModuleMailFormat.sendMail1(emailId, sb.toString());
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return alertMsg;

	}

	@Override
	public DangerousGoodsResultBean bulkApprove(List<DangerousGoodsFileUploadBean> dgBean) {
		DangerousGoodsResultBean dangerousGoodsResultBean = new DangerousGoodsResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (DangerousGoodsFileUploadBean bean : dgBean) {
				jdbcTemplate.update(DangerousGoodsQueryUtill.Bulk_Approval, new Object[] { "A", bean.getDgApprovalId() });
			}
			dangerousGoodsResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			dangerousGoodsResultBean.setSuccess(false);
		}
		return dangerousGoodsResultBean;
	}

	@Override
	public DangerousGoodsResultBean bulkApproveReject(List<DangerousGoodsFileUploadBean> dgBean) {
		DangerousGoodsResultBean dangerousGoodsResultBean = new DangerousGoodsResultBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (DangerousGoodsFileUploadBean bean : dgBean) {
				jdbcTemplate.update(DangerousGoodsQueryUtill.Bulk_Approval, new Object[] { "C", bean.getDgApprovalId() });
			}
			dangerousGoodsResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			dangerousGoodsResultBean.setSuccess(false);
		}
		return dangerousGoodsResultBean;
	}

	@Override
	public void insertFiles(String dgno, String fileName, String filepath) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// jdbcTemplate.update(DangerousGoodsQueryUtill.Delete_exsiting_file,
			// new Object[] { dgno });
			jdbcTemplate.update(DangerousGoodsQueryUtill.INSERT_FILES, new Object[] { dgno, fileName, filepath });
			System.out.println("///////////// uploaded /////////////////");
		} catch (Exception se) {
			se.printStackTrace();
			System.out.println("///////////// upload failed /////////////////");
			throw se;
		}

	}

	@Override
	public String uploadfileNew(MultipartFile file) {

		ArrayList<DangerousGoodsBean> lServiceMasterBean = new ArrayList<>();
		DangerousGoodsBean objServiceMasterBean = null;
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		String datestring = "";
		String message = "";
		Workbook workbook = null;
		try {
			String filePath = "";
			String fileExtn = GetFileExtension(fileName);
			if (fileName.endsWith("xls")) {
				workbook = new HSSFWorkbook(file.getInputStream());
				HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.iterator();
			} else if (fileName.endsWith("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.iterator();
			} else {
				System.out.println("Not a valid file format");
			}

			int rowCnt = 0;
			FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();

			loop1: while (rowIterator.hasNext()) {
				Row row = rowIterator.next();

				rowCnt += 1;
				if (rowCnt > 2) {
					Iterator<Cell> cellIterator = row.iterator();
					String sDateCheck = "";
					objServiceMasterBean = new DangerousGoodsBean();
					boolean isRowEmpty = true; // Flag to track if the row is
												// empty
					while (cellIterator.hasNext()) {
						Cell cell = cellIterator.next();

						if (cell.getCellType() == Cell.CELL_TYPE_FORMULA) {
							message = "Formulas are not accepted.";
							break loop1; // Stop the loop if a formula cell is
											// encountered
						}

						switch (cell.getCellType()) {
						case Cell.CELL_TYPE_STRING:
							if (cell.getColumnIndex() == 0) {
								objServiceMasterBean.setVoyage(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 1) {
								objServiceMasterBean.setContainerSeq(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 2) {
								objServiceMasterBean.setContainerType(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 3) {
								objServiceMasterBean.setPol(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 4) {
								objServiceMasterBean.setPod(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 5) {
								objServiceMasterBean.setDestination(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 6) {
								objServiceMasterBean.setBookingNo(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 7) {
								objServiceMasterBean.setGrossWeight(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 8) {
								objServiceMasterBean.setNetWeight(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 9) {
								objServiceMasterBean.setOuterPacking(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 10) {
								objServiceMasterBean.setInnerPacking(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 11) {
								objServiceMasterBean.setTestMarked(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 12) {
								objServiceMasterBean.setUnNo(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 13) {
								objServiceMasterBean.setShippingName(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 14) {
								objServiceMasterBean.setTechnicalName(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 15) {
								objServiceMasterBean.setDgClass(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 16) {
								objServiceMasterBean.setPackingGroup(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 17) {
								objServiceMasterBean.setFlashPoint(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 18) {
								objServiceMasterBean.setSubsidaryLevel(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 19) {
								objServiceMasterBean.setEmsMfagNo(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 20) {
								objServiceMasterBean.setMarinePollutant(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 21) {
								objServiceMasterBean.setSolidLiquid(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 22) {
								objServiceMasterBean.setDrumCapacity(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 23) {
								objServiceMasterBean.setEmergencyContact(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 24) {
								objServiceMasterBean.setLimitedQty(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 25) {
								objServiceMasterBean.setExceptedQty(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 26) {
								objServiceMasterBean.setExceptedQty(cell.getStringCellValue().trim());
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 27) {
								objServiceMasterBean.setRemarks(cell.getStringCellValue().trim());
								isRowEmpty = false;
							}
							break;
						case Cell.CELL_TYPE_NUMERIC:

							if (cell.getColumnIndex() == 0) {
								objServiceMasterBean.setVoyage(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 1) {
								objServiceMasterBean.setContainerSeq(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 2) {
								objServiceMasterBean.setContainerType(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 3) {
								objServiceMasterBean.setPol(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 4) {
								objServiceMasterBean.setPod(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 5) {
								objServiceMasterBean.setDestination(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 6) {
								objServiceMasterBean.setBookingNo(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 7) {
								objServiceMasterBean.setGrossWeight(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 8) {
								objServiceMasterBean.setNetWeight(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 9) {
								objServiceMasterBean.setOuterPacking(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 10) {
								objServiceMasterBean.setInnerPacking(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 11) {
								objServiceMasterBean.setTestMarked(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 12) {
								objServiceMasterBean.setUnNo(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 13) {
								objServiceMasterBean.setShippingName(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 14) {
								objServiceMasterBean.setTechnicalName(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 15) {
								objServiceMasterBean.setDgClass(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 16) {
								objServiceMasterBean.setPackingGroup(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 17) {
								objServiceMasterBean.setFlashPoint(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 18) {
								objServiceMasterBean.setSubsidaryLevel(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 19) {
								objServiceMasterBean.setEmsMfagNo(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 20) {
								objServiceMasterBean.setMarinePollutant(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 21) {
								objServiceMasterBean.setSolidLiquid(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 22) {
								objServiceMasterBean.setDrumCapacity(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 23) {
								objServiceMasterBean.setEmergencyContact(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 24) {
								objServiceMasterBean.setLimitedQty(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 25) {
								objServiceMasterBean.setExceptedQty(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 26) {
								objServiceMasterBean.setExceptedQty(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 27) {
								objServiceMasterBean.setRemarks(String.valueOf((int) cell.getNumericCellValue()));
								isRowEmpty = false;
							}

							break;
						case Cell.CELL_TYPE_BLANK:
							if (cell.getColumnIndex() == 0) {
								objServiceMasterBean.setVoyage("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 1) {
								objServiceMasterBean.setContainerSeq("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 2) {
								objServiceMasterBean.setContainerType("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 3) {
								objServiceMasterBean.setPol("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 4) {
								objServiceMasterBean.setPod("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 5) {
								objServiceMasterBean.setDestination("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 6) {
								objServiceMasterBean.setBookingNo("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 7) {
								objServiceMasterBean.setGrossWeight("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 8) {
								objServiceMasterBean.setNetWeight("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 9) {
								objServiceMasterBean.setOuterPacking("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 10) {
								objServiceMasterBean.setInnerPacking("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 11) {
								objServiceMasterBean.setTestMarked("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 12) {
								objServiceMasterBean.setUnNo("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 13) {
								objServiceMasterBean.setShippingName("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 14) {
								objServiceMasterBean.setTechnicalName("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 15) {
								objServiceMasterBean.setDgClass("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 16) {
								objServiceMasterBean.setPackingGroup("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 17) {
								objServiceMasterBean.setFlashPoint("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 18) {
								objServiceMasterBean.setSubsidaryLevel("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 19) {
								objServiceMasterBean.setEmsMfagNo("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 20) {
								objServiceMasterBean.setMarinePollutant("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 21) {
								objServiceMasterBean.setSolidLiquid("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 22) {
								objServiceMasterBean.setDrumCapacity("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 23) {
								objServiceMasterBean.setEmergencyContact("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 24) {
								objServiceMasterBean.setLimitedQty("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 25) {
								objServiceMasterBean.setExceptedQty("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 26) {
								objServiceMasterBean.setExceptedQty("");
								isRowEmpty = false;
							} else if (cell.getColumnIndex() == 27) {
								objServiceMasterBean.setRemarks("");
								isRowEmpty = false;
							}
							break;
						}
					}
					if (!isRowEmpty) {
						lServiceMasterBean.add(objServiceMasterBean);
					} else {
						break loop1; // Stop the loop if the entire row is empty
					}
				}
			}
			if (lServiceMasterBean.size() != 0) {
				filePath = "proformaShedule" + "_" + lServiceMasterBean.size();
				String filePath1 = fileWrite(file, filePath, fileExtn);
				// lServiceMasterBean.get(0).setFilePath(filePath1);
				// message = exportDataToDB(lServiceMasterBean);
			}
		} catch (Exception e) {
			message = "File Uplaod failed";
			e.printStackTrace();
		}
		return message;
	}

	private String fileWrite(MultipartFile file, String filePathStr, String fileExt) {
		String fileName = "";
		String serverfileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HHmmss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.uploadPath;
			String serverfilePath = ConfigurationProps.viewLibraryFiles;
			fileName = filePath + "proforma_schedule/" + filePathStr + "_" + dateTime + "." + fileExt;
			serverfileName = serverfilePath + "/proforma_schedule/" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "proforma_schedule/" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;
				serverfileName = serverfilePath + "/proforma_schedule/" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;
			} else {
				System.out.println("File not found!");
			}
			out = new FileOutputStream(fileName, false);
			out.write(fileData);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (out != null) {
				try {
					out.close();
				} catch (IOException ioe) {
					ioe.printStackTrace();
				}
			}
		}

		return serverfileName;
	}

	private String exportDataToDB(ArrayList<ServiceMasterBean> lServiceMasterBean) {
		String message = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			boolean hasNonEmptyPort = true;
			for (ServiceMasterBean objAgencyTariffBean : lServiceMasterBean) {
				String port = objAgencyTariffBean.getPort();
				if (port == null || port == "") {
					hasNonEmptyPort = false;
					break;
				}
				if (hasNonEmptyPort) {
					int portCodeCount = jdbcTemplate.queryForObject(ServiceMasterQueryUtil.CheckPort, new Object[] { port }, Integer.class);

					if (portCodeCount != 0) {
						hasNonEmptyPort = true;
					} else {
						hasNonEmptyPort = false;
						message = "Provided Port( " + port + " ) does not match with system. Kindly verify! ";
						break;
					}
				}
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String created_by = userDetails.getUserId();
			if (hasNonEmptyPort) {
				int sequenceId = 1;
				String uniqueId = jdbcTemplate.queryForObject(ServiceMasterQueryUtil.get_uniqueID, String.class);
				for (ServiceMasterBean objAgencyTariffBean : lServiceMasterBean) {
					int moves = 0;
					int pilotIn = 0;
					int pilotOut = 0;
					int steamingHrs = 0;
					String port = objAgencyTariffBean.getPort();
					String arrived = objAgencyTariffBean.getArrived();
					if (objAgencyTariffBean.getPilotInHrs() == null || objAgencyTariffBean.getPilotInHrs() == "") {
						moves = 0;
					} else {
						pilotIn = Integer.parseInt(objAgencyTariffBean.getPilotInHrs());
					}
					String berthed = objAgencyTariffBean.getBerthed();
					String unberthed = objAgencyTariffBean.getUnBerthed();
					if (objAgencyTariffBean.getPilotOutHrs() == null || objAgencyTariffBean.getPilotOutHrs() == "") {
						moves = 0;
					} else {
						pilotOut = Integer.parseInt(objAgencyTariffBean.getPilotOutHrs());
					}
					String eta = objAgencyTariffBean.getETA_sailed();
					String buffer = objAgencyTariffBean.getBuffer();
					String windowHrs = objAgencyTariffBean.getWindowHrs();
					String portStay = objAgencyTariffBean.getPortStay();
					String distance = objAgencyTariffBean.getDistance();
					String speed = objAgencyTariffBean.getSpeed();
					if (objAgencyTariffBean.getSteamingHrs() == null || objAgencyTariffBean.getSteamingHrs() == "") {
						moves = 0;
					} else {
						steamingHrs = Integer.parseInt(objAgencyTariffBean.getSteamingHrs());
					}
					if (objAgencyTariffBean.getMoves() == null || objAgencyTariffBean.getMoves() == "") {
						moves = 0;
					} else {
						moves = Integer.parseInt(objAgencyTariffBean.getMoves());
					}
					jdbcTemplate.update(ServiceMasterQueryUtil.performaSchedule, new Object[] { port, arrived, pilotIn, berthed, unberthed, pilotOut, eta, buffer, windowHrs,
							portStay, distance, speed, steamingHrs, moves, created_by, uniqueId, sequenceId });
					sequenceId += 1;
				}
				int insertCount = lServiceMasterBean.size();
				jdbcTemplate.update(ServiceMasterQueryUtil.performaScheduleUploadFile, new Object[] { uniqueId, insertCount, lServiceMasterBean.get(0).getFilePath(), created_by });

				message = "File Uploaded successfully";
			} else {
				if (message != "") {

				} else {
					message = "Port should not be empty.";
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			message = "File Uploaded failed";
		}

		return message;
	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	@Override
	public DangerousGoodsResultBean updateasAppr(DangerousGoodsBean dgBean, HttpServletRequest request) {
		DangerousGoodsResultBean dgResultBean = new DangerousGoodsResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 0;
		boolean isSuccess = false;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try {

				val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UpdateDG_Appr,
						new Object[] { dgBean.getDgReqNo(), dgBean.getVessel(), dgBean.getVoyage(), dgBean.getContainerType(), dgBean.getPol(), dgBean.getPod(),
								dgBean.getDestination(), dgBean.getBookingNo(), dgBean.getOuterPacking(), dgBean.getInnerPacking(), dgBean.getTestMarked(), dgBean.getUnNo(),
								dgBean.getShippingName(), dgBean.getDgClass(), dgBean.getPackingGroup(), dgBean.getNetWeight(), dgBean.getFlashPoint(), dgBean.getSubsidaryLevel(),
								dgBean.getEmsMfagNo(), dgBean.getMarinePollutant(), dgBean.getSolidLiquid(), dgBean.getDrumCapacity(), dgBean.getEmergencyContact(),
								userDetails.getUserId(), dgBean.getStatus(), dgBean.getGrossWeight(), dgBean.getRemarks(), dgBean.getLimitedQty(), dgBean.getExceptedQty(),
								dgBean.getContainerSeq(), dgBean.getTechnicalName(), userDetails.getUserId(), dgBean.getDgId() },
						Integer.class);

				dgResultBean.setSuccess(true);
			} catch (DuplicateKeyException de) {
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			// LOGGER.error("Error in addCostCentre", e);

		}
		return dgResultBean;
	}

	@Override
	public DangerousGoodsResultBean updtasreject(DangerousGoodsBean dgBean, HttpServletRequest request) {
		DangerousGoodsResultBean dgResultBean = new DangerousGoodsResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 0;
		boolean isSuccess = false;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try {

				val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UpdateDG_Rej,
						new Object[] { dgBean.getStatus(), dgBean.getReject_remarks(), userDetails.getUserId(), dgBean.getDgId() }, Integer.class);

				dgResultBean.setSuccess(true);
			} catch (DuplicateKeyException de) {
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			dgResultBean.setSuccess(isSuccess);

		}
		return dgResultBean;
	}

	@Override
	public String uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean deleteDgGoods(Integer dNo) {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			DangerousGoodsBean oldData = edit(dNo);
			value = jdbcTemplate.update(DangerousGoodsQueryUtill.sDeleteDG, dNo);
			
			      jdbcTemplate.update(DangerousGoodsQueryUtill.Delete_file, dNo);

			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				
				UserLog userLog = userlogDao.userLogForDelete(oldData,dNo.toString(), userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldData, userLog, null);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
  		}
		return issucces;
	}

	@Override
	public DangerousGoodsResultBean updateCreateTktDG(String fromMailId, String toId, String subject, String recvTime, String openButtonTime, String mailContnt) {

		DangerousGoodsResultBean bean = new DangerousGoodsResultBean();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			
			int getTktexistCount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.Check_exist, Integer.class,fromMailId,subject);

			if (getTktexistCount == 0) {
				
				String dgNo = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GetCount, (String.class));
			
			int maxcount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_DG_ID, Integer.class);
			
			 
			int maxSupportId = maxcount + 1;
			String TKTText = "DGTKT";
			DateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");
			Date date = new Date();
			String formatdate = dateFormat.format(date);

			String dgTktNum =  TKTText + formatdate + maxSupportId;

			DateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date1 = new Date();
			String formatdate1 = dateFormat1.format(date1);

 
			
		Integer	val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.SAVE_DG_TKT,
					new Object[] {dgNo,dgTktNum,fromMailId,toId,subject,mailContnt},
					Integer.class);
	
		 if (val >0) {
			 
			 bean.setSuccess(true);
			 bean.setMessage(dgTktNum+" Ticket Generated successfully..");
		 }
 		 
			}else {
 				
				bean.setSuccess(false);
				bean.setMessage(" Ticket Already generated for this Mail subject..");
			}

		} catch (Exception e) {
			e.printStackTrace();
			bean.setMessage("Error in Ticket Creation..."+e.getMessage());
			bean.setSuccess(false);
		}
		return bean;
	}
	

	@Override
	public String updateopenTktDG(String fromMailId, String subject) {
		return subject;
		 }
	

	private DangerousGoodsResultBean TktAutoCreateOnOpenStatus(String conversationId) {
 
		DangerousGoodsResultBean bean = new DangerousGoodsResultBean();
		
//		System.out.println("DG Sync Starts.....");
	    
        String host = "outlook.office365.com";
        String user = "appsupport@marsaocean.com";
        String clientId = "c42de536-b021-41e3-b126-339e84e8b516";
        String clientSecret = "kmZ8Q~2eQDD4X5-FCcX89IRPA_X0YGQdNkGaxcfB";
        String objectId = "49d2a78e-2c14-4c08-82a8-dc30921fa08e";
        
 
        String dateTimePattern = "ddMMyyyy";
		SimpleDateFormat format = new SimpleDateFormat(dateTimePattern);
		String datetime = format.format(new Date());
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		try  {
			

			String accessToken = DangerousGoodsServiceImpl.getAccessToken(clientId, clientSecret);
			
//			System.out.println("Access token : "+accessToken);
			
		     
 			  
			
			String getConversationID = UriComponentsBuilder
	    	        .fromUriString("https://graph.microsoft.com/v1.0/users/{objectId}/mailFolders/inbox/messages")
	    	        .queryParam("$filter", "internetMessageId  eq '{conversationId}'").queryParam("$select", "conversationId")
	    	        .buildAndExpand(objectId, conversationId).encode().toUriString();
			
			
			String conversationID = makeGraphApiCallConversation(getConversationID, accessToken,conversationId);
		        
		    	String graphApiUrl = UriComponentsBuilder
		    	        .fromUriString("https://graph.microsoft.com/v1.0/users/{objectId}/mailFolders/inbox/messages")
		    	        .queryParam("$filter", "conversationId eq '{conversationId}'").queryParam("$top", "1")
		    	        .buildAndExpand(objectId, conversationID).encode().toUriString();

		    	
	            

			  
 			  
	            String graphApiResponse = makeGraphApiCall(graphApiUrl, accessToken,conversationId);
  
	            List<DangerousGoodsTktBean> tktCreateList = new ArrayList<>();
	            ObjectMapper objectMapper = new ObjectMapper();
	            JsonNode jsonNode = objectMapper.readTree(graphApiResponse);
	            JsonNode messagesNode = jsonNode.get("value");
	            
	            for (JsonNode messageNode : messagesNode) {
	            	
	            	DangerousGoodsTktBean rbean =  new DangerousGoodsTktBean();
	            	
		           
	            	    String tomail ="";
	            	   JsonNode toNode = messageNode.get("toRecipients");
		                if (toNode != null && toNode.isArray()) {
		                	
		                    for (JsonNode recipient : toNode) {
		                        String receiverId = recipient.get("emailAddress").get("address").asText();
		                        if (tomail.isEmpty()) {
			                        	tomail =receiverId;
		                        }else {
			                        	tomail = tomail+","+receiverId;
		                        }
			                    }
		                }  
		                
		   
 		             
		                String receiveDt = messageNode.get("receivedDateTime").asText();


		                ZonedDateTime utcDateTime = ZonedDateTime.parse(receiveDt, DateTimeFormatter.ISO_DATE_TIME);
		                ZonedDateTime istDateTime = utcDateTime.withZoneSameInstant(java.time.ZoneId.of("Asia/Kolkata"));
		                DateTimeFormatter istFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		                String istFormatted = istDateTime.format(istFormatter);



		               // System.out.println("Mail sub :"+messageNode.get("subject").asText());
		                
		                rbean.setFromMailId(messageNode.get("sender").get("emailAddress").get("address").asText());
		                rbean.setSubject(messageNode.get("subject").asText());
		                rbean.setConversationID(messageNode.get("conversationId").asText());
		                rbean.setInternetMsgId(conversationId);
		                rbean.setReceivedDate(istFormatted);
		                rbean.setToMailId(tomail);
		                tktCreateList.add(rbean);
   	            }

	            
	              if (tktCreateList.size() != 0) {
	            	  
	            	  Integer check =  0;
	            	  
	            	  for (DangerousGoodsTktBean obj : tktCreateList ) {
	      				    check++;
	      				    
	      				 int existCount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.CHECK_MESSAGE_ID, Integer.class,obj.getInternetMsgId());
		    
	      				if (existCount == 0) {
 	      			
	      			      Integer	val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.SAVE_MAIL_SYNC,
	      						new Object[] {obj.getFromMailId(),obj.getToMailId(),obj.getSubject(),obj.getReceivedDate(), obj.getConversationID(), obj.getInternetMsgId()},
	      						Integer.class);
	      				}
	      		
	       					}
	            	  
	            	
	            	bean =	 TktAutoCreate(tktCreateList);
 	            	bean.setSuccess(true);
	             
	               }else {
	            	
	            	   bean.setSuccess(false);
	            	   bean.setMessage("There is no matching email found...") ;      
	            	   
	               }
	            
		
		}catch (Exception e) {
        e.printStackTrace();

        
		}
		
		return bean;
	}
	
	
	private String makeGraphApiCallConversation(String apiUrl, String accessToken, String conversationId) throws URISyntaxException, ClientProtocolException, IOException {
	    CloseableHttpClient client = HttpClients.createDefault();

	  

	    HttpGet httpGet = new HttpGet(apiUrl);
	    httpGet.addHeader("Authorization", "Bearer " + accessToken);

	    try (CloseableHttpResponse response = client.execute(httpGet)) {
	        if (response.getStatusLine().getStatusCode() == 200) {
	            // Read and parse the JSON response
	            String jsonResponse = EntityUtils.toString(response.getEntity());
	            ObjectMapper objectMapper = new ObjectMapper();
	            JsonNode rootNode = objectMapper.readTree(jsonResponse);

	            // Extract conversationId from the response
	            String extractedConversationId = rootNode.get("value").get(0).get("conversationId").asText();

	            return extractedConversationId;
	        } else {
	            throw new RuntimeException("Graph API call failed with status code: " + response.getStatusLine().getStatusCode());
	        }
	    }
	}

	
	

	private String makeGraphApiCall(String apiUrl, String accessToken, String conversationId) throws URISyntaxException, ClientProtocolException, IOException {
        CloseableHttpClient client = HttpClients.createDefault();
      
        
       // String testurl = apiUrl+"?$filter= conversationId eq '"+conversationId+"'&$top=1";
        
      //  URI uri = new URIBuilder(testurl).build();

        
        
        
        HttpGet httpGet = new HttpGet(apiUrl);
        httpGet.addHeader("Authorization", "Bearer " + accessToken);

        try (CloseableHttpResponse response = client.execute(httpGet)) {
            if (response.getStatusLine().getStatusCode() == 200) {
                // Read and return the API response
                return EntityUtils.toString(response.getEntity());
            } else {
                throw new RuntimeException("Graph API call failed with status code: " + response.getStatusLine().getStatusCode());
            }
        }
    }

	@Override
	public String updatecloseTktDG(String fromMailId, String subject) {

		String message = "";

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			int getTktexistCount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.Check_exist, Integer.class, fromMailId, subject);

			if (getTktexistCount != 0) {

				String tktNum = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.get_DG_TKT, (String.class), fromMailId, subject);

				int alreadyclosed = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.ALREADY_CLOSE_CHECK, Integer.class, tktNum);

				if (alreadyclosed == 0) {

					String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UPDATE_CLS_DG_TKT, new Object[] { tktNum }, String.class);

					if (val != null && !val.isEmpty()) {

						message = tktNum+" Ticket Closed successfully for this Mail subject.." + subject;

					}else {
						
						message = tktNum+" Ticket not closed  for this Mail subject.." + subject;
					}

				} else {

					message = "Already Ticket Closed  for this Mail Subject.The ticket is " + tktNum;

				}

			} else {

				message = " Ticket not yet Created & Opened for this Mail subject.." + subject;

			}

		}

		catch (Exception e) {
			e.printStackTrace();
			message = "Error in Ticket Close..." + e.getMessage();
		}
		return message;
	}

	@Override
	public DangerousGoodsResultBean TktAutoCreateDuringSync(List<DangerousGoodsTktBean> tktCreateList) {

		DangerousGoodsResultBean bean = new DangerousGoodsResultBean();

		List<DangerousGoodsTktBean> list = new ArrayList<>();

		
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			Integer check = 0;
			
			for (DangerousGoodsTktBean obj : tktCreateList ) {
				check++;
				
				int existCount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.CHECK_MESSAGE_ID, Integer.class,obj.getInternetMsgId());
			    
  				if (existCount == 0) {
  					
			   Integer	val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.SAVE_MAIL_SYNC,
						new Object[] {obj.getFromMailId(),obj.getToMailId(),obj.getSubject(),obj.getReceivedDate(), obj.getConversationID(), obj.getInternetMsgId()},
						Integer.class);
			   
  				}
		
 					}
		 
				if (check >0) {
					
					list = jdbcTemplate.query(DangerousGoodsQueryUtill.GET_SYNC_VIEW_LIST,
		 					new BeanPropertyRowMapper<>(DangerousGoodsTktBean.class));
				}
				
				  bean =	TktAutoCreate(list);
				
 				
	   
 		} catch (Exception e) {
			e.printStackTrace();
			bean.setMessage("Error in Ticket Creation..."+e.getMessage());
			bean.setSuccess(false);
		}
		return bean;
	}
	
	

	@Override
	public DangerousGoodsResultBean TktAutoCreate(List<DangerousGoodsTktBean> tktCreateList) {

		DangerousGoodsResultBean bean = new DangerousGoodsResultBean();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			for (DangerousGoodsTktBean obj : tktCreateList ) {
				
			 
				
//					System.out.println("Mails Sync into Table = "+obj.getSubject());
				 
				int getTktexistCount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.Check_exist_new, Integer.class,obj.getConversationID());

				if (getTktexistCount == 0) {
					
 					int checkdeletedorNot = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.CHECK_ALREADY_DELETE_NEW, Integer.class,obj.getConversationID());

					
					if (checkdeletedorNot == 0) {
					
					String dgNo = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GetCount, (String.class));
				
				int maxcount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_DG_ID, Integer.class);
				
				 
				int maxSupportId = maxcount + 1;
				String TKTText = "DGTKT";
				DateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");
				Date date = new Date();
				String formatdate = dateFormat.format(date);

				String dgTktNum =  TKTText + formatdate + maxSupportId;

				DateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				Date date1 = new Date();
				String formatdate1 = dateFormat1.format(date1);

	 
				
			Integer	val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.SAVE_DG_TKT,
						new Object[] {dgNo,dgTktNum,obj.getFromMailId(),obj.getToMailId(),obj.getSubject(),obj.getMailContent(), obj.getReceivedDate(), obj.getConversationID()},
						Integer.class);
		
			bean.setDgtkNo(dgTktNum);
					}
	 		  
			}
		//	}
				
				
			}
				
			
			bean.setMessage("Tickets Generated Successfully");
			bean.setSuccess(true);
 		} catch (Exception e) {
			e.printStackTrace();
			bean.setMessage("Error in Ticket Creation..."+e.getMessage());
			bean.setSuccess(false);
		}
		return bean;
	}
 

	@Override
	public List<DangerousGoodsTktBean> tktList(DangerousGoodsTktBean bean) {
		List<DangerousGoodsTktBean> lBillOfLaddingBean = new ArrayList<>();
		try {
			
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			System.out.println("select * from dg_tkt_list('"+bean.getFromDate()+"','"+bean.getToDate()+"','"+bean.getStatus()+"')");
					 
			lBillOfLaddingBean = jdbcTemplate.query(DangerousGoodsQueryUtill.GET_DG_TKT_LIST,
 					new BeanPropertyRowMapper<>(DangerousGoodsTktBean.class),bean.getFromDate(),bean.getToDate(),bean.getStatus());
			
			
//			for(DangerousGoodsTktBean obj : lBillOfLaddingBean) {
				
				
//			}
			
 
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lBillOfLaddingBean;

	}

	@Override
	public synchronized String closeTktDG(String internetmsgid, String closeby) {

		String message = "";

		 LocalDateTime indianDateTime = LocalDateTime.now(java.time.ZoneId.of("Asia/Kolkata"));
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.ENGLISH);

	        String closeDt = indianDateTime.format(formatter);
	        
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			

          int getTktexistCount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.Check_exist, Integer.class, internetmsgid);
			
		 

			if (getTktexistCount != 0) {

				String tktNum = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.get_DG_TKT, (String.class), internetmsgid);
			
	
				int alreadyclosed = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.ALREADY_CLOSE_CHECK, Integer.class, tktNum);

				if (alreadyclosed == 0) {
					
					
					int opened = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.ALREADY_OPEN_CHECK_DT, Integer.class, tktNum);

	                 if (opened == 1) {

					String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UPDATE_CLS_DG_TKT_NEW, new Object[] { closeDt, closeby , tktNum }, String.class);

					if (val != null && !val.isEmpty()) {

						message = tktNum+" Ticket Closed successfully for this Mail subject..";

					}else {
						
						message = tktNum+" Ticket not closed  for this Mail subject..";
					}
	                 }else {
	              	   
	              	   message = " Ticket is in Pending status for this mail subject.The ticket is " + tktNum;
	                 }
	  				

				} else {

					message = "Already Ticket Closed  for this Mail Subject.The ticket is " + tktNum;

				}

             
				
				

			} else {

				message = " Ticket not yet Created & Opened for this Mail subject..";

			}

		}

		catch (Exception e) {
			e.printStackTrace();
			message = "Error in Ticket Close..." + e.getMessage();
		}
		return message;
	}

	@Override
	public synchronized String openTktDG(String openby,String internetmsgid) {

		DangerousGoodsResultBean bean = new DangerousGoodsResultBean();

		String message = "";
		
         LocalDateTime indianDateTime = LocalDateTime.now(java.time.ZoneId.of("Asia/Kolkata"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.ENGLISH);

        String openDt = indianDateTime.format(formatter);

 

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			int getTktexistCount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.Check_exist, Integer.class,internetmsgid);
			
			 
			
 
			if (getTktexistCount != 0) {

				String tktNum = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.get_DG_TKT, (String.class), internetmsgid);

				int checkPend = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.ALREADY_PEN_CHECK, Integer.class, tktNum);

 				
				String checkcurrStatus = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_CURR_STATUS, (String.class), tktNum);


				if (checkPend == 1) {
  
						String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UPDATE_OPEN_DG_TKT_NEW, new Object[] { openDt , openby , tktNum }, String.class);

						if (val != null && !val.isEmpty()) {

							message = "Ticket opened successfully for this Mail subject.The ticket is " + tktNum;
						} else {

							message = "Ticket not yet opened  for this Mail subject.The ticket is " + tktNum;
						}
 
				} else {

					message = "Already Ticket status is  "+checkcurrStatus+"  for this Subject and can't be open again.The ticket is " + tktNum;
				}

			} else {

				bean = TktAutoCreateOnOpenStatus(internetmsgid);

				if (bean.getDgtkNo() != null && !bean.getDgtkNo().isEmpty()) {

					String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UPDATE_OPEN_DG_TKT_NEW, new Object[] { openDt, openby ,bean.getDgtkNo() }, String.class);

					if (val != null && !val.isEmpty()) {

						message = " Ticket opened successfully for this Mail subject.The ticket is " + val;
					} else {

						message = "  Ticket(A) not yet opened for this Mail subject.The ticket is " + val;
					}

				} else {
 					
					int checkAlreadydeleted = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.CHECK_ALREADY_DELETE, Integer.class, internetmsgid);

					if (checkAlreadydeleted == 0) {
						
						message = "There is no matching email found...";
						
					}else {
						
						String tktNum = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.get_DELDG_TKT, (String.class), internetmsgid);
						
						String tktmessage = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_DELETED_DG_TKT, (String.class), tktNum);
						
						message = tktmessage;
						
					}

					
				}

			}

		}

		catch (Exception e) {
			e.printStackTrace();
			message = "Error in Ticket open..." + e.getMessage();
		}
		return message;
	}

	@Override
	public synchronized String deleteTktDG(String internetmsgid, String deleteBy) {
		String message = "";
		
		  LocalDateTime indianDateTime = LocalDateTime.now(java.time.ZoneId.of("Asia/Kolkata"));
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.ENGLISH);

	        String openDt = indianDateTime.format(formatter);
	        String subject = "";
		
		try  {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			 
			int getTktexistCount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.Check_exist, Integer.class, internetmsgid);
			
			
	      if (getTktexistCount != 0) {
				
				String tktNum = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.get_DG_TKT, (String.class), internetmsgid);
				
				int checkPend = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.ALREADY_PEN_CHECK, Integer.class, tktNum);

				String checkcurrStatus = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_CURR_STATUS, (String.class), tktNum);

				
				if (checkPend == 1) {
				
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT from_mail,mail_subject,conversation_id   FROM dangerous_goods where dg_tkt_no  = '"+tktNum+"' ");
 				 
				jdbcTemplate.update(DangerousGoodsQueryUtill.DELETE_TKT, tktNum);
				
				
				 for (Map row : rows) {
					 
					   subject = (String) row.get("mail_subject");
				
				Integer	val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.INSERT_DELETE_LOG,new Object[] {row.get("from_mail"),row.get("mail_subject"),tktNum,deleteBy, openDt,row.get("conversation_id")},
						Integer.class);	
				
				 
				 }
				
				
				message = " Ticket Removed  for this Mail Subject : "+subject+"  from  MARSALINER DG Ticket System...";
				
				}else {
					
					message = "This action can be performed only with Pending tickets...";
	
					
				}
				
			}else {
				
				int checkAlreadydeleted = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.CHECK_ALREADY_DELETE, Integer.class, internetmsgid);

				if (checkAlreadydeleted == 0) {
					
					message = "There  is No Ticket found for this  Mail Subject...";
					
				}else {
					
					String tktNum = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.get_DELDG_TKT, (String.class), internetmsgid);
					
					String tktmessage = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_DELETED_DG_TKT, (String.class), tktNum);
					
					message = tktmessage;
					
				}
 				
				
				 
			}

			

			
		}catch (Exception e) {
			e.printStackTrace();
			message = "Error in Ticket Delete..." + e.getMessage();
		}


		return message;
	}

	@Override
	public boolean deleteTkt(String dNo) {

		boolean issucces = false;
		int value = 0;
		
		LocalDateTime indianDateTime = LocalDateTime.now(java.time.ZoneId.of("Asia/Kolkata"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.ENGLISH);

        String openDt = indianDateTime.format(formatter);
		
		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
 			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList("SELECT from_mail,mail_subject, conversation_id   FROM dangerous_goods where dg_tkt_no  = '"+dNo+"' ");

			
 			value = jdbcTemplate.update(DangerousGoodsQueryUtill.DELETE_TKT, dNo);
  			
			
 
			if (value != 0) {
				
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
 				
				 for (Map row : rows) {
 				
				Integer	val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.INSERT_DELETE_LOG,new Object[] {row.get("from_mail"),row.get("mail_subject"),dNo,userDetails.getUserId(), openDt,row.get("conversation_id")},
						Integer.class);	
				
				 
				 }
				issucces = true;
				
 			}
		} catch (DataAccessException e) {
			e.printStackTrace();
  		}
		return issucces;
	}

	@Override
	public String changeStatus(String updateby, String internetmsgid, String remarks, String actiontype) {

		String message = "";

		LocalDateTime indianDateTime = LocalDateTime.now(java.time.ZoneId.of("Asia/Kolkata"));
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.ENGLISH);

		String updt = indianDateTime.format(formatter);

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			int getTktexistCount = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.Check_exist, Integer.class, internetmsgid);

			if (getTktexistCount != 0) {
				
				String tktNum = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.get_DG_TKT, (String.class), internetmsgid);

				String checkcurrStatus = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_CURR_STATUS, (String.class), tktNum);

				int opened = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.ALREADY_OPEN_CHECK_DT, Integer.class, tktNum);
				


                 if (opened == 1) {
 
 
				if (actiontype.equalsIgnoreCase("APR")) {
					
					if (checkcurrStatus.equalsIgnoreCase("Opened") || checkcurrStatus.equalsIgnoreCase("Follow-up")) {

						String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill. UPDATE_STATUS_APR, new Object[] { "Approved", updt, updateby, remarks, tktNum },
								String.class);

						if (val != null && !val.isEmpty()) {

							message = tktNum + " Ticket was Approved Successfully...";
						}

					} else {

						message = "Currently  ticket " + tktNum + " status is " + checkcurrStatus + " and not Valid for Approval...";
					}

				} else if (actiontype.equalsIgnoreCase("FUP")) {

					if (checkcurrStatus.equalsIgnoreCase("Opened") || checkcurrStatus.equalsIgnoreCase("Approval Received")) {

						String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UPDATE_STATUS_FUP, new Object[] { "Follow", updt, updateby, remarks, tktNum }, String.class);

						if (val != null && !val.isEmpty()) {

							message = tktNum + " Ticket updated successfully with the status 'follow-up'";
						}

					} else {
						message = "Currently  ticket " + tktNum + " status is " + checkcurrStatus + " and not Valid for Follow Up...";
					}

				} else if (actiontype.equalsIgnoreCase("RJT")) {

					if (checkcurrStatus.equalsIgnoreCase("Opened") || checkcurrStatus.equalsIgnoreCase("Follow-up")) {

						String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UPDATE_STATUS_RJT, new Object[] { "Rejected", updt, updateby, remarks, tktNum },
								String.class);

						if (val != null && !val.isEmpty()) {

							message = tktNum + " Ticket was Rejected Successfully...";
						}

					} else {
						message = "Currently  ticket  " + tktNum + " status is " + checkcurrStatus + " and not Valid for Rejection...";
					}
				} else if (actiontype.equalsIgnoreCase("REOP")) {
					
					if (checkcurrStatus.equalsIgnoreCase("Follow-up")) {
 						
						String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UPDATE_OPEN_DG_TKT_NEW, new Object[] { updt , updateby , tktNum }, String.class);
						
						if (val != null && !val.isEmpty()) {

							message =  tktNum + " Ticket was Re-Opened Successfully...";
						}  
 						
					}else {
						
						message = "Currently  ticket  " + tktNum + " status is " + checkcurrStatus + " and not Valid for Re-Open...";
						
					}
					
					
				} else if (actiontype.equalsIgnoreCase("POA")) {

					if (checkcurrStatus.equalsIgnoreCase("Opened")) {

						String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UPDATE_STATUS_POA, new Object[] { "Pending Approval", updt, updateby, remarks, tktNum },
								String.class);

						if (val != null && !val.isEmpty()) {

							message = "Ticket - " + tktNum + ", Request for Commercial Team has been done Successfully...";
						}

					} else {
						message = "Currently  ticket  " + tktNum + " status is " + checkcurrStatus + " and not Valid for making a request to Commercial Team...";
					}
				} else if (actiontype.equalsIgnoreCase("OAR")) {

					if (checkcurrStatus.equalsIgnoreCase("Pending Approval")) {

						String val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.UPDATE_STATUS_OAR, new Object[] { "Approval Received", updt, updateby, remarks, tktNum },
								String.class);

						if (val != null && !val.isEmpty()) {

							message = "Ticket - " + tktNum + ", Approval from Commercial Team has been done Successfully...";
						}

					} else {
						message = "Currently  ticket  " + tktNum + " status is " + checkcurrStatus + " and not Valid for providing the status as Approved from Commercial Team...";
					}
				}
				
				else {

					message = "Passing action is not Valid.Please  contact support team...";
				}
				
                 }else {
                	 
						message = "Currently  ticket  " + tktNum + " status is " + checkcurrStatus + " and not Valid for the choosen action";
                	 
                 }

			} else {
				message = " Ticket not yet Created & Opened for this Mail subject..";

			}

		} catch (Exception e) {
			e.printStackTrace();
 			message = "Error in "+actiontype+": "+e.getMessage();
		}

		return message;
	}

	@Override
	public DGstatisticsBean dgstatscnt(DGstatisticsBean objRequestBean) {
		
		DGstatisticsBean bean =  new  DGstatisticsBean();

try {
	
	   String year =  objRequestBean.getYear();
	
	if (objRequestBean.getYear().equals("ALL")) {
		
		objRequestBean.setYear("");
	}
	
	JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	
	 Double mailpertkt = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_PERTKT, new Object[] {objRequestBean.getYear(),objRequestBean.getMonth() }, Double.class);
     bean.setMailpertkt(mailpertkt);
	
	 Integer avgMailperMonth = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_AVG_MAIL, new Object[] {objRequestBean.getYear(),objRequestBean.getMonth() }, Integer.class);
	 bean.setAvgMailperMonth(avgMailperMonth);
	
	Map row = jdbcTemplate.queryForMap(DangerousGoodsQueryUtill.GET_DG_CNTS, new Object[] {objRequestBean.getYear(),objRequestBean.getMonth()});
	bean.setAprcnt((Integer) row.get("aprcnt"));
	bean.setOpencnt((Integer) row.get("opencnt"));
	bean.setPendcnt((Integer) row.get("pendcnt"));
	bean.setRejcnt(((Integer) row.get("rejcnt")));
	bean.setTot((Integer) row.get("tot"));
	bean.setFolupcnt((Integer) row.get("folupcnt"));
	bean.setAutocloseCnt((Integer) row.get("autocloseCnt"));
	bean.setPoacnt(Integer.parseInt(row.get("poacnt").toString()));
	bean.setOarcnt(Integer.parseInt(row.get("oarcnt").toString()));
	bean.setSplAvgTAT(row.get("splavgtat").toString());
	
	bean.setYear(year);
}catch (Exception e) {
e.printStackTrace();

}
		return bean;
	}

	@Override
	public DangerousGoodsResultBean getDgPieforAprRejStats(DGstatisticsBean objRequestBean) {
		
		DangerousGoodsResultBean bean =  new  DangerousGoodsResultBean();
		List<DGstatisticsBean> obj = new ArrayList<>();
		List<DGstatisticsBean> objtat = new ArrayList<>();

		try {
			

			   String year =  objRequestBean.getYear();
			   
			if (objRequestBean.getYear().equals("ALL")) {
				
				objRequestBean.setYear("");
			}
			
			  if (objRequestBean.getMonth().equals("null") || objRequestBean.getMonth().equals(null)) {
				  objRequestBean.setMonth("");				  
			  }
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			obj = jdbcTemplate.query(DangerousGoodsQueryUtill.GET_APR_REJ,
 					new BeanPropertyRowMapper<>(DGstatisticsBean.class),objRequestBean.getYear(),objRequestBean.getMonth());
			
			objtat = jdbcTemplate.query(DangerousGoodsQueryUtill.GET_AVG_TAT_PERUSR,
 					new BeanPropertyRowMapper<>(DGstatisticsBean.class),objRequestBean.getYear(),objRequestBean.getMonth());
			
			
			bean.setApr_reject_list(obj);
			bean.setAvgtatperUsr(objtat);
			
			System.out.println("select * from  get_dg_avg('"+objRequestBean.getYear()+"','"+objRequestBean.getMonth()+"')");
			System.out.println("select * from  get_dg_avg_test('"+objRequestBean.getYear()+"','"+objRequestBean.getMonth()+"')");		

			
			String avgtat = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_AVG_TAT, new Object[] {objRequestBean.getYear(),objRequestBean.getMonth() }, String.class);
			Integer exceed = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.GET_EXCEED_24, new Object[] {objRequestBean.getYear(),objRequestBean.getMonth() }, Integer.class);
			bean.setAvgtat(avgtat);
			bean.setNoofexceed24(exceed);
			 
	
}catch (Exception e) {
e.printStackTrace();
}
		return bean;
	}

	@Override
	public DangerousGoodsResultBean getCountDetails(String status,String month,String year) {
		DangerousGoodsResultBean bean =  new  DangerousGoodsResultBean();

		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			List<DangerousGoodsTktBean> obj = new ArrayList<>();
			
	  if (year.equals("ALL")) {
				
		year = "";
			}
	  
	  if (month.equals("null") || month.equals(null)) {
		  month = "";
		  
	  }
			
			obj = jdbcTemplate.query(DangerousGoodsQueryUtill.GET_COUNT_DETAILS,
 					new BeanPropertyRowMapper<>(DangerousGoodsTktBean.class),year,month,status);
			
			bean.setCountList(obj);
			
		}catch (Exception e) {
              e.printStackTrace();
		}
 		return bean;
	}

	@Override
	public DangerousGoodsResultBean updateRemarks(DangerousGoodsTktBean dgBean) {
		
		DangerousGoodsResultBean bean =  new  DangerousGoodsResultBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try  {
 			LocalDateTime indianDateTime = LocalDateTime.now(java.time.ZoneId.of("Asia/Kolkata"));
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.ENGLISH);

			String updt = indianDateTime.format(formatter);
			
			
			if (dgBean.getFollowupRemarks() !=  null && !dgBean.getFollowupRemarks().isEmpty()) {
				
				Integer	val = jdbcTemplate.queryForObject(DangerousGoodsQueryUtill.INSERT_FOLLOW_UP_REMARKS,new Object[] {dgBean.getDgTktNo(),userDetails.getEmail(),updt,dgBean.getFollowupRemarks()},
						Integer.class);	
				
				bean.setSuccess(true);
			}
		  
			
		}catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);

		}
 		return bean;
	}

	@Override
	public DangerousGoodsResultBean getFollowDetails(String tkt) {
		DangerousGoodsResultBean bean =  new  DangerousGoodsResultBean();

		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			List<DangerousGoodsTktBean> obj = new ArrayList<>();
	 
			
			obj = jdbcTemplate.query(DangerousGoodsQueryUtill.GET_FOLLOW_DETAILS,
 					new BeanPropertyRowMapper<>(DangerousGoodsTktBean.class),tkt);
			
			bean.setFollowDetails(obj);
			
		}catch (Exception e) {
              e.printStackTrace();
		}
 		return bean;
	}

	@Override
	public DangerousGoodsResultBean getDGstatsLineGraph(DGstatisticsBean objRequestBean) {
		DangerousGoodsResultBean bean =  new  DangerousGoodsResultBean();

		try {
			
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			List<DGstatisticsBean> obj = new ArrayList<>();
			
			List<DGstatisticsBean> obj1 = new ArrayList<>();
			
			String year ="";
			
			if (objRequestBean.getYear().equalsIgnoreCase("ALL")) {
				
				year = "";
			}else {
				
				year = objRequestBean.getYear();
				
			}
	 
			
			obj = jdbcTemplate.query(DangerousGoodsQueryUtill.GET_DG_LINEGRPH,
 					new BeanPropertyRowMapper<>(DGstatisticsBean.class),year,objRequestBean.getMonth());
			
			obj1 = jdbcTemplate.query(DangerousGoodsQueryUtill.GET_DG_LINEGRPH_USRS,
 					new BeanPropertyRowMapper<>(DGstatisticsBean.class),year,objRequestBean.getMonth(),objRequestBean.getUser());
			
			bean.setDgSatsLineGrp(obj);
			
			bean.setDgSatsUserGrp(obj1);
 			
			
		}catch (Exception e) {
              e.printStackTrace();
		}
 		return bean;
	}

	@Override
	public List<SelectivityBean> getDgUsersList() {
		List<SelectivityBean> userlist = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
			userlist = jdbcTemplate.query(DangerousGoodsQueryUtill.GET_DG_USERS, new BeanPropertyRowMapper<>(SelectivityBean.class));
	 

		} catch (DataAccessException e) {
		 e.printStackTrace();
		}
		return userlist;

	}

	

	
	
	

}
