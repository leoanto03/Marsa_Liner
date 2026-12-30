'use strict';
app.controller('empmasterAddCtrl', function($scope, $filter, $timeout, toaster, $injector, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService) {

	$scope.isEdit = false;
	$('#confDate').hide();
	$('#leaveDate').hide();
	
	$scope.empmasterData = {
		empId: '',
		empName: '',
		doj: '',
		dob: '',
		createdOn: '',
		deactiveDate: '',
		pswd: '',
		ppf: '',
		ppt: '',
		serviceLoc: '',
		lserviceLoc: [],
		biMark: '',
		company: '',
		bldGrp: "A",
		dsgn: '',
		dept: '',
		bPay: '',
		moPay: 'C',
		acNo: '',
		contactNo: '',
		emailId: '',
		passNo: '',
		placeIssue: '',
		contactAddr: '',
		isActive: 'Y',
		accessRights: 'N',
		agent: 'N',
		confDate: '',
		leaveDate: '',
		mulPort: [],
		uploadedFiles: [],
		fileRemarks: '',
		assignedSupportUser: ''
	};
	// 1. Initialize assignedSupportUser and supportTeamUserList
	$scope.empmasterData.assignedSupportUser = '';
	$scope.supportTeamUserList = []; // This should be filled via API if needed

	// 2. Control visibility based on isActive status
	$scope.$watch('empmasterData.isActive', function(newVal) {
		$scope.showAssignedSupport = newVal === 'N';
	});


	$scope.openPort = function(agent) {
		if (agent === 'Y') {
			$scope.empmasterData.mulPort = [];
		} else {
			$scope.empmasterData.mulPort = [];
		}
	};

	$scope.viewDisable = true;

	$('#dob').datetimepicker({ format: 'DD/MM/YYYY', pickTime: false });
	$('#doj').datetimepicker({ format: 'DD/MM/YYYY', pickTime: false });
	$('#ppf').datetimepicker({ format: 'DD/MM/YYYY', pickTime: false });
	$('#ppt').datetimepicker({ format: 'DD/MM/YYYY', pickTime: false });
	$('#dateOfLeave').datetimepicker({ format: 'DD/MM/YYYY', pickTime: false });
	$('#confirmationDate').datetimepicker({ format: 'DD/MM/YYYY', pickTime: false });

	$scope.cancel = function() {
		$location.path("/empmaster");
	};

	$scope.empmasterValidateData = {
		isEdit: false,
		empIdEdit: false,
		leaveDate: false,
	};

	$rootScope.isEdit = false;
	$scope.companyList = [];
	$scope.departmentList = [];
	$scope.designationList = [];
	$scope.empList = [];
	$scope.portList = [];
	$scope.companyLocationList = [];

	$scope.csalogoFiles = [];
	$scope.csalogoFileName = [];
	$scope.files = [];
	$scope.excelfile = null;

	$scope.uploadFile = function(input) {
		$scope.$apply(function() {
			if (input.files && input.files.length > 0) {
				$scope.excelfile = input.files[0];
				console.log("Selected file:", $scope.excelfile.name);
			}
		});
	};

$scope.addImage = function() {
    if (!$scope.excelfile) {
        logger.logError("Please select the file");
        return;
    }

    var existing = $filter('filter')($scope.csalogoFiles, { filename: $scope.excelfile.name }, true);
    if (existing.length > 0) {
        logger.logError($scope.excelfile.name + " same file already added");
        return;
    }

    var fileCopy = $scope.excelfile; // ✅ store before async clears it
    var frmData = new FormData();
    frmData.append("file", fileCopy);
                $timeout(function() {
                    if (!$scope.files) {
                        $scope.files = [];
                    }
                    $scope.files.push(fileCopy); // ✅ correct file object
                    $scope.csalogoFiles.push({ filename: fileCopy.name });
                    $scope.csalogoFileName.push('filePath/' + fileCopy.name);
                    $scope.excelfile = null;

                    console.log("✅ File added. Current list:", $scope.files);
                });
};



	$scope.uploadAllFiles = function(empId) {
		if ($scope.files.length === 0) return;
		$scope.files.forEach(function(file) {
			var formData = new FormData();
			formData.append("file", file);
			formData.append("empId", empId);

			$.ajax({
				type: "POST",
				url: "app/empmaster/saveuploadfile",
				data: formData,
				contentType: false,
				processData: false,
				success: function(result) {
				}
			});
		});
	};

	$scope.downloadfile = function(filename) {
		const link = document.createElement("a");
		link.href = "/asset/" + filename;
		link.download = filename;
		document.body.appendChild(link);
		link.click();
		document.body.removeChild(link);
	};

	$scope.deleteuploadfiles = function(filename) {
		$scope.csalogoFiles = $scope.csalogoFiles.filter(f => f.filename !== filename);
		$scope.csalogoFileName = $scope.csalogoFileName.filter(name => !name.includes(filename));
		$scope.files = $scope.files.filter(f => f.name !== filename);
	};

	$scope.deleteuploadfiles1 = function(filename) {
		$scope.deleteuploadfiles(filename);
	};

	$scope.showAssignedEmpUser = true;
	$scope.showAssignedSupport = true;

	$scope.getSupportTeamUsersList = function() {
		$http.get("api/ITSupport/getSupportTeamUsersList")
			.success(function(response) {
				console.log("SupportTeamUsersList", response);
				$scope.supportTeamUserList = response.supportTeamUserList || [];
				if ($scope.supportTeamUserList.length > 0) {
					$scope.empmasterData.assignedSupportUser = $scope.supportTeamUserList[0].id;
				}
			})
			.error(function(err) {
				console.error("Error fetching support team list", err);
			});
	};
	$scope.getSupportTeamUsersList();

	$scope.validate = function(empmasterForm, empmasterData, empmasterValidateData) {
		if (new validationService().checkFormValidity($scope.empmasterForm)) {
			if (!$rootScope.isEdit) {
				$scope.save(empmasterForm, empmasterData, empmasterValidateData);
			} else {
				$scope.update(empmasterForm, empmasterData, empmasterValidateData);
			}
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.empmasterForm.$validationSummary), 555000, 'trustedHtml');
		}
	};

	$scope.save = function(empmasterForm, empmasterData, empmasterValidateData) {
		$scope.saveForm(empmasterForm, empmasterData, empmasterValidateData);
	};

	$scope.getDropdownvalue = function() {
		$http.get('app/empmaster/getEmployee').success(function(datas) {
			$scope.empList = datas;
		});

		$http.get('app/empmaster/getCompany').success(function(datas) {
			$scope.companyList = datas.companyList;
		});

		$http.get('app/empmaster/getDepartment').success(function(datas) {
			$scope.departmentList = datas.departmentList;
		});

		$http.get('app/empmaster/getDesignation').success(function(datas) {
			$scope.designationList = datas.designationList;
		});

		$http.get('app/userwiseSector/getPort').success(function(datas) {
			$scope.portList = datas;
		});

		$http.get('app/empmaster/getSupportTeamUsers').success(function(datas) {
			$scope.supportTeamUserList = datas.supportTeamUserList;
		}).error(function(data) {
		});
	};
	$scope.getDropdownvalue();

	$scope.getLocValues = function() {
		$http.get('app/serviceMaster/getCompanyLocation').success(function(datas) {
			$scope.companyLocationList = datas.objCompanyInfo;
			$timeout(function() {
				$("#serviceLocww").multiselect({
					maxHeight: 400,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					numberDisplayed: 1,
				});
			}, 3, false);
			$("#multiselect-button").addClass("width_100 input-sm line-height-5");
		});
	};
	$scope.getLocValues();

	$scope.$watch('empmasterData.bPay', function(newValue, oldValue) {
		var arr = String(newValue).split("");
		if ((newValue != undefined && newValue != '' && isNaN(newValue))) {
			$scope.empmasterData.bPay = oldValue;
		}
	});

	$scope.$watch('empmasterData.contactNo', function(newValue, oldValue) {
		var arr = String(newValue).split("");
		if ((newValue != undefined && newValue != '' && isNaN(newValue))) {
			$scope.empmasterData.contactNo = oldValue;
		}
	});

	$scope.saveForm = function(empmasterForm, empmasterData, empmasterValidateData) {
		if (empmasterValidateData.isEdit == false) {
			var addRowData = empmasterData;
			var portCodes = "";
			angular.forEach($scope.empmasterData.lserviceLoc, function(item) {
				if (portCodes == "") {
					portCodes = item.id;
				} else {
					portCodes += "," + item.id;
				}
				$scope.empmasterData.serviceLoc = portCodes;
			});

			$scope.saveForm = function(empmasterForm, empmasterData, empmasterValidateData) {
				if (empmasterValidateData.isEdit == false) {
					
					// ✅ Validate file and assigned user if inactive
		if ($scope.empmasterData.isActive === 'N' || $scope.files.length === 0) {
	    	var hasError = false;

			    // Assigned Support User Validation
			   var supportUser = $scope.empmasterData.assignedSupportUser;
			if (!supportUser) {
			    logger.logError("Assigned to Support - Field is required.");
			    hasError = true;
			}
			
			
			    // Attachment Validation
			    if (!$scope.files || $scope.files.length === 0) {
			        logger.logError("Attachment - Field is required.");
			        hasError = true;
			    }
			
			    if (hasError) {
			        return; // Stop form submission
			    }
		}

					var addRowData = empmasterData;
					var portCodes = "";

					angular.forEach($scope.empmasterData.lserviceLoc, function(item) {
						if (portCodes == "") {
							portCodes = item.id;
						} else {
							portCodes += "," + item.id;
						}
					});
					$scope.empmasterData.serviceLoc = portCodes;
					
					$http.post('app/empmaster/add', $scope.empmasterData).success(function(result) {
						if (result.success) {
							// Assign empId from response
							$scope.empmasterData.empId = result.empId;

							// Upload files if any
							if ($scope.files.length > 0) {
								angular.forEach($scope.files, function(file) {
									var frmData = new FormData();
									frmData.append("file", file);
									frmData.append("empId", result.empId);

									$.ajax({
										type: "POST",
										url: "app/empmaster/saveuploadfile",
										data: frmData,
										contentType: false,
										processData: false,
										success: function(resp) {
										}
									});
								});
							}

							logger.logSuccess("Employee saved successfully!");
							$state.go('app.master.employee.empmaster');
						} else {
							if (result.errors && result.errors !== '') {
								logger.logError(result.errors);
							} else {
								logger.logError("Employee save failed!");
							}
						}
					}).error(function() {
						logger.logError("Server error while saving employee!");
					});
				}
			};




		}
	};

});

app.controller('empmasterEditCtrl', function($scope, $timeout,$filter, toaster, $injector, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService) {

	$scope.empmasterData = {

		empId: '',
		empName: '',
		doj: '',
		dob: '',
		createdOn: '',
		deactiveDate: '',
		pswd: '',
		ppf: '',
		ppt: '',
		serviceLoc: '',
		lserviceLoc: [],
		biMark: '',
		company: '',
		bldGrp: "A",
		dsgn: '',
		dept: '',
		bPay: '',
		moPay: 'C',
		acNo: '',
		contactNo: '',
		emailId: '',
		passNo: '',
		placeIssue: '',
		contactAddr: '',
		isActive: 'N',
		accessRights: 'N',
		agent: 'N',
		confDate: '',
		leaveDate: '',
		mulPort: [],
		uploadedFiles: [],
		fileRemarks: '',
		assignedSupportUser: ''


	};

	$scope.openPort = function(agent) {
		$scope.empmasterData.mulPort = 'Y';
	}

	$scope.viewDisable = true;

	$('#dob').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});
	$('#doj').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});
	$('#ppf').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});
	$('#ppt').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});
	$('#dateOfLeave').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});
	$('#confirmationDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});

	$scope.cancel = function() {
		$location.path("/empmaster");
	};

	$scope.empmasterValidateData = {
		isEdit: true,
		empIdEdit: true,
		leaveDate: true
		//  pass : false
	};
	$rootScope.isEdit = true;
	$scope.companyList = [];
	$scope.departmentList = [];
	$scope.designationList = [];
	$scope.empList = [];
	$scope.portList = [];
	$scope.companyLocationList = [];
	// Drop Down Functionality

	$scope.openPort = function() {

	}

	// for validation

	$scope.showAssignedSupport = ($scope.empmasterData.isActive === 'N');
	$scope.$watch('empmasterData.isActive', function(newVal) {
		$scope.showAssignedSupport = newVal === 'N';
	});



	$scope.validate = function(empmasterForm, empmasterData, empmasterValidateData) {
		if (new validationService().checkFormValidity($scope.empmasterForm)) {
			if (!$rootScope.isEdit) {
				$scope.save(empmasterForm, empmasterData, empmasterValidateData);
			} else {
				$scope.update(empmasterForm, empmasterData, empmasterValidateData);

			}
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.empmasterForm.$validationSummary), 555000, 'trustedHtml');
		}
	};






	$scope.update = function(empmasterForm, empmasterData, empmasterValidateData) {
		//        if($scope.empmasterData.agent == 'Y'){
		//            if($scope.empmasterData.mulPort == null || $scope.empmasterData.mulPort.length == 0){
		//                logger.logError("Port - Field is required");
		//            }else
		$scope.updateForm(empmasterForm, empmasterData, empmasterValidateData);
		//        }else{
		//            $scope.empmasterData.mulPort = [];
		//            $scope.updateForm(empmasterForm, empmasterData, empmasterValidateData);
		//        }

	}

	$scope.getDropdownvalue = function() {

		$http.get('app/empmaster/getEmployee').success(function(datas) {
			console.log(datas);
			$scope.empList = datas;
		}).error(function(datas) {
		});

		$http.get('app/empmaster/getCompany').success(function(datas) {
			$scope.companyList = datas.companyList;
		});
		$http.get('app/empmaster/getDepartment').success(function(datas) {
			$scope.departmentList = datas.departmentList;
		});
		$http.get('app/empmaster/getDesignation').success(function(datas) {
			$scope.designationList = datas.designationList;
		});
		$http.get('app/userwiseSector/getPort').success(function(datas) {
			$scope.portList = datas;
		}).error(function(data) {
		});
	}
	$scope.getDropdownvalue();

	$scope.getLocValues = function() {
		$http.get('app/serviceMaster/getCompanyLocation').success(function(datas) {
			$scope.companyLocationList = datas.objCompanyInfo;
			console.log("ports")
			console.log($scope.companyLocationList)
		}).error(function(datas) {
		});
	}
	$scope.getLocValues();
	// Validation for Basic Pay For only allowing numbers
	$scope.$watch('empmasterData.bPay', function(newValue, oldValue) {
		console.log(newValue);
		var index_dot, arr = String(newValue).split("");
		if (arr.length == undefined)
			return;
		else if (arr.length === 0)
			return;
		else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
			return;
		else if (arr.length === 2 && newValue === '.')
			return;
		else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 0)) {
			$scope.empmasterData.bPay = oldValue;

		}
	});

	$http.get('app/empmaster/getSupportTeamUsers').success(function(datas) {
		$scope.supportTeamUserList = datas.supportTeamUserList;
	}).error(function(data) {
		logger.logError("Failed to load support team user list");
	});


	// Validation for Contact Number For only allowing numbers
	$scope.$watch('empmasterData.contactNo', function(newValue, oldValue) {
		console.log(newValue);
		var index_dot, arr = String(newValue).split("");
		if (arr.length == undefined)
			return;
		else if (arr.length === 0)
			return;
		else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
			return;
		else if (arr.length === 2 && newValue === '.')
			return;
		else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 0)) {
			$scope.empmasterData.contactNo = oldValue;

		}
	});

	$scope.isEdit = true;
	$('#confDate').hide();
	$('#leaveDate').hide();

	var empId = $location.search().empId;

	$http.post('app/empmaster/edit', empId).success(function(result) {
		if (result.isEdit == false) {
			logger.logError("Please Try Again");
		} else {
			$scope.empmasterData.empId = result.empId;
			$scope.empmasterData.empName = result.empName;
			$scope.empmasterData.doj = result.doj;
			$scope.empmasterData.dob = result.dob;
			$scope.empmasterData.createdOn = result.createdDate;
			$scope.empmasterData.deactiveDate = result.deactiveDate;
			$scope.empmasterData.ppf = result.ppf;
			$scope.empmasterData.ppt = result.ppt;
			$scope.empmasterData.biMark = result.biMark;
			$scope.empmasterData.company = result.company;
			$scope.empmasterData.bldGrp = result.bldGrp;
			$scope.empmasterData.dsgn = result.dsgn;
			$scope.empmasterData.dept = result.dept;
			$scope.empmasterData.bPay = result.bPay;
			$scope.empmasterData.moPay = result.moPay;
			$scope.empmasterData.acNo = result.acNo;
			$scope.empmasterData.contactNo = result.contactNo;
			$scope.empmasterData.emailId = result.emailId;
			$scope.empmasterData.passNo = result.passNo;
			$scope.empmasterData.placeIssue = result.placeIssue;
			$scope.empmasterData.contactAddr = result.contactAddr;
			$scope.empmasterData.isActive = result.isActive;
			$scope.empmasterData.accessRights = result.accessRights;
			$scope.empmasterData.agent = result.agent;
			$scope.empmasterData.fileRemarks = result.fileRemarks;
			$scope.empmasterData.assignedSupportUser = result.assignedSupportUser || '';
			$scope.originalIsActive =result.isActive;



			$scope.empmasterData.confDate = result.confDate;
			$scope.empmasterData.leaveDate = result.leaveDate;
			$scope.empmasterValidateData.isEdit = true;
			$scope.empmasterValidateData.empIdEdit = true;

			if (result.empId == 'M001') {
				$scope.empmasterValidateData.pswdEdit = false;
			} else {
				$scope.empmasterValidateData.pswdEdit = true;
			}

			$scope.empmasterData.isEdit = false;
			$scope.empmasterData.mulPort = result.mulPort;

			$http.get('app/empmaster/getFiles?empId=' + $scope.empmasterData.empId).then(function(response) {
				if (response.data.success) {
					$scope.csalogoFiles = [];
					// Normalize response format
					angular.forEach(response.data.files, function(file) {
						$scope.csalogoFiles.push({
							filename: file.fileName,
							filepath: file.filePath,
							empId: file.empId
						});
					});
					console.log("Calling getFiles for empId:", $scope.empmasterData.empId);
				} else {
					logger.logError("Error fetching uploaded files.");


				}
			}, function(error) {
				logger.logError("Failed to load uploaded files.");
			});



			// company location multiselect setup
			$http.get('app/serviceMaster/getCompanyLocation').success(function(datas) {
				$scope.companyLocationList = datas.objCompanyInfo;

				$timeout(function() {
					$("#serviceLocww").multiselect({
						maxHeight: 400,
						includeSelectAllOption: true,
						selectAllText: 'Select All',
						enableFiltering: true,
						enableCaseInsensitiveFiltering: true,
						filterPlaceholder: 'Search',
						numberDisplayed: 1
					});
				}, 3, false);

				$("#multiselect-button").addClass("width_100 input-sm line-height-5");

				$scope.compList = [];
				var valArr = result.serviceLoc.split(',');
				for (var i = 0; i < valArr.length; i++) {
					$("#serviceLocww").find("option[label=" + valArr[i] + "]").prop("selected", "selected");
					angular.forEach($scope.companyLocationList, function(value) {
						if (valArr[i] == value.id) {
							$scope.compList.push(value);
						}
					});
					$scope.empmasterData.lserviceLoc = $scope.compList;
				}
			});

			$('#confDate').show();
			$('#leaveDate').show();
		}
	}).error(function(data) {
		console.log("data" + data);
	});

	$scope.uploadFile = function(input) {
		$scope.$apply(function() {
			if (input.files && input.files.length > 0) {
				$scope.excelfile = input.files[0];
				console.log("Selected file:", $scope.excelfile.name);
			}
		});
	};
	
	 $scope.files = [];

	$scope.addImage = function() {
    if (!$scope.excelfile) {
        logger.logError("Please select the file");
        return;
    }

    var existing = $filter('filter')($scope.csalogoFiles, { filename: $scope.excelfile.name }, true);
    if (existing.length > 0) {
        logger.logError($scope.excelfile.name + " same file already added");
        return;
    }

    var fileCopy = $scope.excelfile; // ✅ store before async clears it
    var frmData = new FormData();
    frmData.append("file", fileCopy);
                $timeout(function() {
                    if (!$scope.files) {
                        $scope.files = [];
                    }
                    $scope.files.push(fileCopy); // ✅ correct file object
                    $scope.csalogoFiles.push({ filename: fileCopy.name });
                    $scope.csalogoFileName.push('filePath/' + fileCopy.name);
                    $scope.excelfile = null;

                    console.log("✅ File added. Current list:", $scope.files);
                });
	};

	$scope.downloadfile = function(filename) {
		const link = document.createElement("a");
		link.href = "/asset/" + filename;
		link.download = filename;
		document.body.appendChild(link);
		link.click();
		document.body.removeChild(link);
	};

	$scope.deleteuploadfiles = function(filename) {
		$scope.csalogoFiles = $scope.csalogoFiles.filter(f => f.filename !== filename);
		$scope.csalogoFileName = $scope.csalogoFileName.filter(name => !name.includes(filename));
		$scope.files = $scope.files.filter(f => f.name !== filename);
	};

	$scope.deleteuploadfiles1 = function(filename) {
		$scope.deleteuploadfiles(filename);
	};
	
	$scope.updateForm = function(empmasterForm, empmasterData, empmasterValidateData) {

		$scope.empmasterData.leaveDate = empmasterData.leaveDate;
		$scope.empmasterData.confDate = empmasterData.confDate;
		var updateRowData = empmasterData;

		var portCodes = "";
		angular.forEach($scope.empmasterData.lserviceLoc, function(item, key) {
			if (portCodes == "") {
				portCodes = item.id;
			} else {
				portCodes += "," + item.id;
			}
			$scope.empmasterData.serviceLoc = portCodes;
		});
		
		 if ($scope.originalIsActive !== $scope.empmasterData.isActive ) {
	        if ($scope.files.length === 0) {
	            logger.logError("Please select the file");
	            return;
	        }
   		 }

		$http.post('app/empmaster/update', updateRowData).success(function(result) {
			if (result) {
				$scope.uploadAllFiles(empId);
				logger.logSuccess("Updated successfully!");
				$state.go('app.master.employee.empmaster');
			} else {
				logger.logError("Not Updated!");
			}
		}).error(function(data) {
			console.log("data" + data);
		});
	}

	

	$scope.uploadAllFiles = function(empId) {
		if ($scope.files.length === 0) return;
		$scope.files.forEach(function(file) {
			var formData = new FormData();
			formData.append("file", file);
			formData.append("empId", empId);

			$.ajax({
				type: "POST",
				url: "app/empmaster/saveuploadfile",
				data: formData,
				contentType: false,
				processData: false,
				success: function(result) {
				}
			});
		});
	};

	
	
});

'use strict';
app.controller('empmasterUpdateCtrl', function($scope, toaster, $injector, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, $timeout) {

	$scope.empmasterData = {
		profileImg: '',
		pswd: '',
		newpswd: '',
		confrmPwd: '',
		oldPswd: ''
	};

	$scope.cancel = function() {
		$location.path("/home/dashboard");
	};

	$scope.selectFile = function(element) {
		$scope.uplFile = element.files[0];
	}

	$scope.save = function() {
		var uplFile = $scope.uplFile;
		var fileExtension = uplFile.name;
		var fName = [];
		fName = fileExtension.split(".");
		var frmData = new FormData();
		frmData.append("file", uplFile);
		$.ajax({
			type: "POST",
			url: "app/empmaster/userdetail",
			data: frmData,
			contentType: false,
			processData: false,
			success: function(result) {
				if (result.success) {
					logger.logSuccess("File Uploaded Successfully");
					$scope.empmasterData.profileImg = result.empmasterBean.profileImg;
				} else {
					logger.logError("Fail to Upload");
				}
			}
		});
	};

	if (parseInt(localStorage.getItem('getLoginDateDiff')) > 31)
		$rootScope.visibility = false;


	$scope.getData = function(empmasterForm, empmasterData, empmasterValidateData) {
		$http.get('app/empmaster/userdetail').success(function(result) {
			debugger;
			$scope.empmasterData = result;
		}).error(function(data) {
			console.log("data" + data);
		});
	};
	$scope.getData();

	// Password Change

	$scope.changePassword = function() {
		if ($scope.empmasterData.oldPswd != undefined && $scope.empmasterData.newpswd != undefined && $scope.empmasterData.confrmPwd != undefined && $scope.empmasterData.oldPswd != '' && $scope.empmasterData.newpswd != '' && $scope.empmasterData.confrmPwd != '' && $scope.empmasterData.oldPswd !== null && $scope.empmasterData.newpswd !== null && $scope.empmasterData.confrmPwd !== null) {
			$http.post('app/empmaster/pswdUpdate', $scope.empmasterData).success(function(data) {
				if (data.success) {
					logger.logSuccess("New Password successfully Updated!");
					//$location.path("/home/dashboard");
					//$location.path("/login");
					var url = window.location.href.split("#");
					$timeout(function() {
						if (parseInt(localStorage.getItem('getLoginDateDiff')) > 31) {
							$rootScope.visibility = true;
							localStorage.setItem('getLoginDateDiff', 0);
						}
						window.open(url[0] + "logout", '_self');
					}, 2000);

				} else {
					logger.logError(data.errors[0]);
				}
			}).error(function(data) {
				console.log("data" + data);
			});
		} else {
			logger.logError("Please Fill the Fields.");
		}
	}

});
