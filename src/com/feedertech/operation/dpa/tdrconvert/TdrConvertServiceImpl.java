package com.feedertech.operation.dpa.tdrconvert;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class TdrConvertServiceImpl implements TdrConvertService {
	@Autowired
	TdrConvertDAO objTdrConvertDAO;

	@Override
	public List<TdrConvertResultBean> getPortMsgData(TdrConvertBean bean) {
		return objTdrConvertDAO.getPortMsgData(bean);
	}

	@Override
	public String convertToSlot(TdrConvertBean bean) {
		return objTdrConvertDAO.convertToSlot(bean);
	}

	@Override
	public String convertToTdr(List<TdrConvertBean> list) {
		return objTdrConvertDAO.convertToTdr(list);
	}
}
