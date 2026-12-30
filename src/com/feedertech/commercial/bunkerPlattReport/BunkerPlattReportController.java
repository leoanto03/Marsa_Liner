package com.feedertech.commercial.bunkerPlattReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@RestController
@RequestMapping(value = "{tenantid}/app/bunkerplatsreport")
public class BunkerPlattReportController {

	@Autowired
	private BunkerPlattReportService BunkerPlattReportService;

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody List<BunkerPlattReportBean> getList(@RequestBody BunkerPlattReportBean list) throws CustomException {
		List<BunkerPlattReportBean> bean = new ArrayList<>();

		try {
			bean = BunkerPlattReportService.getList(list);

		} catch (Exception e) {

			throw new CustomException();
		}

		return bean;
	}

	@RequestMapping(value = "/ExportExcel", method = RequestMethod.POST)
	public BunkerPlattReportBean ExportExcel(@RequestBody BunkerPlattReportBean reffbean) throws Exception {
		// TODO Auto-generated method stub
		try {

			List<BunkerPlattReportBean> list = BunkerPlattReportService.getList(reffbean);
			if (list.size() == 0) {
				BunkerPlattReportBean bean = new BunkerPlattReportBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/BunkerPlattReport.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				// workbook.createSheet("Report", 0);
				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("BUNKER CODE", "PORT", "DATE", "VLSFO 0.5%", "VLSFO 0.5% Difference", "HSFO 380CST", "HSFO 380CST Difference", "LSMGO 0.1%", "LSMGO 0.1% Difference", "MGO 0.5%", "MGO 0.5% Difference");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "bunkerCode,port,date,lowsulphur,lowsulphurdiffStatus,highsulphur,highsulphurdiffStatus,mgosulphur,mgosulphurdiffStatus,mgohighsulphur,mgohighsulphurdiffStatus,", os);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}

	@RequestMapping(value = "/ExportExcellow", method = RequestMethod.POST)
	public BunkerPlattReportBean ExportExcel3(@RequestBody BunkerPlattReportBean reffbean) throws Exception {
		// TODO Auto-generated method stub
		try {

			List<BunkerPlattReportBean> list = BunkerPlattReportService.getList(reffbean);
			if (list.size() == 0) {
				BunkerPlattReportBean bean = new BunkerPlattReportBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/BunkerPlattReport.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				// workbook.createSheet("Report", 0);
				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("BUNKER CODE", "PORT", "DATE", "LOW SULPHUR", "LOW SULPHUR DIFFERENCE");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "bunkerCode,port,date, lowsulphur,lowsulphurdiffStatus", os);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}

	@RequestMapping(value = "/ExportExcelmgo", method = RequestMethod.POST)
	public BunkerPlattReportBean ExportExcel1(@RequestBody BunkerPlattReportBean reffbean) throws Exception {
		// TODO Auto-generated method stub
		try {

			List<BunkerPlattReportBean> list = BunkerPlattReportService.getList(reffbean);
			if (list.size() == 0) {
				BunkerPlattReportBean bean = new BunkerPlattReportBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/BunkerPlattReport.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				// workbook.createSheet("Report", 0);
				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("BUNKER CODE", "PORT", "DATE", "MGO LOW SULPHUR", "MGO LOW SULPHUR DIFFERENCE");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "bunkerCode,port,date, mgosulphur, mgosulphurdiffStatus", os);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}

	@RequestMapping(value = "/ExportExcelhigh", method = RequestMethod.POST)
	public BunkerPlattReportBean ExportExcel2(@RequestBody BunkerPlattReportBean reffbean) throws Exception {
		// TODO Auto-generated method stub
		try {

			List<BunkerPlattReportBean> list = BunkerPlattReportService.getList(reffbean);
			if (list.size() == 0) {
				BunkerPlattReportBean bean = new BunkerPlattReportBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/BunkerPlattReport.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				// workbook.createSheet("Report", 0);
				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("BUNKER CODE", "PORT", "DATE", "HIGH SULPHUR", "HIGH SULPHUR DIFFERENCE");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "bunkerCode,port,date, highsulphur, highsulphurdiffStatus", os);

				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return reffbean;

	}

}
