package com.feedertech.finance.FreightmanifestStack;
import java.util.List;

public interface FreightmanifestStackDAO {

	
	

	public List<FreightmanifestStackBean> List()  throws Exception;


	
	public List<FreightmanifestStackBean> searchportDtl(FreightmanifestStackBean objFreightmanifestStackBean) throws Exception;

}
