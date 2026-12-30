package com.feedertech.finance.stackdischarge;
import java.util.List;
public interface StackDischargeService {
	public List<StackDischargeBean> SearchList(StackDischargeBean bean)  throws Exception;
	public List<StackDischargeBean> List()  throws Exception;

}
