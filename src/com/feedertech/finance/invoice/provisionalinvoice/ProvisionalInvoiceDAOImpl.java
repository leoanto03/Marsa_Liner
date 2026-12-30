package com.feedertech.finance.invoice.provisionalinvoice;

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

import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.master.user.UserDetail;

@Repository
public class ProvisionalInvoiceDAOImpl implements ProvisionalInvoiceDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ProvisionalInvoiceDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<ProvisionalInvoiceBean> getProvisionalInvoiceList(int limit, int offset, String formCode, String userId) {
		List<ProvisionalInvoiceBean> lProvisionalInvoiceList = new ArrayList<ProvisionalInvoiceBean>();
		try {
			lProvisionalInvoiceList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GET_PROVISIONAL_INVOICE_LIST, new Object[] { formCode, userId },
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getGeneralInvoiceList", e);
		}
		return lProvisionalInvoiceList;
	}

	@Override
	public List<ProvisionalInvoiceBean> getMloMaster(String sCustomerCode, String sPol) {
		List<ProvisionalInvoiceBean> lMLOList = new ArrayList<ProvisionalInvoiceBean>();
		try {
			if(sPol != null && !sPol.isEmpty()){
				lMLOList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETMLOLISTBYPOL, new Object[] { sCustomerCode,sPol },
						new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));
			}else{
				lMLOList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETMLOLIST, new Object[] { sCustomerCode },
						new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));
			}
			

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in MLO LIST", e);
		}
		return lMLOList;
	}

	@Override
	public List<ProvisionalInvoiceBean> getCompanyList() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<ProvisionalInvoiceBean> lCompanyList = new ArrayList<ProvisionalInvoiceBean>();
		try {
			lCompanyList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETCOMPANYUSERLIST, new Object[] { userId },
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lCompanyList;
	}

	@Override
	public String getCompanyCurrency(String sCompanyCode) {
		String sCompanyCurrency = "";
		try {
			sCompanyCurrency = jdbcTemplate.queryForObject(ProvisionalInvoiceQueryUtil.GET_COMPANY_CURRENCY, new Object[] { sCompanyCode }, String.class);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}

		return sCompanyCurrency;
	}

	@Override
	public List<ProvisionalInvoiceBean> getCustomerList() {
		List<ProvisionalInvoiceBean> lCustomerList = new ArrayList<ProvisionalInvoiceBean>();
		try {
			lCustomerList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETCUSTOMERLIST,
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lCustomerList;
	}

	@Override
	public List<ProvisionalInvoiceBean> getVesselList() {
		List<ProvisionalInvoiceBean> lVoyageVesselList = new ArrayList<ProvisionalInvoiceBean>();
		try {
			lVoyageVesselList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETVESSELLIST,
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Customer LIST", e);
		}
		return lVoyageVesselList;
	}

	@Override
	public List<ProvisionalInvoiceBean> getVoyageList(String vesselCode) {
		List<ProvisionalInvoiceBean> lvesselList = new ArrayList<ProvisionalInvoiceBean>();
		try {
			lvesselList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETVOYAGELIST, new Object[] { vesselCode },
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lvesselList;
	}

	@Override
	public List<ProvisionalInvoiceBean> getBlList(String sVoyageCode, String sPol, String sCustomer) {

		List<ProvisionalInvoiceBean> lBlList = new ArrayList<ProvisionalInvoiceBean>();
		try {
			lBlList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETBLLIST, new Object[] { sVoyageCode,sPol,sCustomer },
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

			getExchangeRate(lBlList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lBlList;

	}

	private void getExchangeRate(List<ProvisionalInvoiceBean> lBlList) {

		for (int i = 0; i < lBlList.size(); i++) {
			ProvisionalInvoiceBean objProvisionalInvoiceBean = lBlList.get(i);
			lBlList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETEXCHANGERATE,
					new Object[] { objProvisionalInvoiceBean.getSailingDate(), objProvisionalInvoiceBean.getMloCode() },
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

		}
	}

	@Override
	public List<ProvisionalInvoiceBean> getportList(String sVoyageCode) {
		List<ProvisionalInvoiceBean> lPortList = new ArrayList<ProvisionalInvoiceBean>();
		try {
			lPortList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETPORTLIST, new Object[] { sVoyageCode },
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lPortList;
	}

	@Override
	public List<ProvisionalInvoiceBean> getAccountHeadList() {
		List<ProvisionalInvoiceBean> lAccountHeadList = new ArrayList<ProvisionalInvoiceBean>();
		try {
			lAccountHeadList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GETACCOUNTHEADLIST,
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Port LIST", e);
		}
		return lAccountHeadList;
	}

	@Override
	public boolean saveProvisionalInvoice(ProvisionalInvoiceBean objProvisionalInvoiceBean) {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String sLocation = getLocationForProvisionalInvoice(objProvisionalInvoiceBean.getCompanyCode());
		String sInvoiceNo = generateProvisionalInvoiceNo(sLocation);
		objProvisionalInvoiceBean.setInvoiceNo(sInvoiceNo);
		if ("True".equalsIgnoreCase(objProvisionalInvoiceBean.getBlRelated())) {
			objProvisionalInvoiceBean.setBlRelated("Y");
		}

		else {
			objProvisionalInvoiceBean.setBlRelated("N");
		}
		jdbcTemplate.update(ProvisionalInvoiceQueryUtil.SAVE_PROVISIONAL_INVOICE_HDR,
				new Object[] { objProvisionalInvoiceBean.getInvoiceNo(), objProvisionalInvoiceBean.getInvoiceDate(), objProvisionalInvoiceBean.getBlRelated(),
						objProvisionalInvoiceBean.getCustomerName(), objProvisionalInvoiceBean.getSubject(), objProvisionalInvoiceBean.getCurrencyCode(),
						Double.parseDouble(objProvisionalInvoiceBean.getExchangeRate()), objProvisionalInvoiceBean.getVoyage(),
						objProvisionalInvoiceBean.getServiceName(), objProvisionalInvoiceBean.getUnit20(), objProvisionalInvoiceBean.getUnit40(),
						objProvisionalInvoiceBean.getTotalBCamount(), objProvisionalInvoiceBean.getTotalTCamount(), objProvisionalInvoiceBean.getMloName(),
						objProvisionalInvoiceBean.getVesselName(), objProvisionalInvoiceBean.getPol(), objProvisionalInvoiceBean.getPod(),
						objProvisionalInvoiceBean.getCompanyCode(), objProvisionalInvoiceBean.getBl(), userId, AccountsConstants.TRADE_DEBTORS_AH,
						AccountsConstants.TRADE_DEBTORS_SG });

		if ((objProvisionalInvoiceBean.getBlRelated() == "Y") && (objProvisionalInvoiceBean.getBl() != null)) {
			if (objProvisionalInvoiceBean.getBl().length() > 0) {

				try {
					jdbcTemplate.update(ProvisionalInvoiceQueryUtil.ADDBL,
							new Object[] { objProvisionalInvoiceBean.getInvoiceNo(), objProvisionalInvoiceBean.getBl() });
				} catch (DataAccessException sqle) {
					throw sqle;

				}
			}
		}

		isSuccess = saveProvisionalInvoiceDetails(sInvoiceNo, objProvisionalInvoiceBean.getPriDtl());
		return isSuccess;
	}

	private String getLocationForProvisionalInvoice(String companyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvisionalInvoiceQueryUtil.GET_GENERAL_INV_LOCATION, new Object[] { companyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}

	private String generateProvisionalInvoiceNo(String sLocation) {

		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm, sGITermLength;
		if (sLocation.equalsIgnoreCase("DU")) {
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm = "DPRI" + sCurrentYear;
			sGITermLength = String.valueOf(sGITerm.length() + 1);

		} else {
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm = sLocation + "PRI" + sCurrentYear;
			sGITermLength = String.valueOf(sGITerm.length() + 1);
		}
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvisionalInvoiceQueryUtil.GET_PROVISIONAL_INVOICE_NO,
				new Object[] { sGITerm, sGITermLength, sGITermLength, sGITermLength, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}

		return sInvoiceNo;
	}

	private boolean saveProvisionalInvoiceDetails(String sInvoiceNo, List<ProvisionalInvoiceDetailBean> alDetailList) {
		boolean isSuccess = false;
		try {
			int slNo = 1;
			for (ProvisionalInvoiceDetailBean objProvisionalInvoiceDetailBean : alDetailList) {
				System.out.println("vessel:::::"+objProvisionalInvoiceDetailBean.getVesselCode());
				System.out.println("voyage:::::"+objProvisionalInvoiceDetailBean.getVoyageCode());
				System.out.println("service:::::"+objProvisionalInvoiceDetailBean.getSectorCode());
				int iGiDtl = jdbcTemplate.update(ProvisionalInvoiceQueryUtil.SAVE_PROVISIONAL_INVOICE_DTL,
						new Object[] { sInvoiceNo, slNo, objProvisionalInvoiceDetailBean.getAccountHead(), objProvisionalInvoiceDetailBean.getNarration(),
								objProvisionalInvoiceDetailBean.getBcAmount(), objProvisionalInvoiceDetailBean.getTcAmount(),
								objProvisionalInvoiceDetailBean.getSubAccountCode(), objProvisionalInvoiceDetailBean.getVesselCode(),
								objProvisionalInvoiceDetailBean.getSectorCode(), objProvisionalInvoiceDetailBean.getVoyageCode(),
								objProvisionalInvoiceDetailBean.getEmployeeCode(), objProvisionalInvoiceDetailBean.getPortCode(),
								objProvisionalInvoiceDetailBean.getPortSequence(), objProvisionalInvoiceDetailBean.getDepartmentCode(),
								objProvisionalInvoiceDetailBean.getAgentCode(), objProvisionalInvoiceDetailBean.getCountryCode(),
								objProvisionalInvoiceDetailBean.getCustomerCode(), objProvisionalInvoiceDetailBean.getSupplierCode(),
								objProvisionalInvoiceDetailBean.getDesignationCode(), objProvisionalInvoiceDetailBean.getCostCenter(),
								objProvisionalInvoiceDetailBean.getCompanyCode(), objProvisionalInvoiceDetailBean.getQuantityGO(),
								objProvisionalInvoiceDetailBean.getQuantityFO()

				});
				if (iGiDtl > 0)
					isSuccess = true;
				else
					isSuccess = false;
				slNo++;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}

	@Override
	public ProvisionalInvoiceBean edit(String provisionalInvoiceNo) {

		ProvisionalInvoiceBean objProvisionalInvoiceBeanBean = null;
		try {
			objProvisionalInvoiceBeanBean = new ProvisionalInvoiceBean();

			objProvisionalInvoiceBeanBean = jdbcTemplate.queryForObject(ProvisionalInvoiceQueryUtil.EDITGENERALINVOICE, new Object[] { provisionalInvoiceNo },
					new BeanPropertyRowMapper<ProvisionalInvoiceBean>(ProvisionalInvoiceBean.class));

			objProvisionalInvoiceBeanBean.setbLlist(getBlList(objProvisionalInvoiceBeanBean.getVoyage(),objProvisionalInvoiceBeanBean.getPol(),objProvisionalInvoiceBeanBean.getCustomerName()));
			objProvisionalInvoiceBeanBean.setCustomerList(getCustomerList());
			objProvisionalInvoiceBeanBean.setVesselList(getVesselList());
			objProvisionalInvoiceBeanBean.setVoyageList(getVoyageList(objProvisionalInvoiceBeanBean.getVesselCode()));
			objProvisionalInvoiceBeanBean.setMloList(getMloMaster(objProvisionalInvoiceBeanBean.getCustomerName(),objProvisionalInvoiceBeanBean.getPol()));
			objProvisionalInvoiceBeanBean.setPortList(getportList(objProvisionalInvoiceBeanBean.getVoyage()));
			getBlDetail(objProvisionalInvoiceBeanBean);
			objProvisionalInvoiceBeanBean = getProvisionalInvoiceDetailList(objProvisionalInvoiceBeanBean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit data GI", e);
		}

		return objProvisionalInvoiceBeanBean;

	}

	private ProvisionalInvoiceBean getProvisionalInvoiceDetailList(ProvisionalInvoiceBean objProvisionalInvoiceBeanBean) {
		List<ProvisionalInvoiceDetailBean> lProvisionInvoiceDetList = new ArrayList<ProvisionalInvoiceDetailBean>();
		lProvisionInvoiceDetList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.getGeneralInvoiceDetailList,
				new Object[] { objProvisionalInvoiceBeanBean.getInvoiceNo() },
				new BeanPropertyRowMapper<ProvisionalInvoiceDetailBean>(ProvisionalInvoiceDetailBean.class));

		objProvisionalInvoiceBeanBean.setPriDtl(lProvisionInvoiceDetList);

		return objProvisionalInvoiceBeanBean;
	}

	private void getBlDetail(ProvisionalInvoiceBean objProvisionalInvoiceBeanBean) {
		if (objProvisionalInvoiceBeanBean.getBlRelated().equalsIgnoreCase("Y")) {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProvisionalInvoiceQueryUtil.VIEWUPDATEBL,
					new Object[] { objProvisionalInvoiceBeanBean.getInvoiceNo() });

			for (Map row : rows) {
				objProvisionalInvoiceBeanBean.setBl(row.get("bl_no").toString());
			}

		}

	}

	@Override
	public boolean deletePRIData(String provisionInvoiceNo) {
		boolean isSuccess = false;
		try {
			jdbcTemplate.update(ProvisionalInvoiceQueryUtil.DELETE_PROVISIONAL_INVOICE_DTL, new Object[] { provisionInvoiceNo });
			jdbcTemplate.update(ProvisionalInvoiceQueryUtil.DELETE_PROVISIONAL_INVOICE_BL, new Object[] { provisionInvoiceNo });
			int iGIHdr = jdbcTemplate.update(ProvisionalInvoiceQueryUtil.DELETE_PROVISIONAL_INVOICE_HDR, new Object[] { provisionInvoiceNo });
			if (iGIHdr > 0)
				isSuccess = true;
			else
				isSuccess = false;

		} catch (DataAccessException e) {
			//LOGGER.error("ERROR IN DELETE GENERAL INVOICE", e);
		}
		return isSuccess;
	}

	@Override
	public ProvisionalInvoiceBean fetchDetailList(String sBlno) {
		ProvisionalInvoiceBean objProvisionInvoiceBean = new ProvisionalInvoiceBean();
		List<ProvisionalInvoiceDetailBean> lProvisionInvoiceDetList = new ArrayList<ProvisionalInvoiceDetailBean>();
		lProvisionInvoiceDetList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.getDetailListFromSingleInv,
				new Object[] { sBlno },
				new BeanPropertyRowMapper<ProvisionalInvoiceDetailBean>(ProvisionalInvoiceDetailBean.class));

		objProvisionInvoiceBean.setPriDtl(lProvisionInvoiceDetList);

		return objProvisionInvoiceBean;
	}

	@Override
	public boolean updateProvisionalInvoice(ProvisionalInvoiceBean objProvisionalInvoiceBean) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public PrintProvisionalInvoiceBean getProvisionalInvoiceForView(String invoiceNo) {
		PrintProvisionalInvoiceBean objProvInvoiceBean = null;
		List<ProvisionalInvoiceDetailBean> lPRIDetList = new ArrayList<ProvisionalInvoiceDetailBean>();
		try {
			objProvInvoiceBean = new PrintProvisionalInvoiceBean();

			objProvInvoiceBean = jdbcTemplate.queryForObject(ProvisionalInvoiceQueryUtil.GET_PROVISIONAL_INVOICE_HDR_VIEW, new Object[] { invoiceNo },
					new BeanPropertyRowMapper<PrintProvisionalInvoiceBean>(PrintProvisionalInvoiceBean.class));

			lPRIDetList = jdbcTemplate.query(ProvisionalInvoiceQueryUtil.GET_PROVISIONAL_INVOICE_DTL_VIEW,
					new Object[] { objProvInvoiceBean.getInvoiceNo() },
					new BeanPropertyRowMapper<ProvisionalInvoiceDetailBean>(ProvisionalInvoiceDetailBean.class));

			objProvInvoiceBean.setPriDtl(lPRIDetList);

			objProvInvoiceBean.setTotalTCAmountInWords(CommonUtil.currencyInWords(objProvInvoiceBean.getTotalTCamount(), "(TC Amount - ("+objProvInvoiceBean.getCurrencyName()+")"));
			objProvInvoiceBean.setTotalBCAmountInWords(CommonUtil.currencyInWords(objProvInvoiceBean.getTotalBCamount(), "(BC Amount - ("+objProvInvoiceBean.getCompanyCurrency()+")"));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in view data GI:::", e);
		}
		return objProvInvoiceBean;
	}
	

}
