'use strict';
app.controller('CustCCEditCtrl', function($scope, $rootScope, $http,$injector, $location, logger, $filter,$timeout, $log, ngDialog, $modal, utilsService,validationService,toaster,sharedProperties) { 

 $scope.allFiles = [];
 $scope.idList = [];
 $scope.noInfo = false;
       
    //Cancel
    $scope.cancel = function() {
        $location.path("/general/CustomerPayerCodeCreate/list");
    };
   
    $scope.customerDetails = {
            customerName: '',
            customerCode : '' ,
            location : '' ,
            address:'',
            type:'C',
            email:'',
            tradeLicense:'',
            purpose:'',
            incorporationNo:'' ,
            vatGst:'',
            businessActivity:'',
            edit:true,
            acting : 'N',
            principalName :'',
            principalNo:'',
            domicile:'',
            contactPerson:'',
            teleFax:'',
            reqCopies:'',
            principalrel:'',
            isIndividual:'',
            isCompany:'',
            isPartnership:'',
            isOthers:'',
            reqCopiesId:'',
            reqCopiesCon:'',
            reqCopiesCR:'',
            reqCopiesAP:'',
            reqCopiesOC:'',
            reqCopiesDC:'',
            filesId:[],
            filesCon:[],
            filesCR:[],
            filesOC:[],
            filesDC:[],
            filesAP:[],
            filesTL:[],
            filesTC:[],
            filesOWN:[],
            filesAO:[],
            requestDate:'',
            approveDate:'',
            rejDate:'',
            status:'',
            informationReq:'',
            approvedBy:'',
            rejectedBy:'',
            refCode:'',
            remarks:'',
            legalapprove:''
   };
    
  //  $scope.customerDetails.edit = true;
    //Reset on add mode
    $scope.reset = function() {
        $scope.customerDetails=[];   
    };
    
    
	$scope.$watch('customerDetails.isIndividual', function(newValue, oldValue) {
		if (newValue != null && newValue != undefined && newValue != '') {
			$scope.individualReqCopies = true;
		} else {
			$scope.individualReqCopies = false;
		}
	});
	
		$scope.$watch('customerDetails.isCompany', function(newValue, oldValue) {
		if (newValue != null && newValue != undefined && newValue != '') {
			$scope.companyReqCopies = true;
		} else {
			$scope.companyReqCopies = false;
		}
	});
    
    console.log($scope.customerDetails)
    
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
    
     //  (1) File Upload For Req Copies Customer (ID Card/Passport/Driving License(DL))
   
    $scope.files = [];
    $scope.customerDetails.filesId = [];
    $scope.adduploadfilesId = function() {
	
	  //$scope.customerDetails.filesId = [];
	 var fileInput = document.getElementById('fileUploadId');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesId, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesId.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'RID';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});  
			
		}

    }
    $scope.deleteuploadfilesId = function(filename,custCode) {
        $scope.tempfiles = [];
         $scope.tempfiles1 = [];
         $scope.tempfiles2 = [];
        $scope.tempfilename = [];
        var id = 'RID';
        var customerCode = $location.search().customerCode;
        
    		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
			$http.get(url).success(function(data) {
				if (data.success) {
					
					angular.forEach($scope.files, function(row, index) {
						if (filename != row.name) {
							$scope.tempfiles.push(row);
						}

					});

					angular.forEach($scope.allFiles, function(row, index) {
						if (filename != row.name) {
							$scope.tempfiles1.push(row);
							$scope.tempfiles2.push($scope.idList[index]);
						}

					});

					angular.forEach($scope.customerDetails.filesId, function(row, index) {
						if (filename != row.filename) {
							$scope.tempfilename.push(row);
						}

					});

					$scope.files = $scope.tempfiles;
					$scope.allFiles = $scope.tempfiles1;
					$scope.idList = $scope.tempfiles2;
					$scope.customerDetails.filesId = $scope.tempfilename;

				} else {
					
					angular.forEach($scope.files, function(row, index) {
						if (filename != row.name) {
							$scope.tempfiles.push(row);
						}

					});

					angular.forEach($scope.allFiles, function(row, index) {
						if (filename != row.name) {
							$scope.tempfiles1.push(row);
							$scope.tempfiles2.push($scope.idList[index]);
						}

					});

					angular.forEach($scope.customerDetails.filesId, function(row, index) {
						if (filename != row.filename) {
							$scope.tempfilename.push(row);
						}

					});

					$scope.files = $scope.tempfiles;
					$scope.allFiles = $scope.tempfiles1;
					$scope.idList = $scope.tempfiles2;
					$scope.customerDetails.filesId = $scope.tempfilename;
				}
			});

    }
        
     //  (2) File Upload For Req Copies Customer Proof of Domicile Country**
    
    $scope.files = [];
    $scope.customerDetails.filesCon = [];
    $scope.adduploadfilesCon = function() {
	
	
	 var fileInput = document.getElementById('fileUploadCon');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesCon, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesCon.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'CON';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});
			
		}

    }
	$scope.deleteuploadfilesCon = function(filename, tindex) {
		$scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.tempfilename = [];
		var id = 'CON';
		var customerCode = $location.search().customerCode;

		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
		$http.get(url).success(function(data) {
			if (data.success) {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesCon, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesCon = $scope.tempfilename;

			} else {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesCon, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesCon = $scope.tempfilename;
			}
		});
	}
    
     //  (3)  File Upload For Req Copies Customer Company Registration (CR) 
    
    $scope.files = [];
    $scope.customerDetails.filesCR = [];
    $scope.adduploadfilesCR = function() {
	
	 var fileInput = document.getElementById('fileUploadCR');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesCR, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesCR.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'CR';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});
			
		}

    }
    $scope.deleteuploadfilesCR = function(filename,tindex) {
       $scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.tempfilename = [];
		var id = 'CR';
		var customerCode = $location.search().customerCode;

		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
		$http.get(url).success(function(data) {
			if (data.success) {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesCR, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesCR = $scope.tempfilename;

			} else {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesCR, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesCR = $scope.tempfilename;
			}
		});
    }
    
     //  (4) File Upload For Req Copies Customer Proof of Domicile Country**
    
    $scope.files = [];
    $scope.customerDetails.filesAP = [];
    $scope.adduploadfilesAP = function() {
	
	 var fileInput = document.getElementById('fileUploadAP');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesAP, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesAP.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'AP';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});
			
		}

    }
    $scope.deleteuploadfilesAP = function(filename,tindex) {
        $scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.tempfilename = [];
		var id = 'AP';
		var customerCode = $location.search().customerCode;

		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
		$http.get(url).success(function(data) {
			if (data.success) {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesAP, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesAP = $scope.tempfilename;

			} else {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesAP, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesAP = $scope.tempfilename;
			}
		});
    }
    
    
     //  (5) File Upload For Req Copies Customer Proof of Domicile Country**
    
    $scope.files = [];
    $scope.customerDetails.filesOC = [];
    $scope.adduploadfilesOC = function() {
	
	 var fileInput = document.getElementById('fileUploadOC');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesOC, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesOC.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'OC';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});
			
		}

    }
    $scope.deleteuploadfilesOC = function(filename,tindex) {
         $scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.tempfilename = [];
		var id = 'OC';
		var customerCode = $location.search().customerCode;

		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
		$http.get(url).success(function(data) {
			if (data.success) {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesOC, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesOC = $scope.tempfilename;

			} else {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesOC, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesOC = $scope.tempfilename;
			}
		});

    }    
    
     // (6) File Upload For Req Copies Customer Proof of Domicile Country**
    
    $scope.files = [];
    $scope.customerDetails.filesDC = [];
    $scope.adduploadfilesDC = function() {
	
	 var fileInput = document.getElementById('fileUploadDC');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesDC, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesDC.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'DC';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});
			
		}

    }
    $scope.deleteuploadfilesDC = function(filename,tindex) {
         $scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.tempfilename = [];
		var id = 'DC';
		var customerCode = $location.search().customerCode;

		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
		$http.get(url).success(function(data) {
			if (data.success) {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesDC, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesDC = $scope.tempfilename;

			} else {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesDC, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesDC = $scope.tempfilename;
			}
		});
    }
     //  (7)  File Upload For Trade license (TL) 
    
    $scope.files = [];
    $scope.customerDetails.filesTL = [];
    $scope.adduploadfilesTL = function() {
	
	 var fileInput = document.getElementById('fileUploadTL');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesTL, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesTL.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'TL';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});
			
		}

    }
    $scope.deleteuploadfilesTL = function(filename,tindex) {
        $scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.tempfilename = [];
		var id = 'TL';
		var customerCode = $location.search().customerCode;

		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
		$http.get(url).success(function(data) {
			if (data.success) {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesTL, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesTL = $scope.tempfilename;

			} else {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesTL, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesTL = $scope.tempfilename;
			}
		});
    }
    
     //  (8)  File Upload For Tax certificate (TC) 
    
    $scope.files = [];
    $scope.customerDetails.filesTC = [];
    $scope.adduploadfilesTC = function() {
	
	 var fileInput = document.getElementById('fileUploadTC');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesTC, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesTC.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'TC';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});
			
		}

    }
    $scope.deleteuploadfilesTC = function(filename,tindex) {
		$scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.tempfilename = [];
		var id = 'TC';
		var customerCode = $location.search().customerCode;

		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
		$http.get(url).success(function(data) {
			if (data.success) {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesTC, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesTC = $scope.tempfilename;

			} else {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesTC, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesTC = $scope.tempfilename;
			}
		});
    }
    
    
     //  (9)  File Upload For Ownership certificate (OWN) 
    
    $scope.files = [];
    $scope.customerDetails.filesOWN = [];
    $scope.adduploadfilesOWN = function() {
	
	 var fileInput = document.getElementById('fileUploadOWN');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesOWN, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesOWN.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'OWN';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});
			
		}

    }
    $scope.deleteuploadfilesOWN = function(filename,tindex) {
		$scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.tempfilename = [];
		var id = 'OWN';
		var customerCode = $location.search().customerCode;

		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
		$http.get(url).success(function(data) {
			if (data.success) {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesOWN, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesOWN = $scope.tempfilename;

			} else {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesOWN, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesOWN = $scope.tempfilename;
			}
		});
    }
    
     //  (10)  File Upload For Proof of address of the office (AO) 
    
    $scope.files = [];
    $scope.customerDetails.filesAO = [];
    $scope.adduploadfilesAO = function() {
	
	 var fileInput = document.getElementById('fileUploadAO');
	 $scope.excelfile = fileInput.files[0];
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.customerDetails.filesAO, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.customerDetails.filesAO.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: '',
								flag:true
							});
							$scope.allFiles.push($scope.excelfile);
							var id = 'AO';
							$scope.idList.push(id);
						}, 1000);
					}
				}
			});
			
		}

    }
    $scope.deleteuploadfilesAO = function(filename,tindex) {
        $scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.tempfilename = [];
		var id = 'AO';
		var customerCode = $location.search().customerCode;

		var url = 'app/customerCC/deleteFiles?fileName=' + filename + '&refId=' + id + '&custpay=' + customerCode;
		$http.get(url).success(function(data) {
			if (data.success) {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesAO, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesAO = $scope.tempfilename;

			} else {

				angular.forEach($scope.files, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles.push(row);
					}

				});

				angular.forEach($scope.allFiles, function(row, index) {
					if (filename != row.name) {
						$scope.tempfiles1.push(row);
						$scope.tempfiles2.push($scope.idList[index]);
					}

				});

				angular.forEach($scope.customerDetails.filesAO, function(row, index) {
					if (filename != row.filename) {
						$scope.tempfilename.push(row);
					}

				});

				$scope.files = $scope.tempfiles;
				$scope.allFiles = $scope.tempfiles1;
				$scope.idList = $scope.tempfiles2;
				$scope.customerDetails.filesAO = $scope.tempfilename;
			}
		});
    }
    
    //Edit Functionality
    
     var customerCode = $location.search().customerCode;
    
     if (customerCode != undefined) {
		
        $http.post('app/customerCC/edit', customerCode).success(function(result) {

            if (result.success == false) {
                logger.logError("Error! Please Try Again");
        }else {
            console.log("result::::::::::::::::;EDIT_DATA");
            console.log(result);

           // $scope.customerDetails.edit = true;
            $scope.customerDetails = result.custPayBean;
            
				if ($scope.customerDetails.informationNeeded != null && $scope.customerDetails.informationNeeded != '') {
					$scope.noInfo = false;
				} else {
					$scope.noInfo = true;
				}
            
				if ($scope.customerDetails.isIndividual == 'true') {
					$scope.customerDetails.isIndividual = true;
				}else{
					$scope.customerDetails.isIndividual = false;
				}
				if ($scope.customerDetails.isCompany== 'true') {
					$scope.customerDetails.isCompany = true;
				}else{
					$scope.customerDetails.isCompany = false;
				}
				if ($scope.customerDetails.isPartnership== 'true') {
					$scope.customerDetails.isPartnership = true;
				}else{
					$scope.customerDetails.isPartnership = false;
				}
				if ($scope.customerDetails.isOthers == 'true') {
					$scope.customerDetails.isOthers = true;
				}else{
					$scope.customerDetails.isOthers = false;
				}
				if ($scope.customerDetails.reqCopiesId == 'true') {
					$scope.customerDetails.reqCopiesId = true;
				}else{
					$scope.customerDetails.reqCopiesId = false;
				}
				if ($scope.customerDetails.reqCopiesCon == 'true') {
					$scope.customerDetails.reqCopiesCon = true;
				}else{
					$scope.customerDetails.reqCopiesCon = false;
				}
				if ($scope.customerDetails.reqCopiesCR == 'true') {
					$scope.customerDetails.reqCopiesCR = true;
				}else{
					$scope.customerDetails.reqCopiesCR = false;
				}
				if ($scope.customerDetails.reqCopiesAP == 'true') {
					$scope.customerDetails.reqCopiesAP = true;
				}else{
					$scope.customerDetails.reqCopiesAP = false;
				}
				if ($scope.customerDetails.reqCopiesOC == 'true') {
					$scope.customerDetails.reqCopiesOC = true;
				}else{
					$scope.customerDetails.reqCopiesOC = false;
				}
				if ($scope.customerDetails.reqCopiesDC == 'true') {
					$scope.customerDetails.reqCopiesDC = true;
				}else{
					$scope.customerDetails.reqCopiesDC   = false;
				}
				
				if(result.custPayBean.fileList.length > 0){
					for(var i=0;i<result.custPayBean.fileList.length;i++){

						if (i == 0) {
							$scope.customerDetails.filesId = [];
							$scope.customerDetails.filesCon = [];
							$scope.customerDetails.filesCR = [];
							$scope.customerDetails.filesAP = [];
							$scope.customerDetails.filesOC = [];
							$scope.customerDetails.filesDC = [];
							$scope.customerDetails.filesTL = [];
							$scope.customerDetails.filesTC = [];
							$scope.customerDetails.filesOWN = [];
							$scope.customerDetails.filesAO = [];
						}

						if (result.custPayBean.fileList[i].refCode != null) {

							if (result.custPayBean.fileList[i].refCode.startsWith('RID')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesId.push(file);

							} else if (result.custPayBean.fileList[i].refCode.startsWith('CON')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesCon.push(file);

							} else if (result.custPayBean.fileList[i].refCode.startsWith('CR')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesCR.push(file);

							} else if (result.custPayBean.fileList[i].refCode.startsWith('AP')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesAP.push(file);

							} else if (result.custPayBean.fileList[i].refCode.startsWith('OC')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesOC.push(file);

							} else if (result.custPayBean.fileList[i].refCode.startsWith('DC')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesDC.push(file);

							} else if (result.custPayBean.fileList[i].refCode.startsWith('TL')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesTL.push(file);

							} else if (result.custPayBean.fileList[i].refCode.startsWith('TC')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesTC.push(file);

							} else if (result.custPayBean.fileList[i].refCode.startsWith('OWN')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesOWN.push(file);

							} else if (result.custPayBean.fileList[i].refCode.startsWith('AO')) {

								var file = {
									"filename": result.custPayBean.fileList[i].filename,
									"filepath": result.custPayBean.fileList[i].filepath,
									"custcode": result.custPayBean.customerCode
								};
								$scope.customerDetails.filesAO.push(file);

							}
						}
					}
				}
				
          
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    
    }
    
    
     // Update
     
	$scope.updateData = function(CustomerDetForm, customerDetails) {
		
		if($scope.customerDetails.remarks != '' && $scope.customerDetails.remarks != null){
		
		var button = document.getElementById('myButton');
		button.disabled = true;
		var button1 = document.getElementById('myButton1');
		button1.disabled = true;
		var button2 = document.getElementById('myButton2');
		button2.disabled = true;
		//$scope.idList = [];

		if (new validationService().checkFormValidity($scope.CustomerDetEditForm)) {
			$http.post('app/customerCC/update', $scope.customerDetails).success(function(result) {
				console.log("result")
				console.log(result)
				if (result) {
					//$scope.idList.push(result.custPayBean.customerCode);
					var ind = result.custPayBean.oldCount;
					if ($scope.allFiles.length > 0) {
						angular.forEach($scope.allFiles, function(files, index) {
							var frmData = new FormData();
							ind = ind + 1;
							frmData.append("files", files);
							frmData.append("refcode", ind);
							frmData.append("code", result.custPayBean.customerCode);
							frmData.append("refid", $scope.idList[index]);
							$.ajax({
								type: "POST",
								url: "app/customerCC/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									
								}
							});
						});

					}
					logger.logSuccess(result.message);
					$location.path('/general/CustomerPayerCodeCreate/list');
					
				} else {
					logger.logError(result.message);
				}
			}).error(function(result) {
				console.log("data" + result);
			});
		}
		else {
			toaster.pop('error', "Please fill the required fields",
				logger.getErrorHtmlNew($scope.CustomerDetEditForm.$validationSummary), 5000, 'trustedHtml');
		}
		}else{
			logger.logError("Please Enter Remarks to Update (or) to Give Request");
		}

	}

     // Send Mail to Legal team Functionality
   
    $scope.requestForApproval = function(CustomerDetForm,customerDetails,status) {  
	
	if(status.includes('SR')){
		$scope.customerDetails.status = 'Requested For Approval';
	}
	
	ngDialog.open({
				scope: $scope,
				template: 'views/master/general/custCodeCretPopUp',
			});
	}
    
	$scope.sendApproval = function(CustomerCode, customerDetails) {

		if ($scope.customerDetails.requestDate != undefined && $scope.customerDetails.requestDate != '') {
			$http.post('app/customerCC/sendMailLegal', $scope.customerDetails).success(function(result) {
				console.log("result")
				console.log(result)
				if (result) {
					logger.logSuccess("Approval Mail Sent Successfully");
					ngDialog.close();
					$location.path('/general/CustomerPayerCodeCreate/list');
				} else {
					logger.logError("Error ! Approval Mail Not Sent!");
				}
			}).error(function(result) {
				console.log("data" + result);
			});
		}
		else {
			logger.logError("Please Enter Request Date!");
		}

	}
	
	  // Send Mail to Pricing team Functionality and Update approval or rejected Date in the System
   
    $scope.requestToPricing = function(CustomerDetForm,customerDetails,status) {  
	
	if(status.includes('A')){
		$scope.customerDetails.status = 'APPROVED';
	}else if(status.includes('R')){
		$scope.customerDetails.status = 'REJECTED';
	}
	
	
	ngDialog.open({
				scope: $scope,
				template: 'views/master/general/custCodeCretPopUpLegal',
			});
	}
    
	$scope.sendApprovalPricing = function(CustomerCode, customerDetails) {

		if (($scope.customerDetails.approveDate != undefined && $scope.customerDetails.approveDate != '')) {
			$http.post('app/customerCC/sendMailPricing', $scope.customerDetails).success(function(result) {
				console.log("result")
				console.log(result)
				if (result) {
					logger.logSuccess("Approved and Alert Mail Sent Successfully to Pricing");
					ngDialog.close();
					//$location.path('/general/CustomerPayerCodeCreate/list');
				} else {
					logger.logError("Error in Approval! Mail Not Sent!");
				}
			}).error(function(result) {
				console.log("data" + result);
			});
		} else if ( ($scope.customerDetails.rejDate != undefined && $scope.customerDetails.rejDate != '')){
			$http.post('app/customerCC/sendMailPricing', $scope.customerDetails).success(function(result) {
				console.log("result")
				console.log(result)
				if (result) {
					logger.logSuccess("Request Rejected!");
					ngDialog.close();
					//$location.path('/general/CustomerPayerCodeCreate/list');
				} else {
					logger.logError("Error in Reject!");
				}
			}).error(function(result) {
				console.log("data" + result);
			});
		}
		else {
			logger.logError("Please Enter Date!");
		}

	}
	
	 $scope.reqInfo = function(CustomerDetForm,customerDetails,status) {  
	
	
		$scope.customerDetails.status = 'WAITING';
	
	
	
	ngDialog.open({
				scope: $scope,
				template: 'views/master/general/custCodeCretPopUpLegal',
			});
	}
    
	$scope.reqMoreInfo = function(CustomerCode, customerDetails) {

		if (($scope.customerDetails.informationReq != undefined && $scope.customerDetails.informationReq != '')) {
			$http.post('app/customerCC/reqMoreInformation', $scope.customerDetails).success(function(result) {
				console.log("result")
				console.log(result)
				if (result) {
					logger.logSuccess("Request Successful!!!");
					ngDialog.close();
					//$location.path('/general/CustomerPayerCodeCreate/list');
				} else {
					logger.logError("Error in Request!");
				}
			}).error(function(result) {
				console.log("data" + result);
			});
		} 
		else {
			logger.logError("Please Enter Some Info Required to Re-Request!");
		}

	}
	
	$scope.closeThisDialog = function(){
		ngDialog.close();
	}
	
	//Redirecting Page For Creating Customer
	$scope.convertCustPay = function(){
		
		if (($scope.customerDetails.type == 'C')) {
		$location.url('/controlscreen/customer/add?customerCode='+$scope.customerDetails.customerCode);
		}else{
			  $location.url('/controlscreen/payer/add?customerCode='+$scope.customerDetails.customerCode);
		}
		
	}
	

});   