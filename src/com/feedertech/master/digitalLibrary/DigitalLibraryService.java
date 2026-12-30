package com.feedertech.master.digitalLibrary;

import java.util.List;

public interface DigitalLibraryService {

	List<DigitalLibraryBean> menuList();

	boolean saveMenu(DigitalLibraryBean bean);

	List<DigitalLibraryBean> subMenuList(String menuId);

	boolean saveSubFolder(DigitalLibraryBean bean);

	boolean update(DigitalLibraryBean bean);

	boolean deleteFolder(int folderId);

	boolean uploadFile(DigitalLibraryBean objDigitalLibraryBean);

	List<DigitalLibraryBean> getFilesAvail(String menuId);

	boolean pasteFile(int menuId, String fileName);

}
