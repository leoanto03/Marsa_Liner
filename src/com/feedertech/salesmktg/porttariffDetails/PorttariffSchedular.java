package com.feedertech.salesmktg.porttariffDetails;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
@Component("portTariffSchedule")
public class PorttariffSchedular { 

	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;

		public static final String DEFAULT_ENCODING = "UTF-8";

		/*
		 * static BASE64Encoder enc = new BASE64Encoder(); static BASE64Decoder dec
		 * = new BASE64Decoder();
		 */
		
		public  void portTariffScheduleMethod() throws Exception {
			Connection conn = null;

			try {


				Class.forName("org.postgresql.Driver");
				conn = DriverManager.getConnection("jdbc:postgresql://80.227.247.14:5441/marsa", "postgres", "Paragon@01");

				ResultSet rs = null;
				PreparedStatement pst = null;   
				Statement stq = null;

 

				 String getPortCostingVoyagesDate60 =
					   	 " select distinct v.VESSEL,v.VOYAGE_ID  from  Vessel_Arrival_Hdr v,"+
					   				" vessel_departure_hdr d, vessel_master vm,voyage vo,(select * from ACTIVITY_MASTER  where ACTIVITY_name not in('SLOT PURCHASE OPERATIONS' , 'SLOT SWAP OPERATIONS')) am "+  " where  v.VESSEL=vm.VESSEL_CODE and am.ACTIVITY_CODE=vo.ACTIVITY_CODE "+
					   				" and v.VOYAGE_ID = d.VOYAGE_NO and v.PORT_SEQUENCE = d.PORT_SEQUENCE  and vo.VOYAGE_ID=v.VOYAGE_ID and "+
									" v.CREATED_DATE is not null  and v.CREATED_DATE>(CURRENT_DATE - INTERVAL '5 day') ";
//				String insertquery = "insert into TEMP_FLS_SLOT_MAIL2 (vessel,voyage,service,pol,pod,mlo,voyage_hub,created_by,created_date,fpod,ts,subslot)VALUES(?,?,?,?,?,?,?,?,TO_DATE(?,'DD/MM/YYYY'),?,?,?)";
				Boolean value=false;
				PreparedStatement pst1 = conn
						.prepareStatement(getPortCostingVoyagesDate60);
				rs = pst1.executeQuery();
				while (rs.next()) {
					PortTariffDetailsBean parmchk = new PortTariffDetailsBean();
					parmchk.setVesselCode(rs.getString(1));
					parmchk.setVoyageCode(rs.getString(2));
					String vessel=parmchk.getVesselCode();
					String voyage=parmchk.getVoyageCode();
					List<PortTariffDetailsBean> objlist=new ArrayList<>();
					objlist = PortTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, false);			
					PortTariffDetailsService.refreshdata(objlist,vessel, voyage);
				}
				rs.close();
				conn.close();

			} catch (Exception e) {
				e.printStackTrace();
				throw e;
			}finally {
				if (conn != null)
					try {
						conn.close();
					} catch (SQLException e) {
						e.printStackTrace();
					}
			}
		}

		
		
		public static String[] separtormailIds(String toAdd) throws Exception {

			String[] str = toAdd.split(",");
			return str;
		}

	 

}
