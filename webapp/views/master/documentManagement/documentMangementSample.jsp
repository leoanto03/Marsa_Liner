

		<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-list" st-persist="docManagementTable"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<!-- <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> -->
		<%@include file="/views/layout/panel-header.jsp"%>
		<!-- </div> -->
<script src="https://code.jquery.com/ui/1.11.1/jquery-ui.min.js"></script>

<link rel="stylesheet" href="https://code.jquery.com/ui/1.11.1/themes/smoothness/jquery-ui.css" />
<style>

.ngdialog.ngdialog-theme-default .ngdialog-content {
   
       width: 80% !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
<%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
  <div class="panel-body">
   <form name="userLogForm" method="post" class="form-horizontal" novalidate>
    <div class="row pl2pc pr10pc">
     <div class="col-md-1" style="font-size: 15px;font-weight: bold;cursor: pointer;" ng-if="!mainPage" data-ng-click="loadHomePage()">
     <span> <i class="fa fa-home  text" data-toggle="tooltip" title="Home"
		></i>
	</span>
    <span> Home</span>
     </div>
     <div class="col-md-1" style="font-size: 15px;font-weight: bold;cursor: pointer;    pointer-events: none;
    opacity: 0.5;" ng-if="mainPage">
     <span> <i class="fa fa-home  text" data-toggle="tooltip" title="Home" ></i>
	</span>
    <span> Home</span>
     </div>
     <div class="col-md-1" style="font-size: 15px;font-weight: bold; cursor: pointer;" data-ng-click="openFolderModal()">
     <span> <i class="fa fa-plus  text" data-toggle="tooltip" title="Folder"
		></i>
	</span>
    <span> Folder</span>
     </div>
     
      <div class="col-md-2" style="font-size: 15px;font-weight: bold; cursor: pointer;" data-ng-click="openProtectedFolderModal()" ng-if='showProtected'>
     <span> <i class="fa fa-plus  text" data-toggle="tooltip" title="Protected Folder"
		></i>
	</span>
    <span> Protected Folder</span>
     </div>
     
     <div class="col-md-1" style="font-size: 15px;font-weight: bold; cursor: pointer;"  ng-if="!mainPage" data-ng-click="loadPreviousFolder()">
     <span> <i class="fa fa-arrow-left" data-toggle="tooltip" title="Back"
		></i>
	</span>
    <span> Back</span>
     </div>
     
     <div class="col-md-1" style="font-size: 15px;font-weight: bold; cursor: pointer; pointer-events: none;
    opacity: 0.5;"  ng-if="mainPage">
     <span> <i class="fa fa-arrow-left" data-toggle="tooltip" title="Back" ></i>
	</span>
    <span> Back</span>
     </div>
     
     <div class="col-md-2" style="font-size: 15px;font-weight: bold; cursor: pointer;" onclick="document.getElementById('fileinput').click();">
     <span> <i class="fa fa-upload  text" data-toggle="tooltip" title="Upload"></i>
	</span>
	<input id="fileinput" type="file" name="name" style="display: none;" onchange="angular.element(this).scope().uploadFile(this)"/>
    <span> Upload</span>
     </div>
     
    <div class="col-md-3" style="font-size: 15px;font-weight: bold; cursor: pointer;    margin-left: -83px;" data-ng-click="openFolderLibrary()">
     <span> <i class="fa fa-folder-open" data-toggle="tooltip" title="Upload"
		></i>
	</span>
    <span> Change Folder Icon 
    
    </span>
    
    </div>
    
   
<div id="dialog" style="display: none">
     </div>
    
    <!-- /row -->
   
   </form>
   </div>
   </div>
   <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	  <div class="panel-heading panel-heading-list  font-bold">
  
<%-- 		<%@include file="/views/templates/panel-header.jsp"%>
 --%> </div>
<div class="panel-body float-left padding-0" style="width: 100%">
  <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="sorting width_25" st-sort="fileName">Name</th>
      <th class="sorting width_8" st-sort="fileSize">Size</th>
        <th class="sorting width_15" st-sort="createdOn">Last Modified</th>
       <th class="sorting width_15" st-sort="file_type">Type</th>
       <th class=" width_8" style="text-align:center">Action</th>
       
       
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(tIndex, fileList) in displayedCollection"  ng-if="fileList.protect == false">
       <td style="cursor: pointer; " ng-if="fileList.file_type == 'Folder'" ng-dblclick="openSubFolder(fileList.fileId,fileList.parent,fileList.parentFileId)">
       <img   ng-src="{{fileList.fileIcon}}" style="padding: 0px 8px 0px 0px; height: 40px;">
 
       {{fileList.fileName}}</td>
       
        
       
     <!--  <td style="cursor: pointer; " ng-if="fileList.file_type != 'Folder'" ng-click="downloadUploadedFile(tIndex)"> --> 
     <td style="cursor: pointer; " ng-if="fileList.file_type != 'Folder'" ng-click="openFileSample(fileList.filePath)"> 
       <img   ng-src="{{fileList.fileIcon}}" style="padding: 0px 8px 0px 0px; height: 40px;">
       <a id="fileExport{{tIndex}}" style="display:none"
href="{{fileList.filePath}}"
download="{{fileList.fileName}}.{{fileList.file_type}}" ></a>
       {{fileList.fileName}}</td>
       <td>{{fileList.fileSize}} {{fileList.fileSizeName}}</td>
       <td>{{fileList.createdOn}}</td>
       <td>{{fileList.file_type}}</td>
     
       <td class=" td-actions text-center"  > 
       							<security:authorize access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa fa fa-pencil-square-o text-success text" data-toggle="tooltip" title="Rename" style="    font-size: 19px;"
										data-ng-click="openRenameModal(fileList.fileId,fileList.fileName)"></i>
									</span>
								</security:authorize>  
								<security:authorize access="hasRole('${form_code}_${delete}')"> 
									<span> <i class="fa fa-trash-o text-danger-dker text" data-toggle="tooltip" title="Delete" style="    font-size: 19px;"
										data-ng-click="deleteFile(fileList.fileId,fileList.parent,fileList.protect,fileList.password)"></i>
									</span>
		 						</security:authorize>
		 </td> 
		 
		 
      </tr>
      
      
      
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(tIndex, fileList) in displayedCollection" ng-if="fileList.protect == true && showProtected">
     
       
        <td style="cursor: pointer; " ng-dblclick="openProtectPassword(fileList.password,fileList.fileId,fileList.parent,fileList.parentFileId)">
     <img  src="img/lock.png" style=" height: 27px;position: absolute;margin-top: 6px;opacity: 1;left: 49px;"> 
       <img   ng-src="{{fileList.fileIcon}}" style="padding: 0px 8px 0px 0px; height: 40px;opacity: 0.6;position: relative;">
 
       {{fileList.fileName}}</td>
       
       <td style="cursor: pointer; " ng-if="fileList.file_type != 'Folder'" ng-click="downloadUploadedFile(tIndex)">
       <img   ng-src="{{fileList.fileIcon}}" style="padding: 0px 8px 0px 0px; height: 40px;">
       <a id="fileExport{{tIndex}}" style="display:none"
href="{{fileList.filePath}}"
download="{{fileList.fileName}}.{{fileList.file_type}}" ></a>
       {{fileList.fileName}}</td>
       <td>{{fileList.fileSize}} {{fileList.fileSizeName}}</td>
       <td>{{fileList.createdOn}}</td>
       <td>{{fileList.file_type}}</td>
   
		 
		   <td class=" td-actions text-center" > 
       							<security:authorize access="hasRole('${form_code}_${modify}')">
									<span> <i class="fa fa fa-pencil-square-o text-success text" data-toggle="tooltip" title="Rename" style="    font-size: 19px;"
										data-ng-click="openRenameModal(fileList.fileId,fileList.fileName)"></i>
									</span>
								</security:authorize>  
								<security:authorize access="hasRole('${form_code}_${delete}')"> 
									<span> <i class="fa fa-trash-o text-danger-dker text" data-toggle="tooltip" title="Delete" style="    font-size: 19px;"
										data-ng-click="deleteFile(fileList.fileId,fileList.parent,fileList.protect,fileList.password)"></i>
									</span>
		 						</security:authorize>
		 						
		 </td> 
      </tr>
     </tbody>
    </table>
 <footer class="panel-footer panel-footer-list" style="padding:0px;">
				    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>

			</footer>
  </div>
  <!-- /panel-body -->
  <!-- wrapper-md -->
 </div>
 <!-- Panel Body close -->
</div>
</div>
</div>
</div>


<script type="text/ng-template" id="protectPassword">
<div class="modal-header" style="text-align: center;
    font-size: 17px;
    color: white;
    background-color: #08082c;border-radius: 5px 5px 0px 0px;">Protected Password</div>
<div>

 <div class="row"  style="margin:0px;    margin-top: 15px; margin-bottom:15px" >
 <div class="col-sm-12 col-md-12 col-lg-12 ">

<div class="form-group">
<label class="col-md-3 control-label" style=" margin-top: 10px;margin-left: -13px;">Enter Protected Password</label>
<div class="col-md-8"> <input type="password" class="form-control input-sm"  name="protectedPassword" message-id="protectedPassword" style="text-align: left;" id=protectedPassword ng-model="protectPassword"></div>
</div>
</div>

</div>

 </div>


  <div class="modal-footer" style="    text-align: center;">
   <button class="btn btn-info" type="button" ng-click="protectedPassword(protectPassword)">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
	
  </div>
 </script>
 
 
<script type="text/ng-template" id="addProtectedFolder">
<div class="modal-header" style="text-align: center;
    font-size: 17px;
    color: white;
    background-color: #08082c;border-radius: 5px 5px 0px 0px;">Protected Folder</div>
<div>

 <div class="row"  style="margin:0px;    margin-top: 15px; margin-bottom:15px" >
 <div class="col-sm-12 col-md-12 col-lg-12 ">

<div class="form-group">
<label class="col-md-2 control-label" style=" margin-top: 10px;margin-left: -13px;">Enter Folder Name</label>
<div class="col-md-9"> <input type="text" class="form-control input-sm"  name="protectedFolderName" message-id="protectedFolderName" style="text-align: left;" id=protectedFolderName ng-model="newProtectedFolderName1"></div>
</div>
</div>
<br>
<br>
<br>
<div class="form-group">
<label class="col-md-2 control-label" style=" margin-top: 10px;">Enter Password</label>
<div class="col-md-9"><input type="password" class="form-control input-sm"  name="protectedPassword" message-id="protectedPassword" style="text-align: left;" id=protectedPassword ng-model="newProtectedPassword1"></div>
</div>
</div>

 </div>



  <div class="modal-footer" style="    text-align: center;">
   <button class="btn btn-info" type="button" ng-click="addProtectedNewFolder(newProtectedFolderName1,newProtectedPassword1)">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
	
  </div>
 </script>


<script type="text/ng-template" id="addFolder">
 <div class="modal-header"> Enter Folder Name</div>
  <div class="row">
   <div class="col-lg-11" style="    margin-left: 10px;">
   <input type="text" class="form-control input-sm"  name="folderName" message-id="folderName" style="text-align: left;" id=folderName ng-model="newFolderName1">
   
   </div> 
  </div>
  <div class="modal-footer">
   <button class="btn btn-info" type="button" ng-click="addNewFolder(newFolderName1)">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
	<div id="btnRowDivIdsamp"> </div>
	</div>
  </div>
 </script>
 
 <script type="text/ng-template" id="renameFolder">
 <div class="modal-header"> Enter Folder Name</div>
  <div class="row">
   <div class="col-lg-11" style="    margin-left: 10px;">
   <input type="text" class="form-control input-sm"  name="folderName" message-id="folderName" style="text-align: left;" id=folderName ng-model="renameFolder1">
   
   </div> 
  </div>
  <div class="modal-footer">
   <button class="btn btn-info" type="button" ng-click="renameFolder(renameFolder1)">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
	<div id="btnRowDivIdsamp"> </div>
	</div>
  </div>
 </script>
 
  <script type="text/ng-template" id="passwordCheck">
 <div class="modal-header"> Enter Password</div>
  <div class="row">
   <div class="col-lg-11" style="    margin-left: 10px;">
   <input type="password" class="form-control input-sm"  name="chkpassword" message-id="chkpassword" style="text-align: left;" id=chkpassword ng-model="chkpassword">
   
   </div> 
  </div>
  <div class="modal-footer">
   <button class="btn btn-info" type="button" ng-click="CheckPassword(chkpassword)">Delete</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
	<div id="btnRowDivIdsamp"> </div>
	</div>
  </div>
 </script>

 
 
 <script type="text/ng-template" id="renameProtectedFolder">
<div class="modal-header" style="text-align: center;
    font-size: 17px;
    color: white;
    background-color: #08082c;border-radius: 5px 5px 0px 0px; "  ng-if='!enablePassword'>Rename Protected Folder</div>
<div class="modal-header" style="text-align: center;
    font-size: 17px;
    color: white;
    background-color: #08082c;border-radius: 5px 5px 0px 0px; "  ng-if='enablePassword'> Change Password</div>
<div>

 <div class="row"  style="margin:0px;    margin-top: 15px; margin-bottom:15px" >
 <div class="col-sm-12 col-md-12 col-lg-12 ">

<div class="form-group" ng-if='!enablePassword'>
<label class="col-md-2 control-label" style=" margin-top: 10px;margin-left: -13px;">Enter Folder Name</label>
<div class="col-md-9"> <input type="text" class="form-control input-sm"  name="folderName" message-id="folderName" style="text-align: left;" id=folderName ng-model="renameFolder1"></div>
</div>
<br>
<br>

<div class="form-group" ng-if='enablePassword'>
<label class="col-md-2 control-label" style=" margin-top: 10px;margin-left: -13px;">Old Password</label>
<div class="col-md-9"> <input type="text" class="form-control input-sm"  name="oldPass" message-id="oldPass" style="text-align: left;" id=oldPass ng-model="oldPass"></div>
</div>
<br>
<br>

<div class="form-group" ng-if='enablePassword'>
<label class="col-md-2 control-label" style=" margin-top: 10px;margin-left: -13px;">New Password</label>
<div class="col-md-9"> <input type="text" class="form-control input-sm"  name="newPass" message-id="newPass" style="text-align: left;" id=newPass ng-model="newPass"></div>
</div>



</div>
</div>
 </div>



  <div class="modal-footer" style="    text-align: center;">
  <button class="btn btn-info" type="button" ng-click="renameProtectedFolder(renameFolder1)">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
  <!-- <button class="btn btn-primary" ng-click="changePassword()" ng-if='!enablePassword'>Change Password</button>
<button class="btn btn-primary" ng-click="updatePassword(oldPass,newPass)" ng-if='enablePassword'>Update Password</button>-->
	
  </div>
 </script>
 
 
 
 
 
  <script type="text/ng-template" id="FolderLibrary">
 <div class="modal-header"> Choose Folder Image</div>
<div>
  <div class="row" ng-repeat="folderlist in FolderLibraryList" style="margin:0px;    margin-top: 15px; margin-bottom:15px" ng-if="$index % 4 == 0">

 <div class="col-lg-3" ng-if="FolderLibraryList[$index].filePath">
 <input type="checkbox" ng-model="FolderLibraryList[$index].setDefault" ng-change="selectFolderImage($index,FolderLibraryList[$index].fileId)">
   <img   ng-src="{{FolderLibraryList[$index].filePath}}" style="padding: 0px 8px 0px 0px;height: 40px;
    width: 55px;"> {{FolderLibraryList[$index].fileName}}
</div>
<div class="col-lg-3" ng-if="FolderLibraryList[$index+1].filePath" >
<input type="checkbox" ng-model="FolderLibraryList[$index+1].setDefault" ng-change="selectFolderImage($index+1,FolderLibraryList[$index+1].fileId)">
   <img   ng-src="{{FolderLibraryList[$index+1].filePath}}" style="padding: 0px 8px 0px 0px; height: 40px;
    width: 55px;"> {{FolderLibraryList[$index+1].fileName}}
</div>
<div class="col-lg-3" ng-if="FolderLibraryList[$index+2].filePath">
<input type="checkbox" ng-model="FolderLibraryList[$index+2].setDefault" ng-change="selectFolderImage($index+2,FolderLibraryList[$index+2].fileId)">
   <img   ng-src="{{FolderLibraryList[$index+2].filePath}}" style="padding: 0px 8px 0px 0px; height: 40px;
    width: 55px;"> {{FolderLibraryList[$index+2].fileName}}
</div>
<div class="col-lg-3" ng-if="FolderLibraryList[$index+3].filePath" >
<input type="checkbox" ng-model="FolderLibraryList[$index+3].setDefault" ng-change="selectFolderImage($index+3,FolderLibraryList[$index+3].fileId)">
   <img   ng-src="{{FolderLibraryList[$index+3].filePath}}" style="padding: 0px 8px 0px 0px; height: 40px;
    width: 55px;"> {{FolderLibraryList[$index+3].fileName}}
</div>

  </div>
</div><br>

  <div class="modal-footer" style="    text-align: center;">
   <button class="btn btn-info" type="button" ng-click="SaveFolderImage()">Save</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
	
  </div>
 </script>

