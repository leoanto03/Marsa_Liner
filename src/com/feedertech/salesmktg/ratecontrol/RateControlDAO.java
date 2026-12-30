package com.feedertech.salesmktg.ratecontrol;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface RateControlDAO {

	public List<RateControlBean> getRateControlList(int limit, int offset) throws Exception;

	public List<RateControlBean> getContainerTypeList() throws Exception;

	public boolean addRateControl(RateControlBean objRateControlBean) throws Exception;

	public RateControlBean getRateControlEditList(String rateControlCode) throws Exception;

	public boolean deleteRateControl(String rCode) throws Exception;

	public boolean updateRateControl(RateControlBean objRateControlBean) throws Exception;

	public boolean savePayerDetail(RateControlBean objRateControlBean,String mlocode) throws Exception;


	public int checkRateControl(RateControlBean ibean);
	
	public List getPort() throws CustomException;
	
	public List<RateControlBean> getRateControlValidList(int limit, int offset) throws Exception;

	public RateControlResultBean selectExtend(RateControlBean bean);

	public RateControlResultBean extendRate(RateControlResultBean bean);

}
