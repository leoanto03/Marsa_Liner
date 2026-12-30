package com.feedertech.mis.vesselFinDetail;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface VslFinDAO {
	public List<VslFinBean> getList(VslFinBean list) throws CustomException;

	public VslFinResultBean insertData(VslFinResultBean rsBean) throws Exception;

	public VslFinResultBean delete(String uId);

	public VslFinResultBean edit(String uId);
}
