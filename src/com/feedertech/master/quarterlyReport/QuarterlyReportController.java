package com.feedertech.master.quarterlyReport;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;

@RestController
@RequestMapping(value = "/app/quarterlyReport")
public class QuarterlyReportController {

	@Autowired
	QuarterlyReportService quarterlyReportService;

	@RequestMapping(value = "/list")
	public @ResponseBody List<QuarterlyReportBean> getList() {
		List<QuarterlyReportBean> list = new ArrayList<>();
		try {
			list = quarterlyReportService.getList(new QuarterlyReportBean());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@RequestMapping(value = "/insert", method = RequestMethod.POST)
	public @ResponseBody QuarterlyReportBean insert(@RequestBody QuarterlyReportBean bean) {
		QuarterlyReportBean result = new QuarterlyReportBean();
		try {
			result = quarterlyReportService.insert(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@RequestMapping(value = "/edit")
	public @ResponseBody QuarterlyReportBean getEdit(@RequestParam("qrId") String qrId) {
		return quarterlyReportService.getEdit(qrId);
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody QuarterlyReportBean update(@RequestBody QuarterlyReportBean bean) {
		QuarterlyReportBean result = new QuarterlyReportBean();
		try {
			result = quarterlyReportService.update(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@RequestMapping(value = "/delete", method = RequestMethod.POST)
	public @ResponseBody boolean delete(@RequestParam("qrId") String qrId) {
		try {
			return quarterlyReportService.delete(qrId);
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcel(@RequestBody QuarterlyReportBean bean) {
		boolean isSuccess = false;
		try {
			isSuccess = quarterlyReportService.exportExcel(ConfigurationProps.exportFilesPath, bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
}
