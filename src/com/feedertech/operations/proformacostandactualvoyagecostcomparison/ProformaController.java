package com.feedertech.operations.proformacostandactualvoyagecostcomparison;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/proformaReport")
public class ProformaController {

	@Autowired
	private ProformaService ObjProformaService;

	@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
	public @ResponseBody ProformaReportResultBean getExcelReportExportList(@RequestBody ProformaBean objProformaBean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {
		ProformaReportResultBean objProformaReportResultBean = new ProformaReportResultBean();

		try {

			objProformaReportResultBean.setSearchList(ObjProformaService.searchportDtl(objProformaBean));
			ObjProformaService.excellExport(objProformaReportResultBean, objProformaBean, ConfigurationProps.exportFilesPath);

			objProformaReportResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println("Error while exporting file");
			e.printStackTrace();

		}
		return objProformaReportResultBean;
	}

}
