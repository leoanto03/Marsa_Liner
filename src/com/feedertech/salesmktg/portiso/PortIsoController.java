package com.feedertech.salesmktg.portiso;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping(value = "app/portiso")
public class PortIsoController {

	@Autowired
	private PortIsoService portisoservice;

	@RequestMapping("/add")
	public @ResponseBody PortIsoResultBean saveportiso(@RequestBody PortIsoBean portBean) throws Exception {
		PortIsoResultBean portisobean = new PortIsoResultBean();
		try {
			portisobean = portisoservice.saveportiso(portBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return portisobean;

	};

	@RequestMapping(value = "/gettwoportlist", method = RequestMethod.POST)
	public @ResponseBody PortIsoResultBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		PortIsoResultBean objBean = new PortIsoResultBean();
		try {
			objBean.setGetTwoPortIsoBean(portisoservice.gettwoportlist(limit, offset));
			objBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objBean.setSuccess(false);
		}
		return objBean;
	}

	@RequestMapping(value = "/getportlist", method = RequestMethod.POST)
	public @ResponseBody PortIsoResultBean getportisolist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {
		PortIsoResultBean objBean = new PortIsoResultBean();
		try {
			objBean.setGetPortIsoBean(portisoservice.getportisolist(limit, offset));
			objBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objBean.setSuccess(false);
		}
		return objBean;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody boolean deleteline(@RequestBody String qppid) {

		boolean isdeleted = false;
		try {
			isdeleted = portisoservice.delete(qppid);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;
	}

	@RequestMapping(value = "/deleteiso")
	public @ResponseBody boolean deleteportiso(@RequestBody String qppisoid) {

		boolean isdeleted = false;
		try {
			isdeleted = portisoservice.deleteportiso(qppisoid);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;
	}

}
