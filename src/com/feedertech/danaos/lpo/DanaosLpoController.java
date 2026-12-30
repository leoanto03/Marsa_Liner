package com.feedertech.danaos.lpo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/lpo")
public class DanaosLpoController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(DanaosLpoController.class);

	@Autowired
	private DanaosLpoService lpoService;

	@RequestMapping("/list")
	public @ResponseBody DanaosLpoResultBean getLpoList() {
		System.out.println("listtttttttttttttttttttttt");
		DanaosLpoResultBean resultBean = new DanaosLpoResultBean();
		try {
			resultBean.setLpoList(lpoService.getLpoList());
			resultBean.setSuccess(true);
		} catch (CustomException e) {

			e.printStackTrace();
		}

		return resultBean;
	}

	@RequestMapping("/view")
	public @ResponseBody DanaosLpoBean viewData(@RequestBody String lpoNo) throws Exception {
		System.out.println("viewwwwwwwwwwwww");
		DanaosLpoBean resultBean = new DanaosLpoBean();
		resultBean = lpoService.viewData(lpoNo);

		return resultBean;

	}
}
