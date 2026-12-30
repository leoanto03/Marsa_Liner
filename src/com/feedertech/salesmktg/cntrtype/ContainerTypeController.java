package com.feedertech.salesmktg.cntrtype;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.feedertech.common.util.CustomException;

@JsonIgnoreProperties
@Controller
@RequestMapping(value = "containertype/request")
public class ContainerTypeController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ContainerTypeController.class);
	@Autowired
	private ContainerTypeService contianerTypeService;

	@RequestMapping("/list")
	public @ResponseBody ContainerTypeResultBean getcontainerRequestLis(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException {
		ContainerTypeResultBean containerTypeResultBean = new ContainerTypeResultBean();

		try {
			containerTypeResultBean.setlContainerRequest(contianerTypeService.getContainerRequestList(limit, offset));
			containerTypeResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return containerTypeResultBean;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addContainerType(@RequestBody ContainerType objcontainerType) throws CustomException {

		boolean isSuccess = false;

		ContainerTypeResultBean objContainerResult = new ContainerTypeResultBean();
		try {

			isSuccess = contianerTypeService.addContainer(objcontainerType);
			System.out.println("Result" + isSuccess);
			objContainerResult.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateContainerType(@RequestBody ContainerType objcontainerType) throws CustomException {
		boolean isSuccess = false;

		ContainerTypeResultBean objContainerResult = new ContainerTypeResultBean();
		try {

			isSuccess = contianerTypeService.updateContainer(objcontainerType);

			objContainerResult.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteContainerType(@RequestBody String containerID) throws CustomException {
		boolean isDeleted = false;

		try {
			isDeleted = contianerTypeService.deleteContainer(containerID);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isDeleted;
	}

	@RequestMapping(value = "/check")
	public @ResponseBody boolean checkContainerType(@RequestBody ContainerType container_type) throws CustomException {
		boolean isChecked = false;

		try {
			isChecked = contianerTypeService.checkContainer(container_type);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return isChecked;
	}

}