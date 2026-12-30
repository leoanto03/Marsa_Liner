package com.feedertech.operations.loading.operationdetails;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class OperationdetailsServiceImpl implements OperationdetailsService{
	
	@Autowired
	OperationdetailsDAO operationdetailsDAO;

	@Override
	public List<OperationdetailsBean> getOperationdetailsList(OperationdetailsBean bean) {
		
		return operationdetailsDAO.getOperationdetailsList(bean);
	}

}
