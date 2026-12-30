package com.feedertech.master.kpiEvaluationScheme;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

@RestController
@RequestMapping(value = "/app/kpiEvalScheme")

public class KpiEvalController {

	@Autowired
	private KpiEvalService kpiEvalService;
	
	 

	@RequestMapping("/list")
	public @ResponseBody List<KpiEvalBean> getList() {
		
		////System.out.println("Get all list...");
		List<KpiEvalBean> kpiEvallist = new ArrayList<>();
		try {
			kpiEvallist = kpiEvalService.getList();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return kpiEvallist;
	}

	


@RequestMapping("/getKpiCategoriesList")
	public List<SelectivityBean> getKpiCategories() {
		System.out.println("Get all Categories...");

		List<SelectivityBean> kpiCategoriesList = new ArrayList<>();

		kpiCategoriesList = kpiEvalService.getKpiCategoriesList();

		return kpiCategoriesList;
	}



	@RequestMapping("/save")
	public @ResponseBody KpiEvalBean save(@RequestBody KpiEvalBean bean) {
		////System.out.println("Get all add...");

		KpiEvalBean Bean = new KpiEvalBean();
		try {
			Bean = kpiEvalService.save(bean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return Bean;

	}

	@RequestMapping(value = "/delete")
	public KpiEvalBean delete(@RequestParam("esCode") String esCode) {
		KpiEvalBean bean = new KpiEvalBean();
		try {
			bean = kpiEvalService.delete(esCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping(value = "/edit")
	public KpiEvalBean getEdit(@RequestParam("esCode") String esCode) {

		KpiEvalBean bean = new KpiEvalBean();
		try {
			bean = kpiEvalService.edit(esCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public KpiEvalBean Update(@RequestBody KpiEvalBean bean) {
		KpiEvalBean bean1 = new KpiEvalBean();
		try {

			bean1 = kpiEvalService.update(bean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean1;

	}
	@RequestMapping(value = "/view")
	public KpiEvalBean getEvalList(@RequestParam("esCode") String esCode) {

		KpiEvalBean bean = new KpiEvalBean();
		try {
			bean = kpiEvalService.getEval(esCode);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}	


}
