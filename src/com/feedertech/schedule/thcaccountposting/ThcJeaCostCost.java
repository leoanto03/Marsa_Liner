package com.feedertech.schedule.thcaccountposting;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;


public class ThcJeaCostCost {
	 private static ThcJeaCostCost objThcJeaCostCost = new ThcJeaCostCost();
	  public static final String DEFAULT_ENCODING = "UTF-8";
	    static BASE64Encoder enc = new BASE64Encoder();
	    static BASE64Decoder dec = new BASE64Decoder();

	    public static String base64encode(String text) {
	        try {
	            return enc.encode(text.getBytes(DEFAULT_ENCODING));
	        } catch (UnsupportedEncodingException e) {
	            return null;
	        }
	    }//base64encode

	    public static String base64decode(String text) {
	        try {
	            return new String(dec.decodeBuffer(text), DEFAULT_ENCODING);
	        } catch (IOException e) {
	            return null;
	        }
	    }
	    public void PostCost(String loadingid, String company, Connection connec,String invoiceno,String voyage) {
				try {
					connection = connec;

					PreparedStatement ps = connection
							.prepareStatement("select count(*) countvalue from voyage where   voyage_id in (select voyage_id from loading_summary where loading_id =?) and voyage_id not in (select journal_voyage from JOURNALVOUCHER_dtl where journal_narration like 'System T/S THC cost posting for -'||journal_voyage)");
					ps.setString(1, loadingid);
					ResultSet rs = null;
					rs = ps.executeQuery();
					while (rs.next()) {
						int countvalue = rs.getInt("countvalue");
						if (countvalue > 0) {

							PreparedStatement ps32 = connection
									.prepareStatement("select distinct journal_no,journal_voyage from JOURNALVOUCHER_dtl where journal_narration like 'System T/S THC cost posting for  -"
											+ invoiceno
											+ "-%' and journal_voyage='"+voyage+"' and journal_voyage not in (select journal_voyage from JOURNALVOUCHER_dtl where journal_narration like 'System T/S THC cost posting for -'||journal_voyage) ");// created_date
																																																					// >=to_date('02/2017','mm/YYYY')

						ResultSet	rs1 = ps32.executeQuery();
							while (rs1.next()) {
								String journal_no = rs1.getString("journal_no");
								String voyage_id = rs1.getString("journal_voyage");

								PreparedStatement ps3 = connection
										.prepareStatement("delete from JOURNALVOUCHER_DTL where journal_no='"
												+ journal_no + "'");
								ps3.executeUpdate();
								PreparedStatement ps2 = connection
										.prepareStatement("delete from JOURNALVOUCHER_HDR where journal_no='"
												+ journal_no + "'");
								ps2.executeUpdate();

							}
							ps32.close();
							rs1.close();

							String jvno = generateJournalNumber(company);
							String ref = getRefernceNo(company, jvno);
							PreparedStatement ps1 = connection
									.prepareStatement(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "
											+ " JOURNAL_CREATED_BY, "
											+ " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no) "
											+

											"select ?,invoice_dt,systemnarration,'M001',now(),'"
											+ company
											+ "', ? from (select systemnarration,invoice_dt,loading_no,sum(lcost.debit), sum(lcost.credit),"
											+ "	    lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"
											+ "	     lcost.account_head, lcost.sub_group_code, "
											+ "	    lcost.exchange_rate, lcost.currency from  jv_ts_port_cost_Bk lcost where loading_no =  "
											+ "  ?   group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"
											+ "	     lcost.account_head, lcost.sub_group_code, "
											+ "	    lcost.exchange_rate, lcost.currency,invoice_dt,loading_no,systemnarration) a where loading_no =? limit 1 "

									);
							ps1.setString(1, jvno);
							ps1.setString(2, ref);
							ps1.setString(3, loadingid);
							ps1.setString(4, loadingid);
							ps1.executeUpdate();
							ps1.close();
							PreparedStatement ps2 = connection
									.prepareStatement("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
											+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
											+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO, "
											+ "		 COMPANY,ref_no,port,port_sequence) "
											+ "     SELECT ?,account_head,'USD',1,cast( DEBIT as double precision)*1,cast( CREDIT as double precision)*1,systemnarration, "
											+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
											+ "     cast(DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by voyage_id asc) as rownum,si_company_code,?,port,portseq from "
											+ ""
											+ "  (select systemnarration,loading_no,sum(lcost.debit) debit, sum(lcost.credit) credit, "
											+ " lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id, "
											+ " lcost.account_head, lcost.sub_group_code,port,portseq "
											+ " from  jv_ts_port_cost_Bk lcost where loading_no =?  "
											+

											" group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"
											+ "lcost.account_head, lcost.sub_group_code,loading_no,systemnarration "
											+ " ) jv_ts_port_cost "

									);
							ps2.setString(1, jvno);
							ps2.setString(2, ref);
							ps2.setString(3, loadingid);

							ps2.executeUpdate();
							ps2.close();

						}
					}

				} catch (Exception e) {
					e.printStackTrace();
				}
	}
	    public String generateJournalNumber(String sCompanyCode) {

	    	String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
	    				   sCurrentYear = sCurrentYear.substring(2);
	    				  String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
	    				String AUTO_GEN_PG_JOURNAL_NO_SIN =  "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end JOURNAL_NO  from  ( "
						  				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,9,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";


						  		String AUTO_GEN_PG_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(JOURNAL_NO),7,?)|| "
						  				+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text))>5 then length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text)) else 5 end),'0') END AS JOURNAL_NO "
						  				+ "FROM journalvoucher_hdr where JOURNAL_NO like ?";
	    				  String sLocnName="";
	    				  String journalNo = "";
	    				  try{
	    					  System.out.println(sCompanyCode);
	    					PreparedStatement ps=connection.prepareStatement(GET_LOCATION_WITH_COMPANY_ID);
	    					ps.setString(1,sCompanyCode);
	    					ResultSet rs=ps.executeQuery();
	    					while(rs.next()){
	    						 sLocnName = rs.getString("LOCATION");
	    					}
	    					  sLocnName = sLocnName.substring(0, 2);



	    				  String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";



	    				 
	    					sJVYearWithLike = "MJVTS" + sCurrentYear + "%";
	    					sJVYear = "MJVTS" + sCurrentYear;					 
	    	  				PreparedStatement ps1 = connection
	    	  						.prepareStatement(AUTO_GEN_PG_JOURNAL_NO);
	    	  				 ps1.setString(1,sJVYear);
	    	  				 ps1.setString(2,sJVYear);
	    	  				 ps1.setString(3,sJVYearWithLike);
	    					ResultSet rs1=ps1.executeQuery();
	    					System.out.println(ps1.toString());
	    					while(rs1.next()){
	    						journalNo = rs1.getString("JOURNAL_NO");
	    					}


	    				   

	    				  } catch (Exception e) {
	    					  e.printStackTrace();
	    				  }
	    				  return journalNo;
	    				 }
	    				 public String getRefernceNo(String sCompanyCode, String journalNumber)   {

	    					 String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
	    				   sCurrentYear = sCurrentYear.substring(2);
	    				  String refno = "";
	    				  String GET_OWNERS_COMPANY = "select company_code from owners_company";

	    					String GET_REF_NO_FEEDER = "select replace( 'MJVTS'||"+sCurrentYear+" || to_char(COALESCE(max(substr(REF_NO,8,6))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT"+sCurrentYear+"%'";


	    					String GET_REF_NO_OWNERS ="select replace( 'OJVTS'||"+sCurrentYear+" || to_char( COALESCE(max(substr(REF_NO,8,6))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT"+sCurrentYear+"%'";

	    				  try{
	    					  List<String> lOwnersCompany = new ArrayList<>();
	    				  PreparedStatement ps1=connection.prepareStatement(GET_OWNERS_COMPANY);

	    					ResultSet rs1=ps1.executeQuery();
	    					while(rs1.next()){
	    						  lOwnersCompany.add(rs1.getString("COMPANY_CODE"));
	    					}



	    				  if ("C0001".equalsIgnoreCase(sCompanyCode)) {

	    					  PreparedStatement ps=connection.prepareStatement(GET_REF_NO_FEEDER);

	    						ResultSet rs=ps.executeQuery();
	    						while(rs.next()){
	    							refno =rs.getString("ref");
	    							}

	    				  } else if (lOwnersCompany.contains(sCompanyCode)) {
	    					  PreparedStatement ps=connection.prepareStatement(GET_REF_NO_OWNERS);

	    						ResultSet rs=ps.executeQuery();
	    						while(rs.next()){
	    							refno =rs.getString("ref");
	    						}
	    				  } else {
	    				   refno = journalNumber;
	    				  }
	    				  }catch(Exception e){
	    					  e.printStackTrace();
	    				  }
	    				  return refno;
	    				 }
	    				 private Connection getConnection()   {
	    						Connection conn=null;
	    						try {

	    							conn = DriverManager.getConnection("jdbc:postgresql://80.227.247.14:5441/marsa", "postgres", "Paragon@01");
	    						

	    						 

	    						} catch (Exception e) {
	    							e.printStackTrace();
	    						}
	    						return conn;
	    					}
Connection connection=null;

 
public void gentCYFOCost(String loadingid,String company,Connection connec){
	try{
		connection=	connec;

		PreparedStatement ps=connection.prepareStatement("select count(*) countvalue from voyage where   voyage_id in (select voyage_id from loading_summary where loading_id =?)");
		ps.setString(1, loadingid);
		ResultSet rs=null;
	rs=ps.executeQuery();
	while(rs.next()){
		int countvalue =rs.getInt("countvalue");
		if(countvalue>0){

			String jvno=generateJournalNumber(company);
		 String ref=getRefernceNo(company,jvno);
	PreparedStatement ps1=connection.prepareStatement(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "+
			  " JOURNAL_CREATED_BY, "+
			  " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no) "+

"select ?,invoice_dt,systemnarration,'M001',now(),'"+company+"', ? from (select systemnarration,invoice_dt,loading_no,sum(lcost.debit), sum(lcost.credit),"+
"	    lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
"	     lcost.account_head, lcost.sub_group_code, "+
"	    lcost.exchange_rate, lcost.currency from  jv_ts_port_cost_Bk lcost where loading_no =  "+
"  ?   group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
"	     lcost.account_head, lcost.sub_group_code, "+
"	    lcost.exchange_rate, lcost.currency,invoice_dt,loading_no,systemnarration) a where loading_no =? limit 1 "

			  );
	    ps1.setString(1, jvno);
	 	ps1.setString(2, ref);
	 	ps1.setString(3, loadingid);
	 	ps1.setString(4, loadingid);
	 	ps1.executeUpdate();
		ps1.close();
	 	PreparedStatement ps2=connection.prepareStatement("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
				+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
				+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO, "
				+ "		 COMPANY,ref_no,port,port_sequence) "
				+ "     SELECT ?,account_head,'USD',1,cast( DEBIT as double precision)*1,cast( CREDIT as double precision)*1,systemnarration, "
				+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
				+ "     cast(DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by voyage_id asc) as rownum,si_company_code,?,port,portseq from "
				+ ""
				+ "  (select systemnarration,loading_no,sum(lcost.debit) debit, sum(lcost.credit) credit, "+
" lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id, "+
" lcost.account_head, lcost.sub_group_code,port,portseq "+
" from  jv_ts_port_cost_Bk lcost where loading_no =?  "+

" group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
"lcost.account_head, lcost.sub_group_code,loading_no,systemnarration,port,portseq "+
" ) jv_ts_port_cost "

			  );
	 	ps2.setString(1, jvno);
	 	ps2.setString(2, ref);
	 		ps2.setString(3, loadingid);

	 	ps2.executeUpdate();
	 	ps2.close();

		}
	}

	}catch(Exception e){
		e.printStackTrace();
	}
}

public void generateCost(String loadingid,String company,String invoiceno,Connection connec) throws Exception{
	try{
		connection=	connec;

			PreparedStatement ps=connection.prepareStatement("select count(*) countvalue from  singleinvoice_hdr where invoice_no =? ");//and invoice_dt >=to_date('01/2017','mm/YYYY')
			ps.setString(1, loadingid);
		ResultSet rs=null;
	rs=ps.executeQuery();
	while(rs.next()){
		int countvalue =rs.getInt("countvalue");
		if(countvalue>0){

			ResultSet rs1=null;
			PreparedStatement ps32=connection.prepareStatement("select distinct journal_no,journal_voyage from JOURNALVOUCHER_dtl where journal_narration like 'System T/S THC cost posting for%-"+invoiceno+"-%' and journal_voyage not in (select journal_voyage from JOURNALVOUCHER_dtl where journal_narration like 'System T/S THC cost posting for -'||journal_voyage) ");//created_date >=to_date('02/2017','mm/YYYY')

			rs1=ps32.executeQuery();
			while(rs1.next()){
				String journal_no =rs1.getString("journal_no");
				String voyage_id=rs1.getString("journal_voyage");

					PreparedStatement ps3=connection.prepareStatement("delete from JOURNALVOUCHER_DTL where journal_no='"+journal_no+"'");
					ps3.executeUpdate();
					PreparedStatement ps2=connection.prepareStatement("delete from JOURNALVOUCHER_HDR where journal_no='"+journal_no+"'");
					ps2.executeUpdate();


			}
			ps32.close();
			rs1.close();
			ResultSet rs5=null;
			PreparedStatement ps232=connection.prepareStatement("select distinct loading_no,si_company_code from jv_ts_port_cost_Bk where invoice_no =? and voyage_id not in (select journal_voyage from JOURNALVOUCHER_dtl where journal_narration like 'System T/S THC cost posting for -'||journal_voyage)");//created_date >=to_date('02/2017','mm/YYYY')
			ps232.setString(1, invoiceno);
			rs5=ps232.executeQuery();
			while(rs5.next()){
				loadingid=rs5.getString("loading_no");

				String jvno=generateJournalNumber(rs5.getString("si_company_code"));
				 String ref=getRefernceNo(rs5.getString("si_company_code"),jvno);
	PreparedStatement ps1=connection.prepareStatement(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "+
			  " JOURNAL_CREATED_BY, "+
			  " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no) "+

"select ?,invoice_dt,systemnarration,'M001',now(),'"+rs5.getString("si_company_code")+"', ? from (select loading_no,invoice_dt,systemnarration,sum(lcost.debit), sum(lcost.credit),"+
"	    lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
"	     lcost.account_head, lcost.sub_group_code, "+
"	    lcost.exchange_rate, lcost.currency from  jv_ts_port_cost_Bk lcost where loading_no =  "+
"  ?   group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
"	     lcost.account_head, lcost.sub_group_code, "+
"	    lcost.exchange_rate, lcost.currency,systemnarration,invoice_dt,loading_no) a where loading_no =? limit 1 "

			  );
	    ps1.setString(1, jvno);
	 	ps1.setString(2, ref);
	 	ps1.setString(3, loadingid);
	 	ps1.setString(4, loadingid);
	 	ps1.executeUpdate();
		ps1.close();
	 	PreparedStatement ps2=connection.prepareStatement("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
				+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
				+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO, "
				+ "		 COMPANY,ref_no,port,port_sequence) "
				+ "     SELECT ?,account_head,'USD',1,cast( DEBIT as double precision)*1,cast( CREDIT as double precision)*1,systemnarration, "
				+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
				+ "     cast(DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by voyage_id asc) as rownum,si_company_code,?,port,portseq from "
				+ ""
				+ "  (select loading_no,sum(lcost.debit) debit, sum(lcost.credit) credit, "+
" lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id, "+
" lcost.account_head, lcost.sub_group_code,lcost.systemnarration,port,portseq "+
" from  jv_ts_port_cost_Bk as lcost where loading_no =?  "+

" group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
"lcost.account_head, lcost.sub_group_code,systemnarration,loading_no,port,portseq "+
" ) jv_ts_port_cost "

			  );
	 	ps2.setString(1, jvno);
	 	ps2.setString(2, ref);
	 	ps2.setString(3, loadingid);
	 	ps2.executeUpdate();
	 	ps2.close();


			}
			ps232.close();
		}
	}
//	connection.close();
	}catch(Exception e){
		e.printStackTrace();
		throw e;
	}
}

public void generateCostnew(String loadingid,String company,String invoiceno,Connection connec) throws Exception{
	try{
		connection=	connec;

			PreparedStatement ps=connection.prepareStatement("select count(*) countvalue from  singleinvoice_hdr where invoice_no =? ");//and invoice_dt >=to_date('01/2017','mm/YYYY')
			ps.setString(1, loadingid);
		ResultSet rs=null;
	rs=ps.executeQuery();
	while(rs.next()){
		int countvalue =rs.getInt("countvalue");
		if(countvalue>0){

			
			ResultSet rs5=null;
			PreparedStatement ps232=connection.prepareStatement("select distinct loading_no,si_company_code from jv_ts_port_cost_Bk where invoice_no =? and voyage_id not in (select journal_voyage from JOURNALVOUCHER_dtl where journal_narration like 'System T/S THC cost posting for -'||journal_voyage)");//created_date >=to_date('02/2017','mm/YYYY')
			ps232.setString(1, invoiceno);
			rs5=ps232.executeQuery();
			while(rs5.next()){
				
				ResultSet rs1=null;
				PreparedStatement ps32=connection.prepareStatement("select distinct journal_no,journal_voyage from JOURNALVOUCHER_dtl where journal_voyage=? and journal_narration like 'System T/S THC cost posting for%-"+invoiceno+"-%' and journal_voyage not in (select journal_voyage from JOURNALVOUCHER_dtl where journal_narration like 'System T/S THC cost posting for -'||journal_voyage) ");//created_date >=to_date('02/2017','mm/YYYY')

				rs1=ps32.executeQuery();
				while(rs1.next()){
					String journal_no =rs1.getString("journal_no");
					String voyage_id=rs1.getString("journal_voyage");

						PreparedStatement ps3=connection.prepareStatement("delete from JOURNALVOUCHER_DTL where journal_no='"+journal_no+"'");
						ps3.executeUpdate();
						PreparedStatement ps2=connection.prepareStatement("delete from JOURNALVOUCHER_HDR where journal_no='"+journal_no+"'");
						ps2.executeUpdate();


				}
				ps32.close();
				rs1.close();
				
				
				loadingid=rs5.getString("loading_no");

				String jvno=generateJournalNumber(rs5.getString("si_company_code"));
				 String ref=getRefernceNo(rs5.getString("si_company_code"),jvno);
	PreparedStatement ps1=connection.prepareStatement(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "+
			  " JOURNAL_CREATED_BY, "+
			  " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no) "+

"select ?,invoice_dt,systemnarration,'M001',now(),'"+rs5.getString("si_company_code")+"', ? from (select loading_no,invoice_dt,systemnarration,sum(lcost.debit), sum(lcost.credit),"+
"	    lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
"	     lcost.account_head, lcost.sub_group_code, "+
"	    lcost.exchange_rate, lcost.currency from  jv_ts_port_cost_Bk lcost where loading_no =  "+
"  ?   group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
"	     lcost.account_head, lcost.sub_group_code, "+
"	    lcost.exchange_rate, lcost.currency,systemnarration,invoice_dt,loading_no) a where loading_no =? limit 1 "

			  );
	    ps1.setString(1, jvno);
	 	ps1.setString(2, ref);
	 	ps1.setString(3, loadingid);
	 	ps1.setString(4, loadingid);
	 	ps1.executeUpdate();
		ps1.close();
	 	PreparedStatement ps2=connection.prepareStatement("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
				+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
				+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO, "
				+ "		 COMPANY,ref_no,port,port_sequence) "
				+ "     SELECT ?,account_head,'USD',1,cast( DEBIT as double precision)*1,cast( CREDIT as double precision)*1,systemnarration, "
				+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
				+ "     cast(DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by voyage_id asc) as rownum,si_company_code,?,port,portseq from "
				+ ""
				+ "  (select loading_no,sum(lcost.debit) debit, sum(lcost.credit) credit, "+
" lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id, "+
" lcost.account_head, lcost.sub_group_code,lcost.systemnarration,port,portseq "+
" from  jv_ts_port_cost_Bk as lcost where loading_no =?  "+

" group by  lcost.si_company_code, lcost.voyage_id, lcost.vessel_id, lcost.sector_id,"+
"lcost.account_head, lcost.sub_group_code,systemnarration,loading_no,port,portseq "+
" ) jv_ts_port_cost "

			  );
	 	ps2.setString(1, jvno);
	 	ps2.setString(2, ref);
	 	ps2.setString(3, loadingid);
	 	ps2.executeUpdate();
	 	ps2.close();


			}
			ps232.close();
		}
	}
//	connection.close();
	}catch(Exception e){
		e.printStackTrace();
		throw e;
	}
}
public void dropquery(){
	try{

	connection=	objThcJeaCostCost.getConnection();

	    	String sql = "DROP TABLE jv_ts_port_cost_Bk ";
	PreparedStatement ps=connection.prepareStatement(sql);
	ps.executeUpdate();
	ps.close();
	connection.close();
	}catch(Exception e){
		e.printStackTrace();
	}
}

public void insertquery(){
	try{

	connection=	objThcJeaCostCost.getConnection();
	String sql = "CREATE TABLE jv_ts_port_cost_Bk AS "
			+ "select * from jv_ts_port_cost";
	PreparedStatement ps=connection.prepareStatement(sql);
	ps.executeUpdate();
	ps.close();
	connection.close();
	}catch(Exception e){
e.printStackTrace();
	}
}

}
