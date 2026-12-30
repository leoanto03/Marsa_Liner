package com.feedertech.finance.stackdischarge;
import java.util.List;
public interface StackDischargeDAO {
	
	public List<StackDischargeBean> List()  throws Exception;

	public List<StackDischargeBean> SearchList(StackDischargeBean bean)  throws Exception;
}
