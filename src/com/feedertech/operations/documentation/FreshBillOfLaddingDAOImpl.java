package com.feedertech.operations.documentation;

import java.util.ArrayList;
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

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingQueryUtil;

@Repository
public class FreshBillOfLaddingDAOImpl implements FreshBillOfLaddingDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FreshBillOfLaddingDAOImpl.class);
	@Autowired
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public List<FreshBillOfLaddingBean> getfreshbillOfLaddingList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<FreshBillOfLaddingBean> lFreshBillOfLaddingBean = jdbcTemplate.query(FreshBillOfLaddingQueryUtill.sGetbillofladdinglistValues,
					new BeanPropertyRowMapper<FreshBillOfLaddingBean>(FreshBillOfLaddingBean.class));
			return lFreshBillOfLaddingBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public boolean deletefresh(String billNo) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(FreshBillOfLaddingQueryUtill.DELETE_CONT, new Object[]{billNo});
			value = jdbcTemplate.update(FreshBillOfLaddingQueryUtill.sDeletefreshDetail, billNo);

			if (value != 0) {
				issucces = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public FreshBillOfLaddingResultBean getMLO() {
		FreshBillOfLaddingResultBean resultBean = new FreshBillOfLaddingResultBean();
		List<FreshBillOfLaddingBean> mloList = new ArrayList<FreshBillOfLaddingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			mloList = jdbcTemplate.query(FreshBillOfLaddingQueryUtill.smloDropDown, new BeanPropertyRowMapper<FreshBillOfLaddingBean>(FreshBillOfLaddingBean.class));
			resultBean.setMloList(mloList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public FreshBillOfLaddingResultBean getPayer() {
		FreshBillOfLaddingResultBean resultBean = new FreshBillOfLaddingResultBean();
		List<FreshBillOfLaddingBean> payerList = new ArrayList<FreshBillOfLaddingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			payerList = jdbcTemplate.query(FreshBillOfLaddingQueryUtill.spayerDropDown, new BeanPropertyRowMapper<FreshBillOfLaddingBean>(FreshBillOfLaddingBean.class));
			resultBean.setPayerList(payerList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public FreshBillOfLaddingResultBean getPol() throws Exception {
		FreshBillOfLaddingResultBean resultBean = new FreshBillOfLaddingResultBean();
		List<FreshBillOfLaddingBean> polList = new ArrayList<FreshBillOfLaddingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			polList = jdbcTemplate.query(FreshBillOfLaddingQueryUtill.spolDropDown, new BeanPropertyRowMapper<FreshBillOfLaddingBean>(FreshBillOfLaddingBean.class));
			resultBean.setPolList(polList);
			resultBean.setMessage("success");
			System.out.println(polList);
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public FreshBillOfLaddingResultBean getPod() throws Exception {
		FreshBillOfLaddingResultBean resultBean = new FreshBillOfLaddingResultBean();
		List<FreshBillOfLaddingBean> podList = new ArrayList<FreshBillOfLaddingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			podList = jdbcTemplate.query(FreshBillOfLaddingQueryUtill.spodDropDown, new BeanPropertyRowMapper<FreshBillOfLaddingBean>(FreshBillOfLaddingBean.class));
			resultBean.setPodList(podList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public List getvessel() {

		List<SelectivityBean> vesselList = new ArrayList<SelectivityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreshBillOfLaddingQueryUtill.svesselDropDown);
			for (Map<String, Object> row : rows) {
				SelectivityBean bean = new SelectivityBean();
				bean.setId(row.get("vesselId").toString());
				bean.setText(row.get("vesselName").toString());

				vesselList.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}
		return vesselList;

	}

	@Override
	public boolean addfresh(FreshBillOfLaddingBean objFreshBillOfLaddingBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 1;
		boolean isSuccess = false;
		// String getBillIdAutoIncrement = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// Map parameters = new HashMap();
			String bltype = "S";
			String mloName = objFreshBillOfLaddingBean.getMloName().trim().toUpperCase();
			String payer = objFreshBillOfLaddingBean.getPayer();
			String payerref = objFreshBillOfLaddingBean.getPayerref();
			String agent = objFreshBillOfLaddingBean.getAgent().trim().toUpperCase();
			String consignee = objFreshBillOfLaddingBean.getConsignee();
			String notify = objFreshBillOfLaddingBean.getNotify();
			String vesselName = objFreshBillOfLaddingBean.getVesselId().trim().toUpperCase();
			String voyage2 = objFreshBillOfLaddingBean.getVoyageNo();
			String service = objFreshBillOfLaddingBean.getService();
			String pol = objFreshBillOfLaddingBean.getPol();
			String pod = objFreshBillOfLaddingBean.getPod();
			String placeofDelivery = objFreshBillOfLaddingBean.getPlace();
			String marksandnumbers = "SOC";
			String noofpackers = objFreshBillOfLaddingBean.getNoofpackers();
			String descofGoods = objFreshBillOfLaddingBean.getDescofgoods();
			String grossweight = objFreshBillOfLaddingBean.getGrossweight();
			String mesurement = objFreshBillOfLaddingBean.getMesurement();
			String temp = objFreshBillOfLaddingBean.getTemp();
			String frightdetail = objFreshBillOfLaddingBean.getFrightdetail();
			String createdBy = userDetails.getUserId();
			String shipperAddress = objFreshBillOfLaddingBean.getShipperAddress();
			/*
			 * String carriage = objFreshBillOfLaddingBean.getCarriage(); String
			 * shipperName = objFreshBillOfLaddingBean.getShipperName(); String
			 * fright = objFreshBillOfLaddingBean.getFright();
			 */
			String getVesselAutoIncrement = "";
			getVesselAutoIncrement = jdbcTemplate.queryForObject(FreshBillOfLaddingQueryUtill.getBillIdAutoIncrement, new Object[] {}, String.class);
			objFreshBillOfLaddingBean.setBillNo(getVesselAutoIncrement);
			String transflag = "0";
			String blType = "S";
			Object[] params = new Object[] { getVesselAutoIncrement, mloName, consignee, voyage2, pol, pod, notify, agent, marksandnumbers, noofpackers, descofGoods, grossweight,
					mesurement, frightdetail, placeofDelivery, vesselName, blType, transflag, createdBy,payer,payerref,shipperAddress };
			val = jdbcTemplate.update(FreshBillOfLaddingQueryUtill.sAddBill, params);

			
 			List<FreshBlContainerBean> containerDetails= objFreshBillOfLaddingBean.getContainerDetails();
			for(int i=0;i<containerDetails.size();i++){
				FreshBlContainerBean bean=containerDetails.get(i);
				 jdbcTemplate.update(FreshBillOfLaddingQueryUtill.INSERT_CONT, new Object[]{getVesselAutoIncrement,bean.getContNo(),bean.getContType(),bean.getContSize()});
			}
			
			UserLog userLog = userlogDao.userLogForInsert(objFreshBillOfLaddingBean, getVesselAutoIncrement, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objFreshBillOfLaddingBean, userLog, null);

			isSuccess = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in add", e);

		}
		return isSuccess;
	}

	@Override
	public FreshBillOfLaddingBean edit(String blno) throws CustomException {
		FreshBillOfLaddingBean objFreshBillOfLaddingBean = new FreshBillOfLaddingBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreshBillOfLaddingQueryUtill.EDIT_BILL, new Object[] { blno });

			for (Map row : rows) {
				objFreshBillOfLaddingBean.setMloName(CommonUtil.returnEmptyForNull(String.valueOf(row.get("mlo"))));
				objFreshBillOfLaddingBean.setShipper(CommonUtil.returnEmptyForNull(String.valueOf(row.get("shipper"))));
				objFreshBillOfLaddingBean.setPayer(CommonUtil.returnEmptyForNull(String.valueOf(row.get("shipper"))));
				objFreshBillOfLaddingBean.setConsignee(CommonUtil.returnEmptyForNull(String.valueOf(row.get("consignee"))));
				objFreshBillOfLaddingBean.setVoyageNo(CommonUtil.returnEmptyForNull(String.valueOf(row.get("voyage"))));
				objFreshBillOfLaddingBean.setPol(CommonUtil.returnEmptyForNull(String.valueOf(row.get("pol"))));
				objFreshBillOfLaddingBean.setPod(CommonUtil.returnEmptyForNull(String.valueOf(row.get("pod"))));
				objFreshBillOfLaddingBean.setNotify(CommonUtil.returnEmptyForNull(String.valueOf(row.get("notify_party"))));
				objFreshBillOfLaddingBean.setAgent(CommonUtil.returnEmptyForNull(String.valueOf(row.get("agent_name_refer"))));
				objFreshBillOfLaddingBean.setNoofpackers(CommonUtil.returnEmptyForNull(String.valueOf(row.get("no_of_pkgs"))));
				objFreshBillOfLaddingBean.setDescofgoods(CommonUtil.returnEmptyForNull(String.valueOf(row.get("description_of_goods"))));
				objFreshBillOfLaddingBean.setGrossweight(CommonUtil.returnEmptyForNull(String.valueOf(row.get("gross_weight"))));
				objFreshBillOfLaddingBean.setMesurement(CommonUtil.returnEmptyForNull(String.valueOf(row.get("measurement"))));
				objFreshBillOfLaddingBean.setFrightdetail(CommonUtil.returnEmptyForNull(String.valueOf(row.get("freight_and_charges"))));
				objFreshBillOfLaddingBean.setPlace(CommonUtil.returnEmptyForNull(String.valueOf(row.get("place_of_delivery"))));
				objFreshBillOfLaddingBean.setVesselId(CommonUtil.returnEmptyForNull(String.valueOf(row.get("ex_vessel"))));
				objFreshBillOfLaddingBean.setPayerref(CommonUtil.returnEmptyForNull(String.valueOf(row.get("shipper_refer"))));	
				objFreshBillOfLaddingBean.setShipperAddress(CommonUtil.returnEmptyForNull(String.valueOf(row.get("shipper_address"))));	
				objFreshBillOfLaddingBean.setBillNo(blno);
				List<FreshBlContainerBean> list= editContainer(blno);
				objFreshBillOfLaddingBean.setContainerDetails(list);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in add", e);

		}
		return objFreshBillOfLaddingBean;
	}
	
	@Override
	public List<FreshBlContainerBean> editContainer(String blno) throws CustomException {
		List<FreshBlContainerBean> list = new ArrayList<FreshBlContainerBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FreshBillOfLaddingQueryUtill.EDIT_BILL_CONT, new Object[] { blno });

			for (Map row : rows) {
				FreshBlContainerBean bean=new FreshBlContainerBean();
				bean.setContType(CommonUtil.returnEmptyForNull(String.valueOf(row.get("cont_type"))));
				bean.setContSize(CommonUtil.returnEmptyForNull(String.valueOf(row.get("cont_size"))));
				bean.setContNo(CommonUtil.returnEmptyForNull(String.valueOf(row.get("container_no"))));
 				list.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in add", e);

		}
		return list;
	}
	@Override
	public BillOfLaddingResultBean editbillofladding(String objBlNo) {

		BillOfLaddingResultBean objPortMasterbean = new BillOfLaddingResultBean();
		BillOfLaddingBean objPortMaster = new BillOfLaddingBean();
		// boolean isAvailablePort = isEditPortCodeExist(objPortMasterId);

		// if (isAvailablePort) {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map portMasterVal = jdbcTemplate.queryForMap(FreshBillOfLaddingQueryUtill.sGetbillofladdinglistValuesOnEDit ,objBlNo);

			objPortMaster.setBillNo(String.valueOf(portMasterVal.get("billNo")));
			objPortMaster.setSailDate(String.valueOf(portMasterVal.get("sailDate")));
			objPortMaster.setBillDate(String.valueOf(portMasterVal.get("billDate")));
			// objPortMaster.setMloName(String.valueOf(portMasterVal.get("mlo")));
			objPortMaster.setShipper1(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("mlo"))));
			objPortMaster.setMloName(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("mlo"))));
			objPortMaster.setNotify(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("notify"))));
			objPortMaster.setLoading(String.valueOf(portMasterVal.get("loading")));
			objPortMaster.setShipper(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("shipperCode"))));
			objPortMaster.setShipperCode(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("shipperCode"))));
			objPortMaster.setConsignee(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("consignee"))));
			objPortMaster.setVessel(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("vessel"))));
			objPortMaster.setVoyage(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("voyage"))));
			objPortMaster.setPol(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("pol"))));
			objPortMaster.setPod(String.valueOf(portMasterVal.get("pod")));
			objPortMaster.setPlace(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("pol"))));
			objPortMaster.setNobillofladding(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("nobillofladding"))));
			objPortMaster.setMarksandnumbers(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("marksandnumbers"))));
			objPortMaster.setNoofpackers(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("noofpackers"))));
			objPortMaster.setDescofgoods(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("descofgoods"))));
			objPortMaster.setGrossweight(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("grossweight"))));
			objPortMaster.setFright(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("fright"))));
			objPortMaster.setService(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("service"))));
			objPortMaster.setMesurement(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("mesurement"))));
			objPortMaster.setAgent(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("agent"))));
			objPortMaster.setValueReceipt(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("valueReceipt"))));
			objPortMaster.setCarriage(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("carriage"))));
			objPortMaster.setFpod(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("fpod"))));
			
			objPortMaster.setConsigneeMloAddr(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("consignee_address"))));
			objPortMaster.setConsigneeMloAddr1(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("consignee_address1"))));
			objPortMaster.setConsigneeMloArea(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("consignee_area"))));
			objPortMaster.setConsigneeMloCountry(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("consignee_country_id"))));
			objPortMaster.setConsigneeMloTelex(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("consignee_tele_num"))));
			objPortMaster.setConsigneeMloAddrsDtl(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("consigneeAddr"))));
			
			objPortMaster.setShipperAdd1(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("MLO_ADDRESS"))));
			objPortMaster.setShipperAdd2(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("MLO_ADDRESS1"))));
			objPortMaster.setShipperTeleNo(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("MLO_OFF_TEL_NUM"))));
			objPortMaster.setPlaceOfdelivery(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("place"))));
			
			
			if(CommonExcelUtils.isEmpty(objPortMaster.getConsigneeMloAddr())){
				objPortMaster.setConsigneeMloAddr(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("MLO_ADDRESS"))));
				objPortMaster.setConsigneeMloAddr1(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("MLO_ADDRESS1"))));
				objPortMaster.setConsigneeMloArea(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("mlo_area"))));
				objPortMaster.setConsigneeMloCountry(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("MLO_country_id"))));
				objPortMaster.setConsigneeMloTelex(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("MLO_OFF_TEL_NUM"))));
				objPortMaster.setConsigneeMloAddrsDtl(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("consigneeMloAddrDtl"))));
			}
			
			objPortMaster.setShipperAdd1(CommonUtil.returnEmptyForNull(String.valueOf(portMasterVal.get("shipper_address"))));
			
			objPortMaster.setisEdit(true);
			objPortMasterbean.setSetEditData(objPortMaster);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in edit of billof ladding", e);
		}
		// }
		return objPortMasterbean;
	}

	@Override
	public boolean updatefresh(FreshBillOfLaddingBean objFreshBillOfLaddingBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 1;
		boolean isSuccess = false;
		// String getBillIdAutoIncrement = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// Map parameters = new HashMap();
			String bltype = "S";
			String mloName = objFreshBillOfLaddingBean.getMloName().trim().toUpperCase();
			String payer = objFreshBillOfLaddingBean.getPayer();
			String payerref = objFreshBillOfLaddingBean.getPayerref();
			String agent = objFreshBillOfLaddingBean.getAgent().trim().toUpperCase();
			String consignee = objFreshBillOfLaddingBean.getConsignee();
			String notify = objFreshBillOfLaddingBean.getNotify();
			String vesselName = objFreshBillOfLaddingBean.getVesselId().trim().toUpperCase();
			String voyage2 = objFreshBillOfLaddingBean.getVoyageNo();
			String service = objFreshBillOfLaddingBean.getService();
			String pol = objFreshBillOfLaddingBean.getPol();
			String pod = objFreshBillOfLaddingBean.getPod();
			String placeofDelivery = objFreshBillOfLaddingBean.getPlace();
			String marksandnumbers = "SOC";
			String noofpackers = objFreshBillOfLaddingBean.getNoofpackers();
			String descofGoods = objFreshBillOfLaddingBean.getDescofgoods();
			String grossweight = objFreshBillOfLaddingBean.getGrossweight();
			String mesurement = objFreshBillOfLaddingBean.getMesurement();
			String temp = objFreshBillOfLaddingBean.getTemp();
			String frightdetail = objFreshBillOfLaddingBean.getFrightdetail();
			String createdBy = userDetails.getUserId();
			String bl_no = objFreshBillOfLaddingBean.getBillNo();
			String shipperAddress = objFreshBillOfLaddingBean.getShipperAddress();
			String transflag = "0";
			String blType = "S";
			Object[] params = new Object[] { mloName, consignee, voyage2, pol, pod, notify, agent, marksandnumbers, noofpackers, descofGoods, grossweight, mesurement,
					frightdetail, placeofDelivery, vesselName, blType, transflag, createdBy,payer,payerref,shipperAddress, bl_no };
			val = jdbcTemplate.update(FreshBillOfLaddingQueryUtill.sUpdateBill, params);
			jdbcTemplate.update(FreshBillOfLaddingQueryUtill.DELETE_CONT, new Object[]{bl_no});
			List<FreshBlContainerBean> containerDetails= objFreshBillOfLaddingBean.getContainerDetails();
			for(int i=0;i<containerDetails.size();i++){
				FreshBlContainerBean bean=containerDetails.get(i);
				 jdbcTemplate.update(FreshBillOfLaddingQueryUtill.INSERT_CONT, new Object[]{bl_no,bean.getContNo(),bean.getContType(),bean.getContSize()});
			}
			
			UserLog userLog = userlogDao.userLogForInsert(objFreshBillOfLaddingBean, bl_no, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objFreshBillOfLaddingBean, userLog, null);

			isSuccess = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in add", e);

		}
		return isSuccess;
	}

	/*
	 * public String getBlno() {
	 * 
	 * String getBillIdAutoIncrement = "";
	 * 
	 * try { String getVesselAutoIncrement = ""; JdbcTemplate jdbcTemplate = new
	 * JdbcTemplate(dataSource); getVesselAutoIncrement =
	 * jdbcTemplate.queryForObject
	 * (FreshBillOfLaddingQueryUtill.getBillIdAutoIncrement, new Object[] { "BL"
	 * }, String.class);
	 * 
	 * } catch (DataAccessException sqle) {
	 * //LOGGER.error("Error in transhipmentHeaderId", sqle); } return
	 * getBillIdAutoIncrement; }
	 */
	@Override
	public List<com.feedertech.common.model.SelectivityBean> getvoyage() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FreshBillOfLaddingResultBean getvoyage(String vesselId) throws Exception {

		FreshBillOfLaddingResultBean resultBean = new FreshBillOfLaddingResultBean();
		List<FreshBillOfLaddingBean> voyageList = new ArrayList<FreshBillOfLaddingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(TranshipmentBookingQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<FreshBillOfLaddingBean>(FreshBillOfLaddingBean.class),
					new Object[] { vesselId });
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public FreshBillOfLaddingResultBean getservice(String voyageNo) throws Exception {
		FreshBillOfLaddingResultBean resultBean = new FreshBillOfLaddingResultBean();
		List<FreshBillOfLaddingBean> serviceList = new ArrayList<FreshBillOfLaddingBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			serviceList = jdbcTemplate.query(FreshBillOfLaddingQueryUtill.GET_SERVICE, new BeanPropertyRowMapper<FreshBillOfLaddingBean>(FreshBillOfLaddingBean.class),
					new Object[] { voyageNo });
			resultBean.setServiceList(serviceList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
}
