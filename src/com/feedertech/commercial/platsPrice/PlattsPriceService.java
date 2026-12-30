package com.feedertech.commercial.platsPrice;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface PlattsPriceService {

	boolean addport(String port);
	
	public List<SelectivityBean> getPlatsPortList();
	
	boolean insertPlattsPrice(PlattsPriceBean plattsPriceBean);
	
	List<PlattsPriceBean> getPlattsPriceList(String finYear);
	
	PlattsPriceBean getPlattsPrice(String plattsPriceRefId);
	
	boolean updateplattsPrice(PlattsPriceBean plattsPriceBean);

	boolean deleteplattsPrice(String plattsPriceRefId);
	
	public PlattsPriceResultBean sendMail(PlattsPriceBean plattsPriceBean,String path);
	
	List<PlattsPriceBean> search(  PlattsPriceBean plattsPriceBean);

	public String excelExport(String path,PlattsPriceBean plattsPriceBean) throws CustomException, IOException, Exception;

	String uploadFile(MultipartFile file);
}
