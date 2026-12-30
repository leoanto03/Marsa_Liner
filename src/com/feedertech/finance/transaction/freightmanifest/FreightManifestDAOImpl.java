package com.feedertech.finance.transaction.freightmanifest;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryResultBean;

@Repository
public class FreightManifestDAOImpl implements FreightManifestDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FreightManifestDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

//	@Autowired
//	DataSource dataSource;
	
	@Autowired
	DataSource marsarepDataSource;
	
	String[] validUserIds = { "E753", "E830","E1416", "E980","E1352", "E1401" };

	@Override
	public List getvessel() {
		List lFreightManifest = new ArrayList();
		try {
			// int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR };
			// Object[] paramsDtl = new Object[] { pod, pol };
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_VESSEL);
			for (Map row : rows) {
				FreightManifestBean bean = new FreightManifestBean();
				bean.setId((String) row.get("vessel_code"));
				bean.setText((String) row.get("vessel_name"));
				lFreightManifest.add(bean);
			}

		} catch (DataAccessException e) {
			
			//LOGGER.error("Error in vessel", e);
		}
		return lFreightManifest;
	}
	
	
	@Override
	public List getvesselNew() {
		List lFreightManifest = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_VESSELNew);
			for (Map row : rows) {
				FreightManifestBean bean = new FreightManifestBean();
				bean.setId((String) row.get("vessel_code"));
				bean.setText((String) row.get("vessel_name"));
				lFreightManifest.add(bean);
			}

		} catch (DataAccessException e) {
			
			//LOGGER.error("Error in vessel", e);
		}
		return lFreightManifest;
	}

	@Override
	public List getslot() {
		List lBookingRequest = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_SLOT);

			for (Map row : rows) {
				FreightManifestBean bean = new FreightManifestBean();
				bean.setId((String) row.get("mlo_CODE"));
				bean.setText((String) row.get("mlo_NAME"));
				lBookingRequest.add(bean);

			}

		} catch (DataAccessException e) {
			System.out.println(e);
		//	//LOGGER.error("Error in slot", e);
		}
		return lBookingRequest;
	}
	
	@Override
	public List getSubSlot() {
		List lBookingRequest = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_SUB_SLOT);

			for (Map row : rows) {
				FreightManifestBean bean = new FreightManifestBean();
				bean.setId((String) row.get("mlo_CODE"));
				bean.setText((String) row.get("mlo_NAME"));
				lBookingRequest.add(bean);

			}

		} catch (DataAccessException e) {
			System.out.println(e);
			////LOGGER.error("Error in slot", e);
		}
		return lBookingRequest;
	}

	@Override
	public List getmlo(String voyage, List<String> polList, List<String> podList) {
		List lBookingRequest = new ArrayList();
		try {
			System.out.println("polList:" + polList.size());
			String pol = "";
			String pod = "", whrCon = "";
			if (polList.size() > 0) {
				System.out.println("first:" + podList);
				if (polList.get(0).indexOf("-") != -1) {
					for (int i = 0; i < polList.size(); i++) {
						String polArr[] = polList.get(i).split("-");
						if (i == 0) {
							pol += "'" + polArr[1] + "'";
						} else {
							pol += ",'" + polArr[1] + "'";
						}
					}
				} else {

					pol = StringUtils.collectionToCommaDelimitedString(polList).replace(",", "','");
					pol = "'" + pol + "'";

				}
				whrCon += " and pol in(" + pol + ") ";
			}

			if (podList.size() > 0) {
				if (podList.get(0).indexOf("-") != -1) {
					for (int i = 0; i < podList.size(); i++) {
						String podArr[] = podList.get(i).split("-");
						if (i == 0) {
							pod += "'" + podArr[1] + "'";
						} else {
							pod += ",'" + podArr[1] + "'";
						}
					}
				} else {

					pod = StringUtils.collectionToCommaDelimitedString(podList).replace(",", "','");
					pod = "'" + pod + "'";

				}
				whrCon += " and pod in(" + pod + ") ";

			}

			System.out.println("pol: " + pol);
			System.out.println("pod: " + pod);
			String voyageNo = "%";
			if (voyage != null && !voyage.trim().isEmpty()) {
				voyageNo = voyage;
				
				if (voyageNo.contains(",")) {
					String voyArr[] = voyageNo.split(",");
					for(int i=0;i<voyArr.length;i++) {
					if (i == 0) {
						voyageNo = "'" + voyArr[i] + "'";
					} else {
						voyageNo += ",'" + voyArr[i] + "'";
					}
					}
				}

			}
			System.out.println("mlo query:" + FreightManifestQueryUtil.GET_MLO + whrCon);
			
			List<Map<String, Object>> rows = null;
			
			if (voyageNo.contains(",")) {
				String Query = "select distinct MLO,MLO_NAME,mlo_short_name from VIEW_FINAL_LOADING_hdr,MLO_MASTER  where  mlo=mlo_code and voyage_id in ("+ voyageNo+") " + whrCon + " order by MLO_NAME ";
				rows = jdbcTemplate.queryForList(Query);
			}else {
			Object[] paramsDtl = new Object[] { voyageNo };
			rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_MLO + whrCon + " order by MLO_NAME ", paramsDtl);
			}

			for (Map row : rows) {
				FreightManifestBean bean = new FreightManifestBean();
				bean.setId((String) row.get("MLO"));
				bean.setText((String) row.get("MLO_SHORT_NAME") + "-" + (String) row.get("MLO_NAME"));
				bean.setMloShortName((String) row.get("MLO_SHORT_NAME"));
				lBookingRequest.add(bean);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lBookingRequest;
	}

	@Override
	public List getport(String voyage, String sector, String slot) {
		List lBookingRequest = new ArrayList();
		try {
			/*
			 * voyage = "ROJA-164"; slot = "BA0203"; sector = "UAE-BAB";
			 */
			System.out.println(voyage);
			System.out.println(sector);
			System.out.println(slot);
			Object[] paramsDtl = new Object[] { voyage, sector, slot };
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_POL, paramsDtl);

			for (Map row : rows) {
				FreightManifestBean bean = new FreightManifestBean();
				bean.setId((String) row.get("pol"));
				bean.setText((String) row.get("pol"));
				bean.setPod((String) row.get("pod"));
				lBookingRequest.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in port", e);
		}
		return lBookingRequest;
	}

	@Override
	public List<FreightManifestBean> getAllPort() {
		List<FreightManifestBean> portList = new ArrayList<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_PORT);

			for (Map row : rows) {
				FreightManifestBean bean = new FreightManifestBean();
				bean.setId((String) row.get("port_code"));
				bean.setText((String) row.get("port_code"));
				portList.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in port", e);
		}
		return portList;
	}

	@Override
	public List getvoyage(String vesselId) {
		List lBookingRequest = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_VOYAGE, new Object[] { vesselId });

			for (Map row : rows) {
				FreightManifestBean bean = new FreightManifestBean();
				bean.setId((String) row.get("voyage_id"));
				bean.setText((String) row.get("voyage_id"));
				lBookingRequest.add(bean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in voyage", e);
		}
		return lBookingRequest;
	}

	@Override
	public String getServiceForVoyage(String voyageCode) {
		String serviceCode = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_SERVICE_FOR_VOYAGE, new Object[] { voyageCode });

			for (Map row : rows) {
				serviceCode = (String) row.get("sector_id");

			}
			System.out.println("serviceCode=" + serviceCode);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in voyage", e);
		}
		return serviceCode;
	}

	@Override
	public List getservice() {
		List lBookingRequest = new ArrayList();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<Map<String, Object>> rows = null;
		try {
			
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_SERVICE_valid);
			} else {
				rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_SERVICE);
			}

			for (Map row : rows) {
				FreightManifestBean bean = new FreightManifestBean();
				bean.setId((String) row.get("sector_code"));
				bean.setText((String) row.get("sector_name"));
				lBookingRequest.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return lBookingRequest;
	}

	public String getMloId(String mloName) {

		String mloId = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(FreightManifestQueryUtil.GET_mloid + "'" + mloName + "'");
			mloId = (String) bookingReq.get("mlo_code");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}

		return mloId;

	}

	public String getservicecode(String serviceName) {

		String sectorCode = "";
		try {
			Map bookingReq = jdbcTemplate.queryForMap(FreightManifestQueryUtil.GET_SERVICECODE + "'" + serviceName + "'");
			sectorCode = (String) bookingReq.get("sector_code");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in searchTransQuot", sqle);
		}

		return sectorCode;

	}

	@Override
	public List getContainersType() {
		ArrayList conTypeList = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
			List<Map<String, Object>> rows = jdbcTemplate6.queryForList(FreightManifestQueryUtil.GET_CONTAINER_FRV);

			for (Map row : rows) {
				conTypeList.add(row.get("CONTAINER_TYPE"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return conTypeList;
	}

	
	public List getSlotListOld(FreightManifestBean freightValue) {

		ArrayList slotList = new ArrayList();
		try {
			String voygeNo = "%";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voygeNo = freightValue.getVoyageNo();
			}
			String whrCon = "";
			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and a.pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and a.pod in(" + freightValue.getPod() + ") ";
			}

			Object[] paramsDtl = new Object[] { voygeNo, freightValue.getSectorId() + "%", freightValue.getSlotId() + "%" };
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_SLOTACC_FROM_FINAL_LOADING + whrCon, paramsDtl);

			for (Map row : rows) {
				FreightManifestReportBean freightValue1 = new FreightManifestReportBean();
				freightValue1.setSlotValue((String) row.get("SLOT_AC"));
				slotList.add(freightValue1);
			}

			int[] typesDtl1 = new int[] { Types.VARCHAR };
			Object[] paramsDtl1 = new Object[] { freightValue.getVesselId() };
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_VEESEL_BY_CODE, paramsDtl1, typesDtl1);

			for (Map row : rows1) {
				freightValue.setVesselName((String) row.get("vessel_name"));
			}

			int[] typesDtl2 = new int[] { Types.VARCHAR };
			Object[] paramsDtl2 = new Object[] { freightValue.getVoyageNo() };
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_SECTOR_BY_VOYAGE, paramsDtl2, typesDtl2);

			for (Map row : rows2) {
				freightValue.setSectorName((String) row.get("sector_name"));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return slotList;
	}
	
	
	@Override
	public List getSlotList(FreightManifestBean freightValue) {

		ArrayList slotList = new ArrayList();
		try {
			String voygeNo = "%",vessel="%",subSlot="%";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voygeNo = freightValue.getVoyageNo();
			}
			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {
				vessel = freightValue.getVesselId();
			}
			String whrCon = "";
			if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
				whrCon += " and sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
			}

			if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
				whrCon += " and sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
			}
			
			boolean vfrmDt=false,vToDt=false;
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				vfrmDt=true;
			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				vToDt=true;
			}
			if(vfrmDt && vToDt){		
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " and ((inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
		
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " and inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
				}
		
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " or (ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
		
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " and ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')))";
				}
			}
			if(vfrmDt){
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " and (inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " or ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY'))";
				}
			}
			if(vToDt){
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " and (inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";
				}
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " or ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
				}
			}

			
			if(freightValue.getPol()!=null && !freightValue.getPol().trim().isEmpty()){
				whrCon +="and a.pol in("+freightValue.getPol()+") ";
			}
			if(freightValue.getPod()!=null && !freightValue.getPod().trim().isEmpty()){
				whrCon +="and a.pod in("+freightValue.getPod()+") ";
			}
			if (freightValue.getSubSlotCode() != null && !freightValue.getSubSlotCode().trim().isEmpty()) {
				subSlot = freightValue.getSubSlotCode();
			}
			//and a.pol like ? and a.pod like ? 
		Object[] paramsDtl = new Object[] { vessel,voygeNo,CommonExcelUtils.checkEmptyString(freightValue.getSlotAc()) + '%', freightValue.getMloId() + "%", freightValue.getSectorId() + "%" ,subSlot};
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		String userFlag = jdbcTemplate.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
		
		if("A".equalsIgnoreCase(userFlag) || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
			String[] userPort = userDetails.getUserPortList();
			String portList = "";
			for(int i=0; i< userPort.length; i++){
				portList += "'"+userPort[i]+"',";
			}
			if(portList != ""){
				portList += "''";
			}
			
			whrCon +=" and a.pol in("+portList+") ";
		}
		System.out.println("WHERE CONDITION: "+whrCon);
		System.out.println(Arrays.toString(paramsDtl));
//			List<Map<String, Object>> rows1 =jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_SLOT_LIST_NEW_SLOT + whrCon
//					+ " group by a.POL, a.POD,SIMCompanyName(a.slot_code)  ORDER BY SIMCompanyName(a.slot_code) asc", paramsDtl);
//			System.out.println("GET_SLOT_LIST_NEW_SLOT "+FreightManifestQueryUtil.GET_SLOT_LIST_NEW_SLOT + whrCon+ " group by a.POL, a.POD,SIMCompanyName(a.slot_code)  ORDER BY SIMCompanyName(a.slot_code) asc");
//			
//			for(Map<String, Object> row:rows1){
//				FreightManifestReportBean freightValue1 = new FreightManifestReportBean();
//				freightValue1.setSlotValue(((String)row.get("slot_name")).trim());
//				slotList.add(freightValue1);
//			}


		} catch (Exception e) {
			 e.printStackTrace();
		} 
		return slotList;
	}

	@Override
	public double getGeneralInvoiceAmt(FreightManifestBean freightValue) {
		double amount = 0;
		try {
			System.out.println("Freight Manifest: " + freightValue.getVoyageNo()+" "+freightValue.getPol() );
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
			String voygeNo = "%",vessel="%",whrCon="";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voygeNo = freightValue.getVoyageNo();
			}
			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {
				vessel = freightValue.getVesselId();
			}

			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and hdr.pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and hdr.pod in(" + freightValue.getPod() + ") ";
			}

			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate6.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			if(userFlag.equalsIgnoreCase("A") || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				String[] userPort = userDetails.getUserPortList();
				String portListUsr = "";
				for(int i=0; i< userPort.length; i++){
					portListUsr += "'"+userPort[i]+"',";
				}
				if(portListUsr != ""){
					portListUsr += "''";
				}
				
				whrCon +=" and hdr.pol in("+portListUsr+") ";
			}
			
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				whrCon += " and dtl.sector in ('CSC','GALEX','SGS') ";
			}
			
			System.out.println("WHERE CONDITION: "+whrCon);
			
			
			//StringUtils.isEmpty(freightValue.getPol()) && StringUtils.isEmpty(freightValue.getPod())
		 	if ( freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty() && StringUtils.isEmpty(freightValue.getSlotId()) && StringUtils.isEmpty(freightValue.getMloId())
					&& StringUtils.isEmpty(freightValue.getSailingFromDate()) && StringUtils.isEmpty(freightValue.getSailingToDate())
					&& StringUtils.isEmpty(freightValue.getVoucherFromDate()) && StringUtils.isEmpty(freightValue.getVoucherToDate())) { 
				System.out.println("for GI amount without BL related ");
				List<Map<String, Object>> rows = jdbcTemplate6.queryForList(FreightManifestQueryUtil.GET_GENERAL_INVOICE_AMOUNT +whrCon, new Object[] {
						voygeNo , freightValue.getSectorId() + "%" });

				for (Map row : rows) {
					amount = Double.parseDouble(row.get("bc_amount").toString());
				}
			 }else if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(freightValue.getSectorId()))) {
				 System.out.println("for GI amount without BL related ");
					List<Map<String, Object>> rows = jdbcTemplate6.queryForList(FreightManifestQueryUtil.GET_GENERAL_INVOICE_AMOUNT +whrCon, new Object[] {
							voygeNo+ "%", freightValue.getSectorId() + "%" });

					for (Map row : rows) {
						amount = Double.parseDouble(row.get("bc_amount").toString());
					}
			 }
			System.out.println("GI Amount: "+amount);
		/*	String whrCon = "";
			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and pod in(" + freightValue.getPod() + ") ";
			}

			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {

				whrCon += " and INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";

			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {

				whrCon += " and INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";

			}*/

			/*List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_GENERAL_INVOICE_AMOUNT + whrCon, new Object[] {
					voygeNo, freightValue.getSectorId() + "%" });

			for (Map row : rows) {
				amount = Double.parseDouble(row.get("bc_amount").toString());
			}*/
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error in s", e);
		}
		return amount;
	}

	
	@Override
	public List<CommonUtilityBean> getGeneralInvoiceDetails(FreightManifestBean freightValue) {
		List<CommonUtilityBean> lbean=new ArrayList<>();
		try {
			System.out.println("Freight Manifest: " + freightValue.getVoyageNo()+" "+freightValue.getPol() );
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
			String voygeNo = "%",vessel="%",whrCon="";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voygeNo = freightValue.getVoyageNo();
			}
			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {
				vessel = freightValue.getVesselId();
			}

			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and hdr.pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and hdr.pod in(" + freightValue.getPod() + ") ";
			}
		 
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate6.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			if(userFlag.equalsIgnoreCase("A") || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				String[] userPort = userDetails.getUserPortList();
				String portListUsr = "";
				for(int i=0; i< userPort.length; i++){
					portListUsr += "'"+userPort[i]+"',";
				}
				if(portListUsr != ""){
					portListUsr += "''";
				}
				
				whrCon +=" and hdr.pol in("+portListUsr+") ";
			}
			
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				whrCon += " and dtl.sector in ('CSC','GALEX','SGS') ";
			}
			System.out.println("WHERE CONDITION: "+whrCon);
			
			
			//StringUtils.isEmpty(freightValue.getPol()) && StringUtils.isEmpty(freightValue.getPod())
			 if ( freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty() && StringUtils.isEmpty(freightValue.getSlotId()) && StringUtils.isEmpty(freightValue.getMloId())
					&& StringUtils.isEmpty(freightValue.getSailingFromDate()) && StringUtils.isEmpty(freightValue.getSailingToDate())
					&& StringUtils.isEmpty(freightValue.getVoucherFromDate()) && StringUtils.isEmpty(freightValue.getVoucherToDate())) { 
				System.out.println("for GI amount without BL related ");
				List<Map<String, Object>> rows = jdbcTemplate6.queryForList(FreightManifestQueryUtil.GET_GENERAL_INVOICE_DETAILS +whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  order by hdr.invoice_no,dtl.voyage ", new Object[] {
						voygeNo , freightValue.getSectorId() + "%" });
					System.out.println(FreightManifestQueryUtil.GET_GENERAL_INVOICE_DETAILS +whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  order by hdr.invoice_no,dtl.voyage ");
				for (Map row : rows) {
					CommonUtilityBean bean =new CommonUtilityBean();
					bean.setId(String.valueOf(row.get("invoice_no")));
					bean.setText(String.valueOf(row.get("bc_amount")));
					bean.setMloName(String.valueOf(row.get("customer")));				 
					bean.setSubject(String.valueOf(row.get("subject")));
					bean.setVoyage_id(String.valueOf(row.get("voyageid")));
					bean.setCnNo(String.valueOf(row.get("cnno")));
					bean.setCnAmt(Double.parseDouble( String.valueOf(row.get("cnbcamt")) ) );
					lbean.add(bean);
				}
		 	}else if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(freightValue.getSectorId()))) {
		 		List<Map<String, Object>> rows = jdbcTemplate6.queryForList(FreightManifestQueryUtil.GET_GENERAL_INVOICE_DETAILS +whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  order by hdr.invoice_no,dtl.voyage,gcn.cnno,gcn.cnbcamt   ", new Object[] {
						voygeNo+ "%", freightValue.getSectorId() + "%" });
		 			System.out.println(FreightManifestQueryUtil.GET_GENERAL_INVOICE_DETAILS +whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  order by hdr.invoice_no,dtl.voyage,gcn.cnno,gcn.cnbcamt ");
				for (Map row : rows) {
					CommonUtilityBean bean =new CommonUtilityBean();
					bean.setId(String.valueOf(row.get("invoice_no")));
					bean.setText(String.valueOf(row.get("bc_amount")));
					bean.setMloName(String.valueOf(row.get("customer")));				 
					bean.setSubject(String.valueOf(row.get("subject")));
					bean.setVoyage_id(String.valueOf(row.get("voyageid")));
					bean.setCnNo(String.valueOf(row.get("cnno")));
					bean.setCnAmt(Double.parseDouble( String.valueOf(row.get("cnbcamt")) ) );
					lbean.add(bean);
				}
		 	}
		 
		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error in s", e);
		}
		return lbean;
	}
	
	public List getPortListOld(FreightManifestBean freightValue, ArrayList slotList) {

		ArrayList portList = new ArrayList();
		ArrayList slotNames = slotList;
		String pol = "", pod = "";
		try {

			// int count = rowcount(freightValue);
			String voygeNo = "%",vessel="%";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voygeNo = freightValue.getVoyageNo();
			}
			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {
				vessel = freightValue.getVesselId();
			}

			String whrCon = "";
			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and a.pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and a.pod in(" + freightValue.getPod() + ") ";
			}
			if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
				whrCon += " and sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
			}

			if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
				whrCon += " and sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
			}
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {

				whrCon += " and INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";

			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {

				whrCon += " and INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";

			}
			Object[] paramsDtl = new Object[] { vessel,voygeNo, freightValue.getSectorId() + "%", freightValue.getSlotId() + "%",
					freightValue.getMloId() + "%" };
			System.out.println("slot calc query: " + FreightManifestQueryUtil.GET_PORT_FROM_FINAL_LOADING + whrCon);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_PORT_FROM_FINAL_LOADING + whrCon
					+ " GROUP BY a.POL, a.POD, SLOT_AC  ORDER BY 1,2", paramsDtl);

			for (Map row : rows) {
				FreightManifestReportBean freightValue1 = new FreightManifestReportBean();
				pol = (String) row.get("pol");
				pod = (String) row.get("pod");
				freightValue1.setPol(pol);
				freightValue1.setPod(pod);
				freightValue1.setPrevPol("");
				freightValue1.setSlotACName(StringUtils.collectionToCommaDelimitedString(slotNames));
				slot(freightValue1, freightValue, slotNames, pol, pod);
				portList.add(freightValue1);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return portList;

	}
	@Override
	public List getPortList(FreightManifestBean freightValue, FreightManifestResultBean freightManifestReportBean){
		ResultSet rs1 = null;
		
		ArrayList portList = new ArrayList();
		
		String slot = null;
		//String slotName = null;
		int twentys = 0;
		int fortys = 0;
		int total = 0;
		String strTwentys = null;
		String strFortys = null;
		String strTotal = null;
		int totTwenty = 0;
		int totForty = 0;
		int grandTotal = 0;
		String joinQuery ="";
		
		try{
		String voygeNo = "%",vessel="%",subSlot="%";
		if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
			voygeNo = freightValue.getVoyageNo();
		}
		if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {
			vessel = freightValue.getVesselId();
		}
		String whrCon = "";
		if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
			whrCon += " and sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
		}

		if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
			whrCon += " and sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
		}
		boolean vfrmDt=false,vToDt=false;
		if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
			vfrmDt=true;
		}

		if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
			vToDt=true;
		}
		
		if(vfrmDt || vToDt) {
			joinQuery = " left join vsi_si_amount inv on inv.loading_no=a.loading_id  and inv.pol=a.pol and inv.pod=null_or_empty(a.fpod,a.pod)  "
					+ " and originalbl not like '%A'  left join vsi_gi_amount1 ginv on ginv.loading_no=a.loading_id ";  
		}
		
		if(vfrmDt && vToDt){
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				whrCon += " and ((inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
			}
	
			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				whrCon += " and inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
			}
	
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				whrCon += " or (ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
			}
	
			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				whrCon += " and ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')))";
			}
		}
		if(vfrmDt){
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				whrCon += " and (inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
			}
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				whrCon += " or ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY'))";
			}
		}
		if(vToDt){
			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				whrCon += " and (inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";
			}
			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				whrCon += " or ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
			}
		}
		
		if(freightValue.getPol()!=null && !freightValue.getPol().trim().isEmpty()){
			whrCon +="and a.pol in("+freightValue.getPol()+") ";
		}
		if(freightValue.getPod()!=null && !freightValue.getPod().trim().isEmpty()){
			whrCon +="and a.pod in("+freightValue.getPod()+") ";
		}
		if (freightValue.getSubSlotCode() != null && !freightValue.getSubSlotCode().trim().isEmpty()) {
			subSlot = freightValue.getSubSlotCode();
		}
		//and a.pol like ? and a.pod like ? 
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
		String userFlag = jdbcTemplate6.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
		
		if(userFlag!=null && userFlag.equalsIgnoreCase("A") || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
			String[] userPort = userDetails.getUserPortList();
			String portListUsr = "";
			for(int i=0; i< userPort.length; i++){
				portListUsr += "'"+userPort[i]+"',";
			}
			if(portListUsr != ""){
				portListUsr += "''";
			}
			
			whrCon +=" and a.pol in("+portListUsr+") ";
		}
		
		if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
			whrCon += " and voy.sector_id in ('CSC','GALEX','SGS') ";
		}
		
		System.out.println("WHERE CONDITION: "+whrCon);
		
	Object[] paramsDtl = new Object[] { vessel,voygeNo,CommonExcelUtils.checkEmptyString(freightValue.getSlotAc()) + '%', freightValue.getMloId() + "%", freightValue.getSectorId() + "%",subSlot };
	
		System.out.println("vessel: "+vessel);
		System.out.println("voyage: "+voygeNo);
		System.out.println("slot: "+freightValue.getSlotAc());
		System.out.println("mlo: "+freightValue.getMloId());
		System.out.println("sector: "+freightValue.getSectorId());
		System.out.println("pol: "+freightValue.getPol());
		System.out.println("pod: "+freightValue.getPod());
		System.out.println("slot wise Total teus "+FreightManifestQueryUtil.GET_SLOT_LIST_NEW1 +joinQuery+FreightManifestQueryUtil.GET_SLOT_LIST_NEW2+ whrCon+ " group by a.POL, a.POD,SIMCompanyName(a.slot_code)  ORDER BY a.POL, a.POD,SIMCompanyName(a.slot_code) asc");

		List<Map<String, Object>> rows = jdbcTemplate6.queryForList(FreightManifestQueryUtil.GET_SLOT_LIST_NEW1 +joinQuery+FreightManifestQueryUtil.GET_SLOT_LIST_NEW2 + whrCon
				+ " group by a.POL, a.POD,SIMCompanyName(a.slot_code)  ORDER BY a.POL, a.POD,SIMCompanyName(a.slot_code) asc", paramsDtl);
		List<Object> distinctVal = rows.stream().map(o -> o.get("slot_name"))
	            .distinct().collect(Collectors.toList());
		ArrayList<String> slotNames = (ArrayList) distinctVal.stream()
                .map( Object::toString )
                .collect( Collectors.toList() );
		Collections.sort(slotNames);
		freightManifestReportBean.setSlotList(slotNames);
		freightManifestReportBean.setLoadingList(slotNames);
		
		ArrayList totalTues =null;
		boolean firstRecord=true;
		FreightManifestReportBean freightValue1 =null;
			String polPrev="",podPrev="";
			int slotLastIndx=0;
			
			freightValue1 =new FreightManifestReportBean();
			 totalTues = new ArrayList();
			if (rows != null && rows.size() > 0) {
				for (Map row : rows) {
					String slotName1=String.valueOf(row.get("slot_name")).trim();
					String pol=String.valueOf(row.get("pol")).trim();
					String pod=String.valueOf(row.get("pod")).trim();
										
					
					
					
					/*if(polPrev.isEmpty() && podPrev.isEmpty()){
						freightValue1 =new FreightManifestReportBean();
						 totalTues = new ArrayList();
						freightValue1.setPol(pol);
						freightValue1.setPod(pod);
						freightValue1.setPrevPol("");
						for(int i=slotLastIndx;i<slotNames.size();i++){
							if(slotNames.get(i).equals(slotName1)){
								totalTues.add(twentys);
								totalTues.add(fortys);
								totalTues.add(total);
								slotLastIndx=i;
								break;
							}else{
								strTwentys = "0";
								strFortys = "0";
								strTotal = "0";
								twentys = 0;
								fortys = 0;
								total = (1 * twentys) + (2 * fortys);
								totalTues.add(strTwentys);
								totalTues.add(strFortys);
								totalTues.add(strTotal);
							}
						}
						
					}else{*/
						if((pol.equals(polPrev) && pod.equals(podPrev))||(firstRecord)){
							if(firstRecord){
								freightValue1.setPol(pol);
								freightValue1.setPod(pod);
								freightValue1.setPrevPol("");
								firstRecord=false;
							}
							for(int i=slotLastIndx;i<slotNames.size();i++){
								if(slotNames.get(i).equals(slotName1)){
									twentys = Integer.parseInt(toDouble(String.valueOf(row.get("tues20"))));
									fortys = Integer.parseInt(toDouble(String.valueOf(row.get("tues40"))));
									total = Integer.parseInt(toDouble(String.valueOf(row.get("tues"))));

									totalTues.add(twentys);
									totalTues.add(fortys);
									totalTues.add(total);
									slotLastIndx=i+1;
									break;								
								}else{
									strTwentys = "0";
									strFortys = "0";
									strTotal = "0";
									twentys = 0;
									fortys = 0;
									total = (1 * twentys) + (2 * fortys);
									totalTues.add(strTwentys);
									totalTues.add(strFortys);
									totalTues.add(strTotal);
								}
							}
							
							
						}else{
							
							
							if(slotLastIndx<slotNames.size()){
								for(int i=slotLastIndx;i<slotNames.size();i++){
								
										strTwentys = "0";
										strFortys = "0";
										strTotal = "0";
										twentys = 0;
										fortys = 0;
										total = (1 * twentys) + (2 * fortys);
										totalTues.add(strTwentys);
										totalTues.add(strFortys);
										totalTues.add(strTotal);									
								}							
							}
							totalTues.add(String.valueOf(totTwenty));
							totalTues.add(String.valueOf(totForty));
							totalTues.add(String.valueOf(grandTotal));
							
							freightValue1.setSlotTotal(totalTues);
							freightValue1.setSlotACName(StringUtils.collectionToCommaDelimitedString(slotNames));							
							portList.add(freightValue1);
							
							freightValue1 =new FreightManifestReportBean();
							totalTues = new ArrayList();
							slotLastIndx=0;
							totTwenty = 0;
							totForty = 0;
							grandTotal = 0;
							
							freightValue1.setPol(pol);
							freightValue1.setPod(pod);
							freightValue1.setPrevPol("");
							for(int i=slotLastIndx;i<slotNames.size();i++){
								if(slotNames.get(i).equals(slotName1)){
									twentys = Integer.parseInt(toDouble(String.valueOf(row.get("tues20"))));
									fortys = Integer.parseInt(toDouble(String.valueOf(row.get("tues40"))));
									total = Integer.parseInt(toDouble(String.valueOf(row.get("tues"))));

									totalTues.add(twentys);
									totalTues.add(fortys);
									totalTues.add(total);
									slotLastIndx=i+1;
									break;								
								}else{
									strTwentys = "0";
									strFortys = "0";
									strTotal = "0";
									twentys = 0;
									fortys = 0;
									total = (1 * twentys) + (2 * fortys);
									totalTues.add(strTwentys);
									totalTues.add(strFortys);
									totalTues.add(strTotal);
								}
							}
							
						}	
					//}
					
					polPrev=pol;podPrev=pod;
					totTwenty = totTwenty + twentys;
					totForty = totForty + fortys;
					grandTotal = grandTotal + total;
				}
				if(slotLastIndx<slotNames.size()){
					for(int i=slotLastIndx;i<slotNames.size();i++){
					
							strTwentys = "0";
							strFortys = "0";
							strTotal = "0";
							twentys = 0;
							fortys = 0;
							total = (1 * twentys) + (2 * fortys);
							totalTues.add(strTwentys);
							totalTues.add(strFortys);
							totalTues.add(strTotal);									
					}							
				}
				totalTues.add(String.valueOf(totTwenty));
				totalTues.add(String.valueOf(totForty));
				totalTues.add(String.valueOf(grandTotal));
				freightValue1.setSlotTotal(totalTues);
				freightValue1.setSlotACName(StringUtils.collectionToCommaDelimitedString(slotNames));							
				portList.add(freightValue1);
			}		
		}catch(Exception e ){
			e.printStackTrace();
		}			

		return portList;
		
	}
	private void slot(FreightManifestReportBean freightValue1, FreightManifestBean freightValue, ArrayList slotNames, String pol, String pod) {

		ResultSet rs1 = null;
		ArrayList totalTues = new ArrayList();
		String slot = null;
		String slotName = null;
		int twentys = 0;
		int fortys = 0;
		int total = 0;
		String strTwentys = null;
		String strFortys = null;
		String strTotal = null;
		int totTwenty = 0;
		int totForty = 0;
		int grandTotal = 0;
		String weight = null;
		int weigh = 0;
		int totalWeight = 0;

		Iterator ite = slotNames.iterator();

		// ArrayList temp = new ArrayList();
		while (ite.hasNext()) {
			FreightManifestReportBean freightValue2 = (FreightManifestReportBean) ite.next();
			// temp.add(freightValue2.getSlotValue());
			/*
			 * }
			 * 
			 * for (int i = 0; i < temp.size(); i++) {
			 */
			// System.out.println("Slot value=::" +
			// freightValue2.getSlotValue());
			String voygeNo = "%",vessel="%",subSlot="%";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voygeNo = freightValue.getVoyageNo();
			}
			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {
				vessel = freightValue.getVesselId();
			}
			if (freightValue.getSubSlotCode() != null && !freightValue.getSubSlotCode().trim().isEmpty()) {
				subSlot = freightValue.getSubSlotCode();
			}
			String whrCon = "";
			if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
				whrCon += " and sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
			}

			if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
				whrCon += " and sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
			}
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {

				whrCon += " and INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";

			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {

				whrCon += " and INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";

			}
			Object[] paramsDtl = new Object[] { vessel,voygeNo, freightValue1.getPol() + "%", freightValue1.getPod() + "%",
					freightValue2.getSlotValue() + '%', freightValue.getMloId() + "%", freightValue.getSectorId() + "%",subSlot };
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_SLOT_DT_FROM_FINAL_LOADING + whrCon
					+ " group by a.POL, a.POD,SLOT_AC  ORDER BY 6,1,2,3", paramsDtl);

			if (rows != null && rows.size() > 0) {
				for (Map row : rows) {
					twentys = Integer.parseInt(toDouble(String.valueOf(row.get("tues20"))));
					fortys = Integer.parseInt(toDouble(String.valueOf(row.get("tues40"))));
					total = Integer.parseInt(toDouble(String.valueOf(row.get("tues"))));
					totalTues.add(twentys);
					totalTues.add(fortys);
					totalTues.add(total);
				}
			} else {
				strTwentys = "0";
				strFortys = "0";
				strTotal = "0";
				twentys = 0;
				fortys = 0;
				total = (1 * twentys) + (2 * fortys);
				totalTues.add(strTwentys);
				totalTues.add(strFortys);
				totalTues.add(strTotal);
			}
			totTwenty = totTwenty + twentys;
			totForty = totForty + fortys;
			grandTotal = grandTotal + total;

		}
		// if (slotNames.size() != 1) {
		totalTues.add(String.valueOf(totTwenty));
		totalTues.add(String.valueOf(totForty));
		totalTues.add(String.valueOf(grandTotal));
		// }
		freightValue1.setSlotTotal(totalTues);
	}

	public String toDouble(String value) {
		try {
			if (value == null || value.equals("null") || value.isEmpty()) {
				value = "0";
			}
		} catch (Exception e) {
			value = "0";
		}
		return value;

	}

	private int rowcount(FreightManifestBean freightValue) {
		int rowCount = 0;

		try {
			String voygeNo = "%",subSlot="%";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voygeNo = freightValue.getVoyageNo();
			}
			String whrCon = "";
			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and a.pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and a.pod in(" + freightValue.getPod() + ") ";
			}
			if (freightValue.getSubSlotCode() != null && !freightValue.getSubSlotCode().trim().isEmpty()) {
				subSlot = freightValue.getSubSlotCode();
			}
			Object[] paramsDtl = new Object[] { voygeNo, freightValue.getSectorId(), freightValue.getSlotAc(),subSlot };
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.row_count + whrCon
					+ " GROUP BY a.POL, a.POD, SLOT_AC,port_sequence", paramsDtl);

			for (Map row : rows) {
				rowCount = Integer.valueOf(row.get("row_count").toString());
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return rowCount;
	}

	public ArrayList containerTypeListDAO() throws SQLException {
		ArrayList containerTypeList = new ArrayList();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_CONTAINER);

			for (Map row : rows) {
				FreightManifestReportBean freightValue = new FreightManifestReportBean();
				freightValue.setContainerTypeId(row.get("CONTAINER_TYPE_ID").toString());
				freightValue.setContainerType((String) row.get("CONTAINER_TYPE"));
				containerTypeList.add(freightValue);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in s", e);
		}
		return containerTypeList;

	}
	
	@Override
	public List<FreightManifestReportBean> getContainerListNew(FreightManifestBean freightValue) {
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
			System.out.println("getContainerList start");
			String query = null;
			ArrayList containerData = null;
			FreightManifestReportBean freightValue1 = null;
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate6.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			String empid="";
			if("A".equalsIgnoreCase(userFlag)|| userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				empid=userId;
			}
	 
			String pol=freightValue.getPol().replaceAll("'", "");
			String pod=freightValue.getPod().replaceAll("'", "");
			String query2 = "";
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				query2 = " select * from vw_get_freight_manifest('"+freightValue.getVesselId()+"','"+freightValue.getVoyageNo()+"','"+freightValue.getSectorId()+"','"+freightValue.getSlotId()+"','"+freightValue.getSubSlotCode()+"','"+pol+"','"+pod+"','"+freightValue.getMloId()+"','"+empid+"','"+freightValue.getSailingFromDate()+"','"+freightValue.getSailingToDate()+"','"+freightValue.getVoucherFromDate()+"','"+freightValue.getVoucherToDate() +"') where sectorcode in ('CSC','GALEX','SGS') ";
				System.out.println("Freight Manifest query :"+query2);	
			} else {
				query2 = " select * from vw_get_freight_manifest('"+freightValue.getVesselId()+"','"+freightValue.getVoyageNo()+"','"+freightValue.getSectorId()+"','"+freightValue.getSlotId()+"','"+freightValue.getSubSlotCode()+"','"+pol+"','"+pod+"','"+freightValue.getMloId()+"','"+empid+"','"+freightValue.getSailingFromDate()+"','"+freightValue.getSailingToDate()+"','"+freightValue.getVoucherFromDate()+"','"+freightValue.getVoucherToDate() +"') ";
				System.out.println("Freight Manifest query :"+query2);	
			}
			
			
				  
			//System.out.println("query=" + query2);
			
			containerList = jdbcTemplate6.query(query2, new Object[] { },new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
			/*
			List<Map<String, Object>> rows = jdbcTemplate6.queryForList(query2, new Object[] {});
			System.out.println("rows" + rows.size());
			for (Map row : rows) {
				containerData = new ArrayList(); 
				
				containerData.add(row.get("M20"));
				containerData.add(row.get("M40"));
				containerData.add(row.get("M45")); 
				containerData.add(row.get("D20"));
				containerData.add(row.get("D40"));
				containerData.add(row.get("D45"));
				containerData.add(row.get("R20"));
				containerData.add(row.get("R40"));
				containerData.add(row.get("OOG20"));
				containerData.add(row.get("OOG40"));
				containerData.add(row.get("RI20"));
				containerData.add(row.get("RI40"));
				containerData.add(row.get("flexi_20"));
				containerData.add(row.get("flexi_40"));
				containerData.add(row.get("imco_20"));
				containerData.add(row.get("imco_40"));
				freightValue1.setQuantityList(containerData);
				containerList.add(freightValue1);
			}
			*/
			System.out.println(containerList);
			System.out.println("getContainerList end");
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return containerList;
	}
	

	@Override
	public ArrayList getContainerListPendingwpr(FreightManifestBean freightValue) {
		ArrayList containerList = new ArrayList();
		try {
			System.out.println("getContainerList start");
			String query = null;
			ArrayList containerData = null;
			FreightManifestReportBean freightValue1 = null;
			String loadingId = "";
			int[] typesDtl = new int[] { Types.VARCHAR };
			int[] typesDtl1 = new int[] { Types.VARCHAR };
			int[] typesDtl2 = new int[] { Types.VARCHAR };
			int[] typesDtl3 = new int[] { Types.INTEGER, Types.VARCHAR };
			int qty = 0;

			String invNo = "-";
			String quotno = "-";
			String phcNo = "-";
			String debitNo = "-";
			String giNo = "-";
			String invAmt = "0";
			String phcAmt = "0";
			String debitAmt = "0";
			String giAmt = "0";
			String shipement = "";
			HashMap<Integer, String> tsFlag = new HashMap<>();
			tsFlag.put(0, "-");
			tsFlag.put(1, "1");
			tsFlag.put(2, "2");
			tsFlag.put(3, "3");
			tsFlag.put(4, "4");
			// CALL THE METHOD TO GET THE CONTAINER TYPE ID AND NAME
			ArrayList containerTypes = containerTypeListDAO();

			// String invoiceQuery =
			// "select invoice_no,nvl(invoice_amt,0) as invoice_amt, QUOTATION_NO,invoice_dt from vsi_si_amount where loading_no=?";

			/*
			 * if (freightValue.getVoucherFromDate() != null &&
			 * !"".equals(freightValue.getVoucherFromDate())) {
			 * 
			 * invoiceQuery += " and INVOICE_DT >= to_date('" +
			 * freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
			 * 
			 * }
			 * 
			 * if (freightValue.getVoucherToDate() != null &&
			 * !"".equals(freightValue.getVoucherToDate())) {
			 * 
			 * invoiceQuery += " and INVOICE_DT <= to_date('" +
			 * freightValue.getVoucherToDate() + "','DD/MM/YYYY')";
			 * 
			 * } if (freightValue.getPol() == null) { freightValue.setPol(""); }
			 */

			/*
			 * query = FreightManifestQueryUtil.DYNAMIC_CONTAINER +
			 * " WHERE VOYAGE_id like '" + voygeNo + "'" +
			 * " and vessel_id like '" + freightValue.getVesselId() + "%'" +
			 * whrCon + " ) A  join " +
			 * "(SELECT  loading_id, POL, POD, MLO, SLOT_AC,SUBSLOT,STACK_TYPE, Weight, mh40, dh40,"
			 * +
			 * " rh40, di20, di40,OOG_SLOT_LOSS,REMARKS,PORT_SEQUENCE,Fpod,TO_CHAR(SAILING_DT,'DD/MM/YYYY') as SAILING_DT,mi20,mi40,flexi "
			 * +
			 * " FROM VIEW_FINAL_LOADING_hdr left join vsi_si_amount inv on inv.bl_no=VIEW_FINAL_LOADING_hdr.bl_no WHERE VOYAGE_id like "
			 * + "'" + voygeNo + "'" + " and sector_id like '" +
			 * freightValue.getSectorId() + "%'" + " and slot_ac like '" +
			 * freightValue.getSlotId() + "%'" + " and vessel_id like '" +
			 * freightValue.getVesselId() + "%'";
			 */

			String whrCon = "";
			String whrCon2 = "";
			String voyageNo = "%", vessel = "%", sector = "%", slot = "%",subSlot="%";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voyageNo = freightValue.getVoyageNo();
			}
			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {
				vessel = freightValue.getVesselId();
			}
			if (freightValue.getSectorId() != null && !freightValue.getSectorId().trim().isEmpty()) {
				sector = freightValue.getSectorId();
			}
			if (freightValue.getSlotId() != null && !freightValue.getSlotId().trim().isEmpty()) {
				slot = freightValue.getSlotId();
			}
			
			if (freightValue.getSubSlotCode() != null && !freightValue.getSubSlotCode().trim().isEmpty()) {
				System.out.println("iff sub slot "+freightValue.getSubSlotCode());
				subSlot = freightValue.getSubSlotCode();
			}

			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and lo.pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and lo.pod in(" + freightValue.getPod() + ") ";
			}
			if ((!"".equals(freightValue.getMloId())) && (!"null".equals(freightValue.getMloId())) && (freightValue.getMloId() != null)) {
				whrCon += " and lo.mlo in ('" + freightValue.getMloId() + "')";
			}

			if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
				whrCon += " and lo.sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
			}

			if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
				whrCon += " and lo.sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
			}
			
			boolean vfrmDt=false,vToDt=false;
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				vfrmDt=true;
			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				vToDt=true;
			}
			if(vfrmDt && vToDt){		
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate()) && freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon2 += "  and t2.invoice_dtFliter between to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY') and to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY') ";
				}
				
			}
		
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			System.out.println( "userFlag :" +userId +" / "+userFlag);
			if("A".equalsIgnoreCase(userFlag)|| userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				String[] userPort = userDetails.getUserPortList();
				String portList = "";
				for(int i=0; i< userPort.length; i++){
					portList += "'"+userPort[i]+"',";
				}
				if(portList != ""){
					portList += "''";
				}
				
				whrCon +=" and LO.pol in("+portList+") ";
			}
			System.out.println("WHERE CONDITION: "+whrCon);
			
			System.out.println("vessel=" + vessel);
			System.out.println("voyage=" + voyageNo);
			System.out.println("sector=" + sector);
			System.out.println("slot=" + slot);
			System.out.println("Whr Conditon=" + whrCon);
			/*query = FreightManifestQueryUtil.VIEW_FREIGHT_MANIFEST + " and lo.VOYAGE_id like " + "'" + voyageNo + "'" + " and voy.sector_id like '"
					+ sector + "' and lo.SLOT_CODE like '" + slot + "' and voy.vessel_id like '" + vessel + "' and LO.SUBSLOT like '" + subSlot + "' "+whrCon
					+ " ORDER BY VOYAGE_id,pol,pod,MLO,lo.port_sequence)select t.*,coalesce(inv_amount,'0.0') as unbilledInvoiceAmount from t left join prov_frt_amt_voyage on  t.voyage_id = prov_frt_amt_voyage.voyage"
					+ " " +"and t.loading_id = prov_frt_amt_voyage.loading_id_prv";*/

			String query2="";
			
			if(freightValue.getStatus().equalsIgnoreCase("freight")){
			 query2 = " select * from vw_get_Freight_Manifest('"+ voyageNo +"')";
			}else{
			 query2 = " select * from vw_get_pending_bl_freight_manifest_format('"+ voyageNo +"')";
			 
			}
			
			
			
			System.out.println("query=" + query2);
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);

			List<Map<String, Object>> rows = jdbcTemplate6.queryForList(query2, new Object[] {});
			System.out.println("rows" + rows.size());
			for (Map row : rows) {
				invNo = "-";
				quotno = "-";
				phcNo = "-";
				debitNo = "-";
				giNo = "-";
				invAmt = "0";
				phcAmt = "0";
				debitAmt = "0";
				giAmt = "0";
				freightValue1 = new FreightManifestReportBean();
				freightValue1.setVesselId(row.get("vessel_id").toString());
				freightValue1.setVesselName(row.get("vessel_name").toString());
				freightValue1.setVoyage(row.get("VOYAGE_id").toString());
				freightValue1.setSectorCode(row.get("sector_id").toString());
				freightValue1.setSectorName(row.get("sector_name").toString());
				loadingId = row.get("loading_id").toString();
				freightValue1.setLoadingNo(loadingId);
				freightValue1.setBlNo(checkNullValue(String.valueOf(row.get("BL_NO"))));
				freightValue1.setWoNo(checkNullValue(String.valueOf(row.get("woNo"))));
				freightValue1.setSpecial(checkNullValue(String.valueOf(row.get("special"))));
				freightValue1.setPolId(row.get("POL").toString());
				freightValue1.setPodId(row.get("POD").toString());
				freightValue1.setMlo(row.get("mlo_name").toString());
				freightValue1.setSlotAc(row.get("slot_ac_name").toString());
				freightValue1.setSubSlotName(checkNullValue(String.valueOf(row.get("subSlotName"))));
				freightValue1.setStackCode(checkNullValue(String.valueOf(row.get("stack_type"))));
				freightValue1.setTwenty(Integer.valueOf(row.get("Teus20").toString()));
				freightValue1.setForty(Integer.valueOf(row.get("Teus40").toString()));
				freightValue1.setTotalTeus(Integer.valueOf(row.get("total_teus").toString()));
				freightValue1.setWeight(row.get("Weight").toString());
				freightValue1.setMh40(row.get("MH40").toString());
				freightValue1.setDh40(row.get("DH40").toString());
				freightValue1.setRh40(row.get("RH40").toString());
				freightValue1.setD120(row.get("DI20").toString());
				freightValue1.setD140(row.get("DI40").toString());
				freightValue1.setOogSlotAc(row.get("OOG_SLOT_LOSS").toString());
				freightValue1.setRemarks((String) row.get("REMARKS"));
				//freightValue1.setUnbilledInvoiceAmount(Double.parseDouble((String) row.get("unbilledInvoiceAmount")));
				
				if(row.get("unbilledInvoiceAmount").toString().equals("null") || row.get("unbilledInvoiceAmount").toString().equals("")){
				freightValue1.setUnbilledInvoiceAmount(0.0);
				}else{
					freightValue1.setUnbilledInvoiceAmount(Double.parseDouble((String) row.get("unbilledInvoiceAmount")));	
				}
				
				
				if(row.get("unbilledQuotatioNo")==null){
					freightValue1.setUnbilledQuotatioNo("-");
				}else{
					freightValue1.setUnbilledQuotatioNo((String) row.get("unbilledQuotatioNo"));	
				}
				
				freightValue1.setDischargedate((row.get("dischargedate") != null) ? row.get("dischargedate").toString() : "-");
				freightValue1.setMloCategory((row.get("mloCategory") != null) ? row.get("mloCategory").toString() : "-");

				
//				if((row.get("dischargedate").toString().contains(null))|| (row.get("dischargedate").toString().contains(""))){
//					freightValue1.setDischargedate("-");
//					}else{
//						freightValue1.setDischargedate((String) row.get("dischargedate"));	
//					}
				//freightValue1.setDischargedate(row.get("dischargedate").toString());

				
				freightValue1.setOceanFreight(row.get("ocean_freight").toString());
				freightValue1.setFpod((String) row.get("fpod"));
				freightValue1.setSailing_dt(row.get("SAILING_DT").toString());
				shipement=(String) row.get("shipment");
				if(shipement!=null && !returnEmptyForNull(shipement).trim().isEmpty() ){
					freightValue1.setShipment(shipement);
				}else{
					freightValue1.setShipment("FIFO");
				}	
				freightValue1.setBillingTerms(returnEmptyForNull((String) row.get("billing_terms"))); 
				freightValue1.setExvoyage(returnEmptyForNull((String) row.get("exvoyage"))); 
				freightValue1.setMi20(Integer.valueOf(row.get("mi20").toString()));
				freightValue1.setMi40(Integer.valueOf(row.get("mi40").toString()));
				freightValue1.setGiAmt((row.get("ginv_amount") != null) ? row.get("ginv_amount").toString() : "0");
				freightValue1.setGiNo((row.get("ginv_invoice_no") != null) ? row.get("ginv_invoice_no").toString() : "-");

				freightValue1.setPhcAmt((row.get("phc_invoice_amt") != null) ? row.get("phc_invoice_amt").toString() : "0");
				freightValue1.setPhcNo((row.get("phc_invoice_no") != null) ? row.get("phc_invoice_no").toString() : "-");
				freightValue1.setDebitNo((row.get("DEBITNOTE_NO") != null) ? row.get("DEBITNOTE_NO").toString() : "-");
				freightValue1.setDebitAmt((row.get("DEBITNOTE_AMOUNTUSD") != null) ? row.get("DEBITNOTE_AMOUNTUSD").toString() : "0");
				freightValue1.setCreditNoteNo((row.get("creditnote_no") != null) ? row.get("creditnote_no").toString() : "-");
				freightValue1.setCreditNoteAmt((row.get("creditnote_amountusd") != null) ? row.get("creditnote_amountusd").toString() : "0");
				
				freightValue1.setTsFlag(tsFlag.get(safeFlag(row.get("flag"))));

				String quotno1 = (row.get("QUOTATION_NO") != null) ? row.get("QUOTATION_NO").toString() : "-";
                freightValue1.setInvoiceNo((row.get("invoice_no") != null) ? row.get("invoice_no").toString() : "-");
				freightValue1.setInvoiceDt((row.get("invoice_dt") != null) ? row.get("invoice_dt").toString() : "-");
				//freightValue1.setDischargedate((row.get("dischargedate") != null) ? row.get("dischargedate").toString() : "-");

				freightValue1.setInvoiceAmt((row.get("invoice_amt") != null) ? row.get("invoice_amt").toString() : "0");
			
				freightValue1.settInvoiceNo((row.get("tInvoiceNo") != null) ? row.get("tInvoiceNo").toString() : "");

//				double totalAmt = Double.parseDouble(freightValue1.getInvoiceAmt()) + Double.parseDouble(freightValue1.getGiAmt())
//						+ Double.parseDouble(freightValue1.getDebitAmt())-Double.parseDouble(freightValue1.getCreditNoteAmt());
				double totalAmt=Double.parseDouble(freightValue1.getInvoiceAmt())+Double.parseDouble(freightValue1.getGiAmt())+
						Double.parseDouble(freightValue1.getPhcAmt())+Double.parseDouble(freightValue1.getDebitAmt())-
						Double.parseDouble(freightValue1.getCreditNoteAmt());
			
				freightValue1.setTotalAmt(totalAmt);

				if (!quotno1.startsWith("BL")) {
					freightValue1.setQuotationNO(quotno1);
				} else {
					freightValue1.setQuotationNO("-");
				}

				if (safeFlag(row.get("flag")) > 1) {
					List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_TRANSHIPMENT_ORGINAL_POL_POD,
							new Object[] { loadingId }, typesDtl2);
					if (rows4.size() > 0) {
						for (Map row4 : rows4) {
							freightValue1.setOriginalPOL(String.valueOf(row4.get("pol")));
							freightValue1.setOriginalPOD(String.valueOf(row4.get("fpod")));

						}
					} else {
						freightValue1.setOriginalPOL("");
						freightValue1.setOriginalPOD("");
					}
				} else {
					freightValue1.setOriginalPOL("");
					freightValue1.setOriginalPOD("");
				}
				
				freightValue1.setThcrev(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("thcrev")))));
				freightValue1.setJeacost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("jeacost")))));
				freightValue1.setCmbcost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("cmbcost")))));
				freightValue1.setFreightinvoi(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("freightinvoi")))));
				freightValue1.setFirstleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("firstleg")))));
				freightValue1.setSecleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("secleg")))));

				containerData = new ArrayList();
				freightValue1.setM20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M20")))));
				freightValue1.setM40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M40")))));
				freightValue1.setM45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M45")))));
				freightValue1.setD20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D20")))));
				freightValue1.setD40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D40")))));
				freightValue1.setD45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D45")))));
				freightValue1.setR20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R20")))));
				freightValue1.setR40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R40")))));
				freightValue1.setOOG20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG20")))));
				freightValue1.setOOG40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG40")))));
				freightValue1.setrI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI20")))));
				freightValue1.setrI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI40")))));

				freightValue1.setFlexi20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_20")))));
				freightValue1.setFlexi40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_40")))));
				freightValue1.setImco20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_20")))));
				freightValue1.setImco40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_40")))));
				
				containerData.add(row.get("M20"));
				containerData.add(row.get("M40"));
				containerData.add(row.get("M45"));
//				containerData.add(row.get("unbilledQuotatioNo"));
//				containerData.add(row.get("dischargedate"));

				containerData.add(row.get("D20"));
				containerData.add(row.get("D40"));
				containerData.add(row.get("D45"));
				containerData.add(row.get("R20"));
				containerData.add(row.get("R40"));
				containerData.add(row.get("OOG20"));
				containerData.add(row.get("OOG40"));
				containerData.add(row.get("RI20"));
				containerData.add(row.get("RI40"));
				containerData.add(row.get("flexi_20"));
				containerData.add(row.get("flexi_40"));
				containerData.add(row.get("imco_20"));
				containerData.add(row.get("imco_40"));
				// System.out.println("after container list");

				freightValue1.setQuantityList(containerData);
				containerList.add(freightValue1);

			}
			System.out.println(containerList);
			System.out.println("getContainerList end");
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return containerList;
	}

	@Override
	public ArrayList getContainerList(FreightManifestBean freightValue) {
		ArrayList containerList = new ArrayList();
		try {
			System.out.println("getContainerList start");
			String query = null;
			ArrayList containerData = null;
			FreightManifestReportBean freightValue1 = null;
			String loadingId = "";
			int[] typesDtl = new int[] { Types.VARCHAR };
			int[] typesDtl1 = new int[] { Types.VARCHAR };
			int[] typesDtl2 = new int[] { Types.VARCHAR };
			int[] typesDtl3 = new int[] { Types.INTEGER, Types.VARCHAR };
			int qty = 0;

			String invNo = "-";
			String quotno = "-";
			String phcNo = "-";
			String debitNo = "-";
			String giNo = "-";
			String invAmt = "0";
			String phcAmt = "0";
			String debitAmt = "0";
			String giAmt = "0";
			String shipement = "";
			HashMap<Integer, String> tsFlag = new HashMap<>();
			tsFlag.put(0, "-");
			tsFlag.put(1, "1");
			tsFlag.put(2, "2");
			tsFlag.put(3, "3");
			tsFlag.put(4, "4");
			// CALL THE METHOD TO GET THE CONTAINER TYPE ID AND NAME
			ArrayList containerTypes = containerTypeListDAO();

			// String invoiceQuery =
			// "select invoice_no,nvl(invoice_amt,0) as invoice_amt, QUOTATION_NO,invoice_dt from vsi_si_amount where loading_no=?";

			/*
			 * if (freightValue.getVoucherFromDate() != null &&
			 * !"".equals(freightValue.getVoucherFromDate())) {
			 * 
			 * invoiceQuery += " and INVOICE_DT >= to_date('" +
			 * freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
			 * 
			 * }
			 * 
			 * if (freightValue.getVoucherToDate() != null &&
			 * !"".equals(freightValue.getVoucherToDate())) {
			 * 
			 * invoiceQuery += " and INVOICE_DT <= to_date('" +
			 * freightValue.getVoucherToDate() + "','DD/MM/YYYY')";
			 * 
			 * } if (freightValue.getPol() == null) { freightValue.setPol(""); }
			 */

			/*
			 * query = FreightManifestQueryUtil.DYNAMIC_CONTAINER +
			 * " WHERE VOYAGE_id like '" + voygeNo + "'" +
			 * " and vessel_id like '" + freightValue.getVesselId() + "%'" +
			 * whrCon + " ) A  join " +
			 * "(SELECT  loading_id, POL, POD, MLO, SLOT_AC,SUBSLOT,STACK_TYPE, Weight, mh40, dh40,"
			 * +
			 * " rh40, di20, di40,OOG_SLOT_LOSS,REMARKS,PORT_SEQUENCE,Fpod,TO_CHAR(SAILING_DT,'DD/MM/YYYY') as SAILING_DT,mi20,mi40,flexi "
			 * +
			 * " FROM VIEW_FINAL_LOADING_hdr left join vsi_si_amount inv on inv.bl_no=VIEW_FINAL_LOADING_hdr.bl_no WHERE VOYAGE_id like "
			 * + "'" + voygeNo + "'" + " and sector_id like '" +
			 * freightValue.getSectorId() + "%'" + " and slot_ac like '" +
			 * freightValue.getSlotId() + "%'" + " and vessel_id like '" +
			 * freightValue.getVesselId() + "%'";
			 */

			String whrCon = "";
			String whrCon2 = "";
			String voyageNo = "%", vessel = "%", sector = "%", slot = "%",subSlot="%";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voyageNo = freightValue.getVoyageNo();
			}
			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {
				vessel = freightValue.getVesselId();
			}
			if (freightValue.getSectorId() != null && !freightValue.getSectorId().trim().isEmpty()) {
				sector = freightValue.getSectorId();
			}
			if (freightValue.getSlotId() != null && !freightValue.getSlotId().trim().isEmpty()) {
				slot = freightValue.getSlotId();
			}
			
			if (freightValue.getSubSlotCode() != null && !freightValue.getSubSlotCode().trim().isEmpty()) {
				System.out.println("iff sub slot "+freightValue.getSubSlotCode());
				subSlot = freightValue.getSubSlotCode();
			}

			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and lo.pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and lo.pod in(" + freightValue.getPod() + ") ";
			}
			if ((!"".equals(freightValue.getMloId())) && (!"null".equals(freightValue.getMloId())) && (freightValue.getMloId() != null)) {
				whrCon += " and lo.mlo in ('" + freightValue.getMloId() + "')";
			}

			if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
				whrCon += " and lo.sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
			}

			if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
				whrCon += " and lo.sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
			}
			
			boolean vfrmDt=false,vToDt=false;
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				vfrmDt=true;
			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				vToDt=true;
			}
			if(vfrmDt && vToDt){		
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate()) && freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon2 += "  and t2.invoice_dtFliter between to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY') and to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY') ";
				}
		
				/*if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon2 += " and t2.INVOICE_DT::date <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
				}
		
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon2 += " or (t2.INVOICE_DT::date >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
		
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon2 += " and t2.INVOICE_DT::date <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')))";
				}*/
			}
			/*if(vfrmDt){
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon2 += " and (t2.INVOICE_DT::date >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
				
			}
			if(vToDt){
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon2 += " and (t2.INVOICE_DT::date <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";
				}
				
			}*/
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			System.out.println( "userFlag :" +userId +" / "+userFlag);
			if("A".equalsIgnoreCase(userFlag)|| userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				String[] userPort = userDetails.getUserPortList();
				String portList = "";
				for(int i=0; i< userPort.length; i++){
					portList += "'"+userPort[i]+"',";
				}
				if(portList != ""){
					portList += "''";
				}
				
				whrCon +=" and LO.pol in("+portList+") ";
			}
			System.out.println("WHERE CONDITION: "+whrCon);
			
			System.out.println("vessel=" + vessel);
			System.out.println("voyage=" + voyageNo);
			System.out.println("sector=" + sector);
			System.out.println("slot=" + slot);
			System.out.println("Whr Conditon=" + whrCon);
			/*query = FreightManifestQueryUtil.VIEW_FREIGHT_MANIFEST + " and lo.VOYAGE_id like " + "'" + voyageNo + "'" + " and voy.sector_id like '"
					+ sector + "' and lo.SLOT_CODE like '" + slot + "' and voy.vessel_id like '" + vessel + "' and LO.SUBSLOT like '" + subSlot + "' "+whrCon
					+ " ORDER BY VOYAGE_id,pol,pod,MLO,lo.port_sequence)select t.*,coalesce(inv_amount,'0.0') as unbilledInvoiceAmount from t left join prov_frt_amt_voyage on  t.voyage_id = prov_frt_amt_voyage.voyage"
					+ " " +"and t.loading_id = prov_frt_amt_voyage.loading_id_prv";*/

			String query2 = " with final as (With T1 as (\n" + 
					"SELECT distinct v.vessel_name, LO.VOYAGE_ID, LO.LOADING_ID, TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY') as SAILING_DT,TO_CHAR(LO.SAILING_DT,'DD/MM/YYYY HH24:MI') as SAILING_DT1,LO.POL,LO.FPOD,LO.POD, LO.MLO,LO.SLOT_CODE,LO.SUBSLOT,LO.STACK_TYPE,LO.billing_terms, \n" + 
					"LO.PORT_SEQUENCE, LO.REMARKS,LO.FLAG,  VOY.VESSEL_ID, VOY.SECTOR_ID,c.mlo_short_name as mlo_name,sl.mlo_short_name as slot_ac_name,ssl.mlo_short_name as subSlotName,LO.shipment,exvoyage,\n" + 
					" s.sector_name,\n" + 
					" LO.M20 as M20t, \n" + 
					" LO.M40 as M40t, \n" + 
					" LO.M45 as M45t, \n" + 
					" LO.D20 as D20t, \n" + 
					" LO.D40 as D40t, \n" + 
					" LO.D45 as D45t, \n" + 
					" LO.R20 as R20t, \n" + 
					" LO.R40 as R40t, \n" + 
					" LO.RI20 as RI20t, \n" + 
					" LO.RI40 as RI40t, \n" + 
					" LO.OOG20 as OOG20t, \n" + 
					" LO.OOG40 as OOG40t, \n" + 
					" lo.flexi_20 as flexi_20t, \n" + 
					" lo.flexi_40 as flexi_40t, \n" + 
					" lo.imco_20 as imco_20t, \n" + 
					" lo.imco_40 as imco_40t, \n" + 
					" NO_OF_TEUS as total_teust,\n" + 
					" LO.TOTAL_WEIGHT as Weightt, \n" + 
					" LO.MH40 as MH40t, \n" + 
					" LO.DH40 as DH40t, \n" + 
					" LO.RH40 as RH40t, \n" + 
					" LO.DI20 as DI20t, \n" + 
					" LO.DI40 as DI40t,\n" + 
					" LO.OOG_SLOT_LOSS as OOG_SLOT_LOSSt,\n" + 
					" LO.MI20 as MI20t,\n" + 
					" LO.MI40 as MI40t,\n" + 
					" (select * from get_ldng_dischrge_date(LO.LOADING_ID)) as dischargedate,c.mlo_category mloCategory,lo.wo_no woNo,lo.special " + 
					"FROM LOADING_SUMMARY LO \n" + 
					"join VOYAGE VOY on LO.VOYAGE_ID = VOY.VOYAGE_ID \n" + 
					"join vessel_master v on v.vessel_code=VOY.VESSEL_ID\n" + 
					"join SECTOR_MASTER s on VOY.SECTOR_ID=s.sector_code \n" + 
					"join mlo_master c on lo.MLO=c.mlo_code \n" + 
					"join mlo_master sl on lo.SLOT_CODE=sl.mlo_code \n" + 
					"join mlo_master ssl on null_or_empty(lo.SUBSLOT,'BA1000')=ssl.mlo_code  \n" + 
					"left join bill_of_lading_hdr BL on LO.loading_id=BL.loading_no \n" + 
					"WHERE LO.APPROVED_BY IS NOT NULL  \n" + 
					"and lo.VOYAGE_id like " + "'" + voyageNo + "'" ;

			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				query2 += " and voy.sector_id in ('CSC','GALEX','SGS') ";
			} else {
				query2 += " and voy.sector_id like '" + sector + "' ";
			}

					query2 += " and lo.SLOT_CODE like '" + slot + "' and voy.vessel_id like '" + vessel + "' and LO.SUBSLOT like '" + subSlot + "' "+whrCon+" \n" + 
					"ORDER BY VOYAGE_id,pol,pod,MLO,lo.port_sequence\n" + 
					")\n" + 
					",t3 as (SELECT invoice_no, quotation_no, total, amttotal, loading_id, flag, "
					+" voyage_id, sailing_dt, sailing_date, pol, pod, ex_voyage, transhipment_dtl_id," 
					+" rotation, m20, m40, m45, d20, d40, d45, r20, r40, di20, di40,  "
					+" mi20, mi40, oog20, oog40, ri20, ri40, remarks, oog_slot_loss,  "
					+" flexi_20, flexi_40, imco_20, imco_40, tsd20qty, tsd40qty, tsd45qty,  "
					+" tsm20qty, tsm40qty, tsm45qty, thctsd20qty, thctsd40qty, thctsd45qty,  "
					+" thctsm20qty, thctsm40qty, thctsm45qty, d20qty, d40qty, d45qty,  "
					+" m20qty, m40qty, m45qty, vd20qty, vd40qty, vd45qty, r20qty, r40qty, " 
					+" ri20qty, ri40qty, oog20qty, oog40qty, imcod20qty, imcod40qty,  "
					+" imco51d20qty, imco51d40qty, total_empty_20, total_empty_40, total_laden_20, " 
					+" total_laden_40, total_teus, totalteus, rev, cust, phcd20qty,  "
					+" phcd40qty, phcd45qty, phcm20qty, phcm40qty, phcm45qty, thcrev,  "
					+" sum(cmbcost) cmbcost, sum(jeacost) jeacost, sum (vtzcost) vtzcost, sum (cokcost) cokcost, shipment, invoice_dt, fpod "
					+" FROM trans_revenue_cost_jv_new_may06  group by invoice_no, quotation_no, total, amttotal, loading_id, flag, " 
					+"   voyage_id, sailing_dt, sailing_date, pol, pod, ex_voyage, transhipment_dtl_id,  "
					+" rotation, m20, m40, m45, d20, d40, d45, r20, r40, di20, di40,  "
					+" mi20, mi40, oog20, oog40, ri20, ri40, remarks, oog_slot_loss,  "
					+" flexi_20, flexi_40, imco_20, imco_40, tsd20qty, tsd40qty, tsd45qty, " 
					+" tsm20qty, tsm40qty, tsm45qty, thctsd20qty, thctsd40qty, thctsd45qty,  "
					+" thctsm20qty, thctsm40qty, thctsm45qty, d20qty, d40qty, d45qty,  "
					+" m20qty, m40qty, m45qty, vd20qty, vd40qty, vd45qty, r20qty, r40qty, " 
					+" ri20qty, ri40qty, oog20qty, oog40qty, imcod20qty, imcod40qty,  "
					+" imco51d20qty, imco51d40qty, total_empty_20, total_empty_40, total_laden_20, " 
					+" total_laden_40, total_teus, totalteus, rev, cust, phcd20qty,  "
					+" phcd40qty, phcd45qty, phcm20qty, phcm40qty, phcm45qty, thcrev,  vtzcost, cokcost, shipment, invoice_dt, fpod)"
					+ ",t4 as ( "
					+ "SELECT invoice_no, quotation_no, total, amttotal, loading_id, flag,  voyage_id, sailing_dt, sailing_date, pol, pod, ex_voyage, transhipment_dtl_id, rotation, m20, m40, m45, d20, d40, d45, r20, r40, di20, di40,   mi20, mi40, oog20, oog40, ri20, ri40, remarks, oog_slot_loss,   flexi_20, flexi_40, imco_20, imco_40, total_empty_20, total_empty_40, total_laden_20,  total_laden_40, total_teus, totalteus, rev, cust, thcrev,   sum(cmbcost) cmbcost, sum(jeacost) jeacost, sum (vtzcost) vtzcost, sum (cokcost) cokcost, shipment, invoice_dt, fpod  FROM trans_revenue_cost_jv_non_invoice  group by invoice_no, quotation_no, total, amttotal, loading_id, flag,    voyage_id, sailing_dt, sailing_date, pol, pod, ex_voyage, transhipment_dtl_id,   rotation, m20, m40, m45, d20, d40, d45, r20, r40, di20, di40,   mi20, mi40, oog20, oog40, ri20, ri40, remarks, oog_slot_loss,   flexi_20, flexi_40, imco_20, imco_40, total_empty_20, total_empty_40, total_laden_20,  total_laden_40, total_teus, totalteus, rev, cust,  thcrev, shipment, invoice_dt, fpod "
					+ "), " 
					+" t2 as (\n" + 
					" select vessel_name, t1.VOYAGE_ID, t1.LOADING_ID,t1.SAILING_DT, t1.SAILING_DT1,t1.POL,t1.FPOD,t1.POD, t1.MLO,t1.SLOT_CODE,t1.SUBSLOT,t1.STACK_TYPE,t1.billing_terms, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.M20t end M20, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.M40t end M40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.M45t end M45, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.D20t end D20, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.D40t end D40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.D45t end D45, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.R20t end R20, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.R40t end R40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.RI20t end RI20, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.RI40t end RI40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.OOG20t end OOG20, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.OOG40t end OOG40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.flexi_20t end flexi_20, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.flexi_40t end flexi_40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.imco_20t end imco_20, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.imco_40t end imco_40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.total_teust end as total_teus, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.Weightt end AS Weight, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.MH40t end MH40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.DH40t end DH40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.RH40t end RH40, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.DI20t end DI20, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.DI40t end DI40,\n" + 
					"PORT_SEQUENCE, t1.REMARKS,t1.FLAG,t1.VESSEL_ID, t1.SECTOR_ID,sector_name,\n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.OOG_SLOT_LOSSt end AS OOG_SLOT_LOSS, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.MI20t end MI20, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else t1.MI40t end MI40,\n" + 
					"null_or_empty(null_or_empty(inv.originalbl,inv1.originalbl),BL.BL_NO) BL_NO,\n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (t1.M20t+t1.D20t+t1.R20t+t1.RI20t+t1.OOG20t+t1.flexi_20t+t1.imco_20t) end AS Teus20,\n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (t1.M40t+t1.M45t+t1.D40t+t1.D45t+t1.R40t+t1.RI40t+t1.OOG40t+t1.flexi_40t+t1.imco_40t) end AS Teus40,\n" + 
					"null_or_empty(inv.invoice_no,inv1.invoice_no) invoice_no,\n" + 
					"TO_CHAR(inv.invoice_dt,'DD/MM/YYYY') as invoice_dt,inv.invoice_dt as invoice_dtFliter, \n" + 
					"null_or_empty(inv.invoice_amt,inv1.invoice_amt) invoice_amt,\n" + 
					"null_or_empty(inv.QUOTATION_NO,inv1.QUOTATION_NO) as QUOTATION_NO,\n" + 
					"t1.mlo_name,t1.slot_ac_name,t1.subSlotName,t1.shipment,exvoyage,\n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else ginv.INVOICE_AMT end as ginv_amount, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then '' else ginv.INVOICE_NO end as ginv_invoice_no,\n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else threvcost.thcrev end thcrev, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else null_or_empty(threvcost.cmbcost,t4.cmbcost) end cmbcost, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else null_or_empty(threvcost.jeacost ,t4.jeacost) end jeacost, \n" + 
					"case when ((t1.pod = t1.fpod and t1.flag in( '0','1')) or null_or_empty(inv.originalbl,inv1.originalbl) like '%A') then 0 else (-1)*thft.freightinvoi end freightinvoi, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else (-1)*legthft.firstleg end firstleg, \n" + 
					"case when null_or_empty(inv.originalbl,inv1.originalbl) like '%A' then 0 else legthsec.amount end secleg,\n" + 
					"TO_CHAR(T1.dischargedate,'DD/MM/YYYY') as dischargedate,t1.mloCategory,t1.woNo,t1.special  \n" + 
					"from T1 \n" + 
					"left join bill_of_lading_hdr BL on t1.loading_id=BL.loading_no \n" + 
					"left join vsi_si_amount inv on inv.loading_no=t1.loading_id and inv.pol=BL.pol and inv.pod=(case when t1.fpod is not null then t1.fpod else t1.pod end)\n" + 
					"left join vsi_si_amount inv1 on inv1.loading_no=t1.loading_id and inv1.pol=BL.pol and get_port_iso(inv1.pod)=(case when t1.fpod is not null then get_port_iso(t1.fpod) else get_port_iso(t1.pod) end) \n" + 
					"left join vsi_gi_amount_dul ginv on ginv.loading_no=t1.loading_id \n" + 
					"left join t3 threvcost on threvcost.loading_id=t1.loading_id \n " +
					"left join t4 on t4.loading_id=t1.loading_id  \n " + 
					"left join trans_freight_account thft on thft.loading_no=t1.loading_id and null_or_empty(inv.invoice_no,inv1.invoice_no)=thft.invoice_no \n" + 
					"left join trans_freight_account_leg legthft on legthft.loading_no=t1.loading_id \n" + 
					"left join trans_freight_account_leg legthsec on legthsec.loading_no=t1.loading_id \n" + 
					")\n" + 
					"select vessel_name, t2.VOYAGE_ID, t2.LOADING_ID,t2.SAILING_DT, SAILING_DT1,t2.POL,t2.FPOD,t2.POD, MLO,SLOT_CODE,SUBSLOT,STACK_TYPE,billing_terms,\n" + 
					"  M20,M40,M45,D20,D40,D45,R20,R40,RI20, RI40,OOG20,OOG40,flexi_20,flexi_40,imco_20,imco_40,total_teus,Weight,MH40,DH40,RH40,DI20,DI40,\n" + 
					"PORT_SEQUENCE, REMARKS,t2.FLAG,VESSEL_ID,SECTOR_ID,sector_name,\n" + 
					"OOG_SLOT_LOSS,MI20,MI40,t2.BL_NO,Teus20,Teus40,t2.invoice_no,t2.invoice_dt,t2.invoice_amt,t2.QUOTATION_NO,\n" + 
					"phc.invoice_no as phc_invoice_no,\n" + 
					"TO_CHAR(phc.invoice_dt,'DD/MM/YYYY') as phc_invoice_dt,\n" + 
					"coalesce(phc.invoice_amt,0) as phc_invoice_amt,DEBITNOTE_NO, \n" + 
					"coalesce(DEBITNOTE_AMOUNTUSD,0) as DEBITNOTE_AMOUNTUSD,\n" + 
					"mlo_name,slot_ac_name,subSlotName,\n" + 
					"coalesce(ofc.ocean_freight,0) as ocean_freight,shipment,\n" + 
					"cn.creditnote_no, \n" + 
					"coalesce(cn.creditnote_amountusd,0) as creditnote_amountusd,\n" + 
					"ginv_amount,ginv_invoice_no,\n" + 
					"cn.creditnote_no, \n" + 
					"coalesce(cn.creditnote_amountusd,0) as creditnote_amountusd,  \n" + 
					"exvoyage,\n" + 
					"invt.invoice_no as tInvoiceNo,\n" + 
					"TO_CHAR(invt.invoice_dt,'DD/MM/YYYY') as tinvoice_dt,\n" + 
					"thcrev,cmbcost,jeacost,freightinvoi,firstleg,secleg,dischargeDate,mloCategory,woNo,special from t2 left join vw_ocean_freight ofc on ofc.invoice_no=t2.invoice_no \n" + 
					"left join phc_AMOUNT_frightmaifest phc on phc.loading_no=t2.loading_id \n" + 
					"left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.invoice_no like '%'||t2.invoice_no||'%' \n" + 
					"left join creditnote_amtusd_frightmaifest cn on cn.invoice_no like '%'||t2.invoice_no||'%' \n" + 
					" left join vsi_si_amount_transhipment invt on invt.loading_id=t2.loading_id \n"+ 
					" where 1=1 "+whrCon2+"  \n" + 
                    " ORDER BY VOYAGE_id,pol,pod,MLO,port_sequence\n" + 
					")\n" + 
					"select *,coalesce(inv_amount,'0.0') as unbilledInvoiceAmount,pr_quot_no as unbilledQuotatioNo  from final\n" + 
					" left join prov_frt_amt_voyage on  final.voyage_id = prov_frt_amt_voyage.voyage and final.loading_id = prov_frt_amt_voyage.loading_id_prv  ";
			
			/*
			 * query +=
			 * " )B on A.loading_id = b.loading_id join mlo_master m on  B.MLO=m.mlo_code join mlo_master m1 on SLOT_AC=m1.mlo_code "
			 * + "  join mlo_master m2 on SUBSLOT=m2.mlo_code " +
			 * " left join phc_AMOUNT_frightmaifest phc on phc.loading_no=a.loading_id left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.loading_no=a.loading_id"
			 * + "  ORDER BY VOYAGE_id,pol,pod,MLO,port_sequence";
			 */
			System.out.println("query=" + query2);
//			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query2, new Object[] {});
			System.out.println("rows" + rows.size());
			for (Map row : rows) {
				invNo = "-";
				quotno = "-";
				phcNo = "-";
				debitNo = "-";
				giNo = "-";
				invAmt = "0";
				phcAmt = "0";
				debitAmt = "0";
				giAmt = "0";
				freightValue1 = new FreightManifestReportBean();
				freightValue1.setVesselId(row.get("vessel_id").toString());
				freightValue1.setVesselName(row.get("vessel_name").toString());
				freightValue1.setVoyage(row.get("VOYAGE_id").toString());
				freightValue1.setSectorCode(row.get("sector_id").toString());
				freightValue1.setSectorName(row.get("sector_name").toString());
				loadingId = row.get("loading_id").toString();
				freightValue1.setLoadingNo(loadingId);
				freightValue1.setBlNo(checkNullValue(String.valueOf(row.get("BL_NO"))));
				freightValue1.setWoNo(checkNullValue(String.valueOf(row.get("woNo"))));
				freightValue1.setSpecial(checkNullValue(String.valueOf(row.get("special"))));
				freightValue1.setPolId(row.get("POL").toString());
				freightValue1.setPodId(row.get("POD").toString());
				freightValue1.setMlo(row.get("mlo_name").toString());
				freightValue1.setSlotAc(row.get("slot_ac_name").toString());
				freightValue1.setSubSlotName(checkNullValue(String.valueOf(row.get("subSlotName"))));
				freightValue1.setStackCode(checkNullValue(String.valueOf(row.get("stack_type"))));
				freightValue1.setTwenty(Integer.valueOf(row.get("Teus20").toString()));
				freightValue1.setForty(Integer.valueOf(row.get("Teus40").toString()));
				freightValue1.setTotalTeus(Integer.valueOf(row.get("total_teus").toString()));
				freightValue1.setWeight(row.get("Weight").toString());
				freightValue1.setMh40(row.get("MH40").toString());
				freightValue1.setDh40(row.get("DH40").toString());
				freightValue1.setRh40(row.get("RH40").toString());
				freightValue1.setD120(row.get("DI20").toString());
				freightValue1.setD140(row.get("DI40").toString());
				freightValue1.setOogSlotAc(row.get("OOG_SLOT_LOSS").toString());
				freightValue1.setRemarks((String) row.get("REMARKS"));
				//freightValue1.setUnbilledInvoiceAmount(Double.parseDouble((String) row.get("unbilledInvoiceAmount")));
				
				if(row.get("unbilledInvoiceAmount").toString().equals("null") || row.get("unbilledInvoiceAmount").toString().equals("")){
				freightValue1.setUnbilledInvoiceAmount(0.0);
				}else{
					freightValue1.setUnbilledInvoiceAmount(Double.parseDouble((String) row.get("unbilledInvoiceAmount")));	
				}
				
				
				if(row.get("unbilledQuotatioNo")==null){
					freightValue1.setUnbilledQuotatioNo("-");
				}else{
					freightValue1.setUnbilledQuotatioNo((String) row.get("unbilledQuotatioNo"));	
				}
				
				freightValue1.setDischargedate((row.get("dischargedate") != null) ? row.get("dischargedate").toString() : "-");
				freightValue1.setMloCategory((row.get("mloCategory") != null) ? row.get("mloCategory").toString() : "-");

				
//				if((row.get("dischargedate").toString().contains(null))|| (row.get("dischargedate").toString().contains(""))){
//					freightValue1.setDischargedate("-");
//					}else{
//						freightValue1.setDischargedate((String) row.get("dischargedate"));	
//					}
				//freightValue1.setDischargedate(row.get("dischargedate").toString());

				
				freightValue1.setOceanFreight(row.get("ocean_freight").toString());
				freightValue1.setFpod((String) row.get("fpod"));
				freightValue1.setSailing_dt(row.get("SAILING_DT").toString());
				shipement=(String) row.get("shipment");
				if(shipement!=null && !returnEmptyForNull(shipement).trim().isEmpty() ){
					freightValue1.setShipment(shipement);
				}else{
					freightValue1.setShipment("FIFO");
				}	
				freightValue1.setBillingTerms(returnEmptyForNull((String) row.get("billing_terms"))); 
				freightValue1.setExvoyage(returnEmptyForNull((String) row.get("exvoyage"))); 
				freightValue1.setMi20(Integer.valueOf(row.get("mi20").toString()));
				freightValue1.setMi40(Integer.valueOf(row.get("mi40").toString()));
				freightValue1.setGiAmt((row.get("ginv_amount") != null) ? row.get("ginv_amount").toString() : "0");
				freightValue1.setGiNo((row.get("ginv_invoice_no") != null) ? row.get("ginv_invoice_no").toString() : "-");

				freightValue1.setPhcAmt((row.get("phc_invoice_amt") != null) ? row.get("phc_invoice_amt").toString() : "0");
				freightValue1.setPhcNo((row.get("phc_invoice_no") != null) ? row.get("phc_invoice_no").toString() : "-");
				freightValue1.setDebitNo((row.get("DEBITNOTE_NO") != null) ? row.get("DEBITNOTE_NO").toString() : "-");
				freightValue1.setDebitAmt((row.get("DEBITNOTE_AMOUNTUSD") != null) ? row.get("DEBITNOTE_AMOUNTUSD").toString() : "0");
				freightValue1.setCreditNoteNo((row.get("creditnote_no") != null) ? row.get("creditnote_no").toString() : "-");
				freightValue1.setCreditNoteAmt((row.get("creditnote_amountusd") != null) ? row.get("creditnote_amountusd").toString() : "0");
				
				freightValue1.setTsFlag(tsFlag.get(safeFlag(row.get("flag"))));

				String quotno1 = (row.get("QUOTATION_NO") != null) ? row.get("QUOTATION_NO").toString() : "-";
                freightValue1.setInvoiceNo((row.get("invoice_no") != null) ? row.get("invoice_no").toString() : "-");
				freightValue1.setInvoiceDt((row.get("invoice_dt") != null) ? row.get("invoice_dt").toString() : "-");
				//freightValue1.setDischargedate((row.get("dischargedate") != null) ? row.get("dischargedate").toString() : "-");

				freightValue1.setInvoiceAmt((row.get("invoice_amt") != null) ? row.get("invoice_amt").toString() : "0");
			
				freightValue1.settInvoiceNo((row.get("tInvoiceNo") != null) ? row.get("tInvoiceNo").toString() : "");

//				double totalAmt = Double.parseDouble(freightValue1.getInvoiceAmt()) + Double.parseDouble(freightValue1.getGiAmt())
//						+ Double.parseDouble(freightValue1.getDebitAmt())-Double.parseDouble(freightValue1.getCreditNoteAmt());
				double totalAmt=Double.parseDouble(freightValue1.getInvoiceAmt())+Double.parseDouble(freightValue1.getGiAmt())+
						Double.parseDouble(freightValue1.getPhcAmt())+Double.parseDouble(freightValue1.getDebitAmt())-
						Double.parseDouble(freightValue1.getCreditNoteAmt());
			
				freightValue1.setTotalAmt(totalAmt);

				if (!quotno1.startsWith("BL")) {
					freightValue1.setQuotationNO(quotno1);
				} else {
					freightValue1.setQuotationNO("-");
				}

				if (safeFlag(row.get("flag")) > 1) {
					List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_TRANSHIPMENT_ORGINAL_POL_POD,
							new Object[] { loadingId }, typesDtl2);
					if (rows4.size() > 0) {
						for (Map row4 : rows4) {
							freightValue1.setOriginalPOL(String.valueOf(row4.get("pol")));
							freightValue1.setOriginalPOD(String.valueOf(row4.get("fpod")));

						}
					} else {
						freightValue1.setOriginalPOL("");
						freightValue1.setOriginalPOD("");
					}
				} else {
					freightValue1.setOriginalPOL("");
					freightValue1.setOriginalPOD("");
				}
				
				freightValue1.setThcrev(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("thcrev")))));
				freightValue1.setJeacost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("jeacost")))));
				freightValue1.setCmbcost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("cmbcost")))));
				freightValue1.setFreightinvoi(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("freightinvoi")))));
				freightValue1.setFirstleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("firstleg")))));
				freightValue1.setSecleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("secleg")))));

				containerData = new ArrayList();
				freightValue1.setM20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M20")))));
				freightValue1.setM40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M40")))));
				freightValue1.setM45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M45")))));
				freightValue1.setD20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D20")))));
				freightValue1.setD40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D40")))));
				freightValue1.setD45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D45")))));
				freightValue1.setR20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R20")))));
				freightValue1.setR40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R40")))));
				freightValue1.setOOG20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG20")))));
				freightValue1.setOOG40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG40")))));
				freightValue1.setrI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI20")))));
				freightValue1.setrI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI40")))));

				freightValue1.setFlexi20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_20")))));
				freightValue1.setFlexi40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_40")))));
				freightValue1.setImco20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_20")))));
				freightValue1.setImco40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_40")))));
				
				containerData.add(row.get("M20"));
				containerData.add(row.get("M40"));
				containerData.add(row.get("M45"));
//				containerData.add(row.get("unbilledQuotatioNo"));
//				containerData.add(row.get("dischargedate"));

				containerData.add(row.get("D20"));
				containerData.add(row.get("D40"));
				containerData.add(row.get("D45"));
				containerData.add(row.get("R20"));
				containerData.add(row.get("R40"));
				containerData.add(row.get("OOG20"));
				containerData.add(row.get("OOG40"));
				containerData.add(row.get("RI20"));
				containerData.add(row.get("RI40"));
				containerData.add(row.get("flexi_20"));
				containerData.add(row.get("flexi_40"));
				containerData.add(row.get("imco_20"));
				containerData.add(row.get("imco_40"));
				// System.out.println("after container list");

				freightValue1.setQuantityList(containerData);
				containerList.add(freightValue1);

			}
			System.out.println(containerList);
			System.out.println("getContainerList end");
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return containerList;
	}

	@Override
	public ArrayList getFMCustomerWiseList(FreightManifestBean freightValue) {
		ArrayList containerList = new ArrayList();
		try {
			System.out.println("getContainerList start");
			String query = null;
			ArrayList containerData = null;
			FreightManifestReportBean freightValue1 = null;
			String loadingId = "";
			int[] typesDtl = new int[] { Types.VARCHAR };
			int[] typesDtl1 = new int[] { Types.VARCHAR };
			int[] typesDtl2 = new int[] { Types.VARCHAR };
			int[] typesDtl3 = new int[] { Types.INTEGER, Types.VARCHAR };
			int qty = 0;

			String invNo = "-";
			String quotno = "-";
			String phcNo = "-";
			String debitNo = "-";
			String giNo = "-";
			String invAmt = "0";
			String phcAmt = "0";
			String debitAmt = "0";
			String giAmt = "0";
			String shipement = "";
			HashMap<Integer, String> tsFlag = new HashMap<>();
			tsFlag.put(0, "-");
			tsFlag.put(1, "1");
			tsFlag.put(2, "2");
			tsFlag.put(3, "3");
			tsFlag.put(4, "4");
			// CALL THE METHOD TO GET THE CONTAINER TYPE ID AND NAME
			ArrayList containerTypes = containerTypeListDAO();

		System.out.println("sub slot ::"+freightValue.getSubSlotCode());

			String whrCon = "";
			String voyageNo = "%", vessel = "%", sector = "%", slot = "%",subSlot="%";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voyageNo = freightValue.getVoyageNo();
			}
			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {
				vessel = freightValue.getVesselId();
			}
			if (freightValue.getSectorId() != null && !freightValue.getSectorId().trim().isEmpty()) {
				sector = freightValue.getSectorId();
			}
			if (freightValue.getSlotId() != null && !freightValue.getSlotId().trim().isEmpty()) {
				slot = freightValue.getSlotId();
			}
			if (freightValue.getSubSlotCode() != null && !freightValue.getSubSlotCode().trim().isEmpty()) {
				subSlot = freightValue.getSubSlotCode();
			}
			
			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and lo.pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and lo.pod in(" + freightValue.getPod() + ") ";
			}
			if ((!"".equals(freightValue.getMloId())) && (!"null".equals(freightValue.getMloId())) && (freightValue.getMloId() != null)) {
				whrCon += " and lo.mlo in ('" + freightValue.getMloId() + "')";
			}

			if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
				whrCon += " and lo.sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
			}

			if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
				whrCon += " and lo.sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
			}
		
			boolean vfrmDt=false,vToDt=false;
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				vfrmDt=true;
			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				vToDt=true;
			}
			if(vfrmDt && vToDt){		
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " and ((inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
		
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " and inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
				}
		
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " or (ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
		
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " and ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')))";
				}
			}
			if(vfrmDt){
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " and (inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " or ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY'))";
				}
			}
			if(vToDt){
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " and (inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";
				}
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " or ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
				}
			}

			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			if(userFlag.equalsIgnoreCase("A") || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				String[] userPort = userDetails.getUserPortList();
				String portList = "";
				for(int i=0; i< userPort.length; i++){
					portList += "'"+userPort[i]+"',";
				}
				if(portList != ""){
					portList += "''";
				}
				
				whrCon +=" and lo.pol in("+portList+") ";
			}
			System.out.println("WHERE CONDITION: "+whrCon);
			
			
			System.out.println("vessel=" + vessel);
			System.out.println("voyage=" + voyageNo);
			System.out.println("sector=" + sector);
			System.out.println("slot=" + slot);
			System.out.println("Whr Conditon=" + whrCon);
			query = FreightManifestQueryUtil.VIEW_FREIGHT_MANIFEST_CUST_WISE + " and lo.VOYAGE_id like " + "'" + voyageNo + "'";
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				query += " and voy.sector_id in ('CSC','GALEX','SGS') ";
			} else {
				query += " and voy.sector_id like '" + sector + "' ";
			}
			query += " and lo.SLOT_CODE like '" + slot + "' and voy.vessel_id like '" + vessel + "' and LO.SUBSLOT like '" + subSlot + "'" + whrCon
					+ " ORDER BY c.mlo_short_name,VOYAGE_id,pol,pod,port_sequence";

			System.out.println("query=" + query);
//			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {});
			System.out.println("rows" + rows.size());
			for (Map row : rows) {
				invNo = "-";
				quotno = "-";
				phcNo = "-";
				debitNo = "-";
				giNo = "-";
				invAmt = "0";
				phcAmt = "0";
				debitAmt = "0";
				giAmt = "0";
				freightValue1 = new FreightManifestReportBean();
				freightValue1.setVesselId(row.get("vessel_id").toString());
				freightValue1.setVesselName(row.get("vessel_name").toString());
				freightValue1.setVoyage(row.get("VOYAGE_id").toString());
				freightValue1.setSectorCode(row.get("sector_id").toString());
				freightValue1.setSectorName(row.get("sector_name").toString());
				loadingId = row.get("loading_id").toString();
				freightValue1.setLoadingNo(loadingId);
				freightValue1.setBlNo(checkNullValue(String.valueOf(row.get("BL_NO"))));
				freightValue1.setPolId(row.get("POL").toString());
				freightValue1.setPodId(row.get("POD").toString());
				freightValue1.setMlo(row.get("mlo_name").toString());
				freightValue1.setSlotAc(row.get("slot_ac_name").toString());
				freightValue1.setSubSlotName(checkNullValue(String.valueOf(row.get("subSlotName"))));
				freightValue1.setStackCode(checkNullValue(String.valueOf(row.get("stack_type"))));
				freightValue1.setTwenty(Integer.valueOf(row.get("Teus20").toString()));
				freightValue1.setForty(Integer.valueOf(row.get("Teus40").toString()));
				freightValue1.setTotalTeus(Integer.valueOf(row.get("total_teus").toString()));
				freightValue1.setWeight(row.get("Weight").toString());
				freightValue1.setMh40(row.get("MH40").toString());
				freightValue1.setDh40(row.get("DH40").toString());
				freightValue1.setRh40(row.get("RH40").toString());
				freightValue1.setD120(row.get("DI20").toString());
				freightValue1.setThcrev(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("thcrev")))));
				freightValue1.setJeacost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("jeacost")))));
				freightValue1.setCmbcost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("cmbcost")))));
				freightValue1.setFreightinvoi(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("freightinvoi")))));
				freightValue1.setFirstleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("firstleg")))));
				freightValue1.setSecleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("secleg")))));
				freightValue1.setD140(row.get("DI40").toString());
				freightValue1.setOogSlotAc(row.get("OOG_SLOT_LOSS").toString());
				freightValue1.setRemarks((String) row.get("REMARKS"));
				freightValue1.setOceanFreight(row.get("ocean_freight").toString());
				freightValue1.setFpod((String) row.get("fpod"));
				freightValue1.setSailing_dt(row.get("SAILING_DT").toString());
				shipement=(String) row.get("shipment");
				if(shipement!=null && !returnEmptyForNull(shipement).trim().isEmpty()){
					freightValue1.setShipment(shipement);
				}else{
					freightValue1.setShipment("FIFO");
				}	
				freightValue1.setSpecial(returnEmptyForNull((String) row.get("special"))); 
				freightValue1.setBillingTerms(returnEmptyForNull((String) row.get("billing_terms"))); 
				freightValue1.setExvoyage(returnEmptyForNull((String) row.get("exvoyage"))); 
				freightValue1.setMi20(Integer.valueOf(row.get("mi20").toString()));
				freightValue1.setMi40(Integer.valueOf(row.get("mi40").toString()));
				freightValue1.setGiAmt((row.get("ginv_amount") != null) ? row.get("ginv_amount").toString() : "0");
				freightValue1.setGiNo((row.get("ginv_invoice_no") != null) ? row.get("ginv_invoice_no").toString() : "-");

				freightValue1.setPhcAmt((row.get("phc_invoice_amt") != null) ? row.get("phc_invoice_amt").toString() : "0");
				freightValue1.setPhcNo((row.get("phc_invoice_no") != null) ? row.get("phc_invoice_no").toString() : "-");
				freightValue1.setDebitNo((row.get("DEBITNOTE_NO") != null) ? row.get("DEBITNOTE_NO").toString() : "-");
				freightValue1.setDebitAmt((row.get("DEBITNOTE_AMOUNTUSD") != null) ? row.get("DEBITNOTE_AMOUNTUSD").toString() : "0");
				freightValue1.setCreditNoteNo((row.get("creditnote_no") != null) ? row.get("creditnote_no").toString() : "-");
				freightValue1.setCreditNoteAmt((row.get("creditnote_amountusd") != null) ? row.get("creditnote_amountusd").toString() : "0");
				freightValue1.setMloCategory((row.get("mloCategory") != null) ? row.get("mloCategory").toString() : "0");
				
				freightValue1.setTsFlag(tsFlag.get(safeFlag(row.get("flag"))));

				String quotno1 = (row.get("QUOTATION_NO") != null) ? row.get("QUOTATION_NO").toString() : "-";
				freightValue1.setInvoiceNo((row.get("invoice_no") != null) ? row.get("invoice_no").toString() : "-");
				freightValue1.setInvoiceDt((row.get("invoice_dt") != null) ? row.get("invoice_dt").toString() : "-");
				freightValue1.setInvoiceAmt((row.get("invoice_amt") != null) ? row.get("invoice_amt").toString() : "0");
				
				freightValue1.settInvoiceNo((row.get("tInvoiceNo") != null) ? row.get("tInvoiceNo").toString() : "");

				double totalAmt = Double.parseDouble(freightValue1.getInvoiceAmt()) + Double.parseDouble(freightValue1.getGiAmt())
						+ Double.parseDouble(freightValue1.getDebitAmt())-Double.parseDouble(freightValue1.getCreditNoteAmt());;
				freightValue1.setTotalAmt(totalAmt);

				if (!quotno1.startsWith("BL")) {
					freightValue1.setQuotationNO(quotno1);
				} else {
					freightValue1.setQuotationNO("-");
				}

				if (safeFlag(row.get("flag")) > 1) {
					List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_TRANSHIPMENT_ORGINAL_POL_POD,
							new Object[] { loadingId }, typesDtl2);
					if (rows4.size() > 0) {
						for (Map row4 : rows4) {
							freightValue1.setOriginalPOL(String.valueOf(row4.get("pol")));
							freightValue1.setOriginalPOD(String.valueOf(row4.get("fpod")));

						}
					} else {
						freightValue1.setOriginalPOL("");
						freightValue1.setOriginalPOD("");
					}
				} else {
					freightValue1.setOriginalPOL("");
					freightValue1.setOriginalPOD("");
				}

				containerData = new ArrayList();
				freightValue1.setM20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M20")))));
				freightValue1.setM40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M40")))));
				freightValue1.setM45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M45")))));
				freightValue1.setD20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D20")))));
				freightValue1.setD40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D40")))));
				freightValue1.setD45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D45")))));
				freightValue1.setR20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R20")))));
				freightValue1.setR40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R40")))));
				freightValue1.setOOG20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG20")))));
				freightValue1.setOOG40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG40")))));
				freightValue1.setrI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI20")))));
				freightValue1.setrI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI40")))));

				freightValue1.setFlexi20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_20")))));
				freightValue1.setFlexi40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_40")))));
				freightValue1.setImco20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_20")))));
				freightValue1.setImco40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_40")))));

				containerData.add(row.get("M20"));
				containerData.add(row.get("M40"));
				containerData.add(row.get("M45"));
				containerData.add(row.get("D20"));
				containerData.add(row.get("D40"));
				containerData.add(row.get("D45"));
				containerData.add(row.get("R20"));
				containerData.add(row.get("R40"));
				containerData.add(row.get("OOG20"));
				containerData.add(row.get("OOG40"));
				containerData.add(row.get("RI20"));
				containerData.add(row.get("RI40"));
				containerData.add(row.get("flexi_20"));
				containerData.add(row.get("flexi_40"));
				containerData.add(row.get("imco_20"));
				containerData.add(row.get("imco_40"));

				freightValue1.setQuantityList(containerData);
				containerList.add(freightValue1);

			}
			System.out.println(containerList);
			System.out.println("getContainerList end");
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return containerList;
	}

	public List<FreightManifestReportBean> getContainerListOld(FreightManifestBean freightValue) {
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		try {
			System.out.println("getContainerList start");
			String query = null;
			ArrayList containerData = null;
			FreightManifestReportBean freightValue1 = null;
			String loadingId = "";
			int[] typesDtl = new int[] { Types.VARCHAR };
			int[] typesDtl1 = new int[] { Types.VARCHAR };
			int[] typesDtl2 = new int[] { Types.VARCHAR };
			int[] typesDtl3 = new int[] { Types.INTEGER, Types.VARCHAR };
			int qty = 0;

			String invNo = "-";
			String quotno = "-";
			String phcNo = "-";
			String debitNo = "-";
			String giNo = "-";
			String invAmt = "0";
			String phcAmt = "0";
			String debitAmt = "0";
			String giAmt = "0";
			HashMap<Integer, String> tsFlag = new HashMap<>();
			tsFlag.put(0, "-");
			tsFlag.put(1, "1");
			tsFlag.put(2, "2");
			tsFlag.put(3, "3");
			tsFlag.put(4, "4");
			// CALL THE METHOD TO GET THE CONTAINER TYPE ID AND NAME
			ArrayList containerTypes = containerTypeListDAO();
			String voygeNo = "%";
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				voygeNo = freightValue.getVoyageNo();
			}

			String invoiceQuery = "select invoice_no,coalesce(invoice_amt,0) as invoice_amt, QUOTATION_NO,invoice_dt from vsi_gi_amount where loading_no=?";

			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {

				invoiceQuery += " and INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";

			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {

				invoiceQuery += " and INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";

			}
			if (freightValue.getPol() == null) {
				freightValue.setPol("");
			}
			String whrCon = "";
			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and pod in(" + freightValue.getPod() + ") ";
			}
			query = FreightManifestQueryUtil.DYNAMIC_CONTAINER + " WHERE VOYAGE_id like '" + voygeNo + "'" + " and vessel_id like '"
					+ freightValue.getVesselId() + "%'" + whrCon + " ) A  join "
					+ "(SELECT  loading_id, POL, POD, MLO, SLOT_AC,SUBSLOT,STACK_TYPE, Weight, mh40, dh40,"
					+ " rh40, di20, di40,OOG_SLOT_LOSS,REMARKS,PORT_SEQUENCE,Fpod,TO_CHAR(SAILING_DT,'DD/MM/YYYY') as SAILING_DT,mi20,mi40,flexi "
					+ " FROM VIEW_FINAL_LOADING_hdr left join vsi_gi_amount inv on inv.bl_no=VIEW_FINAL_LOADING_hdr.bl_no WHERE VOYAGE_id like "
					+ "'" + voygeNo + "'" + " and sector_id like '" + freightValue.getSectorId() + "%'" + " and slot_ac like '"
					+ freightValue.getSlotId() + "%'" + " and vessel_id like '" + freightValue.getVesselId() + "%'";

			if ((!"".equals(freightValue.getMloId())) && (!"null".equals(freightValue.getMloId())) && (freightValue.getMloId() != null)) {
				query += " and mlo in ('" + freightValue.getMloId() + "')";
			}

			if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
				query += " and sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
			}

			if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
				query += " and sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
			}
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {

				query += " and INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";

			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {

				query += " and INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";

			}

			query += " )B on A.loading_id = b.loading_id join mlo_master m on  B.MLO=m.mlo_code join mlo_master m1 on SLOT_AC=m1.mlo_code "
					+ "  join mlo_master m2 on SUBSLOT=m2.mlo_code "
					+ " left join phc_AMOUNT_frightmaifest phc on phc.loading_no=a.loading_id left join DEBITNOTE_AMTUSD_FRIGHTMAIFEST dn on dn.loading_no=a.loading_id"
					+ " left join creditnote_amtusd_frightmaifest cn on cn.loading_no=a.loading_id"
					+ "  ORDER BY VOYAGE_id,pol,pod,MLO,port_sequence";
			
			
		
			
			System.out.println("query=" + query);
//			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {});
			System.out.println("rows" + rows.size());
			for (Map row : rows) {
				invNo = "-";
				quotno = "-";
				phcNo = "-";
				debitNo = "-";
				giNo = "-";
				invAmt = "0";
				phcAmt = "0";
				debitAmt = "0";
				giAmt = "0";
				freightValue1 = new FreightManifestReportBean();
				freightValue1.setVesselId(row.get("vessel_id").toString());
				freightValue1.setVesselName(row.get("vessel_name").toString());
				freightValue1.setVoyage(row.get("VOYAGE_id").toString());
				freightValue1.setSectorCode(row.get("sector_id").toString());
				freightValue1.setSectorName(row.get("sector_name").toString());
				loadingId = row.get("loading_id").toString();
				freightValue1.setLoadingNo(loadingId);
				freightValue1.setBlNo(checkNullValue(String.valueOf(row.get("BL_NO"))));
				freightValue1.setPolId(row.get("POL").toString());
				freightValue1.setPodId(row.get("POD").toString());
				freightValue1.setMlo(row.get("mlo_name").toString());
				freightValue1.setSlotAc(row.get("slot_ac_name").toString());
				freightValue1.setSubSlotName(checkNullValue(String.valueOf(row.get("subSlotName"))));
				freightValue1.setStackCode(checkNullValue(String.valueOf(row.get("stack_type"))));
				freightValue1.setTwenty(Integer.valueOf(row.get("Teus20").toString()));
				freightValue1.setForty(Integer.valueOf(row.get("Teus40").toString()));
				freightValue1.setTotalTeus(Integer.valueOf(row.get("Total").toString()));
				freightValue1.setWeight(row.get("Weight").toString());
				freightValue1.setMh40(row.get("MH40").toString());
				freightValue1.setDh40(row.get("DH40").toString());
				freightValue1.setRh40(row.get("RH40").toString());
				freightValue1.setD120(row.get("DI20").toString());
				freightValue1.setD140(row.get("DI40").toString());
				freightValue1.setOogSlotAc(row.get("OOG_SLOT_LOSS").toString());
				freightValue1.setRemarks((String) row.get("REMARKS"));
				freightValue1.setOceanFreight(row.get("ocean_freight").toString());
				freightValue1.setFpod((String) row.get("fpod"));
				freightValue1.setSailing_dt(row.get("SAILING_DT").toString());

				freightValue1.setMi20(Integer.valueOf(row.get("mi20").toString()));
				freightValue1.setMi40(Integer.valueOf(row.get("mi40").toString()));
				freightValue1.setFlexi(Integer.valueOf(row.get("flexi").toString()));

				freightValue1.setPhcAmt((row.get("invoice_amt") != null) ? row.get("invoice_amt").toString() : "0");
				freightValue1.setPhcNo((row.get("invoice_no") != null) ? row.get("invoice_no").toString() : "-");
				freightValue1.setDebitNo((row.get("DEBITNOTE_NO") != null) ? row.get("DEBITNOTE_NO").toString() : "-");
				freightValue1.setDebitAmt((row.get("DEBITNOTE_AMOUNTUSD") != null) ? row.get("DEBITNOTE_AMOUNTUSD").toString() : "0");
				freightValue1.setCreditNoteNo((row.get("creditnote_no") != null) ? row.get("creditnote_no").toString() : "-");
				freightValue1.setCreditNoteAmt((row.get("creditnote_amountusd") != null) ? row.get("creditnote_amountusd").toString() : "0");

				freightValue1.setTsFlag(tsFlag.get(safeFlag(row.get("flag"))));

				// Object[] paramsDtl = new Object[] { loadingId };
				// System.out.println("loading id=" + loadingId);
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(invoiceQuery, new Object[] { loadingId });

				for (Map row1 : rows1) {
					invNo = (String) row1.get("invoice_no");
					invAmt = String.valueOf(row1.get("invoice_amt"));
					quotno = (String) row1.get("QUOTATION_NO");
				}

				freightValue1.setInvoiceNo(invNo);
				freightValue1.setInvoiceAmt(invAmt);
				if (!quotno.startsWith("BL")) {
					freightValue1.setQuotationNO(quotno);
				} else {
					freightValue1.setQuotationNO("-");
				}

				Object[] paramsDtl1 = new Object[] { loadingId };
				String blNo="";
				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(FreightManifestQueryUtil.PHC_INVOICE_FM, new Object[] { loadingId});
				for (Map row2 : rows2) {
					phcNo = (String) row2.get("invoice_no");
					phcAmt = String.valueOf(row2.get("invoice_amt"));
					blNo = String.valueOf(row2.get("BL_NO"));
				}
				if((freightValue1.getTsFlag().equals("2") || freightValue1.getTsFlag().equals("3")) && freightValue1.getBlNo().trim().isEmpty()){
					freightValue1.setBlNo(checkNullValue(blNo));
				}
				freightValue1.setPhcAmt(phcAmt);
				freightValue1.setPhcNo(phcNo);

				Object[] paramsDtl2 = new Object[] { loadingId };

				List<Map<String, Object>> rows3 = jdbcTemplate.queryForList(FreightManifestQueryUtil.DEBIT_NOTE_FM, new Object[] { loadingId });
				for (Map row3 : rows3) {
					debitNo = (String) row3.get("DEBITNOTE_NO");
					debitAmt = String.valueOf(row3.get("DEBITNOTE_AMOUNTUSD"));

				}
				freightValue1.setDebitNo(debitNo);
				freightValue1.setDebitAmt(debitAmt);

				List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_TRANSHIPMENT_ORGINAL_POL_POD,
						new Object[] { loadingId }, typesDtl2);
				if (rows4.size() > 0) {
					for (Map row4 : rows4) {
						freightValue1.setOriginalPOL(String.valueOf(row4.get("pol")));
						freightValue1.setOriginalPOD(String.valueOf(row4.get("fpod")));

					}
				} else {
					freightValue1.setOriginalPOL("");
					freightValue1.setOriginalPOD("");
				}

				containerData = new ArrayList();
				freightValue1.setM20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M20")))));
				freightValue1.setM40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M40")))));
				freightValue1.setM45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M45")))));
				freightValue1.setD20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D20")))));
				freightValue1.setD40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D40")))));
				freightValue1.setD45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D45")))));
				freightValue1.setR20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R20")))));
				freightValue1.setR40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R40")))));
				freightValue1.setOOG20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG20")))));
				freightValue1.setOOG40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG40")))));
				freightValue1.setrI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI20")))));
				freightValue1.setrI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI40")))));

				freightValue1.setFlexi20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_20")))));
				freightValue1.setFlexi40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_40")))));
				freightValue1.setImco20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_20")))));
				freightValue1.setImco40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_40")))));

				containerData.add(row.get("M20"));
				containerData.add(row.get("M40"));
				containerData.add(row.get("M45"));
				containerData.add(row.get("D20"));
				containerData.add(row.get("D40"));
				containerData.add(row.get("D45"));
				containerData.add(row.get("R20"));
				containerData.add(row.get("R40"));
				containerData.add(row.get("OOG20"));
				containerData.add(row.get("OOG40"));
				containerData.add(row.get("RI20"));
				containerData.add(row.get("RI40"));
				containerData.add(row.get("flexi_20"));
				containerData.add(row.get("flexi_40"));
				containerData.add(row.get("imco_20"));
				containerData.add(row.get("imco_40"));
				// System.out.println("after container list");

				freightValue1.setQuantityList(containerData);
				containerList.add(freightValue1);

			}
			System.out.println(containerList);
			System.out.println("getContainerList end");
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return containerList;
	}

	/**
	 * LOADING_SUMMARY.FLAG is nullable. A null (or non numeric) flag used to throw
	 * out of the row loop, and the catch block returned the rows built so far, so
	 * the export silently stopped at the first such BL. Treat it as a direct leg.
	 */
	private int safeFlag(Object flag) {
		try {
			if (flag != null && !checkNullValue(flag.toString()).trim().isEmpty()) {
				return Integer.parseInt(flag.toString().trim());
			}
		} catch (Exception e) {
			return 0;
		}
		return 0;
	}

	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}
	
	public static String returnEmptyForNull(String inputString) {
		String s = "";
		if ( inputString == null || inputString.equals("") || inputString.equalsIgnoreCase("null")) {
			s = "";
		} else {
			s = inputString;
		}
		return s;
	}


	@Override
	public List<FreightManifestReportBean> getReverseList(FreightManifestBean freightManifestBean) {
		// TODO Auto-generated method stub
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);		
		if(freightManifestBean.getVoyageNo()!=null&&!freightManifestBean.getVoyageNo().isEmpty()){
			containerList = jdbcTemplate6.query(FreightManifestQueryUtil.DEFAULT_FUNCTION_GET_REVERSE_LIST, new Object[] { freightManifestBean.getVoyageNo()},new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
		}else {
			containerList = jdbcTemplate6.query(FreightManifestQueryUtil.GET_REVERSE_LIST, new Object[] { },new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
		}
		return containerList;
	}
	
	
//	@Override
//	public List<RevenueBean> getRevenueDetails(FreightManifestBean freightManifestBean) {
//		// TODO Auto-generated method stub
//		List<RevenueBean> RevenueDetailsList = new ArrayList<>();
//		JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);		
//		try {
//
//			RevenueDetailsList = jdbcTemplate6.query(FreightManifestQueryUtil.getRevenueDetails_List, new Object[] { freightManifestBean.getVesselId(),freightManifestBean.getVoyageNo(),
//				    freightManifestBean.getPol(),  freightManifestBean.getPod()}, new BeanPropertyRowMapper<>(RevenueBean.class));
//
//			
//		}catch(Exception e) {
//			
//		}
//	
//		return RevenueDetailsList;
//	}
	
	@Override
	public List<RevenueBean> getRevenueDetails(FreightManifestBean freightManifestBean) {
	    List<RevenueBean> revenueDetailsList = new ArrayList<>();
	    
	    NamedParameterJdbcTemplate namedJdbcTemplate = new NamedParameterJdbcTemplate(marsarepDataSource);		
	    
	    try {
	        MapSqlParameterSource parameters = new MapSqlParameterSource();
	        parameters.addValue("vesselId", freightManifestBean.getVesselId());
	        parameters.addValue("voyageNo", freightManifestBean.getVoyageNo());
	        
	        List<String> polList = new ArrayList<>();
	        if (freightManifestBean.getPol() != null && !freightManifestBean.getPol().isEmpty()) {
	            String cleanPol = freightManifestBean.getPol().replace("'", ""); 
	            polList = Arrays.asList(cleanPol.split(","));
	        }
	        
	        List<String> podList = new ArrayList<>();
	        if (freightManifestBean.getPod() != null && !freightManifestBean.getPod().isEmpty()) {
	            String cleanPod = freightManifestBean.getPod().replace("'", "");
	            podList = Arrays.asList(cleanPod.split(","));
	        }

	        parameters.addValue("isPolEmpty", polList.isEmpty());
	        parameters.addValue("pols", polList.isEmpty() ? Arrays.asList("") : polList);
	        
	        parameters.addValue("isPodEmpty", podList.isEmpty());
	        parameters.addValue("pods", podList.isEmpty() ? Arrays.asList("") : podList);

	        revenueDetailsList = namedJdbcTemplate.query(
	            FreightManifestQueryUtil.getRevenueDetails_List,  parameters, 
	            new BeanPropertyRowMapper<>(RevenueBean.class)
	        );
	        
	    } catch(Exception e) {
	        e.printStackTrace();
	    }
		
	    return revenueDetailsList;
	}
	
	@Override
	public List<FreightManifestReportBean> getReverseList1(FreightManifestBean freightManifestBean) {
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
		if(freightManifestBean.getVoyageNo()!=null&&!freightManifestBean.getVoyageNo().isEmpty()){
			containerList = jdbcTemplate6.query(FreightManifestQueryUtil.DEFAULT_FUNCTION_GET_REVERSE_LIST1, new Object[] {freightManifestBean.getVoyageNo() },new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
		}else{
			containerList = jdbcTemplate6.query(FreightManifestQueryUtil.GET_REVERSE_LIST1, new Object[] { },new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
		}
		return containerList;
	}
	
	@Override
	public List<FreightManifestReportBean> getGroupInvCAList(FreightManifestBean freightManifestBean) {
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
			if(freightManifestBean.getVoyageNo()!=null&&!freightManifestBean.getVoyageNo().isEmpty()){
				containerList = jdbcTemplate6.query(FreightManifestQueryUtil.GET_GROUP_inv_CA_DTLS, new Object[] {freightManifestBean.getVoyageNo() },new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return containerList;
	}
	
	
	@Override
	public List<FreightManifestReportBean> getReverseListConsolidated(FreightManifestBean freightManifestBean) {
		// TODO Auto-generated method stub
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
		
		if(freightManifestBean.getVoyageNo()!=null&&!freightManifestBean.getVoyageNo().isEmpty()){
			
			String query = "select to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName, vessel_id vesselCode,voyage_no voyageId,  pol as polport,pod as podport, COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit "
					+ "from vw_operation_expenses_consolidated('"+freightManifestBean.getVoyageNo()+"') IE left outer join  Account_head_master A on AH = ACCT_HEAD_CODE  where "
					+ "upper(voucher_no) like ('RMJVT%') and upper(voucher_no) not like ('RMJVTS%') and null_or_empty(voucher_no)=false ";
			
			containerList = jdbcTemplate6.query(query,new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
		}else {
			containerList = jdbcTemplate6.query(FreightManifestQueryUtil.GET_REVERSE_LIST, new Object[] { },new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
		}
		return containerList;
	}
	
	@Override
	public List<FreightManifestReportBean> getReverseList1Consolidated(FreightManifestBean freightManifestBean) {
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
		
		if(freightManifestBean.getVoyageNo()!=null&&!freightManifestBean.getVoyageNo().isEmpty()){
			
			String query = "select to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName, vessel_id vesselCode,voyage_no voyageId,  pol as polport,pod as podport, COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit "
					+ "from vw_operation_expenses_consolidated('"+freightManifestBean.getVoyageNo()+"') IE left outer join  Account_head_master A on AH = ACCT_HEAD_CODE  where "
					+ "upper(voucher_no) like ('RMJVTS%') and null_or_empty(voucher_no)=false ";
			
			containerList = jdbcTemplate6.query(query,new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
		}else{
			containerList = jdbcTemplate6.query(FreightManifestQueryUtil.GET_REVERSE_LIST1, new Object[] { },new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
		}
		return containerList;
	}
	
	@Override
	public List<FreightManifestReportBean> getGroupInvCAListConsolidated(FreightManifestBean freightManifestBean) {
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
			
	        String voyageCode = "";
			
			if (freightManifestBean.getVoyageNo().contains(",")) {
				String voyArr[] = freightManifestBean.getVoyageNo().split(",");
				for(int i=0;i<voyArr.length;i++) {
				if (i == 0) {
					voyageCode = "'" + voyArr[i] + "'";
				} else {
					voyageCode += ",'" + voyArr[i] + "'";
				}
				}
			} else {
				voyageCode = "'" + freightManifestBean.getVoyageNo() + "'";
			}
			
			if(freightManifestBean.getVoyageNo()!=null&&!freightManifestBean.getVoyageNo().isEmpty()){
				
				String query = " with bl as ( "
						+ "select distinct unnest(array_append(string_to_array(other_bl, ','),bl_no::text)) bl_no  from singleinvoice_bl_dtl where voyage in("+voyageCode+") "
						+ "),bls as ( "
						+ "select bolh.bl_no, bolh.loading_no from bill_of_lading_hdr bolh join bl on bl.bl_no=bolh.bl_no   "
						+ ")select ca.fc_advise_no caReqNo,ca.loading_no loadingNo ,sbd.invoice_no invoiceNo,ca.pol ,ca.pod,sh.total totalAmt "
						+ "from correction_advise ca join bls on bls.loading_no=ca.loading_no   "
						+ "left join singleinvoice_bl_dtl sbd on sbd.invoice_no =ca.invoice_no   "
						+ "left join singleinvoice_hdr sh on sh.invoice_no=sbd.invoice_no  "
						+ "where ca.status ='A'  "
						+ "and null_or_empty(sbd.other_bl)=false  "
						+ "and ca.voyage in ("+voyageCode+")";
				
				containerList = jdbcTemplate6.query(query,new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return containerList;
	}

	@Override
	public List<CommonUtilityBean> getDebitNoteDetailsConsolidated(FreightManifestBean freightValue) {
	    List<CommonUtilityBean> Dbean = new ArrayList<>();
	    try {
	        System.out.println("Fetching Debit Note Details for Voyage: " + freightValue.getVoyageNo());

	        JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
	        String voygeNo = "%";
			
			if (freightValue.getVoyageNo().contains(",")) {
				String voyArr[] = freightValue.getVoyageNo().split(",");
				for(int i=0;i<voyArr.length;i++) {
				if (i == 0) {
					voygeNo = "'" + voyArr[i] + "'";
				} else {
					voygeNo += ",'" + voyArr[i] + "'";
				}
				}
			} else {
				voygeNo = "'" + freightValue.getVoyageNo() + "'";
			}

	        // Simple SQL query to fetch debit note details for the given voyage
	        String sql = "SELECT debitnote_no, voyage, SUM(debitnote_amountusd) AS total_debitnote_amount "
	                   + "FROM DEBITNOTE_DTL "
	                   + "WHERE voyage in ("+voygeNo+") "
	                   + "GROUP BY debitnote_no, voyage "
	                   + "ORDER BY debitnote_no, voyage";

	        List<Map<String, Object>> rows = jdbcTemplate6.queryForList(sql);

	        // Iterate through results and add them to the response list
	        for (Map<String, Object> row : rows) {
	            CommonUtilityBean bean = new CommonUtilityBean();
	            bean.setId(String.valueOf(row.get("debitnote_no")));
	            bean.setVoyage_id(String.valueOf(row.get("voyage")));
	            bean.setText(String.valueOf(row.get("total_debitnote_amount"))); // Total amount per debit note
	            Dbean.add(bean);
	        }

	    } catch (Exception e) {
	        System.out.println("Error while fetching debit note details: " + e);
	    }
	    return Dbean;
	}

	
	//temp
	@Override
	public List<FreightManifestReportBean> getContainerListRights(FreightManifestBean freightValue) {
		
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
			System.out.println("getContainerList start");
			String query = null;
			ArrayList containerData = null;
			FreightManifestReportBean freightValue1 = null;
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate6.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			String empid="";
			if("A".equalsIgnoreCase(userFlag)|| userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				empid=userId;
			}
	 
			String pol=freightValue.getPol().replaceAll("'", "");
			String pod=freightValue.getPod().replaceAll("'", "");
			String query2 = "";
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				query2 = " select * from vw_get_freight_manifest_inv_bkup('"+freightValue.getVesselId()+"','"+freightValue.getVoyageNo()+"','"+freightValue.getSectorId()+"','"+freightValue.getSlotId()+"','"+freightValue.getSubSlotCode()+"','"+pol+"','"+pod+"','"+ freightValue.getMloId()+"','"+freightValue.getSailingFromDate()+"','"+freightValue.getSailingToDate()+"') where sectorcode in ('CSC','GALEX','SGS') ";
				System.out.println("Freight Manifest query :"+query2);	
			} else {
				query2 = " select * from vw_get_freight_manifest_inv_bkup('"+freightValue.getVesselId()+"','"+freightValue.getVoyageNo()+"','"+freightValue.getSectorId()+"','"+freightValue.getSlotId()+"','"+freightValue.getSubSlotCode()+"','"+pol+"','"+pod+"','"+freightValue.getMloId()+"','"+freightValue.getSailingFromDate()+"','"+freightValue.getSailingToDate()+"') ";
				System.out.println("Freight Manifest query :"+query2);	
			}
			
			
				  
			//System.out.println("query=" + query2);
			
			containerList = jdbcTemplate6.query(query2, new Object[] { },new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
			/*
			List<Map<String, Object>> rows = jdbcTemplate6.queryForList(query2, new Object[] {});
			System.out.println("rows" + rows.size());
			for (Map row : rows) {
				containerData = new ArrayList(); 
				
				containerData.add(row.get("M20"));
				containerData.add(row.get("M40"));
				containerData.add(row.get("M45")); 
				containerData.add(row.get("D20"));
				containerData.add(row.get("D40"));
				containerData.add(row.get("D45"));
				containerData.add(row.get("R20"));
				containerData.add(row.get("R40"));
				containerData.add(row.get("OOG20"));
				containerData.add(row.get("OOG40"));
				containerData.add(row.get("RI20"));
				containerData.add(row.get("RI40"));
				containerData.add(row.get("flexi_20"));
				containerData.add(row.get("flexi_40"));
				containerData.add(row.get("imco_20"));
				containerData.add(row.get("imco_40"));
				freightValue1.setQuantityList(containerData);
				containerList.add(freightValue1);
			}
			*/
			System.out.println(containerList);
			System.out.println("getContainerList end");
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return containerList;
	}


	@Override
	public List<CommonUtilityBean> getDebitNoteDetails(FreightManifestBean freightValue) {
	    List<CommonUtilityBean> Dbean = new ArrayList<>();
	    try {
	        System.out.println("Fetching Debit Note Details for Voyage: " + freightValue.getVoyageNo());

	        JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
	        String voygeNo = "%";
	        
	        if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
	            voygeNo = freightValue.getVoyageNo();
	        }

	        // Simple SQL query to fetch debit note details for the given voyage
	        String sql = "SELECT debitnote_no, voyage, SUM(debitnote_amountusd) AS total_debitnote_amount "
	                   + "FROM DEBITNOTE_DTL "
	                   + "WHERE voyage = ? "
	                   + "GROUP BY debitnote_no, voyage "
	                   + "ORDER BY debitnote_no, voyage";

	        List<Map<String, Object>> rows = jdbcTemplate6.queryForList(sql, new Object[]{voygeNo});

	        // Iterate through results and add them to the response list
	        for (Map<String, Object> row : rows) {
	            CommonUtilityBean bean = new CommonUtilityBean();
	            bean.setId(String.valueOf(row.get("debitnote_no")));
	            bean.setVoyage_id(String.valueOf(row.get("voyage")));
	            bean.setText(String.valueOf(row.get("total_debitnote_amount"))); // Total amount per debit note
	            Dbean.add(bean);
	        }

	    } catch (Exception e) {
	        System.out.println("Error while fetching debit note details: " + e);
	    }
	    return Dbean;
	}

	@Override
	public FreightManifestResultBean getRevenueReport(FreightManifestBean freightManifestBean) {
		// TODO Auto-generated method stub
		FreightManifestResultBean resultbean =new FreightManifestResultBean();
		List<FreightManifestBean> list =null;
		List<FreightManifestBean> res =new ArrayList();
		List<FreightManifestBean> portWise =new ArrayList();
		List<FreightManifestBean> vesselnameList =new ArrayList();
		List<String> vsl =  new ArrayList();
		List<FreightManifestBean> giInvamtArray =new ArrayList();
		List<FreightManifestBean> swapAmtArray =new ArrayList();
		List<FreightManifestBean> giInvamtArraypol =new ArrayList();
		List<FreightManifestBean> mloWiseArray =new ArrayList();

		try {
			
			int count =0;
			if(count ==0) {
			  double vesselCapacity=0,weight=0,vesselCapacity1=0,weight1=0;
			  String sectorid="",vesselName="",vesselCode="";			  
			  if (freightManifestBean.getSectorId().equals("")) {
				    List<Map<String, Object>> lists = jdbcTemplate.queryForList("select distinct sector_id from voyage where voyage_id in (SELECT unnest(string_to_array("+freightManifestBean.getVoyageId()+", ',')))");
				    List<String> sectorIds = new ArrayList<>();				   
				    for (Map sec : lists) {
				        String sector = (String) sec.get("sector_id");
				        sectorIds.add("" + sector + "");
				    }
				    sectorid = String.join(",", sectorIds);
				} else {
				    sectorid = freightManifestBean.getSectorId();
				}
		   
			   if(!freightManifestBean.getVoyageId().equals("")) {
				   List<Map<String, Object>> rows = jdbcTemplate.queryForList("select * from fn_get_revenue_report_ccg_new("+freightManifestBean.getVoyageId()+")");				   
				 
				   Set<String> uniqueVoyageIds = new HashSet<>();
				   for (Map<String, Object> row : rows) {
					    if (row.containsKey("voyage_id")) { // Ensure key exists
					        String uniqueVoyageId = String.valueOf(row.get("voyage_id")); 
					        if (freightManifestBean.getVoyageId().length() > 4) { 
					            uniqueVoyageIds.add(uniqueVoyageId.substring(0,4)); 
					        }
					    }
					}

					String vessel = uniqueVoyageIds.stream().map(id -> "'" + id + "'").collect(Collectors.joining(","));
				   
					List<Map<String, Object>>  swapAmtList= jdbcTemplate.queryForList("select * from fn_get_revenue_report_ccg_swap("+freightManifestBean.getVoyageId()+")");			

					List<Map<String, Object>>  giInv= jdbcTemplate.queryForList("select * from fn_get_revenue_report_ccg_DF("+freightManifestBean.getVoyageId()+")");			

			
					List<Map<String, Object>>  mloWise= jdbcTemplate.queryForList("select * from fn_get_revenue_report_ccg_mlo("+freightManifestBean.getVoyageId()+")");			

					for(Map mlo :mloWise) {
						FreightManifestBean mloWiselist = new FreightManifestBean();
						mloWiselist.setDfGiInvAmt(convertToDouble(mlo.get("rev_amount")));
						mloWiselist.setTotalteuscoastal(convertToDouble(mlo.get("total_teus")));
						mloWiselist.setTotalAvgMt(convertToDouble(mlo.get("total_weight")));
						mloWiselist.setMloName(mlo.get("mlo").toString());
						mloWiseArray.add(mloWiselist);
					}
					
					
					for (Map giInvs : giInv) {
						FreightManifestBean giInvlist = new FreightManifestBean();
						giInvlist.setDfGiInvAmt(convertToDouble(giInvs.get("dfGiInvAmt")));
						giInvlist.setVoyageNo(giInvs.get("voyage_code").toString());
						giInvamtArray.add(giInvlist);
					}
					//for pol wise
					for (Map giInvpol : giInv) {
						FreightManifestBean giInvlistpol = new FreightManifestBean();
						double giinvamt= convertToDouble(giInvpol.get("dfGiInvAmt"));
						giInvlistpol.setDfGiInvAmt(giinvamt);
						giInvamtArraypol.add(giInvlistpol);
					}
					
					for (Map swap : swapAmtList) {
						FreightManifestBean swaplist = new FreightManifestBean();
						swaplist.setSwapRev(convertToDouble(swap.get("swaprev")));
						swaplist.setVoyageNo(swap.get("voyage_code").toString());
						swapAmtArray.add(swaplist);
					}
					
				   List<Map<String, Object>> lists = jdbcTemplate.queryForList("SELECT TOTAL_CAPACITY, TOTAL_WEIGHT,vm.vessel_name,vs.vessel_code FROM VESSEL_SERVICE_MASTER vs "
				   		+ "left join vessel_master vm on vm.vessel_code =vs.vessel_code WHERE vs.VESSEL_CODE IN ("+vessel+") AND SECTOR_CODE = '"+sectorid+"'");			
				   for (Map list1 : lists) {
					   FreightManifestBean obj2 = new FreightManifestBean();
						vesselCapacity +=  convertToDouble(list1.get("TOTAL_CAPACITY"));
						weight         +=  convertToDouble(list1.get("TOTAL_WEIGHT"));
						vesselName      =  list1.get("vessel_name").toString();
						vesselCapacity1 =  convertToDouble(list1.get("TOTAL_CAPACITY"));
						weight1         =  convertToDouble(list1.get("TOTAL_WEIGHT"));
						vesselCode    =list1.get("vessel_code").toString();
						obj2.setVesselName(vesselName);
						obj2.setVesselTotalWeight(weight1);
						obj2.setVesselTotalCap(vesselCapacity1);
						obj2.setVesselId(vesselCode);
						vesselnameList.add(obj2);
						vsl.add(vesselCode);
					}
				   

				for (int index = 0; index < rows.size(); index++) {
				    Map<String, Object> row = rows.get(index);
				    FreightManifestBean obj = new FreightManifestBean();
				    
				    obj.setPol(row.get("polSeqname") != null ? row.get("polSeqname").toString() : "");
				    obj.setPod(row.get("podseqname") != null ? row.get("podseqname").toString() : "");				    
				    String voyageId = row.get("voyage_id") != null ? row.get("voyage_id").toString() : "";
				    obj.setVoyageNo(voyageId);
				    String[] parts = voyageId.split("-");
				    obj.setVesselName(parts.length > 0 ? parts[0] : "");

					    // Exim Feeder
					    double eximRev = convertToDouble(row.get("eximrev"));
					    double eximTeus = convertToDouble(row.get("eximTues"));
					    double eximWt = convertToDouble(row.get("eximweight"));
					    obj.setTotalteusexim(eximTeus);
					    obj.setMTteusexim(eximWt);
					    obj.setInvamtusdexim(eximRev);
					    obj.setRevperteuexim(eximTeus != 0 ? convertToDouble(eximRev / eximTeus) : 0);
					    obj.setRevpermtexim(eximWt != 0 ? convertToDouble(eximRev / eximWt) : 0);
					    
					    double Eximdfteus = convertToDouble(row.get("dfTues"));
					    double Eximdfmt = convertToDouble(row.get("dfweight"));
					    obj.setEximdfteus(Eximdfteus);
					    obj.setEximdfmt(Eximdfmt);
					    obj.setDfrev(0);
					    obj.setRevperteueximdf(0);
					    obj.setRevpermteximdf(0);
					    
					   
					    obj.setTotalTeusPol(convertToDouble(row.get("totalTeusPol")));
					    obj.setTotalMtPol(convertToDouble(row.get("totalMtPol")));
					    
					    obj.setUnbilled(convertToDouble(row.get("unbilled")));
					    obj.setBilledRev(convertToDouble(row.get("billedRev")));
					    obj.setUnbilledGST(convertToDouble(row.get("unbilledGST")));
					    obj.setEximRevGST(convertToDouble(row.get("eximRevGST")));
					    
					    double vesselAllocation =  eximTeus + Eximdfteus ;
					    obj.setTotalAvgTeus(vesselAllocation);
					    
					    double vesselWeight =  eximWt + Eximdfmt ;
					    obj.setTotalAvgMt(vesselWeight);
					    
					    for (int i = 0; i < vsl.size(); i++) {
					        if (vsl.get(i).equalsIgnoreCase(obj.getVesselName())) {
					            double vesselTeusPer = Math.round(vesselAllocation * 100) / vesselnameList.get(i).getVesselTotalCap();
					            vesselTeusPer = Math.round(vesselTeusPer * 100.0) / 100.0;
					            obj.setVesselAllocationTeusPer(vesselTeusPer);
					            
					            double vesselMtPer = Math.round(vesselWeight * 100) / vesselnameList.get(i).getVesselTotalWeight();
					            vesselMtPer = Math.round(vesselMtPer * 100.0) / 100.0;
					            obj.setVesselAllocationMtPer(vesselMtPer);
					        }
					    }
					    res.add(obj);
				   
				    }	
			   }

				List<Map<String, Object>> rows2 =jdbcTemplate.queryForList("select * from fn_get_revenue_report_port_wise_new("+freightManifestBean.getVoyageId()+")");
				
				for(Map row2:rows2) {
					FreightManifestBean obj2 = new FreightManifestBean();
					if(row2.get("polseqname").toString() !="") {
						obj2.setPol(row2.get("polseqname").toString());
					}else {
						obj2.setPol("");
					}
					if(row2.get("podseqname").toString() !="") {
						obj2.setPod(row2.get("podseqname").toString());
					}else {
						obj2.setPod("");
					}
					double  eximRev =convertToDouble(row2.get("eximrev"));
					double eximTeus=convertToDouble(row2.get("eximTues"));
					double eximWt=convertToDouble(row2.get("eximweight"));
					obj2.setTotalteusexim(eximTeus);
					obj2.setMTteusexim(eximWt);
					obj2.setInvamtusdexim(eximRev);
					
					if (eximTeus != 0) {
						obj2.setRevperteuexim(convertToDouble(eximRev / eximTeus)); 
					} else {
						obj2.setRevperteuexim(0); 
					}
					if(eximWt != 0) {
						obj2.setRevpermtexim(convertToDouble(eximRev/eximWt));
					}else {
						obj2.setRevpermtexim(0);  
					}
					
					double  Eximdfteus=convertToDouble(row2.get("dfTues"));
					double  Eximdfmt=convertToDouble(row2.get("dfweight"));
					double  Dfrev=convertToDouble(row2.get("dfinvamt"));
					
					obj2.setEximdfteus(Eximdfteus);
					obj2.setEximdfmt(Eximdfmt);
					obj2.setDfrev(Dfrev);
					if(Eximdfteus !=0) {
						obj2.setRevperteueximdf(convertToDouble(Dfrev / Eximdfteus));  
					}else {
						obj2.setRevperteueximdf(0);  
					}
					if(Eximdfmt !=0) {
						obj2.setRevpermteximdf(convertToDouble(Dfrev / Eximdfmt));
					}else {
						obj2.setRevpermteximdf(0);
					}	
					
					obj2.setTotalTeusPol(convertToDouble(row2.get("totalTeusPol")));
					obj2.setTotalMtPol(convertToDouble(row2.get("totalMtPol")));
					
					obj2.setUnbilled(convertToDouble(row2.get("unbilled")));
				    obj2.setBilledRev(convertToDouble(row2.get("billedRev")));				    

				    
					double vesselAllocation =eximTeus + Eximdfteus ;
					obj2.setTotalAvgTeus(vesselAllocation);
					
					double vesselWeight = eximWt + Eximdfmt;
					obj2.setTotalAvgMt(vesselWeight);
					
					double vesselTeusPer = Math.round(vesselAllocation /vesselCapacity * 100);
					obj2.setVesselAllocationTeusPer(vesselTeusPer);
					
					double vesselMtPer =Math.round(vesselWeight/weight * 100);
					obj2.setVesselAllocationMtPer(vesselMtPer);
					
					portWise.add(obj2);	

				}
				
				
				  Set<String> ccgPol = new LinkedHashSet<>(res.stream()
	                      .map(FreightManifestBean::getPol)
	                      .collect(Collectors.toList()));

	               String result = String.join(" - ", ccgPol);
	               
	               Set<String> portWisepol = new LinkedHashSet<>(portWise.stream()
	                       .map(FreightManifestBean::getPol)
	                       .collect(Collectors.toList()));
	                String result3 = String.join(" - ", portWisepol);	               
//	        
	            resultbean.setCcgPol(result); 
	            resultbean.setPortWisePol(result3);	            
				resultbean.setCcgList(res);
				resultbean.setGiAmtList(giInvamtArray);
				resultbean.setGiAmtListpol(giInvamtArraypol);
				resultbean.setSwapList(swapAmtArray);
				resultbean.setPortWiseList(portWise);
				resultbean.setVesselNameList(vesselnameList);
				resultbean.setMloList(mloWiseArray);
			}else {
				resultbean.setMessage("Please select Valid Completion date based on voyages");
			}
			
			
		} catch (Exception e) {
			System.out.println(e);
//			LOGGER.error("Error in s", e);
		}
		return resultbean;
	}
	
	private Double convertToDouble(Object value) {
	    if (value == null) {
	        return 0.0; // Default value if null
	    }
	    double doubleValue;
	    if (value instanceof BigDecimal) {
	        doubleValue = ((BigDecimal) value).doubleValue(); // Convert BigDecimal to Double
	    } else if (value instanceof Number) {
	        doubleValue = ((Number) value).doubleValue(); // Handle other numeric types (e.g., Long, Double)
	    } else {
	        throw new IllegalArgumentException("Value cannot be converted to Double: " + value);
	    }
	    // Round to 2 decimal places
	    BigDecimal roundedValue = BigDecimal.valueOf(doubleValue).setScale(2, RoundingMode.HALF_UP);
	    return roundedValue.doubleValue();
	}


	@Override
	public List sectorBasedVessel(String sectorId) {
		
	List lFreightManifest = new ArrayList();
	
	try {
		
		if (sectorId.contains(",")) {
			String secArr[] = sectorId.split(",");
			for(int i=0;i<secArr.length;i++) {
			if (i == 0) {
				sectorId = "'" + secArr[i] + "'";
			} else {
				sectorId += ",'" + secArr[i] + "'";
			}
			}
		} else {
			sectorId = "'" + sectorId + "'";
		}
		
		String Query = "select vm.vessel_code,vm.vessel_code||' - '||vm.vessel_name as vessel_name from vessel_service_master vsm "
				+ " join vessel_master vm on vm.vessel_code = vsm.vessel_code where vsm.sector_code in ("+ sectorId +") order by vm.vessel_name";
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		
		for (Map row : rows) {
			FreightManifestBean bean = new FreightManifestBean();
			bean.setId((String) row.get("vessel_code"));
			bean.setText((String) row.get("vessel_name"));
			lFreightManifest.add(bean);
		}

	} catch (DataAccessException e) {
		e.printStackTrace();
	}
	return lFreightManifest;}


	@Override
	public LoadingSummaryResultBean getVoyagePortList(String voyageCode, boolean isAgent, String portList) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryBean polobjbean = null;
		LoadingSummaryBean podobjbean = null;
		List<Map<String, Object>> polrows = null;
		List<Map<String, Object>> podrows = null;
		List<LoadingSummaryBean> alPolList = new ArrayList<>();
		List<LoadingSummaryBean> alPodList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String resQuery = "";

		try {
			
			if (voyageCode.contains(",")) {
				String voyArr[] = voyageCode.split(",");
				for(int i=0;i<voyArr.length;i++) {
				if (i == 0) {
					voyageCode = "'" + voyArr[i] + "'";
				} else {
					voyageCode += ",'" + voyArr[i] + "'";
				}
				}
			} else {
				voyageCode = "'" + voyageCode + "'";
			}

			if (!isAgent ){
				if( portList!=null  && !portList.isEmpty() && !portList.equalsIgnoreCase("''") ){
					if(userDetails.getCompanyCode().matches("C0028")){
						String query = "";
						if (userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E743") 
								|| userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347") || userDetails.getUserId().equalsIgnoreCase("E829") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416")
								 || userDetails.getUserId().equalsIgnoreCase("E989") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") 
								 || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245")  || userDetails.getUserId().equalsIgnoreCase("E1452")
								 || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1144") || userDetails.getUserId().equalsIgnoreCase("E1352") || userDetails.getUserId().equalsIgnoreCase("E1401")) {
							query = "and (case when (select count(*) from voyage vt where (vt.sector_id in('CIX','GALEX','ADHOC','ADHOC (SIN)','CISC','AES','SGS','ADHOC-SPICT','CSC','CUL- ADHOC','EBS','COSMOS','ADHOC','COSMOS','SMX','FMS','FAD','FAM','FAS') or null_or_empty(vt.mktg_flag,'')='SIN-MKTG') and vt.voyage_id in ("+ voyageCode +"))>0 then 1=1 else  ( from_port_id in (" + portList + ") ) end)";
						} else {
							query = "and (case when (select count(*) from voyage vt where vt.sector_id in('CIX','GALEX','AES','ADHOC (SIN)','SGS','ADHOC-SPICT') and vt.voyage_id in ("+ voyageCode +")) > 0 then 1=1 else  ( from_port_id in (" + portList + ") ) end)";
						}
						
						resQuery = "select distinct from_port_id from voyage_port,port_master "
								+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
								+ "and voyage_id in ("+ voyageCode +") "+query+" order by from_port_id asc";
						
						polrows = jdbcTemplate.queryForList(resQuery);
						
					}else{
						
						resQuery = "select distinct from_port_id from voyage_port,port_master "
								+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
								+ "and voyage_id in ("+ voyageCode +") and  ( from_port_id in (" + portList + ") ) order by from_port_id asc";
						
						polrows = jdbcTemplate.queryForList(resQuery);
						
					}
				}else{
					if (userDetails.getUserId().equalsIgnoreCase("E668")) {
						
						resQuery = "select distinct from_port_id from voyage_port,port_master "
								+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
								+ "and voyage_id in ("+ voyageCode +") and  ( from_port_id in ('AEJE1','AEJE2','AEJE3','AEJE4','JEA ANCH') ) order by from_port_id asc";
						
						polrows = jdbcTemplate.queryForList(resQuery);
						
					} else {
						
						resQuery = "select distinct from_port_id from voyage_port,port_master "
								+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
								+ "and voyage_id in ("+ voyageCode +") order by from_port_id asc";
								
						polrows = jdbcTemplate.queryForList(resQuery);
						
					}
				}
				podrows = jdbcTemplate.queryForList("select distinct from_port_id from voyage_port,port_master where from_port_id = port_code and voyage_id in ("+ voyageCode +") order by from_port_id asc");	
				
				
			}else if (isAgent && !portList.equalsIgnoreCase(null) ) {
				
				resQuery = "select distinct from_port_id from voyage_port,port_master "
						+ "where from_port_id = port_code and (IS_NEXT_VOYAGE is null or IS_NEXT_VOYAGE != 'Y') "
						+ "and voyage_id in ("+ voyageCode +") and  ( from_port_id in (" + portList + ") ) order by from_port_id asc";
				
				polrows = jdbcTemplate.queryForList(resQuery);
				podrows = jdbcTemplate.queryForList("select distinct from_port_id from voyage_port,port_master where from_port_id = port_code and voyage_id in ("+ voyageCode +") order by from_port_id asc");
			}

			for (Map row : polrows) {
				polobjbean = new LoadingSummaryBean();
				String from_port_id = String.valueOf(row.get("from_port_id"));
				polobjbean.setId(from_port_id);
				polobjbean.setText(from_port_id);
				polobjbean.setPortSeqid(from_port_id);
				alPolList.add(polobjbean);
			}
			objResultBean.setListPolList(alPolList);

			for (Map row1 : podrows) {
				podobjbean = new LoadingSummaryBean();
				String from_port_id = String.valueOf(row1.get("from_port_id"));
				podobjbean.setId(from_port_id);
				podobjbean.setText(from_port_id);
				podobjbean.setPortSeqid(from_port_id);
				alPodList.add(podobjbean);
			}

			objResultBean.setListPodList(alPodList);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;

	}


	@Override
	public List<FreightManifestReportBean> getContainerListConsolidated(FreightManifestBean freightValue) {
		
		List<FreightManifestReportBean> containerList = new ArrayList<>();
		try {
			
			System.out.println("getContainerList start");
			String query = null;
			ArrayList containerData = null;
			FreightManifestReportBean freightValue1 = null;
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			String empid="";
			if("A".equalsIgnoreCase(userFlag)|| userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				empid=userId;
			}
	 
			String pol = freightValue.getPol().replaceAll("'", "");
			String pod = freightValue.getPod().replaceAll("'", "");
			String voyageNo = freightValue.getVoyageNo().replaceAll("'", "");
			String vessel = freightValue.getVesselId().replaceAll("'", "");
			String sector = freightValue.getSectorId().replaceAll("'", "");
			String slot = freightValue.getSlotId().replaceAll("'", "");
			String subSlot = freightValue.getSubSlotCode().replaceAll("'", "");
			String mlo = freightValue.getMloId().replaceAll("'", "");
			
			String query2 = "";
			
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				query2 = " select * from vw_get_freight_manifest_Consolidated('"+freightValue.getVesselId()+"','"+freightValue.getVoyageNo()+"','"+freightValue.getSectorId()+"','"+freightValue.getSlotId()+"','"+freightValue.getSubSlotCode()+"','"+pol+"','"+pod+"','"+freightValue.getMloId()+"','"+empid+"','"+freightValue.getSailingFromDate()+"','"+freightValue.getSailingToDate()+"','"+freightValue.getVoucherFromDate()+"','"+freightValue.getVoucherToDate() +"') where sectorcode in ('CSC','GALEX','SGS') ";
				System.out.println("Freight Manifest query :"+query2);	
			} else {
				query2 = " select * from vw_get_freight_manifest_Consolidated('"+freightValue.getVesselId()+"','"+freightValue.getVoyageNo()+"','"+freightValue.getSectorId()+"','"+freightValue.getSlotId()+"','"+freightValue.getSubSlotCode()+"','"+pol+"','"+pod+"','"+freightValue.getMloId()+"','"+empid+"','"+freightValue.getSailingFromDate()+"','"+freightValue.getSailingToDate()+"','"+freightValue.getVoucherFromDate()+"','"+freightValue.getVoucherToDate() +"') ";
				System.out.println("Freight Manifest query :"+query2);	
			}
			
			containerList = jdbcTemplate.query(query2, new Object[] { },new BeanPropertyRowMapper<>(FreightManifestReportBean.class));
			
			System.out.println(containerList);
			System.out.println("getContainerList end");
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return containerList;
	}


	@Override
	public ArrayList getPortListConsolidated(FreightManifestBean freightValue,
			FreightManifestResultBean freightManifestReportBean) {
		ResultSet rs1 = null;
		
		ArrayList portList = new ArrayList();
		
		String slot = "",mlo = "", sector = "";
		int twentys = 0;
		int fortys = 0;
		int total = 0;
		String strTwentys = null;
		String strFortys = null;
		String strTotal = null;
		int totTwenty = 0;
		int totForty = 0;
		int grandTotal = 0;
		String joinQuery ="";
		
		try{
			
		String voygeNo = "",vessel="",subSlot="",pol="",pod="";
		
		if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
			
			if (freightValue.getVoyageNo().contains(",")) {
				String voyArr[] = freightValue.getVoyageNo().split(",");
				for(int i=0;i<voyArr.length;i++) {
				if (i == 0) {
					voygeNo = "'" + voyArr[i] + "'";
				} else {
					voygeNo += ",'" + voyArr[i] + "'";
				}
				}
			} else {
				voygeNo = "'" + freightValue.getVoyageNo() + "'";
			}
			
		}
		
		if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {

			if (freightValue.getVesselId().contains(",")) {
				String vesArr[] = freightValue.getVesselId().split(",");
				for(int i=0;i<vesArr.length;i++) {
				if (i == 0) {
					vessel = "'" + vesArr[i] + "'";
				} else {
					vessel += ",'" + vesArr[i] + "'";
				}
				}
			} else {
				vessel = "'" + freightValue.getVesselId() + "'";
			}
			
		}

		if (freightValue.getSectorId() != null && !freightValue.getSectorId().trim().isEmpty()) {

			if (freightValue.getSectorId().contains(",")) {
				String secArr[] = freightValue.getSectorId().split(",");
				for (int i = 0; i < secArr.length; i++) {
					if (i == 0) {
						sector = "'" + secArr[i] + "'";
					} else {
						sector += ",'" + secArr[i] + "'";
					}
				}
			} else {
				sector = "'" + freightValue.getSectorId() + "'";
			}

		}

		if (freightValue.getSlotId() != null && !freightValue.getSlotId().trim().isEmpty()) {

			if (freightValue.getSlotId().contains(",")) {
				String slotArr[] = freightValue.getSlotId().split(",");
				for (int i = 0; i < slotArr.length; i++) {
					if (i == 0) {
						slot = "'" + slotArr[i] + "'";
					} else {
						slot += ",'" + slotArr[i] + "'";
					}
				}
			} else {
				slot = "'" + freightValue.getSlotId() + "'";
			}
		}

		if ((!"".equals(freightValue.getMloId())) && (!"null".equals(freightValue.getMloId()))
				&& (freightValue.getMloId() != null)) {

			if (freightValue.getMloId().contains(",")) {
				String mloArr[] = freightValue.getMloId().split(",");
				for (int i = 0; i < mloArr.length; i++) {
					if (i == 0) {
						mlo = "'" + mloArr[i] + "'";
					} else {
						mlo += ",'" + mloArr[i] + "'";
					}
				}
			} else {
				mlo = "'" + freightValue.getMloId() + "'";
			}

		}
		
		String whrCon = "";
		
		if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
			whrCon += " and sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
		}

		if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
			whrCon += " and sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
		}
		
		boolean vfrmDt=false,vToDt=false;
		
		if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
			vfrmDt=true;
		}

		if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
			vToDt=true;
		}
		
		if(vfrmDt || vToDt) {
			joinQuery = " left join vsi_si_amount inv on inv.loading_no=a.loading_id  and inv.pol=a.pol and inv.pod=null_or_empty(a.fpod,a.pod)  "
					+ " and originalbl not like '%A'  left join vsi_gi_amount1 ginv on ginv.loading_no=a.loading_id ";  
		}
		
		if(vfrmDt && vToDt){
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				whrCon += " and ((inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
			}
	
			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				whrCon += " and inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
			}
	
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				whrCon += " or (ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
			}
	
			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				whrCon += " and ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')))";
			}
		}
		
		if(vfrmDt){
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				whrCon += " and (inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
			}
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				whrCon += " or ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY'))";
			}
		}
		
		if(vToDt){
			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				whrCon += " and (inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";
			}
			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				whrCon += " or ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
			}
		}
		
		if (freightValue.getSubSlotCode() != null && !freightValue.getSubSlotCode().trim().isEmpty()) {
			System.out.println("iff sub slot "+freightValue.getSubSlotCode());
			
			if (freightValue.getSubSlotCode().contains(",")) {
				String subslotArr[] = freightValue.getSubSlotCode().split(",");
				for(int i=0;i<subslotArr.length;i++) {
				if (i == 0) {
					subSlot = "'" + subslotArr[i] + "'";
				} else {
					subSlot += ",'" + subslotArr[i] + "'";
				}
				}
			} else {
				subSlot = "'" + freightValue.getSubSlotCode() + "'";
			}
		}

		if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
			
			/*
			 * if (freightValue.getPol().contains(",")) { String polArr[] =
			 * freightValue.getPol().split(","); for(int i=0;i<polArr.length;i++) { if (i ==
			 * 0) { pol = "'" + polArr[i] + "'"; } else { pol += ",'" + polArr[i] + "'"; } }
			 * } else { pol = "'" + freightValue.getPol() + "'"; }
			 */
			
			whrCon += " and a.pol in(" + freightValue.getPol() + ") "; // Where Condition for POL
		}
		
		if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
			
			/*
			 * if (freightValue.getPod().contains(",")) { String podArr[] =
			 * freightValue.getPod().split(","); for(int i=0;i<podArr.length;i++) { if (i ==
			 * 0) { pod = "'" + podArr[i] + "'"; } else { pod += ",'" + podArr[i] + "'"; } }
			 * } else { pod = "'" + freightValue.getPod() + "'"; }
			 */
			
			whrCon += " and a.pod in(" + freightValue.getPod() + ") "; // Where Condition for POD
		}
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
		String userFlag = jdbcTemplate6.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
		
		if(userFlag!=null && userFlag.equalsIgnoreCase("A") || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
			String[] userPort = userDetails.getUserPortList();
			String portListUsr = "";
			for(int i=0; i< userPort.length; i++){
				portListUsr += "'"+userPort[i]+"',";
			}
			if(portListUsr != ""){
				portListUsr += "''";
			}
			
			whrCon +=" and a.pol in("+portListUsr+") ";
		}
		
		if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
			whrCon += " and voy.sector_id in ('CSC','GALEX','SGS') ";
		}

		voygeNo = voygeNo.isEmpty() ? "":voygeNo;
		vessel = vessel.isEmpty() ? "":vessel;
		sector = sector.isEmpty() ? "":sector;
		slot = slot.isEmpty() ? "":slot;
		subSlot = subSlot.isEmpty() ? "":subSlot;
		mlo = mlo.isEmpty() ? "":mlo;
		System.out.println("WHERE CONDITION: "+whrCon);
		
//	Object[] paramsDtl = new Object[] { vessel,voygeNo,CommonExcelUtils.checkEmptyString(freightValue.getSlotAc()) + '%', freightValue.getMloId() + "%", freightValue.getSectorId() + "%",subSlot };
		
//		String paramQuery = "  JOIN voyage voy ON a.voyage_id = voy.voyage_id "
//				+" JOIN vessel_master v ON v.vessel_code = voy.vessel_id "
//				+" WHERE   a.approved_by is not null and (null_or_empty("+ vessel +") or vessel_code in ("+ vessel +"))  and (null_or_empty("+ voygeNo +") or a.VOYAGE_ID in ("+ voygeNo +")) "
//				+" and (null_or_empty("+ slot +") or get_company(a.slot_code) in ("+ slot +")) and (null_or_empty("+ mlo +") or a.mlo in ("+ mlo +")) and (null_or_empty("+ sector +") or voy.sector_id in ("+ sector +")) and (null_or_empty("+ subSlot +") or a.subslot in ("+ subSlot +")) ";
	
		String paramQuery = 
			    " JOIN voyage voy ON a.voyage_id = voy.voyage_id " +
			    " JOIN vessel_master v ON v.vessel_code = voy.vessel_id " +
			    " WHERE a.approved_by IS NOT NULL" +
			    (vessel != null && !vessel.isEmpty() 
			        ? " AND vessel_code IN (" + vessel + ")" 
			        : "") +
			    (voygeNo != null && !voygeNo.isEmpty() 
			        ? " AND a.VOYAGE_ID IN (" + voygeNo + ")" 
			        : "") +
			    (slot != null && !slot.isEmpty() 
			        ? " AND get_company(a.slot_code) IN (" + slot + ")" 
			        : "") +
			    (mlo != null && !mlo.isEmpty() 
			        ? " AND a.mlo IN (" + mlo + ")" 
			        : "") +
			    (sector != null && !sector.isEmpty() 
			        ? " AND voy.sector_id IN (" + sector + ")" 
			        : "") +
			    (subSlot != null && !subSlot.isEmpty() 
			        ? " AND a.subslot IN (" + subSlot + ")" 
			        : "");

		
		System.out.println("vessel: "+vessel);
		System.out.println("voyage: "+voygeNo);
		System.out.println("slot: "+slot);
		System.out.println("mlo: "+mlo);
		System.out.println("sector: "+sector);
		System.out.println("pol: "+pol);
		System.out.println("pod: "+pod);
		System.out.println("slot wise Total teus "+FreightManifestQueryUtil.GET_SLOT_LIST_NEW1 +joinQuery+paramQuery+ whrCon+ " group by a.POL, a.POD,SIMCompanyName(a.slot_code)  ORDER BY a.POL, a.POD,SIMCompanyName(a.slot_code) asc");

		List<Map<String, Object>> rows = jdbcTemplate6.queryForList(FreightManifestQueryUtil.GET_SLOT_LIST_NEW1 + joinQuery + paramQuery + whrCon
				+ " group by a.POL, a.POD,SIMCompanyName(a.slot_code)  ORDER BY a.POL, a.POD,SIMCompanyName(a.slot_code) asc");
		List<Object> distinctVal = rows.stream().map(o -> o.get("slot_name"))
	            .distinct().collect(Collectors.toList());
		ArrayList<String> slotNames = (ArrayList) distinctVal.stream()
                .map( Object::toString )
                .collect( Collectors.toList() );
		Collections.sort(slotNames);
		freightManifestReportBean.setSlotList(slotNames);
		freightManifestReportBean.setLoadingList(slotNames);
		
		ArrayList totalTues =null;
		boolean firstRecord=true;
		FreightManifestReportBean freightValue1 =null;
			String polPrev="",podPrev="";
			int slotLastIndx=0;
			
			freightValue1 =new FreightManifestReportBean();
			 totalTues = new ArrayList();
			if (rows != null && rows.size() > 0) {
				for (Map row : rows) {
					String slotName1=String.valueOf(row.get("slot_name")).trim();
					pol=String.valueOf(row.get("pol")).trim();
					pod=String.valueOf(row.get("pod")).trim();
								
						if((pol.equals(polPrev) && pod.equals(podPrev))||(firstRecord)){
							if(firstRecord){
								freightValue1.setPol(pol);
								freightValue1.setPod(pod);
								freightValue1.setPrevPol("");
								firstRecord=false;
							}
							for(int i=slotLastIndx;i<slotNames.size();i++){
								if(slotNames.get(i).equals(slotName1)){
									twentys = Integer.parseInt(toDouble(String.valueOf(row.get("tues20"))));
									fortys = Integer.parseInt(toDouble(String.valueOf(row.get("tues40"))));
									total = Integer.parseInt(toDouble(String.valueOf(row.get("tues"))));

									totalTues.add(twentys);
									totalTues.add(fortys);
									totalTues.add(total);
									slotLastIndx=i+1;
									break;								
								}else{
									strTwentys = "0";
									strFortys = "0";
									strTotal = "0";
									twentys = 0;
									fortys = 0;
									total = (1 * twentys) + (2 * fortys);
									totalTues.add(strTwentys);
									totalTues.add(strFortys);
									totalTues.add(strTotal);
								}
							}
							
							
						}else{
							
							
							if(slotLastIndx<slotNames.size()){
								for(int i=slotLastIndx;i<slotNames.size();i++){
								
										strTwentys = "0";
										strFortys = "0";
										strTotal = "0";
										twentys = 0;
										fortys = 0;
										total = (1 * twentys) + (2 * fortys);
										totalTues.add(strTwentys);
										totalTues.add(strFortys);
										totalTues.add(strTotal);									
								}							
							}
							totalTues.add(String.valueOf(totTwenty));
							totalTues.add(String.valueOf(totForty));
							totalTues.add(String.valueOf(grandTotal));
							
							freightValue1.setSlotTotal(totalTues);
							freightValue1.setSlotACName(StringUtils.collectionToCommaDelimitedString(slotNames));							
							portList.add(freightValue1);
							
							freightValue1 =new FreightManifestReportBean();
							totalTues = new ArrayList();
							slotLastIndx=0;
							totTwenty = 0;
							totForty = 0;
							grandTotal = 0;
							
							freightValue1.setPol(pol);
							freightValue1.setPod(pod);
							freightValue1.setPrevPol("");
							for(int i=slotLastIndx;i<slotNames.size();i++){
								if(slotNames.get(i).equals(slotName1)){
									twentys = Integer.parseInt(toDouble(String.valueOf(row.get("tues20"))));
									fortys = Integer.parseInt(toDouble(String.valueOf(row.get("tues40"))));
									total = Integer.parseInt(toDouble(String.valueOf(row.get("tues"))));

									totalTues.add(twentys);
									totalTues.add(fortys);
									totalTues.add(total);
									slotLastIndx=i+1;
									break;								
								}else{
									strTwentys = "0";
									strFortys = "0";
									strTotal = "0";
									twentys = 0;
									fortys = 0;
									total = (1 * twentys) + (2 * fortys);
									totalTues.add(strTwentys);
									totalTues.add(strFortys);
									totalTues.add(strTotal);
								}
							}
							
						}	
					
					polPrev=pol;podPrev=pod;
					totTwenty = totTwenty + twentys;
					totForty = totForty + fortys;
					grandTotal = grandTotal + total;
				}
				if(slotLastIndx<slotNames.size()){
					for(int i=slotLastIndx;i<slotNames.size();i++){
					
							strTwentys = "0";
							strFortys = "0";
							strTotal = "0";
							twentys = 0;
							fortys = 0;
							total = (1 * twentys) + (2 * fortys);
							totalTues.add(strTwentys);
							totalTues.add(strFortys);
							totalTues.add(strTotal);									
					}							
				}
				totalTues.add(String.valueOf(totTwenty));
				totalTues.add(String.valueOf(totForty));
				totalTues.add(String.valueOf(grandTotal));
				freightValue1.setSlotTotal(totalTues);
				freightValue1.setSlotACName(StringUtils.collectionToCommaDelimitedString(slotNames));							
				portList.add(freightValue1);
			}		
		}catch(Exception e ){
			e.printStackTrace();
		}			

		return portList;
		
	}


	@Override
	public List<CommonUtilityBean> getGeneralInvoiceDetailsConsolidated(FreightManifestBean freightValue) {
		List<CommonUtilityBean> lbean=new ArrayList<>();
		try {
			
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);
			
			String voygeNo = "%",vessel="%",sector = "%",pol="%",pod="%",whrCon="";
			
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {
				
				if (freightValue.getVoyageNo().contains(",")) {
					String voyArr[] = freightValue.getVoyageNo().split(",");
					for(int i=0;i<voyArr.length;i++) {
					if (i == 0) {
						voygeNo = "'" + voyArr[i] + "'";
					} else {
						voygeNo += ",'" + voyArr[i] + "'";
					}
					}
				} else {
					voygeNo = "'" + freightValue.getVoyageNo() + "'";
				}
				
			}
			
			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {

				if (freightValue.getVesselId().contains(",")) {
					String vesArr[] = freightValue.getVesselId().split(",");
					for(int i=0;i<vesArr.length;i++) {
					if (i == 0) {
						vessel = "'" + vesArr[i] + "'";
					} else {
						vessel += ",'" + vesArr[i] + "'";
					}
					}
				} else {
					vessel = "'" + freightValue.getVesselId() + "'";
				}
				
			}

			if (freightValue.getSectorId() != null && !freightValue.getSectorId().trim().isEmpty()) {

				if (freightValue.getSectorId().contains(",")) {
					String secArr[] = freightValue.getSectorId().split(",");
					for (int i = 0; i < secArr.length; i++) {
						if (i == 0) {
							sector = "'" + secArr[i] + "'";
						} else {
							sector += ",'" + secArr[i] + "'";
						}
					}
				} else {
					sector = "'" + freightValue.getSectorId() + "'";
				}

			}
			
			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				
				/*
				 * if (freightValue.getPol().contains(",")) { String polArr[] =
				 * freightValue.getPol().split(","); for(int i=0;i<polArr.length;i++) { if (i ==
				 * 0) { pol = "'" + polArr[i] + "'"; } else { pol += ",'" + polArr[i] + "'"; } }
				 * } else { pol = "'" + freightValue.getPol() + "'"; }
				 */
				
				whrCon += " and hdr.pol in(" + freightValue.getPol() + ") "; // Where Condition for POL
			}
			
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				
				/*
				 * if (freightValue.getPod().contains(",")) { String podArr[] =
				 * freightValue.getPod().split(","); for(int i=0;i<podArr.length;i++) { if (i ==
				 * 0) { pod = "'" + podArr[i] + "'"; } else { pod += ",'" + podArr[i] + "'"; } }
				 * } else { pod = "'" + freightValue.getPod() + "'"; }
				 */
				
				whrCon += " and hdr.pod in(" + freightValue.getPod() + ") "; // Where Condition for POD
			}
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate6.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			if(userFlag.equalsIgnoreCase("A") || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				String[] userPort = userDetails.getUserPortList();
				String portListUsr = "";
				for(int i=0; i< userPort.length; i++){
					portListUsr += "'"+userPort[i]+"',";
				}
				if(portListUsr != ""){
					portListUsr += "''";
				}
				
				whrCon +=" and hdr.pol in("+portListUsr+") ";
			}
			
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				whrCon += " and dtl.sector in ('CSC','GALEX','SGS') ";
			}

			voygeNo = voygeNo.isEmpty() ? "":voygeNo;
			vessel = vessel.isEmpty() ? "":vessel;
			sector = sector.isEmpty() ? "":sector;
			System.out.println("WHERE CONDITION: "+whrCon);
			
			 if ( freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty() && StringUtils.isEmpty(freightValue.getSlotId()) && StringUtils.isEmpty(freightValue.getMloId())
					&& StringUtils.isEmpty(freightValue.getSailingFromDate()) && StringUtils.isEmpty(freightValue.getSailingToDate())
					&& StringUtils.isEmpty(freightValue.getVoucherFromDate()) && StringUtils.isEmpty(freightValue.getVoucherToDate())) { 
				 
				System.out.println("for GI amount without BL related ");
				
				String Query1 = "select coalesce(sum(dtl.BC_AMOUNT),0)  as bc_amount,hdr.invoice_no,get_company(hdr.customer) customer,hdr.subject,dtl.voyage voyageid,null_or_empty(null_or_empty(gcn.cnno,gcnn.cnno),0) cnno ,null_or_empty(null_or_empty(gcn.cnbcamt,gcnn.cnbcamt),0) cnbcamt   "
						+ "from GENERALINVOICE_HDR hdr  "
						+ "join generalinvoice_dtl dtl on hdr.invoice_no= dtl.invoice_no "
						+ "left join (select string_agg(ch.creditnote_no  ,',') cnno,creditnote_invoice_no ,sum(creditnote_amountusd) cnbcamt,ctd.voyage  from creditnote_hdr ch  join  CREDITNOTE_TEMP_DTL ctd on ctd.creditnote_no=ch.creditnote_no group by creditnote_invoice_no,ctd.voyage) gcn on gcn.creditnote_invoice_no =hdr.invoice_no  and (dtl.voyage = gcn.voyage and null_or_empty(gcn.voyage)=false) "
						+ "left join (select string_agg(creditnote_no  ,',') cnno,creditnote_invoice_no ,sum(bc_amount) cnbcamt from creditnote_hdr  group by creditnote_invoice_no) gcnn on gcnn.creditnote_invoice_no =hdr.invoice_no "
						+ "where blrelated='N' "
						+ (voygeNo != null && !voygeNo.isEmpty() ? " AND dtl.voyage IN (" + voygeNo + ")" : "")
						+ (sector != null && !sector.isEmpty() ? " AND dtl.sector IN (" + sector + ")" : "")
						+ " and dtl.BC_AMOUNT <>0 and dtl.BC_AMOUNT is not null and particulars  not in (select tax_account_id from tax)  ";
				
				List<Map<String, Object>> rows = jdbcTemplate6.queryForList(Query1 + whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  order by hdr.invoice_no,dtl.voyage ");				
				System.out.println(Query1 + whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  order by hdr.invoice_no,dtl.voyage ");
				
				for (Map row : rows) {
					CommonUtilityBean bean =new CommonUtilityBean();
					bean.setId(String.valueOf(row.get("invoice_no")));
					bean.setText(String.valueOf(row.get("bc_amount")));
					bean.setMloName(String.valueOf(row.get("customer")));				 
					bean.setSubject(String.valueOf(row.get("subject")));
					bean.setVoyage_id(String.valueOf(row.get("voyageid")));
					bean.setCnNo(String.valueOf(row.get("cnno")));
					bean.setCnAmt(Double.parseDouble( String.valueOf(row.get("cnbcamt")) ) );
					lbean.add(bean);
				}
		 	}else if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(freightValue.getSectorId()))) {
		 		
		 		String Query1 = "select coalesce(sum(dtl.BC_AMOUNT),0)  as bc_amount,hdr.invoice_no,get_company(hdr.customer) customer,hdr.subject,dtl.voyage voyageid,null_or_empty(null_or_empty(gcn.cnno,gcnn.cnno),0) cnno ,null_or_empty(null_or_empty(gcn.cnbcamt,gcnn.cnbcamt),0) cnbcamt   "
						+ "from GENERALINVOICE_HDR hdr  "
						+ "join generalinvoice_dtl dtl on hdr.invoice_no= dtl.invoice_no "
						+ "left join (select string_agg(ch.creditnote_no  ,',') cnno,creditnote_invoice_no ,sum(creditnote_amountusd) cnbcamt,ctd.voyage  from creditnote_hdr ch  join  CREDITNOTE_TEMP_DTL ctd on ctd.creditnote_no=ch.creditnote_no group by creditnote_invoice_no,ctd.voyage) gcn on gcn.creditnote_invoice_no =hdr.invoice_no  and (dtl.voyage = gcn.voyage and null_or_empty(gcn.voyage)=false) "
						+ "left join (select string_agg(creditnote_no  ,',') cnno,creditnote_invoice_no ,sum(bc_amount) cnbcamt from creditnote_hdr  group by creditnote_invoice_no) gcnn on gcnn.creditnote_invoice_no =hdr.invoice_no "
						+ "where blrelated='N' "
						+ (voygeNo != null && !voygeNo.isEmpty() ? " AND dtl.voyage IN (" + voygeNo + ")" : "")
						+ (sector != null && !sector.isEmpty() ? " AND dtl.sector IN (" + sector + ")" : "")
						+ " and dtl.BC_AMOUNT <>0 and dtl.BC_AMOUNT is not null and particulars  not in (select tax_account_id from tax)  ";
						 		
		 		List<Map<String, Object>> rows = jdbcTemplate6.queryForList(Query1 + whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  order by hdr.invoice_no,dtl.voyage,gcn.cnno,gcn.cnbcamt   ");
		 			System.out.println(Query1 + whrCon +" group by hdr.customer,hdr.subject,hdr.invoice_no,dtl.voyage,gcn.cnno,gcnn.cnno, gcn.cnbcamt  ,gcnn.cnbcamt  order by hdr.invoice_no,dtl.voyage,gcn.cnno,gcn.cnbcamt ");
		 			
				for (Map row : rows) {
					CommonUtilityBean bean =new CommonUtilityBean();
					bean.setId(String.valueOf(row.get("invoice_no")));
					bean.setText(String.valueOf(row.get("bc_amount")));
					bean.setMloName(String.valueOf(row.get("customer")));				 
					bean.setSubject(String.valueOf(row.get("subject")));
					bean.setVoyage_id(String.valueOf(row.get("voyageid")));
					bean.setCnNo(String.valueOf(row.get("cnno")));
					bean.setCnAmt(Double.parseDouble( String.valueOf(row.get("cnbcamt")) ) );
					lbean.add(bean);
				}
		 	}
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lbean;
	}


	@Override
	public double getGeneralInvoiceAmtConsolidated(FreightManifestBean freightValue) {
		double amount = 0;
		try {
			
			JdbcTemplate jdbcTemplate6 = new JdbcTemplate(marsarepDataSource);

			String voygeNo = "%", vessel = "%", sector = "%", pol = "%", pod = "%", whrCon = "";

			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {

				if (freightValue.getVoyageNo().contains(",")) {
					String voyArr[] = freightValue.getVoyageNo().split(",");
					for (int i = 0; i < voyArr.length; i++) {
						if (i == 0) {
							voygeNo = "'" + voyArr[i] + "'";
						} else {
							voygeNo += ",'" + voyArr[i] + "'";
						}
					}
				} else {
					voygeNo = "'" + freightValue.getVoyageNo() + "'";
				}

			}

			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {

				if (freightValue.getVesselId().contains(",")) {
					String vesArr[] = freightValue.getVesselId().split(",");
					for (int i = 0; i < vesArr.length; i++) {
						if (i == 0) {
							vessel = "'" + vesArr[i] + "'";
						} else {
							vessel += ",'" + vesArr[i] + "'";
						}
					}
				} else {
					vessel = "'" + freightValue.getVesselId() + "'";
				}

			}

			if (freightValue.getSectorId() != null && !freightValue.getSectorId().trim().isEmpty()) {

				if (freightValue.getSectorId().contains(",")) {
					String secArr[] = freightValue.getSectorId().split(",");
					for (int i = 0; i < secArr.length; i++) {
						if (i == 0) {
							sector = "'" + secArr[i] + "'";
						} else {
							sector += ",'" + secArr[i] + "'";
						}
					}
				} else {
					sector = "'" + freightValue.getSectorId() + "'";
				}

			}

			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {

				/*
				 * if (freightValue.getPol().contains(",")) { String polArr[] =
				 * freightValue.getPol().split(","); for (int i = 0; i < polArr.length; i++) {
				 * if (i == 0) { pol = "'" + polArr[i] + "'"; } else { pol += ",'" + polArr[i] +
				 * "'"; } } } else { pol = "'" + freightValue.getPol() + "'"; }
				 */

				whrCon += " and hdr.pol in(" + freightValue.getPol() + ") "; // Where Condition for POL
			}

			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {

				/*
				 * if (freightValue.getPod().contains(",")) { String podArr[] =
				 * freightValue.getPod().split(","); for (int i = 0; i < podArr.length; i++) {
				 * if (i == 0) { pod = "'" + podArr[i] + "'"; } else { pod += ",'" + podArr[i] +
				 * "'"; } } } else { pod = "'" + freightValue.getPod() + "'"; }
				 */

				whrCon += " and hdr.pod in(" + freightValue.getPod() + ") "; // Where Condition for POD
			}

			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate6.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			if(userFlag.equalsIgnoreCase("A") || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				String[] userPort = userDetails.getUserPortList();
				String portListUsr = "";
				for(int i=0; i< userPort.length; i++){
					portListUsr += "'"+userPort[i]+"',";
				}
				if(portListUsr != ""){
					portListUsr += "''";
				}
				
				whrCon +=" and hdr.pol in("+portListUsr+") ";
			}
			
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				whrCon += " and dtl.sector in ('CSC','GALEX','SGS') ";
			}

			voygeNo = voygeNo.isEmpty() ? "":voygeNo;
			vessel = vessel.isEmpty() ? "":vessel;
			sector = sector.isEmpty() ? "":sector;
			System.out.println("WHERE CONDITION: "+whrCon);
			
		 	if ( freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty() && StringUtils.isEmpty(freightValue.getSlotId()) && StringUtils.isEmpty(freightValue.getMloId())
					&& StringUtils.isEmpty(freightValue.getSailingFromDate()) && StringUtils.isEmpty(freightValue.getSailingToDate())
					&& StringUtils.isEmpty(freightValue.getVoucherFromDate()) && StringUtils.isEmpty(freightValue.getVoucherToDate())) { 
				
		 		System.out.println("for GI amount without BL related ");
		 		
		 		String Query1 = "select coalesce(sum(dtl.BC_AMOUNT),0)  as bc_amount  from GENERALINVOICE_HDR hdr "
		 				 +" join generalinvoice_dtl dtl on hdr.invoice_no= dtl.invoice_no "
		 				 +" where blrelated='N' "
						+ (voygeNo != null && !voygeNo.isEmpty() ? " AND dtl.voyage IN (" + voygeNo + ")" : "")
						+ (sector != null && !sector.isEmpty() ? " AND dtl.sector IN (" + sector + ")" : "")
						+ " and particulars  not in (select tax_account_id from tax) ";
		 		
				List<Map<String, Object>> rows = jdbcTemplate6.queryForList(Query1 +whrCon);

				for (Map row : rows) {
					amount = Double.parseDouble(row.get("bc_amount").toString());
				}
				
			 }else if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(freightValue.getSectorId()))) {
				 
				 System.out.println("for GI amount without BL related ");
				 
				 String Query1 = "select coalesce(sum(dtl.BC_AMOUNT),0)  as bc_amount  from GENERALINVOICE_HDR hdr "
		 				 +" join generalinvoice_dtl dtl on hdr.invoice_no= dtl.invoice_no "
		 				 +" where blrelated='N' "
		 				+ (voygeNo != null && !voygeNo.isEmpty() ? " AND dtl.voyage IN (" + voygeNo + ")" : "")
						+ (sector != null && !sector.isEmpty() ? " AND dtl.sector IN (" + sector + ")" : "")
						+ " and particulars  not in (select tax_account_id from tax) ";
		 		
					List<Map<String, Object>> rows = jdbcTemplate6.queryForList(Query1 +whrCon);

					for (Map row : rows) {
						amount = Double.parseDouble(row.get("bc_amount").toString());
					}
					
			 }
			
		 	System.out.println("GI Amount: "+amount);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return amount;
	}


	@Override
	public ArrayList getFMCustomerWiseListConsolidated(FreightManifestBean freightValue) {
		ArrayList containerList = new ArrayList();
		try {
			System.out.println("getContainerList start");
			String query = null;
			ArrayList containerData = null;
			FreightManifestReportBean freightValue1 = null;
			String loadingId = "";
			int[] typesDtl = new int[] { Types.VARCHAR };
			int[] typesDtl1 = new int[] { Types.VARCHAR };
			int[] typesDtl2 = new int[] { Types.VARCHAR };
			int[] typesDtl3 = new int[] { Types.INTEGER, Types.VARCHAR };
			int qty = 0;

			String invNo = "-";
			String quotno = "-";
			String phcNo = "-";
			String debitNo = "-";
			String giNo = "-";
			String invAmt = "0";
			String phcAmt = "0";
			String debitAmt = "0";
			String giAmt = "0";
			String shipement = "";
			HashMap<Integer, String> tsFlag = new HashMap<>();
			tsFlag.put(0, "-");
			tsFlag.put(1, "1");
			tsFlag.put(2, "2");
			tsFlag.put(3, "3");
			tsFlag.put(4, "4");
			// CALL THE METHOD TO GET THE CONTAINER TYPE ID AND NAME
			ArrayList containerTypes = containerTypeListDAO();

		System.out.println("sub slot ::"+freightValue.getSubSlotCode());

			String whrCon = "";
			String voyageNo = "", vessel = "", sector = "", slot = "",subSlot="",mlo = "";
			
			if (freightValue.getVoyageNo() != null && !freightValue.getVoyageNo().trim().isEmpty()) {

				if (freightValue.getVoyageNo().contains(",")) {
					String voyArr[] = freightValue.getVoyageNo().split(",");
					for (int i = 0; i < voyArr.length; i++) {
						if (i == 0) {
							voyageNo = "'" + voyArr[i] + "'";
						} else {
							voyageNo += ",'" + voyArr[i] + "'";
						}
					}
				} else {
					voyageNo = "'" + freightValue.getVoyageNo() + "'";
				}

			}

			if (freightValue.getVesselId() != null && !freightValue.getVesselId().trim().isEmpty()) {

				if (freightValue.getVesselId().contains(",")) {
					String vesArr[] = freightValue.getVesselId().split(",");
					for (int i = 0; i < vesArr.length; i++) {
						if (i == 0) {
							vessel = "'" + vesArr[i] + "'";
						} else {
							vessel += ",'" + vesArr[i] + "'";
						}
					}
				} else {
					vessel = "'" + freightValue.getVesselId() + "'";
				}

			}

			if (freightValue.getSectorId() != null && !freightValue.getSectorId().trim().isEmpty()) {

				if (freightValue.getSectorId().contains(",")) {
					String secArr[] = freightValue.getSectorId().split(",");
					for (int i = 0; i < secArr.length; i++) {
						if (i == 0) {
							sector = "'" + secArr[i] + "'";
						} else {
							sector += ",'" + secArr[i] + "'";
						}
					}
				} else {
					sector = "'" + freightValue.getSectorId() + "'";
				}

			}

			if (freightValue.getSlotId() != null && !freightValue.getSlotId().trim().isEmpty()) {

				if (freightValue.getSlotId().contains(",")) {
					String slotArr[] = freightValue.getSlotId().split(",");
					for (int i = 0; i < slotArr.length; i++) {
						if (i == 0) {
							slot = "'" + slotArr[i] + "'";
						} else {
							slot += ",'" + slotArr[i] + "'";
						}
					}
				} else {
					slot = "'" + freightValue.getSlotId() + "'";
				}
			}

			if (freightValue.getSubSlotCode() != null && !freightValue.getSubSlotCode().trim().isEmpty()) {
				System.out.println("iff sub slot " + freightValue.getSubSlotCode());

				if (freightValue.getSubSlotCode().contains(",")) {
					String subslotArr[] = freightValue.getSubSlotCode().split(",");
					for (int i = 0; i < subslotArr.length; i++) {
						if (i == 0) {
							subSlot = "'" + subslotArr[i] + "'";
						} else {
							subSlot += ",'" + subslotArr[i] + "'";
						}
					}
				} else {
					subSlot = "'" + freightValue.getSubSlotCode() + "'";
				}
			}
			
			if (freightValue.getPol() != null && !freightValue.getPol().trim().isEmpty()) {
				whrCon += " and lo.pol in(" + freightValue.getPol() + ") ";
			}
			if (freightValue.getPod() != null && !freightValue.getPod().trim().isEmpty()) {
				whrCon += " and lo.pod in(" + freightValue.getPod() + ") ";
			}

			if ((!"".equals(freightValue.getMloId())) && (!"null".equals(freightValue.getMloId()))
					&& (freightValue.getMloId() != null)) {

				if (freightValue.getMloId().contains(",")) {
					String mloArr[] = freightValue.getMloId().split(",");
					for (int i = 0; i < mloArr.length; i++) {
						if (i == 0) {
							mlo = "'" + mloArr[i] + "'";
						} else {
							mlo += ",'" + mloArr[i] + "'";
						}
					}
				} else {
					mlo = "'" + freightValue.getMloId() + "'";
				}

				whrCon += " and lo.mlo in (" + mlo + ")"; // Where Condition for MLO
			}

			if (freightValue.getSailingFromDate() != null && !"".equals(freightValue.getSailingFromDate())) {
				whrCon += " and lo.sailing_dt >= to_date('" + freightValue.getSailingFromDate() + "','DD/MM/YYYY')";
			}

			if (freightValue.getSailingToDate() != null && !"".equals(freightValue.getSailingToDate())) {
				whrCon += " and lo.sailing_dt <= to_date('" + freightValue.getSailingToDate() + "','DD/MM/YYYY')";
			}
		
			boolean vfrmDt=false,vToDt=false;
			if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
				vfrmDt=true;
			}

			if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
				vToDt=true;
			}
			if(vfrmDt && vToDt){		
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " and ((inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
		
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " and inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
				}
		
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " or (ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
		
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " and ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')))";
				}
			}
			if(vfrmDt){
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " and (inv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY')";
				}
				if (freightValue.getVoucherFromDate() != null && !"".equals(freightValue.getVoucherFromDate())) {
					whrCon += " or ginv.INVOICE_DT >= to_date('" + freightValue.getVoucherFromDate() + "','DD/MM/YYYY'))";
				}
			}
			if(vToDt){
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " and (inv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY')";
				}
				if (freightValue.getVoucherToDate() != null && !"".equals(freightValue.getVoucherToDate())) {
					whrCon += " or ginv.INVOICE_DT <= to_date('" + freightValue.getVoucherToDate() + "','DD/MM/YYYY'))";
				}
			}

			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			String userFlag = jdbcTemplate.queryForObject("select login_flag from employee_master where emp_id = ?", new Object[] {userId}, String.class);
			
			if(userFlag.equalsIgnoreCase("A") || userDetails.getCompanyCode().equalsIgnoreCase("C0028") || userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
				String[] userPort = userDetails.getUserPortList();
				String portList = "";
				for(int i=0; i< userPort.length; i++){
					portList += "'"+userPort[i]+"',";
				}
				if(portList != ""){
					portList += "''";
				}
				
				whrCon +=" and lo.pol in("+portList+") ";
			}
			System.out.println("WHERE CONDITION: "+whrCon);
			
			
			System.out.println("vessel=" + vessel);
			System.out.println("voyage=" + voyageNo);
			System.out.println("sector=" + sector);
			System.out.println("slot=" + slot);
			System.out.println("Whr Conditon=" + whrCon);
			
			query = FreightManifestQueryUtil.VIEW_FREIGHT_MANIFEST_CUST_WISE + (voyageNo != null && !voyageNo.isEmpty() ? " AND lo.VOYAGE_ID IN (" + voyageNo + ")" : "");
			
			if (Arrays.stream(validUserIds).anyMatch(id -> id.equalsIgnoreCase(userDetails.getUserId()))) {
				query += " and voy.sector_id in ('CSC','GALEX','SGS') ";
			} else {
				query += (sector != null && !sector.isEmpty() ? " AND voy.sector_id IN (" + sector + ")" : "");
			}
			
			query += (vessel != null && !vessel.isEmpty() ? " AND voy.vessel_id IN (" + vessel + ")" : "") +
			         (slot != null && !slot.isEmpty() ? " AND lo.SLOT_CODE IN (" + slot + ")" : "") +
			         (subSlot != null && !subSlot.isEmpty() ? " AND LO.SUBSLOT IN (" + subSlot + ")" : "") + 
			          whrCon + " ORDER BY c.mlo_short_name,VOYAGE_id,pol,pod,port_sequence";

			System.out.println("query=" + query);
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] {});
			System.out.println("rows" + rows.size());
			
			for (Map row : rows) {
				invNo = "-";
				quotno = "-";
				phcNo = "-";
				debitNo = "-";
				giNo = "-";
				invAmt = "0";
				phcAmt = "0";
				debitAmt = "0";
				giAmt = "0";
				freightValue1 = new FreightManifestReportBean();
				freightValue1.setVesselId(row.get("vessel_id").toString());
				freightValue1.setVesselName(row.get("vessel_name").toString());
				freightValue1.setVoyage(row.get("VOYAGE_id").toString());
				freightValue1.setSectorCode(row.get("sector_id").toString());
				freightValue1.setSectorName(row.get("sector_name").toString());
				loadingId = row.get("loading_id").toString();
				freightValue1.setLoadingNo(loadingId);
				freightValue1.setBlNo(checkNullValue(String.valueOf(row.get("BL_NO"))));
				freightValue1.setPolId(row.get("POL").toString());
				freightValue1.setPodId(row.get("POD").toString());
				freightValue1.setMlo(row.get("mlo_name").toString());
				freightValue1.setSlotAc(row.get("slot_ac_name").toString());
				freightValue1.setSubSlotName(checkNullValue(String.valueOf(row.get("subSlotName"))));
				freightValue1.setStackCode(checkNullValue(String.valueOf(row.get("stack_type"))));
				freightValue1.setTwenty(Integer.valueOf(row.get("Teus20").toString()));
				freightValue1.setForty(Integer.valueOf(row.get("Teus40").toString()));
				freightValue1.setTotalTeus(Integer.valueOf(row.get("total_teus").toString()));
				freightValue1.setWeight(row.get("Weight").toString());
				freightValue1.setMh40(row.get("MH40").toString());
				freightValue1.setDh40(row.get("DH40").toString());
				freightValue1.setRh40(row.get("RH40").toString());
				freightValue1.setD120(row.get("DI20").toString());
				freightValue1.setThcrev(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("thcrev")))));
				freightValue1.setJeacost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("jeacost")))));
				freightValue1.setCmbcost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("cmbcost")))));
				freightValue1.setFreightinvoi(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("freightinvoi")))));
				freightValue1.setFirstleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("firstleg")))));
				freightValue1.setSecleg(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("secleg")))));
				freightValue1.setD140(row.get("DI40").toString());
				freightValue1.setOogSlotAc(row.get("OOG_SLOT_LOSS").toString());
				freightValue1.setRemarks((String) row.get("REMARKS"));
				freightValue1.setOceanFreight(row.get("ocean_freight").toString());
				freightValue1.setFpod((String) row.get("fpod"));
				freightValue1.setSailing_dt(row.get("SAILING_DT").toString());
				shipement=(String) row.get("shipment");
				if(shipement!=null && !returnEmptyForNull(shipement).trim().isEmpty()){
					freightValue1.setShipment(shipement);
				}else{
					freightValue1.setShipment("FIFO");
				}	
				freightValue1.setSpecial(returnEmptyForNull((String) row.get("special"))); 
				freightValue1.setBillingTerms(returnEmptyForNull((String) row.get("billing_terms"))); 
				freightValue1.setExvoyage(returnEmptyForNull((String) row.get("exvoyage"))); 
				freightValue1.setMi20(Integer.valueOf(row.get("mi20").toString()));
				freightValue1.setMi40(Integer.valueOf(row.get("mi40").toString()));
				freightValue1.setGiAmt((row.get("ginv_amount") != null) ? row.get("ginv_amount").toString() : "0");
				freightValue1.setGiNo((row.get("ginv_invoice_no") != null) ? row.get("ginv_invoice_no").toString() : "-");

				freightValue1.setPhcAmt((row.get("phc_invoice_amt") != null) ? row.get("phc_invoice_amt").toString() : "0");
				freightValue1.setPhcNo((row.get("phc_invoice_no") != null) ? row.get("phc_invoice_no").toString() : "-");
				freightValue1.setDebitNo((row.get("DEBITNOTE_NO") != null) ? row.get("DEBITNOTE_NO").toString() : "-");
				freightValue1.setDebitAmt((row.get("DEBITNOTE_AMOUNTUSD") != null) ? row.get("DEBITNOTE_AMOUNTUSD").toString() : "0");
				freightValue1.setCreditNoteNo((row.get("creditnote_no") != null) ? row.get("creditnote_no").toString() : "-");
				freightValue1.setCreditNoteAmt((row.get("creditnote_amountusd") != null) ? row.get("creditnote_amountusd").toString() : "0");
				freightValue1.setMloCategory((row.get("mloCategory") != null) ? row.get("mloCategory").toString() : "0");
				
				freightValue1.setTsFlag(tsFlag.get(safeFlag(row.get("flag"))));

				String quotno1 = (row.get("QUOTATION_NO") != null) ? row.get("QUOTATION_NO").toString() : "-";
				freightValue1.setInvoiceNo((row.get("invoice_no") != null) ? row.get("invoice_no").toString() : "-");
				freightValue1.setInvoiceDt((row.get("invoice_dt") != null) ? row.get("invoice_dt").toString() : "-");
				freightValue1.setInvoiceAmt((row.get("invoice_amt") != null) ? row.get("invoice_amt").toString() : "0");
				
				freightValue1.settInvoiceNo((row.get("tInvoiceNo") != null) ? row.get("tInvoiceNo").toString() : "");

				double totalAmt = Double.parseDouble(freightValue1.getInvoiceAmt()) + Double.parseDouble(freightValue1.getGiAmt())
						+ Double.parseDouble(freightValue1.getDebitAmt())-Double.parseDouble(freightValue1.getCreditNoteAmt());;
				freightValue1.setTotalAmt(totalAmt);

				if (!quotno1.startsWith("BL")) {
					freightValue1.setQuotationNO(quotno1);
				} else {
					freightValue1.setQuotationNO("-");
				}

				if (safeFlag(row.get("flag")) > 1) {
					List<Map<String, Object>> rows4 = jdbcTemplate.queryForList(FreightManifestQueryUtil.GET_TRANSHIPMENT_ORGINAL_POL_POD,
							new Object[] { loadingId }, typesDtl2);
					if (rows4.size() > 0) {
						for (Map row4 : rows4) {
							freightValue1.setOriginalPOL(String.valueOf(row4.get("pol")));
							freightValue1.setOriginalPOD(String.valueOf(row4.get("fpod")));

						}
					} else {
						freightValue1.setOriginalPOL("");
						freightValue1.setOriginalPOD("");
					}
				} else {
					freightValue1.setOriginalPOL("");
					freightValue1.setOriginalPOD("");
				}

				containerData = new ArrayList();
				freightValue1.setM20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M20")))));
				freightValue1.setM40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M40")))));
				freightValue1.setM45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M45")))));
				freightValue1.setD20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D20")))));
				freightValue1.setD40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D40")))));
				freightValue1.setD45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D45")))));
				freightValue1.setR20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R20")))));
				freightValue1.setR40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R40")))));
				freightValue1.setOOG20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG20")))));
				freightValue1.setOOG40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG40")))));
				freightValue1.setrI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI20")))));
				freightValue1.setrI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI40")))));

				freightValue1.setFlexi20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_20")))));
				freightValue1.setFlexi40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("flexi_40")))));
				freightValue1.setImco20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_20")))));
				freightValue1.setImco40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("imco_40")))));

				containerData.add(row.get("M20"));
				containerData.add(row.get("M40"));
				containerData.add(row.get("M45"));
				containerData.add(row.get("D20"));
				containerData.add(row.get("D40"));
				containerData.add(row.get("D45"));
				containerData.add(row.get("R20"));
				containerData.add(row.get("R40"));
				containerData.add(row.get("OOG20"));
				containerData.add(row.get("OOG40"));
				containerData.add(row.get("RI20"));
				containerData.add(row.get("RI40"));
				containerData.add(row.get("flexi_20"));
				containerData.add(row.get("flexi_40"));
				containerData.add(row.get("imco_20"));
				containerData.add(row.get("imco_40"));

				freightValue1.setQuantityList(containerData);
				containerList.add(freightValue1);

			}
			System.out.println(containerList);
			System.out.println("getContainerList end");
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return containerList;
	}
}
