package com.feedertech.danaos.migratedlpo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.purchase.PurchaseController;

@Controller
@RequestMapping(value = "app/migratedlpo")
public class migratedlpoController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(PurchaseController.class);
	@Autowired
	private migratedlpoService migratedlposervice;

	// Getting List

	@RequestMapping("/list")
	public @ResponseBody migratedlpoResultBean getmigratedlpoList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		migratedlpoResultBean objmigratedlpoResultBean = new migratedlpoResultBean();

		if (offset < 5000) {
			try {
				objmigratedlpoResultBean.setlmigratedlpoResultBean(migratedlposervice.getmigratedlpoList(limit, offset));
				objmigratedlpoResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objmigratedlpoResultBean;
	}

	@RequestMapping("/view")
	public @ResponseBody migratedlpoBean getLpoList(@RequestBody String lpoNO) {

		migratedlpoBean migratedLpoBean = new migratedlpoBean();
		migratedLpoBean = migratedlposervice.getLpoList(lpoNO);
		return migratedLpoBean;

	}

}
