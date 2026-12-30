package com.feedertech.operations.transhipment.aqabatariff;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class AqabaTariffServiceImpl implements AqabaTariffService {

	@Autowired
	AqabaTariffDAO AqabaTariffDAO;
	
	@Override
	public boolean add(AqabaTariffBean objAqabaTariffBean) throws CustomException {
		return AqabaTariffDAO.add(objAqabaTariffBean);
	}

	@Override
	public AqabaTariffBean getTaxEditList(String rateControlCode) {
		return AqabaTariffDAO.getTaxEditList(rateControlCode);
	}

	@Override
	public List<AqabaTariffBean> getList(int limit, int offset) {
		return AqabaTariffDAO.getList(limit, offset);
	}

	@Override
	public boolean update(AqabaTariffBean objAqabaTariffBean) {
		return AqabaTariffDAO.update(objAqabaTariffBean);
	}

	@Override
	public boolean delete(String rCode) {
		return AqabaTariffDAO.delete(rCode);
	}

	@Override
	public List getContainerTypeList() throws Exception {
		return AqabaTariffDAO.getContainerTypeList();
	}

}
