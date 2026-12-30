package com.feedertech.finance.tracking;


import java.util.List;

public interface ListService {
	List<ListBean> getList(ListBean invoicelist) throws Exception;
	
	List<ListBean> gllist(ListBean invoicelist) throws Exception;
	
	List<ListBean> gllist1(ListBean invoicelist) throws Exception;


}
