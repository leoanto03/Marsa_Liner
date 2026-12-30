package com.feedertech.master.digitalLibrary;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DigitalLibraryResultBean extends BasicResultBean implements Serializable {

	private List<DigitalLibraryBean> menuList;
	private List<DigitalLibraryBean> subMenuList;
	private List<DigitalLibraryBean> fileList;

	public List<DigitalLibraryBean> getFileList() {
		return fileList;
	}

	public void setFileList(List<DigitalLibraryBean> fileList) {
		this.fileList = fileList;
	}

	public List<DigitalLibraryBean> getMenuList() {
		return menuList;
	}

	public void setMenuList(List<DigitalLibraryBean> menuList) {
		this.menuList = menuList;
	}

	public List<DigitalLibraryBean> getSubMenuList() {
		return subMenuList;
	}

	public void setSubMenuList(List<DigitalLibraryBean> subMenuList) {
		this.subMenuList = subMenuList;
	}

}
