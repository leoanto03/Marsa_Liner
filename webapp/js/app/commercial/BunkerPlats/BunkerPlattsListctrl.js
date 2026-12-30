/**
 * 
 */'use strict';
app.controller('BunkerPlattsListctrl', function($scope, $rootScope, $http, sharedProperties, $location, logger, $log, ngDialog, $state, $modal, utilsService,$timeout,$controller, $stateParams, $window) {
	
    $('#fromDateSearch').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $('#toDateSearch').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

        $http.post('app/dashboard/getUserObj').success(function(datas){
            $scope.userId = datas.userId;
            $scope.companyCode=datas.companyCode;
        }).error(function(datas){
            logger.logError("Error");
        });

	$scope.showExcel = true;
	$scope.dataLoopCount = 0;
	$scope.from = 0;
	$scope.to = 100;
	$scope.hideUploadIcon = false;
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.newCollection = [];
	$scope.newdisplayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.searchListLSMGO = [];
	$scope.searchListVLSFO = [];
	$scope.headerList = [];
	$scope.showtableLSMGO = false;
	$scope.showtableVLSFO = false;
	
    $scope.isUpload=false;
    $scope.isAdd=true;
    $scope.showExcel=false;
	$scope.hideEditIcon=true;

    $scope.bunkerPlatts ={
            fromDateFilter :'',
            toDateFilter :''    
    };

	$scope.add = function() {
		$state.go('app.commercial.bunkerPlats.add');
	};
	

	$scope.bunkerDiffTrigger = function() {
        $http.post('app/bunkerplats/triggerBunkerDiffSchedule').success(function(data) {
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
	
	$scope.addCalSpclPorts = function() {
		$state.go('app.commercial.bunkerPlats.addSpclPorts');
	};

	$scope.getList = function() {

		/*var url = 'app/bunkerplats/list'
		$http.get(url).success(function(data) {
			console.log("data.objPortMaster");
			console.log(data.objPortMaster);
			if (data.success == true) {
				console.log(data);
				$scope.rowCollection = data.dataList;
				$scope.newCollection = data.psaList;
			}
		});*/		
        $http.post('app/bunkerplats/list', $scope.bunkerPlatts).success(function(data) {
			console.log("data.objPortMaster");
			console.log(data.objPortMaster);
			if (data.success == true) {
				console.log(data);
				$scope.rowCollection = data.dataList;
				$scope.newCollection = data.psaList;
			}
		});
	};

	$scope.getList();
	
	
	$scope.resetData = function() {
	$scope.bunkerPlatts ={
            fromDateFilter :'',
            toDateFilter :''    
    };
	$scope.getList();
	};
	/** ********Add,Edit and Delete******** */

	$scope.tenderCalendar = {
		tenderCalendarId: '',
		tenderContract: '',
		customer: '',
		startDate: '',
		endDate: '',
		revalidDate: '',
		contactPerson: '',
		emailAddress: '',
		remarks: '',
		isEdit: false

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

	$scope.fileUpload = function() {
		var isOpenModal = true;

		if (isOpenModal) {
			ngDialog.close();
			ngDialog.open({
				template: 'fileupload',
				scope: $scope
			});
		}

	}

	$rootScope.uploadbulkFile = function(element) {
		$scope.excelfile = element.files[0];
		console.log($scope.excelfile);
	}

	$scope.downloadbulkFileNew = function() {
		$("#tbbulkUpload").bind('click', function() {
		});
		$('#tbbulkUpload').simulateClick('click');
	}

	$scope.downloadbulkFileNewCSV = function() {
		$("#tbbulkUploadCSV").bind('click', function() {
		});
		$('#tbbulkUploadCSV').simulateClick('click');
	}

	$rootScope.uploadFile = function() {
		ngDialog.close();
		var excelfile = $scope.excelfile;
		var fileExtension = excelfile.name;
		var fName = [];
		fName = fileExtension.split(".");
		for (var i = 0; i < fName.length; i++) {
			if (fName[i].toUpperCase() == "XLS" || fName[i].toUpperCase() == "XLSX") {
				var frmData = new FormData();
				frmData.append("file", excelfile);
				$.ajax({
					type: "POST",
					url: "app/bunkerplats/bulkuploadfile",
					data: frmData,
					contentType: false,
					processData: false,
					success: function(result) {
						if (result.success) {
							logger.logSuccess(result.message);
							$scope.getTranslationList();
						} else {
							logger.logError(result.message);
						}

					}

				});
			} else if (fName[i].toUpperCase() == "CSV") {
				var frmData = new FormData();
				frmData.append("file", excelfile);
				$.ajax({
					type: "POST",
					url: "app/bunkerplats/bulkuploadCSVfile",
					data: frmData,
					contentType: false,
					processData: false,
					success: function(result) {
						if (result.success) {
							logger.logSuccess(result.message);
							$scope.getTranslationList();
						} else {
							logger.logError(result.message);
						}

					}

				});
			}

		}
	}
	$rootScope.closeThisDialog = function() {
		ngDialog.close();
	};


	/* $scope.fileUpload = function () {
		 ngDialog.open({
			 template : 'fileModal',
			 scope :$scope
		 });
	 
 }*/

	$rootScope.uploadBunkerFile = function(element) {
		$scope.excelfile = element.files[0];
		console.log($scope.excelfile);
	}

	$rootScope.uploadBunkerStatement = function() {
		ngDialog.close();
		var excelfile = $scope.excelfile;
		var fileExtension = excelfile.name;
		var fName = [];
		fName = fileExtension.split(".");
		console.log(fName);
		for (var i = 0; i < fName.length; i++) {
			if (fName[i] == "xls" || fName[i] == "xlsx" || fName[i] == "XLS" || fName[i] == "XLSX") {
				var frmData = new FormData();
				$('.LoadingIndicator').show();

				frmData.append("file", excelfile);
				$.ajax({
					type: "POST",
					url: "app/bunkerplats/uploadfile",
					data: frmData,
					contentType: false,
					processData: false,
					success: function(result) {
						console.log(result);
						$('.LoadingIndicator').hide();

						if (result.success) {
							logger.logSuccess("Bunker List uploaded sucessfully");
							$scope.getList();
						} else {
							toaster.pop('error', "",
								result.message, 100000000, 'trustedHtml');
						}
					}

				});
			}

		}
	}

// PDF upload START 

	$rootScope.uploadFilePDF = function(element) {
		$scope.pdffile = element.files[0];
		console.log($scope.pdffile);
	};

	$rootScope.uploadPdfRate = function() {
		 $('.LoadingIndicator').show();
		var pdffile = $scope.pdffile;
		if (pdffile != null || pdffile != undefined) {
			var fileExtension = pdffile.name;
			var fName = [];
			fName = fileExtension.split(".");
				if (fName[1] == "pdf") {
						var frmData = new FormData();
						frmData.append("file", pdffile);
						$.ajax({
							type: "POST",
							url: "app/bunkerplats/uploadpdffile",
							data: frmData,
							contentType: false,
							processData: false,
							success: function(result) {
								console.log("result");
								console.log(result);
								if (result.success) {
									logger.logSuccess("File Uploaded Successfully");
									$('.LoadingIndicator').hide();
									$state.reload();
								} else {
									if(result.message != ''){
										logger.logError(result.message);
										$('.LoadingIndicator').hide();

										if (result.message.includes("Rates are already available for this date")) {
											ngDialog.open({
												scope: $scope,
												template: 'views/commercial/BunkerPlats/BunkerPlattsReuploadConfirmation',
												controller: $controller('confirmReUpload', {
													$stateParams: $stateParams,
													$scope: $scope,
													$rootScope: $rootScope,
													$http: $http,
													$location: $location,
													logger: logger,
													utilsService: utilsService,
													$state: $state,
													$window: $window
												}),
												showClose: false,
												closeByDocument: false,
												closeByEscape: false
											});
										}




									}else{
									logger.logError("File Upload Error!!");
									$('.LoadingIndicator').hide();
									}
								}

							}

						});
				} else {
						logger.logError("Please choose .pdf file!!");
						$('.LoadingIndicator').hide();
					}

		} else {
			logger.logError("Please Upload a PDF!!");
			$('.LoadingIndicator').hide();
		}

	};

    // PDF upload END


	// Redirecting Page

	$scope.EditRow = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollection[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewEditDetails', {
                	$stateParams :$stateParams,
                	$scope : $scope, 
                	$rootScope :$rootScope, 
                	$http:$http, 
                	$location:$location,
                	logger:logger, 
                	utilsService:utilsService, 
                	$state:$state, 
                	$window:$window
            	}),
            	showClose : false,
            	closeByDocument : false,
            	closeByEscape : false,
            	preCloseCallback : $scope.getTranslationListUtil
        		});
		} else {
			$location.path('/bunkerPlatts/edit/' + bunkerCode);
		}
	};
	
	
	// remove to the real data holder
	$scope.deleteRow = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollection[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewDeleteDetails', {
                	$stateParams :$stateParams,
                	$scope : $scope, 
                	$rootScope :$rootScope, 
                	$http:$http, 
                	$location:$location,
                	logger:logger, 
                	utilsService:utilsService, 
                	$state:$state, 
                	$window:$window
            	}),
            	showClose : false,
            	closeByDocument : false,
            	closeByEscape : false,
            	preCloseCallback : $scope.getTranslationListUtil
        		});
		} else {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/bunkerplats/delete';
			$http({
				url: myURL,
				data: bunkerCode,
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(data) {
				if (data == true) {

					logger.logSuccess(" Deleted Successfully");
					$scope.getList();
				} else
					logger.logError("You Can't Delete this Record, Related Data Exist");
			}).error(function(data) {
				logger.logSuccess("Error in Delete Port Master!");
			});
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});
		}

	};

        $scope.exportExcel = function() {
 				$http.post('app/bunkerplats/generateExcelReportNew', $scope.bunkerPlatts).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.bunkerPlatts.filePath="filePath/"+data.fileName;
                    $scope.bunkerPlatts.fileName=data.fileName;
                    $timeout(function(){ $('#excelExportBunkerPlatts').simulateClick('click')},100);                    
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
            }); 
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

	$scope.view = function(rowData) {
		$location.path('/pricing/databank/databankview/' + rowData.dbCode);
	};
	

	$scope.bunkerPlatt = { fromdate:'', toDate : '',bunkerType:'',fromdatevlsfo:'',toDatevlsfo:'',filePath:'',fileName:''};
  
        $scope.viewReportLSMGO = function(bunkertype){
          
          
			$scope.bunkerPlatt.bunkerType = 'LSMGO';

				$scope.bunkerPlatt.fromdate = $('#fromDate').find(':text').val();
				$scope.bunkerPlatt.toDate = $('#toDate').find(':text').val();
				
            if(($scope.bunkerPlatt.fromdate != null && $scope.bunkerPlatt.fromdate != '') && ($scope.bunkerPlatt.toDate !=null && $scope.bunkerPlatt.toDate != '')){
                $http.post('app/bunkerplats/viewVlsfoMgo', $scope.bunkerPlatt).success(function(datas) {
                        if (datas != null) {

							$scope.getDynamicListLSMGO(datas.searchlist);
							$scope.searchListLSMGO = datas.avglist;
							$scope.showtableLSMGO = true;

                        }
                       }).error(function(datas) {
                   });
            }else{
                if($scope.bunkerPlatt.toDate =='' || $scope.bunkerPlatt.fromDate == '')
                    logger.logError("Please select valid date range");
                else if($scope.bunkerPlatt.toDate =='' && $scope.bunkerPlatt.fromDate == '')
                    logger.logError("Please select valid date range");
            }
        }
        
        
         $scope.viewReportVLSFO = function(bunkertype){
          

			 $scope.bunkerPlatt.bunkerType = 'VLSFO';

			 $scope.bunkerPlatt.fromdatevlsfo = $('#fromDatevlsfo').find(':text').val();
			 $scope.bunkerPlatt.toDatevlsfo = $('#toDatevlsfo').find(':text').val();


            if(($scope.bunkerPlatt.fromdatevlsfo != null && $scope.bunkerPlatt.fromdatevlsfo != '') && ($scope.bunkerPlatt.toDatevlsfo !=null && $scope.bunkerPlatt.toDatevlsfo != '')){
                $http.post('app/bunkerplats/viewVlsfoMgo', $scope.bunkerPlatt).success(function(datas) {
                        if (datas != null) {
							
								 $scope.getDynamicListVLSFO(datas.searchlist);
								 $scope.searchListVLSFO = datas.avglist;
								 $scope.showtableVLSFO = true;
							
                        }
                       }).error(function(datas) {
                   });
            }else{
                if($scope.bunkerPlatt.fromdatevlsfo =='' || $scope.bunkerPlatt.fromdatevlsfo == '')
                    logger.logError("Please select valid date range");
                else if($scope.bunkerPlatt.toDatevlsfo =='' && $scope.bunkerPlatt.toDatevlsfo == '')
                    logger.logError("Please select valid date range");
            }
        }
        
       

	$scope.getDynamicListLSMGO = function(data) {

		$scope.finalTot = 0;
		$scope.colNames = [];
		$scope.colModels = [];
		$scope.colValues = [];

		if (data != null && data.length > 0) {

			$scope.colNames = Object.keys(data[0]);
			var val = "";
			var indcount = 0;
			
			for (var index in $scope.colNames) {

				val = $scope.colNames[index].toUpperCase();

				if (val !== "ORDERDATE") {
					$scope.colModels.push(val);
				}else{
				indcount = index;	
				}
			}
			
			for (var index in data) {

					var newval = Object.values(data[index]);
					
					if (newval.length >= 3) {
						newval.splice(indcount, 1); // Remove the element at index 2
					}

					$scope.colValues.push(newval);
				
			}

		}
	}
	
	$scope.getDynamicListVLSFO = function(data) {

		$scope.finalTot = 0;
		$scope.colNames = [];
		$scope.colModelsvlsfo = [];
		$scope.colValuesvlsfo = [];

		if (data != null && data.length > 0) {

			$scope.colNames = Object.keys(data[0]);
			var val = "";
			var indcount = 0;
			
			for (var index in $scope.colNames) {

				val = $scope.colNames[index].toUpperCase();

				if (val !== "ORDERDATE") {
					$scope.colModelsvlsfo.push(val);
				}else{
				indcount = index;	
				}
			}
			
			for (var index in data) {

					var newval = Object.values(data[index]);
					
					if (newval.length >= 3) {
						newval.splice(indcount, 1); // Remove the element at index 2
					}

					$scope.colValuesvlsfo.push(newval);
				
			}

		}
	}


	$scope.exportReportVLSFO = function(bean) {
		
		$scope.bunkerPlatt.bunkerType = 'VLSFO';
		$scope.bunkerPlatt.fromdatevlsfo = $('#fromDatevlsfo').find(':text').val();
		$scope.bunkerPlatt.toDatevlsfo = $('#toDatevlsfo').find(':text').val();
		
		if ($scope.bunkerPlatt.fromdatevlsfo != null && $scope.bunkerPlatt.fromdatevlsfo != '' && $scope.bunkerPlatt.toDatevlsfo != null && $scope.bunkerPlatt.toDatevlsfo != '') {
			$http.post('app/bunkerplats/generateExcelReport', $scope.bunkerPlatt).success(function(data) {
				if (data.success == true) {
					logger.logSuccess("Report Exported successfully!");
					$scope.bunkerPlatt.filePath = "filePath/" + data.fileName;
					$scope.bunkerPlatt.fileName = data.fileName;
					$timeout(function() { $('#excelExportVLSFO').simulateClick('click') }, 100);
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			if ($scope.bunkerPlatt.toDatevlsfo == '' || $scope.bunkerPlatt.fromdatevlsfo == '') {
				logger.logError("Please select valid date range");
			} else if ($scope.bunkerPlatt.toDatevlsfo == '' && $scope.bunkerPlatt.fromdatevlsfo == '') {
				logger.logError("Please select valid date range");
			}
		}
	}
	
	$scope.exportReportLSMGO = function(bean) {
		
		$scope.bunkerPlatt.bunkerType = 'LSMGO';
		$scope.bunkerPlatt.fromdate = $('#fromDate').find(':text').val();
		$scope.bunkerPlatt.toDate = $('#toDate').find(':text').val();
		
		if ($scope.bunkerPlatt.fromdate != null && $scope.bunkerPlatt.fromdate != '' && $scope.bunkerPlatt.toDate != null && $scope.bunkerPlatt.toDate != '') {
			$http.post('app/bunkerplats/generateExcelReport', $scope.bunkerPlatt).success(function(data) {
				if (data.success == true) {
					logger.logSuccess("Report Exported successfully!");
					$scope.bunkerPlatt.filePath = "filePath/" + data.fileName;
					$scope.bunkerPlatt.fileName = data.fileName;
					$timeout(function() { $('#excelExportLSMGO').simulateClick('click') }, 100);
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			if ($scope.bunkerPlatt.toDate == '' || $scope.bunkerPlatt.fromdate == '') {
				logger.logError("Please select valid date range");
			} else if ($scope.bunkerPlatt.toDate == '' && $scope.bunkerPlatt.fromdate == '') {
				logger.logError("Please select valid date range");
			}
		}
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

});



app.controller('viewEditDetails', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };
    $scope.selectOneforEdit=function(indexNo){
		$location.path('/bunkerPlatts/edit/' + $scope.bunkerCode[indexNo]);
        ngDialog.close();    
    }  
});

app.controller('confirmReUpload', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };
    $scope.uploadFile =function(indexNo){
		 $('.LoadingIndicator').show();
		var pdffile = $scope.pdffile;
		if (pdffile != null || pdffile != undefined) {
			var fileExtension = pdffile.name;
			var fName = [];
			fName = fileExtension.split(".");
				if (fName[1] == "pdf") {
						var frmData = new FormData();
						frmData.append("file", pdffile);
						$.ajax({
							type: "POST",
							url: "app/bunkerplats/reuploadpdffile",
							data: frmData,
							contentType: false,
							processData: false,
							success: function(result) {
								console.log("result");
								console.log(result);
								if (result.success) {
									logger.logSuccess("File Uploaded Successfully");
									$('.LoadingIndicator').hide();
									$state.reload();
								} else {
									if(result.message != ''){
										logger.logError(result.message);
										$('.LoadingIndicator').hide();
									}else{
									logger.logError("File Upload Error!!");
									$('.LoadingIndicator').hide();
									}
								}

							}

						});
				} else {
						logger.logError("Please choose .pdf file!!");
						$('.LoadingIndicator').hide();
					}

		} else {
			logger.logError("Please Upload a PDF!!");
			$('.LoadingIndicator').hide();
		}
        ngDialog.close();    
    }  
});

app.controller('viewDeleteDetails', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };
    $scope.selectOneforEdit=function(indexNo){
			var myURL = 'app/bunkerplats/delete';
			$http({
				url: myURL,
				data: $scope.bunkerCode[indexNo],
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(data) {
				if (data == true) {

					logger.logSuccess(" Deleted Successfully");
					$scope.getList();
				} else
					logger.logError("You Can't Delete this Record, Related Data Exist");
			}).error(function(data) {
				logger.logSuccess("Error in Delete Port Master!");
			});
        ngDialog.close();    
    }  
});

