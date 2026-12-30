package com.feedertech.schedule.thcaccountposting;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.sun.messaging.jmq.util.BASE64Decoder;
import com.sun.messaging.jmq.util.BASE64Encoder;


public class Schedulebackuptables {

    public static final String DEFAULT_ENCODING = "UTF-8";
	  static BASE64Encoder enc = new BASE64Encoder();
	    static BASE64Decoder dec = new BASE64Decoder();
	Connection connection =null;

	    private static Schedulebackuptables obj= new Schedulebackuptables();
		public static void main(String [] a){
			try {

 

				obj.dropquery();
				obj.insertquery();

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	  public void dropquery(){

		  try{
				connection=	obj.getConnection();
			    	String sql = "DROP TABLE leg_wise_revenue_tbl ";
			    	PreparedStatement ps=connection.prepareStatement(sql);
			    	ps.executeUpdate();
			    	ps.close();
			    	connection.close();
			}catch(Exception e){
			    		e.printStackTrace();
			    	}

	try{
		connection=	obj.getConnection();
	    	String sql = "DROP TABLE trans_posting_with_thcphc_old_Bk ";
	    	PreparedStatement ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    	connection.close();
	}catch(Exception e){
	    		e.printStackTrace();
	    	}
	    		try{
					connection=	obj.getConnection();
        String   sql = "DROP TABLE jv_ts_port_cost_Bk ";
 		PreparedStatement	ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    	connection.close();
	}catch(Exception e){
	    		e.printStackTrace();
	    	}
	    		try{
					connection=	obj.getConnection();
	    	String sql = "DROP TABLE trans_posting_cyfo_Bk ";
	    	PreparedStatement ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    	connection.close();
	}catch(Exception e){
	    		e.printStackTrace();
	    	}
	    		try{
					connection=	obj.getConnection();
	     String   sql = "DROP TABLE tbl_trans_revenue_cost ";
		PreparedStatement	ps=connection.prepareStatement(sql);
			ps.executeUpdate();
	    	ps.close();
connection.close();
	}catch(Exception e){
	    		e.printStackTrace();
	    	}

	    	try{
				connection=	obj.getConnection();
				     String   sql = "DROP TABLE trans_freight_account_leg ";
					PreparedStatement	ps=connection.prepareStatement(sql);
						ps.executeUpdate();
				    	ps.close();
connection.close();
				}catch(Exception e){
				    		e.printStackTrace();
	    	}
	    	try{
				connection=	obj.getConnection();
							     String   sql = "DROP TABLE trans_freight_account ";
								PreparedStatement	ps=connection.prepareStatement(sql);
									ps.executeUpdate();
							    	ps.close();
connection.close();
							}catch(Exception e){
							    		e.printStackTrace();
	    	}


	    	try{
							connection=	obj.getConnection();
										     String   sql = "DELETE FROM sum_wpr_provisions ";
											PreparedStatement	ps=connection.prepareStatement(sql);
												ps.executeUpdate();
										    	ps.close();
			connection.close();
										}catch(Exception e){
										    		e.printStackTrace();
	    	}


	    }


	  public void insertquery(){



	    		try{
connection=	obj.getConnection();
	    	String sql = "CREATE TABLE trans_posting_with_thcphc_old_Bk AS "
	    			+ "select * from trans_posting_with_thcphc_old  ";//where si_company_code='C0001'  and invoice_dt::date >(select COALESCE(max(todate::date),to_date('31/12/2017','dd/mm/YYYY'))  from closing_account where company_code='C0001' and todate is not null)
	    	PreparedStatement ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    	
	    	sql = "insert into  trans_posting_with_thcphc_old_Bk  "
	    			+ "select * from trans_posting_with_thcphc_old  where si_company_code='C0003'  and invoice_dt::date >(select COALESCE(max(todate::date),to_date('31/12/2017','dd/mm/YYYY'))   from closing_account where company_code='C0003' and todate is not null)";
	    	 ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    		connection.close();
}catch(Exception e){
	    		e.printStackTrace();
	    	}
	    		try{
	    	    	connection=	obj.getConnection();
	    	    	String sql = "CREATE TABLE leg_wise_revenue_tbl AS "
	    	    			+ "select * from leg_wise_revenue  ";
	    	    	PreparedStatement ps=connection.prepareStatement(sql);
	    	    	ps.executeUpdate();
	    	    	ps.close();
	    	    	
	    	     
	    	    		connection.close();
	    }catch(Exception e){
	    	    		e.printStackTrace();
	    	    	}

	try{
	    	connection=	obj.getConnection();
	    	String sql = "CREATE TABLE jv_ts_port_cost_Bk AS "
	    			+ "select * from jv_ts_port_cost  ";
	    	PreparedStatement ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    	
	    	/* sql = "insert into jv_ts_port_cost_Bk  "
		    			+ "select * from jv_ts_port_cost  where si_company_code='C0003'  and invoice_dt::date  >(select max(todate::date)  from closing_account where company_code='C0003' and todate is not null)";
		    	  ps=connection.prepareStatement(sql);
		    	ps.executeUpdate();
		    	ps.close();*/
	    		connection.close();
}catch(Exception e){
	    		e.printStackTrace();
	    	}
	    		try{
					connection=	obj.getConnection();
	    	String sql = "CREATE TABLE trans_posting_cyfo_Bk AS "
	    			+ "select * from trans_posting_cyfo  ";  //where si_company_code='C0001'  and invoice_dt::date >(select COALESCE(max(todate::date),to_date('31/12/2017','dd/mm/YYYY')) from closing_account where company_code='C0001' and todate is not null)
	    	PreparedStatement ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    	
	    	sql = "insert into trans_posting_cyfo_Bk  "
	    			+ "select * from trans_posting_cyfo  where si_company_code='C0003'  and invoice_dt::date >(select COALESCE(max(todate::date),to_date('31/12/2017','dd/mm/YYYY'))   from closing_account where company_code='C0003' and todate is not null)";
	    	  ps=connection.prepareStatement(sql);
	    	ps.executeUpdate();
	    	ps.close();
	    		connection.close();
}catch(Exception e){
	    		e.printStackTrace();
	    	}
	    		try{
					connection=	obj.getConnection();
	    	String sql = "create table tbl_trans_revenue_cost AS "
				    			+ "select loading_id,thcrev,cmbcost,jeacost from trans_revenue_cost_jv_new_may06";
				 PreparedStatement	 ps=connection.prepareStatement(sql);
				    	ps.executeUpdate();
	    	ps.close();
	    		connection.close();
}catch(Exception e){
	    		e.printStackTrace();
	    	}

	    	try{
				connection=	obj.getConnection();
				    	String sql = "create table trans_freight_account_leg as "
+ " select sum(case when flag::int =1 then debit::numeric +credit::numeric else '0' end) firstleg , "
+ " sum(case when flag::int =2 then debit::numeric +credit::numeric else '0' end) secleg, "
+ " sum(case when flag::int >=2 then debit::numeric +credit::numeric else '0' end)   amount, "
+ " invoice_no,loading_no from trans_posting_with_thcphc_old  where (account_head='40000025' "
+ "or account_head in (select sur_no from surcharge_master where sur_code in "
+ "('SC0008'::character varying::text, 'SC0009'::character varying::text, 'SC0010'::character varying::text, 'SC0011'::character varying::text,'SC0059'::character varying::text,"
+ "'SC0014'::character varying::text, 'SC0018'::character varying::text, 'SC0019'::character varying::text, "
+ "'SC0022'::character varying::text, 'SC0029'::character varying::text, 'SC0030'::character varying::text, "
+ "'SC0031'::character varying::text, 'SC0012'::character varying::text,'SC0046','SC0045','SC0022','SC0034')  and sur_no<>'40010010' )) group by invoice_no,loading_no";
							 PreparedStatement	 ps=connection.prepareStatement(sql);
							    	ps.executeUpdate();
				    	ps.close();
				    		connection.close();
			}catch(Exception e){
				    		e.printStackTrace();
	    	}

	    		try{
					connection=	obj.getConnection();
			    	String sql ="create table  trans_freight_account  as "
+ "with cyfotsp as ( "
+ "select null_or_empty(sum(debit::numeric +credit::numeric),0.0) freightinvoi,loading_no,invoice_no from trans_posting_cyfo  where account_head in ('20050006','40010010') and flag::int=1 group by loading_no,invoice_no   "
+ "),trans_tsp as ( "
+ "select null_or_empty(sum(debit::numeric +credit::numeric),0.0) freightinvoi,loading_no,invoice_no from trans_posting_with_thcphc_old  where account_head in ('20050006','40010010') and flag::int=1 and invoice_no not in(select invoice_no from cyfotsp) group by loading_no,invoice_no "
+ "),final as ( "
+ "select * from cyfotsp where freightinvoi >0 union select * from trans_tsp where freightinvoi>0 "
+ ") select * from final";
//					String sql ="create table  trans_freight_account  as "
//+ "select sum(debit::numeric +credit::numeric) freightinvoi,loading_no,invoice_no from trans_posting_cyfo "
//+ "where account_head in ('20050006','40010010') and flag::int=1 group by loading_no,invoice_no having coalesce(abs(sum(debit::numeric +credit::numeric)),0) > 0 "
//+ "union "
//+ "select sum(debit::numeric +credit::numeric) freightinvoi,loading_no,invoice_no from trans_posting_with_thcphc_old "
//+ "where account_head in ('20050006','40010010') and flag::int=1  group by loading_no,invoice_no having coalesce(abs(sum(debit::numeric +credit::numeric)),0) > 0 ";
										 PreparedStatement	 ps=connection.prepareStatement(sql);
										    	ps.executeUpdate();
							    	ps.close();
							    		connection.close();
						}catch(Exception e){
							    		e.printStackTrace();
	    	}

try{
					connection=	obj.getConnection();
	    	String sql = "insert into  sum_wpr_provisions   "
				    			+ "select * from vw_wpr_provisions ";
				 PreparedStatement	 ps=connection.prepareStatement(sql);
				    	ps.executeUpdate();
	    	ps.close();
	    		connection.close();
}catch(Exception e){
	    		e.printStackTrace();
	    	}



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
	    }//base64decode
}
