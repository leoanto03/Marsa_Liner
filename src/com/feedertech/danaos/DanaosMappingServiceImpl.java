package com.feedertech.danaos;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class DanaosMappingServiceImpl implements DanaosMappingService {

	@Autowired
	DanaosMappingDAO objDanaosMappingDAO;

	@Override
	public DanaosMappingResultBean getIwsAcHead() {
		// TODO Auto-generated method stub
		return objDanaosMappingDAO.getIwsAcHead();
	}

	@Override
	public DanaosMappingResultBean getDanoasAcHead() {
		// TODO Auto-generated method stub
		return objDanaosMappingDAO.getDanoasAcHead();
	}

	@Override
	public DanaosMappingResultBean getIWSSupplier() {
		// TODO Auto-generated method stub
		return objDanaosMappingDAO.getIWSSupplier();
	}

	@Override
	public DanaosMappingResultBean getDanaosSupplier() {
		// TODO Auto-generated method stub
		return objDanaosMappingDAO.getDanaosSupplier();
	}

	@Override
	public boolean addSimaAccMapping(DanaosMappingBean objDanaosMappingBean) {
		// TODO Auto-generated method stub
		return objDanaosMappingDAO.addSimaAccMapping(objDanaosMappingBean);
	}

	@Override
	public boolean addSimaSupplierMapping(DanaosMappingBean objDanaosMappingBean) {
		// TODO Auto-generated method stub
		return objDanaosMappingDAO.addSimaSupplierMapping(objDanaosMappingBean);
	}

	@Override
	public List<DanaosMappingBean> getAccMappingList(int limit, int offset) throws CustomException {
		// TODO Auto-generated method stub
		return objDanaosMappingDAO.getAccMappingList(limit, offset);
	}

	@Override
	public List<DanaosMappingBean> getSupplierMappingList(int limit, int offset) throws CustomException {
		// TODO Auto-generated method stub
		return objDanaosMappingDAO.getSupplierMappingList(limit, offset);
	}

}
