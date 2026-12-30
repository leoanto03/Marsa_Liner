package com.feedertech.operation.report.transcontainerCost;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class TransContainerCostDAOImpl implements TransContainerCostDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TransContainerCostDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Override
	public List<CommonUtilityBean> getVessel() {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransContainerCostQueryUtil.GET_VESSEL);

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("vessel_code"));
				bean.setText((String) row.get("vessel_name"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getVoyage(String vessel) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransContainerCostQueryUtil.GET_VOYAGE, new Object[] { vessel });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<CommonUtilityBean> getVoyagePort(String voyage) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransContainerCostQueryUtil.GET_PORT, new Object[] { voyage });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("portdetails"));
				bean.setText((String) row.get("portdetails"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}
	
	@Override
	public List<CommonUtilityBean> getVoyagePortIso(String voyage) {
		List<CommonUtilityBean> lCommonUtilityBean = new ArrayList<CommonUtilityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransContainerCostQueryUtil.GET_PORT_ISOCODE, new Object[] {  });

			for (Map row : rows) {
				CommonUtilityBean bean = new CommonUtilityBean();
				bean.setId((String) row.get("portisocode"));
				bean.setText((String) row.get("portisocode"));

				lCommonUtilityBean.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return lCommonUtilityBean;
	}

	@Override
	public List<TransContainerCostBean> getData(TransContainerCostBean bean) {
		List<TransContainerCostBean> list = new ArrayList<TransContainerCostBean>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();
			String customer = bean.getCustomer();
			String port = bean.getPort();
			String containerNo = bean.getContainerNo();
			String wherecond = "";
			String loading = "";
			if (!checkNullValue(vessel).equals("")) {

				loading = loading + " AND BOOKING_REQUEST_HEADER.VOYAGE_NO like '" + vessel + "%'";
			}
			if (!checkNullValue(voyage).equals("")) {

				loading = loading + " AND BOOKING_REQUEST_HEADER.VOYAGE_NO ='" + voyage + "'";
			}

			if (!checkNullValue(port).equals("")) {

				String[] pol = port.split("-");
				// String polcode =
				// jdbcTemplate.queryForObject(TransContainerCostQueryUtil.GET_PORT_CODE,
				// new Object[] { pol[1] }, String.class);

				// loading = loading + " AND  BOOKING_REQUEST_DETAIL.POD ='" +
				// polcode + "'";

				wherecond = wherecond + " AND  POD ='" + pol[1] + "'";
			}
			if (!checkNullValue(customer).equals("")) {

				loading = loading + " AND BOOKING_REQUEST_DETAIL.MLO ='" + customer + "'";
			}
			if (!checkNullValue(containerNo).equals("")) {

				wherecond = wherecond + " AND CONTAINER_NO ='" + containerNo + "'";
			}

			int count = 0;
			System.out.println(TransContainerCostQueryUtil.GET_LOADING_DATA + loading);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransContainerCostQueryUtil.GET_LOADING_DATA + loading, new Object[] {});

			for (Map row : rows) {
				List<Map<String, Object>> srows = jdbcTemplate.queryForList(
						TransContainerCostQueryUtil.GET_CONTAINER_DATA + wherecond + " order by container_no ",
						new Object[] { row.get("assignvoyage"), row.get("polIso"), row.get("fpod"), row.get("podIso"), row.get("mlo"),
								String.valueOf(row.get("POLSEQ")).trim(), row.get("assignvoyage"), row.get("polIso"), row.get("fpod"),
								row.get("podIso"), row.get("mlo"), String.valueOf(row.get("POLSEQ")).trim() });

				for (Map<String, Object> sdrow : srows) {

					TransContainerCostBean sbean = new TransContainerCostBean();
					sbean.setChecked(false);
					sbean.setRotation(checkNullValue(String.valueOf(row.get("Rotation"))));
					sbean.setAccount(checkNullValue(String.valueOf(sdrow.get("account"))).isEmpty() ? "Customer" : String.valueOf(sdrow
							.get("account")));
					sbean.setLoadingId(checkNullValue(String.valueOf(row.get("LOADING_ID"))));

					sbean.setApproveby(checkNullValue(String.valueOf(sdrow.get("approved_by"))).isEmpty() ? "N" : "Y");
					sbean.setSlotCode(checkNullValue(String.valueOf(sdrow.get("SLOT"))));
					sbean.setSlotName(checkNullValue(String.valueOf(sdrow.get("SLOT_SHORT_NAME"))));
					sbean.setContainerNo(checkNullValue(String.valueOf(sdrow.get("CONTAINER_NO"))));
					sbean.setStack(checkNullValue(String.valueOf(sdrow.get("STACK_TYPE"))));
					sbean.setPod(checkNullValue(String.valueOf(sdrow.get("POD"))));
					sbean.setPol(checkNullValue(String.valueOf(sdrow.get("POL"))));
					sbean.setFpod(checkNullValue(String.valueOf(sdrow.get("FPOD"))));
					sbean.setPolseq(checkNullValue(String.valueOf(sdrow.get("POL_SEQ"))));
					sbean.setCustomer(checkNullValue(String.valueOf(sdrow.get("MLO_SHORT_NAME"))));
					sbean.setCustomerCode(checkNullValue(String.valueOf(sdrow.get("MLO_CODE"))));
					sbean.setVoyage(checkNullValue(String.valueOf(sdrow.get("VOYAGE_NO"))));
					sbean.setStorage(Double.parseDouble(checkNullInteger(String.valueOf(sdrow.get("Storage_CHARGES")))));
					sbean.setDeletion(Double.parseDouble(checkNullInteger(String.valueOf(sdrow.get("DELETION_CHARGES")))));
					sbean.setRenomination(Double.parseDouble(checkNullInteger(String.valueOf(sdrow.get("renomination")))));
					sbean.setTotalbc(Double.parseDouble(checkNullInteger(String.valueOf(sdrow.get("total_bc")))));
					sbean.setTotaltc(Double.parseDouble(checkNullInteger(String.valueOf(sdrow.get("total_tc")))));
					sbean.setExrate(Double.parseDouble(checkNullInteger(String.valueOf(sdrow.get("ex_rate")))));
					sbean.setOthers(checkNullInteger(String.valueOf(sdrow.get("OTHER_CHARGES"))));
					sbean.setItt(Double.parseDouble(checkNullInteger(String.valueOf(sdrow.get("itt")))));
					sbean.setRemarks(checkNullValue(String.valueOf(sdrow.get("remarks"))));
					sbean.setCurrency(checkNullValue(String.valueOf(sdrow.get("currency"))));
					sbean.setInvoice(checkNullValue(String.valueOf(sdrow.get("invoice_no"))));

					if (sbean.getExrate() == 0.0) {
						sbean.setExrate(3.67);
					}

					if (sbean.getCurrency().isEmpty()) {
						sbean.setCurrency("AED");
					}
					list.add(sbean);

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public boolean insertData(List<TransContainerCostBean> list) {
		boolean result = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			for (TransContainerCostBean sbean : list) {

				String slotcode = checkNullValue(sbean.getSlotCode());
				String slotname = checkNullValue(sbean.getSlotName());
				String containerno = checkNullValue(sbean.getContainerNo());
				String stack = checkNullValue(sbean.getStack());
				String pod = checkNullValue(sbean.getPod());
				String pol = checkNullValue(sbean.getPol());
				String fpod = checkNullValue(sbean.getFpod());
				String polseq = checkNullValue(sbean.getPolseq());
				String customer = checkNullValue(sbean.getCustomer());
				String customercode = checkNullValue(sbean.getCustomerCode());
				String voyage = checkNullValue(sbean.getVoyage());
				double storage = sbean.getStorage();
				double totalbc = sbean.getTotalbc();
				double totaltc = sbean.getTotaltc();
				double exrate = sbean.getExrate();
				double deletion = sbean.getDeletion();
				double renomination = sbean.getRenomination();
				double itt = sbean.getItt();
				String account = sbean.getAccount();
				String currency = sbean.getCurrency();
				String remarks = sbean.getRemarks();
				String rotaion = sbean.getRotation();
				double others = Double.parseDouble(sbean.getOthers());
				String invoice = sbean.getInvoice();
				String loadingId=sbean.getLoadingId();

				String approveby = sbean.getApproveby();

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				if (approveby.equals("N")) {
					jdbcTemplate.update(TransContainerCostQueryUtil.DELETE_CONTAINER_DATA, new Object[] { voyage, pol, pod, fpod, polseq,
							customercode, stack, slotcode, containerno, account,loadingId });
					jdbcTemplate.update(TransContainerCostQueryUtil.INSERT_CONTAINER_DATA, new Object[] { rotaion, voyage, pol, pod, fpod, polseq,
							customercode, stack, slotcode, account, currency, renomination, itt, remarks, containerno, storage, deletion, others,
							totalbc, totaltc, exrate, userId, invoice,loadingId });
				}

			}

			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public boolean approveData(List<TransContainerCostBean> list) {
		boolean result = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {

			for (TransContainerCostBean sbean : list) {

				String slotcode = checkNullValue(sbean.getSlotCode());
				String slotname = checkNullValue(sbean.getSlotName());
				String containerno = checkNullValue(sbean.getContainerNo());
				String stack = checkNullValue(sbean.getStack());
				String pod = checkNullValue(sbean.getPod());
				String pol = checkNullValue(sbean.getPol());
				String fpod = checkNullValue(sbean.getFpod());
				String polseq = checkNullValue(sbean.getPolseq());
				String customer = checkNullValue(sbean.getCustomer());
				String customercode = checkNullValue(sbean.getCustomerCode());
				String voyage = checkNullValue(sbean.getVoyage());
				double storage = sbean.getStorage();
				double totalbc = sbean.getTotalbc();
				double totaltc = sbean.getTotaltc();
				double exrate = sbean.getExrate();
				double deletion = sbean.getDeletion();
				double renomination = sbean.getRenomination();
				double itt = sbean.getItt();
				String account = sbean.getAccount();
				String currency = sbean.getCurrency();
				String remarks = sbean.getRemarks();
				String rotaion = sbean.getRotation();
				String others = sbean.getOthers();

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();

				jdbcTemplate.update(TransContainerCostQueryUtil.UPDATE_CONTAINER_DATA, new Object[] { userId, voyage, pol, pod, fpod, polseq,
						customercode, stack, slotcode, containerno, account });

			}

			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	private String checkNullInteger(String value) {

		String t = "0.00";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "0.00";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

}
