package com.feedertech.operations.vesselreport.cargoArrival;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.invoice.InvoiceQueryUtil;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

@Repository
public class CargoArrivalDaoImpl implements CargoArrivalDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CargoArrivalDaoImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public CargoArrivalResultBean getVesselList() {
		CargoArrivalResultBean resultBean = new CargoArrivalResultBean();
		List<SelectivityBean> vesselList = new ArrayList<>();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if(userDetail.getCompanyCode().equalsIgnoreCase("C0001")){
				
				vesselList = jdbcTemplate.query(CargoArrivalQueryUtil.SELECT_ACTIVE_VESSELS,
						new BeanPropertyRowMapper<>(SelectivityBean.class));	
				
			}else if(userDetail.getCompanyCode().equalsIgnoreCase("C0028")){
				if (userDetail.getUserId().equalsIgnoreCase("E685")) {
					vesselList = jdbcTemplate.query(CargoArrivalQueryUtil.SELECT_ACTIVE_VESSELS_SIN_USER_JEASON,
							new BeanPropertyRowMapper<>(SelectivityBean.class));
				} else {
					vesselList = jdbcTemplate.query(CargoArrivalQueryUtil.SELECT_ACTIVE_VESSELS_SIN_USER,
							new BeanPropertyRowMapper<>(SelectivityBean.class));					
				}
			}
              else if(userDetail.getCompanyCode().equalsIgnoreCase("C0029")){
				
				vesselList = jdbcTemplate.query(CargoArrivalQueryUtil.SELECT_ACTIVE_VESSELS_MALAYSIA_USER,
						new BeanPropertyRowMapper<>(SelectivityBean.class));
				
			}
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public CargoArrivalResultBean getVoyageList(String vesselCode) {
		CargoArrivalResultBean resultBean = new CargoArrivalResultBean();
		List<SelectivityBean> voyageList = new ArrayList<>();
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			
			
			if(userDetail.getCompanyCode().equalsIgnoreCase("C0001")){
				
				voyageList = jdbcTemplate.query(CargoArrivalQueryUtil.SELECT_VOYAGE_BY_VESSEL_ID,
						new BeanPropertyRowMapper<>(SelectivityBean.class), vesselCode);
				
			}else if(userDetail.getCompanyCode().equalsIgnoreCase("C0028")){
				voyageList = jdbcTemplate.query(CargoArrivalQueryUtil.SELECT_VOYAGE_BY_VESSEL_ID_SIN,
						new BeanPropertyRowMapper<>(SelectivityBean.class), vesselCode);
				
			}
              else if(userDetail.getCompanyCode().equalsIgnoreCase("C0029")){
				
      			voyageList = jdbcTemplate.query(CargoArrivalQueryUtil.SELECT_VOYAGE_BY_VESSEL_ID_MY,
    					new BeanPropertyRowMapper<>(SelectivityBean.class), vesselCode);
				
			}
			
			

			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public CargoArrivalResultBean getPortList(String voyageId) {
		CargoArrivalResultBean resultBean = new CargoArrivalResultBean();
		List<SelectivityBean> portList = new ArrayList<>();
		List<SelectivityBean> portISOList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			if(userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().trim().isEmpty() && !userDetails.getUserPortStr().equals("''")){

				portList = jdbcTemplate.query(CargoArrivalQueryUtil.SELECT_USER_PORT_BY_VOYAGE_ID +" and ( d.pol in ("+userDetails.getUserPortStr()+") or d.pod in ("+userDetails.getUserPortStr()+") ) ORDER BY vp.port_sequence asc",
						new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
				resultBean.setPortList(portList);
				
				portISOList = jdbcTemplate.query(CargoArrivalQueryUtil.USER_PORTISOCODE_BY_VOYAGE_ID +"and (d.pol in ("+userDetails.getUserPortStr()+") or d.pod in ("+userDetails.getUserPortStr()+") ) ) t GROUP BY t.port_iso_code ORDER BY port_iso_code",
						new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
				
			}else{
				
				portList = jdbcTemplate.query(CargoArrivalQueryUtil.SELECT_PORT_BY_VOYAGE_ID,
						new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
				resultBean.setPortList(portList);
				
				portISOList = jdbcTemplate.query(CargoArrivalQueryUtil.PORTISOCODE_BY_VOYAGE_ID,
						new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);

			}
			

			
			resultBean.setPortISOList(portISOList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);

		}
		return resultBean;
	}

 
	
	@Override
	public CargoArrivalResultBean viewArrivalNotice(CargoArrivalReportBean cargoArrivalReportBean) {
		CargoArrivalResultBean resultBean = new CargoArrivalResultBean();
		String portSeq ="";
		String port ="";
		String portIsoCode="";
		
		
		if(!"".equalsIgnoreCase(checkNullString(cargoArrivalReportBean.getPort()))){
		String[] tempport = cargoArrivalReportBean.getPort().split("-");
		  portSeq = tempport[0].trim();
		  port = tempport[1].trim();
		}else{
			String[] tempport = cargoArrivalReportBean.getPortIsoCode().split(",");
			port ="";
			portSeq="";
			portIsoCode= tempport[0].trim().replaceAll ("'([^']*)'", "$1");
		}

		try {
			 
			if(!"".equalsIgnoreCase(checkNullString(port))){
				List<Map<String, Object>> rows  = jdbcTemplate.queryForList(CargoArrivalQueryUtil.GET_ETA_ROTATION_NO,new Object[] { cargoArrivalReportBean.getVoyage(), port, portSeq });
			 
			for (Map<String, Object> values : rows) {
				cargoArrivalReportBean.setEta(String.valueOf(values.get("ETA")));
				cargoArrivalReportBean.setRotationNo(String.valueOf(values.get("rotationNo")));
			}
			}else{
				String portiso= (cargoArrivalReportBean.getPortIsoCode().substring(0,cargoArrivalReportBean.getPortIsoCode().length() - 1)).replaceFirst("'", "");
				List<Map<String, Object>>  rows4 = jdbcTemplate.queryForList(CargoArrivalQueryUtil.GET_ETA_ROTATION_NO_PORT_ISO_CODE,new Object[] { cargoArrivalReportBean.getVoyage(), portiso});	
			
				for (Map<String, Object> values : rows4) {
					cargoArrivalReportBean.setEta(String.valueOf(values.get("ETA")));
					cargoArrivalReportBean.setRotationNo(String.valueOf(values.get("rotationNo")));
				}
				
			}

			if(!"".equalsIgnoreCase(checkNullString(port))){
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(CargoArrivalQueryUtil.GET_VOYAGE_WITHDIR,new Object[] { cargoArrivalReportBean.getVoyage(), port });
			for (Map<String, Object> values : rows1) {
				cargoArrivalReportBean.setVoyageWithDir(String.valueOf(values.get("VOYAGE")));
			}

			cargoArrivalReportBean.setVoyage(cargoArrivalReportBean.getVoyage());
			}else{
				cargoArrivalReportBean.setVoyageWithDir(cargoArrivalReportBean.getVoyage());
				cargoArrivalReportBean.setVoyage(cargoArrivalReportBean.getVoyage());
			}

			String vesselCode = jdbcTemplate.queryForObject(CargoArrivalQueryUtil.vesselName, new Object[] { cargoArrivalReportBean.getVessel() },
					String.class);

			cargoArrivalReportBean.setVesselCode(vesselCode);

			if(!"".equalsIgnoreCase(checkNullString(port))){
			String portCode = jdbcTemplate.queryForObject(CargoArrivalQueryUtil.portName, new Object[] { port }, String.class);
			cargoArrivalReportBean.setPort(portCode);
			cargoArrivalReportBean.setPortSeq(Integer.parseInt(portSeq));
			}else{
				String portCode = jdbcTemplate.queryForObject(CargoArrivalQueryUtil.portName, new Object[] { portIsoCode }, String.class);
				cargoArrivalReportBean.setPort(portCode);
			}
			
			String sectorCompanyCode = jdbcTemplate.queryForObject(CargoArrivalQueryUtil.seccompanycode,
					new Object[] { cargoArrivalReportBean.getVoyage() }, String.class);

			cargoArrivalReportBean.setSectorCompanyCode(sectorCompanyCode);

			resultBean.setCargoArrivalReportBean(cargoArrivalReportBean);
			resultBean.setSuccess(true);

		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in viewArrivalNotice ", e);
		}

		return resultBean;
	}

	@Override
	public List<CargoAriivalReportBeanDtl> getviewcargoArrival(CargoArrivalReportBean cargoArrivalReportBean) {
		CargoArrivalResultBean resultBean = new CargoArrivalResultBean();

		List<CargoAriivalReportBeanDtl> lCargoArrival = new ArrayList<>();
		String pol ="" , whereCond = "",getReportData="",whereCond1="", whereCond2="", whereCond3=""; 
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			
			if (!CommonExcelUtils.checkEmptyString(cargoArrivalReportBean.getPol()).equalsIgnoreCase("")) {
				String[] pollist = cargoArrivalReportBean.getPol().split(",");
				pol="";
				for (int i = 0; i < pollist.length; i++) {
					pol += "'" + pollist[i] + "',";
				}
				StringBuilder str = new StringBuilder(pol);
				pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();	
			}
			
			
			if (!("").equals(pol)) {
				whereCond += " and  d.polseq  ||'-'||d.pol IN (" + pol + ")";
			}
			
			
			if(!"".equalsIgnoreCase(checkNullString(cargoArrivalReportBean.getPortIsoCode()))){
				whereCond1 +=" D.POD in ("+cargoArrivalReportBean.getPortIsoCode()+")";
				
			}else{
				whereCond1 +=" D.POD ='"+cargoArrivalReportBean.getPort()+"' and d.podseq='"+cargoArrivalReportBean.getPortSeq()+"'";
				
			}
	  
			
			if(userDetail.getCompanyCode().equalsIgnoreCase("C0028")){
				 
				whereCond2 +=" AND (L.pol in ('PSA') or L.pod in ('PSA') ) ";	
				
			} else if(userDetail.getCompanyCode().equalsIgnoreCase("C0029")){

				whereCond2 +=" AND (L.pol in ('MYPKL','MYPKG') or L.pod in ('MYPKL','MYPKG') ) ";	
				
			}
			
			if(userDetail.getUserPortStr() != null && !userDetail.getUserPortStr().trim().isEmpty() && !userDetail.getUserPortStr().equals("''")){
				
				whereCond3 += " AND (L.pol in ("+userDetail.getUserPortStr()+") or L.pod in ("+userDetail.getUserPortStr()+") or L.fpod in ("+userDetail.getUserPortStr()+")) ";	
			}
			
		   
			    getReportData = " SELECT true as original,D.BOOK_DTL_ID as book_dtl_id,mlo_name as mlo ,mlo_short_name mloShortName,to_char(h.CREATED_DATE,'dd/mm/yyyy') book_req_dt,D.POL as pol,L.FPOD as fpod,l.remarks as remarks, "
					+ " D.M20 as M20,D.D20 as D20,D.OOG20 as OOG20,D.R20 AS R20,D.RI20 AS RI20,D.M40 AS M40,D.D40 AS D40,D.OOG40 AS OOG40,D.R40 AS R40,D.RI40 AS RI40,"
					+ " D.M45 AS M45,D.D45 AS D45,D.im51_20 as imco20,D.im51_40 as imco40,D.flexi_20 as flexi20,D.flexi_40 as flexi40,D.oog_slot_loss as slotloss,sum(D.M20+D.D20+D.R20+D.OOG20+D.RI20+D.flexi_20 ) AS SUM20 ,SUM(D.M40+D.D40+D.R40+D.OOG40+D.RI40+D.M45+D.D45+D.flexi_40) AS SUM40,"
					+ " SUM(D.M45+D.D45) AS SUM45 ,sum(D.M20+D.D20+D.R20+D.OOG20+D.RI20+D.flexi_20 )+SUM(D.M40+D.D40+D.R40+D.OOG40+D.RI40+D.M45+D.D45+D.flexi_40)*2 as teus,MLO_BOOKING_EMAIL as mloemail,get_company(l.SLOT_CODE) slot,get_company(l.SUBSLOT) subSlot"
					+ " ,d.stack as stack,d.special as special FROM BOOKING_REQUEST_Header H , BOOKING_REQUEST_DeTaiL D,LOADING_summary L,mlo_master WHERE H.BOOK_REQ_ID=D.BOOK_REQ_ID and D.SLOT='BA1000'"
					+ " AND L.BOOK_DTL_ID=D.BOOK_DTL_ID and D.mlo=mlo_code AND H.VOYAGE_NO= '"+cargoArrivalReportBean.getVoyage()+"' AND "
					 + whereCond1 + whereCond + whereCond2+ whereCond3+ " group by "
					+ " D.BOOK_DTL_ID,mlo_name,D.POL,L.FPOD ,l.remarks,D.M20,D.D20,D.OOG20,D.R20,D.RI20,D.M40,D.D40,D.OOG40,D.R40,D.RI40,D.M45,D.D45,MLO_BOOKING_EMAIL,l.SLOT_CODE,l.SUBSLOT ,h.CREATED_DATE,mlo_short_name,d.stack  ,d.special order by CASE L.FPOD WHEN 'AEJE1' THEN 1 when 'AEJE1' THEN 2 when 'AEJE3' THEN 3 else 4 END ASC, L.FPOD DESC,D.POL";

			   System.out.println("countloading :" + getReportData);
			   lCargoArrival = jdbcTemplate.query(getReportData ,new BeanPropertyRowMapper<>(CargoAriivalReportBeanDtl.class));
			   
				 

		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in getviewcargoArrival", e);
		}

		return lCargoArrival;
	}
	
	
	
	@Override
	public List<CargoAriivalReportBeanDtl> getviewcargoArrivalDetLoading(CargoArrivalReportBean cargoArrivalReportBean) {
		CargoArrivalResultBean resultBean = new CargoArrivalResultBean();

		List<CargoAriivalReportBeanDtl> lCargoArrival = new ArrayList<>();
		String pol ="" , whereCond = "",getReportData="",whereCond1="",whereCond2="",whereCond3=""; 
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			
			if (!CommonExcelUtils.checkEmptyString(cargoArrivalReportBean.getPol()).equalsIgnoreCase("")) {
				String[] pollist = cargoArrivalReportBean.getPol().split(",");
				pol="";
				for (int i = 0; i < pollist.length; i++) {
					pol += "'" + pollist[i] + "',";
				}
				StringBuilder str = new StringBuilder(pol);
				pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();	
			}
			
			
			if (!("").equals(pol)) {
				whereCond += " and  l.port_sequence  ||'-'||l.pol IN (" + pol + ")";
			}
			
			
			if(!"".equalsIgnoreCase(checkNullString(cargoArrivalReportBean.getPortIsoCode()))){
				whereCond1 +=" l.POD in ("+cargoArrivalReportBean.getPortIsoCode()+")";
				
			}else{
				whereCond1 +=" l.POD ='"+cargoArrivalReportBean.getPort()+"' and l.pod_seq::text='"+cargoArrivalReportBean.getPortSeq()+"'";
				
			}
			
			
			if(userDetail.getCompanyCode().equalsIgnoreCase("C0028")){
				 
				whereCond2 +=" AND (l.pol in ('PSA') or l.pod in ('PSA') ) ";	
				
			} else if(userDetail.getCompanyCode().equalsIgnoreCase("C0029")){

				whereCond2 += " AND (l.pol in ('MYPKL','MYPKG') or l.pod in ('MYPKL','MYPKG') ) ";	
				
			}
			
			
			if(userDetail.getUserPortStr() != null && !userDetail.getUserPortStr().trim().isEmpty() && !userDetail.getUserPortStr().equals("''")){
				
				whereCond3 += " AND (l.pol in ("+userDetail.getUserPortStr()+") or l.pod in ("+userDetail.getUserPortStr()+") or l.fpod in ("+userDetail.getUserPortStr()+")) ";	
			}
	  
		   
			    getReportData = " SELECT true as original,L.BOOK_DTL_ID as book_dtl_id,mlo_name as mlo ,mlo_short_name mloShortName,to_char(h.CREATED_DATE,'dd/mm/yyyy') book_req_dt,L.POL as pol,L.FPOD as fpod,l.remarks as remarks,  "+
			    		" L.M20 as M20,L.D20 as D20,L.OOG20 as OOG20,L.R20 AS R20,L.RI20 AS RI20,L.M40 AS M40,L.D40 AS D40,L.OOG40 AS OOG40,L.R40 AS R40,L.RI40 AS RI40,  "+
			    		" L.M45 AS M45,L.D45 AS D45, L.imco_20 as imco20,L.imco_40 as imco40,L.flexi_20 as flexi20,L.flexi_40 as flexi40,L.oog_slot_loss as slotloss,sum(L.M20+L.D20+L.R20+l.OOG20+L.RI20+L.imco_20 +L.flexi_20) AS SUM20 ,SUM(L.M40+L.D40+L.R40+L.OOG40+L.RI40+L.M45+L.D45+L.imco_40+L.flexi_40) AS SUM40,  "+
			    		" SUM(L.M45+L.D45) AS SUM45 ,sum(L.M20+L.D20+L.R20+L.OOG20+L.RI20+L.imco_20+L.flexi_20 )+SUM(L.M40+L.D40+L.R40+L.OOG40+L.RI40+L.M45+L.D45+L.imco_40+L.flexi_40)*2 as teus,MLO_BOOKING_EMAIL as mloemail,get_company(l.SLOT_CODE) slot,get_company(l.SUBSLOT) subSlot "+ 
			    		" ,l.stack_type as stack,l.special as special FROM BOOKING_REQUEST_Header H , BOOKING_REQUEST_DeTaiL D,LOADING_summary L,mlo_master WHERE H.BOOK_REQ_ID=D.BOOK_REQ_ID and L.SLOT_code='BA1000'  "+
			    		" AND L.BOOK_DTL_ID=D.BOOK_DTL_ID and D.mlo=mlo_code AND L.VOYAGE_ID= '"+cargoArrivalReportBean.getVoyage()+"' AND "
					 + whereCond1 + whereCond + whereCond2 + whereCond3 +" group by "
					+ " L.BOOK_DTL_ID,mlo_name,L.POL,L.FPOD ,l.remarks,L.M20,L.D20,L.OOG20,L.R20,L.RI20,L.M40,L.D40,L.OOG40,L.R40,L.RI40,L.M45,L.D45, L.imco_20,L.imco_40,MLO_BOOKING_EMAIL,l.SLOT_CODE,l.SUBSLOT ,h.CREATED_DATE,mlo_short_name,l.stack_type ,l.special,L.flexi_20,L.flexi_40,L.oog_slot_loss order by CASE L.FPOD WHEN 'AEJE1' THEN 1 when 'AEJE1' THEN 2 when 'AEJE3' THEN 3 else 4 END ASC, L.FPOD DESC,L.POL";

			   System.out.println("countloading1 :" + getReportData);
			   lCargoArrival = jdbcTemplate.query(getReportData ,new BeanPropertyRowMapper<>(CargoAriivalReportBeanDtl.class));
			   
				 

		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in getviewcargoArrival", e);
		}

		return lCargoArrival;
	}

 

	public String checkNullString(String value) {
		try {
			value = value  == null || value.equalsIgnoreCase("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	@Override
	public CargoAriivalReportBeanDtl getmloviewHeadings(String book_dtl_id, String voyage, String vessel, String port, String locationid) {
		CargoAriivalReportBeanDtl lCargoArrival = new CargoAriivalReportBeanDtl();

		String mloid = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CargoArrivalQueryUtil.mloloadingdate, new Object[] { book_dtl_id, voyage });

			for (Map row : rows) {
				lCargoArrival.setBook_dtl_id((String) row.get("book_dtl_id"));
				lCargoArrival.setBook_req_dt((String) row.get("book_req_dt"));
				lCargoArrival.setVoyage((String) row.get("voyage"));
				lCargoArrival.setMlo((String) row.get("mlo"));
				mloid = (String) row.get("mlo");
				lCargoArrival.setPol((String) row.get("pol"));
				lCargoArrival.setPod((String) row.get("pod"));
				lCargoArrival.setFpod((String) row.get("fpod"));
				lCargoArrival.setRemarks((String) row.get("remarks"));
			}

			getmloaddress(lCargoArrival, mloid, locationid);

			/*List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(CargoArrivalQueryUtil.getReportDataxl, new Object[] { book_dtl_id });
			for (Map row : rows1) {
				lCargoArrival.setM20(Integer.parseInt(row.get("M20").toString()));
				lCargoArrival.setD20(Integer.parseInt(row.get("D20").toString()));
				lCargoArrival.setOOG20(Integer.parseInt(row.get("OOG20").toString()));
				lCargoArrival.setR20(Integer.parseInt(row.get("R20").toString()));
				lCargoArrival.setRI20(Integer.parseInt(row.get("RI20").toString()));
				lCargoArrival.setM40(Integer.parseInt(row.get("M40").toString()));
				lCargoArrival.setD40(Integer.parseInt(row.get("D40").toString()));
				lCargoArrival.setOOG40(Integer.parseInt(row.get("OOG40").toString()));
				lCargoArrival.setR40(Integer.parseInt(row.get("R40").toString()));
				lCargoArrival.setRI40(Integer.parseInt(row.get("RI40").toString()));
				lCargoArrival.setM45(Integer.parseInt(row.get("M45").toString()));
				lCargoArrival.setD45(Integer.parseInt(row.get("D45").toString()));
				lCargoArrival.setSUM20(Integer.parseInt(row.get("SUM20").toString()));
				lCargoArrival.setSUM40(Integer.parseInt(row.get("SUM40").toString()));
				lCargoArrival.setTeus(Integer.parseInt(row.get("teus").toString()));
				lCargoArrival.setSlot(row.get("slot").toString());
				lCargoArrival.setSubSlot(row.get("subSlot").toString());
			}*/

		} catch (Exception e) {
			e.printStackTrace();
		}

		return lCargoArrival;
	}

	private void getmloaddress(CargoAriivalReportBeanDtl lCargoArrival, String mloid, String locationid) {
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CargoArrivalQueryUtil.mloaddress, new Object[] { mloid });
			for (Map row : rows) {
				lCargoArrival.setMloFullName((String) row.get("mlo_name"));
				lCargoArrival.setAddress((String) row.get("mlo_address"));
				lCargoArrival.setAddress1((String) row.get("mlo_address1"));
				lCargoArrival.setMloName((String) row.get("mlo_short_name"));

				 if (locationid.equals("C0003")) {

					String email = getemailBank(mloid, lCargoArrival.getPol(), lCargoArrival.getPod());
					lCargoArrival.setEmail(email.trim());
				} else {
					lCargoArrival.setEmail((String) row.get("MLO_BOOKING_EMAIL"));

				} 
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String getemailBank(String mloid, String pol, String pod) {

		String email = "";
		try {
			email = jdbcTemplate.queryForObject(CargoArrivalQueryUtil.getemailBank, new Object[] { mloid, pod }, String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return email;
	}

	@Override
	public List<SlotMessageDtlBean> getslotmsghdr(String voyage, String mloName, CargoAriivalReportBeanDtl userArrivalNotice) {
		List<SlotMessageDtlBean> lSlotMessageDtlBean = new ArrayList<>();
		List<SlotMessageDtlBean> objSlotdtllist = new ArrayList<>();
		try {
			String blNo = "", cust = "", pol = "", pod = "",stack="";
			String query =" select book_dtl_id,loading_id,bl_no,'" + voyage + "'  as voyage_id, "
					+ " a.pol pol,a.pod pod,a.fpod fpod,a.mlo mlo,slot,a.subslot subslot,nullif(stack,'') stack,trim(loading_summary.port_sequence)  port_sequence "
					+ " from booking_request_detail a left join loading_summary using (book_dtl_id) "
					+ "	left join bill_of_lading_hdr on loading_id=loading_no where book_dtl_id='"+userArrivalNotice.getBook_dtl_id()+"'  ";
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query );
			for (Map row : rows) {
				
				 
					blNo = checkNullString((String) row.get("bl_no"));
					stack = checkNullString((String) row.get("stack") );
					String slotmsgquery = InvoiceQueryUtil.slotmessage_hdr_Cargo + " inv.voyage_no='" + voyage + "' and inv.pol='"
					        + checkNullString((String) row.get("pol")) + "' and inv.mlo_code='"
					        + checkNullString((String) row.get("mlo")) + "'";

					if(!"".equalsIgnoreCase(blNo)){
					objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and inv.BILL_NO = '" + blNo + "'", new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
					}
				
				if (objSlotdtllist.size() == 0) {

					if (!checkNullString((String) row.get("fpod") ).equals("-")) {
						slotmsgquery = slotmsgquery + " and inv.POD = '" + checkNullString((String) (row.get("fpod") )) + "'";
					} else {
						slotmsgquery = slotmsgquery + " and inv.POD = '" + checkNullString((String) row.get("pod") ) + "'";
					}

						slotmsgquery = slotmsgquery + " and inv.PORT_SEQUENCE  = '" + checkNullString((String)row.get("port_sequence") ) + "'";

					if (!checkNullString((String) (row.get("slot")) ).equals("-")) {
						slotmsgquery = slotmsgquery + " and inv.SLOT = '" + checkNullString((String) row.get("slot") ) + "'";
					}
					
					if (!checkNullString((String) row.get("subslot") ).equals("-")) {
						slotmsgquery = slotmsgquery + " and (inv.SUBSLOT = '" +checkNullString((String) row.get("subslot") ) + "' or inv.SUBSLOT is null or inv.SUBSLOT = '')";
					}
					
					if (!stack.equals("")) {
						if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
							stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");
						}

						slotmsgquery = slotmsgquery + " and (inv.STACK_TYPE in ('" + stack + "') or inv.STACK_TYPE is null) ";
					}

					slotmsgquery = slotmsgquery + " and inv.BILL_NO is null ";

					objSlotdtllist = jdbcTemplate.query(slotmsgquery, new BeanPropertyRowMapper<>(SlotMessageDtlBean.class));
				}
				
				lSlotMessageDtlBean.addAll(objSlotdtllist);
			}
			 

		} catch (Exception e) {
			e.printStackTrace();
		}
		return lSlotMessageDtlBean;
	}

	@Override
	public int getCount(CargoArrivalReportBean cargoArrivalReportBean) {
		String pol ="" , whereCond = "",whereCond1=""; 
	int count =0;
		
	UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	
	try {
			
			if (!CommonExcelUtils.checkEmptyString(cargoArrivalReportBean.getPol()).equalsIgnoreCase("")) {
				String[] pollist = cargoArrivalReportBean.getPol().split(",");
				pol="";
				for (int i = 0; i < pollist.length; i++) {
					pol += "'" + pollist[i] + "',";
				}
				StringBuilder str = new StringBuilder(pol);
				pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();	
			}
			
			
			if (!("").equals(pol)) {
				whereCond += " and  l.port_sequence  ||'-'||l.pol IN (" + pol + ")";
			}
			
			
			if(!"".equalsIgnoreCase(checkNullString(cargoArrivalReportBean.getPortIsoCode()))){
				whereCond1 +=" l.POD in ("+cargoArrivalReportBean.getPortIsoCode()+")";
				
			}else{
				whereCond1 +=" l.POD ='"+cargoArrivalReportBean.getPort()+"' and l.pod_seq='"+cargoArrivalReportBean.getPortSeq()+"'";
				
			}
	  
			String query =" select count(*) from loading_summary l where voyage_id='"+cargoArrivalReportBean.getVoyage()+"' AND " + whereCond1 + whereCond+" and approved_by is not null ";
			
			if(userDetail.getCompanyCode().equalsIgnoreCase("C0028")){
 
				query = query + " AND (l.pol in ('PSA') or l.pod in ('PSA') ) ";	
				
			} else if(userDetail.getCompanyCode().equalsIgnoreCase("C0029")){

				query = query + " AND (l.pol in ('MYPKL','MYPKG') or l.pod in ('MYPKL','MYPKG') ) ";	
				
			}
			
			if(userDetail.getUserPortStr() != null && !userDetail.getUserPortStr().trim().isEmpty() && !userDetail.getUserPortStr().equals("''")){
				
				query = query + " AND (l.pol in ("+userDetail.getUserPortStr()+") or l.pod in ("+userDetail.getUserPortStr()+") or l.fpod in ("+userDetail.getUserPortStr()+")) ";	
			}
			
			
			count = jdbcTemplate.queryForObject(query, Integer.class); 
			System.out.println(" count Query = "+ query);
			 
		}catch (Exception e) {
				e.printStackTrace();
			}

		return count;
	}
	
	public static <T> String buildCommaSingleQuoteSeparatedString(Collection<T> values) {
		String[] str = values.toArray(new String[values.size()]);
		ArrayList<String> strList = new ArrayList<>();
		for (String k : str)
			strList.add("'" + k + "'");
		StringBuilder result = new StringBuilder();
		for (String val : strList) {
			result.append(val);
			result.append(",");
		}
		return result.substring(0, result.length() - 1);
	}
	
	@Override
	public List<LoadingSummaryContainerBean> getViewLoadingSummaryDetails(  String voyage,String subSlot ) {
		List<LoadingSummaryContainerBean> alResultLoadingSummary = new ArrayList<>();
		List subSlotList = new ArrayList();
		String subSlotS="";
		String finalQuery = "";
		String whereCondition="";
		try {
			
			if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(subSlot)) 
					|| CommonExcelUtils.checkEmptyString(subSlot).isEmpty()) {
				whereCondition = whereCondition+ "subslot like '%' ";
				 
			} else {

				if (subSlot.contains(",")) {

					for (String stempPod : subSlot.split(",")) {
						subSlotList.add(stempPod);
					}

					subSlotS = buildCommaSingleQuoteSeparatedString(subSlotList);
					
					whereCondition = whereCondition+ " get_company(subslot) in ("+subSlotS+") ";
  
				} else {
					whereCondition = whereCondition+ " get_company(subslot) in ('"+subSlot+"') ";
				}

			}
			
			
		/*	finalQuery = "select  lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40	,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20,lo.IMCO_40	,lo.STACK_type	,lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER_id	,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name ,lo.LOADING_DT,lo.flag,(coalesce(lo.M20, 0) + coalesce(lo.D20, 0) + coalesce(lo.R20,0) + coalesce(lo.OOG20,0) + coalesce(lo.RI20,0) + coalesce(FLEXI_20,0) + coalesce(IMCO_20,0)) as total20 , (coalesce(lo.M40, 0) +  coalesce(lo.M45, 0) + coalesce(lo.D40, 0) + coalesce(lo.D45, 0) + coalesce(lo.R40,0) + coalesce(lo.OOG40,0) + coalesce(lo.RI40,0) + coalesce(FLEXI_40,0) + coalesce(IMCO_40,0))  AS TOTAL40,to_char(lo.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.special,lo.EXVOYAGE,lo.BILLING_TERMS from loading_summary lo  where "+
					" lo.voyage_id = '"+voyage+"' and  pod in ('AEJE1','AEJE2','AEJE3')  and fpod not in ('AEJE1','AEJE2','AEJE3') and "+whereCondition+" AND lo.approved_by is not null AND lo.approved_dt is not null  order by lo.PORT_SEQUENCE,lo.pol,lo.pod,lo.mlo";
*/
			
			finalQuery = " select * from ( "+
" select  lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,"+
" trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40"+
" ,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40"+
" ,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20,lo.IMCO_40	,lo.STACK_type	,"+
" lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER_id	,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name ,"+
" lo.LOADING_DT,lo.flag,(coalesce(lo.M20, 0) + coalesce(lo.D20, 0) + coalesce(lo.R20,0) + coalesce(lo.OOG20,0) + coalesce(lo.RI20,0) + "+
" coalesce(FLEXI_20,0) + coalesce(IMCO_20,0)) as total20 , (coalesce(lo.M40, 0) +  coalesce(lo.M45, 0) + coalesce(lo.D40, 0) + coalesce(lo.D45, 0)"+
"  + coalesce(lo.R40,0) + coalesce(lo.OOG40,0) + coalesce(lo.RI40,0) + coalesce(FLEXI_40,0) + coalesce(IMCO_40,0))  AS TOTAL40,"+
"  to_char(lo.approved_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,"+
"  lo.special,lo.EXVOYAGE,lo.BILLING_TERMS from loading_summary lo  where voyage_id='"+voyage+"' "+
"    and pod in ('AEJE1','AEJE2','AEJE3','AEJE4')  and fpod not in ('AEJE1','AEJE2','AEJE3','AEJE4')   and "+whereCondition+"  AND lo.approved_by is not null AND lo.approved_dt is not null  "+
"    union"+
" select  b.voyage_no,'' as  LOADING_ID,lo.BOOK_DTL_ID,to_Char(lo.created_date,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,"+
" lo.POlSEQ::text as PORT_SEQUENCE,lo.POD,lo.PODSEQ::text PODSEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40"+
" ,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40"+
" ,lo.total_tues	NO_OF_TEUS,lo.WEIGHT TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IM51_20 imco_20,lo.IM51_40 IMCO_40	,lo.stack STACK_type	,"+
" lo.imcharge INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER SHIPPER_id	,'' as BL_GENERATED	,lo.EX_VOYAGE EXVOYAGE	,lo.SLOT SLOT_CODE,get_company(lo.SLOT) as slot_name ,"+
" lo.book_req_dt LOADING_DT,lo.flag,(coalesce(lo.M20, 0) + coalesce(lo.D20, 0) + coalesce(lo.R20,0) + coalesce(lo.OOG20,0) + coalesce(lo.RI20,0) + "+
" coalesce(FLEXI_20,0) + coalesce(IM51_20,0)) as total20 , (coalesce(lo.M40, 0) +  coalesce(lo.M45, 0) + coalesce(lo.D40, 0) + coalesce(lo.D45, 0)"+
"  + coalesce(lo.R40,0) + coalesce(lo.OOG40,0) + coalesce(lo.RI40,0) + coalesce(FLEXI_40,0) + coalesce(IM51_40,0))  AS TOTAL40,"+
"  to_char(lo.book_req_dt,'dd/MM/yyyy hh24:mi') as apprvdDate,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,"+
" (coalesce(lo.M20, 0) + coalesce(lo.D20, 0) + coalesce(lo.R20,0) + coalesce(lo.OOG20,0) + coalesce(lo.RI20,0) + "+
" coalesce(FLEXI_20,0) + coalesce(IM51_20,0))+(coalesce(lo.M40, 0) +  coalesce(lo.M45, 0) + coalesce(lo.D40, 0) + coalesce(lo.D45, 0)"+
"  + coalesce(lo.R40,0) + coalesce(lo.OOG40,0) + coalesce(lo.RI40,0) + coalesce(FLEXI_40,0) + coalesce(IM51_40,0)) Total_Moves,"+
"  lo.special,lo.EX_VOYAGE EXVOYAGE,lo.BILLING_TERMS from booking_request_detail lo,booking_request_header b    where lo.book_req_id=b.book_req_id   "+
" and b.voyage_no='"+voyage+"' and  pod in ('AEJE1','AEJE2','AEJE3','AEJE4')  and fpod not in ('AEJE1','AEJE2','AEJE3','AEJE4')  and "+whereCondition+"  "+
" and    book_dtl_id not in (select book_dtl_id from loading_summary where voyage_id='"+voyage+"' and approved_by is not null ) )t "+
" order by  PORT_SEQUENCE, pol, pod, mlo ";
	System.out.println("finalQuery : "+finalQuery);		
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(finalQuery);
			alResultLoadingSummary = valuesToLoad(rows);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return alResultLoadingSummary;
	}
	
	
	private List<LoadingSummaryContainerBean> valuesToLoad(List<Map<String, Object>> rows ) {
		List<LoadingSummaryContainerBean> alResultLoadingSummary = new ArrayList<>();
		LoadingSummaryContainerBean objLoadingSummaryBean = null;
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);
				 
				objLoadingSummaryBean.setVoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("voyage_id"))));
				objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));
				objLoadingSummaryBean.setLoadingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("LOADING_DT")));
				objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BOOK_DTL_ID"))));
				objLoadingSummaryBean.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SAILING_DT"))));
				objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
				objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO_SHORT_NAME"))));
				objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean.setSlotName(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_NAME"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));
				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));
				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);
				objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));
				objLoadingSummaryBean.setM20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M20")))));
				objLoadingSummaryBean.setM40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M40")))));
				objLoadingSummaryBean.setM45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("M45")))));
				objLoadingSummaryBean.setD20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D20")))));
				objLoadingSummaryBean.setD40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D40")))));
				objLoadingSummaryBean.setD45(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("D45")))));
				objLoadingSummaryBean.setR20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R20")))));
				objLoadingSummaryBean.setR40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("R40")))));
				objLoadingSummaryBean.setOOG20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG20")))));
				objLoadingSummaryBean.setOOG40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("OOG40")))));
				objLoadingSummaryBean.setrI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI20")))));
				objLoadingSummaryBean.setrI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RI40")))));
				objLoadingSummaryBean.setmH40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MH40")))));
				objLoadingSummaryBean.setDH40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("DH40")))));
				objLoadingSummaryBean.setrH40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("RH40")))));
				objLoadingSummaryBean.setdI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("DI20")))));
				objLoadingSummaryBean.setdI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("DI40")))));
				objLoadingSummaryBean.setmI20(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MI20")))));
				objLoadingSummaryBean.setmI40(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MI40")))));
				objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
				objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
				objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
				objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));

				objLoadingSummaryBean.setTotalTues(Integer.parseInt(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("NO_OF_TEUS")))));
				objLoadingSummaryBean.setWeight(CommonExcelUtils.convertStringToDouble((String.valueOf(row.get("TOTAL_WEIGHT")))));
				objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
				objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("REMARKS"))));
				objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("WO_NO"))));

				objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));
				objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("INCHARGE"))));
				objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("INVOICE_TO"))));
				objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SHIPMENT"))));
				objLoadingSummaryBean.setApprvdBy(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("APPROVED_BY"))));
				objLoadingSummaryBean.setApprovedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("apprvdDate"))));
				objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SHIPPER_ID"))));
				objLoadingSummaryBean.setTotal20(Integer.parseInt(String.valueOf(row.get("TOTAL20"))));
				objLoadingSummaryBean.setTotal40(Integer.parseInt(String.valueOf(row.get("TOTAL40"))));
				objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
				objLoadingSummaryBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
				objLoadingSummaryBean.setTotalMoves(calculateTotalValues("Total Moves", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalEmpty(calculateTotalValues("Total Empty", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalRefer(calculateTotalValues("Total Refer", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotaloogSlot(calculateTotalValues("Total OogSlot", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalEmptyMoves(calculateTotalValues("Total Empty Moves", objLoadingSummaryBean));
				objLoadingSummaryBean.setTotalLadenMoves(calculateTotalValues("Total Latent Moves", objLoadingSummaryBean));
				objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("special"))));
				objLoadingSummaryBean.setExvoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("EXVOYAGE"))));
				objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BILLING_TERMS"))));

				alResultLoadingSummary.add(objLoadingSummaryBean);
			}
			System.out.println("Success");
		}

		return alResultLoadingSummary;

	}
	
	
	
	public double calculateTotalValues(String methdName, LoadingSummaryContainerBean objLoadingSummaryBean) {

		double value = 0;
		try {
			switch (methdName) {
			case "Total Empty":
				value = objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45();
				break;
			case "Total Refer":
				value = objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40() + objLoadingSummaryBean.getR20()
						+ objLoadingSummaryBean.getR40();
				break;
			case "Total OogSlot":
				value = objLoadingSummaryBean.getOogslotLoss();
				break;
			case "Total Empty Moves":
				value = objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45();
				break;
			case "Total Latent Moves":
				value = (objLoadingSummaryBean.getD20() + objLoadingSummaryBean.getD40() + objLoadingSummaryBean.getD45()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getOOG20()
						+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm20() + objLoadingSummaryBean
						.getIm40());
				break;
			case "Total Moves":
				value = (objLoadingSummaryBean.getD20() + objLoadingSummaryBean.getD40() + objLoadingSummaryBean.getD45()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getOOG20()
						+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm20()
						+ objLoadingSummaryBean.getIm40() + objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean
						.getM45());
				break;
			case "Total Teus":
				value = ((objLoadingSummaryBean.getOogslotLoss()) + (objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getD20()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getOOG20() + objLoadingSummaryBean.getrI20()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getIm20()))
						+ (2 * (objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45() + objLoadingSummaryBean.getD40()
								+ objLoadingSummaryBean.getD45() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getrI40()
								+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm40()));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return value;
	}

}
