package com.feedertech.schedule.thcaccountposting;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import com.feedertech.common.util.ConfigurationProps;
public class TransJvPostingCYFO {
 

	   Connection connection=null;
	    private static TransJvPostingCYFO objTransJVPOSTING = new TransJvPostingCYFO();
		public static void main(String [] a){
			try {
 

				objTransJVPOSTING.getInvoiceRemainingDetails();


			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		 public String generateJournalNumber(String sCompanyCode) {
 	String sCurrentYear = String.valueOf(Calendar.getInstance().get(
   				Calendar.YEAR));
   		sCurrentYear = sCurrentYear.substring(2);
   		String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
   		String AUTO_GEN_PG_JOURNAL_NO_SIN =  "select  case when maxdata is null or maxdata ='0' or maxdata='' then  ? else ?||  maxdata::int+1 end  JOURNAL_NO  from  ( "
   				+ "select null_or_empty(max(lpad(SUBSTRING(JOURNAL_NO,8,length(JOURNAL_NO)),5,'0')),0) maxdata  from JOURNALVOUCHER_DTL where JOURNAL_NO like ?)a";


   		String AUTO_GEN_PG_JOURNAL_NO ="SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ?||'00001' ELSE rpad(MAX(JOURNAL_NO),6,?)|| "
  				+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text),(case when length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text))>5 then length(cast(cast((SUBSTRING(MAX(JOURNAL_NO),7)) as int)+1 as text)) else 5 end),'0') END AS JOURNAL_NO "
  				+ "FROM journalvoucher_hdr where JOURNAL_NO like ?";
   		String sLocnName = "";
   		String journalNo = "";
   		try {
   			System.out.println(sCompanyCode);
   			PreparedStatement ps = connection
   					.prepareStatement(GET_LOCATION_WITH_COMPANY_ID);
   			ps.setString(1, sCompanyCode);
   			ResultSet rs = ps.executeQuery();
   			while (rs.next()) {
   				sLocnName = rs.getString("LOCATION");
   			}
   			sLocnName = sLocnName.substring(0, 2);

   			String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";

   			 
  				sJVYearWithLike = "MJVT" + sCurrentYear + "%";
				sJVYear = "MJVT" + sCurrentYear;					 
  				PreparedStatement ps1 = connection
  						.prepareStatement(AUTO_GEN_PG_JOURNAL_NO);
  				 ps1.setString(1,sJVYear);
  				 ps1.setString(2,sJVYear);
  				 ps1.setString(3,sJVYearWithLike);
  				ResultSet rs1 = ps1.executeQuery();
  				System.out.println(ps1.toString());
  				while (rs1.next()) {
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

				String GET_REF_NO_FEEDER = "select replace( 'MJVT'||"+sCurrentYear+" || to_char(COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT"+sCurrentYear+"%'";


				String GET_REF_NO_OWNERS ="select replace( 'OJVT'||"+sCurrentYear+" || to_char( COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT"+sCurrentYear+"%'";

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

		public void getInvoiceRemainingDetails(){

			try{
				connection=	objTransJVPOSTING.getConnection();
				System.out.println(connection);


				ResultSet rs=null;
				PreparedStatement ps=connection.prepareStatement("select  distinct loading_no,si_company_code from trans_posting_cyfo_Bk where  invoice_dt::date>(now()-interval '6 month')::date and invoice_no not in  (select substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1)    from journalvoucher_dtl  where sub_group_code   not in('2008') and journal_no like '%JVT%' and journal_no not like '%JVTS%' and substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1) in (select invoice_no from trans_posting_cyfo_Bk))  ");
				rs=ps.executeQuery();
				while(rs.next()){
					String si_company_code=rs.getString("si_company_code");
					String jvno=generateJournalNumber(rs.getString("si_company_code"));
					String ref=getRefernceNo(rs.getString("si_company_code"),jvno);
					System.out.println(jvno);
					String loadingid=rs.getString("loading_no");

					PreparedStatement ps1=connection.prepareStatement(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "+
							  " JOURNAL_CREATED_BY, "+
							  " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no) "+
							  " select ?,invoice_dt,systemnarration,'M001',now(),si_company_code,? from trans_posting_cyfo_Bk  where loading_no=? limit 1   "
							  );
					ps1.setString(1, jvno);
					ps1.setString(2, ref);
					ps1.setString(3, loadingid);


					ps1.executeUpdate();
					ps1.close();

					PreparedStatement ps2=connection.prepareStatement("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
							+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
							+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE, "
							+ "		 COMPANY,ref_no,port,pod) "
							+ "     SELECT ?,account_head,currency,EXCHANGE_RATE,cast( DEBIT as double precision)*EXCHANGE_RATE,cast( CREDIT as double precision)*EXCHANGE_RATE,systemnarration, "
							+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
							+ "     cast( DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by loading_no asc) as rownum,customer,si_company_code,?,curpol,curpod from trans_posting_cyfo_Bk where loading_no=?"
							  );
					ps2.setString(1, jvno);//trans_posting_with_thcphc
					ps2.setString(2, ref);
					ps2.setString(3, loadingid);

					ps2.executeUpdate();

					ps2.close();
					ThcJeaCostCost obj=new ThcJeaCostCost();
					//obj.gentCYFOCost(loadingid, si_company_code,connection);


				}
				ps.close();
				connection.setAutoCommit(true);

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
				  // conn = DriverManager.getConnection("jdbc:postgresql://213.42.28.68:5432/gfs_db", "postgres","Paragon@02");

			} catch (Exception e) {
				e.printStackTrace();
			}
			return conn;
		}

		public void dropquery(){
	    	try{

	    	connection=	objTransJVPOSTING.getConnection();

	    	String sql = "DROP TABLE trans_posting_cyfo_Bk ";
	    	PreparedStatement ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    	connection.setAutoCommit(true);
	    	connection.close();

	    	}catch(Exception e){
e.printStackTrace();
	    	}
	    }
	    public void insertquery(){
	    	try{

	    	connection=	objTransJVPOSTING.getConnection();
	    	String sql = "CREATE TABLE trans_posting_cyfo_Bk AS "
	    			+ "select * from trans_posting_cyfo";
	    	PreparedStatement ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    	connection.setAutoCommit(true);
	    	connection.close();

	    	}catch(Exception e){
	    		e.printStackTrace();
	    	}
	    }


}
