
'use strict';
app.controller('serviceProfileCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window) {
  

// Initial values
$scope.itemsByPage = 150;
$scope.limitCount = 10000;  // example default limit
$scope.offsetCount = 0;  // starts from 0
$scope.serviceList = [];

$scope.hideEditIcon = true;

// Initial service list fetch
$scope.serviceList = function () {
    var url = 'app/serviceProfileNew/serviceList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
    
    $http.get(url).then(function (response) {
        if (response.data.success && response.data.servicelist) {
            $scope.serviceList = angular.copy(response.data.servicelist);
            console.log("Service list retrieved:", $scope.serviceList);
        } else {
            logger.logError("Failed to load service list.");
        }
    }, function (error) {
        logger.logError("Error retrieving service list. Please try again.");
    });

    // Update offset for next pagination call
    $scope.offsetCount += $scope.limitCount;
};



// Fetch on load
$scope.serviceList();


  // File upload functionality
    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template: 'fileModal',
            scope: $scope
        });
    };

  $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };
    
    
    $scope.uploadFile = function(element) {
        $scope.$apply(function() {
            $scope.excelfile = element.files[0];
        });
    };
    
    $scope.uploadServiceProfileExcel = function(actionFlag) {
	ngDialog.close();
        if (!$scope.excelfile) {
            logger.logError("No file selected.");
            return;
        }
	
    var frmData = new FormData();
    frmData.append("file", $scope.excelfile);
    frmData.append("actionFlag", actionFlag);
    $.ajax({
        type: "POST",
        url: "app/serviceProfileNew/uploadfile", // Match the backend controller URL
        data: frmData,
        contentType: false,
        processData: false,
        success: function(result) {
            if (result.success) {
                logger.logSuccess(result.message);
                $scope.getList(); // refresh table
            } else {
                logger.logError(result.message);
            }
        },
        error: function() {
            logger.logError("File upload failed.");
        }
    });
};

  $scope.editRow = function(serviceItem) {
        console.log(serviceItem);
        $location.url('/operations/report/serviceProfile/Edit?slno=' + serviceItem.slno);
    };
    $scope.downloadFileNew=function(){
    $("#tbbulkExportNew").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbbulkExportNew').simulateClick('click');
    }
$scope.add = function() {
    $state.go('app.operations.report.serviceProfile-Add');
};




});

app.controller('serviceProfileEditCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window,toaster,$timeout,$filter) {

    $scope.serviceProfileData = {};
    $scope.originalServiceProfileData = {};
    
    
	$scope.serviceProfileData = {
		files: [],
		fileList: [],
	};

    var sino = $location.search().slno;
    $scope.isEditMode = !!sino; // true if slno is present

    if ($scope.isEditMode) {
        var url = 'app/serviceProfileNew/editList?slno=' + sino;
        $http.get(url).success(function(data) {
            console.log("Edit data loaded:", data);
            $scope.serviceProfileData = angular.copy(data);
            $scope.originalServiceProfileData = angular.copy(data);
        }).error(function(data) {
            logger.logError("Error loading service profile");
        });
    }

    // Save/Add for new
	$scope.save = function(serviceProfileData) {
		$http.post('app/serviceProfileNew/addservicepro', serviceProfileData).success(function(result) {
			if (result.success) {
				if ($scope.files.length > 0) {
					angular.forEach($scope.files, function(files, index) {
						var frmData = new FormData();
						frmData.append("file", files);
						frmData.append("serviceCode", result.serviceCode);
						$.ajax({
							type: "POST",
							url: "app/serviceProfileNew/uploadImageBlob",
							data: frmData,
							contentType: false,
							processData: false,
							success: function(result) {
								logger.logSuccess("File Uploaded Sucessfully!");
								// $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
							}
						});
					});

				}
				logger.logSuccess("Service Profile added successfully");
				$state.go('app.operations.report.serviceProfile');
			} else {
				logger.logSuccess("Add failed");
				//$state.go('app.operations.report.serviceProfile');
			}
		}).error(function(error) {
			logger.logError("Add failed");
		});
	};

    // Update for existing
	$scope.update = function(serviceProfileData) {
		serviceProfileData.slno = sino;
		$http.post('app/serviceProfileNew/updateservicepro', serviceProfileData).success(function(result) {
			if (result.success) {
				if ($scope.files.length > 0) {
					angular.forEach($scope.files, function(files, index) {
						var frmData = new FormData();
						frmData.append("file", files);
						frmData.append("serviceCode", result.serviceCode);
						$.ajax({
							type: "POST",
							url: "app/serviceProfileNew/uploadImageBlob",
							data: frmData,
							contentType: false,
							processData: false,
							success: function(result) {
								logger.logSuccess("File Uploaded Sucessfully!");
								// $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
							}
						});
					});

				}
				logger.logSuccess("Service Profile updated successfully");
				$state.go('app.operations.report.serviceProfile');
			} else {
				logger.logSuccess("Update failed");
				//$state.go('app.operations.report.serviceProfile');
			}
		}).error(function(error) {
			logger.logError("Update failed");
		});
	};

    $scope.Reset = function() {
        if ($scope.originalServiceProfileData && Object.keys($scope.originalServiceProfileData).length > 0) {
            $scope.serviceProfileData = angular.copy($scope.originalServiceProfileData);
        } else {
            logger.logError("Original data not loaded. Cannot reset.");
        }
    };

    $scope.cancel = function() {
        $state.go('app.operations.report.serviceProfile');
    };
    
	$rootScope.uploadFile = function(element) {
		const maxSizeBytes = 12 * 1024 * 1024;
		if (element.files[0].size > maxSizeBytes) {
			logger.logError("File size exceeds 12MB. Please upload a smaller file.");
			return;
		}
		$scope.excelfile = element.files[0];
	}

	$scope.files = [];
	//$scope.reasonField = true;
	$scope.adduploadfiles = function() {
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.serviceProfileData.fileList, {
				filename: $scope.excelfile.name
			}, true);
		}


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			if ($scope.serviceProfileData.fileList == null) {
				$scope.serviceProfileData.fileList = [];
			}
			obj = $filter('filter')($scope.serviceProfileData.fileList, {
				filename: $scope.excelfile.name
			}, true);
		}


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFileServiceProfile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.serviceProfileData.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								vendorCode: ''
							});
						}, 1000);

					}
				}
			});

		}

	}

	$scope.deleteuploadfiles = function(serviceCode, filename, index) {
		var serviceCode = serviceCode;
		
		$scope.tempfiles = [];
		$scope.tempfilename = [];
		$scope.serviceProfileData.filename = filename;
		$scope.serviceProfileData.serviceCode = serviceCode
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			}
		});
		var myURL = 'app/serviceProfileNew/deleteFiles';
		$http({
			method: 'post',
			url: myURL,
			data: $scope.serviceProfileData,
		}).success(function(data) {
			if (data == true) {
				$scope.serviceProfileData.fileList.splice(index, 1);
				/*  $scope.files = $scope.tempfiles;
				  $scope.serviceProfileData.fileList = $scope.tempfilename;*/
				$scope.tempfiles.push(row);
			}
		})
	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}
});







/*
app.controller('serviceProfileEditCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window) {

$scope.isEditMode = true;  // Edit mode

    $scope.serviceProfileData = {};
    $scope.portList = [];
        $scope.originalServiceProfileData = {};
	var sino = $location.search().slno;
    // Optional: Load port list (if used in form)
//    $http.get('app/serviceProfile/getPortData').success(function(datas) {
//        $scope.portList = datas.lReportBuilderBean;
//    }).error(function(data) {
//        logger.logError("Failed to load port list");
//    });

    // Load existing service profile by slNo (for editing)
    if (sino !== undefined) {
        var url = 'app/serviceProfile/getBySlNo?slno=' + sino;

        $http.get(url).success(function(data) {
            console.log("Edit data loaded:", data);
$scope.serviceProfileData = angular.copy(data);
$scope.originalServiceProfileData = angular.copy(data);

        }).error(function(data) {
            logger.logError("Error loading service profile");
        });
    }

    // Update function
    $scope.update = function(serviceProfileData) {
	
        serviceProfileData.slno = sino;
            $http.post('app/serviceProfile/updateservicepro', serviceProfileData).success(function(response) {
                logger.logSuccess("Service Profile updated successfully");
                $state.go('app.operations.report.serviceProfile'); // Redirect back to list
            }).error(function(error) {
                logger.logError("Update failed");
            });
        
    };
    
$scope.Reset = function() {
    console.log("🔁 Reset triggered");
    console.log("Original:", $scope.originalServiceProfileData);
    console.log("Current:", $scope.serviceProfileData);

    if ($scope.originalServiceProfileData && Object.keys($scope.originalServiceProfileData).length > 0) {
        $scope.serviceProfileData = angular.copy($scope.originalServiceProfileData);
    } else {
        logger.logError("Original data not loaded. Cannot reset.");
    }
};



    // Cancel function
    $scope.cancel = function() {
        $state.go('app.operations.report.serviceProfile');
    };
});
*/





    







