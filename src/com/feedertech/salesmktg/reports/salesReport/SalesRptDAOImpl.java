package com.feedertech.salesmktg.reports.salesReport;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryQueryUtil;

@Repository
public class SalesRptDAOImpl implements SalesRptDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SalesRptDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public ResultSet getSalesRptRs(SalesRptBean salesRptBean) throws SQLException {

		Connection connection = null;
		String userId = salesRptBean.getUserId();
		String query = "select * from(";

		String fromDt = "";
		String toDt = "";

		String vessel = "";
		String voyage = "";

		String pol = "";
		String pod = "";
		
		String hub = "";
		String mktgFlag = "";
		String sector = "";
		String customer = "";

		String whereCond = "";
		ResultSet result = null;
		String filterQuery = null;
		String getAgentPorts = null;
		String agentPorts = null;
		String empCompanyCode = null;
		String EmpFlag = null;

		try {

			connection = jdbcTemplate.getDataSource().getConnection();
			if (salesRptBean.getOptions().equalsIgnoreCase("new")) {
				System.out.println("new : " + salesRptBean.getOptions());
				query += SalesRptQueryUtil.getSalesReportNew;
			} else if (salesRptBean.getOptions().equalsIgnoreCase("old")) {
				System.out.println("old : " + salesRptBean.getOptions());
				query += SalesRptQueryUtil.getSalesReportOld;
			} else if (salesRptBean.getOptions().equalsIgnoreCase("both")) {
				System.out.println("both : " + salesRptBean.getOptions());
				query += SalesRptQueryUtil.getSalesReportBoth;
			}

			fromDt = salesRptBean.getFromDate();
			toDt = salesRptBean.getToDate();
			vessel = salesRptBean.getVessel();
			voyage = salesRptBean.getVoyage();
			sector = salesRptBean.getSector();
			hub = salesRptBean.getServiceHub();
			mktgFlag = salesRptBean.getMktgflag();
			
			//pol = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(salesRptBean.getPolList()));
			//pod = CommonExcelUtils.checkEmptyString(StringUtils.collectionToCommaDelimitedString(salesRptBean.getPodList()));
			customer = salesRptBean.getCustomer();
            System.out.println("Cust = "+customer);
			if (!pol.equals("")) {
				String[] pollist = pol.split(",");
				pol="";
				for (int i = 0; i < pollist.length; i++) {
					pol += "'" + pollist[i] + "',";
				}
				StringBuilder str = new StringBuilder(pol);
				//pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();	
				//pol = salesRptBean.getPolList();
			}
			
			if (!pod.equals("")) {
				String[] podlist = pod.split(",");
				pod="";
				for (int i = 0; i < podlist.length; i++) {
					pod += "'" + podlist[i] + "',";
				}
				StringBuilder str = new StringBuilder(pod);
				//pod = str.replace(pod.lastIndexOf(","), pod.lastIndexOf(",") + 1, "").toString();
				//pod = salesRptBean.getPodList();
			}
			pol = salesRptBean.getPol();
			pod = salesRptBean.getPod();
			
			if (!("").equals(fromDt) && !("").equals(toDt)) {
				whereCond = whereCond + " and to_date(SAILING_DT,'DD-MON-YYYY') >= to_date(to_char(to_date('" + fromDt
						+ "','dd/mm/yyyy'), 'DD-MON-YYYY'),'dd-mon-yyyy') and to_date(SAILING_DT,'DD-MON-YYYY') <= to_date(to_char(to_date('" + toDt
						+ "','dd/mm/yyyy'), 'DD-MON-YYYY'),'dd-mon-yyyy')";
			}

			/*
			 * if (!("").equals(vessel) && !("null").equals(vessel) && vessel !=
			 * null) { whereCond = whereCond + " and VESSEL = '" + vessel + "'";
			 * }
			 */
			
			if (!("").equals(customer) && !("null").equals(customer) && customer != null) {
				whereCond = whereCond + " and MLO = '" + customer + "'";
			}
			
			if (!("").equals(sector) && !("null").equals(sector) && sector != null) {
				whereCond = whereCond + " and SECTOR = '" + sector + "'";
			}
			
			if (!("").equals(vessel) && !("null").equals(vessel) && vessel != null) {
				String vesselName = jdbcTemplate.queryForObject("select vessel_name from vessel_master where vessel_code ='" +vessel+"'", String.class);
				whereCond = whereCond + " and VESSEL = '" + vesselName + "'";
			}

			if (!("").equals(voyage) && !("null").equals(voyage) && voyage != null) {
				whereCond = whereCond + " and VW_SALES_RPT_NEW_FEEDER.VOYAGE_ID = '" + voyage + "'";
			}
			
			boolean samePort = false;
			
			if (!("").equals(pol) && !("").equals(pod)){
				if (pol.equals(pod)) {
					samePort = true;	
				}
			}
	
			if(samePort) {
				whereCond = whereCond + " and (VW_SALES_RPT_NEW_FEEDER.pol IN (" + pol + ") or  VW_SALES_RPT_NEW_FEEDER.pod IN (" + pod + ")) ";	
			} else {
				if (!("").equals(pol) && !("null").equals(pol) && pol != null) {
					if (!("").equals(voyage) && !("null").equals(voyage) && voyage != null) {
						whereCond = whereCond + " and VW_SALES_RPT_NEW_FEEDER.pol IN (" + pol + ")";
					} else {
						whereCond = whereCond + " and VW_SALES_RPT_NEW_FEEDER.pol IN (" + pol + ")";
					}
				}
				if (!("").equals(pod) && !("null").equals(pod) && pod != null) {
					if (!("").equals(voyage) && !("null").equals(voyage) && voyage != null) {
						whereCond = whereCond + " and VW_SALES_RPT_NEW_FEEDER.pod IN (" + pod + ")";
					} else {
						whereCond = whereCond + " and VW_SALES_RPT_NEW_FEEDER.pod IN (" + pod + ")";
					}
				}
			}
			
			if (!("Consolidated").equals(hub) && !("null").equals(hub) && hub != null) {
				if(hub.equals("Dubai")){
					whereCond = whereCond + " AND GET_VOYAGE_COMPANY(VOYAGE_ID) = 'C0001' ";
				}else if(hub.equals("Singapore")){
					whereCond = whereCond + " AND GET_VOYAGE_COMPANY(VOYAGE_ID) = 'C0028'";
				}
			}
			
			
			if (!("Consolidated").equals(mktgFlag) && !("null").equals(mktgFlag) && mktgFlag != null) {
				whereCond = whereCond + " AND GET_VOYAGE_MKTG(VW_SALES_RPT_NEW_FEEDER.VOYAGE_ID) is not null and GET_VOYAGE_MKTG(VW_SALES_RPT_NEW_FEEDER.VOYAGE_ID) = '"+ mktgFlag +"' ";
			}
			

			query = query + whereCond;
			System.out.println("query++++++++++++++++++++++++++++++++++");
			//System.out.println(query);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(SalesRptQueryUtil.getEmpDetails, new Object[] { userId });
			for (Map row : rows) {
				empCompanyCode = row.get("COMPANY_CODE").toString();
				EmpFlag = row.get("LOGIN_FLAG").toString();
				if (row.get("PORT") != null)
					getAgentPorts = row.get("PORT").toString();
			}

			if (getAgentPorts == null)
				getAgentPorts = "";
		
			if (getAgentPorts == null || getAgentPorts.equals("")) {
				getAgentPorts = "";
			} else {
				String[] portList = getAgentPorts.split(",");
				for (int i = 0; i < portList.length; i++) {
					if (agentPorts == null) {
						agentPorts = "'" + portList[i] + "'";
					} else {
						agentPorts = agentPorts + ",'" + portList[i] + "'";
					}
				}
			}
			//Hardcoded Id's - SIN USERS
	
			if(userId.equals("E685")){
                if (agentPorts != null && !agentPorts.isEmpty() && !agentPorts.equals("''") ) {
    				filterQuery = "select * from (" + query + ") as aa where  pol in ("+agentPorts+") or pod in ("+agentPorts+")  ";
                } else {
	                filterQuery = "select * from (" + query + ") as aa  ";	   
                }   
			} 
			else if(userId.matches("E730|E753|E754|E1352")){
                if (agentPorts != null && !agentPorts.isEmpty() && !agentPorts.equals("''") ) {
    				filterQuery = "select * from (" + query + ") as aa where  GET_VOYAGE_MKTG(Voyage) = 'SIN-MKTG'  or pol in ("+agentPorts+") or pod in ("+agentPorts+")  ";
                } else {
    				filterQuery = "select * from (" + query + ") as aa where  GET_VOYAGE_MKTG(Voyage) = 'SIN-MKTG'  ";
                }   
			} /*else if (userId.equals("E668")) {
				filterQuery = "select * from (" + query + ") as aa where  pol in ('AEJE1','AEJE2','AEJE3','AEJE4','JEA ANCH') or pod in ('AEJE1','AEJE2','AEJE3','AEJE4','JEA ANCH')  ";
			}*/
			
			//For Agent Login's
			else if (EmpFlag.equals("A")) {
				if (agentPorts == null) {
					agentPorts = "''";
				}
                if (agentPorts != null && !agentPorts.isEmpty() && !agentPorts.equals("''") ) {
    				filterQuery = "select * from (" + query + ") as aa  where pol in (" + agentPorts + ") or pod in (" + agentPorts + ")";
                } else {
	                filterQuery = "select * from (" + query + ") as aa  ";	   
                }     
			}
			
			// Other than DXB Users - Acts as Agents 
			else if (empCompanyCode.equals("C0028") || empCompanyCode.equals("C0029")){

				 if (getAgentPorts == null || getAgentPorts.equals("")) {
						getAgentPorts = "";
				    } else {
						String[] portList = getAgentPorts.split(",");
						for (int i = 0; i < portList.length; i++) {
							if (agentPorts == null) {
								agentPorts = "'" + portList[i] + "'";
							} else {
								agentPorts = agentPorts + ",'" + portList[i] + "'";
							}
						}
					}
	                if (agentPorts == null) {
						agentPorts = "''";
					}
	                if (agentPorts != null && !agentPorts.isEmpty() && !agentPorts.equals("''") && !userId.equals("E1144")) {
		                filterQuery = "select * from (" + query + ") as aa  where pol in (" + agentPorts + ") or pod in (" + agentPorts + ")";	   
	                }  else if (agentPorts != null && !agentPorts.isEmpty() && !agentPorts.equals("''") && userId.equals("E1144")) {// Serene Loo sector access
	                	filterQuery = "select * from (" + query + ") as aa  where pol in (" + agentPorts + ") or pod in (" + agentPorts + ") or sector_code in ('CSC','GALEX','COSMOS','SGS','SMX','FAD','FAM','FMS') "; 
	                }   else {
		                filterQuery = "select * from (" + query + ") as aa  ";	   
	                }             	
			}
			// DXB Users
			else if(empCompanyCode.equals("C0001")){
				
				filterQuery = query;
			}
			// FInal Else - Act as Agents
			else {

				if (getAgentPorts == null || getAgentPorts.equals("")) {
					getAgentPorts = "";
				} else {
					String[] portList = getAgentPorts.split(",");
					for (int i = 0; i < portList.length; i++) {
						if (agentPorts == null) {
							agentPorts = "'" + portList[i] + "'";
						} else {
							agentPorts = agentPorts + ",'" + portList[i] + "'";
						}
					}

				}
				if (agentPorts == null) {
					agentPorts = "''";
				}
                if (agentPorts != null && !agentPorts.isEmpty() && !agentPorts.equals("''") ) {
    				filterQuery = "select * from (" + query + ") as aa  where pol in (" + agentPorts + ") or pod in (" + agentPorts + ")";  
                } else {
	                filterQuery = "select * from (" + query + ") as aa  ";	   
                }    

			}
			
			
			
			/*if (empCompanyCode.equals("C0028")) {
					
					if(userId.equals("E685")){
						filterQuery = "select * from (" + query + ") as aa where  pol in ('PSA','SAGT','CNDCB','SAPT','NSICT','CICT','ADANI','AEJE1','CNNGB','IJNPT','KRPUS','INCOK','IMICT','BMCT','OMSOH','MYPKG','CNXMN','CNSHA') or pod in ('PSA','SAGT','CNDCB','SAPT','NSICT','CICT','ADANI','AEJE1','CNNGB','IJNPT','KRPUS','INCOK','IMICT','BMCT','OMSOH','MYPKG','CNXMN','CNSHA')  ";
					} else if(userId.equals("E730")){
						filterQuery = "select * from (" + query + ") as aa where  GET_VOYAGE_MKTG(Voyage) = 'SIN-MKTG'  or pol in ('PSA','SAGT','CNDCB','SAPT','NSICT','CICT','ADANI','AEJE1','CNNGB','IJNPT','KRPUS','INCOK','IMICT','BMCT','OMSOH','MYPKG','CNXMN','CNSHA') or pod in ('PSA','SAGT','CNDCB','SAPT','NSICT','CICT','ADANI','AEJE1','CNNGB','IJNPT','KRPUS','INCOK','IMICT','BMCT','OMSOH','MYPKG','CNXMN','CNSHA')  ";
					} else{
						filterQuery = "select * from (" + query + ") as aa where  pol in ('PSA') or pod in ('PSA')  ";	
					}
					
				} 
				else if(empCompanyCode.equals("C0029")){
					filterQuery = "select * from (" + query + ") as aa where GET_VOYAGE_MKTG(Voyage) = 'SIN-MKTG' ";	
				} 
				else{
					
					filterQuery = "";
				}
				*/

			filterQuery = filterQuery + ") as temp  order by to_date(SailingDate,'dd-mon-yyyy') ,Voyage ";

			System.out.println("Sales Rep Query = " + filterQuery);

			Statement stmt = connection.createStatement();
			result = stmt.executeQuery(filterQuery);

		} catch (SQLException sqle) {
			sqle.printStackTrace();
			throw sqle;
		}finally {
			if (connection != null)
				try {
					connection.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
		return result;

	}

	public String[] getStringSplit1(String text) {
		String[] str = text.split("-");
		return str;
	}

	@Override
	public SalesRptResultBean getDefaultPortList() {
		SalesRptResultBean objResultBean = new SalesRptResultBean();
		SalesRptBean polobjbean = null;
		SalesRptBean podobjbean = null;
		List<Map<String, Object>> rows = null;
		List<SalesRptBean> alPolList = new ArrayList<>();
		List<SalesRptBean> alPodList = new ArrayList<>();
		try {

			rows = jdbcTemplate.queryForList(SalesRptQueryUtil.getPortList);

			for (Map row : rows) {
				polobjbean = new SalesRptBean();
				String portCode = String.valueOf(row.get("port_code"));

				polobjbean.setId(portCode);
				polobjbean.setText(portCode);
				polobjbean.setPortSeqid("");
				alPolList.add(polobjbean);
				alPodList.add(podobjbean);
			}

			objResultBean.setListPolList(alPolList);
			objResultBean.setListPodList(alPodList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyagePortList", e);
		}
		return objResultBean;

	}
	
	@Override
	public SalesRptResultBean getDefaultSectorList() {
		SalesRptResultBean objResultBean = new SalesRptResultBean();
		SalesRptBean sectorObjbean = null;
		List<Map<String, Object>> rows = null;
		List<SalesRptBean> alSectorList = new ArrayList<>();
		try {

			rows = jdbcTemplate.queryForList(SalesRptQueryUtil.getSectorList);

			for (Map row : rows) {
				sectorObjbean = new SalesRptBean();
				String sectorCode = String.valueOf(row.get("sector_code"));
				String sectorName = String.valueOf(row.get("sector_name"));

				sectorObjbean.setId(sectorName);
				sectorObjbean.setText(sectorCode);
				sectorObjbean.setPortSeqid("");
				
				alSectorList.add(sectorObjbean);
			}

			objResultBean.setListsectorList(alSectorList);
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyagePortList", e);
		}
		return objResultBean;

	}
	

	@Override
	public SalesRptResultBean getVoyagePortList(String voyageCode, boolean agent, String userPortStr) {
		SalesRptResultBean objResultBean = new SalesRptResultBean();
		SalesRptBean polobjbean = null;
		SalesRptBean podobjbean = null;
		List<Map<String, Object>> polrows = null;
		List<Map<String, Object>> podrows = null;
		List<SalesRptBean> alPolList = new ArrayList<>();
		List<SalesRptBean> alPodList = new ArrayList<>();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (!agent) {
				if(CommonExcelUtils.isEmpty(userPortStr) ){
					polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(null), new Object[] { voyageCode });
				}else{
					if(userDetails.getCompanyCode().matches("C0028")){
						String query = "and (case when (select count(*) from voyage vt where vt.sector_id in('CIX','GALEX') and vt.voyage_id= '"+voyageCode+"')>0 then 1=1 else  ( from_port_id in (" + userPortStr + ") ) end)";
						polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
					}else{
						/*if (userDetails.getUserId().equalsIgnoreCase("E668")) {
							String query = "and  ( from_port_id in ('AEJE1','AEJE2','AEJE3','JEA ANCH') ) ";
							polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
						} else {*/
								String query = "and  ( from_port_id in (" + userPortStr + ") ) ";
								polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
						//}
					}
				}
				podrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_POD, new Object[] { voyageCode });
			} else if (!userPortStr.equalsIgnoreCase(null)) {
				String query = "and  ( from_port_id in (" + userPortStr + ") ) ";
				polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
				podrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_POD, new Object[] { voyageCode });
			}

			for (Map row : polrows) {
				polobjbean = new SalesRptBean();
				String from_port_id = String.valueOf(row.get("from_port_id"));
				//String port_sequence = String.valueOf(row.get("port_sequence"));
				String port = from_port_id;
				polobjbean.setId(port);
				polobjbean.setText(port);
				polobjbean.setPortSeqid(port);
				alPolList.add(polobjbean);
			}
			objResultBean.setListPolList(alPolList);

			for (Map row1 : podrows) {
				podobjbean = new SalesRptBean();
				String from_port_id = String.valueOf(row1.get("from_port_id"));
				//String port_sequence = String.valueOf(row1.get("port_sequence"));
				String port = from_port_id;
				podobjbean.setId(port);
				podobjbean.setText(port);
				podobjbean.setPortSeqid(port);
				alPodList.add(podobjbean);
			}

			objResultBean.setListPodList(alPodList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyagePortList", e);
		}
		return objResultBean;

	}

}
