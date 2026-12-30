package com.feedertech.mis.stackrebill;

public class StackRebillQueryUtil {

	public static final String INSERT = "insert into stack_usage_remarks(sur_stack_usage_id,sur_remarks) values(?,?)";
	public static String onloadlist="  select * from vw_stack_rebill_summary where 1=1 ";
			public static String pendinglist="select * from vw_stack_rebill_summary where diff20!=0  or diff40!=0";
      }
