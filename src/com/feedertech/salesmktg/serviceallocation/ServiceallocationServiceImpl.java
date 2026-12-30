package com.feedertech.salesmktg.serviceallocation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.master.user.UserDetail;

@Service
public class ServiceallocationServiceImpl implements ServiceallocationService {

	@Autowired
	ServiceallocationDAO objServiceallocationDAO;

	@Override
	public List<ServiceallocationBean> getServiceallocationList(int limit, int offset) throws Exception {
		return objServiceallocationDAO.getServiceallocationList(limit, offset);
	}

	@Override
	public List getService(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objServiceallocationDAO.getService(formCode, userDetails.getUserId());
	}

	@Override
	public List getVessel() {
		return objServiceallocationDAO.getVessel();
	}

	@Override
	public List getVao() {
		return objServiceallocationDAO.getVao();
	}

	@Override
	public boolean addServiceAllocation(ServiceallocationRowBean objServiceallocationRowBean) throws Exception {
		return objServiceallocationDAO.addServiceAllocation(objServiceallocationRowBean);
	}

	@Override
	public boolean updateServiceAllocation(ServiceallocationRowBean objServiceallocationRowBean) throws Exception {
		return objServiceallocationDAO.updateServiceAllocation(objServiceallocationRowBean);
	}

	@Override
	public boolean deleteServiceAllocation(String allocId) throws Exception {
		return objServiceallocationDAO.deleteServiceAllocation(allocId);
	}

	@Override
	public ServiceallocationRowBean getValues(String objallocId) throws Exception {

		return objServiceallocationDAO.getValues(objallocId);
	}

}
