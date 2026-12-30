package com.feedertech.master.thcatuqr;

import java.util.List;
import java.util.Map;

public interface ThcAtUqrDAO {

	List<ThcAtUqrBean> viewData(int limit, int offset) throws Exception;

	public boolean add(ThcAtUqrBean objThcAtUqrBean, String userId) throws Exception; 
 
	boolean update(ThcAtUqrBean bean, String userId);
	public List<ThcAtUqrBean> SearchList(ThcAtUqrBean bean)  throws Exception;
	public List<ThcAtUqrBean> List(ThcAtUqrBean bean)  throws Exception;
	
	public List<ThcAtUqrBean> ListContainer(ThcAtUqrBean bean)  throws Exception;

	public List<ThcAtUqrBean> ListContainerNew(ThcAtUqrBean bean)  throws Exception;

	boolean delete(String id);
	
	public List<Map<String, Object>> getvoyagePort(String voyage);
	
	public List<Map<String, Object>> getThcCost(String portseq,String voyage,String port);
	
	public List<Map<String, Object>> getThcPortCost(String portseq,String voyage,String port);
	
	public List<List<Map<String, Object>>> getSlotCost(String voyage);

	 public ThcAtUqrResultBean getcheck(String voyage);

	public ThcAtUqrResultBean getcheck1(String voyage);

	public ThcAtUqrResultBean getcheck2(String voyage);


	public ThcAtUqrResultBean getchecking1(List<ThcAtUqrBean> bean);

	public ThcAtUqrResultBean getchecking(List<ThcAtUqrBean> bean);

	public java.util.List<ThcAtUqrBean> getThcPortCost1(String portseq, String voyage, String port);

	public java.util.List<ThcAtUqrBean>  getThcCost1(String portseq, String voyage, String port);

	public java.util.List<ThcAtUqrBean> getvoyagePort1(String voyage);

	ThcAtUqrResultBean getDA(String accountCode,String voyage, String vessel, String port, String portSeq);

	public List<Map<String, Object>> getThcCostTWF(String portseq,String voyage,String port);

	public List<Map<String, Object>> getThcPortCostTWF(String portseq,String voyage,String port);

	public List<List<Map<String, Object>>> getwightOverTues(String voyage);


}
