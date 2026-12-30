package com.feedertech.operations.loading.tsslotMessage;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;

@Repository
public class TsSlotMessageDAOImpl implements TsSlotMessageDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TsSlotMessageDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ServletContext servletContext;

	@Override
	public List<SelectivityBean> getmloList() throws Exception {
		List<SelectivityBean> objMloList = new ArrayList<SelectivityBean>();
		try {
			objMloList = jdbcTemplate.query(TsSlotMessageQueryUtil.GET_MLO_LIST, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objMloList;
	}

	@Override
	public List<SelectivityBean> getVesselList() throws Exception {
		List<SelectivityBean> objVesselList = new ArrayList<SelectivityBean>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TsSlotMessageQueryUtil.GET_VESSEL_LIST);

			for (Map<String, Object> row : rows) {
				SelectivityBean objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId((String) row.get("vesselCode"));
				objSelectivityBean.setText((String) row.get("vesselName"));
				objVesselList.add(objSelectivityBean);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objVesselList;
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception {
		List<SelectivityBean> objVoyageList = new ArrayList<SelectivityBean>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TsSlotMessageQueryUtil.GET_VOYAGE_LIST, vesselCode);

			for (Map<String, Object> row : rows) {
				SelectivityBean objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId((String) row.get("VOYAGE_ID"));
				objSelectivityBean.setText((String) row.get("VOYAGE_ID"));
				objVoyageList.add(objSelectivityBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objVoyageList;
	}

	@Override
	public int checkPort(String portCode) throws Exception {
		int isPort = 0;
		try {
			isPort = jdbcTemplate.queryForInt(TsSlotMessageQueryUtil.CHECK_PORT, new Object[] { portCode });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isPort;
	}
	
	@Override
	public int checkPortIso(String portCode,String portIsoCode) throws Exception {
		int isPort = 0;
		try {
			isPort = jdbcTemplate.queryForInt(TsSlotMessageQueryUtil.CHECK_PORT_ISO_CODE, new Object[] { portCode,portIsoCode });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isPort;
	}

	@Override
	public int checkVoyage(String voyageCode) throws Exception {
		int isVoyage = 0;
		try {
			isVoyage = jdbcTemplate.queryForInt(TsSlotMessageQueryUtil.CHECK_VOYAGE, new Object[] { voyageCode });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isVoyage;
	}

	@Override
	public int checkVessel(String vesselCode) throws Exception {
		int isVessel = 0;
		try {
			isVessel = jdbcTemplate.queryForInt(TsSlotMessageQueryUtil.CHECK_VESSEL, new Object[] { vesselCode, vesselCode });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isVessel;
	}

	@Override
	public String getVesselCode(String vessel) throws Exception {
		String vesselCode = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TsSlotMessageQueryUtil.GET_VESSEL, new Object[] { vessel, vessel });
			for (Map<String, Object> row : rows) {
				vesselCode = String.valueOf(row.get("vessel_code"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselCode;
	}

	@Override
	public List<SelectivityBean> getPolList(String voyageId, boolean isAgent, String portList) throws Exception {
		List<SelectivityBean> objPolList = new ArrayList<SelectivityBean>();
		List<Map<String, Object>> rows = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!isAgent) {
				rows = jdbcTemplate.queryForList(TsSlotMessageQueryUtil.GET_POL_LIST(null), new Object[] { voyageId });
			} else if (!portList.equalsIgnoreCase(null)) {
				rows = jdbcTemplate.queryForList(TsSlotMessageQueryUtil.GET_POL_LIST(portList), new Object[] { voyageId });
			}

			for (Map<String, Object> row : rows) {
				SelectivityBean objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId((String) row.get("port_seq_code"));
				objSelectivityBean.setText((String) row.get("port_seq_code"));
				objPolList.add(objSelectivityBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPolList;
	}

	@Override
	public List<SelectivityBean> getpodList(String voyageId, boolean isAgent, String portList) throws Exception {
		List<SelectivityBean> objPodList = new ArrayList<SelectivityBean>();
		List<Map<String, Object>> rows = null;
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			if (!isAgent) {
				rows = jdbcTemplate.queryForList(TsSlotMessageQueryUtil.GET_POD_LIST);
			} else if (!portList.equalsIgnoreCase(null)) {
				rows = jdbcTemplate.queryForList(TsSlotMessageQueryUtil.GET_POD_LIST);
			}

			for (Map<String, Object> row : rows) {
				SelectivityBean objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId(row.get("port_code").toString());
				objSelectivityBean.setText(row.get("port_code").toString());
				objPodList.add(objSelectivityBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objPodList;
	}

	@Override
	public List<TsSlotMessageDtl> getFilteredSlotMessageList(TsSlotMessageDtlBean slotMessageBean) {
		List<TsSlotMessageDtl> objSlotMessageList = new ArrayList<TsSlotMessageDtl>();
		try {
			System.out.println("ts slot msg view");
			String whereCondition = searchSlot(slotMessageBean, slotMessageBean.getVesselCode());
			String queryBuilder = TsSlotMessageQueryUtil.GET_FILTERED_SLOT_MESSAGE_LIST + "and " + whereCondition;
			System.out.println(queryBuilder);
			objSlotMessageList = jdbcTemplate.query(queryBuilder, new BeanPropertyRowMapper<TsSlotMessageDtl>(TsSlotMessageDtl.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return objSlotMessageList;
	}

	@Override
	public List<TsSlotMessageDtl> getExportExcelList(TsSlotMessageDtlBean slotMessageBean) {
		List<TsSlotMessageDtl> objSlotMessageList = new ArrayList<TsSlotMessageDtl>();
		try {
			System.out.println("ts slot msg excel export");
			String whereCondition = searchSlot(slotMessageBean, slotMessageBean.getVesselCode());
			String queryBuilder = TsSlotMessageQueryUtil.EXPORT_EXCEL_TSSLOT_MSG + " and " + whereCondition;
			System.out.println(queryBuilder);
			objSlotMessageList = jdbcTemplate.query(queryBuilder, new BeanPropertyRowMapper<TsSlotMessageDtl>(TsSlotMessageDtl.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return objSlotMessageList;
	}

	public String searchSlot(TsSlotMessageDtlBean slotMessageBean, String vesselName) throws SQLException {

		String whereCond = "smh.VOYAGE_NO='" + slotMessageBean.getVoyage() + "'";

		/*
		 * if (slotMessageBean.getVesselCode() != null &&
		 * !("").equals(slotMessageBean.getVesselCode())) {
		 * 
		 * whereCond = whereCond + "and smh.VESSEL_ID ='" +
		 * slotMessageBean.getVesselCode() + "'"; }
		 */
		if (slotMessageBean.getPortOfOrgin() != null && !("").equals(slotMessageBean.getPortOfOrgin())) {
			whereCond = whereCond + "and smd.pol_orgin ='" + slotMessageBean.getPortOfOrgin() + "'";
		}
		if (slotMessageBean.getPortOfDischarge() != null && !("").equals(slotMessageBean.getPortOfDischarge())) {
			whereCond = whereCond + "and smd.pol  = '" + slotMessageBean.getPortOfDischarge() + "'";
		}
		if (slotMessageBean.getPortOfDestination() != null && !("").equals(slotMessageBean.getPortOfDestination())) {
			whereCond = whereCond + "and smd.FPOD  = '" + slotMessageBean.getPortOfDestination() + "'";
		}
		/*
		 * if (!("").equals(slotMessageBean.getMlocode())) { whereCond =
		 * whereCond + "and smd.MLO_CODE  = '" + slotMessageBean.getMlocode() +
		 * "'"; }
		 */
		return whereCond;
	}

	@Override
	public String TSuploadFile(TsSlotMessageBean slotmsg, ArrayList detailList, String userId) {
		String alert = "";
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String dpw_slot_hdr_id = jdbcTemplate.queryForObject(TsSlotMessageQueryUtil.Ts_slot_msg_dpw_id, String.class);

			jdbcTemplate.update(TsSlotMessageQueryUtil.insertTsslothdr,
					new Object[] { checkData(dpw_slot_hdr_id), checkData(slotmsg.getLineCode()), checkData(slotmsg.getVoyAgentCode()),
							checkData(slotmsg.getVessel()), checkData(slotmsg.getAgentVoyageNumber()), checkData(slotmsg.getPort()),
							checkData(slotmsg.getSailingDate()), userId, Integer.parseInt(slotmsg.getRotationNo()), checkData(slotmsg.getMessageType()),
							Integer.parseInt(slotmsg.getNumberofInstall()) });

			for (int i = 0; i < detailList.size(); i++) {
				String slotdtlid = jdbcTemplate.queryForObject(TsSlotMessageQueryUtil.TS_SLOT_MSG_DPW_DTL, String.class);

				TsSlotMessageDtl slotdtl = (TsSlotMessageDtl) detailList.get(i);

				jdbcTemplate.update(
						TsSlotMessageQueryUtil.insertTsslotdtl,
						new Object[] { checkData(slotdtlid), checkData(dpw_slot_hdr_id), checkData(slotdtl.getBillLoadingNo()),
								checkData(slotdtl.getPartneringLine()), checkData(slotdtl.getPartneringAgentCode()),
								checkData(slotdtl.getPolorgin()), checkData(slotdtl.getPolloading()), checkData(slotdtl.getPod()),
								checkData(slotdtl.getFpod()), checkData(slotdtl.getDOL()), checkData(slotdtl.getManifestRegNo()),
								checkData(slotdtl.getTradecode()), checkData(slotdtl.getTransMode()), checkData(slotdtl.getdpwContainerSize()),
								checkData(slotdtl.getBOLOwnerName()), checkData(slotdtl.getBOLOwnerAdd()), checkData(slotdtl.getCargocode()),
								checkData(slotdtl.getCargoInd()), checkData(slotdtl.getStorageReqCode()), checkData(slotdtl.getContServiceType()),
								checkData(slotdtl.getCountryOforgin()),

								checkData(slotdtl.getOrgConsName()), checkData(slotdtl.getOrgConsAddress()), checkData(slotdtl.getOrgVesselName()),
								checkData(slotdtl.getOrgVoyageNo()), checkData(slotdtl.getOrgBolNo()), checkData(slotdtl.getOrgShipperName()),
								checkData(slotdtl.getOrgShipperAdd()), checkData(slotdtl.getShippername()), checkData(slotdtl.getShipperAdd()),
								checkData(slotdtl.getShippercountrycode()), checkData(slotdtl.getCNEECode()), checkData(slotdtl.getCNEEName()),
								checkData(slotdtl.getCNEEAddr()), checkData(slotdtl.getNotify1Code()), checkData(slotdtl.getNotify1Name()),
								checkData(slotdtl.getNotify1Addrress()), checkData(slotdtl.getNotify2Code()), checkData(slotdtl.getNotify2Name()),
								checkData(slotdtl.getNotify2Addr()), checkData(slotdtl.getNotify3Code()), checkData(slotdtl.getNotify3Name()),
								checkData(slotdtl.getNotify3Addr()), checkData(slotdtl.getMarkNumber()), checkData(slotdtl.getCommCode()),
								checkData(slotdtl.getCommDesc()), checkData(slotdtl.getPackage()), checkData(slotdtl.getPackageType1()),
								checkData(slotdtl.getPackagetypecode()), checkData(slotdtl.getContainerNo()), checkData(slotdtl.getCheckDigit()),
								checkData(slotdtl.getCargoVolumeCube()), checkData(slotdtl.getTotalQnty()), checkData(slotdtl.getFrightTonne()),
								checkData(slotdtl.getNoOfPallets()), checkData(slotdtl.getSlacInd()), checkData(slotdtl.getContCarriage()),
								checkData(slotdtl.getRemarks()), checkData(slotdtl.getContainernumber1()), checkData(slotdtl.getCheckDigit1()),
								slotdtl.getTareWeightMT(), checkData(slotdtl.getSealNo()), checkData(slotdtl.getMarksNum1()),
								checkData(slotdtl.getCargoDesc1()), checkData(slotdtl.getNewIndicator()), checkData(slotdtl.getCommtyCode()),
								checkData(slotdtl.getCNEEPackage()), checkData(slotdtl.getPackageType1()), checkData(slotdtl.getPackageTypeCode1()),
								checkData(slotdtl.getNoofPallets1()), checkData(slotdtl.getCNEEWeightKg()), checkData(slotdtl.getCNEEVolumeCube()),
								checkData(slotdtl.getDangGoodsInd()), checkData(slotdtl.getIMOClassNo()), checkData(slotdtl.getUnDangGoodsInd()),
								checkData(slotdtl.getFlashPoint()), checkData(slotdtl.getTempUnit()), checkData(slotdtl.getStorageReqdangGoods()),
								checkData(slotdtl.getRefgreq()), checkData(slotdtl.getMaxTempreq()), checkData(slotdtl.getMinTempreq()),
								checkData(slotdtl.getTempUnit())

						});

			}
			alert = "File uploaded successfully";
		} catch (Exception e) {
			e.printStackTrace();
			alert = "unable to save upload file";
		}
		return alert;
	}

	@Override
	public String bulkDeleteSlotMessage(String userId, List<TsSlotMessageDtl> lSlotMessageBean) {
		String succ = "", slotMessageId = "";
		int detailValue = 0, value = 0;

		try {
			
			for (int i = 0; i < lSlotMessageBean.size(); i++) {
				TsSlotMessageDtl slotMessageDTO = lSlotMessageBean.get(i);
				if (slotMessageDTO.isSelect() == true) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TsSlotMessageQueryUtil.getSlotMessageHDRId,
							new Object[] { slotMessageDTO.getSlot_dtl_id() });
					for (Map row : rows) {
						slotMessageId = String.valueOf(row.get("SLOT_MSG_ID"));
					}
					detailValue = jdbcTemplate.update(TsSlotMessageQueryUtil.DELETE_SLOT_MESSAGE, slotMessageDTO.getSlot_dtl_id());
					jdbcTemplate.update(TsSlotMessageQueryUtil.UPDATE_DELETED_USER_TS_DTL_BKUP, new Object[] { userId,slotMessageDTO.getSlot_dtl_id()} );					
					
					int slotDtlCount = jdbcTemplate.queryForInt(TsSlotMessageQueryUtil.GET_COUNT_OF_SLOT_MSG_DTL, new Object[] { slotMessageId });
					if (slotDtlCount == 0) {
						value = jdbcTemplate.update(TsSlotMessageQueryUtil.DELETE_SLOT_MESSAGE_HDR, slotMessageId);
						jdbcTemplate.update(TsSlotMessageQueryUtil.UPDATE_DELETED_USER_TS_HDRL_BKUP, new Object[] { userId,slotMessageId} );					
						
					}

					succ = "Success";
				}
			}

			return succ;
		} catch (DataAccessException e) {
			succ = "Error";
			//LOGGER.error("Error in Bulk Delete Slot Message", e);
		}
		return succ;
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
	public String checkPortIsoCode(String portCode) throws Exception {
		String portisocode = "";
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TsSlotMessageQueryUtil.CHECK_PORT_ISOCODE, new Object[] { portCode });
			for (Map<String, Object> row : rows) {
				portisocode = String.valueOf(row.get("port_iso_code"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portisocode;
	}
	

	@Override
	public int checkCustomer(String customerCode) throws Exception {
		int isPort = 0;
		try {
			isPort = jdbcTemplate.queryForInt(TsSlotMessageQueryUtil.CHECK_CUSTOMER, new Object[] { customerCode });

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isPort;
	}

}
