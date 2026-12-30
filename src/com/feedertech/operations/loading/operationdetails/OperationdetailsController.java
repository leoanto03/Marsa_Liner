package com.feedertech.operations.loading.operationdetails;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value = "/app/operationdetails")

public class OperationdetailsController {
	
	@Autowired
	private OperationdetailsService operationdetailservice ; 
	
	
	@RequestMapping("/list")
	public @ResponseBody List<OperationdetailsBean> getList(@RequestBody OperationdetailsBean bean ) {
		System.out.println("Get all account head...");
		List<OperationdetailsBean> result = new ArrayList<>();

		result = operationdetailservice.getOperationdetailsList(bean);

		return result;
	}
	

	



}
