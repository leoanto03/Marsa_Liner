package com.feedertech.master.digitalLibrary;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DigitalLibraryServiceImpl implements DigitalLibraryService {

	@Autowired
	DigitalLibraryDAO objDigitalLibraryDAO;

	@Override
	public List<DigitalLibraryBean> menuList() {
		// TODO Auto-generated method stub
		return objDigitalLibraryDAO.menuList();
	}

	@Override
	public boolean saveMenu(DigitalLibraryBean bean) {
		// TODO Auto-generated method stub
		return objDigitalLibraryDAO.saveMenu(bean);
	}

	@Override
	public List<DigitalLibraryBean> subMenuList(String menuId) {
		// TODO Auto-generated method stub
		return objDigitalLibraryDAO.subMenuList(menuId);
	}

	@Override
	public boolean saveSubFolder(DigitalLibraryBean bean) {
		// TODO Auto-generated method stub
		return objDigitalLibraryDAO.saveSubFolder(bean);
	}

	@Override
	public boolean update(DigitalLibraryBean bean) {
		// TODO Auto-generated method stub
		return objDigitalLibraryDAO.update(bean);
	}

	@Override
	public boolean deleteFolder(int folderId) {
		// TODO Auto-generated method stub
		return objDigitalLibraryDAO.deleteFolder(folderId);
	}

	@Override
	public boolean uploadFile(DigitalLibraryBean objDigitalLibraryBean) {
		// TODO Auto-generated method stub
		return objDigitalLibraryDAO.uploadFile(objDigitalLibraryBean);
	}

	@Override
	public List<DigitalLibraryBean> getFilesAvail(String menuId) {
		// TODO Auto-generated method stub
		return objDigitalLibraryDAO.getFilesAvail(menuId);
	}

	@Override
	public boolean pasteFile(int menuId, String fileName) {
		// TODO Auto-generated method stub
		return objDigitalLibraryDAO.pasteFile(menuId, fileName);
	}

}
