package com.feedertech.master.serviceProfileNew;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;

import javax.imageio.ImageIO;

import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;



@RestController
@RequestMapping("app/serviceProfileNew")
public class ServiceProController {
	
	@Value("${report.export.files.absolutePath}")
	private String servicefilePath;
	
	private String ServicePath;
	@Autowired
	private ServiceProService serviceProService;
	
	@Autowired
	private ServiceProDAO serviceProDAO;

	
	 @RequestMapping(value = "/serviceList", method = RequestMethod.GET)
	    public ServiceProfileResultBean getAgentList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) {
		 ServiceProfileResultBean resultBean = new ServiceProfileResultBean();
	        try {
	            resultBean.setServicelist(serviceProService.getserviceList(limit, offset));
	            resultBean.setSuccess(true);
	        } catch (Exception e) {
	            e.printStackTrace();
	            resultBean.setSuccess(false);
	            resultBean.setMessage("Error retrieving agent list.");
	        }
	        return resultBean;
	    }
	    
	
	 @RequestMapping("/uploadfile")
	 public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file, @RequestParam String actionFlag) {
	        ServiceProfileResultBean resultBean = new ServiceProfileResultBean();
	        String message;

	        try {
	            if (!file.isEmpty()) {
	                String fileName = file.getOriginalFilename();
	                if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {

	                    message = serviceProService.uploadFile(file, actionFlag);

	                    String userId = ((UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUserId();
	                    String filepath = ServicePath + "ServiceProfile/" + userId;
	                    String fullPath = filepath + "/" + file.getOriginalFilename();

	                    File directory = new File(filepath);
	                    if (!directory.exists()) directory.mkdirs();

	                    File convFile = new File(fullPath);
	                    try (FileOutputStream fos = new FileOutputStream(convFile)) {
	                        fos.write(file.getBytes());
	                    }

	                    serviceProService.SaveuploadFile(file, fullPath);

	                    resultBean.setSuccess(message.contains("successfully"));
	                    resultBean.setMessage(message);

	                } else {
	                    resultBean.setSuccess(false);
	                    resultBean.setMessage("Not a valid file format");
	                }
	            } else {
	                resultBean.setSuccess(false);
	                resultBean.setMessage("File content is empty");
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            resultBean.setMessage("Upload failed: " + e.getMessage());
	            return new ResponseEntity<>(resultBean, HttpStatus.INTERNAL_SERVER_ERROR);
	        }

	        return new ResponseEntity<>(resultBean, HttpStatus.OK);
	    }
	
		@RequestMapping("/editList")
		public ServiceProBean getBySlNo(@RequestParam("slno") int slno) {
			ServiceProBean bean = new ServiceProBean();
			try {
				bean = serviceProService.getServiceProfileBySlNo(slno);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return bean;

		}

	@RequestMapping("/updateservicepro")
	public ServiceProfileResultBean updateServiceProfile(@RequestBody ServiceProBean serviceProBean) {
		ServiceProfileResultBean bean = new ServiceProfileResultBean();
		try {
			bean  = serviceProService.updateServiceProfile(serviceProBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}

	@RequestMapping("/addservicepro")
	public ServiceProfileResultBean addServiceProfile(@RequestBody ServiceProBean serviceProBean) {
		ServiceProfileResultBean bean = new ServiceProfileResultBean();

		try {
			bean = serviceProService.insertServiceProfile(serviceProBean);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return bean;

	}
	
	
	@RequestMapping("/uploadImageBlob")
	public @ResponseBody ServiceProfileResultBean uploadImageAsBlob(@RequestParam("file") MultipartFile file,@RequestParam("serviceCode") String sectorCode) throws CustomException {
		ServiceProfileResultBean resultBean = new ServiceProfileResultBean();
		try {
			// Step 1: Resize
			BufferedImage originalImage = ImageIO.read(file.getInputStream());
			int width = 730, height = 450;
			BufferedImage resizedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
			Graphics2D g = resizedImage.createGraphics();
			g.drawImage(originalImage, 0, 0, width, height, null);
			g.dispose();

			// Step 2: Convert to byte[]
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			String extension = FilenameUtils.getExtension(file.getOriginalFilename()).toLowerCase();
			if (!(extension.equals("jpg") || extension.equals("jpeg") || extension.equals("png"))) {
				throw new IllegalArgumentException("Only JPG/PNG files are allowed.");
			}
			ImageIO.write(resizedImage, extension.equals("png") ? "png" : "jpg", baos);
			byte[] imageBlob = baos.toByteArray();

			String filepath = servicefilePath + "ServiceProfile/" + sectorCode;

			String path = filepath + "/" + file.getOriginalFilename();

			File directory = new File(filepath);
			if (!directory.exists()) {
				directory.mkdirs();

			}
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();

			// Step 3: Store in DB
			resultBean = serviceProService.saveImageBlob(sectorCode, file.getOriginalFilename(), extension,imageBlob,filepath);

			resultBean.setSuccess(true);
			resultBean.setMessage("Image uploaded as BLOB successfully.");
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
			resultBean.setMessage("Failed to upload image: " + e.getMessage());
		}
		return resultBean;
	}
	
	@RequestMapping("/getImageBlob")
	public ResponseEntity<byte[]> getImageBlob(@RequestParam("sectorCode") String sectorCode) {
	    byte[] imageBlob = serviceProDAO.fetchImageBlob(sectorCode);

	    HttpHeaders headers = new HttpHeaders();
	    headers.setContentType(MediaType.IMAGE_JPEG); // or IMAGE_PNG if PNG
	    return new ResponseEntity<>(imageBlob, headers, HttpStatus.OK);
	}
	
	@RequestMapping(value = "/deleteFiles")
	public @ResponseBody boolean deleteFile(@RequestBody ServiceProBean bean) {
		boolean isdeleted = false;
		try {
			isdeleted = serviceProService.deleteFile(bean);
			isdeleted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isdeleted;

	}

}
