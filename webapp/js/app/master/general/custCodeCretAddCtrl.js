'use strict';
app.controller('CustCCAddCtrl', function($scope, $rootScope, $http,$injector, $location, logger, $filter,$timeout, $log, ngDialog, $modal, utilsService,validationService,toaster,sharedProperties) { 
   
   $scope.allFiles = [];
   $scope.idList = [];
      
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
            edit:false,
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
            requestDate:''
   };
    
    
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
								quotation: ''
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
    $scope.deleteuploadfilesId = function(filename,tindex) {
        $scope.tempfiles = [];
         $scope.tempfiles1 = [];
         $scope.tempfiles2 = [];
        $scope.tempfilename = [];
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
         $scope.allFiles= $scope.tempfiles1;
         $scope.idList = $scope.tempfiles2;
        $scope.customerDetails.filesId = $scope.tempfilename;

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
								quotation: ''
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
								quotation: ''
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
         $scope.allFiles= $scope.tempfiles1;
         $scope.idList =  $scope.tempfiles2;
        $scope.customerDetails.filesCR = $scope.tempfilename;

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
								quotation: ''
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
         $scope.allFiles= $scope.tempfiles1;
         $scope.idList =  $scope.tempfiles2;
        $scope.customerDetails.filesAP = $scope.tempfilename;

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
								quotation: ''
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
         $scope.allFiles= $scope.tempfiles1;
         $scope.idList =  $scope.tempfiles2;
        $scope.customerDetails.filesOC = $scope.tempfilename;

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
								quotation: ''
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
         $scope.allFiles= $scope.tempfiles1;
         $scope.idList =  $scope.tempfiles2;
        $scope.customerDetails.filesDC = $scope.tempfilename;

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
								quotation: ''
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
         $scope.allFiles= $scope.tempfiles1;
         $scope.idList =  $scope.tempfiles2;
        $scope.customerDetails.filesTL = $scope.tempfilename;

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
								quotation: ''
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
         $scope.allFiles= $scope.tempfiles1;
         $scope.idList =  $scope.tempfiles2;
        $scope.customerDetails.filesTC = $scope.tempfilename;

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
								quotation: ''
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
         $scope.allFiles= $scope.tempfiles1;
         $scope.idList =  $scope.tempfiles2;
        $scope.customerDetails.filesOWN = $scope.tempfilename;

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
								quotation: ''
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
         $scope.allFiles= $scope.tempfiles1;
         $scope.idList =  $scope.tempfiles2;
        $scope.customerDetails.filesAO = $scope.tempfilename;

    }
    
    // Save Functionality
   
    $scope.saveData = function(CustomerDetForm,customerDetails) {  
	
		var ind = 1;
		
	if (new validationService().checkFormValidity($scope.CustomerDetForm)) {
            $http.post('app/customerCC/save', $scope.customerDetails).success(function(result) {
                console.log("result")
                console.log(result)
                if (result) {
					if ($scope.allFiles.length > 0) {
						angular.forEach($scope.allFiles, function(files, index) {
							var frmData = new FormData();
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
							ind = ind + 1;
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
       else{
           toaster.pop('error', "Please fill the required fields", 
                   logger.getErrorHtmlNew($scope.CustomerDetForm.$validationSummary), 5000, 'trustedHtml');
             }
             
    }
	    
});