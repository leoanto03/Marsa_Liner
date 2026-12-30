

		<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-list" st-persist="docManagementTable"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<!-- <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> -->
		
		<%@include file="/views/layout/panel-header.jsp"%>
		<!-- </div> -->

<style>

.ngdialog.ngdialog-theme-default .ngdialog-content {
   
       width: 80% !important;
}

.fsbh-content {
margin:15px 20px;
}

.folder-side-bar-header {
	display:flex;
	gap:5px;
}
.sub-folder {
margin-left:20px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
<%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
  <div class="panel-body">
   <form name="userLogForm" method="post" class="form-horizontal" novalidate>
    <div class="row pl4pc pr12pc">
     <div class="col-md-5" style="font-size: 15px;font-weight: bold;cursor: pointer;" ng-if="!mainPage">
     <span  data-ng-click="loadHomePage()"> <i class="fa fa-home  text" data-toggle="tooltip" title="Home"
		></i>
	</span>
    <span  data-ng-click="loadHomePage()"> Home</span>
    
    

	<span ng-repeat="(index, id) in tempStorageId track by $index">
	    <i class="fa fa-arrow-right" style="margin: auto 5px"></i>
	    <!-- Disable the last index -->
	    <span 
	        data-ng-click="index !== tempStorageId.length - 1 && goToParticular(index)" 
	        ng-class="{'disabled': index === tempStorageId.length - 1}">
	        {{ tempStorageName[index] }}
	    </span>
	</span>
	<style>
		.disabled {
		    pointer-events: none; /* Disable interaction */
		    opacity: 0.5; /* Reduce visibility */
		    cursor: not-allowed; /* Show non-clickable cursor */
		}
		
		.sidebar-hidden {
            transform: translateX(-100%);
            opacity: 0;
        }

        .content-area {
            flex-grow: 1;
            background: white;
            padding: 20px;
        }

        .close-btn {
            background: red;
            color: white;
            padding: 5px 10px;
            border: none;
            cursor: pointer;
            position: absolute;
            top: 10px;
            right: 10px;
        }
        
	</style>
	    
	
    
    
    
     
    
    
     </div>
     <div class="col-md-5" style="font-size: 15px;font-weight: bold;cursor: pointer;    pointer-events: none;
    opacity: 0.5;" ng-if="mainPage">
     <span> <i class="fa fa-home  text" data-toggle="tooltip" title="Home" ></i>
	</span>
    <span> Home</span>
    
   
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
     
     <!-- File Upload -->
     <div class="col-md-1" style="font-size: 15px;font-weight: bold; cursor: pointer;" ng-if="!mainPage && (isAdmin || hasEditAccess || (userDeptId == currentFolderDeptId))" onclick="document.getElementById('fileinput').click();">
      	<span>
      		<i class="fa fa-upload  text" data-toggle="tooltip" title="Upload File"></i>
		</span> 
		<input id="fileinput" type="file" name="name" style="display: none;" onchange="angular.element(this).scope().uploadFile(this)" /> 
		<span> Upload</span>
      </div>
      
      <div class="col-md-1" style="font-size: 15px;font-weight: bold;pointer-events: none;opacity: 0.5;" ng-if="mainPage || (!isAdmin && ( !hasEditAccess && (userDeptId != currentFolderDeptId)))">
      	<span>
      		<i class="fa fa-upload  text" data-toggle="tooltip" title="Upload File"></i>
		</span> Upload
      </div>
     
     <!-- Add New Folder -->
     <div class="col-md-1" style="font-size: 15px;font-weight: bold;pointer-events: none;opacity: 0.5;"  ng-if="(mainPage && !isAdmin) || (!isAdmin && ( !hasEditAccess && (userDeptId != currentFolderDeptId)))">
     	<span> <i class="fa fa-plus  text" data-toggle="tooltip" title=" Add New Folder"></i></span>
    	<span> Folder</span>
     </div>
     
     <div class="col-md-1" style="font-size: 15px;font-weight: bold; cursor: pointer;" data-ng-click="openFolderModal()" ng-if="(mainPage && isAdmin) || (!mainPage && (isAdmin || hasEditAccess || (userDeptId == currentFolderDeptId)))">
     	<span> <i class="fa fa-plus  text" data-toggle="tooltip" title="Add New Folder"></i></span>
    	<span> Folder</span>
     </div>
     
     
      <!-- <div class="col-md-1" style="font-size: 15px;font-weight: bold; cursor: pointer;" pointer-events: none;
    opacity: 0.5;" ng-if="!mainPage &&  hasEditAccess && ((userDeptId == currentFolderDeptId) || isAdmin)" onclick="document.getElementById('fileinput').click();">
      	<span>
      		<i class="fa fa-upload  text" data-toggle="tooltip" title="Upload"></i>
		</span> 
		<input id="fileinput" type="file" name="name" style="display: none;"
									onchange="angular.element(this).scope().uploadFile(this)" /> 
		<span> Upload</span>
      </div>
      
      <div class="col-md-1" style="font-size: 15px;font-weight: bold; cursor: pointer;" pointer-events: none;
    opacity: 0.5;" ng-if="mainPage  || (!mainPage  && ((userDeptId != currentFolderDeptId) && !hasEditAccess) && !isAdmin)">
      	<span>
      		<i class="fa fa-upload  text" data-toggle="tooltip" title="Upload" style="opacity:0.5"></i>
		</span> 
		<input id="fileinput" type="file" name="name" style="display: none;"
									onchange="angular.element(this).scope().uploadFile(this)" /> 
		<span pointer-events: none;
    opacity: 0.5;" ng-if="mainPage || (!mainPage  && ((userDeptId != currentFolderDeptId)) && !isAdmin)" style = "opacity:0.5;cursor:pointer;"> Upload</span>
      </div> -->
      
     
     <!-- <div class="col-md-1" style="font-size: 15px;font-weight: bold;opacity: 0.5;"  ng-if="(!isAdmin && (mainPage ||  (userDeptId != currentFolderDeptId) && !hasEditAccess))">
     <span> <i class="fa fa-plus  text" data-toggle="tooltip" title="Folder"
		></i>
	</span>
    <span> Folder1</span>
     </div>
     
     <div class="col-md-1" style="font-size: 15px;font-weight: bold; cursor: pointer;" data-ng-click="openFolderModal()" ng-if="(mainPage && isAdmin)">
     <span> <i class="fa fa-plus  text" data-toggle="tooltip" title="Folder"
		></i>
	</span>
    <span> Folder2</span>
     </div>
     
     <div class="col-md-1" style="font-size: 15px;font-weight: bold; cursor: pointer;" data-ng-click="openFolderModal()" ng-if="!mainPage  && ((userDeptId == currentFolderDeptId) || hasEditAccess || isAdmin ) ">
     <span> <i class="fa fa-plus  text" data-toggle="tooltip" title="Folder"
		></i>
	</span>
    <span> Folder3</span>
     </div> -->
     
      <div class="col-md-2" style="font-size: 15px;font-weight: bold; cursor: pointer;" data-ng-click="openProtectedFolderModal()" ng-if='showProtected'>
     <span> <i class="fa fa-plus  text" data-toggle="tooltip" title="Protected Folder"
		></i>
	</span>
    <span> Protected Folder</span>
     </div>
     
    
     
    
     
    <div class="col-md-2" style="font-size: 15px;font-weight: bold; cursor: pointer;" data-ng-click="openFolderLibrary()">
     <span> <i class="fa fa-folder-open" data-toggle="tooltip" title="Upload"
		></i>
	</span>
    <span> Change Folder Icon</span>
     </div>
     
     
      
     
     
    
    
    

    </div>
    <!-- /row -->
   
   </form>
   </div>
   </div>
   
  <div>
  
 <i class="fa fa-chevron-right open-btn" ng-click="openSideBar()" ng-class="{'open-btn-hidden': isSidebarVisible}" ng-if="false"></i>
 <i class="fa fa-chevron-left open-btn" ng-click="closeSideBar()" ng-class="{'open-btn-hidden': !isSidebarVisible}" ng-if="false"></i>
 <div class="split-container">
    <div class="folder-sidebar"  id="folderSidebar" ng-if="isSidebarVisible">
        <div class="folder-tree">
            <div ng-repeat="folder in folders" class="folder">
                <div class="folder-header" style="display:flex;justify-content:space-between">
                <div>
                    <i class="fa" ng-class="{'fa-folder': !folder.expanded, 'fa-folder-open': folder.expanded}"></i>
                    Document Library
                </div>
                <i class="fa fa-rotate-left reset-icon" ng-click="reset1()"></i>
               
                </div>
                <div class="sub-folder" ng-if="folder.expanded">
                    <div ng-repeat="subFolder in folder.subFolders" class="folder">
                        <div class="folder-header" ng-click="toggleFolder(subFolder)">
                            <i class="fa" ng-class="{'fa-folder': !subFolder.expanded, 'fa-folder-open': subFolder.expanded}"></i>
                            {{ subFolder.fileName }}
                        </div>
                        <div class="sub-folder" ng-if="subFolder.expanded">
                            <div ng-repeat="subSubFolder in subFolder.subFolders" class="folder">
                                <div class="folder-header" ng-click="toggleFolder(subSubFolder)">
                                    <i class="fa" ng-class="{'fa-folder': !subSubFolder.expanded, 'fa-folder-open': subSubFolder.expanded}"></i>
                                    {{ subSubFolder.fileName }}
                                </div>
                                <div class="sub-folder" ng-if="subSubFolder.expanded">
                                    <div ng-repeat="subSubFolder1 in subSubFolder.subFolders" class="folder">
                                        <div class="folder-header" ng-click="toggleFolder(subSubFolder1)">
                                            <i class="fa" ng-class="{'fa-folder': !subSubFolder1.expanded, 'fa-folder-open': subSubFolder1.expanded}"></i>
                                            {{ subSubFolder1.fileName }}
                                        </div>
                                        <div class="sub-folder" ng-if="subSubFolder1.expanded">
                                            <div ng-repeat="subSubFolder2 in subSubFolder1.subFolders" class="folder">
                                                <div class="folder-header" ng-click="toggleFolder(subSubFolder2)">
                                                    <i class="fa" ng-class="{'fa-folder': !subSubFolder2.expanded, 'fa-folder-open': subSubFolder2.expanded}"></i>
                                                    {{ subSubFolder2.fileName }}
                                                </div>
                                                <div class="sub-folder" ng-if="subSubFolder2.expanded">
                                            <div ng-repeat="subSubFolder3 in subSubFolder2.subFolders" class="folder">
                                                <div class="folder-header" ng-click="toggleFolder(subSubFolder3)">
                                                    <i class="fa" ng-class="{'fa-folder': !subSubFolder3.expanded, 'fa-folder-open': subSubFolder3.expanded}"></i>
                                                    {{ subSubFolder3.fileName }}
                                                </div>
                                                <div class="sub-folder" ng-if="subSubFolder3.expanded">
                                            <div ng-repeat="subSubFolder4 in subSubFolder3.subFolders" class="folder">
                                                <div class="folder-header" ng-click="toggleFolder(subSubFolder4)">
                                                    <i class="fa" ng-class="{'fa-folder': !subSubFolder4.expanded, 'fa-folder-open': subSubFolder4.expanded}"></i>
                                                    {{ subSubFolder4.fileName }}
                                                </div>
                                                <div class="sub-folder" ng-if="subSubFolder4.expanded">
                                            <div ng-repeat="subSubFolder5 in subSubFolder4.subFolders" class="folder">
                                                <div class="folder-header" ng-click="toggleFolder(subSubFolder5)">
                                                    <i class="fa" ng-class="{'fa-folder': !subSubFolder5.expanded, 'fa-folder-open': subSubFolder5.expanded}"></i>
                                                    {{ subSubFolder5.fileName }}
                                                </div>
                                                <!-- More nested folders if needed -->
                                            </div>
                                        </div>
                                                <!-- More nested folders if needed -->
                                            </div>
                                        </div>
                                                <!-- More nested folders if needed -->
                                            </div>
                                        </div>
                                                <!-- More nested folders if needed -->
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <div class="content-area" id="contentArea">
        <!-- Your main content goes here -->
  


   
   <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection" style="width: -webkit-fill-available;">
	  <div class="panel-heading panel-heading-list  font-bold">
  
		</div>
		<div class="panel-body float-left padding-0" style="width: 100%;overflow:hidden;">
		  <div class="table-responsive ">
		    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red;overflow-x:hidden;">
		     <thead class="dataTables-Main-Head">
		      <tr>
			      <th class="sorting width_25" st-sort="fileName">Name</th>
			      <th class="sorting width_8" st-sort="fileSize">Size</th>
			      <th class="sorting width_15" st-sort="modifiedOn">Create Date</th>
			      <th class="sorting width_15" st-sort="modifiedOn">Create By</th>
			      <th class="sorting width_15" st-sort="modifiedOn">Last Modified</th>
			      <th class="sorting width_15" st-sort="modifiedBy">Last Modified By</th>
			      <th class="sorting width_15" st-sort="file_type">Type</th>
			      <th class=" width_8" style="text-align:center">Action</th> 
		      </tr>
		     </thead>
		     <tbody class="dataTables-Main-Body">
		      <!-- <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(tIndex, fileList) in displayedCollection"  ng-if="fileList.protect == false" data-toggle="tooltip" 
		        [attr.title]="folder"> -->
		        <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" 
		    ng-repeat="(tIndex, fileList) in displayedCollection"  
		    ng-if="fileList.protect == false" 
		    tooltip
		    data-toggle="tooltip"
		    title="{{ (fileList.file_type === 'Folder' ? 'Folder Name: ' : 'File Name: ') + fileList.fileName + '\nCreated On: ' + fileList.createdOn + '\nCreated By: ' + fileList.name }}">
		
		        
		        <!-- 'Folder Name: ' + fileList.fileName + '\nCreated On: ' + fileList.createdOn + '\nCreated By: ' + fileList.createdBy -->
		       <td style="cursor: pointer; " ng-if="fileList.file_type == 'Folder'" ng-dblclick="openSubFolder(fileList.fileId,fileList.parent,fileList.parentFileId,fileList.fileName,fileList.dept)">
		       <img   ng-src="{{fileList.fileIcon}}" style="padding: 0px 8px 0px 10px; height: 40px;">
		 
		       {{fileList.fileName}}</td>
		       
		        
		       
		       <td style="cursor: pointer; " ng-if="fileList.file_type != 'Folder'" ng-click="downloadUploadedFile(tIndex)">
		       <img   ng-src="{{fileList.fileIcon}}" style="padding: 0px 8px 0px 10px; height: 40px;">
		       <a id="fileExport{{tIndex}}" style="display:none"
		href="{{fileList.filePath}}"
		download="{{fileList.fileName}}.{{fileList.file_type}}" ></a>
		       {{fileList.fileName}}</td>
		       <td>{{fileList.fileSize}} {{fileList.fileSizeName}}</td> 
		       <td>{{fileList.createdOn}}</td>
		       <td>{{fileList.createdBy}}</td>
		       <td>{{fileList.modifiedOn}}</td>
		       <td>{{fileList.modifiedBy}}</td>
		       <td>{{fileList.file_type}}</td>
		     
		       <td class=" td-actions text-center"  > 
		       <!-- hasChangeModify(fileList.createdBy) -->
		       <!-- for file view -->
		       <!-- <div  ng-click="openFileViewer(fileList)">View</div> -->
		       							<security:authorize access="hasRole('${form_code}_${modify}')">
											<span ng-if="isAdmin && (fileList.file_type == 'Folder')"> <i class="fa fa fa-pencil-square-o text-success text" data-toggle="tooltip" title="Access Modifier" style="color:blue;font-size: 19px;"
												data-ng-click="openAccessModifier(fileList.fileId)"></i>
											</span>
										</security:authorize>  
		
		       							<security:authorize access="hasRole('${form_code}_${modify}')">
											<span  ng-if="isAdmin"> <i class="fa fa fa-pencil-square-o text-success text" data-toggle="tooltip" title="Rename" style="    font-size: 19px;"
												data-ng-click="openRenameModal(fileList.fileId,fileList.fileName)"></i>
											</span>
										</security:authorize>  
										<security:authorize access="hasRole('${form_code}_${delete}')"> 
											<!-- <span  ng-if="isAdmin"> <i class="fa fa-trash-o text-danger-dker text" data-toggle="tooltip" title="Delete" style="    font-size: 19px;"
												data-ng-click="deleteFile(fileList.fileId,fileList.parent,fileList.protect,fileList.password,fileList.fileName)"></i>
											</span> -->
				 						</security:authorize>
				 </td> 
				 
				 
		      </tr>
		      
		      
		      
		       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(tIndex, fileList) in displayedCollection" ng-if="fileList.protect == true && showProtected">
		     
		       
		       <!--  <td style="cursor: pointer;display:flex; " ng-dblclick="openProtectPassword(fileList.password,fileList.fileId,fileList.parent,fileList.parentFileId,fileList.createdBy,fileList.fileName)">
		      	<div>
			       	<img   ng-src="{{fileList.fileIcon}}" style="padding: 0px 8px 0px 10px; height: 40px;opacity: 0.6;position: relative;">
			 		<img  src="img/lock.png" style=" height: 27px;position: inherit;margin-top: 6px;opacity: 1;left: -10px;margin-left:-50px">
		 		</div>
		 		<div>
		       		{{fileList.fileName}}
		      	</div>
		       	</td>
		        -->
		        <td style="cursor: pointer; display: flex; align-items: center; gap: 10px;"
    ng-dblclick="openProtectPassword(fileList.password,fileList.fileId,fileList.parent,fileList.parentFileId,fileList.createdBy,fileList.fileName)">
    
    <div style="position: relative; display: flex; align-items: center;">
        <img ng-src="{{fileList.fileIcon}}" 
             style="padding: 0px 8px 0px 10px; height: 40px; opacity: 0.6;">
        
        <img src="img/lock.png" 
             style="height: 27px; position: absolute; right: 20px; top: 8px; opacity: 1;">
    </div>

    <div style="white-space: nowrap; font-size: inherit;">
        {{fileList.fileName}}
    </div>
</td>
		        
		       <td style="cursor: pointer; " ng-if="fileList.file_type != 'Folder'" ng-click="downloadUploadedFile(tIndex)">
		       <img   ng-src="{{fileList.fileIcon}}" style="padding: 0px 8px 0px 0px; height: 40px;">
		       <a id="fileExport{{tIndex}}" style="display:none"
		href="{{fileList.filePath}}"
		download="{{fileList.fileName}}.{{fileList.file_type}}" ></a>
		       {{fileList.fileName}}</td>
		       <td>{{fileList.fileSize}} {{fileList.fileSizeName}}</td>
		       <td>{{fileList.modifiedOn}}</td>
		       <td>{{fileList.modifiedBy}}</td>
		       <td>{{fileList.file_type}}</td>
		   
				  
				   <td class=" td-actions text-center" > 	
				   										
				   	   
		       							<security:authorize access="hasRole('${form_code}_${modify}')">
											<!-- <span> <i class="fa fa fa-pencil-square-o text-success text" data-toggle="tooltip" title="Rename" style="    font-size: 19px;"
												data-ng-click="openRenameModal(fileList.fileId,fileList.fileName)"></i>
											</span> -->
										</security:authorize>  
										<%-- <security:authorize access="hasRole('${form_code}_${modify}')">
											<span> <i class="fa fa-pencil" data-toggle="tooltip" title="Reset Password" style="font-size:12px;color:green"
												data-ng-click="openResetPassword(fileList.fileId,fileList.fileName,fileList.protect,fileList.password,fileList.createdBy)"></i>
											</span>
										</security:authorize>  --%>
										
										<security:authorize access="hasRole('${form_code}_${delete}')"> 
											<!-- <span> <i class="fa fa-trash-o text-danger-dker text"
														data-toggle="tooltip" title="Delete"
														style="font-size: 19px;"
														data-ng-click="deleteFile(fileList.fileId,fileList.parent,fileList.protect,fileList.password,fileList.fileName)"></i>
													</span> -->
				 						</security:authorize>
				 						  
				 </td> 
		      </tr>
		       </tbody>
		    </table>
		 <footer class="panel-footer panel-footer-list" style="padding:0px; background-color: #dfdfdf; color:black">
		    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
					
					<style>
					
					
						.custom-color-4 .footable-page-arrow .fa {
		    color: #000000;
		}
		.panel-footer {
		    background-color: #dfdfdf;
		    border-color: #edf1f2;
		    border-radius: 0 0 2px 2px;
		}
		.custom-color-4 input {
		    color: #0f4c5c;
		    border:none;
			background:transparent;
		}
		.table-responsive {
		    min-height: .01%;
		    overflow-x: hidden;
		}
		.panel-footer .m-t-sm {
		    color: black;
		    margin-right:10px;
		}
		
		.rotate-icon i {
    transition: transform 0.5s ease-in-out;
}

.rotate-icon i {
    animation: rotate 1s linear infinite;
}

@keyframes rotate {
    0% { transform: rotate(0deg); }
    100% { transform: rotate(360deg); }
}
		
					</style>
		  </div>
		  <!-- /panel-body -->
		  <!-- wrapper-md -->
		 </div>
		 <!-- Panel Body close -->
		</div>
		
</div>
		<!-- Content Split -->
		</div>
		</div>
		</div>
		</div>
		
		
<style>
.split-container {
    display: flex;
    height: 90vh;
    width: 100%;
}

        .open-btn {
            position: fixed;
            left: 0;
            top: 50%;
            transform: translateY(-50%);
            font-size: 24px;
            cursor: pointer;
            padding: 10px;
            background: #1e3c72;
            color: white;
            border: none;
            outline: none;
            width: 40px;
            height: 40px;
            display: flex;
            align-items: center;
            justify-content: center;
            transition: background 0.3s, opacity 0.3s;
        }

        .open-btn:hover {
            background: #2a5298;
        }

        /* Hide open button when sidebar is visible */
        .open-btn-hidden {
            opacity: 0;
            pointer-events: none;
        }
         .close-btn-hidden {
            opacity: 0;
            pointer-events: none;
        }
.folder-sidebar {
    width: 25%;
    background: linear-gradient(to right, #0f4c5c, #42a5f5);
    /*  #1e3c72, #2a5298) */
    color: white;
    overflow-y: auto;
   
    overflow-x:scroll;
    transition: transform 0.3s ease-in-out, opacity 0.3s ease-in-out;
    
}

.resizer {
    width: 5px;
    cursor: col-resize;
    background: #ccc;
}

.content-area {
    flex-grow: 1;
    background: white;
    padding: 20px;
}

.folder-header {
    padding: 10px;
    background-color: rgba(255, 255, 255, 0.1);
    border-radius: 5px;
    margin: 5px 0;
    display: flex;
    align-items: center;
    cursor: pointer;
    transition: background 0.3s;
}

.folder-header:hover {
    background: rgba(255, 255, 255, 0.3);
}

.folder-header i {
    margin-right: 10px;
}

.sub-folder {
    padding-left: 20px;
    border-left: 2px solid rgba(255, 255, 255, 0.3);
    margin-left: 10px;
}
</style>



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
<span class="fa-passwd-reset fa-stack">
  <i class="fa fa-undo fa-stack-2x"></i>
  <i class="fa fa-lock fa-stack-1x"
data-toggle="tooltip" title="Reset Password" style="font-size:24px;color:green"
										data-ng-click="forgotpassword(protectPassword)"></i>
</span>
  <span> <i class="fa-passwd-reset" data-toggle="tooltip" title="Reset Password" style="font-size:24px;color:green"
										data-ng-click="forgotpassword(protectPassword)"></i>
									</span>
	
  </div>
 </script>
 
<script type="text/ng-template" id="addProtectedFolder">
    <!-- Modal Header -->
    <div class="modal-header" style="text-align: center; font-size: 17px; color: white; background-color: #08082c; border-radius: 5px 5px 0px 0px;">
        Protected Folder
    </div>

    <!-- Modal Body -->
    <div class="modal-body">
        <div class="row" style="margin: 0; padding-top: 15px; padding-bottom: 15px;">
            <!-- Folder Name Field -->
            <div class="col-12">
                <div class="form-group row">
                    <label class="col-md-3 control-label" style="margin-top: 10px;">Enter Folder Name</label>
                    <div class="col-md-9">
                        <input type="text" class="form-control input-sm" name="protectedFolderName" message-id="protectedFolderName" style="text-align: left;" id="protectedFolderName" ng-model="newProtectedFolderName1" autocomplete="off">
                    </div>
                </div>
            </div>
        </div>

        <!-- Password Field -->
        <div class="row" style="margin: 0; padding-top: 10px;">
            <div class="col-12">
                <div class="form-group row">
                    <label class="col-md-3 control-label" style="margin-top: 10px;">Enter Password</label>
                    <div class="col-md-9">
                        <input type="password" class="form-control input-sm" name="protectedPassword" message-id="protectedPassword" style="text-align: left;" id="protectedPassword" ng-model="newProtectedPassword1" autocomplete="off">
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Modal Footer -->
    <div class="modal-footer" style="text-align: center;">
        <button class="btn btn-info" type="button" ng-click="addProtectedNewFolder(newProtectedFolderName1, newProtectedPassword1)">OK</button>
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


<script type="text/ng-template" id="addFolderAdmin">
    <div class="modal-header" style="background-color: #08082c;color:white">
        <h4 class="modal-title">Enter Folder Name</h4>
    </div>
    <div class="modal-body">
        <div class="row">
            <!-- Folder Name Input Section -->
            <div class="col-lg-6">
                <div class="form-group">
                    <label for="folderName" class="control-label">Folder Name</label>
                    <input type="text" class="form-control input-sm" 
                           name="folderName" message-id="folderName" 
                           style="text-align: left;" id="folderName" ng-model="newFolderName1">
                </div>
            </div>

            <!-- Department Dropdown Section -->
			<div class="col-lg-6">
                <fieldset>
                    <div class="form-group">
                        <label for="dept_id" class="col-md-5 control-label" style="margin-left:-15px">Department</label>
                        
                            <selectivity list="deptList" property="dropdown"
                                         id="dept_id" ng-model="dropdown"
                                         name="dept_id" friendly-name="Departments"
                                         validation="required">
                            </selectivity>
                        
                    </div>
                </fieldset>
            </div>
        </div>
    </div>

    <div class="modal-footer">
        <button class="btn btn-info" type="button" ng-click="addNewFolder(newFolderName1,dropdown)">OK</button>
        <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
        <div id="btnRowDivIdsamp"> </div>
    </div>
</script>
<style>
.modal-body .form-group {
    margin-bottom: 15px;
}

.modal-footer {
    display: flex;
    justify-content: center;
    padding: 10px;
}
</style>


<!-- For Access Modifier -->
 <script type="text/ng-template" id="accessModifier">
 <div class="modal-header">Access Modifier</div>
  <div class="row">
   <div class="col-md-4" style="    margin-left: 10px;">
                <fieldset>
                    <div class="form-group">
                        <label for="dept_id" class="col-md-5 control-label">Department <span style="color: red;">*</span></label>
                        
                            <selectivity list="deptList" property="dropdown1"
                                         id="dept_id" ng-model="dropdown1"
                                         name="dept_id" friendly-name="Departments"
                                         validation="required">
                            </selectivity>
                        
                    </div>
                </fieldset>
   </div> 

	<div class="col-md-4">
      <div class="form-group">
       <label class="col-md-4 control-label">
        User
        <span style="color: red;">*</span>
       </label>
       <div class="col-md-8">
         <selectivity list="userList"  property="user.userId"></selectivity>
        <!-- <select ng-model="user" class="form-control input-sm" ng-change="getUserPermissions()" ng-options="objUser as objUser.userName for objUser in userList"></select> -->
       </div>
      </div>
     </div>

	
  </div>
  <div class="modal-footer">
   <button class="btn btn-info" type="button" ng-click="changeAccessModifier(dropdown1)">OK</button>
   <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
	<div id="btnRowDivIdsamp"> </div>
	</div>
  </div>
 </script>
<!-- For Access Modifier -->




<!-- For User Wise Access Modifier -->

	<script type="text/ng-template" id="accessModifierUserwise">
    <!-- Modal Header -->
    <div class="modal-header" style="text-align: center; font-size: 17px; color: white; background-color: #08082c; border-radius: 5px 5px 0px 0px;">
        User Access
    </div>

    <!-- Modal Body -->
    <div class="modal-body">
        <div class="row" style="margin: 0; padding-top: 15px; padding-bottom: 15px;">
            <div class="col-12">
                <!-- Department Field -->
                <fieldset>
                    <div class="form-group row">
                        <label for="dept_id" class="col-md-4 control-label" style="margin-top: 10px;">User List <span style="color: red;">*</span></label>
                        <div class="col-md-8">
                            <selectivity list="userList" property="user.userId" ng-model="user.userId"></selectivity>
                        </div>
                    </div>
                </fieldset>
            </div>
        </div>
    </div>
<div class="form-group">
        <label class="col-md-2 control-label">
         Read
        </label>
        <div class="col-md-2">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0"  name="isActive"
            ng-model="viewAccess">
           <i></i>
          </label>
         </div>
        </div>
       </div>
<div class="form-group">
        <label class="col-md-2 control-label">
         Write
        </label>
        <div class="col-md-2">
         <div class="checkbox">
          <label class="i-checks">
           <input type="checkbox" class="checkbox style-0"  name="isActive"
            ng-model="editAccess">
           <i></i>
          </label>
         </div>
        </div>
       </div>


    <!-- Modal Footer -->
    <div class="modal-footer" style="text-align: center;">
        <button class="btn btn-info" type="button" ng-click="changeAccessModifierUserwise(user.userId,viewAccess,editAccess)">OK</button>
        <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
        <div id="btnRowDivIdsamp"></div>
    </div>
</script>



	<!-- For User Wise Access Modifier -->





 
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
 
 
 <script type="text/ng-template" id="resetpassword">
 <div class="modal-header"> Reset Password</div>
  <div class="row">
   <div class="col-lg-11" style="    margin-left: 10px;">
   <input type="password" class="form-control input-sm"  name="resetpassword" message-id="resetpassword" style="text-align: left;" id=chkpassword ng-model="resetpassword">
   
   </div> 
  </div>
  <div class="modal-footer">
   <button class="btn btn-info" type="button" ng-click="saveresetpassword(resetpassword,password,fileId,parent,parentId,createdBy)">Reset</button>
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
 
 <script type="text/ng-template" id="fileViewerTemplate">
    <div class="ngdialog-message">
        <h3>File Viewer</h3>

        <!-- Image Viewer -->
        <img ng-if="file.file_type === 'image'" ng-src="{{file.filePath}}" style="max-width: 100%;" />

        <!-- Video Viewer -->
        <video ng-if="file.file_type === 'video'" controls style="width: 100%;">
            <source ng-src="{{file.filePath}}" type="{{file.file_type}}">
            Your browser does not support the video tag.
        </video>

        <!-- PDF Viewer -->
        <iframe ng-if="file.file_type === 'pdf'" ng-src="{{file.filePath}}" style="width: 100%; height: 500px;"></iframe>

        <!-- Text File Viewer -->
        <pre ng-if="file.file_type === 'text'">{{ file.filePath }}</pre>

        <!-- Download Option for Other Files -->
        <a ng-if="!file.fileType.startsWith('image/') && !file.fileType.startsWith('video/') && file.fileType !== 'application/pdf' && !file.fileType.startsWith('text/')"
           href="{{file.filePath}}" download>Download File</a>

        <button class="ngdialog-button ngdialog-button-primary" ng-click="closeThisDialog()">Close</button>
    </div>
</script>
 

