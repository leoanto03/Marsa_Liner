package com.feedertech.common.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ConfigurationProps {

	public static String amfFilesPath;
	public static String exportFilesPath;
	public static String invoiceFilesPath;
	public static String phcInvoiceFilesPath;
	public static String slotMessageFilesPath;
	public static String quotationFilesPath;
	public static String uploadPath;
	public static String DBConnection;
	public static String DBuserName;
	public static String DBpassword;
	public static String vpaPath;
	public static String viewLibraryFiles;
	public static String debitNoteFilePath;
	public static String salesFilePath;
	public static String bunkeruploadFiles;
	public static String miscFilesPath;
	public static String rstcFilesPath;
	public static String miscApproveFilesPath;
	public static String coastalCommissionFilesPath;
	public static String swapFilesPath;
	public static String dfFilesPath;
	public static String dfpurFilesPath;
	public static String jakartaFilesPath;
	public static String exportFilesRVCPath;
	public static String documentaryFilesPath;
	public static String rcaFilesPath;
	public static String cargoIncFilesPath;
	public static String eInvoiceFilesPath;
	public static String eInvoiceFilesUploadPath;
	public static String empPath;
	public static String purchaseOrderFilesPath;

	// Chrome/Chromium binary used to render print JSPs to PDF for mailing (empty = auto-detect).
	public static String chromePath;

	// "Departure entered late" alert - comma separated recipients, and the delay in hours that triggers the mail.
	public static String departureDelayAlertToMail;
	public static String departureDelayAlertThresholdHours;

	// Noon report FO ME consumption alert - comma separated recipients, and how far back the daily run looks.
	public static String noonFoConsAlertToMail;
	public static String noonFoConsAlertLookbackHours;

	@Value("${DB.Connection}")
	public void setDBConnection(String DBConnection) {
		ConfigurationProps.DBConnection = DBConnection;
	}
	
	@Value("${DB.UserName}")
	public void setDBuserName(String DBuserName) {
		ConfigurationProps.DBuserName = DBuserName;
	}
	
	@Value("${DB.Password}")
	public void setDBpassword(String DBpassword) {
		ConfigurationProps.DBpassword = DBpassword;
	}

	@Value("${export.files.absolutePath}")
	public void setExportFilesPath(String exportFilesPath) {
		ConfigurationProps.exportFilesPath = exportFilesPath;
	}
	
	@Value("${export.files.amfabsolutePath}")
	public void setExportAmfFilesPath(String amfFilesPath) {
		ConfigurationProps.amfFilesPath = amfFilesPath;
	}

	@Value("${invoice.files.absolutePath}")
	public void setInvoiceFilesPath(String invoiceFilesPath) {
		ConfigurationProps.invoiceFilesPath = invoiceFilesPath;
	}

	@Value("${phcinvoice.files.absolutePath}")
	public void setPHCInvoiceFilesPath(String phcInvoiceFilesPath) {
		ConfigurationProps.phcInvoiceFilesPath = phcInvoiceFilesPath;
	}
	
	@Value("${file.upload.slotmessage}")
	public void setSlotMessageFilesPath(String slotMessageFilesPath) {
		ConfigurationProps.slotMessageFilesPath = slotMessageFilesPath;
	}
	@Value("${export.quotationfiles.serverPath}")
	public void setQuotationFilesPath(String quotationFilesPath) {
		ConfigurationProps.quotationFilesPath = quotationFilesPath;
	}
	
	@Value("${file.upload.absolutePath}")
	public void setUploadFilesPath(String quotationFilesPath) {
		ConfigurationProps.uploadPath = quotationFilesPath;
	}
	
	@Value("${debitnote.files.absolutePath}")
	public void setDebitNoteFilePath(String debitNoteFilePath) {
		ConfigurationProps.debitNoteFilePath = debitNoteFilePath;
	}
	
	@Value("${files.filePathSales.absolutePath}")
	public void setSalesFilePath(String salesFilePath) {
		ConfigurationProps.salesFilePath = salesFilePath;
	}
	
	// ADDED BY SUGAND FOR VPA
	@Value("${file.upload.vpaabsolutePath}")
	public void setVpaFilesPath(String vpaFilesPath) {
		ConfigurationProps.vpaPath = vpaFilesPath;
	}
	
		@Value("${file.upload.serverPath}")
		public void setViewLibraryFiles(String viewLibraryFiles) {
			ConfigurationProps.viewLibraryFiles = viewLibraryFiles;
		}
	
		@Value("${file.upload.filebunkerUpload.absolutePath}")
		public void setBunkerUploadFiles(String bunkeruploadFiles) {
			ConfigurationProps.bunkeruploadFiles = bunkeruploadFiles;
		}
		
		@Value("${file.upload.miscabsolutePath}")
		public void setMiscFilesPath(String miscFilesPath) {
			ConfigurationProps.miscFilesPath = miscFilesPath;
		}
		
		@Value("${file.upload.rstcabsolutePath}")
		public void setRstcFilesPath(String rstcFilesPath) {
			ConfigurationProps.rstcFilesPath = rstcFilesPath;
		}
		
	@Value("${file.upload.miscapproveabsolutePath}")
	public void setMiscApproveFilesPath(String miscApproveFilesPath) {
		ConfigurationProps.miscApproveFilesPath = miscApproveFilesPath;
	}
	
	@Value("${file.upload.coastalcommissionabsolutePath}")
	public void setCoastalCommissionFilesPath(String coastalCommissionFilesPath) {
		ConfigurationProps.coastalCommissionFilesPath = coastalCommissionFilesPath;
	}

	@Value("${file.upload.swapabsolutePath}")
	public void setSwapFilesPath(String swapFilesPath) {
		ConfigurationProps.swapFilesPath = swapFilesPath;
	}

	@Value("${file.upload.dfabsolutePath}")
	public void setDfFilesPath(String dfFilesPath) {
		ConfigurationProps.dfFilesPath = dfFilesPath;
	}
	
	@Value("${file.upload.dfpurabsolutePath}")
	public void setDfpurFilesPath(String dfpurFilesPath) {
		ConfigurationProps.dfpurFilesPath = dfpurFilesPath;
	}
	
	@Value("${file.upload.jakartaabsolutePath}")
	public void setJakartaFilesPath(String jakartaFilesPath) {
		ConfigurationProps.jakartaFilesPath = jakartaFilesPath;
	}

	@Value("${export.files.absoluteRVCPath}")
	public void setExportFilesRVCPath(String exportFilesRVCPath) {
		ConfigurationProps.exportFilesRVCPath = exportFilesRVCPath;
	}
	
	@Value("${export.files.documentaryPath}")
	public void setDocumentaryFilesPath(String documentaryFilesPath) {
		ConfigurationProps.documentaryFilesPath = documentaryFilesPath;
	}

	@Value("${file.upload.rcaabsolutePath}")
	public void setRcaFilesPath(String rcaFilesPath) {
		ConfigurationProps.rcaFilesPath = rcaFilesPath;
	}
	
	@Value("${file.upload.cargoincabsolutePath}")
	public void setCargoIncFilesPath(String cargoIncFilesPath) {
		ConfigurationProps.cargoIncFilesPath = cargoIncFilesPath;
	}
	
	@Value("${export.files.einvoice}")
	public void setEInvoiceFilesPath(String eInvoiceFilesPath) {
		ConfigurationProps.eInvoiceFilesPath = eInvoiceFilesPath;
	}
	
	@Value("${export.files.einvoicePath}")
	public void setEInvoiceFilesUploadPath(String eInvoiceFilesUploadPath) {
		ConfigurationProps.eInvoiceFilesUploadPath = eInvoiceFilesUploadPath;
	}
	
	@Value("${file.upload.empabsolutePath}")
	public void setEmpFilesPath(String empFilesPath) {
		ConfigurationProps.empPath = empFilesPath;
	}
	
	@Value("${file.upload.purchaseOrderPath}")
	public void setPurchaseOrderFilesPath(String purchaseOrderFilesPath) {
		ConfigurationProps.purchaseOrderFilesPath = purchaseOrderFilesPath;
	}

	@Value("${chrome.binary.path:}")
	public void setChromePath(String chromePath) {
		ConfigurationProps.chromePath = chromePath;
	}

	@Value("${departure.delay.alert.tomail:Makhdoom@marsaocean.com,kausalya@marsagrp.com,simon@marsaocean.com,anoop@marsaocean.com,jishnu@marsaocean.com}")
	public void setDepartureDelayAlertToMail(String departureDelayAlertToMail) {
		ConfigurationProps.departureDelayAlertToMail = departureDelayAlertToMail;
	}

	@Value("${departure.delay.alert.threshold.hours:24}")
	public void setDepartureDelayAlertThresholdHours(String departureDelayAlertThresholdHours) {
		ConfigurationProps.departureDelayAlertThresholdHours = departureDelayAlertThresholdHours;
	}

	@Value("${noon.foconsumption.alert.tomail:kausalya@marsagrp.com,simon@marsaocean.com}")
	public void setNoonFoConsAlertToMail(String noonFoConsAlertToMail) {
		ConfigurationProps.noonFoConsAlertToMail = noonFoConsAlertToMail;
	}

	@Value("${noon.foconsumption.alert.lookback.hours:24}")
	public void setNoonFoConsAlertLookbackHours(String noonFoConsAlertLookbackHours) {
		ConfigurationProps.noonFoConsAlertLookbackHours = noonFoConsAlertLookbackHours;
	}

}
