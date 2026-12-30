package com.feedertech.operations.loading.ITTFormat;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;


public interface ITTFormatService {

	ITTFormatResultBean uploadfile(MultipartFile file);

	 List<ITTFormatBean> list(ITTFormatBean bean);

	ITTFormatResultBean bulkDelete(List<ITTFormatBean> littformatBean);
	
	public void excellexport(ITTFormatBean bean, String filepath, String fileNme);
 
 
}
