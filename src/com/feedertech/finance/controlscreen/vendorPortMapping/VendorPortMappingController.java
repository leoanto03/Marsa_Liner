package com.feedertech.finance.controlscreen.vendorPortMapping;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operation.report.voyageCostingOptimized.VoyageCostingResultBeanOptmzd;

@Controller
@RequestMapping(value = "app/vendorPortMapping")
public class VendorPortMappingController {

	@Autowired
	private VendorPortMappingService vendorPortMappingService;

	@RequestMapping("/getVendorList")
	public @ResponseBody VendorPortMappingResultBean getVendorList() throws CustomException {
		VendorPortMappingResultBean objBean = null;
		try {
			objBean = vendorPortMappingService.getVendorList();
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody VendorPortMappingResultBean addVendorPortMap(@RequestBody VendorPortMappingBean objVendorPortMappingBean) throws CustomException {
		VendorPortMappingResultBean objVendorPortMappingResultBean = new VendorPortMappingResultBean();
		try {
			objVendorPortMappingResultBean = vendorPortMappingService.addVendorPortMap(objVendorPortMappingBean);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objVendorPortMappingResultBean;
	}

	@RequestMapping("/list")
	public @ResponseBody VendorPortMappingResultBean getVendorPortMappingList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		VendorPortMappingResultBean objVendorPortMappingResultBean = new VendorPortMappingResultBean();

		if (offset < 5000) {
			try {
				objVendorPortMappingResultBean.setlVendorPortMappingBean(vendorPortMappingService.getVendorPortMappingList(limit, offset));
				objVendorPortMappingResultBean.setSuccess(true);
			} catch (Exception e) {
				// LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objVendorPortMappingResultBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteVendorPortMapping(@RequestBody String vendorCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = vendorPortMappingService.deleteVendorPortMapping(vendorCode);
		return isDeleted;
	}

	@RequestMapping("/edit")
	public @ResponseBody VendorPortMappingBean editVendorPortMappingValues(@RequestBody String vendorCode) throws CustomException {
		VendorPortMappingBean objVendorPortMappingBean = new VendorPortMappingBean();
		try {
			objVendorPortMappingBean = vendorPortMappingService.getEditVendorPortMappingValues(vendorCode);
			objVendorPortMappingBean.setEdit(true);
		} catch (Exception e) {
			objVendorPortMappingBean.setEdit(false);
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVendorPortMappingBean;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateVendorPortMapping(@RequestBody VendorPortMappingBean objVendorPortMappingBean) throws CustomException {
		boolean isSuccess = false;
		VendorPortMappingResultBean objVendorPortMappingResultBean = new VendorPortMappingResultBean();
		try {
			isSuccess = vendorPortMappingService.updateVendorPortMapping(objVendorPortMappingBean);
			objVendorPortMappingResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
		}
		return isSuccess;
	}
	
	@RequestMapping(value = "/downloadFile", method = RequestMethod.POST)
	public VoyageCostingResultBeanOptmzd downloadFile(@RequestParam("fileURLPath") String fileURLPath,
			@RequestParam("fileName") String fileName, @RequestParam("journalNumber") String journalNumber,
			@RequestParam("fileAqabaURLPath") String fileAqabaURLPath,
			@RequestParam("fileAqabaName") String fileAqabaName) throws URISyntaxException {

		VoyageCostingResultBeanOptmzd bean = new VoyageCostingResultBeanOptmzd();
		RestTemplate restTemplate = new RestTemplate();

		// Set timeouts for RestTemplate
		SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
		factory.setConnectTimeout(5000); // 5 seconds
		factory.setReadTimeout(10000); // 10 seconds
		restTemplate.setRequestFactory(factory);

		URI uri = new URI(fileURLPath);
		URI uriAqaba = null;
		String destinationPathWithFileNameAqaba = "";
		if(!fileAqabaName.equalsIgnoreCase("")) {
			uriAqaba = new URI(fileAqabaURLPath);
		}
		try {

			String destinationPath = ConfigurationProps.exportFilesPath;
			String destinationPathWithFileName = destinationPath + "/" + fileName;
			if(!fileAqabaName.equalsIgnoreCase("")) {
				destinationPathWithFileNameAqaba = destinationPath + "/" + fileAqabaName;
			}
			String originalDestinationPath = ConfigurationProps.quotationFilesPath + "/" + journalNumber;

			// Fetch the file
			ResponseEntity<byte[]> response = restTemplate.getForEntity(uri, byte[].class);

			if (response.getStatusCode().is2xxSuccessful()) {
				byte[] fileContents = response.getBody();

				// Ensure the destination directory exists
				File destDir = new File(destinationPath);
				if (!destDir.exists() && !destDir.mkdirs()) {
					throw new IOException("Failed to create directory: " + destinationPath);
				}

				try (FileOutputStream fileOutputStream = new FileOutputStream(destinationPathWithFileName)) {
					fileOutputStream.write(fileContents);
					System.out.println("File downloaded to: " + destinationPathWithFileName);

					// Set response bean
					bean.setFilePath(originalDestinationPath);
					bean.setFileName(fileName);

					// Create journal-specific directory if it doesn't exist
					File journalDir = new File(originalDestinationPath);
					if (!journalDir.exists() && !journalDir.mkdirs()) {
						throw new IOException("Failed to create directory: " + originalDestinationPath);
					}

					// Copy file to journal-specific directory
					File originalFile = new File(destinationPathWithFileName);
					File destinationFile = new File(originalDestinationPath + "/" + fileName);

					copyFile(originalFile, destinationFile);
					vendorPortMappingService.insertFiles(journalNumber, fileName, originalDestinationPath);

					// Mark success
					bean.setSuccess(true);

				} catch (Exception e) {
					logAndSetError(e, bean, "Error while writing file to destination");
				}
			} else {
				System.err.println("File download failed. HTTP status code: " + response.getStatusCode());
				bean.setMessage("File download failed with HTTP status: " + response.getStatusCode());
				bean.setSuccess(false);
			}
			
			if(!fileAqabaName.equalsIgnoreCase("")) {
				
				ResponseEntity<byte[]> responseAqaba = restTemplate.getForEntity(uriAqaba, byte[].class);

				if (responseAqaba.getStatusCode().is2xxSuccessful()) {
					byte[] fileContents = responseAqaba.getBody();

					// Ensure the destination directory exists
					File destDir = new File(destinationPath);
					if (!destDir.exists() && !destDir.mkdirs()) {
						throw new IOException("Failed to create directory: " + destinationPath);
					}

					try (FileOutputStream fileOutputStream = new FileOutputStream(destinationPathWithFileNameAqaba)) {
						fileOutputStream.write(fileContents);
						System.out.println("File downloaded to: " + destinationPathWithFileNameAqaba);

						// Set response bean
						bean.setFilePath(originalDestinationPath);
						bean.setFileName(fileAqabaName);

						// Create journal-specific directory if it doesn't exist
						File journalDir = new File(originalDestinationPath);
						if (!journalDir.exists() && !journalDir.mkdirs()) {
							throw new IOException("Failed to create directory: " + originalDestinationPath);
						}

						// Copy file to journal-specific directory
						File originalFile = new File(destinationPathWithFileNameAqaba);
						File destinationFile = new File(originalDestinationPath + "/" + fileAqabaName);

						copyFile(originalFile, destinationFile);
						vendorPortMappingService.insertFiles(journalNumber, fileAqabaName, originalDestinationPath);

						// Mark success
						bean.setSuccess(true);

					} catch (Exception e) {
						logAndSetError(e, bean, "Error while writing file to destination");
					}
				} else {
					System.err.println("File download failed. HTTP status code: " + responseAqaba.getStatusCode());
					bean.setMessage("File download failed with HTTP status: " + responseAqaba.getStatusCode());
					bean.setSuccess(false);
				}
				
			}

		} catch (Exception e) {
			logAndSetError(e, bean, "Error while processing file download");
			bean.setSuccess(false);
		}

		return bean;
	}

	// Helper method for logging and setting error messages
	private void logAndSetError(Exception e, VoyageCostingResultBeanOptmzd bean, String customMessage) {
		e.printStackTrace();
		bean.setMessage(customMessage + ": " + e.getMessage());
		bean.setSuccess(false);
	}

	public static void copyFile(File sourceFile, File destinationFile) throws IOException {
		// Create InputStream and OutputStream
		try (InputStream in = new FileInputStream(sourceFile);
				OutputStream out = new FileOutputStream(destinationFile)) {

			byte[] buffer = new byte[4096]; // Buffer size
			int bytesRead;

			// Read from the source file and write to the destination file
			while ((bytesRead = in.read(buffer)) != -1) {
				out.write(buffer, 0, bytesRead);
			}
			System.out.println("File copied successfully.");
		}
	}
	
	public int checkFileExists(String originalPath, String argv) throws IOException {
		int flag = 0;
		try {
			File directory = new File(originalPath);
			String[] flist = directory.list();

			if (flist == null) {
				System.out.println("Empty directory.");
			} else {
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}
			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

}
