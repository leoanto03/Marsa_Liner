
package com.feedertech.Schedulers;


import java.net.DatagramSocket;
import java.net.InetAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.scheduler.SchedulerQueryUtil;

@Component("weeklyperform")
public class weeklyperform  {
	
	@Autowired
	SchedularSummary schedularSummary;
	
	private static String scheduleId;
	@Value("${scheduler.weeklyperform}")
	public void setScheduleId(String val) {
		weeklyperform.scheduleId = val;
	}
	
	 public static final String DEFAULT_ENCODING = "UTF-8";
	Connection connection =null;

	    private static weeklyperform obj= new weeklyperform();
		 public ResultSet selectquery(ResultSet rs1){
			  try{
				  String queries = null;
				  Statement st1 = null;
				  Connection conn=null;
				  String url = "jdbc:postgresql://91.75.72.212:5432/NASIR_TEST";
					Properties props = new Properties();
					props.setProperty("user", "postgres");
					props.setProperty("password", "IWS@Paragon$321");
					conn = DriverManager.getConnection(url, props);
					st1 = conn.createStatement();
				  queries   = "select * from weekperform";
				  rs1=st1.executeQuery(queries);
				  conn.close();
				}catch(Exception e){
				    		e.printStackTrace();
				    	}
			return rs1;
		 }
		 public void deletequery(){
			 
			  try{
					connection=	obj.getConnection();
				    	String sql = "delete from weekperform";
				    	PreparedStatement ps=connection.prepareStatement(sql);
				    	ps.executeUpdate();
				    	ps.close();
				    	connection.close();
				}catch(Exception e){
				    		e.printStackTrace();
				    	}
		 }
		 private Connection getConnection()   {
			    String db = ConfigurationProps.DBConnection;
			    String user = ConfigurationProps.DBuserName;
			    String password = ConfigurationProps.DBpassword;
				 Connection conn=null;
				try {
					 conn = DriverManager.getConnection(db,user,password);
				} catch (Exception e) {
					e.printStackTrace();
				}
				return conn;
			}
		 
		 //scedulers start
		 public void insertintogfs(){
				try{
					DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
					Date sdate = new Date();
					System.out.println(dateFormat.format(sdate));
					ResultSet rs = null;
					weeklyperform sche=new weeklyperform();
					rs=sche.selectquery(rs);
					 String queries = null;
					  String schedularSeqId = null;
					  connection=	obj.getConnection();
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
						psl.setString(2, "weeklyperform scheduler start");
						psl.setString(3, schedularSeqId);
						psl.setString(4, ip);
						psl.execute();
						sche.deletequery();

					  queries   = "insert into weekperform(SECTOR_ID,vessel_name,VOYAGE_ID,PORT_ROTATION,COMPLETION_DATE,LUBECK,PAP,total_teus,PROFORMA,PERFORMED,REVENUE,COST,provisional_revenue,provisional_cost,total_revenue,total_cost,profit_loss,"
								+ "review_remarks,ops_remarks,final_remarks,EB,WB,NB,SB,week,year,voyage_type,eb_w,wb_w,nb_w,sb_w)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
					  
					  while (rs.next()) {
						  PreparedStatement pstinsert = connection.prepareStatement(queries);
						  pstinsert.setString(1, rs.getString("SECTOR_ID"));
							pstinsert.setString(2, rs.getString("vessel_name"));
							pstinsert.setString(3, rs.getString("VOYAGE_ID"));
							pstinsert.setString(4, rs.getString("PORT_ROTATION"));
							pstinsert.setString(5, rs.getString("COMPLETION_DATE"));
							pstinsert.setInt(6, rs.getInt("LUBECK"));
							pstinsert.setString(7, rs.getString("PAP"));
							pstinsert.setInt(8, rs.getInt("total_teus"));
							pstinsert.setDouble(9, rs.getDouble("PROFORMA"));
							pstinsert.setDouble(10, rs.getDouble("PERFORMED"));
							pstinsert.setDouble(11, rs.getDouble("REVENUE"));
							pstinsert.setDouble(12, rs.getDouble("COST"));
							pstinsert.setDouble(13, rs.getDouble("provisional_revenue"));
							pstinsert.setDouble(14, rs.getDouble("provisional_cost"));
							pstinsert.setDouble(15, rs.getDouble("total_revenue"));
							pstinsert.setDouble(16, rs.getDouble("total_cost"));
							pstinsert.setString(17, rs.getString("profit_loss"));
							pstinsert.setString(18, rs.getString("review_remarks"));
							pstinsert.setString(19, rs.getString("ops_remarks"));
							pstinsert.setString(20, rs.getString("final_remarks"));
							pstinsert.setString(21, rs.getString("EB"));
							pstinsert.setString(22, rs.getString("WB"));
							pstinsert.setString(23, rs.getString("NB"));
							pstinsert.setString(24, rs.getString("SB"));
							pstinsert.setString(25, rs.getString("week"));
							pstinsert.setString(26, rs.getString("year"));
							pstinsert.setString(27, rs.getString("voyage_type"));
							pstinsert.setString(28, rs.getString("eb_w"));
							pstinsert.setString(29, rs.getString("wb_w"));
							pstinsert.setString(30, rs.getString("nb_w"));
							pstinsert.setString(31, rs.getString("sb_w"));
							pstinsert.execute();
							pstinsert.close();
					  }
					  rs.close();
					  
						 psl=connection.prepareStatement(SchedulerQueryUtil.log_update);
							psl.setString(1, scheduleId);
							psl.setString(2, "weeklyperform scheduler end");
							psl.setString(3, schedularSeqId);
							psl.setString(4, ip);
							psl.execute();
							
							psl=connection.prepareStatement(SchedulerQueryUtil.manual_update_test);
							psl.setString(1, scheduleId);
							psl.execute();
							connection.close();
							String msg ="Success";
							schedularSummary.updateErrorMsg(scheduleId, schedularSeqId,msg );

				}catch(Exception e){
					System.out.println("ERROR");
					e.printStackTrace();
				}finally{
					try {
						connection.close();
					} catch (SQLException e) {
						e.printStackTrace();
					}
				}
				System.out.println("COMPLETED");
			}
		 
}


