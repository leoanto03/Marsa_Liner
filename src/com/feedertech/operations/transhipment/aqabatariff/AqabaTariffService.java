package com.feedertech.operations.transhipment.aqabatariff;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface AqabaTariffService {

	boolean add(AqabaTariffBean objAqabaTariffBean) throws CustomException;

	AqabaTariffBean getTaxEditList(String rateControlCode);

	List<AqabaTariffBean> getList(int limit, int offset);

	boolean update(AqabaTariffBean objAqabaTariffBean);

	boolean delete(String rCode);

	List getContainerTypeList() throws Exception;

}
