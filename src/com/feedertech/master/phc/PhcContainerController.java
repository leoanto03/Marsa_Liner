package com.feedertech.master.phc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping("app/phcContainer")
public class PhcContainerController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PhcContainerController.class);
	@Autowired
	private PhcContainerService phcContanierService;

	@RequestMapping("/list")
	public @ResponseBody PhcContainerResultBean getContainerList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {

		PhcContainerResultBean objPhcContainerResultBean = new PhcContainerResultBean();
		if (offset < 5000) {
			try {
				objPhcContainerResultBean.setlContainerBean(phcContanierService.getContainerList(limit, offset));
				objPhcContainerResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objPhcContainerResultBean;
	}

	@RequestMapping("/add")
	public @ResponseBody boolean addContainer(@RequestBody ContainerBean objContainerBean) throws Exception {
		boolean isSucess = false;
		PhcContainerResultBean objPhcContainerResultBean = new PhcContainerResultBean();
		isSucess = phcContanierService.addContainer(objContainerBean);
		objPhcContainerResultBean.setSuccess(isSucess);

		return isSucess;

	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteContainer(@RequestParam("conId") String contId) throws CustomException {
		boolean isDeleted = false;
		try {

			isDeleted = phcContanierService.deleteContainer(contId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;
	}

	@RequestMapping("/update")
	public @ResponseBody boolean updateContainer(@RequestBody ContainerBean objContainerBean) throws Exception {
		boolean isSucess = false;
		PhcContainerResultBean objPhcContainerResultBean = new PhcContainerResultBean();
		try {
			isSucess = phcContanierService.updateContainer(objContainerBean);
			objPhcContainerResultBean.setSuccess(isSucess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isSucess;

	}

}
