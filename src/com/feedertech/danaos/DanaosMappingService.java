package com.feedertech.danaos;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface DanaosMappingService {

	DanaosMappingResultBean getIwsAcHead();

	DanaosMappingResultBean getDanoasAcHead();

	DanaosMappingResultBean getIWSSupplier();

	DanaosMappingResultBean getDanaosSupplier();

	boolean addSimaAccMapping(DanaosMappingBean objDanaosMappingBean);

	boolean addSimaSupplierMapping(DanaosMappingBean objDanaosMappingBean);

	List<DanaosMappingBean> getAccMappingList(int limit, int offset) throws CustomException;

	List<DanaosMappingBean> getSupplierMappingList(int limit, int offset) throws CustomException;

}
