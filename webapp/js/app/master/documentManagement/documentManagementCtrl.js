'use strict';

app.controller('documentManagementlistctrl', function($scope, $rootScope, $http,
		$location, logger, utilsService, ngDialog, $state, sharedProperties,
		$window, $stateParams,$filter, $q) {
	
    $scope.userId = '';
    $scope.userDeptId = '';
    $scope.userDeptHeadId = '';
    $scope.userList = ''; 
    
    $scope.currentFolderDeptId = '';
    
    $scope.hasEditAccess = false;
    
    $scope.folderPlace = 0;
    
    
    $scope.temp = true;
    

    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
        if( $scope.userId == 'M001'|| $scope.userId == 'E046' || $scope.userId == 'E108' || $scope.userId == 'E006' || $scope.userId == 'E276'
        || $scope.userId == 'E367' || $scope.userId == 'E956' || $scope.userId == 'E437' || $scope.userId == 'E1013' || $scope.userId == 'E365' 
        || $scope.userId == 'E411' || $scope.userId == 'E412'){  // for access protected password user 'M001' admin only
        	$scope.showProtected =true;
        	
        }
        
        if($scope.userId == 'M001') {
        	$scope.isAdmin = true;
        }
//        $scope.userDeptId = datas
        $scope.fetchDepartmentDetails()
        
    }).error(function(datas) {
    });
    console.log("userId111111",$scope.userId);
    
    $scope.isSidebarVisible = false; // for sidebar 

    $scope.closeSideBar = function () {
        $scope.isSidebarVisible = false; 
    };

    $scope.openSideBar = function () {
        $scope.isSidebarVisible = true; 
    };
    $scope.reset = function() {
    	 $scope.folders = [
    	    	{
    		    	
    		        fileId: 0,
    		        parent:true,
    		        parentFileId: 0,
    		        dept:'ALL',
    		        expanded: false,
    		        place: 0,
    		        subFolders: []
    	    	}
    	    	
    	    ];
    	 $scope.tempStorageId = [];  
         $scope.tempStorageName = [];
         $scope.tempStorageDeptId = [];
    	 $scope.getFileList(0);
    	    
    }
    
    $scope.reset1 = function() {
        $scope.isLoading = true;  // Start animation

        $scope.folders = [{
            fileId: 0,
            parent: true,
            parentFileId: 0,
            dept: 'ALL',
            expanded: false,
            place: 0,
            subFolders: []
        }];

        $scope.tempStorageId = [];
        $scope.tempStorageName = [];
        $scope.tempStorageDeptId = [];

        // Simulate backend call
        $scope.getFileList(0).finally(function() {
            $scope.isLoading = false; // Stop animation after API call is done
        });
    };

    
    // temp
    $scope.folders = [
    	{
	        fileId: 0,
	        parent:true,
	        parentFileId: 0,
	        dept:'ALL',
	        expanded: false,
	        place: 0,
	        subFolders: []
    	}
    	
    ];
    
    function findFolderById(folderList, fileId) {
        for (let folder of folderList) {
            if (folder.fileId === fileId) {
                return folder;
            }
            let foundInSub = findFolderById(folder.subFolders, fileId);
            if (foundInSub) {
                return foundInSub;
            }
        }
        return null;
    }
    
    $scope.addSubFolder = function (parentId,newFolderName,newFolderId,isParent,newParentFileId,newDept,newPlace) {
        let parentFolder = findFolderById($scope.folders, parentId);
        if (parentFolder) {
        	let isDuplicate = parentFolder.subFolders.some(subFolder => subFolder.fileId === newFolderId);
            if (!isDuplicate) {
	            if (newFolderName) {
	                parentFolder.subFolders.push({
	                    fileName: newFolderName,
	                    fileId: newFolderId,
	                    expanded: false,
	                    parent: isParent,
	                    parentFileId: newParentFileId,
	                    dept: newDept,
	                    place: newPlace,
	                    subFolders: []
	                });
	                parentFolder.expanded = true;
	            }
            }
        } else {
            alert("Folder not found!");
        }
    };

    // sidebar folder click (open folder)
    $scope.toggleFolder = function (folder) {
        folder.expanded = !folder.expanded;

        if (folder.expanded) {
            $scope.folderPlace = folder.place;

            $scope.tempStorageId = [];   // for storing temp path
            $scope.tempStorageName = []; // for storing temp path name
            $scope.tempStorageDeptId = [];
            
            
            let pathData = $scope.findFolderPath($scope.folders, folder.fileId);

            $scope.tempStorageId = pathData.map(f => f.id)
            $scope.tempStorageName = pathData.map(f => f.name).filter(Boolean);
            $scope.tempStorageDeptId = pathData.map(f => f.dept)
            
            $scope.tempStorageId.pop();
            $scope.tempStorageDeptId.pop();

            $scope.openSubFolder(folder.fileId, folder.parent, folder.parentId, folder.fileName, folder.dept);
        }
    };
    $scope.findFolderPath = function (folders, folderId, path = []) {
        for (let folder of folders) {
            if (folder.fileId === folderId) {
                return path; 
            }

            path.push({
                id: folder.fileId,
                name: folder.fileName !== "Document Management" ? folder.fileName : null, 
                dept: folder.dept
            });

            if (folder.subFolders && folder.subFolders.length > 0) {
                let foundPath = $scope.findFolderPath(folder.subFolders, folderId, path);
                if (foundPath.length > 0) return foundPath;
            }

            path.pop();
        }
        return [];
    };

//    $scope.findFolderPath = function (folders, folderId, path = []) {
//        for (let folder of folders) {
//	    	if (folder.fileId === folderId) {
//	             return path; // Return path when the folder is found
//	        }
//            path.push({
//                id: folder.fileId,
//                name: folder.fileName,
//                dept: folder.dept
//            });
//
//           
//
//            if (folder.subFolders && folder.subFolders.length > 0) {
//                let foundPath = $scope.findFolderPath(folder.subFolders, folderId, path);
//                if (foundPath.length > 0) return foundPath;
//            }
//
//            path.pop(); // Backtrack if the folder is not found in this branch
//        }
//        return [];
//    };


    
    
     $scope.fetchDepartmentDetails = function() {
        $http.get("app/DocumentManagement/getUserDeptHead?userId=" + $scope.userId).success(function(datas) {
            $scope.userDeptId = datas.userDeptId;
            $scope.userDeptHeadId = datas.userDeptHeadId;
            
            console.log("Department ID:", $scope.userDeptId);
            console.log("Department Head ID:", $scope.userDeptHeadId);

            return datas.userDeptHeadId;
            
        }).error(function(datas) {
            logger.logError("Failed to fetch department details");
        });
        
         
    }
    
    
    console.log($scope.userDeptId);
    console.log($scope.userDeptHeadId);

    

    $scope.tempStorageId = [];   // for storing temp path
    $scope.tempStorageName = []; // for storing temp path name
    $scope.tempStorageDeptId = []; // for storing temp DeptId 
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.formCodeList = [];
    $scope.employeeList = [];
    $scope.tableNameList = [];
    $scope.raisedByList = [];
    $scope.isDisplay = true;
    $rootScope.newFolderName = "";
    $scope.newFolderName1 = "";
    $scope.mainPage = true;
    $scope.isAdmin = false;
    $scope.currentFileId = 0;
    $scope.currentParentCode = 0;
	$scope.hideAddIcon = true;
	$scope.selectedLibrary = 0;
	$scope.enablePassword =false;
	$scope.oldPass='';
	$scope.newPass='';
	$scope.showProtected = false;
    $scope.chkpassword='';
    
    $scope.deptList = [];
    
    $http.get('app/claimapprovermapping/departmentList').success(function(datas) {
        $scope.deptList = datas;
        console.log($scope.deptList);
    });


    
    $scope.loadHomePage = function() {
    	
        $scope.tempStorageName = [];
        $scope.tempStorageId = [];
        $scope.folderPlace = 0;
    	 $scope.getFileList(0);
    }
    
    
    $scope.changeAccessModifierUserwise = function(value,viewAccess,editAccess) {
    	if(value == undefined) {
    		logger.logError("Please select one User");
    		return;
    	}
    	if(editAccess == undefined) {
    		editAccess = false;
    	}
    	if(viewAccess == undefined) {
    		viewAccess = false;
    	}
    	$http.get("app/DocumentManagement/changeAccessModificationUserwise?fileId="+$scope.fileId+"&user="+value+"&editAccess="+editAccess+"&viewAccess="+viewAccess).success(function(response) {
         	 console.log("Change Modification ",response);
				ngDialog.close();
          if(response.success){
        	  logger.logSuccess(response.message);
          }
          else {
        	  logger.logError(response.message);
          }
    	});
    }
    
    
    $scope.changeAccessModifier = function(value) {
    	$http.get("app/DocumentManagement/changeAccessModification?fileId="+$scope.fileId+"&department="+value).success(function(response) {
         	 console.log("Change Modification ",response);
				ngDialog.close();
          if(response.success){
        	  logger.logSuccess(response.message);
          }
          else {
        	  logger.logError(response.message);
          }
    	});
    }
    
    
    $scope.tempDeptHeadId = ''
    
    $scope.hasChangeModify = function(createdBy) {	
    	if($scope.userId == 'M001')
		{
			return true;
		}
    	else {
    		return false;
    	}
    }
    
    
    
    $scope.goToParticular = function (index) {
        if (index !== -1) {
            
            let temp = $scope.tempStorageId[index + 1]
            // Remove elements from the found index onwards in both arrays
            $scope.tempStorageName.splice(index + 1);
            $scope.tempStorageId.splice(index + 1);
            
            $scope.tempStorageDeptId.splice(index + 1);
            
            $scope.folderPlace = index + 1;
      		
      		$scope.currentFolderDeptId = $scope.tempStorageDeptId[$scope.tempStorageDeptId.length - 1];
      		let file_Id = $scope.tempStorageId[$scope.tempStorageId.length - 1]
      		$http.get("app/DocumentManagement/hasRightsToOpen?fileId=" + temp).success(function(response) {
            	 console.log("folderAdded",response);    
            	 
   	       $scope.hasEditAccess = response.hasAccess;
             if(parent){
          	   $scope.tempName = "";
   	      	   $scope.folderPlace -=1;
   	      		$scope.getFileList(temp);


   	      	}

      	 });
            
            // Fetch the file list based on the current index's ID
            $scope.getFileList(temp); // Use index directly instead of index+1
        }
    };

    
    $scope.loadPreviousFolder = function() {
/*    	console.log("inside the function",$scope.currentParentCode);
    	$scope.tempStorageId.pop();
    	$scope.tempStorageName.pop();
  		$scope.tempStorageDeptId.pop();
  		$scope.folderPlace -=1;*/
  		
  		
  		$http.get("app/DocumentManagement/hasRightsToOpen?fileId="+$scope.tempStorageId[$scope.tempStorageId.length - 1]).success(function(response) {
         	 console.log("folderAdded",response);    
         	let temp1 = $scope.tempStorageId[$scope.tempStorageId.length - 1]; 	 
	       $scope.hasEditAccess = response.hasAccess;
          if(parent){
       	   $scope.tempName = "";
	      		
	      		$scope.tempStorageId.pop();
	      		$scope.tempStorageName.pop();
	      		$scope.tempStorageDeptId.pop();
	      		$scope.currentParentCode = $scope.tempStorageId[$scope.tempStorageId.length - 2];
	      		$scope.currentFolderDeptId = $scope.tempStorageDeptId[$scope.tempStorageDeptId.length - 1]; 
	      		$scope.folderPlace -=1;
	      		$scope.getFileList(temp1);


	      	}

   	 });

   	 $scope.getFileList($scope.currentParentCode);
   }
    
    
    $scope.openSubFolder = function(fileId,parent,parentId,fileName,dept) {
    	
    	if($scope.userId == 'M001') {  //  Admin can access any folder
    		$scope.tempName = "";
    		if(parent){
	      		 $scope.currentParentCode = parentId;
	      		$scope.tempStorageId.push(parentId);
	      		$scope.tempStorageName.push(fileName);
	      		$scope.tempStorageDeptId.push(dept);
	      		 $scope.getFileList(fileId);
	      	}
    		
    		return;
    	}
    	
    	 $http.get("app/DocumentManagement/hasRightsToOpen?fileId="+fileId).success(function(response) {
          	 console.log("folderAdded",response);    
          	 
	       $scope.hasEditAccess = response.hasAccess;
           if(parent){
        	   $scope.tempName = "";
	      		$scope.currentParentCode = parentId;
	      		$scope.tempStorageId.push(parentId);
	      		$scope.tempStorageName.push(fileName);
	      		$scope.tempStorageDeptId.push(dept);
	      		$scope.currentFolderDeptId = dept;
	      		$scope.getFileList(fileId);
	      	}

    	 });
      }
    var fileName = "Sample Frame"; 
   
    
    
    $scope.openFileSample = function(fileName1){
        $("#dialog").dialog({
            modal: true,
            title: fileName,
            width: 900,
            height: 520,
            buttons: {
                Close: function () {
                    $(this).dialog('close');
                   
                },
        		Submit:function(){
        			$(this).dialog('close');
        			// $scope.openFolderLibrary();
        		}
            },
            open: function () {
            	var path = "http://213.42.28.69:8081"+fileName1;
                var object = "<object data=\"{FileName}\" type=\"application/pdf\" width=\"880px\" height=\"280px\">";
                object += "If you are unable to view file, you can download from <a href = \"{FileName}\">here</a>";
                object += " or download <a target = \"_blank\" href = \"http://get.adobe.com/reader/\">Adobe PDF Reader</a> to view the file.";
                object += "</object>";
                object +="<textarea id='w3review' name='w3review' rows='4' cols='70'>"
                object = object.replace(/{FileName}/g, path );
              // https://www.w3.org/TR/PNG/iso_8859-1.txt
              // http://www.orimi.com/pdf-test.pdf
                $("#dialog").html(object);
            }
        });
    }

    
    // Protected Folder
    
    $scope.openProtectedFolder = function(fileId,parent,parentId) {
      	if(parent){
      		 $scope.currentParentCode = parentId;
      		 $scope.getFileList(fileId);
      	}
      }
    
    
    
    $scope.sendWhatappMsg = function() {
    	console.log("inside the functioon whatsapp");
    		$http.get("app/DocumentManagement/sendWhatappMsg").success(function(response) {
	          	 console.log("whatsappMsg",response);	         
	           });     		
     }

    $scope.protectFileName = "";
    $scope.deleteFile = function(fileId,parent,protect,password,fileName) {
    	$scope.protectFileName = fileName;
      	 console.log("deleteRow",fileId,parent,protect,password);
      	ngDialog.openConfirm().then(function() {
      		if(protect == false){
      		 $http.get("app/DocumentManagement/deleteFile?fileId="+fileId+"&parent="+parent+"&name="+fileName+"&path="+$scope.tempStorageName).success(function(response) {
	          	 console.log("folderAdded",response);
	           if(response.success){
	        	   $scope.getFileList($scope.currentFileId);
	        	   logger.logSuccess(response.message);
	           }
	           else{
	        	   logger.logError(response.message);
	           }
	           });
      		}else{
      			$scope.CurrentDelFileId = fileId;
      			$scope.CurrentDelParent = parent;
      			$scope.CurrentDelPassword = password;
      			ngDialog.close();
    				ngDialog.open({
    					template : 'passwordCheck',
    					scope : $scope
    				});
    			
      		}
      		
      		}, function(reason) {
      		console.log('Modal promise rejected. Reason: ', reason);
      		});
      }
    
    $scope.CheckPassword= function(givenPass){
    	if(givenPass == $scope.CurrentDelPassword){
    		ngDialog.close();
    		 $http.get("app/DocumentManagement/deleteFile?fileId="+$scope.CurrentDelFileId+"&parent="+$scope.CurrentDelParent+"&name="+$scope.protectFileName+"&path="+$scope.tempStorageName).success(function(response) {
	          	 console.log("folderAdded",response);
	          	$scope.protectFileName ="";
	           if(response.success){
	        	   $scope.getFileList($scope.currentFileId);
	        	   logger.logSuccess(response.message);
	           }
	           else{
	        	   logger.logError(response.message);
	           }
	           });
    	}else{
    		 logger.logError('Incorrect Password');
    	}
    	
    }
    
   
    	  $scope.openFolderLibrary = function() { 
              $http.get("app/DocumentManagement/getFolderTheme").success(function(response) {
           	   if(response.success){
           	   console.log("Response folderList",response.folderLibraryList);
           	$rootScope.FolderLibraryList = response.folderLibraryList;
          ngDialog.close();
         		ngDialog.open({
         			template : 'FolderLibrary',
         			scope : $scope
         		});
           	
           	  
              }
          });
    	  }
    	  
    	  $rootScope.selectFolderImage=function(index,fileId){
    		  for(var i=0; i<$rootScope.FolderLibraryList.length;i++){
    			  if(index != i){
    				  $rootScope.FolderLibraryList[i].setDefault = false;
    			  }else{
    				  $rootScope.FolderLibraryList[i].setDefault = true;
    				  $scope.selectedLibrary = fileId;
    			  }
    		  }
    	  }
    	  
    	  $rootScope.SaveFolderImage=function(){
    	  console.log("$scope.selectedLibrary",$scope.selectedLibrary);
    	  $http.get("app/DocumentManagement/updateFolder?fileId="+$scope.selectedLibrary).success(function(response) {
	          	 console.log("folderAdded",response);
	           if(response.success){
	        	   ngDialog.close();
	        	   $scope.getFileList($scope.currentFileId);
	        	   logger.logSuccess(response.message);
	           }
	           else{
	        	   ngDialog.close();
	        	   logger.logError(response.message);
	           }
	           });
    	  }
      
   
       
       $scope.getFileList = function(parentCode) { 
           $http.get("app/DocumentManagement/getFileList?parentCode="+parentCode).success(function(response) {
        	   if(response.success){
        	   $scope.currentFileId = parentCode;
        	   if(parentCode == 0){
        		    $scope.mainPage = true;
        	   }
        	   else{
        		    $scope.mainPage = false;
        	   }
          	 console.log("getFileList",response);
          	 $scope.currentParentCode =response.headerFile.parentFileId; 
          	 if( !$scope.currentParentCode){
          		$scope.currentParentCode = 0;
          	 }
          	$scope.rowCollection  = response.fileList;
          	
          	
          	
          	console.log("fileList111111",$scope.rowCollection);
          	for(var i=0;i<$scope.rowCollection.length;i++){
          		if($scope.rowCollection[i].file_type =='Folder' && $scope.rowCollection[i].password == null) {
          			$scope.addSubFolder($scope.currentFileId,$scope.rowCollection[i].fileName,$scope.rowCollection[i].fileId,$scope.rowCollection[i].parent,$scope.rowCollection[i].parentFileId,$scope.rowCollection[i].dept,$scope.folderPlace+1);
          		}
          	}
          	
          	for(var i=0;i<$scope.rowCollection.length;i++){
          		 var sizesplit = [];
          		 sizesplit = $scope.rowCollection[i].fileSize.split(" ");
          		 $scope.rowCollection[i].fileSize = parseFloat(sizesplit[0]);
          		 $scope.rowCollection[i].fileSizeName = sizesplit[1];
          		 
          		
          	}
          	
          	
        	   }
        	   else{
        		   $scope.currentParentCode = 0;
        	   }
           });
       }
       $scope.getFileList(0);
       
       
     
       
$scope.renameFolder1="";

			// protected folder
			
			$scope.openProtectedFolderModal = function() {
				ngDialog.close();
				ngDialog.open({
					template : 'addProtectedFolder',
					scope : $scope
				});
			};
			
			$rootScope.addProtectedNewFolder=function(protectedFolderName,protectedPassword){
				ngDialog.close();
				console.log("inside the  addProtectedNewFolder",protectedFolderName,protectedPassword);
				 $http.get("app/DocumentManagement/addProtectedNewFolder?protectedFolderName="+protectedFolderName+"&protectedPassword="+protectedPassword+"&parentCode="+$scope.currentFileId + "&path=" + $scope.tempStorageName).success(function(response) {
			      	 console.log("Protected folder Added",response);
			       if(response.success){
			    	   $scope.getFileList($scope.currentFileId);
			    	   logger.logSuccess(response.message);
			       }
			       else{
			    	   logger.logError(response.message);
			       }
			       });
			}
			
			$scope.tempName = "";
			
			// protect password popup
			
			$scope.openProtectPassword = function(password,fileId,parent,parentId,createdBy,fileName) {
				
				$scope.sel_folder_pass = password;
				$scope.portect_fileId = fileId
				$scope.protect_parent = parent
				$scope.protect_parentId = parentId
				$scope.protect_createdBy = createdBy
				$scope.tempName = fileName;
				ngDialog.close();
				ngDialog.open({
					template : 'protectPassword',
					scope : $scope
				});
			};
			
			
			$rootScope.protectedPassword=function(givenPassword){
								if(givenPassword == $scope.sel_folder_pass)
					{
					ngDialog.close();
					
					
		            
					 $scope.openSubFolder($scope.portect_fileId,$scope.protect_parent,$scope.protect_parentId,$scope.tempName);
					 
					}else{
						 logger.logError("Incorrect Password");
					}
			}
			
			
			
$scope.forgotpassword=function(password,fileId,parent,parentFileId,createdBy){
		
				if($scope.userId == $scope.protect_createdBy)
					{
					$scope.openResetPassword($scope.portect_fileId,$scope.protect_parent,$scope.protect_parentId,password,$scope.protect_createdBy)
										 
					}else{
						 logger.logError("User who created the Protected folder("+$scope.protect_createdBy+")can Change password");
					}
			}

//

$scope.openResetPassword = function(fileId,fileName,parentId,password,createdBy) {
	$scope.sel_folder_pass = password;
	$scope.portect_fileId = fileId
	$scope.protect_parentId = parentId
	$scope.protect_createdBy = createdBy
	ngDialog.close();
	ngDialog.open({
		template : 'resetpassword',
		scope : $scope
	});
};

$rootScope.saveresetpassword=function(password){
	ngDialog.close();
	$scope.openResetPassword($scope.portect_fileId,$scope.protect_parent,$scope.protect_parentId,password,$scope.protect_createdBy)
	if($scope.userId == $scope.protect_createdBy)
			{
	 $http.get("app/DocumentManagement/saveresetpassword?password="+password+"&fileId="+$scope.portect_fileId+"&parentid="+$scope.protect_parentId).success(function(response) {
      	 console.log("Password Reset Successful",response);
       if(response.success){
    	   $scope.getFileList($scope.currentFileId);
    	   logger.logSuccess(response.message);
    	   ngDialog.close();
       }
       else{
    	   logger.logError(response.message);
       }
       });
	}else
		{
		 logger.logError("User who created the folder can Change password");
		}
}



       $scope.openFolderModal = function() {
			ngDialog.close();
			if($scope.userId == 'M001')
			{
				ngDialog.open({
					template : 'addFolderAdmin',
					scope : $scope
				});
			}
			else {
				ngDialog.open({
					template : 'addFolder',
					scope : $scope
				});
			}
			
		};
		
		$rootScope.addNewFolder=function(name,departmentId){
			if(name === '') {
				logger.logError("Please Enter a Folder Name");
				return;
			}
			if (typeof departmentId === "undefined" || departmentId === null || departmentId === 'undefined' || departmentId === "undefined") {
			    console.log("Department Code is not defined");
			    if($scope.userId == 'M001') { 
			    	departmentId = "NONE";
//			    	departmentId = "ALL";
			    }
			    else {
			    	departmentId = "MY"
			    }
			} 

			ngDialog.close();
			console.log("inside the add folder",name);
			 $http.get("app/DocumentManagement/addNewFolder?folderName="+name+"&parentCode="+$scope.currentFileId + "&path=" + $scope.tempStorageName +"&deptCode="+departmentId).success(function(response) {
	          	 console.log("folderAdded",response);
	           if(response.success){
	        	   $scope.getFileList($scope.currentFileId);
	        	   logger.logSuccess(response.message);
	           }
	           else{
	        	   logger.logError(response.message);
	           }
	           });
		}
		
		// for loading user List
//		$scope.loadUserList = function() {
		$scope.loadUserList = function() {
		        $http.get('app/usermaster/usercompanymodulelist').success(function(datas) {
		            
		            $scope.userList = datas.lUserMasterBean;
		            
		            console.log($scope.userList);
		            
		        });
		};
//		}
		
		$scope.openAccessModifier = function(fileId) {
			 $scope.fileId = fileId;
			 
			 $scope.loadUserList();
				ngDialog.close();
				ngDialog.open({
					template : 'accessModifierUserwise',
					scope : $scope
				});
				
		};
  
    
		$rootScope.closeFileDialog = function() {
			ngDialog.close();
		};
		$scope.renameOldFileName ="";
		
		 $scope.openRenameModal = function(fileId,fileName) {
			 $scope.fileId = fileId;
			 $scope.renameOldFileName = fileName
			 $scope.renameFolder1=fileName
				ngDialog.close();
				ngDialog.open({
					template : 'renameFolder',
					scope : $scope
				});
			};
			
			$rootScope.renameFolder=function(value){
				ngDialog.close();
				console.log("inside the rename folder",value,$scope.currentFileId,$scope.fileId,$scope.renameOldFileName);
				 $http.get("app/DocumentManagement/renameFile?folderName="+value+"&oldName="+$scope.renameOldFileName+"&parentCode="+$scope.currentFileId+"&fileId="+$scope.fileId + "&path=" + $scope.tempStorageName).success(function(response) {
		          	 console.log("folderAdded",response);
		          	$scope.renameOldFileName ="";
		           if(response.success){
		        	   $scope.getFileList($scope.currentFileId);
		        	   logger.logSuccess(response.message);
		           }
		           else{
		        	   logger.logError(response.message);
		           }
		           });
			}
			
	
	// Edit protect password
			

			 $scope.openProtectedRenameModal = function(fileId,fileName,password) {
				 $scope.sel_folder_pass = password;
				 console.log(" $scope.sel_folder_pass", $scope.sel_folder_pass);
				 $scope.fileId = fileId;
				 $scope.renameOldFileName = fileName;
				 $scope.renameFolder1=fileName
					ngDialog.close();
					ngDialog.open({
						template : 'renameProtectedFolder',
						scope : $scope
					});
				};
					
				$rootScope.renameProtectedFolder=function(value){
					ngDialog.close();
					console.log("inside the rename folder",value,$scope.renameFolder1);
					 $http.get("app/DocumentManagement/renameFile?folderName="+value+"&oldName="+$scope.renameOldFileName+"&parentCode="+$scope.currentFileId+"&fileId="+$scope.fileId + "&path=" + $scope.tempStorageName).success(function(response) {
			          	 console.log("folderAdded",response);
			           if(response.success){
			        	   $scope.getFileList($scope.currentFileId);
			        	   logger.logSuccess(response.message);
			           }
			           else{
			        	   logger.logError(response.message);
			           }
			           $scope.renameOldFileName = "";
			           });
				}
			
				
				
		// change password
				
				
				$scope.changePassword = function(){
					$scope.enablePassword =true;
				}
			
			
				$rootScope.updatePassword = function(oldPass,newPass){
				console.log(" $scope.sel_folder_pass111", $scope.sel_folder_pass);
				console.log("oldPass111", oldPass);
				if( oldPass == $scope.sel_folder_pass)
					{
					$scope.enablePassword =false;
					}else{
						 logger.logError("Incorrect Password");
					}
				
			}
			
	  
	    
			$rootScope.closeFileDialog = function() {
				ngDialog.close();
			};
		$scope.uploaded={
				files:[]	
		}
		
		 $rootScope.uploadFile = function(element) {
			console.log("ExcelFile",element);
			
		        $scope.excelfile = element.files[0];
		        console.log("ExcelFile",$scope.excelfile);
		        console.log("fileSize",$scope.formatFileSize($scope.excelfile.size));
		        $scope.adduploadfiles();
		        if ($scope.checkundefined($scope.excelfile)) {
		            logger.logError("Please select the file");
		        } else {
		            
		        }
		    }
		
		 $scope.uploaded.files = [];
		 $scope.adduploadfiles = function() {
// alert(1);
	        var obj = []
	        $scope.files=[];

	        if ($scope.checkundefined($scope.excelfile)) {
	            logger.logError("Please select the file");
	        } else {
	            obj = $filter('filter')($scope.upload.files, {
	                filename : $scope.excelfile.name
	            }, true);
	        }

	        if (obj != undefined && obj.length > 0) {
	            logger.logError($scope.excelfile.name + " same file already added");
	        } else {
	            $scope.files.push($scope.excelfile);
	            $scope.uploaded.files.push({
	                filename : $scope.excelfile.name,
	                filepath : '',
	                generalinvoice : ''
	            });
	            $scope.upload();
	            $scope.excelfile
	        }
	     }
		 
		  
		 $scope.upload = function() {
		  if ($scope.files.length > 0) {

		             angular.forEach($scope.files, function(files, index) {
		                 var frmData = new FormData();
		                 frmData.append("file", files);
		                 frmData.append("filePath", $scope.tempStorageName);
		                 frmData.append("parentFileId",$scope.currentFileId);
		                 
		                 $.ajax({
		                     type : "POST",
		                     url :  'app/dashBoardMaster/uploadfile',
		                     data : frmData,
		                     contentType : false,
		                     processData : false,
		                     success : function(result) {
		                    	 
		                    	 console.log("imagePath",result);
		                    	 $scope.uploadFileToDB(result.imgPath);
		                     // logger.logSuccess("Upload successfully!");
		                     }
		                 
		                 }); 
		             });
		          
		         }
		         else{
		             logger.logError("Please choose a file and click add(+) button")
		         }
		        
		     
		     }
		 
		 
		 
		 $scope.downloadUploadedFile = function(id) {
			 document.getElementById('fileExport'+id).click();

			 }
		 
		 $scope.uploadFileToDB = function(image) {
			 var input = $scope.excelfile.name;
			var [fileName, fileExtension] = input.split(/\.(?=[^\.]+$)/);
			 console.log(fileName, fileExtension);
			 $scope.fileIcon="";
			 if(fileExtension.toLowerCase() == "png" ){
				 $scope.fileIcon="img/dm/png.png"
			 }
			 else if(fileExtension.toLowerCase() == "jpg" || fileExtension.toLowerCase() == "jpeg" ){
				 $scope.fileIcon="img/dm/jpg.png"
			 }
			 else if(fileExtension.toLowerCase() == "docx" || fileExtension.toLowerCase() == "doc" ){
				 $scope.fileIcon="img/dm/doc.png"
			 }
			 else if(fileExtension.toLowerCase() == "pdf" ){
				 $scope.fileIcon="img/dm/pdf.png"
			 }
			 else if(fileExtension.toLowerCase() == "php" ){
				 $scope.fileIcon="img/dm/php.png"
			 }
			 else if(fileExtension.toLowerCase() == "ppt" ){
				 $scope.fileIcon="img/dm/ppt.png"
			 }
			 else if(fileExtension.toLowerCase() == "html" || fileExtension.toLowerCase() == "txt" ){
				 $scope.fileIcon="img/dm/txt.png"
			 }
			 else if(fileExtension.toLowerCase() == "zip" || fileExtension.toLowerCase() == "rar" ){
				 $scope.fileIcon="img/dm/zip.png"
			 }
			 else if(fileExtension.toLowerCase() == "xlsx" || fileExtension.toLowerCase() == "csv"  || fileExtension.toLowerCase() == "xls"){
				 $scope.fileIcon="img/dm/xls.png"
			 }
			 else if(fileExtension.toLowerCase() == "gif"){
				 $scope.fileIcon="img/dm/gif.png"
			 }
			 else {
				 $scope.fileIcon="img/dm/file.png"
			 }
			 
			 var uploadFileData={
					fileName:fileName,
					fileSize:$scope.formatFileSize($scope.excelfile.size),
					file_type:fileExtension,
					parentFileId:$scope.currentFileId,
					filePath:image,
					fileIcon:$scope.fileIcon
			 }
			 
			 console.log("uploadFileData",uploadFileData);
			 $http.post("app/DocumentManagement/uploadFiles",uploadFileData).success(function(response) {
	          	 console.log("folderAdded",response);
	           if(response.success){
	        	   $scope.getFileList($scope.currentFileId);
	        	   logger.logSuccess(response.message);
	           }
	           else{
	        	   logger.logError(response.message);
	           }
	           });	
		 }
		    
		 
		    
		    $scope.checkundefined = function(value) {
		        var invalid = false;
		        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
		            invalid = true;
		        }
		        return invalid;

		    }
		    
		    $scope.formatFileSize = function(bytes,decimalPoint) {
		    	 if(bytes == 0) return '0 Bytes';
		    	   var k = 1000,
		    	       dm = decimalPoint || 2,
		    	       sizes = ['Bytes', 'KB', 'MB', 'GB', 'TB', 'PB', 'EB', 'ZB', 'YB'],
		    	       i = Math.floor(Math.log(bytes) / Math.log(k));
		    	   return parseFloat((bytes / Math.pow(k, i)).toFixed(dm)) + ' ' + sizes[i];
		    }

		    // open file Viewer
		    $scope.openFileViewer = function(file) {
		        ngDialog.open({
		            template: 'fileViewerTemplate',
		            className: 'ngdialog-theme-default',
		            controller: ['$scope', function($scope) {
		                $scope.file = file;
		                if ($scope.file.file_type === 'jpeg' || $scope.file.file_type === 'jpg' || $scope.file.file_type === 'png') {
		                    $scope.file.file_type = 'image';
		                }
		                else if ($scope.file.file_type === 'pdf' || $scope.file.file_type === 'doc' || $scope.file.file_type === 'docx' || $scope.file.file_type == 'xls' || $scope.file.file_type == 'xlsx' || $scope.file.file_type == 'csv') {
		                    $scope.file.file_type = 'pdf';
		                }
		                else if ($scope.file.file_type === 'mp4' || $scope.file.file_type === 'avi' || $scope.file.file_type === 'mkv') {
		                    $scope.file.file_type = 'video';
		                }
		                else if ($scope.file.file_type === 'txt' || $scope.file.file_type === 'php' || $scope.file.file_type === 'html') {
		                    $scope.file.file_type = 'text';
		                }
		                else {
		                    $scope.file.file_type = 'unknown';
		                }
		            }]
		        });
		    };
});


