package com.feedertech.master.finyear;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/finyear")
public class FinyearController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FinyearController.class);

	@Autowired
	private FinyearService finyearService;

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody FinyearResultBean getFinyearList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		FinyearResultBean objFinyearResultBean = new FinyearResultBean();

		if (offset < 5000) {
			try {
				objFinyearResultBean.setlFinyearBean(finyearService.getFinyearList(limit, offset));
				objFinyearResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objFinyearResultBean;
	}
}