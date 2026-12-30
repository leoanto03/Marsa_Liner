package com.feedertech.commercial.platsPrice;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface PlattsPriceDao {

	boolean addport(String port);
	
	List<SelectivityBean> getPlatsPortList();
	
	boolean insertPlattsPrice(PlattsPriceBean plattsPriceBean);
	
	List<PlattsPriceBean> getPlattsPriceList(String finYear);
	
	PlattsPriceBean getPlattsPrice(String plattsPriceRefId);
	
	boolean updateplattsPrice(PlattsPriceBean plattsPriceBean);

	boolean deleteplattsPrice(String plattsPriceRefId);
	
	public PlattsPriceResultBean sendMail(PlattsPriceBean plattsPriceBean,String path);

	List<PlattsPriceBean> search(PlattsPriceBean plattsPriceBean);

	String insertUploadData(List<PlattsPriceBean> plattslist);



}
