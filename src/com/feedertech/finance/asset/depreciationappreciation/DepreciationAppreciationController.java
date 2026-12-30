package com.feedertech.finance.asset.depreciationappreciation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/depreciationmethod")
public class DepreciationAppreciationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DepreciationAppreciationController.class);

	@Autowired
	public DepreciationAppreciationService depreciationAppreciationService;

	@RequestMapping(value = "/list")
	public DepreciationAppreciationResultBean getDepreciationList() throws CustomException {
		DepreciationAppreciationResultBean depreciationObj = new DepreciationAppreciationResultBean();
		try {
			depreciationObj.setDepreciationList(depreciationAppreciationService.getDepreciationList());
			depreciationObj.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return depreciationObj;
	}

	@RequestMapping(value = "/getDropDownList")
	public DepreciationAppreciationResultBean getDropDownList() throws CustomException {
		DepreciationAppreciationResultBean depreciationObj = null;
		try {
			depreciationObj = depreciationAppreciationService.getDropDownList();
			depreciationObj.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return depreciationObj;
	}

	@RequestMapping(value = "/edit")
	public DepreciationAppreciationResultBean getdepCal(@RequestBody int id) {
		DepreciationAppreciationResultBean depreciationAppreciationResultBean = new DepreciationAppreciationResultBean();
		try {

			DepreciationAppreciationBean depreciationAppreciationEdit = depreciationAppreciationService.geteditList(id);
			depreciationAppreciationResultBean.setDepreciationAppreciationBean(depreciationAppreciationEdit);
			depreciationAppreciationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return depreciationAppreciationResultBean;
	}

	@RequestMapping(value = "/getcategoryList")
	public DepreciationAppreciationResultBean getcategoryList() {
		DepreciationAppreciationResultBean depreciationAppreciationResultBean = new DepreciationAppreciationResultBean();
		try {
			depreciationAppreciationResultBean = depreciationAppreciationService.getCategoryList();
			depreciationAppreciationResultBean.setSuccess(true);
		} catch (CustomException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return depreciationAppreciationResultBean;
	}

	@RequestMapping(value = "/save")
	public DepreciationAppreciationResultBean save(@RequestBody DepreciationAppreciationBean depreciationAppreciationBean) {
		DepreciationAppreciationResultBean depreciationAppreciationResultBean = new DepreciationAppreciationResultBean();
		try {
			depreciationAppreciationService.save(depreciationAppreciationBean);
			depreciationAppreciationResultBean.setSuccess(true);
		} catch (CustomException e) {
			depreciationAppreciationResultBean.setMessage(e.getCustomMessage());
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return depreciationAppreciationResultBean;
	}

	@RequestMapping(value = "/update")
	public DepreciationAppreciationResultBean update(@RequestBody DepreciationAppreciationBean depreciationAppreciationBean) {
		DepreciationAppreciationResultBean depreciationAppreciationResultBean = new DepreciationAppreciationResultBean();
		try {
			depreciationAppreciationService.update(depreciationAppreciationBean);
			depreciationAppreciationResultBean.setSuccess(true);
		} catch (CustomException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return depreciationAppreciationResultBean;
	}

	@RequestMapping(value = "/delete")
	public DepreciationAppreciationResultBean deleteAutValue(@RequestBody int id) {
		DepreciationAppreciationResultBean ListDelete = new DepreciationAppreciationResultBean();
		try {
			depreciationAppreciationService.getDelete(id);
			ListDelete.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ListDelete;
	}

}
