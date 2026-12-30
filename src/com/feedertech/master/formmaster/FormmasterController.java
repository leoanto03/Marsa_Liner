package com.feedertech.master.formmaster;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/formmaster")
public class FormmasterController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FormmasterController.class);

	@Autowired
	private FormmasterService formmasterService;

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody FormmasterResultBean getFormmasterList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		FormmasterResultBean objFormmasterResultBean = new FormmasterResultBean();

		if (offset < 5000) {
			try {
				objFormmasterResultBean.setlFormmasterBean(formmasterService.getFormmasterList(limit, offset));
				objFormmasterResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objFormmasterResultBean;
	}
}