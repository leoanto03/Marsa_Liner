package com.feedertech.operations.loading.transModify;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadQueryUtil;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;

@Repository
public class TransModifyDAOImpl implements TransModifyDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TransModifyDAOImpl.class);

//	@Autowired
//	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	ServletContext servletContext;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;


	@Override
	public List<TransModifyBean> getTransLegData(TransModifyBean ibean) {
		List<TransModifyBean> list = new ArrayList<>();
		try {
			String vesselname = checkData(ibean.getVesselId());
			String voyagename = checkData(ibean.getVoyageNo());

			String query = "";

			if (!checkData(vesselname).equals("")) {
				query += "  and VESSEL_ID like '" + vesselname + "%'";
			}
			if (!checkData(voyagename).equals("")) {
				query += "  and VOYAGE_NO='" + voyagename + "'";
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			 String portstr=userDetails.getUserPortStr(); 
			if(isagent){
				query=query+" and  TD.POL in ("+portstr+")";
			}
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			list = jdbcTemplate.query(TransModifyQueryUtil.GET_DATA + query, new BeanPropertyRowMapper<>(TransModifyBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}
	
	@Override
	public List<Object> getDPWTrans(TransModifyBean ibean) {
		List<Object> list =new   ArrayList<>();
		String fromYear = "",cleanMonth="",toYear= "";
		int fromMonth = 0,toMonth = 0;
		try {
			String port = checkData(ibean.getPort());
			String year = checkData(ibean.getYear());
			String fromDate = checkData(ibean.getFromDate());
			String toDate = checkData(ibean.getToDate());
			
			String[] parts = ibean.getFromDate().split("/");
			if (parts.length == 3) {
				fromYear = parts[2];
				cleanMonth = parts[1];
				fromMonth = Integer.parseInt(cleanMonth);
			}
			
			
			String[] todateYear = ibean.getToDate().split("/");
			if (todateYear.length == 3) {
				toYear = todateYear[2];
				cleanMonth = todateYear[1];
				toMonth = Integer.parseInt(cleanMonth);
			}
			
			int i=0;
            	 
		 	List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransModifyQueryUtil.GET_DPW_TRANS,new Object[]{port,fromYear,fromMonth,fromYear,toMonth});
			for (Map row : rows) {
				int j=i+4;
				List<Object> obj = new ArrayList<>();
				obj.add(String.valueOf(String.valueOf(row.get("seq"))));
				obj.add(String.valueOf(row.get("month")));
				obj.add(checkDoubleData(String.valueOf(row.get("dis_laden_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("dis_empty_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("dis_laden_40"))));
				obj.add(checkDoubleData(String.valueOf(row.get("dis_empty_40"))));
				obj.add(checkDoubleData(String.valueOf(row.get("load_laden_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("load_empty_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("load_laden_40"))));
				obj.add(checkDoubleData(String.valueOf(row.get("load_empty_40"))));
				
				obj.add(checkDoubleData(String.valueOf(row.get("con_dis_laden_load_laden_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("con_dis_laden_load_laden_40"))));
				obj.add(checkDoubleData(String.valueOf(row.get("con_dis_empty_load_empty_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("con_dis_empty_load_empty__40"))));
				
				obj.add(checkDoubleData(String.valueOf(row.get("moves"))));
				obj.add(checkDoubleData(String.valueOf(row.get("budget"))));
				obj.add(checkDoubleData(String.valueOf(row.get("cumulative_moves"))));
				obj.add(checkDoubleData(String.valueOf(row.get("pending_target"))));
				obj.add(checkDoubleData(String.valueOf(row.get("acutal_budget"))));
				obj.add(checkDoubleData(String.valueOf(row.get("year_budget"))));
				obj.add(checkDoubleData(String.valueOf(row.get("month_budget"))));
				obj.add(String.valueOf(String.valueOf(row.get("from_date"))));
				obj.add(String.valueOf(String.valueOf(row.get("to_date"))));
				obj.add(String.valueOf(row.get("MM")));
				list.add(obj);
				i++;
			}
			 
 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}
	
	@Override
	public List<Object> dpwTransNew(TransModifyBean ibean) {
		List<Object> list =new   ArrayList<>();
		String fromYear = "",cleanMonth="",toYear= "";
		int fromMonth = 0,toMonth = 0;
		try {
			String port = checkData(ibean.getPort());
			String year = checkData(ibean.getYear());
			String fromDate = checkData(ibean.getFromDate());
			String toDate = checkData(ibean.getToDate());
			
			String[] parts = ibean.getFromDate().split("/");
			if (parts.length == 3) {
				fromYear = parts[2];
				cleanMonth = parts[1];
				fromMonth = Integer.parseInt(cleanMonth);
			}
			
			
			String[] todateYear = ibean.getToDate().split("/");
			if (todateYear.length == 3) {
				toYear = todateYear[2];
				cleanMonth = todateYear[1];
				toMonth = Integer.parseInt(cleanMonth);
			}
			
			int i=0;
            	 
		 	List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransModifyQueryUtil.GET_DPW_TRANS,new Object[]{port,fromYear,fromMonth,fromYear,toMonth});
			for (Map row : rows) {
				int j=i+4;
				List<Object> obj = new ArrayList<>();
				obj.add(String.valueOf(String.valueOf(row.get("seq"))));
				obj.add(String.valueOf(row.get("month")));
				obj.add(checkDoubleData(String.valueOf(row.get("dis_laden_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("dis_empty_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("dis_laden_40"))));
				obj.add(checkDoubleData(String.valueOf(row.get("dis_empty_40"))));
				obj.add(checkDoubleData(String.valueOf(row.get("load_laden_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("load_empty_20"))));
				obj.add(checkDoubleData(String.valueOf(row.get("load_laden_40"))));
				obj.add(checkDoubleData(String.valueOf(row.get("load_empty_40"))));
				obj.add(checkDoubleData(String.valueOf(row.get("moves"))));
				obj.add(checkDoubleData(String.valueOf(row.get("budget"))));
				obj.add(checkDoubleData(String.valueOf(row.get("acutal_budget"))));
				obj.add(String.valueOf(row.get("MM")));
				list.add(obj);
				i++;
			}
			 
 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;

	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	public double checkDoubleData(String value) {
		double val=0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return 0.0;
		}

		return val;
	}
	
	private String checkDataYear(String input) {
		String year = "";
		try {
			String[] parts = input.split("-");
			if (parts.length == 2) {
				year = parts[1];
			}
		} catch (Exception e) {
			return year;
		}
		return year;
	}


	@Override
	public String deleteData(TransModifyBean bean) {
		String alert = "Data Deleted Successfully";
		boolean isTbl =true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String nonTblOriginPort="",nonTblPol="",nonTblfpod="",nonTblPort="",nonTblEmail_id = "";
			int count=0;
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(TransModifyQueryUtil.LOADING_EXIST,new Object[]{bean.getBookingDetailId()});
			for (Map row : rows1) {
				count=Integer.parseInt(String.valueOf(row.get("count")));
			}
			if(count==0){

				List<Map<String, Object>> rowsnonTbl = jdbcTemplate.queryForList(TransModifyQueryUtil.GET_UNASSIGNED_NON_TBL,new Object[]{bean.getBookingDetailId()});
				
			jdbcTemplate.update(TransModifyQueryUtil.DELETE_SLOT_DATA, new Object[] { bean.getVoyageNo(), bean.getPol(),bean.getBookingDetailId() });

			String flag = bean.getFlag();
			String type = "flag12";
			if (flag.equals("2")) {
				type = "flag12";
			} else if (flag.equals("3")) {
				type = "flag23";
			} else if (flag.equals("4")) {
				type = "flag34";
			} else if (flag.equals("5")) {
				type = "flag4f";
			}
			int i=0;
			String createdby="";
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >" + "<TR style='background-color: yellow;'>"
					+ "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CONTAINER NO</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>EX VOYAGE</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ASSIGNED VOYAGE</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>ORIGIN PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>POT1</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>DESTINATION PORT</b></font></TD>" + "<TD align='center' width='5%' height='22' >"
					+ "<FONT face=Verdana size=2><b>CUSTOMER</b></font></TD></tr>");
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransModifyQueryUtil.GET_UNASSIGNED,new Object[]{bean.getBookingDetailId()});
			if(rows==null || rows.isEmpty()) {
				rows = rowsnonTbl;
				isTbl=false;
			}
			for (Map row : rows) {
				createdby=checkData(String.valueOf(row.get("created_by")));
				createdby=createdby+","+checkData(String.valueOf(row.get("created_byft")));
				nonTblOriginPort=checkData(String.valueOf(row.get("ORIGIN_PORT")));
				nonTblPol= checkData(String.valueOf(row.get("POT1")));
				nonTblfpod= checkData(String.valueOf(row.get("FPOD")));
				sb.append("<TR>" + "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(row.get("CONTAINER_NO"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(row.get("AGENT_VOYAGE_NUMBER"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(row.get("CURR_VOYAGE"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(row.get("ORIGIN_PORT"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(row.get("POT1"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(row.get("FPOD"))) + "</TD>"
						+ "<TD align='center' width='5%' height='22' >" + "" + checkData(String.valueOf(row.get("customer"))) + "</TD></tr>");
				i++;
			}
			
			Connection connection = null;
			connection = jdbcTemplate.getDataSource().getConnection();
			CallableStatement cs1 = connection.prepareCall("{call update_transbook('"+bean.getBookingDetailId()+"')}");
			cs1.execute();
			cs1.close();
			connection.close();
			String createdemail = "";
			try {
				createdemail = jdbcTemplate.queryForObject(TransModifyQueryUtil.EMP_EMAIL_ID, new Object[] { createdby }, String.class);
//				if(!isTbl) {
					///non JEA T/s mail id fetching/////
					if(nonTblOriginPort.startsWith("MY") || nonTblPol.startsWith("MY") || nonTblfpod.startsWith("MY") ) {
						createdemail = createdemail+",appsupport@marsaocean.com";
					}
					else if(nonTblOriginPort.startsWith("CN") || nonTblPol.startsWith("CN") || nonTblfpod.startsWith("CN") ) {
						createdemail = createdemail+",appsupport@marsaocean.com";
					}
					else if(nonTblOriginPort.startsWith("TH") || nonTblPol.startsWith("TH") || nonTblfpod.startsWith("TH") ) {
						createdemail = createdemail+",appsupport@marsaocean.com";
					}else {
						nonTblPort=nonTblOriginPort+ "','" + nonTblPol+ "','" + nonTblfpod;
						createdemail=createdemail+","+getAgentEmailId(nonTblPort);	
					}
					
//				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			String emailId="appsupport@marsaocean.com";
			
			if(!checkData(createdemail).isEmpty()){
				emailId=emailId+","+createdemail;
			}
			if(i>0){
				TransModuleMailFormat.unassignsendMail(emailId,sb.toString());	
			}
			 
			/*jdbcTemplate.update(TransModifyQueryUtil.DELETE_BOOK_DATA, new Object[] { bean.getBookingDetailId() });
			jdbcTemplate.update(BookingRequestQueryUtil.RE_UPDATE_DATA, new Object[] { bean.getBookingDetailId() });
				String updatedata = " update TRANSHIPMENT_REQUEST_DETAIL set " + type + "=0  where TRANSHIPMENT_DTL_ID='" + bean.getTransDetailId() + "'";

			jdbcTemplate.update(updatedata);
			*/
			UserLog userLog = userlogDao.userLogForInsert(bean, bean.getBookingDetailId(), userId);
			auditLogDao.auditLogForInsert(bean, userLog, null);
			
			}else{
				alert = " Loading already created " ;
			}
		} catch (Exception e) {
			e.printStackTrace();
			alert = " Unable to delete data " + e.getMessage();
		}
		return alert;
	}

	@Override
	public TransModifyResultBean insertDpw(TransModifyResultBean bean) {
		 List<Object> slist=bean.getList();
		 TransModifyBean rbean=bean.getBean();
		 String fromYear = "",cleanFromMonth="",cleanToMonth="",toYear= "";
		 int fromMonth = 0,toMonth = 0;
		 try{
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				
				String[] parts = rbean.getFromDate().split("/");
				if (parts.length == 3) {
					fromYear = parts[2];
					cleanFromMonth = parts[1];
					fromMonth = Integer.parseInt(cleanFromMonth);
				}
				
				String[] part = rbean.getFromDate().split("/");
				if (part.length == 3) {
					toYear = part[2];
					cleanToMonth = part[1];
					toMonth = Integer.parseInt(cleanToMonth);
				}
				
			for(int i=3;i<slist.size()-1;i++){
				 List<Object> list= (List<Object>) slist.get(i);
				 
					// jdbcTemplate.update(TransModifyQueryUtil.DELETE_DPW_TRANS, new Object[] { rbean.getPort(),checkDataYear(String.valueOf(list.get(1))),String.valueOf(list.get(23)) });

				 
				 int count = jdbcTemplate.queryForObject("select count(*) from dpw_trans_burget where port =? and year=? and mm=?::int",
							new Object[] { rbean.getPort(),checkDataYear(String.valueOf(list.get(1))),String.valueOf(list.get(23))}, Integer.class);
				 if(count==0) {
				   jdbcTemplate.update(TransModifyQueryUtil.INSERT_DPW_TRANS, new Object[] { rbean.getPort(),
						checkDataYear(String.valueOf(list.get(1))) ,rbean.getYearlybudget(),
						checkDoubleData(String.valueOf(list.get(15))), checkDoubleData(String.valueOf(list.get(23))), 
						String.valueOf(list.get(1)), checkDoubleData(String.valueOf(list.get(2))), 
						checkDoubleData(String.valueOf(list.get(3))), checkDoubleData(String.valueOf(list.get(4))),
						checkDoubleData(String.valueOf(list.get(5))), checkDoubleData(String.valueOf(list.get(6))), 
						checkDoubleData(String.valueOf(list.get(7))), checkDoubleData(String.valueOf(list.get(8))),
						checkDoubleData(String.valueOf(list.get(9))), checkDoubleData(String.valueOf(list.get(10))), 
						checkDoubleData(String.valueOf(list.get(11))), checkDoubleData(String.valueOf(list.get(12))),
						checkDoubleData(String.valueOf(list.get(13))), checkDoubleData(String.valueOf(list.get(14))),
						checkDoubleData(String.valueOf(list.get(15))), checkDoubleData(String.valueOf(list.get(16))),
						checkDoubleData(String.valueOf(list.get(17))), checkDoubleData(String.valueOf(list.get(18))),
						rbean.getFromDate(),rbean.getToDate(), userId});
				 
				 }else {

					   jdbcTemplate.update(TransModifyQueryUtil.UPDATE_DPW_TRANS, new Object[] {
							rbean.getYearlybudget(),checkDoubleData(String.valueOf(list.get(15))),
							checkDoubleData(String.valueOf(list.get(2))), checkDoubleData(String.valueOf(list.get(3))), 
							checkDoubleData(String.valueOf(list.get(4))), checkDoubleData(String.valueOf(list.get(5))), 
							checkDoubleData(String.valueOf(list.get(6))), checkDoubleData(String.valueOf(list.get(7))),
							checkDoubleData(String.valueOf(list.get(8))), checkDoubleData(String.valueOf(list.get(9))), 
							checkDoubleData(String.valueOf(list.get(10))), checkDoubleData(String.valueOf(list.get(11))), 
							checkDoubleData(String.valueOf(list.get(12))), checkDoubleData(String.valueOf(list.get(13))), 
							checkDoubleData(String.valueOf(list.get(14))), checkDoubleData(String.valueOf(list.get(15))), 
							checkDoubleData(String.valueOf(list.get(16))), checkDoubleData(String.valueOf(list.get(17))), 
							checkDoubleData(String.valueOf(list.get(18))), userId ,rbean.getPort(),
							checkDataYear(String.valueOf(list.get(1))),String.valueOf(list.get(23))});
					 
					 
					 
				 }
			 }
		
			 
			 bean.setSuccess(true);
		 }  catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
			bean.setMessage(" Unable to save data " + e.getMessage());
		};
		
		return bean;
	}
	
	
	@Override
	public TransModifyResultBean insertDpwNew(TransModifyResultBean bean) {
		 List<Object> slist=bean.getList();
		 TransModifyBean rbean=bean.getBean();
		 String fromYear = "",cleanFromMonth="",cleanToMonth="",toYear= "";
		 int fromMonth = 0,toMonth = 0;
		 try{
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				
				String[] parts = rbean.getFromDate().split("/");
				if (parts.length == 3) {
					fromYear = parts[2];
					cleanFromMonth = parts[1];
					fromMonth = Integer.parseInt(cleanFromMonth);
				}
				
				String[] part = rbean.getFromDate().split("/");
				if (part.length == 3) {
					toYear = part[2];
					cleanToMonth = part[1];
					toMonth = Integer.parseInt(cleanToMonth);
				}
			 for(int i=3;i<slist.size()-1;i++){
				 List<Object> list= (List<Object>) slist.get(i);
				 
				 //jdbcTemplate.update(TransModifyQueryUtil.DELETE_DPW_TRANS, new Object[] { rbean.getPort(),checkDataYear(String.valueOf(list.get(1))),String.valueOf(list.get(23)) });
				 
				 
				 int count = jdbcTemplate.queryForObject("select count(*) from dpw_trans_burget where port =? and year=? and mm=?::int",
							new Object[] { rbean.getPort(),checkDataYear(String.valueOf(list.get(1))),String.valueOf(list.get(13))}, Integer.class);
				 if(count==0) {
				 
				 jdbcTemplate.update(TransModifyQueryUtil.INSERT_DPW_TRANS, new Object[] { rbean.getPort(),
						checkDataYear(String.valueOf(list.get(1))) ,rbean.getYearlybudget(),
						checkDoubleData(String.valueOf(list.get(15))), checkDoubleData(String.valueOf(list.get(23))), 
						String.valueOf(list.get(1)), checkDoubleData(String.valueOf(list.get(2))), 
						checkDoubleData(String.valueOf(list.get(3))), checkDoubleData(String.valueOf(list.get(4))),
						checkDoubleData(String.valueOf(list.get(5))), checkDoubleData(String.valueOf(list.get(6))), 
						checkDoubleData(String.valueOf(list.get(7))), checkDoubleData(String.valueOf(list.get(8))),
						checkDoubleData(String.valueOf(list.get(9))), checkDoubleData(String.valueOf(list.get(10))),
						rbean.getFromDate(),rbean.getToDate(), userId});
				 
				 }else {

					   jdbcTemplate.update(TransModifyQueryUtil.UPDATE_DPW_TRANS_NEW, new Object[] {
							checkDoubleData(String.valueOf(list.get(2))), checkDoubleData(String.valueOf(list.get(3))), 
							checkDoubleData(String.valueOf(list.get(4))), checkDoubleData(String.valueOf(list.get(5))), 
							checkDoubleData(String.valueOf(list.get(6))), checkDoubleData(String.valueOf(list.get(7))),
							checkDoubleData(String.valueOf(list.get(8))), checkDoubleData(String.valueOf(list.get(9))), 
							checkDoubleData(String.valueOf(list.get(10))),userId,rbean.getPort(),
							checkDataYear(String.valueOf(list.get(1))),String.valueOf(list.get(13))});
					 
					 
					 
				 }
			 }
		
			 
			 bean.setSuccess(true);
		 }  catch (Exception e) {
			e.printStackTrace();
			bean.setSuccess(false);
			bean.setMessage(" Unable to save data " + e.getMessage());
		};
		
		return bean;
	}

	public String getAgentEmailId(String findemail) {
		String emails = "";
		try {
			String custemail = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(TransDischargeLoadQueryUtil.GET_CUST_EMAIL + "('" + findemail + "')", new Object[] {});

			for (Map row : rows) {
				custemail = checkData(String.valueOf(row.get("MLO_FINANCE_EMAIL")));
			}

			if (!checkData(custemail).isEmpty()) {
				emails = emails + "," + custemail;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return emails;
	}

	
	
}
