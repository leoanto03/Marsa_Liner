package com.feedertech.salesmktg.oneoffInvoiceReport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;

@Controller
@RequestMapping(value = "app/oneoffinvreport")
public class OneOffInvoiceReportController {
	
	
	@Autowired
	OneOffInvoiceReportService oneoffinvreport;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody OneOffInvoiceReportBean ExportExcel(@RequestBody OneOffInvoiceReportBean bean) throws Exception {

		try {
			oneoffinvreport.exportAsExcel(ConfigurationProps.exportFilesPath, bean);
//			List<OneOffInvoiceReportBean> list = oneoffinvreport.getExceldetail(bean);
//			if (list.size() == 0) {
//				OneOffInvoiceReportBean prelbean = new OneOffInvoiceReportBean();
//				list.add(prelbean);
//			}
//			if (list.size() > 0) {
//				String fileName = ConfigurationProps.exportFilesPath + "/OneOffInvoiceReport.xls";
////				System.out.println(fileName);
//				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
//
//				WritableSheet excelSheet = workbook.createSheet("Report", 0);
//				workbook.write();
//				workbook.close();
//				try (OutputStream os = new FileOutputStream(fileName)) {
//					List<String> headers = Arrays.asList("InvoiceNo","Customer Name","QuotationNo","QppId","No of Teus","M20","M40","M45","D20","D40","D45","R20","R40","Ofm20","Ofm40","Ofm45","Ofd20","Ofd40","Ofd45","Ofr20","Ofr40","Ofoog20","Ofoog40","Ofri20","Ofri40","Imcom20","Imcom40","Imcod20","Imcod40","Imcod45","Imcooog20","Imcooog40","Imcori20","Imcori40",
//							 "ReefersurCharger20","ReefersurCharger40","ReefersurChargeri20","ReefersurChargeri40","Imco51surChargeImco20","Imco51surChargeImco40","OutofgaugeChargesd20","Bunkeradjfactorm40",
//							 "Bunkeradjfactorr20","Bunkeradjfactord20","Bunkeradjfactord40","Bunkeradjfactord45","Bunkeradjfactorr40","Bunkeradjfactoroog20","Bunkeradjfactoroog40","Bunkeradjfactorri20","Bunkeradjfactorri40",
//							"BunkeradjfactorFlexi20","BunkeradjfactorFlexi40","BunkeradjfactorImco20","BunkeradjfactorImco40","CriticalBunkerrecoverysurChargesm20","CriticalBunkerrecoverysurChargesd20","CriticalBunkerrecoverysurChargesd40",
//							"CriticalBunkerrecoverysurChargesr40","EwrisurChargem20","EwrisurChargem40","EwrisurChargem45","EwrisurCharged20","EwrisurCharged40","EwrisurCharged45","EwrisurCharger20","EwrisurCharger40",
//							"EwrisurChargeoog20","EwrisurChargeoog40","EwrisurChargeri20","EwrisurChargeri40","EwrisurChargeFlexi20","EwrisurChargeFlexi40","EwrisurChargeImco20","EwrisurChargeImco40","Imcothcm20",
//							"Imcothcm40","Imcothcd20","Imcothcd40","Imcothcd45","Imcothcoog20","Imcothcoog40","ImcothcImco20","Oogthcoog20","Oogthcoog40","Reeferthcr20","Reeferthcr40","ReeferthCri20","ReeferthCri40",
//							"FlexisurChargegenerald20","FlexisurChargegenerald40","FlexisurChargegeneralr40","FlexisurChargegeneraloog40","FlexisurChargegeneralFlexi20","FlexisurChargegeneralFlexi40","FlexisurChargegeneralImco20","Mtcontainermonitoringfeem20",
//							"Mtcontainermonitoringfeem40","Mtcontainermonitoringfeem45","Mtcontainermonitoringfeed40","RobChargesd20","RobChargesd40","EmergencycostrecoverysurChargem20","EmergencycostrecoverysurChargem40","EmergencycostrecoverysurChargem45",
//							"EmergencycostrecoverysurCharged20","EmergencycostrecoverysurCharged40","EmergencycostrecoverysurCharged45","EmergencycostrecoverysurCharger20","EmergencycostrecoverysurCharger40",
//							"EmergencycostrecoverysurChargeoog20","EmergencycostrecoverysurChargeoog40","EmergencycostrecoverysurChargeri20","EmergencycostrecoverysurChargeri40","EmergencycostrecoverysurChargeFlexi20","EmergencycostrecoverysurChargeImco20",
//							"LowsulphursurChargem20","LowsulphursurChargem40","LowsulphursurCharged20","LowsulphursurCharged40","LowsulphursurCharged45","LowsulphursurCharger20","LowsulphursurCharger40",
//							"LowsulphursurChargeoog20","LowsulphursurChargeoog40","LowsulphursurChargeImco20","TuticorinPortadditionalm20","TuticorinPortadditionalm40","TuticorinPortadditionald20",
//							"TuticorinPortadditionald40","TuticorinPortadditionald45","TuticorinPortadditionalr20","TuticorinPortadditionalr40","FlexiaromaticwhitespiritFlexi20","FlexibaseoilFlexi20","FlexibitumenFlexi20",
//							"FlexifurnaceoilFlexi20","FlexilinearalkylbenzeneFlexi20","Emergencycostrecoverym20","Emergencycostrecoverym40","Emergencycostrecoverym45","Emergencycostrecoveryd20","Emergencycostrecoveryd40",
//							"Emergencycostrecoveryd45","Emergencycostrecoveryr20","Emergencycostrecoveryr40","Emergencycostrecoveryoog20","Emergencycostrecoveryoog40","EmergencycostrecoveryFlexi20",
//							"EmergencycostrecoveryImco20","IpaadditionalstevedoringChargesm20","IpaadditionalstevedoringChargesm40","IpaadditionalstevedoringChargesm45","IpaadditionalstevedoringChargesd20",
//							"IpaadditionalstevedoringChargesd40","IpaadditionalstevedoringChargesd45","IpaadditionalstevedoringChargesr20","IpaadditionalstevedoringChargesr40","IpaadditionalstevedoringChargesoog20","IpaadditionalstevedoringChargesoog40",
//							"IpaadditionalstevedoringChargesri20","IpaadditionalstevedoringChargesri40","WetbluesurCharged20","WetbluesurCharged40","PortcongestionsurCharged20","PortcongestionsurCharged40",
//							"tanksurCharged20","tanksurCharged40");
//					Context context = new Context();
//					context.putVar("VesselCharter", list);
//					SimpleExporter exporter = new SimpleExporter();
//
//					exporter.gridExport(headers, list, "invoiceno,mlo_name,quotation_no,qpp_id,no_of_teus,m20,m40,m45,d20,d40,d45,r20,r40,ofm20,ofm40,ofm45,ofd20,ofd40,ofd45,ofr20,ofr40,ofoog20,ofoog40,ofri20,ofri40,imcom20,imcom40,imcod20,imcod40,imcod45,imcooog20,imcooog40,imcori20,imcori40, "
//							+ "reefersurcharger20,reefersurcharger40,reefersurchargeri20,reefersurchargeri40,imco51surchargeimco20,imco51surchargeimco40,outofgaugechargesd20,bunkeradjfactorm40, "
//							+ "bunkeradjfactorr20,bunkeradjfactord20,bunkeradjfactord40,bunkeradjfactord45,bunkeradjfactorr40,bunkeradjfactoroog20,bunkeradjfactoroog40,bunkeradjfactorri20,bunkeradjfactorri40, "
//							+ "bunkeradjfactorflexi20,bunkeradjfactorflexi40,bunkeradjfactorimco20,bunkeradjfactorimco40,criticalbunkerrecoverysurchargesm20,criticalbunkerrecoverysurchargesd20,criticalbunkerrecoverysurchargesd40, "
//							+ "criticalbunkerrecoverysurchargesr40,ewrisurchargem20,ewrisurchargem40,ewrisurchargem45,ewrisurcharged20,ewrisurcharged40,ewrisurcharged45,ewrisurcharger20,ewrisurcharger40, "
//							+ "ewrisurchargeoog20,ewrisurchargeoog40,ewrisurchargeri20,ewrisurchargeri40,ewrisurchargeflexi20,ewrisurchargeflexi40,ewrisurchargeimco20,ewrisurchargeimco40,imcothcm20, "
//							+ "imcothcm40,imcothcd20,imcothcd40,imcothcd45,imcothcoog20,imcothcoog40,imcothcimco20,oogthcoog20,oogthcoog40,reeferthcr20,reeferthcr40,reeferthcri20,reeferthcri40, "
//							+ "flexisurchargegenerald20,flexisurchargegenerald40,flexisurchargegeneralr40,flexisurchargegeneraloog40,flexisurchargegeneralflexi20,flexisurchargegeneralflexi40,flexisurchargegeneralimco20,mtcontainermonitoringfeem20, "
//							+ "mtcontainermonitoringfeem40,mtcontainermonitoringfeem45,mtcontainermonitoringfeed40,robchargesd20,robchargesd40,emergencycostrecoverysurchargem20,emergencycostrecoverysurchargem40,emergencycostrecoverysurchargem45, "
//							+ "emergencycostrecoverysurcharged20,emergencycostrecoverysurcharged40,emergencycostrecoverysurcharged45,emergencycostrecoverysurcharger20,emergencycostrecoverysurcharger40, "
//							+ "emergencycostrecoverysurchargeoog20,emergencycostrecoverysurchargeoog40,emergencycostrecoverysurchargeri20,emergencycostrecoverysurchargeri40,emergencycostrecoverysurchargeflexi20,emergencycostrecoverysurchargeimco20, "
//							+ "lowsulphursurchargem20,lowsulphursurchargem40,lowsulphursurcharged20,lowsulphursurcharged40,lowsulphursurcharged45,lowsulphursurcharger20,lowsulphursurcharger40, "
//							+ "lowsulphursurchargeoog20,lowsulphursurchargeoog40,lowsulphursurchargeimco20,tuticorinportadditionalm20,tuticorinportadditionalm40,tuticorinportadditionald20, "
//							+ "tuticorinportadditionald40,tuticorinportadditionald45,tuticorinportadditionalr20,tuticorinportadditionalr40,flexiaromaticwhitespiritflexi20,flexibaseoilflexi20,flexibitumenflexi20, "
//							+ "flexifurnaceoilflexi20,flexilinearalkylbenzeneflexi20,emergencycostrecoverym20,emergencycostrecoverym40,emergencycostrecoverym45,emergencycostrecoveryd20,emergencycostrecoveryd40, "
//							+ "emergencycostrecoveryd45,emergencycostrecoveryr20,emergencycostrecoveryr40,emergencycostrecoveryoog20,emergencycostrecoveryoog40,emergencycostrecoveryflexi20, "
//							+ "emergencycostrecoveryimco20,ipaadditionalstevedoringchargesm20,ipaadditionalstevedoringchargesm40,ipaadditionalstevedoringchargesm45,ipaadditionalstevedoringchargesd20, "
//							+ "ipaadditionalstevedoringchargesd40,ipaadditionalstevedoringchargesd45,ipaadditionalstevedoringchargesr20,ipaadditionalstevedoringchargesr40,ipaadditionalstevedoringchargesoog20,ipaadditionalstevedoringchargesoog40, "
//							+ "ipaadditionalstevedoringchargesri20,ipaadditionalstevedoringchargesri40,wetbluesurcharged20,wetbluesurcharged40,portcongestionsurcharged20,portcongestionsurcharged40, "
//							+ "tanksurcharged20,tanksurcharged40", os);
//
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3756", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bean;

	}
	
}
