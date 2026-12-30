package com.feedertech.Schedulers;


import java.math.BigDecimal;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("CharterHireCalc")
public class CharterHireCalc {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.CharterHireCalc}")
	public void setScheduleId(String val) {
		CharterHireCalc.scheduleId = val;
	}
	
	private static CharterHireCalc objCharterHireCalc = new CharterHireCalc();
	private  Connection connection = null;

	private void GetConnection() throws Exception {
		try {
			 String db = ConfigurationProps.DBConnection;
		     String user = ConfigurationProps.DBuserName;
		     String password = ConfigurationProps.DBpassword;
		     
			Class.forName("org.postgresql.Driver");
			//connection = DriverManager.getConnection("jdbc:postgresql://192.168.5.69:5432/gfs_live_may_9", "postgres", "paragon01");
			//connection = DriverManager.getConnection("jdbc:postgresql://213.42.28.68:5432/gfs_db", "postgres", "Paragon@02");
			//connection = jdbcTemplate.getDataSource().getConnection();
			connection = DriverManager.getConnection(db,user,password);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	public void runScheduleJob() throws Exception {
		try {
			objCharterHireCalc.GetConnection();
			objCharterHireCalc.doProcess();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void doProcess() throws Exception {
		ResultSet rs = null;
		String getVoyages = "";
		String schedularSeqId = null;

		try {
			objCharterHireCalc.GetConnection();
			
			/*String schedularSeqId = null;
			ResultSet rsSeq=null;
			PreparedStatement pslSeq=connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
			rsSeq= pslSeq.executeQuery();
			while(rsSeq.next()){
				schedularSeqId = rsSeq.getString("scheduler_id");
			}*/
			 String ip ;
			 try(final DatagramSocket socket = new DatagramSocket()){
				  socket.connect(InetAddress.getByName("8.8.8.8"), 10002);
				  ip = socket.getLocalAddress().getHostAddress();
				}
			
			ResultSet rsSeqmanual = null;

			PreparedStatement pslSeqmanual = connection.prepareStatement(SchedulerQueryUtil.Get_manualSequence);
			pslSeqmanual.setString(1, scheduleId);
			rsSeqmanual = pslSeqmanual.executeQuery();
			while (rsSeqmanual.next()) {
				schedularSeqId = rsSeqmanual.getString("scheduler_id");
				if (schedularSeqId.contains("SC")) {
					schedularSeqId = null;
				}
			}
			ResultSet rsSeq = null;
			if (schedularSeqId == null) {

				PreparedStatement pslSeq = connection.prepareStatement(SchedulerQueryUtil.Generate_Sch_seq);
				rsSeq = pslSeq.executeQuery();
				while (rsSeq.next()) {
					schedularSeqId = rsSeq.getString("scheduler_id");
				}
			}

			PreparedStatement psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
			psl.setString(1, scheduleId);
			psl.setString(2, "CharterHireCalc scheduler start");
			psl.setString(3, schedularSeqId);
			psl.setString(4, ip);
			psl.execute();

			String vesselCode="";
			String tabNo="";
		 	  String getVessels= " select vessel_code,vessel_approval_id from VESSEL_APPROVAL where vessel_code in"
					+ "  (select vessel_code from VESSEL_APPROVAL_CHRTRHIRE_HDR )  and nullif(vessel_code,'') is not null  order by vessel_code asc  ";
			PreparedStatement ps = connection.prepareStatement(getVessels);
			ResultSet rs1 = ps.executeQuery();
			while(rs1.next()){
				 vesselCode = rs1.getString("VESSEL_CODE");

			//vesselCode="ATBR";

			String getMaxTab= " select vessel_code,vessel_approval_id,coalesce(max(upper(tab_no)),'TAB 1') tab_no from VESSEL_APPROVAL_CHRTRHIRE_HDR where vessel_code ='"+vesselCode+"' group by vessel_code,vessel_approval_id " ;

			PreparedStatement ps1 = connection.prepareStatement(getMaxTab);
			ResultSet rs2 = ps1.executeQuery();
			while(rs2.next()){
				tabNo = rs2.getString("tab_no").toUpperCase();


			getVoyages = " select CHARTER_HIRE_CODE,VESSEL_CODE,VESSEL_APPROVAL_ID,coalesce(max(upper(tab_no)),'TAB 1') tab_no from VESSEL_APPROVAL_CHRTRHIRE_HDR where VESSEL_APPROVAL_ID is not null and VESSEL_CODE='"+vesselCode+"' and upper(tab_no)=upper('"+tabNo+"')  group by CHARTER_HIRE_CODE,VESSEL_CODE,VESSEL_APPROVAL_ID";

			PreparedStatement pst1 = connection.prepareStatement(getVoyages);
			rs = pst1.executeQuery();
			while (rs.next()) {
				CharterHireCalcBean parmchk = new CharterHireCalcBean();
				parmchk.setVessel(rs.getString("VESSEL_CODE"));
				parmchk.setCharterHireCode(rs.getString("CHARTER_HIRE_CODE"));
				parmchk.setVesselApprovalId(rs.getString("VESSEL_APPROVAL_ID"));
				 parmchk.setTabNo(rs.getString("tab_no"));
				objCharterHireCalc.getCharterCalc(parmchk);



			}
			 }
			  }

			 psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
				psl.setString(1, scheduleId);
				psl.setString(2, "CharterHireCalc scheduler end");
				psl.setString(3, schedularSeqId);
				psl.setString(4, ip);
				psl.execute();
				
				psl=connection.prepareStatement(SchedulerQueryUtil.manual_update_test);
				psl.setString(1, scheduleId);
				psl.execute();
				String msg ="Success";
				schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );
				
			connection.close();
		} catch (Exception e) {
			e.printStackTrace();
			schedularSummary.updateErrorMsg(scheduleId, schedularSeqId, e.toString());
			throw e;
		}

	}

	@SuppressWarnings("unused")
	public void getCharterCalc(CharterHireCalcBean bean) {
		String Get_Charter_Check_det = "";
		String checkCharterStmtCode = "";
		String checkCharterCode = "";
		String checkCharterSrNo = "";
		String checkCharterFromCode = "";
		String checkCharterToCode = "";
		String getCharterValues = "";
		Date temToDate = null;
		String newToDate = "";
		String formattedDate = "";
		boolean checkelse = false;

		try {
			objCharterHireCalc.GetConnection();

			Get_Charter_Check_det = "select coalesce(max(cast(CHARTERSTMTCODE as INT )),'0') CHARTERSTMTCODE  from CHARTERHIRE_STATEMENT where vessel='"+ bean.getVessel() + "' and upper(tab_no)= upper('"+bean.getTabNo()+"')";
			//where vessel='"+ bean.getVessel() + "' and tab_no='"+bean.getTabNo()+"'";

			PreparedStatement chk = connection.prepareStatement(Get_Charter_Check_det);
			System.out.println(Get_Charter_Check_det);
			ResultSet ch = chk.executeQuery();

			String checkCode = "";
			if (ch.next()) {
				checkCode = ch.getString("CHARTERSTMTCODE");
			}

			if (!"0".equalsIgnoreCase(checkCode)) {
				loop: for (int i = 0; i < 30; i++) {
					String loopQuery = "   select  CHARTERSTMTCODE,to_char(CHARTER_TO_PERIOD,'dd/mm/yyyy') as toDate,to_char(current_date+21,'dd/mm/yyyy') as CURRDATE from CHARTERHIRE_STATEMENT where CHARTERSTMTCODE :: numeric in "
							+ " (select coalesce(max(cast(CHARTERSTMTCODE as INT )),'0') CHARTERSTMTCODE  from CHARTERHIRE_STATEMENT  where vessel='"+ bean.getVessel() + "' and upper(tab_no)=upper('"+bean.getTabNo()+"')) ";

					PreparedStatement pst = connection.prepareStatement(loopQuery);
					System.out.println(loopQuery);
					ResultSet rst = pst.executeQuery();

					System.out.println("i :" + i);

					while (rst.next()) {
						String c0de = rst.getString("CHARTERSTMTCODE");
						String todate = rst.getString("toDate");
						String sysdate = rst.getString("CURRDATE");
						if (convertStringToDate(todate).before(convertStringToDate(sysdate))) {

							long diffDays = DATEDIFF(todate, sysdate);
							System.out.println("diffDays : " + diffDays);

							if (diffDays < 15) {
								break loop;
							}

							String Get_Charter_det = " select * from ( select  CHARTERSTMTCODE,SR_NO,CHARTERHIRE_CODE,  to_char(CHARTER_FROM_PERIOD,'dd/mm/yyyy hh24:mi') CHARTER_FROM_PERIOD, "
									+ " to_char(CHARTER_TO_PERIOD,'dd/mm/yyyy hh24:mi')   CHARTER_TO_PERIOD   from CHARTERHIRE_STATEMENT WHERE  VESSEL='"+ bean.getVessel() + "'  and upper(tab_no)=upper('"+bean.getTabNo()+"') and "
									+ "  to_date(to_char(CHARTER_TO_PERIOD,'dd/mm/yyyy hh24:mi'),'dd/mm/yyyy hh24:mi')  <=current_date+21    group by SR_NO,CHARTERHIRE_CODE,CHARTER_FROM_PERIOD ,CHARTER_TO_PERIOD,CHARTERSTMTCODE  order by  max(cast(CHARTERSTMTCODE as INT )) desc   "
									+ " ) t limit 1";

							PreparedStatement ps = connection.prepareStatement(Get_Charter_det);
							System.out.println(Get_Charter_det);
							ResultSet row = ps.executeQuery();

							if (row.next()) {
								checkCharterStmtCode = row.getString("CHARTERSTMTCODE");
								checkCharterCode = row.getString("CHARTERHIRE_CODE");
								checkCharterFromCode = row.getString("CHARTER_FROM_PERIOD");
								checkCharterToCode = row.getString("CHARTER_TO_PERIOD");
								checkCharterSrNo = row.getString("SR_NO");

								formattedDate = checkCharterToCode;

								getCharterValues = "select sr_no,vessel_code,CHARTER_HIRE_CODE,VESSEL_APPROVAL_ID,from_date,to_date,CHARTER_HIRE_AMOUNT,JV_CHARTER_HIRE_AMOUNT,cevll,tab_no,communication,entertainment,lashing,victualing  from "
										+ " (select sr_no,vessel_code,a.CHARTER_HIRE_CODE,VESSEL_APPROVAL_ID, to_char(from_date,'dd/mm/yyyy hh24:mi') from_date,  to_char(to_date,'dd/mm/yyyy hh24:mi') to_date, "
										+ "     coalesce(CHARTER_HIRE_AMOUNT,'0') CHARTER_HIRE_AMOUNT, coalesce(JV_CHARTER_HIRE_AMOUNT,'0') JV_CHARTER_HIRE_AMOUNT, coalesce(CEV_LL,'0') cevll , "
										+ "   coalesce(b.communication,'0') as communication , coalesce(b.entertainment,'0') entertainment , coalesce(b.lashing,'0') lashing , coalesce(b.victualing,'0') victualing   ,"
										+ " upper(coalesce(a.tab_no,'tab 1')) as  tab_no    from VESSEL_APPROVAL_CHRTRHIRE_hdr a left outer join "
										+ "  VESSEL_APPROVAL_CHRTRHIRE_DTL b on a.CHARTER_HIRE_CODE=b.CHARTER_HIRE_CODE      where vessel_code='"
										+ bean.getVessel() + "' and upper(a.tab_no)=upper('"+bean.getTabNo()+"')  ) t " + " where to_date('" + formattedDate
										+ "','dd/mm/yyyy  hh24:mi') between  to_date(from_date,'dd/mm/yyyy  hh24:mi') "
										+ "    and   to_date(to_date,'dd/mm/yyyy  hh24:mi')   and  to_date(to_date,'dd/mm/yyyy  hh24:mi')   <> to_date('" + formattedDate+"','dd/mm/yyyy  hh24:mi') ";

								PreparedStatement ps1 = connection.prepareStatement(getCharterValues);
								System.out.println("getCharterValues : " + getCharterValues);
								ResultSet rs = ps1.executeQuery();

								CharterHireCalcBean objCharterHireCalcBean = new CharterHireCalcBean();
								int sr_no = 0;
								if (rs.next()) {
									objCharterHireCalcBean.setSrno(Integer.parseInt(rs.getString("sr_no")));
									objCharterHireCalcBean.setCharterHireCode(rs.getString("CHARTER_HIRE_CODE"));
									objCharterHireCalcBean.setFromDate(formattedDate);
									objCharterHireCalcBean.setToDate(rs.getString("to_date"));
									sr_no = Integer.parseInt(rs.getString("sr_no"));
									objCharterHireCalcBean
											.setCharterHireAmt(Double.valueOf(rs.getString("CHARTER_HIRE_AMOUNT")));
									objCharterHireCalcBean.setJvcharterHireAmt(
											Double.valueOf(rs.getString("JV_CHARTER_HIRE_AMOUNT")));
									objCharterHireCalcBean.setVesselApprovalId(bean.getVesselApprovalId());
								//	objCharterHireCalcBean.setCevll(Double.valueOf(rs.getString("cevll")));

									long noOfdiffDays = DATEDIFF(formattedDate, rs.getString("to_date"));
									System.out.println("noOfdiffDays : " + noOfdiffDays);


									/*if(noOfdiffDays == 0){
										break loop;
									}*/
									long diffMinutes = diffMinutes(formattedDate, rs.getString("to_date"));
									if(diffMinutes != 0 && diffMinutes >= 0){

									 }
									if(noOfdiffDays == 0){
									String pattern = "dd/MM/yyyy";
									String dateInString =new SimpleDateFormat(pattern).format(new Date());
									if(convertStringToDate(formattedDate).before(convertStringToDate(dateInString))){


										checkelse = true;
										int newSrNo = 0;

										PreparedStatement ps3 = connection.prepareStatement(
												" select SR_NO_NEXT from ( select sr_no,vessel_code ,  LEAD(SR_NO, 1) OVER (ORDER BY SR_NO) AS SR_NO_NEXT "
														+ "		from VESSEL_APPROVAL_CHRTRHIRE_hdr a   left outer join VESSEL_APPROVAL_CHRTRHIRE_DTL b on a.CHARTER_HIRE_CODE=b.CHARTER_HIRE_CODE   "
														+ "		where vessel_code='" + bean.getVessel()
														+ "' and upper(a.tab_no)='"+bean.getTabNo()+"') t where SR_NO='" + sr_no + "' ");

										ResultSet rs3 = ps3.executeQuery();
										while (rs3.next()) {
											newSrNo = rs3.getInt("SR_NO_NEXT");
											System.out.println(" newSrNo :"+newSrNo);
										}

										getCharterValues = " 	select sr_no,vessel_code,a.CHARTER_HIRE_CODE,VESSEL_APPROVAL_ID, to_char(from_date,'dd/mm/yyyy  hh24:mi') from_date,to_char(to_date,'dd/mm/yyyy hh24:mi') to_date, "
												+ "	coalesce(CHARTER_HIRE_AMOUNT,'0') CHARTER_HIRE_AMOUNT,  coalesce(JV_CHARTER_HIRE_AMOUNT,'0') JV_CHARTER_HIRE_AMOUNT, coalesce(CEV_LL,'0') cevll,upper(coalesce(a.tab_no,'tab 1')) as tab_no,"
												+ "   coalesce(b.communication,'0') as communication , coalesce(b.entertainment,'0') entertainment , coalesce(b.lashing,'0') lashing , coalesce(b.victualing,'0') victualing   ,"
												+ "	  LEAD(SR_NO, 1) OVER (ORDER BY SR_NO) AS SR_NO_NEXT from VESSEL_APPROVAL_CHRTRHIRE_hdr a "
												+ "	    left outer join VESSEL_APPROVAL_CHRTRHIRE_DTL b on a.CHARTER_HIRE_CODE=b.CHARTER_HIRE_CODE   where sr_no= '"
												+ newSrNo + "'";

										PreparedStatement ps4 = connection.prepareStatement(getCharterValues);
										System.out.println("getCharterValues : " + getCharterValues);
										ResultSet rs1 = ps4.executeQuery();

										CharterHireCalcBean objCharterHireCalcBean1 = new CharterHireCalcBean();

										if (rs1.next()) {

											objCharterHireCalcBean1.setSrno(Integer.parseInt(rs1.getString("sr_no")));
											objCharterHireCalcBean1
													.setCharterHireCode(rs1.getString("CHARTER_HIRE_CODE"));
											objCharterHireCalcBean1.setFromDate(rs1.getString("from_date"));
											objCharterHireCalcBean1.setToDate(rs1.getString("to_date"));
											objCharterHireCalcBean1.setTabNo(rs1.getString("tab_no"));

											objCharterHireCalcBean1.setCharterHireAmt(
													Double.valueOf(rs1.getString("CHARTER_HIRE_AMOUNT")));
											objCharterHireCalcBean1.setJvcharterHireAmt(
													Double.valueOf(rs1.getString("JV_CHARTER_HIRE_AMOUNT")));
											objCharterHireCalcBean1.setVesselApprovalId(bean.getVesselApprovalId());
											//objCharterHireCalcBean1.setCevll(Double.valueOf(rs1.getString("cevll")));
											long nextNoOfdiffDays = 15 - noOfdiffDays;
											PreparedStatement ps5 = connection.prepareStatement("select to_char(to_timestamp( '" + rs1.getString("from_date")+ "','dd/mm/yyyy HH24:MI')+interval  '"+nextNoOfdiffDays+"'  day,'dd/mm/yyyy HH24:MI')  ");

											ResultSet rsw1 = ps5.executeQuery();
											while (rsw1.next()) {
												newToDate = rsw1.getString(1);
											}
											objCharterHireCalcBean1.setFinalToDate(newToDate);
											objCharterHireCalcBean1.setVessel(bean.getVessel());
											objCharterHireCalcBean1.setDays((int) nextNoOfdiffDays);

											objCharterHireCalcBean1
													.setCevll(((Double.valueOf(rs1.getString("cevll")) * 12) / 365)
															* nextNoOfdiffDays);
											objCharterHireCalcBean1.setCommunication(((Double.valueOf(rs.getString("communication")) * 12) / 365) * nextNoOfdiffDays);
											objCharterHireCalcBean1.setEntertainment(((Double.valueOf(rs.getString("entertainment")) * 12) / 365) * nextNoOfdiffDays);
											objCharterHireCalcBean1.setLashing(((Double.valueOf(rs.getString("lashing")) * 12) / 365) * nextNoOfdiffDays);
											objCharterHireCalcBean1.setVictualing(((Double.valueOf(rs.getString("victualing")) * 12) / 365) * nextNoOfdiffDays);
											objCharterHireCalcBean1.setFinalNetCharterHireAmt(
													Double.valueOf(rs1.getString("CHARTER_HIRE_AMOUNT"))
															* nextNoOfdiffDays);
											objCharterHireCalcBean1.setFlag(checkelse);
											insertData(objCharterHireCalcBean1);
										}

									}
									}
									/*else if( noOfdiffDays == 0 && diffMinutes== 0){



									}*/
									/*else{
										break loop;
									}
									*/
									if (noOfdiffDays >= 15 || diffMinutes >= 21600) {
										objCharterHireCalcBean.setCheckflag(true);
										temToDate = convertStringToDate(formattedDate);
										Date newDate = addDays(temToDate, 15);

										PreparedStatement ps2 = connection.prepareStatement("select to_char(to_timestamp( '" + formattedDate+ "','dd/mm/yyyy HH24:MI')+interval '15 day','dd/mm/yyyy HH24:MI')  ");

										ResultSet rsw = ps2.executeQuery();
										while (rsw.next()) {
											newToDate = rsw.getString(1);
										}

										objCharterHireCalcBean.setCevll(((Double.valueOf(rs.getString("cevll")) * 12) / 365) * 15);
										objCharterHireCalcBean.setCommunication(((Double.valueOf(rs.getString("communication")) * 12) / 365) * 15);
										objCharterHireCalcBean.setLashing(((Double.valueOf(rs.getString("entertainment")) * 12) / 365) * 15);
										objCharterHireCalcBean.setVictualing(((Double.valueOf(rs.getString("lashing")) * 12) / 365) * 15);
										objCharterHireCalcBean.setEntertainment(((Double.valueOf(rs.getString("victualing")) * 12) / 365) * 15);

										objCharterHireCalcBean.setFinalNetCharterHireAmt(
												Double.valueOf(rs.getString("CHARTER_HIRE_AMOUNT")) * 15);
										objCharterHireCalcBean.setFinalToDate(newToDate);
										objCharterHireCalcBean.setVessel(bean.getVessel());
										objCharterHireCalcBean.setTabNo(rs.getString("tab_no"));

										if (noOfdiffDays >= 15) {
											objCharterHireCalcBean.setDays(15);
										} else {
											objCharterHireCalcBean.setDays((int) noOfdiffDays);
										}
										insertData(objCharterHireCalcBean);
										System.out.println("Java Date after adding " + 15 + " days: " + newToDate);
									} else {

										PreparedStatement ps2 =null;
										if(noOfdiffDays <= 0 &&  diffMinutes >=0){
											  ps2 = connection.prepareStatement("select to_char(to_timestamp( '" + formattedDate+ "','dd/mm/yyyy HH24:MI')+interval  '"+diffMinutes+"'  minute,'dd/mm/yyyy HH24:MI')  ");

										}else if( noOfdiffDays > 0  ){
											  ps2 = connection.prepareStatement("select to_char(to_timestamp( '" + formattedDate+ "','dd/mm/yyyy HH24:MI')+interval  '"+noOfdiffDays+"'  day,'dd/mm/yyyy HH24:MI')  ");

										}

										ResultSet rsw = ps2.executeQuery();
										while (rsw.next()) {
											newToDate = rsw.getString(1);
										}

										objCharterHireCalcBean.setCevll(((Double.valueOf(rs.getString("cevll")) * 12) / 365) * noOfdiffDays);
										objCharterHireCalcBean.setCommunication(((Double.valueOf(rs.getString("communication")) * 12) / 365) * noOfdiffDays);
										objCharterHireCalcBean.setEntertainment(((Double.valueOf(rs.getString("entertainment")) * 12) / 365) * noOfdiffDays);
										objCharterHireCalcBean.setLashing(((Double.valueOf(rs.getString("lashing")) * 12) / 365) * noOfdiffDays);
										objCharterHireCalcBean.setVictualing(((Double.valueOf(rs.getString("victualing")) * 12) / 365) * noOfdiffDays);

										objCharterHireCalcBean.setFinalNetCharterHireAmt(
												Double.valueOf(rs.getString("CHARTER_HIRE_AMOUNT")) * noOfdiffDays);
										objCharterHireCalcBean.setFinalToDate(newToDate);
										objCharterHireCalcBean.setVessel(bean.getVessel());
										objCharterHireCalcBean.setDays((int) noOfdiffDays);
										objCharterHireCalcBean.setTabNo(rs.getString("tab_no"));
										insertData(objCharterHireCalcBean);
										checkelse = true;
										int newSrNo = 0;

										PreparedStatement ps3 = connection.prepareStatement(
												" select SR_NO_NEXT from ( select sr_no,vessel_code ,  LEAD(SR_NO, 1) OVER (ORDER BY SR_NO) AS SR_NO_NEXT "
														+ "		from VESSEL_APPROVAL_CHRTRHIRE_hdr a   left outer join VESSEL_APPROVAL_CHRTRHIRE_DTL b on a.CHARTER_HIRE_CODE=b.CHARTER_HIRE_CODE   "
														+ "		where vessel_code='" + bean.getVessel()
														+ "' and upper(a.tab_no)='"+bean.getTabNo()+"') t where SR_NO='" + sr_no + "' ");

										ResultSet rs3 = ps3.executeQuery();
										while (rs3.next()) {
											newSrNo = rs3.getInt("SR_NO_NEXT");
											System.out.println(" newSrNo :"+newSrNo);
										}

										getCharterValues = " 	select sr_no,vessel_code,a.CHARTER_HIRE_CODE,VESSEL_APPROVAL_ID, to_char(from_date,'dd/mm/yyyy  hh24:mi') from_date,to_char(to_date,'dd/mm/yyyy hh24:mi') to_date, "
												+ "	coalesce(CHARTER_HIRE_AMOUNT,'0') CHARTER_HIRE_AMOUNT,  coalesce(JV_CHARTER_HIRE_AMOUNT,'0') JV_CHARTER_HIRE_AMOUNT, coalesce(CEV_LL,'0') cevll,"
												+ "   coalesce(b.communication,'0') communication , coalesce(b.entertainment,'0') entertainment , coalesce(b.lashing,'0') lashing , coalesce(b.victualing,'0') victualing   ,"
												+ " upper(coalesce(a.tab_no,'tab 1')) as tab_no,"
												+ "	  LEAD(SR_NO, 1) OVER (ORDER BY SR_NO) AS SR_NO_NEXT from VESSEL_APPROVAL_CHRTRHIRE_hdr a "
												+ "	    left outer join VESSEL_APPROVAL_CHRTRHIRE_DTL b on a.CHARTER_HIRE_CODE=b.CHARTER_HIRE_CODE   where sr_no= '"
												+ newSrNo + "'";

										PreparedStatement ps4 = connection.prepareStatement(getCharterValues);
										System.out.println("getCharterValues : " + getCharterValues);
										ResultSet rs1 = ps4.executeQuery();

										CharterHireCalcBean objCharterHireCalcBean1 = new CharterHireCalcBean();

										if (rs1.next()) {

											objCharterHireCalcBean1.setSrno(Integer.parseInt(rs1.getString("sr_no")));
											objCharterHireCalcBean1
													.setCharterHireCode(rs1.getString("CHARTER_HIRE_CODE"));
											objCharterHireCalcBean1.setFromDate(rs1.getString("from_date"));
											objCharterHireCalcBean1.setToDate(rs1.getString("to_date"));
											objCharterHireCalcBean1.setTabNo(rs1.getString("tab_no"));

											objCharterHireCalcBean1.setCharterHireAmt(
													Double.valueOf(rs1.getString("CHARTER_HIRE_AMOUNT")));
											objCharterHireCalcBean1.setJvcharterHireAmt(
													Double.valueOf(rs1.getString("JV_CHARTER_HIRE_AMOUNT")));
											objCharterHireCalcBean1.setVesselApprovalId(bean.getVesselApprovalId());
											//objCharterHireCalcBean1.setCevll(Double.valueOf(rs1.getString("cevll")));
											long nextNoOfdiffDays = 15 - noOfdiffDays;
											PreparedStatement ps5 = connection.prepareStatement("select to_char(to_timestamp( '" + rs1.getString("from_date")+ "','dd/mm/yyyy HH24:MI')+interval  '"+nextNoOfdiffDays+"'  day,'dd/mm/yyyy HH24:MI')  ");

											ResultSet rsw1 = ps5.executeQuery();
											while (rsw1.next()) {
												newToDate = rsw1.getString(1);
											}
											objCharterHireCalcBean1.setFinalToDate(newToDate);
											objCharterHireCalcBean1.setVessel(bean.getVessel());
											objCharterHireCalcBean1.setDays((int) nextNoOfdiffDays);

											objCharterHireCalcBean1.setCevll(((Double.valueOf(rs1.getString("cevll")) * 12) / 365)* nextNoOfdiffDays);
											objCharterHireCalcBean1.setCommunication(((Double.valueOf(rs.getString("communication")) * 12) / 365) * nextNoOfdiffDays);
											objCharterHireCalcBean1.setEntertainment(((Double.valueOf(rs.getString("entertainment")) * 12) / 365) * nextNoOfdiffDays);
											objCharterHireCalcBean1.setLashing(((Double.valueOf(rs.getString("lashing")) * 12) / 365) * nextNoOfdiffDays);
											objCharterHireCalcBean1.setVictualing(((Double.valueOf(rs.getString("victualing")) * 12) / 365) * nextNoOfdiffDays);

											objCharterHireCalcBean1.setFinalNetCharterHireAmt(
													Double.valueOf(rs1.getString("CHARTER_HIRE_AMOUNT"))
															* nextNoOfdiffDays);
											objCharterHireCalcBean1.setFlag(checkelse);
											insertData(objCharterHireCalcBean1);

										/*	ps5.close();
											rsw1.close();

											ps3.close();
											rs1.close();*/


										}

										/*ps4.close();
										rs1.close();

										ps3.close();
										rs3.close();

										ps2.close();
										rsw.close();

										ps.close();
										row.close();*/

									}

								}

								/*ps1.close();
								rs.close();*/

							}
						}
					}
				/*	pst.close();
					rst.close();*/

				}
			} else {

				boolean flagCheck = false;
				getCharterValues = " select sr_no,vessel_code,a.CHARTER_HIRE_CODE,VESSEL_APPROVAL_ID,to_char(from_date,'dd/mm/yyyy hh24:mi') from_date,"
						+ " to_char(to_date,'dd/mm/yyyy hh24:mi') to_date, to_char(from_date+interval '15 day','dd/MM/yyyy hh24:mi') new_to_date,"
						+ " coalesce(CHARTER_HIRE_AMOUNT,'0') CHARTER_HIRE_AMOUNT,coalesce(JV_CHARTER_HIRE_AMOUNT,'0') JV_CHARTER_HIRE_AMOUNT, coalesce(CEV_LL,'0') cevll,"
						+ "   coalesce(b.communication,'0') communication , coalesce(b.entertainment,'0') entertainment , coalesce(b.lashing,'0') lashing , coalesce(b.victualing,'0') victualing   ,"
						+ " upper(coalesce(a.tab_no,'tab 1')) as tab_no"
						+ " from VESSEL_APPROVAL_CHRTRHIRE_hdr a left outer join VESSEL_APPROVAL_CHRTRHIRE_DTL b on "
						+ "a.CHARTER_HIRE_CODE=b.CHARTER_HIRE_CODE where vessel_code='" + bean.getVessel() + "'  and upper(a.tab_no)=upper('"+bean.getTabNo()+"') order by sr_no,to_char(from_date,'dd/mm/yyyy hh24:mi') asc";

				PreparedStatement ps1 = connection.prepareStatement(getCharterValues);
				System.out.println(bean.getVessel());
				ResultSet rs = ps1.executeQuery();

				CharterHireCalcBean objCharterHireCalcBean = new CharterHireCalcBean();

				if (rs.next()) {

					objCharterHireCalcBean.setSrno(Integer.parseInt(rs.getString("sr_no")));
					objCharterHireCalcBean.setCharterHireCode(rs.getString("CHARTER_HIRE_CODE"));
					objCharterHireCalcBean.setFromDate(rs.getString("from_date"));
					objCharterHireCalcBean.setToDate(rs.getString("to_date"));
					objCharterHireCalcBean.setCharterHireAmt(Double.valueOf(rs.getString("CHARTER_HIRE_AMOUNT")));
					objCharterHireCalcBean.setJvcharterHireAmt(Double.valueOf(rs.getString("JV_CHARTER_HIRE_AMOUNT")));
					objCharterHireCalcBean.setVesselApprovalId(bean.getVesselApprovalId());
				//	objCharterHireCalcBean.setCevll(Double.valueOf(rs.getString("cevll")));
					objCharterHireCalcBean.setCevll(((Double.valueOf(rs.getString("cevll")) * 12) / 365) * 15);
					objCharterHireCalcBean.setCommunication(((Double.valueOf(rs.getString("communication")) * 12) / 365) * 15);
					objCharterHireCalcBean.setLashing(((Double.valueOf(rs.getString("lashing")) * 12) / 365) * 15);
					objCharterHireCalcBean.setVictualing(((Double.valueOf(rs.getString("victualing")) * 12) / 365) * 15);
					objCharterHireCalcBean.setEntertainment(((Double.valueOf(rs.getString("entertainment")) * 12) / 365) * 15);
					objCharterHireCalcBean.setFinalcevll(((Double.valueOf(rs.getString("cevll")) * 12) / 365) * 15);
					objCharterHireCalcBean
							.setFinalNetCharterHireAmt(Double.valueOf(rs.getString("CHARTER_HIRE_AMOUNT")) * 15);
					objCharterHireCalcBean.setFinalToDate(rs.getString("new_to_date"));
					objCharterHireCalcBean.setVessel(bean.getVessel());
					objCharterHireCalcBean.setTabNo(rs.getString("tab_no"));
					long diffDay = DATEDIFF(rs.getString("from_date"), rs.getString("to_date"));
					System.out.println("noOfdiffDays : " + diffDay);

					System.out.println("Java Date after adding " + 15 + " days: " + newToDate);
					objCharterHireCalcBean.setDays(15);
					objCharterHireCalcBean.setCheckflag(true);
					insertData(objCharterHireCalcBean);

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void insertData(CharterHireCalcBean objCharterHireCalcBean) {
		try {

			double otherAmt = 0.0;
			double addCommAmt = 0.0, grossAmt = 0.0, netAmount = 0.0;
			DecimalFormat df = new DecimalFormat("#.##");
			ArrayList<String> InsuranceIdlist = new ArrayList<String>();
			String getInuranceAmt = " select  coalesce(Amount,'0') ::numeric  as Amount  ,coalesce(insurance_id,'0') :: int as insurance_id  from VESSEL_APPROVAL_INSURANCE where vessel_approval_id= '"+Integer.parseInt(objCharterHireCalcBean.getVesselApprovalId())+"' and nullif(flag,'')  is null and type <>'CL' ";

			PreparedStatement pst2 = connection.prepareStatement(getInuranceAmt);
			//pst2.setInt(1,  Integer.parseInt(objCharterHireCalcBean.getVesselApprovalId()));
			System.out.println(
					objCharterHireCalcBean.getCharterHireCode() + "--" + objCharterHireCalcBean.getVesselApprovalId());
			ResultSet rs1 = pst2.executeQuery();
			while (rs1.next()) {
				otherAmt +=  rs1.getDouble("Amount") ;
				InsuranceIdlist.add(String.valueOf(Long.valueOf(rs1.getInt("insurance_id"))));

				PreparedStatement pst3 = connection
						.prepareStatement("update VESSEL_APPROVAL_INSURANCE set FLAG=? where insurance_id :: text =? ");
				pst3.setString(1, "USED");
				pst3.setString(2, rs1.getString("insurance_id").toString());
				pst3.executeUpdate();

			}

			String getAddComm = " select coalesce(add_commision,'0') ::numeric  as ADD_COMM from VESSEL_APPROVAL_CHRTRHIRE_hdr where CHARTER_HIRE_CODE=? ";

			PreparedStatement pst3 = connection.prepareStatement(getAddComm);
			pst3.setString(1, objCharterHireCalcBean.getCharterHireCode());
			System.out.println(
					objCharterHireCalcBean.getCharterHireCode() + "--" + objCharterHireCalcBean.getCharterHireCode());
			ResultSet rs2 = pst3.executeQuery();
			while (rs2.next()) {
				Double addComm = rs2.getDouble("ADD_COMM");

				//if ("YES".equalsIgnoreCase(addComm)) {
					addCommAmt = (objCharterHireCalcBean.getFinalNetCharterHireAmt() * addComm) / 100;

				//}
			}

			grossAmt = objCharterHireCalcBean.getFinalNetCharterHireAmt() + objCharterHireCalcBean.getCommunication()+objCharterHireCalcBean.getEntertainment()
					+objCharterHireCalcBean.getLashing()+objCharterHireCalcBean.getVictualing()	+ otherAmt;
			netAmount = grossAmt - addCommAmt;

			String date = "";
			PreparedStatement ps2 = connection
					.prepareStatement("select to_char(current_date,'dd/mm/yyyy hh24:mi') ");
			ResultSet rsw = ps2.executeQuery();
			while (rsw.next()) {
				date = rsw.getString(1);
			}
			rsw.close();
			ps2.close();

			int CHARTERSTMTCODE = 0;
			PreparedStatement ps3 = connection
					.prepareStatement(" select coalesce(max(cast(CHARTERSTMTCODE as INT )),'0')+1 from charterhire_statement  ");
			ResultSet rsw1 = ps3.executeQuery();
			while (rsw1.next()) {
				CHARTERSTMTCODE = rsw1.getInt(1);
			}

			String insert = "  insert into CHARTERHIRE_STATEMENT (CHARTERHIRE_CODE ,CHARTERSTMTCODE,"
					+ "CHARTER_FROM_PERIOD ,CHARTER_TO_PERIOD ," + "CHARTER_AMOUNT,COMM_LASH,  "
					+ " OTHER ,GROSS_AMOUNT," + "ADD_COMM ," + "SURVEY ,OFFHIRE_BUNKER," + "MISC_AGENCY ,NET_AMOUNT ,"
					+ "REMITTED_AMOUNT ,OTHERS_USED,VESSEL,SR_NO,Split,days,tab_no,communication,entertainment,lashing, victualing) values " + " (?,?,"
					+ " ? , ? ," + "?,?," + "?,?," + "?,"
					+ "?,?," + "?,?," + "?,?,?,?,?,?,?,?,?,?,?)";

			PreparedStatement pst = connection.prepareStatement(insert);
			pst.setString(1, objCharterHireCalcBean.getCharterHireCode());
			pst.setString(2, String.valueOf(CHARTERSTMTCODE));
			pst.setTimestamp(3, stringToSqlDateTimestamp(objCharterHireCalcBean.getFromDate()));
			pst.setTimestamp(4, stringToSqlDateTimestamp(objCharterHireCalcBean.getFinalToDate()));
			pst.setDouble(5, truncateDecimal(objCharterHireCalcBean.getFinalNetCharterHireAmt()).doubleValue());
			pst.setDouble(6,  truncateDecimal(objCharterHireCalcBean.getCevll()).doubleValue());
			pst.setDouble(7, truncateDecimal(otherAmt).doubleValue());
			pst.setDouble(8, truncateDecimal( grossAmt).doubleValue());
			pst.setDouble(9, truncateDecimal( addCommAmt).doubleValue());
			pst.setString(10, "0");
			pst.setString(11, "0");
			pst.setString(12, "0");
			pst.setDouble(13,truncateDecimal(netAmount).doubleValue());
			pst.setString(14, "0");
			pst.setString(15, InsuranceIdlist.toString().replace("[", "").replace("]", ""));
			System.out.println("*** :" + InsuranceIdlist.toString().replace("[", "").replace("]", ""));
			pst.setString(16, objCharterHireCalcBean.getVessel());
			pst.setInt(17, objCharterHireCalcBean.getSrno());
			if (objCharterHireCalcBean.isCheckflag() == false) {
				if (objCharterHireCalcBean.isFlag() == true) {
					pst.setString(18,   String.valueOf((CHARTERSTMTCODE) - 1)) ;
				} else {
					pst.setString(18,  String.valueOf(CHARTERSTMTCODE));
				}
			} else {
				pst.setString(18, "");
			}
			pst.setInt(19, objCharterHireCalcBean.getDays());
			pst.setString(20, objCharterHireCalcBean.getTabNo());
			pst.setDouble(21, truncateDecimal(objCharterHireCalcBean.getCommunication()).doubleValue());
			pst.setDouble(22, truncateDecimal(objCharterHireCalcBean.getEntertainment()).doubleValue());
			pst.setDouble(23, truncateDecimal(objCharterHireCalcBean.getLashing()).doubleValue());
			pst.setDouble(24,truncateDecimal( objCharterHireCalcBean.getVictualing()).doubleValue());
			// InsuranceIdlist.toString()
			System.out.println(  objCharterHireCalcBean.getCharterHireCode() +" / "+String.valueOf(CHARTERSTMTCODE)+" / "+
			objCharterHireCalcBean.getFromDate() +" / "+objCharterHireCalcBean.getFinalToDate()+" / "+
			objCharterHireCalcBean.getFinalNetCharterHireAmt()+" / "+truncateDecimal(objCharterHireCalcBean.getCevll()).doubleValue()+" / "+
			Double.parseDouble(df.format(otherAmt)) +" / "+	Double.parseDouble(df.format(grossAmt))+" / "+
			Double.parseDouble(df.format(addCommAmt)) +" / "+Double.parseDouble(df.format(netAmount)) +" / "
					);
			int affectedRows = pst.executeUpdate();
			System.out.println(affectedRows + " row(s) affected !!");
			pst.close();


		} catch (Exception e) {
			e.printStackTrace();
		}
	}



	public long DATEDIFF(String date1, String date2) {
		long MILLISECS_PER_DAY = 24 * 60 * 60 * 1000;
		long days = 0l;
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
		Date dateIni = null;
		Date dateFin = null;
		try {
			dateIni = format.parse(date1);
			dateFin = format.parse(date2);
			days = (dateFin.getTime() - dateIni.getTime()) / MILLISECS_PER_DAY;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return days;
	}


	private long   diffMinutes(String date1, String date2) {
		long diffMinutes = 0;
		long minutes= 0;
		SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy hh:mm");
		Date dateIni = null;
		Date dateFin = null;
		try {
			dateIni = format.parse(date1);
			dateFin = format.parse(date2);
			diffMinutes = dateFin.getTime() - dateIni.getTime() ;

			  minutes = TimeUnit.MILLISECONDS.toMinutes(diffMinutes);
		} catch (Exception e) {
			e.printStackTrace();
		}
	    return minutes;
	}

	public static Date addDays(Date date, int days) {
		GregorianCalendar cal = new GregorianCalendar();
		cal.setTime(date);
		cal.add(Calendar.DATE, days);

		return cal.getTime();
	}

	public Date convertStringToDate(String dateString) {
		Date formatteddate = null;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		try {
			System.out.println(dateString);
			formatteddate = formatter.parse(dateString);
			System.out.println(formatteddate);
		} catch (Exception ex) {
			System.out.println(ex);
		}
		return formatteddate;
	}

	private static BigDecimal truncateDecimal(double x ) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(3, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(3, BigDecimal.ROUND_CEILING);
		}
	}

	public static java.sql.Timestamp stringToSqlDateTimestamp(String inputString) {
		java.sql.Timestamp sqlStartTimestamp = null;
		try {
			if (StringUtils.isNotBlank(inputString) ) {
				DateFormat inputFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm");
				Date inputDate = inputFormat.parse(inputString);
				sqlStartTimestamp = new java.sql.Timestamp(inputDate.getTime());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return sqlStartTimestamp;
	}


}
