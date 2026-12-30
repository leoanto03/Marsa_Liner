package com.feedertech.operation.dpa.tdrconvert;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class TdrConvertDAOImpl implements TdrConvertDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TdrConvertDAOImpl.class);
	@Autowired
	DataSource dataSource;
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	JdbcTemplate jdbcTemplate; 
	
	@Autowired
	UserLogDAO userlogDao;
	
	public HashMap<String, String> getMlo() {
		HashMap<String, String> map = new HashMap<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_MLO_DATA);

			for (Map row : rows) {
				map.put(String.valueOf(row.get("mlo_short_name")), String.valueOf(row.get("mlo_code")));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;
	}

	public HashMap<String, String> getPortCode() {
		HashMap<String, String> map = new HashMap<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_PORT_DATA);

			for (Map row : rows) {
				map.put(String.valueOf(row.get("port_code")), String.valueOf(row.get("port_code")));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;
	}

	public HashMap<String, String> getPortIsoCode() {
		HashMap<String, String> map = new HashMap<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_PORT_DATA);

			for (Map row : rows) {
				map.put(String.valueOf(row.get("port_code")), String.valueOf(row.get("port_code")));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;
	}

	public HashMap<String, String> getBookingData(TdrConvertBean bean) {
		HashMap<String, String> map = new HashMap<>();
		HashMap<String, String> all = new HashMap<>();
		HashMap<String, String> polpodportseq = new HashMap<>();
		HashMap<String, String> polpoddeqmlo = new HashMap<>();
		HashMap<String, String> polpoddeqmlostot = new HashMap<>();

		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_ALL_BOOKING_FOR_VOYAGE);

			for (Map row : rows) {
				polpodportseq.put(String.valueOf(row.get("POLSEQ")) + "-" + String.valueOf(row.get("pol")) + "-" + String.valueOf(row.get("pod")),
						"Y");
				polpoddeqmlo.put(String.valueOf(row.get("POLSEQ")) + "-" + String.valueOf(row.get("pol")) + "-" + String.valueOf(row.get("pod"))
						+ "-" + String.valueOf(row.get("mlo")), "Y");
				polpoddeqmlostot.put(String.valueOf(row.get("POLSEQ")) + "-" + String.valueOf(row.get("pol")) + "-" + String.valueOf(row.get("pod"))
						+ "-" + String.valueOf(row.get("mlo")) + "-" + String.valueOf(row.get("slot")), "Y");

				all.put(String.valueOf(row.get("POLSEQ")) + "-" + String.valueOf(row.get("pol")) + "-" + String.valueOf(row.get("pod")) + "-"
						+ String.valueOf(row.get("mlo")) + "-" + String.valueOf(row.get("slot")) + "-" + String.valueOf(row.get("stack")), "Y");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return map;
	}
	private int checkIntegerValue(String value) {

		int t = 0;
		try {
			if (value.trim() != null && !value.trim().equalsIgnoreCase("null")) {
				t=Integer.parseInt(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	@Override
	public List<TdrConvertResultBean> getPortMsgData(TdrConvertBean bean) {
		List<TdrConvertResultBean> lbean = new ArrayList<>();
		String whereCondition = " ";
		try {
			HashMap<String, String> map = getMlo();
			HashMap<String, String> portmap = getPortCode();
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			if (!checkNullValue(bean.getPod()).isEmpty()) {

				int integerPlaces = bean.getPod().indexOf('-');

				String decimalPlaces = bean.getPod().substring(integerPlaces + 1, bean.getPod().length());
				whereCondition = whereCondition + " and POD_CODE='" + decimalPlaces + "'";
			}

			String query = TdrConvertQueryUtil.GET_TDR_DATA
					+ whereCondition
					+ ")T Group by stack_type,sailing_date,tdr_covert_flag,trim(replace(FT_MLO,'  ','')),FT_SLOT_AC,subslot,ETD,POL_CODE,POD_CODE,POT_CODE,FPOD_CODE,POL_SEQ,POD_SEQ,special_type,shipment_term_dpa) K ORDER BY FT_MLO ";
			System.out.println("query" + query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[] { bean.getVessel(), bean.getVoyage(), bean.getPol() });

			for (Map row : rows) {
				String alertmsg = "";
				TdrConvertResultBean rbean = new TdrConvertResultBean();
				TdrConvertBean tdrSlotMsg = new TdrConvertBean();
				int indx = 0;
				System.out.println(String.valueOf(row.get("FT_SLOT_AC")));
				tdrSlotMsg.setVessel(bean.getVessel());
				tdrSlotMsg.setVoyage(bean.getVoyage());
				tdrSlotMsg.setMlo(checkNullValue(String.valueOf(row.get("FT_MLO_Name"))));
				tdrSlotMsg.setSlotact(checkNullValue(String.valueOf(row.get("FT_SLOT_AC"))));
				tdrSlotMsg.setStack(checkNullValue(String.valueOf(row.get("STACK_TYPE"))));
				tdrSlotMsg.setPol(checkNullValue(String.valueOf(row.get("POL_CODE"))));
				tdrSlotMsg.setPod(checkNullValue(String.valueOf(row.get("POD_CODE"))));
				tdrSlotMsg.setFpod(checkNullValue(String.valueOf(row.get("FPOD_CODE"))));
				tdrSlotMsg.setPolseq(checkNullValue(String.valueOf(row.get("POL_SEQ"))));
				tdrSlotMsg.setSailedDate(checkNullValue(String.valueOf(row.get("sailing_date"))));
				tdrSlotMsg.setTeu(checkNulldoubleValue(String.valueOf(row.get("tEu"))));
				tdrSlotMsg.setWeight(checkNullValue(String.valueOf(row.get("weight"))));
				tdrSlotMsg.setM20(checkNulldoubleValue(String.valueOf(row.get("M20"))));
				tdrSlotMsg.setM40(checkNulldoubleValue(String.valueOf(row.get("M40"))));
				tdrSlotMsg.setM45(checkNulldoubleValue(String.valueOf(row.get("M45"))));
				tdrSlotMsg.setD20(checkNulldoubleValue(String.valueOf(row.get("D20"))));
				tdrSlotMsg.setD40(checkNulldoubleValue(String.valueOf(row.get("D40"))));
				tdrSlotMsg.setD45(checkNulldoubleValue(String.valueOf(row.get("D45"))));
				tdrSlotMsg.setR20(checkNulldoubleValue(String.valueOf(row.get("R20"))));
				tdrSlotMsg.setR40(checkNulldoubleValue(String.valueOf(row.get("R40"))));
				tdrSlotMsg.setOog20(checkNulldoubleValue(String.valueOf(row.get("OOG20"))));
				tdrSlotMsg.setOog40(checkNulldoubleValue(String.valueOf(row.get("OOG40"))));
				tdrSlotMsg.setRi20(checkNulldoubleValue(String.valueOf(row.get("RI20"))));
				tdrSlotMsg.setRi40(checkNulldoubleValue(String.valueOf(row.get("RI40"))));
				tdrSlotMsg.setMh40(checkNulldoubleValue(String.valueOf(row.get("MH40"))));
				tdrSlotMsg.setDh40(checkNulldoubleValue(String.valueOf(row.get("DH40"))));
				tdrSlotMsg.setRh40(checkNulldoubleValue(String.valueOf(row.get("RH40"))));
				tdrSlotMsg.setDi20(checkNulldoubleValue(String.valueOf(row.get("DI20"))));
				tdrSlotMsg.setDi40(checkNulldoubleValue(String.valueOf(row.get("DI40"))));
				tdrSlotMsg.setMi20(checkNulldoubleValue(String.valueOf(row.get("MI20"))));
				tdrSlotMsg.setMi40(checkNulldoubleValue(String.valueOf(row.get("MI40"))));
				tdrSlotMsg.setPodseq(checkNullValue(String.valueOf(row.get("POD_SEQ"))));
				tdrSlotMsg.setPortnet_msg_id(checkNullValue(String.valueOf(row.get("portnet_msg_id"))));	

				tdrSlotMsg.setFlexi20(checkNulldoubleValue(String.valueOf(row.get("flexi20"))));
				tdrSlotMsg.setFlexi40(checkNulldoubleValue(String.valueOf(row.get("flexi40"))));
				tdrSlotMsg.setImco5140(checkNulldoubleValue(String.valueOf(row.get("IMC5140"))));
				tdrSlotMsg.setImco5120(checkNulldoubleValue(String.valueOf(row.get("IMC5120"))));
				
				tdrSlotMsg.setDi45(checkNulldoubleValue(String.valueOf(row.get("DI45"))));
				tdrSlotMsg.setOdo20(checkNulldoubleValue(String.valueOf(row.get("ODO20"))));
				tdrSlotMsg.setOdo40(checkNulldoubleValue(String.valueOf(row.get("ODO40"))));
				tdrSlotMsg.setOogi20(checkNulldoubleValue(String.valueOf(row.get("OOGI20"))));
				tdrSlotMsg.setOogi40(checkNulldoubleValue(String.valueOf(row.get("OOGI40"))));
				
				System.out.println(tdrSlotMsg.getOdo20());
				tdrSlotMsg.setSpecial((String.valueOf(row.get("special_type"))));
				tdrSlotMsg.setShipmentTermDpa((String.valueOf(row.get("shipment_term_dpa"))));
				tdrSlotMsg.setMi40(checkNulldoubleValue(String.valueOf(row.get("MI40"))));
				tdrSlotMsg.setTotalmoves(checkNulldoubleValue(String.valueOf(row.get("totalmoves"))));

				tdrSlotMsg.setMloCode(checkNullValue(String.valueOf(row.get("FT_MLO_CODE"))));

				tdrSlotMsg.setSlotLoss(checkNullValue(String.valueOf(row.get("OOG_SLOT_LOSS"))));

				tdrSlotMsg.setTdrcovertflag(checkNullValue(String.valueOf(row.get("tdr_covert_flag"))));
				tdrSlotMsg.setSubslot(checkNullValue(String.valueOf(row.get("subslot"))));
				tdrSlotMsg.setUnNo(checkNullValue(String.valueOf(row.get("un_no"))));

				String mlo = map.get(tdrSlotMsg.getMlo());
				if (mlo == null) {
					alertmsg = tdrSlotMsg.getMlo() + " Customer not present in system";
				}
				int count = 0;
				count=jdbcTemplate.queryForObject(TdrConvertQueryUtil.CHECK_LOADING_EXISTS,
						new Object[]{bean.getVoyage(),tdrSlotMsg.getPol(),tdrSlotMsg.getPolseq(),tdrSlotMsg.getPod()}, Integer.class);
				

				/*if (checkNullValue(String.valueOf(row.get("tdr_covert_flag"))).equals("Y")) {
					alertmsg = tdrSlotMsg.getVoyage() + " Already Convert To TDR ";
				}*/
				if (count>0) {
					alertmsg = tdrSlotMsg.getVoyage() + " TDR Conversion already done for this Combination";
				} 

				String pol = "";
				String pod = "";
				String slotact = "";
				String stack = "";
				String fpod = "";
				String polseq = "";
				String podseq = "";
				String subslotact = "";
				pol = portmap.get(tdrSlotMsg.getPol().trim());
				pod = portmap.get(tdrSlotMsg.getPod().trim());
				slotact = map.get(tdrSlotMsg.getSlotact().trim());
				subslotact = map.get(tdrSlotMsg.getSubslot().trim());
				fpod = portmap.get(tdrSlotMsg.getFpod().trim());
				stack = tdrSlotMsg.getStack();
				System.out.println(stack);
				polseq = tdrSlotMsg.getPolseq();
				podseq = tdrSlotMsg.getPodseq();
//				String bookingexist = TdrConvertQueryUtil.GET_BOOKING_FOR_VOYAGE;
				List<Map<String, Object>> bookrows = new ArrayList<>();
//						+ "and stack like '%" + stack + "%'";
				if (checkNullValue(stack.trim()).isEmpty()) {
//					bookingexist = TdrConvertQueryUtil.GET_BOOKING_FOR_VOYAGE;
					bookrows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_BOOKING_FOR_VOYAGE + " and (null_or_empty('"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"') or '"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"' not in ('CYTK','FI/CY','CYFO','CY/FO') or ('"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"' in ('CYTK','FI/CY','CYFO','CY/FO') and shipment= '"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"') ) "
							+ " and null_or_empty(special,''::text)=null_or_empty('"+tdrSlotMsg.getSpecial()+"'::text,''::text) ", new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod, mlo,
							slotact, subslotact, fpod ,checkIntegerValue(podseq) });
				}else{
					bookrows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_BOOKING_FOR_VOYAGE + " and (null_or_empty('"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"') or '"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"' not in ('CYTK','FI/CY','CYFO','CY/FO') or ('"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"' in ('CYTK','FI/CY','CYFO','CY/FO') and shipment= '"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"') ) "
							+ " and null_or_empty(special,''::text)=null_or_empty('"+tdrSlotMsg.getSpecial()+"'::text,''::text) and stack = '" + stack + "'", new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod, mlo,
							slotact, subslotact, fpod ,checkIntegerValue(podseq) });
					if(bookrows==null || bookrows.size()==0 ){
						bookrows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_BOOKING_FOR_VOYAGE + " and (null_or_empty('"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"') or '"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"' not in ('CYTK','FI/CY','CYFO','CY/FO') or ('"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"' in ('CYTK','FI/CY','CYFO','CY/FO') and shipment= '"+tdrSlotMsg.getShipmentTermDpa().toUpperCase() +"') ) "
								+ "  and  null_or_empty(special,''::text)=null_or_empty('"+tdrSlotMsg.getSpecial()+"'::text,''::text) and ('"+stack+"'::text =any(string_to_array( trim(replace(replace(stack, ', ', ','),' ,',',')),','))  ) ", new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod, mlo,
								slotact, subslotact, fpod ,checkIntegerValue(podseq) });
					}
				}
				tdrSlotMsg.setBookSlotLoss("0");
//				System.out.println(bookingexist + "--" + bean.getVoyage() + "--" + pol + "--" + polseq + "--" + pod + "--" + mlo + "--" + slotact
//						+ "---" + subslotact);
//				List<Map<String, Object>> bookrows = jdbcTemplate.queryForList(bookingexist, new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod, mlo,
//						slotact, subslotact, fpod });

				if (bookrows.size() > 0) {
					for (Map brow : bookrows) {
						tdrSlotMsg.setRemarks(checkNullValue(String.valueOf(brow.get("remarks"))).replace("'", "")  + checkNullValue(String.valueOf(row.get("REMARKS_TDR"))));
						tdrSlotMsg.setDataExists("Y");
						tdrSlotMsg.setBookingStack(checkNullValue(String.valueOf(brow.get("stack"))));
						if(tdrSlotMsg.getOog20()>0 || tdrSlotMsg.getOog40()>0 ){
//							tdrSlotMsg.setBookSlotLoss(checkNullValue(String.valueOf(brow.get("OOG_SLOT_LOSS"))));	
//							tdrSlotMsg.setSlotLoss(checkNullValue(String.valueOf(brow.get("OOG_SLOT_LOSS"))));
						}else{
							tdrSlotMsg.setBookSlotLoss("0");
							tdrSlotMsg.setSlotLoss("0");
						}
					}
				} else {
					tdrSlotMsg.setRemarks(checkNullValue(String.valueOf(row.get("REMARKS_TDR"))));
					tdrSlotMsg.setDataExists("N");
					tdrSlotMsg.setBookingStack("");
					System.out.println(slotact);
					if (tdrSlotMsg.getSlotact().equals("MARSALINER")) {// && (pol.equals("AEJE2") || pol.equals("AEJE3") || pol.equals("AEJE1"))
						alertmsg = "FOR " + bean.getVoyage() + " - VOYAGE, " + tdrSlotMsg.getMlo() + " -MLO ," + pol + " - POL, " + pod + " - POD  ,"
								+ fpod + "  - FPOD ,  " + stack + " - STACK ,  MARSALINER - Slot and " + tdrSlotMsg.getSubslot()
								+ " - Subslot,"+tdrSlotMsg.getSpecial()+" - Special,"+tdrSlotMsg.getShipmentTermDpa()+" Shipment, booking not in system";
					}
				}

				rbean.setObjTdrConvertBean(tdrSlotMsg);
				rbean.setMessage(alertmsg);
				rbean.setSuccess(false);
				if (alertmsg.isEmpty()) {
					rbean.setSuccess(true);
				}

				lbean.add(rbean);

			}
		} catch (Exception e) {
			TdrConvertResultBean tdrResult = new TdrConvertResultBean();
			TdrConvertBean tdrSlotMsg = new TdrConvertBean();
			tdrResult.setObjTdrConvertBean(tdrSlotMsg);
			tdrResult.setMessage("Unable to show data");
			tdrResult.setSuccess(false);
			lbean.add(tdrResult);

			e.printStackTrace();
		}
		return lbean;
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

	private double checkNulldoubleValue(String value) {

		double t = 0;
		try {
			t = Double.parseDouble(value);
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				t = 0;
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	@Override
	public String convertToSlot(TdrConvertBean bean) {
		String alert = "";
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			String poarr[] = bean.getPol().split("-");

			String podarr[] = bean.getPod().split("-");

			if (!checkNullValue(bean.getPol()).isEmpty() && !checkNullValue(bean.getPod()).isEmpty()) {
				List<Map<String, Object>> bookrows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_FT_CTRL_EXISTS,
						new Object[] { bean.getVoyage(), checkIntegerValue(poarr[0]), poarr[1], podarr[1] });
				int count = 0;

				for (Map brow : bookrows) {
					count = Integer.parseInt(String.valueOf(brow.get("countdata")));
				}
				if (count == 0) {
					alert = "No data available for POL-" + poarr[1] + " and POD -" + podarr[1] + " in PortNet message";
					return alert;
				}
			}
			if (!checkNullValue(bean.getPol()).isEmpty()) {
				List<Map<String, Object>> bookrows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_FT_CTRL_POL_EXISTS,
						new Object[] { bean.getVoyage(), checkIntegerValue(poarr[0]), poarr[1] });
				int count = 0;

				for (Map brow : bookrows) {
					count = Integer.parseInt(String.valueOf(brow.get("countdata")));
				}
				if (count == 0) {
					alert = "No data available for POL-" + poarr[1] + " in PortNet message";
					return alert;
				}
			}
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			String sCurrentdate = sdf.format(new Date());
			
			
			bean.setPolseq(poarr[0]);
			HashMap<String, String> portmap = getPortCode();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<Map<String, Object>> bookrows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_SLOT_EXISTS,
					new Object[] { bean.getVoyage(), bean.getPolseq() });
			int count = 0;

			for (Map brow : bookrows) {
				count = Integer.parseInt(String.valueOf(brow.get("countdata")));
			}
			System.out.println(count);
			if (count == 0) {
				String pol = portmap.get(poarr[1]);
				String slothdr = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_SLOT_MSG_ID, String.class);

				String INSERT_INTO_SLOT_HDR = "INSERT INTO SLOT_MSG_HDR (SLOT_MSG_ID, SLOT_MSG_DT, VESSEL_ID, VOYAGE_NO, PORT, SAILING_DT,CREATED_BY, CREATED_DT)"
						+ " VALUES("
						+ "	'"
						+ slothdr
						+ "',now(),'"
						+ bean.getVessel()
						+ "','"
						+ bean.getVoyage()
						+ "','"
						+ pol
						+ "','"+sCurrentdate+"','"
						+ userId + "',now())";
				System.out.println(INSERT_INTO_SLOT_HDR);
				String slot = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_SLOT_DTL_ID, String.class);
				jdbcTemplate.update(INSERT_INTO_SLOT_HDR, new Object[] {});
				jdbcTemplate.update(TdrConvertQueryUtil.INSERT_INTO_SLOT_DTL, new Object[] { slothdr, bean.getVoyage(), checkIntegerValue(bean.getPolseq()) });

				alert = "Data saved successfully";
				jdbcTemplate.update(TdrConvertQueryUtil.DELETE_DUPLICATE_CONTAINER, new Object[] { bean.getVoyage(), bean.getVoyage() });
				jdbcTemplate.update(TdrConvertQueryUtil.REMOVE_TRANS_CONTAINERS, new Object[] { bean.getVoyage(),pol,bean.getPolseq() });
				List<Map<String, Object>> drows = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_FT_TRANS_DATA,
						new Object[] { bean.getVoyage(),checkIntegerValue(bean.getPolseq()), poarr[1] });
			 

				for (Map drow : drows) { 
					jdbcTemplate.update(TdrConvertQueryUtil.RE_UPDATE_DATA, new Object[] { drow.get("voyage_id"), drow.get("pol_code"), drow.get("pod_code"), drow.get("ft_mlo") });
					
				}
				 
				jdbcTemplate.queryForList(TdrConvertQueryUtil.UPDATE_CONTAINER_TYPE, new Object[] { bean.getVoyage(),poarr[1]});
			
				
			} else {
				alert = "Data already exists";
			}

		} catch (Exception e) {
			alert = "Unable to convert to slot.Try again" +e.getMessage();
			e.printStackTrace();
		}
		return alert;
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

	@Override
	public String convertToTdr(List<TdrConvertBean> list) {
		String alert = "";
		try {
			HashMap<String, String> map = getMlo();
			HashMap<String, String> portmap = getPortCode();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);

//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			for (TdrConvertBean bean : list) {
				System.out.println(" bean.getTeu()" + bean.getTeu());
				String pol = "";
				String pod = "";
				String slotact = "";
				String subslotact = "";
				String stack = "";
				String polseq = "";
				String podseq = "";
				String mlo = "";
				pol = portmap.get(bean.getPol().trim());
				pod = portmap.get(bean.getPod().trim());

				String fpod = "";
				slotact = map.get(bean.getSlotact().trim());
				subslotact = map.get(bean.getSubslot().trim());
				stack = bean.getStack();
				polseq = bean.getPolseq();
				podseq = bean.getPodseq();
				mlo = map.get(bean.getMlo().trim());

				if (checkNullValue(bean.getFpod()).isEmpty()) {
					fpod = pod;
				} else {
					fpod = portmap.get(bean.getFpod().trim());
				}

				String shipper = "";
				if ("MARSALINER".equals(bean.getSlotact())){
					shipper = mlo;
				}else{
					shipper = slotact;
				}
				List<Map<String, Object>> bookrows1 = new ArrayList<>();
				String bookingexist1 = TdrConvertQueryUtil.GET_BOOKING_FOR_VOYAGE +" and (null_or_empty('"+bean.getShipmentTermDpa().toUpperCase() +"') or '"+bean.getShipmentTermDpa().toUpperCase() +"' not in ('CYTK','FI/CY','CYFO','CY/FO') or ('"+bean.getShipmentTermDpa().toUpperCase() +"' in ('CYTK','FI/CY','CYFO','CY/FO') and shipment= '"+bean.getShipmentTermDpa().toUpperCase() +"') ) "
						+ " and null_or_empty(special,''::text)=null_or_empty('"+bean.getSpecial() +"'::text,''::text)  " ;
				if (checkNullValue(stack.trim()).isEmpty()) {
//					bookingexist1 = TdrConvertQueryUtil.GET_BOOKING_FOR_VOYAGE;
					bookrows1 = jdbcTemplate.queryForList(bookingexist1, new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod, mlo,
							slotact, subslotact, fpod,checkIntegerValue(podseq) });
				}else{
					System.out.println(bookingexist1 + "--" + bean.getVoyage() + "--" + pol + "--" + polseq + "--" + pod + "--" + mlo + "--" + slotact
							+ "---" + subslotact);
					bookingexist1 = TdrConvertQueryUtil.GET_BOOKING_FOR_VOYAGE + "and stack = '" + stack + "'  and (null_or_empty('"+bean.getShipmentTermDpa().toUpperCase() +"') or '"+bean.getShipmentTermDpa().toUpperCase() +"' not in ('CYTK','FI/CY','CYFO','CY/FO') or ('"+bean.getShipmentTermDpa().toUpperCase() +"' in ('CYTK','FI/CY','CYFO','CY/FO') and shipment= '"+bean.getShipmentTermDpa().toUpperCase() +"') )"
							+ " and  null_or_empty(special,''::text)=null_or_empty('"+bean.getSpecial()+"'::text,''::text) ";
					bookrows1 = jdbcTemplate.queryForList(bookingexist1, new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod, mlo,
							slotact, subslotact, fpod,checkIntegerValue(podseq) });
					if(bookrows1==null || bookrows1.size()==0){
						///string_to_array(   trim(both ' ' from regexp_replace(stack, '\\s*,\\s*', ',')), ',','g')
						bookingexist1 = TdrConvertQueryUtil.GET_BOOKING_FOR_VOYAGE + "  and (null_or_empty('"+bean.getShipmentTermDpa().toUpperCase() +"') or '"+bean.getShipmentTermDpa().toUpperCase() +"' not in ('CYTK','FI/CY','CYFO','CY/FO') or ('"+bean.getShipmentTermDpa().toUpperCase() +"' in ('CYTK','FI/CY','CYFO','CY/FO') and shipment= '"+bean.getShipmentTermDpa().toUpperCase() +"') ) "
								+ " and  null_or_empty(special,''::text)=null_or_empty('"+bean.getSpecial()+"'::text,''::text) and ('"+stack+"'::text =any(string_to_array( trim(replace(replace(stack, ', ', ','),' ,',',')),','))  )";
						bookrows1 = jdbcTemplate.queryForList(bookingexist1, new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod, mlo,
								slotact, subslotact, fpod,checkIntegerValue(podseq) });
					}
				}
				if (bookrows1.size() > 0) {
					bean.setDataExists("Y");
				}
				if (bean.getDataExists().equals("Y")) {
					List<Map<String, Object>> bookrows = new ArrayList<>();
					String bookingexist = TdrConvertQueryUtil.GET_COUNT_DATA ;
					//+ "and stack like '%" + stack + "%') a";
					if (checkNullValue(stack.trim()).isEmpty()) {
						bookingexist = TdrConvertQueryUtil.GET_COUNT_DATA + "  and (null_or_empty('"+bean.getShipmentTermDpa().toUpperCase() +"') or '"+bean.getShipmentTermDpa().toUpperCase() +"' not in ('CYTK','FI/CY','CYFO','CY/FO') or ('"+bean.getShipmentTermDpa().toUpperCase() +"' in ('CYTK','FI/CY','CYFO','CY/FO') and shipment= '"+bean.getShipmentTermDpa().toUpperCase() +"') )"
								+ " and  null_or_empty(special,''::text)=null_or_empty('"+bean.getSpecial()+"'::text,''::text) )a";
						System.out.println(bookingexist + "--" + bean.getVoyage() + "--" + pol + "--" + polseq + "--" + pod + "--" + mlo + "--" + slotact);
						bookrows = jdbcTemplate.queryForList(bookingexist, new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod,
						mlo, slotact, subslotact,fpod });
					}else{
						bookingexist = TdrConvertQueryUtil.GET_COUNT_DATA + " and stack = '" + stack + "'  and (null_or_empty('"+bean.getShipmentTermDpa().toUpperCase() +"') or '"+bean.getShipmentTermDpa().toUpperCase() +"' not in ('CYTK','FI/CY','CYFO','CY/FO') or ('"+bean.getShipmentTermDpa().toUpperCase() +"' in ('CYTK','FI/CY','CYFO','CY/FO') and shipment= '"+bean.getShipmentTermDpa().toUpperCase() +"') )"
								+ " and  null_or_empty(special,''::text)=null_or_empty('"+bean.getSpecial()+"'::text,''::text) ) a";
						System.out.println(bookingexist + "--" + bean.getVoyage() + "--" + pol + "--" + polseq + "--" + pod + "--" + mlo + "--" + slotact);
						bookrows = jdbcTemplate.queryForList(bookingexist, new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod,
						mlo, slotact, subslotact,fpod });
						if(bookrows==null || bookrows.size()==0 || Integer.parseInt(String.valueOf(((Map)bookrows.get(0)).get("countdata")))==0 ){
							bookingexist = TdrConvertQueryUtil.GET_COUNT_DATA + "  and (null_or_empty('"+bean.getShipmentTermDpa().toUpperCase() +"') or '"+bean.getShipmentTermDpa().toUpperCase() +"' not in ('CYTK','FI/CY','CYFO','CY/FO') or ('"+bean.getShipmentTermDpa().toUpperCase() +"' in ('CYTK','FI/CY','CYFO','CY/FO') and shipment= '"+bean.getShipmentTermDpa().toUpperCase() +"') )"
									+ " and  null_or_empty(special,''::text)=null_or_empty('"+bean.getSpecial()+"'::text,''::text) and ('"+stack+"'::text =any(string_to_array( trim(replace(replace(stack, ', ', ','),' ,',',')),','))  ) ) a";
							System.out.println(bookingexist + "--" + bean.getVoyage() + "--" + pol + "--" + polseq + "--" + pod + "--" + mlo + "--" + slotact);
							bookrows = jdbcTemplate.queryForList(bookingexist, new Object[] { bean.getVoyage(), pol, checkIntegerValue(polseq), pod,
							mlo, slotact, subslotact,fpod });
						}
					}
					

					int count = 0;
					String bookingdtlid = "";
					String loadingid = "";
					String PODSEQ = "";
					for (Map brow : bookrows) {
						count = Integer.parseInt(String.valueOf(brow.get("countdata")));
						bookingdtlid = String.valueOf(brow.get("bookingdtldata"));

					}
					String remarks = checkNullValue(bean.getRemarks()).replace("'", "");

					bean.setRemarks(remarks);

					if (count > 1 && checkNullValue(bean.getSlotact()).equals("MARSALINER")) {

						String arr[] = bookingdtlid.split(",");
						for (int i = 0; i < arr.length; i++) {
							loadingid = jdbcTemplate.queryForObject(TdrConvertQueryUtil.getAutoGenerateLoadingId, String.class);
							
							jdbcTemplate.update(TdrConvertQueryUtil.DELETE_LOADING, new Object[] {  arr[i] });							

							jdbcTemplate.update(TdrConvertQueryUtil.UNAPPROVEBOOKING, new Object[] { userId, arr[i] });							

							jdbcTemplate.update(TdrConvertQueryUtil.INSERT_MULTIPLE_DATA, new Object[] { loadingid, userId, bean.getSailedDate(),
									arr[i] });
							jdbcTemplate.update(TdrConvertQueryUtil.APPROVEBOOKING, new Object[] { userId, arr[i] });
							
							jdbcTemplate.update("update ft_ctr_dtl set book_dtl_id='"+arr[i]+"' where CONTAINER_NO  in ('"+bean.getPortnet_msg_id()+"') and voyage_id='"+bean.getVoyage()+"'");
						}

					} else if (count > 1 && !checkNullValue(bean.getSlotact()).equals("MARSALINER")) {
						String arr[] = bookingdtlid.split(",");
						loadingid = jdbcTemplate.queryForObject(TdrConvertQueryUtil.getAutoGenerateLoadingId, String.class);
						for (int i = 0; i < arr.length; i++) {
							if (i == 0) {
								int existid = 0;
								List<Map<String, Object>> tdrbookid = jdbcTemplate.queryForList(TdrConvertQueryUtil.CHECK_APPROVE_OR_NOT,
										new Object[] { arr[i] });

								for (Map boorow : tdrbookid) {
									existid = (int) checkNulldoubleValue(String.valueOf(boorow.get("exist")));
								}
								if (existid == 0) {
									String bl_generated = "B";
									String flag = "0";
									String SHIPMENT = "";
									String IMCHARGE = "", INVOICE_TO = "", WO_NO = "0", EX_VOYAGE = "",BILLING_TERMS="";

									List<Map<String, Object>> slotLossMap = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_SLOT_LOSS,
											new Object[] { arr[i] });
									bean.setTeu(bean.getTeu() - checkNulldoubleValue(bean.getSlotLoss()));
									for (Map slmap : slotLossMap) {
										double stloss = checkNulldoubleValue(String.valueOf(slmap.get("slotloss")));
										bl_generated = checkNullValue(String.valueOf(slmap.get("bl_generated")));
										flag = checkNullValue(String.valueOf(slmap.get("flag")));
										SHIPMENT = checkNullValue(String.valueOf(slmap.get("SHIPMENT")));
										IMCHARGE = checkNullValue(String.valueOf(slmap.get("IMCHARGE")));
										INVOICE_TO = checkNullValue(String.valueOf(slmap.get("INVOICE_TO")));
										WO_NO = checkNullValue(String.valueOf(slmap.get("WO_NO"))).replace("'", "");;
										EX_VOYAGE = checkNullValue(String.valueOf(slmap.get("EX_VOYAGE")));
										BILLING_TERMS=checkNullValue(String.valueOf(slmap.get("BILLING_TERMS")));
										bean.setSpecial(String.valueOf(slmap.get("special")));
										if(bean.getOog20()>0 || bean.getOog40()>0){
//											bean.setSlotLoss(String.valueOf(stloss));		
										}else{
											bean.setSlotLoss(String.valueOf("0"));
										}
									}
									bean.setTeu(bean.getTeu() + checkNulldoubleValue(bean.getSlotLoss()));
									// bean.getSlotLoss()
									System.out.println(loadingid + "," + userId + "," + arr[i]);
									
								/*	int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,Types.DOUBLE,
											Types.DOUBLE, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
                                             Types.INTEGER, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR,Types.INTEGER,
											Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
											Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
											Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
											Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
											Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,Types.VARCHAR  };
									Object[] paramsDtl = new Object[] {loadingid,bean.getVoyage(), arr[i],pol, pod,mlo, (int)bean.getTeu(), bean.getWeight(),
											getDoubleValue(bean.getSlotLoss()), bean.getMh40(), bean.getDh40(),bean.getRh40(),bean.getDi20(),bean.getDi40(),
											bean.getPolseq(), bean.getRemarks(), userId, bl_generated,bean.getSailedDate(), bean.getPodseq(), slotact,flag
											,bean.getMi20(),bean.getMi40(), bean.getStack(), bean.getM20(), bean.getM40(), bean.getM45(), bean.getD20(), bean.getD40()
											, bean.getD45(), bean.getR20(),bean.getR40(), bean.getOog20(), bean.getOog40(), bean.getRi20(),bean.getRi40(),bean.getFlexi20()
											,bean.getFlexi40(), bean.getImco5120(), bean.getImco5140(), bean.getSpecial(),shipper, fpod, subslotact,SHIPMENT,IMCHARGE,INVOICE_TO ,
											WO_NO,EX_VOYAGE ,bean.getDi45()
											,bean.getOdo20(),bean.getOdo40(),bean.getOogi20(),bean.getOogi40(),BILLING_TERMS};
									
									 jdbcTemplate.update(TdrConvertQueryUtil.INSERT_LOADING, paramsDtl, typesDtl);
									*/
									SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
									Date javaDate = dateFormat.parse(bean.getSailedDate());
									String sallingdate = dateFormat.format(javaDate);
									String INSERT_LOADING = "insert into LOADING_SUMMARY(LOADING_ID,LOADING_DT,VOYAGE_ID,BOOK_DTL_ID, "
											+ " POL,POD, "
											+ " MLO,"
											+ " NO_OF_TEUS,TOTAL_WEIGHT,"
											+ " OOG_SLOT_LOSS,MH40,DH40,RH40,DI20,DI40,STATUS,PORT_SEQUENCE,REMARKS,"
											+ " CREATED_BY,CREATED_DT,"
											+ " TRANSSHIPMENT_COMPLETION_FLAG,BL_GENERATED,"
											+ " SAILING_DT,POD_SEQ,SLOT_CODE,FLAG,"
											+ " MI20,MI40,STACK_TYPE,M20,"
											+ " M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,IS_DPA,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,SPECIAL,SHIPPER_ID,FPOD,subslot,SHIPMENT,INCHARGE,INVOICE_TO,WO_NO,EXVOYAGE,di45,odo20,odo40,oogi20,oogi40,BILLING_TERMS,total_moves) "
											+ "values ('"
											+ loadingid
											+ "',now(),'"
											+ bean.getVoyage()
											+ "','"
											+ arr[i]
											+ "',"
											+ "'"
											+ pol
											+ "','"
											+ pod
											+ "','"
											+ mlo
											+ "',"
											+ (int)bean.getTeu()
											+ ","
											+ bean.getWeight()
											+ ","
											+ getDoubleValue(bean.getSlotLoss())
											+ ","
											+ ""
											+ bean.getMh40()
											+ ","
											+ bean.getDh40()
											+ ","
											+ bean.getRh40()
											+ ","
											+ bean.getDi20()
											+ ","
											+ bean.getDi40()
											+ ",1,"
											+ bean.getPolseq()
											+ ",'"
											+ bean.getRemarks()
											+ "',"
											+ " '"
											+ userId
											+ "',now(),'B','"
											+ bl_generated
											+ "','"
											+ sallingdate
											+ "',"
											+ bean.getPodseq()
											+ ",'"
											+ slotact
											+ "',"
											+ flag
											+ ","
											+ bean.getMi20()
											+ ","
											+ bean.getMi40()
											+ ","
											+ "'"
											+ bean.getStack()
											+ "',"
											+ ""
											+ bean.getM20()
											+ ","
											+ bean.getM40()
											+ ","
											+ bean.getM45()
											+ ","
											+ bean.getD20()
											+ ","
											+ bean.getD40()
											+ ","
											+ bean.getD45()
											+ ","
											+ bean.getR20()
											+ ","
											+ bean.getR40()
											+ ","
											+ bean.getOog20()
											+ ","
											+ bean.getOog40()
											+ ","
											+ bean.getRi20()
											+ ","
											+ bean.getRi40()
											+ ",'Y' ,"
											+ bean.getFlexi20()
											+ ","
											+ bean.getFlexi40()
											+ ","
											+ bean.getImco5120()
											+ ","
											+ bean.getImco5140()
											+ ",'"
											+ checkNullValue(bean.getSpecial())
											+ "','"
											+ shipper
											+ "','"
											+ fpod
											+ "','"
											+ subslotact
											+ "','"
											+ SHIPMENT
											+ "','" + IMCHARGE + "','" + INVOICE_TO + "','" + WO_NO + "','" + EX_VOYAGE + "',"+bean.getDi45()+""
													+ ","+bean.getOdo20()+","+bean.getOdo40()+","+bean.getOogi20()+","+bean.getOogi40()+",'"+BILLING_TERMS+"',"
											+ (int)bean.getTotalmoves()
											+ ")";
									
									jdbcTemplate.update("update ft_ctr_dtl set book_dtl_id='"+arr[i]+"' where CONTAINER_NO  in ('"+bean.getPortnet_msg_id()+"') and voyage_id='"+bean.getVoyage()+"'");

									jdbcTemplate.update(INSERT_LOADING);
								}

								jdbcTemplate.update(TdrConvertQueryUtil.APPROVEBOOKING, new Object[] { userId, arr[i] });
							} else {
								jdbcTemplate.update("update ft_ctr_dtl set book_dtl_id='"+arr[0]+"' where CONTAINER_NO  in ('"+bean.getPortnet_msg_id()+"') and voyage_id='"+bean.getVoyage()+"'");
								jdbcTemplate.update(TdrConvertQueryUtil.APPROVEBOOKING, new Object[] { userId, arr[i] });

							}
						}
					} else {
						loadingid = jdbcTemplate.queryForObject(TdrConvertQueryUtil.getAutoGenerateLoadingId, String.class);

						int existid = 0;
						List<Map<String, Object>> tdrbookid = jdbcTemplate.queryForList(TdrConvertQueryUtil.CHECK_APPROVE_OR_NOT,
								new Object[] { bookingdtlid });

						for (Map boorow : tdrbookid) {
							existid = (int) checkNulldoubleValue(String.valueOf(boorow.get("exist")));
						}
						if (existid == 0) {

							String bl_generated = "B";
							String flag = "0";
							String SHIPMENT = "", IMCHARGE = "", INVOICE_TO = "", EX_VOYAGE = "", WO_NO = "0",BILLING_TERMS="";

							bean.setTeu(bean.getTeu() - checkNulldoubleValue(bean.getSlotLoss()));
							List<Map<String, Object>> slotLossMap = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_SLOT_LOSS,
									new Object[] { bookingdtlid });

							for (Map slmap : slotLossMap) {
								double stloss = checkNulldoubleValue(String.valueOf(slmap.get("slotloss")));
								bl_generated = checkNullValue(String.valueOf(slmap.get("bl_generated")));
								flag = checkNullValue(String.valueOf(slmap.get("flag")));
								SHIPMENT = checkNullValue(String.valueOf(slmap.get("SHIPMENT")));
								IMCHARGE = checkNullValue(String.valueOf(slmap.get("IMCHARGE")));
								INVOICE_TO = checkNullValue(String.valueOf(slmap.get("INVOICE_TO")));
								WO_NO = checkNullValue(String.valueOf(slmap.get("WO_NO"))).replace("'", "");;
								EX_VOYAGE = checkNullValue(String.valueOf(slmap.get("EX_VOYAGE")));
								bean.setSpecial(String.valueOf(slmap.get("special")));
								BILLING_TERMS=checkNullValue(String.valueOf(slmap.get("BILLING_TERMS")));
								if (checkNullValue(bean.getSlotact()).equals("MARSALINER")) {
									if(bean.getOog20()>0 || bean.getOog40()>0){
//										bean.setSlotLoss(String.valueOf(stloss));		
									}else{
										bean.setSlotLoss(String.valueOf("0"));
									}
								 }
							}
							bean.setTeu(bean.getTeu() + checkNulldoubleValue(bean.getSlotLoss()));
							
						/*	int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER,Types.DOUBLE,
									Types.DOUBLE, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
                                     Types.INTEGER, Types.VARCHAR,Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR,Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
									Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
									Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,Types.VARCHAR  };
							Object[] paramsDtl = new Object[] {loadingid,bean.getVoyage(), bookingdtlid,pol, pod,mlo, (int)bean.getTeu(), bean.getWeight(),
									getDoubleValue(bean.getSlotLoss()), bean.getMh40(), bean.getDh40(),bean.getRh40(),bean.getDi20(),bean.getDi40(),
									bean.getPolseq(), bean.getRemarks(), userId, bl_generated,bean.getSailedDate(), bean.getPodseq(), slotact,flag
									,bean.getMi20(),bean.getMi40(), bean.getStack(), bean.getM20(), bean.getM40(), bean.getM45(), bean.getD20(), bean.getD40()
									, bean.getD45(), bean.getR20(),bean.getR40(), bean.getOog20(), bean.getOog40(), bean.getRi20(),bean.getRi40(),bean.getFlexi20()
									,bean.getFlexi40(), bean.getImco5120(), bean.getImco5140(), bean.getSpecial(),shipper, fpod, subslotact,SHIPMENT,IMCHARGE,INVOICE_TO ,
									WO_NO,EX_VOYAGE ,bean.getDi45()
									,bean.getOdo20(),bean.getOdo40(),bean.getOogi20(),bean.getOogi40(),BILLING_TERMS};
							
							 jdbcTemplate.update(TdrConvertQueryUtil.INSERT_LOADING, paramsDtl, typesDtl);*/
							SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
							Date javaDate = dateFormat.parse(bean.getSailedDate());
							String sallingdate = dateFormat.format(javaDate);
							String INSERT_LOADING = "insert into LOADING_SUMMARY(LOADING_ID,LOADING_DT,VOYAGE_ID,BOOK_DTL_ID, "
									+ " POL,POD, "
									+ " MLO,"
									+ " NO_OF_TEUS,TOTAL_WEIGHT,"
									+ " OOG_SLOT_LOSS,MH40,DH40,RH40,DI20,DI40,STATUS,PORT_SEQUENCE,REMARKS,"
									+ " CREATED_BY,CREATED_DT,"
									+ " TRANSSHIPMENT_COMPLETION_FLAG,BL_GENERATED,"
									+ " SAILING_DT,POD_SEQ,SLOT_CODE,FLAG,"
									+ " MI20,MI40,STACK_TYPE,M20,"
									+ " M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,SPECIAL,IS_DPA,SHIPPER_ID,FPOD,subslot,SHIPMENT,INCHARGE,INVOICE_TO,WO_NO,EXVOYAGE,di45,odo20,odo40,oogi20,oogi40,BILLING_TERMS,total_moves) "
									+ "values ('"
									+ loadingid
									+ "',now(),'"
									+ bean.getVoyage()
									+ "','"
									+ bookingdtlid
									+ "',"
									+ "'"
									+ pol
									+ "','"
									+ pod
									+ "','"
									+ mlo
									+ "',"
									+ (int)bean.getTeu()
									+ ","
									+ bean.getWeight()
									+ ","
									+ getDoubleValue(bean.getSlotLoss())
									+ ","
									+ ""
									+ bean.getMh40()
									+ ","
									+ bean.getDh40()
									+ ","
									+ bean.getRh40()
									+ ","
									+ bean.getDi20()
									+ ","
									+ bean.getDi40()
									+ ",1,"
									+ bean.getPolseq()
									+ ",'"
									+ bean.getRemarks()
									+ "',"
									+ " '"
									+ userId
									+ "',now(),'B','"
									+ bl_generated
									+ "','"
									+ sallingdate
									+ "',"
									+ bean.getPodseq()
									+ ",'"
									+ slotact
									+ "',"
									+ flag
									+ ","
									+ bean.getMi20()
									+ ","
									+ bean.getMi40()
									+ ","

									+ "'"
									+ bean.getStack()
									+ "',"
									+ ""
									+ bean.getM20()
									+ ","
									+ bean.getM40()
									+ ","
									+ bean.getM45()
									+ ","
									+ bean.getD20()
									+ ","
									+ bean.getD40()
									+ ","
									+ bean.getD45()
									+ ","
									+ bean.getR20()
									+ ","
									+ bean.getR40()
									+ ","
									+ bean.getOog20()
									+ ","
									+ bean.getOog40()
									+ ","
									+ bean.getRi20()
									+ ","
									+ bean.getRi40()
									+ ","
									+ bean.getFlexi20()
									+ ","
									+ bean.getFlexi40()
									+ ","
									+ bean.getImco5120()
									+ ","
									+ bean.getImco5140()
									+ ",'"
									+ checkNullValue(bean.getSpecial())
									+ "','Y','"
									+ shipper
									+ "','"
									+ fpod
									+ "','"
									+ subslotact
									+ "','"
									+ SHIPMENT
									+ "','"
									+ IMCHARGE
									+ "','"
									+ INVOICE_TO + "','" + WO_NO + "','" + EX_VOYAGE +"',"+bean.getDi45()+""
													+ ","+bean.getOdo20()+","+bean.getOdo40()+","+bean.getOogi20()+","+bean.getOogi40()+",'"+BILLING_TERMS.replace("'", "''")+"',"
											+ (int)bean.getTotalmoves()
											+ ")";

							jdbcTemplate.update("update ft_ctr_dtl set book_dtl_id='"+bookingdtlid+"' where CONTAINER_NO  in ('"+bean.getPortnet_msg_id()+"') and voyage_id='"+bean.getVoyage()+"'");
							jdbcTemplate.update(INSERT_LOADING);
							jdbcTemplate.update(TdrConvertQueryUtil.APPROVEBOOKING, new Object[] { userId, bookingdtlid });

						} else {
							System.out.println("bean.getBookingStack()" + bean.getBookingStack());
							if (bean.getBookingStack().indexOf(",") != -1) {
//								bean.setTeu(bean.getTeu() - checkNulldoubleValue(bean.getSlotLoss()));
								String update = "update  LOADING_SUMMARY set STACK_TYPE=uniq_words_tg( CONCAT(STACK_TYPE,  '," + bean.getStack() + "') ), MH40=MH40+"
										+ bean.getMh40() + ",DH40=DH40+" + bean.getDh40() + ", RH40=RH40+" + bean.getRh40() + ",DI20=DI20+"
										+ bean.getDi20() + ",DI40=DI40+" + bean.getDi40() + ",MI20=MI20+" + bean.getMi20() + ",MI40=MI40+"
										+ bean.getMi40() + "," + "M20=M20+" + bean.getM20() + ",M40=M40+" + bean.getM40() + ",M45=M45+"
										+ bean.getM45() + ",D20=D20+" + bean.getD20() + ",D40=D40+" + bean.getD40() + ",D45=D45+" + bean.getD45()
										+ ",R20=R20+" + bean.getR20() + ",R40=R40+" + bean.getR40() + ",OOG20=OOG20+" + bean.getOog20()
										+ "     ,OOG40=OOG40+" + bean.getOog40() + ",RI20=RI20+" + bean.getRi20() + ",RI40 =RI40+" + bean.getRi40()
										+ ",FLEXI_20 =FLEXI_20+" + bean.getFlexi20() + ",FLEXI_40 =FLEXI_40+" + bean.getFlexi40()
										+ ",IMCO_20 =IMCO_20+" + bean.getImco5120() + ",IMCO_40 =IMCO_40+" + bean.getImco5140()

										+ ",special ='"+checkNullValue(bean.getSpecial())+"',shipment='"+checkNullValue(bean.getShipmentTermDpa()) +"',oog_slot_loss=oog_slot_loss+"+ checkNulldoubleValue(bean.getSlotLoss())  +",NO_OF_TEUS=NO_OF_TEUS+" + bean.getTeu() 
										+ ",TOTAL_WEIGHT=TOTAL_WEIGHT+"	+ checkNulldoubleValue(bean.getWeight()) + ",IS_DPA='Y',total_moves=total_moves+"+bean.getTotalmoves()+" where BOOK_DTL_ID='" + bookingdtlid
//										+ "' and STACK_TYPE not like '" + bean.getStack() + "%' and STACK_TYPE not like '%," + bean.getStack() + "%' and STACK_TYPE not like '%" + bean.getStack() + ",%'  and STACK_TYPE not like '%," + bean.getStack() + ",%'";
										+"' and not('"+stack+"'::text=any(string_to_array( trim(replace(replace(STACK_TYPE, ', ', ','),' ,',',')),',')) ) ";

								System.out.println(update);
								jdbcTemplate.update("update ft_ctr_dtl set book_dtl_id='"+bookingdtlid+"' where CONTAINER_NO  in ('"+bean.getPortnet_msg_id()+"') and voyage_id='"+bean.getVoyage()+"'");
								jdbcTemplate.update(update);
								jdbcTemplate.update(TdrConvertQueryUtil.APPROVEBOOKING, new Object[] { userId, bookingdtlid });

							}

						}

					}

				} else {

					String loadingid = jdbcTemplate.queryForObject(TdrConvertQueryUtil.getAutoGenerateLoadingId, String.class);

					List<Map<String, Object>> servicsrow = jdbcTemplate.queryForList(TdrConvertQueryUtil.GET_SERVICE,
							new Object[] { bean.getVoyage() });
					String sector = "";
					System.out.println(TdrConvertQueryUtil.GET_SERVICE + "" + bean.getVoyage());
					for (Map srow : servicsrow) {
						sector = String.valueOf(srow.get("sector_id"));
					}
					System.out.println(loadingid);

					String bookinghdrId = "";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(TdrConvertQueryUtil.BOOKING_HEADER, new Object[] { bean.getVessel(),
							bean.getVoyage() });

					for (Map row : rows) {
						bookinghdrId = checkNullValue(String.valueOf(row.get("BOOK_REQ_ID")));
					}

					if (bookinghdrId.isEmpty()) {
						bookinghdrId = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_BOOKING_REQUEST_ROWID, String.class);
						jdbcTemplate.update(TdrConvertQueryUtil.INSERT_BOOKING_HEADER,
								new Object[] { bookinghdrId, bean.getVessel(), bean.getVoyage(), sector, userId });

					}
					String bookingDtlId = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_BOOKING_DETAIL_ROWID,new Object[]{pol, pod}, String.class);

					String INSERT_BOOKING_DETAILS = "insert into BOOKING_REQUEST_DETAIL(BOOK_REQ_DT,BOOK_REQ_ID,BOOK_DTL_ID,POL,POD,FPOD,MLO,TOTAL_TUES,WEIGHT,"
							+ "OOG_SLOT_LOSS,"
							+ " MH40,DH40,RH40,DI20,DI40,STATUS,POLSEQ,REMARKS,CREATED_BY,CREATED_DATE,"
							+ " PODSEQ,SLOT,FLAG,MI20,MI40,STACK,M20,M40,M45,"
							+ " D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,FLEXI_20,FLEXI_40,IM51_20,IM51_40,SPECIAL,shipment,IS_DPA,shipper,subslot,WO_NO,di45,odo20,odo40,oogi20,oogi40) "
							+ "values(now(),'"
							+ bookinghdrId
							+ "','"
							+ bookingDtlId
							+ "','"
							+ pol
							+ "','"
							+ pod
							+ "','"
							+ fpod
							+ "','"
							+ mlo
							+ "',"
							+ "'"
							+ (int)bean.getTeu()
							+ "','"
							+ bean.getWeight()
							+ "','"
							+ getDoubleValue(bean.getSlotLoss())
							+ "',"
							+ bean.getMh40()
							+ ","
							+ bean.getDh40()
							+ ","
							+ ""
							+ bean.getRh40()
							+ ","
							+ bean.getDi20()
							+ ","
							+ bean.getDi40()
							+ ",'P',"
							+ bean.getPolseq()
							+ ",'"
							+ bean.getRemarks()
							+ "','"
							+ userId
							+ "',now(),"
							+ ""
							+ bean.getPodseq()
							+ ",'"
							+ slotact
							+ "',0,"
							+ bean.getMi20()
							+ ","
							+ bean.getMi40()
							+ ","
							+ "'"
							+ bean.getStack()
							+ "',"
							+ bean.getM20()
							+ ","
							+ bean.getM40()
							+ ","
							+ bean.getM45()
							+ ","
							+ bean.getD20()
							+ ","
							+ ""
							+ bean.getD40()
							+ ","
							+ bean.getD45()
							+ ","
							+ bean.getR20()
							+ ","
							+ bean.getR40()
							+ ","
							+ bean.getOog20()
							+ ","
							+ ""
							+ bean.getOog40()
							+ ","
							+ bean.getRi20()
							+ ","
							+ bean.getRi40()
							+ ","
							+ bean.getFlexi20()
							+ ","
							+ bean.getFlexi40()
							+ ","
							+ ""
							+ bean.getImco5120()
							+ ","
							+ bean.getImco5140()
							+ ",'"
							+ checkNullValue(bean.getSpecial())
							+ "','"
							+ checkNullValue(bean.getShipmentTermDpa())
							+ "','Y','" + shipper + "','" + subslotact + "',0 ,"+bean.getDi45()+""
													+ ","+bean.getOdo20()+","+bean.getOdo40()+","+bean.getOogi20()+","+bean.getOogi40()+")";

					jdbcTemplate.update(INSERT_BOOKING_DETAILS, new Object[] {});

					System.out.println(bean.getSailedDate());

					String INSERT_LOADING = "insert into LOADING_SUMMARY(LOADING_ID,LOADING_DT,VOYAGE_ID,BOOK_DTL_ID, "
							+ " POL,POD, "
							+ " MLO,"
							+ " NO_OF_TEUS,TOTAL_WEIGHT,"
							+ " OOG_SLOT_LOSS,MH40,DH40,RH40,DI20,DI40,STATUS,PORT_SEQUENCE,REMARKS,"
							+ " CREATED_BY,CREATED_DT,"
							+ " TRANSSHIPMENT_COMPLETION_FLAG,BL_GENERATED,"
							+ " SAILING_DT,POD_SEQ,SLOT_CODE,FLAG,"
							+ " MI20,MI40,STACK_TYPE,M20,"
							+ " M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,SPECIAL,IS_DPA,SHIPPER_ID,FPOD,subslot,WO_NO,di45,odo20,odo40,oogi20,oogi40,total_moves) "
							+ "values ('"
							+ loadingid
							+ "',now(),'"
							+ bean.getVoyage()
							+ "','"
							+ bookingDtlId
							+ "',"
							+ "'"
							+ pol
							+ "','"
							+ pod
							+ "','"
							+ mlo
							+ "',"
							+ (int)bean.getTeu()
							+ ","
							+ bean.getWeight()
							+ ","
							+ getDoubleValue(bean.getSlotLoss())
							+ ","
							+ ""
							+ bean.getMh40()
							+ ","
							+ bean.getDh40()
							+ ","
							+ bean.getRh40()
							+ ","
							+ bean.getDi20()
							+ ","
							+ bean.getDi40()
							+ ",1,"
							+ bean.getPolseq()
							+ ",'"
							+ bean.getRemarks()
							+ "',"
							+ " '"
							+ userId
							+ "',now(),'B','T',to_timestamp('"
							+ bean.getSailedDate()
							+ "','dd-mm-yyyy hh24:mi:ss')::timestamp,"
							+ bean.getPodseq()
							+ ",'"
							+ slotact
							+ "',0,"
							+ bean.getMi20()
							+ ","
							+ bean.getMi40()
							+ ","
							+ "'"
							+ bean.getStack()
							+ "',"
							+ ""
							+ bean.getM20()
							+ ","
							+ bean.getM40()
							+ ","
							+ bean.getM45()
							+ ","
							+ bean.getD20()
							+ ","
							+ bean.getD40()
							+ ","
							+ bean.getD45()
							+ ","
							+ bean.getR20()
							+ ","
							+ bean.getR40()
							+ ","
							+ bean.getOog20()
							+ ","
							+ bean.getOog40()
							+ ","
							+ bean.getRi20()
							+ ","
							+ bean.getRi40()
							+ ","
							+ bean.getFlexi20()
							+ ","
							+ bean.getFlexi40()
							+ ","
							+ bean.getImco5120()
							+ "," + bean.getImco5140() + ",'" + checkNullValue(bean.getSpecial()) + "','Y','" + shipper + "','" + fpod + "','" + subslotact + "',0,"+bean.getDi45()+""
													+ ","+bean.getOdo20()+","+bean.getOdo40()+","+bean.getOogi20()+","+bean.getOogi40()+","
											+ (int)bean.getTotalmoves()
											+ ")";

					System.out.println(INSERT_LOADING);
					jdbcTemplate.update(INSERT_LOADING);
					jdbcTemplate.update(TdrConvertQueryUtil.APPROVEBOOKING, new Object[] { userId, bookingDtlId });
					
					jdbcTemplate.update("update ft_ctr_dtl set book_dtl_id='"+bookingDtlId+"' where CONTAINER_NO  in ('"+bean.getPortnet_msg_id()+"') and voyage_id='"+bean.getVoyage()+"'");
				}

				jdbcTemplate.update(TdrConvertQueryUtil.UPDATE_FT_CTRL_DTL, new Object[] { bean.getVoyage(), bean.getPol(), checkIntegerValue(bean.getPolseq()), pod,
						checkIntegerValue(bean.getPodseq()) });
				
				UserLog userLog = userlogDao.userLogForInsert(bean, bean.getVoyage()+"-"+bean.getPol()+"-"+bean.getPolseq(), userId);
				auditLogDao.auditLogForInsert(bean, userLog, null);

			}

			alert = "Data saved successfully";

		} catch (Exception e) {
			e.printStackTrace();
			alert = "Unable to convert to tdr.";

		}
		System.out.println("alert---" + alert);
		return alert;
	}
}
