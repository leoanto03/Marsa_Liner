/**
 * 
 */'use strict';
app.controller('BunkerPlattsNewListctrl', function($scope, $rootScope, $http, sharedProperties, $location, logger, $log, ngDialog, $state, $modal, utilsService,$timeout,$controller, $stateParams, $window) {
	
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
	$scope.rowCollectionME = [];
	$scope.rowCollectionAP = [];
	$scope.rowCollectionEurope = [];
	$scope.rowCollectionAmerica = [];
	$scope.displayedCollectionME = [];
	$scope.displayedCollectionAP = [];
	$scope.displayedCollectionEurope = [];
	$scope.displayedCollectionAmerica = [];
	//$scope.newdisplayedCollection = [];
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
	
	
	$scope.portDetailsME = [];
	$scope.portDetailsAP = [];
	$scope.portDetailsEurope = [];
	$scope.portDetailsAmerica = [];

	$scope.bunkerPlatts = {
		fromDateFilter: '',
		toDateFilter: ''
	};

	$scope.addNew = function() {
		$state.go('app.commercial.bunkerPlats.add');
	};
	
	$scope.tabMEStatus = true;
	$scope.tabAPStatus = false;
	$scope.tabEuropeStatus = false;
	$scope.tabAmericaStatus = false;
	
	$scope.bunkerFuelTypeAllStatus = true;
	$scope.portAllStatus = true;
	$scope.bunkerHSFOStatus = true;
	$scope.bunkerMGOStatus = true;
	$scope.bunkerVLSFOStatus = true;
	$scope.bunkerLSMGOStatus = true;
	$scope.bunkerMOPSStatus = true;
	$scope.bunkerBIOFStatus = true;
	$scope.bunkerBIOFUCOMEStatus = true;
	$scope.bunkerBIOFFAMEStatus = true;

	$scope.portListME = [{ "portName": "FUJAIRAH", "portStatus": true },
	{ "portName": "KHOR FAKKAN", "portStatus": true },
	{ "portName": "MUMBAI", "portStatus": true },
	{ "portName": "COLOMBO", "portStatus": true },
	{ "portName": "KUWAIT", "portStatus": true }
	];

	$scope.portListAP = [{ "portName": "SINGAPORE", "portStatus": true },
	{ "portName": "SOUTH KOREA", "portStatus": true },
	{ "portName": "SOUTH KOREA (WEST)", "portStatus": true },
	{ "portName": "SHANGHAI", "portStatus": true },
	{ "portName": "HONG KONG", "portStatus": true },
	{ "portName": "JAPAN", "portStatus": true },
	{ "portName": "WEST JAPAN", "portStatus": true },
	{ "portName": "BUSAN", "portStatus": true },
	{ "portName": "ZHOUSHAN", "portStatus": true },
	{ "portName": "MELBOURNE", "portStatus": true },
	{ "portName": "SYDNEY", "portStatus": true }
	];

	$scope.portListEurope = [{ "portName": "ALGECIRAS", "portStatus": true },
	{ "portName": "GIBRALTAR", "portStatus": true },
	{ "portName": "ANTWERP", "portStatus": true },
	{ "portName": "DUNKIRK", "portStatus": true },
	{ "portName": "DURBAN", "portStatus": true },
	{ "portName": "GOTHENBURG", "portStatus": true },
	{ "portName": "GDANSK", "portStatus": true },
	{ "portName": "HAMBURG", "portStatus": true },
	{ "portName": "ISTANBUL", "portStatus": true },
	{ "portName": "LAS PALMAS", "portStatus": true },
	{ "portName": "LISBON", "portStatus": true },
	{ "portName": "LOME", "portStatus": true },
	{ "portName": "MALTA", "portStatus": true },
	{ "portName": "PIRAEUS", "portStatus": true },
	{ "portName": "ROTTERDAM", "portStatus": true },
	{ "portName": "FOBMEDCARGO", "portStatus": true }
	];

	$scope.portListAmerica = [{ "portName": "LOS ANGELES", "portStatus": true },
	{ "portName": "SAN FRANCISCO", "portStatus": true },
	{ "portName": "NEW YORK", "portStatus": true },
	{ "portName": "BUENOS AIRES", "portStatus": true },
	{ "portName": "CALLAO", "portStatus": true },
	{ "portName": "CARTAGENA", "portStatus": true },
	{ "portName": "CHARLESTON", "portStatus": true },
	{ "portName": "GUAYAQUIL", "portStatus": true },
	{ "portName": "HOUSTON", "portStatus": true },
	{ "portName": "LIBERTAD", "portStatus": true },
	{ "portName": "MONTEVIDEO", "portStatus": true },
	{ "portName": "MONTREAL", "portStatus": true },
	{ "portName": "NEW ORLEANS", "portStatus": true },
	{ "portName": "NORFOLK", "portStatus": true },
	{ "portName": "PHILADELPHIA", "portStatus": true },
	{ "portName": "SANTOS", "portStatus": true },
	{ "portName": "SEATTLE", "portStatus": true },
	{ "portName": "VANCOUVER", "portStatus": true }
	];

	$scope.getColspanForME = function(portIndex) {
		// Check if the port is FUJAIRAH
		const isFujairah = $scope.portListME[portIndex].portName === "FUJAIRAH";

		// Default selected fuel statuses (set true/false dynamically)
		const selectedFuelStatuses = {
			HSFO: $scope.bunkerHSFOStatus,
			MGO: $scope.bunkerMGOStatus,
			VLSFO: $scope.bunkerVLSFOStatus,
			LSMGO: $scope.bunkerLSMGOStatus,
		};

		// Count the active fuels based on whether it's FUJAIRAH
		const fuelsToCount = isFujairah
			? ["HSFO", "MGO", "VLSFO", "LSMGO"] // FUJAIRAH has all four
			: ["MGO", "VLSFO", "LSMGO"];       // Other ports exclude HSFO

		// Calculate the number of active columns
		const activeColumns = fuelsToCount.filter(fuel => selectedFuelStatuses[fuel]).length;

		// Ensure a minimum colspan of 1 (even if no fuels are selected)
		return activeColumns > 0 ? activeColumns : 1;
	};	

	$scope.portColumnMappingAP = [
		{ portName: "SINGAPORE", columns: ["HSFO", "MGO", "MOPS 0.5", "BIO FUEL", "VLSFO", "LSMGO"] },
		{ portName: "SOUTH KOREA", columns: ["HSFO", "MGO", "VLSFO", "LSMGO"] },
		{ portName: "SOUTH KOREA (WEST)", columns: ["VLSFO"] },
		{ portName: "SHANGHAI", columns: ["HSFO", "MGO", "VLSFO", "LSMGO"] },
		{ portName: "HONG KONG", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "JAPAN", columns: ["HSFO", "MGO", "VLSFO"] },
		{ portName: "WEST JAPAN", columns: ["HSFO", "MGO", "VLSFO"] },
		{ portName: "BUSAN", columns: ["HSFO", "MGO"] },
		{ portName: "ZHOUSHAN", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "MELBOURNE", columns: ["MGO", "VLSFO", "LSMGO"] },
		{ portName: "SYDNEY", columns: ["MGO", "VLSFO", "LSMGO"] },
	];
	$scope.getColspanForAP = function(portName) {
		const port = $scope.portColumnMappingAP.find(p => p.portName === portName);

		if (!port || !port.columns) return 1; // Fallback for invalid data

		// Map your bunker status variables to their corresponding column names
		const bunkerStatusMap = {
			HSFO: $scope.bunkerHSFOStatus,
			MGO: $scope.bunkerMGOStatus,
			VLSFO: $scope.bunkerVLSFOStatus,
			LSMGO: $scope.bunkerLSMGOStatus,
			"MOPS 0.5": $scope.bunkerMOPSStatus,
			"BIO FUEL": $scope.bunkerBIOFStatus
		};

		// Filter active columns based on their status
		const activeColumns = port.columns.filter(column => bunkerStatusMap[column]);

		// Ensure a minimum colspan of 1
		return activeColumns.length > 0 ? activeColumns.length : 1;
	};
	
	$scope.portColumnMappingEurope = [
		{ portName: "ALGECIRAS", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "GIBRALTAR", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "ANTWERP", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "DUNKIRK", columns: ["HSFO", "LSMGO"] },
		{ portName: "DURBAN", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "GOTHENBURG", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "GDANSK", columns: ["LSMGO"] },
		{ portName: "HAMBURG", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "ISTANBUL", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "LAS PALMAS", columns: ["VLSFO"] },
		{ portName: "LISBON", columns: ["VLSFO", "LSMGO"] },
		{ portName: "LOME", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "MALTA", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "PIRAEUS", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "ROTTERDAM", columns: ["HSFO", "VLSFO", "LSMGO", "BIO FUEL UCOME", "BIO FUEL FAME"] },
		{ portName: "FOBMEDCARGO", columns: ["LSMGO"] }
	];
	$scope.getColspanForEurope = function(portName) {
		const port = $scope.portColumnMappingEurope.find(p => p.portName === portName);

		if (!port || !port.columns) return 1; // Fallback for invalid data

		// Map your bunker status variables to their corresponding column names
		const bunkerStatusMap = {
			HSFO: $scope.bunkerHSFOStatus,
			MGO: $scope.bunkerMGOStatus,
			VLSFO: $scope.bunkerVLSFOStatus,
			LSMGO: $scope.bunkerLSMGOStatus,
			"BIO FUEL UCOME": $scope.bunkerBIOFUCOMEStatus,
			"BIO FUEL FAME": $scope.bunkerBIOFFAMEStatus,
		};

		// Filter active columns based on their status
		const activeColumns = port.columns.filter(column => bunkerStatusMap[column]);

		// Ensure a minimum colspan of 1
		return activeColumns.length > 0 ? activeColumns.length : 1;
	};
	
	$scope.portColumnMappingAmerica = [
		{ portName: "LOS ANGELES", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "SAN FRANCISCO", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "NEW YORK", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "BUENOS AIRES", columns: ["VLSFO", "LSMGO"] },
		{ portName: "CALLAO", columns: ["VLSFO", "LSMGO"] },
		{ portName: "CARTAGENA", columns: ["VLSFO", "LSMGO"] },
		{ portName: "CHARLESTON", columns: ["HSFO","LSMGO"] },
		{ portName: "GUAYAQUIL", columns: ["VLSFO", "LSMGO"] },
		{ portName: "HOUSTON", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "LIBERTAD", columns: ["VLSFO", "LSMGO"] },
		{ portName: "MONTEVIDEO", columns: ["VLSFO", "LSMGO"] },
		{ portName: "MONTREAL", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "NEW ORLEANS", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "NORFOLK", columns: ["HSFO", "LSMGO"] },
		{ portName: "PHILADELPHIA", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "SANTOS", columns: ["HSFO", "LSMGO"] },
		{ portName: "SEATTLE", columns: ["HSFO", "VLSFO", "LSMGO"] },
		{ portName: "VANCOUVER", columns: ["HSFO", "VLSFO", "LSMGO"] }
	];
	$scope.getColspanForAmerica = function(portName) {
		const port = $scope.portColumnMappingAmerica.find(p => p.portName === portName);

		if (!port || !port.columns) return 1; // Fallback for invalid data

		// Map your bunker status variables to their corresponding column names
		const bunkerStatusMap = {
			HSFO: $scope.bunkerHSFOStatus,
			MGO: $scope.bunkerMGOStatus,
			VLSFO: $scope.bunkerVLSFOStatus,
			LSMGO: $scope.bunkerLSMGOStatus
		};

		// Filter active columns based on their status
		const activeColumns = port.columns.filter(column => bunkerStatusMap[column]);

		// Ensure a minimum colspan of 1
		return activeColumns.length > 0 ? activeColumns.length : 1;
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
				$scope.rowCollectionME = data.dataList;
				$scope.newCollection = data.psaList;
			}
		});*/		
        /*$http.post('app/bunkerplats/list', $scope.bunkerPlatts).success(function(data) {
			console.log("data.objPortMaster");
			console.log(data.objPortMaster);
			if (data.success == true) {
				console.log(data);
				$scope.rowCollection= data.dataList;
			}
		});*/
		$scope.getListMiddleEast();
		$scope.getListAsiaPacific();
		$scope.getListEurope();
		$scope.getListAmerica();
	};
	
	
	$scope.selectAllPort = function(portAllStatus) {
		if (portAllStatus) {
			$scope.portListME = $scope.portListME.map(port =>
				Object.assign({}, port, { portStatus: true })
			);
			$scope.portListAP = $scope.portListAP.map(port =>
				Object.assign({}, port, { portStatus: true })
			);
			$scope.portListEurope = $scope.portListEurope.map(port =>
				Object.assign({}, port, { portStatus: true })
			);
			$scope.portListAmerica = $scope.portListAmerica.map(port =>
				Object.assign({}, port, { portStatus: true })
			);
		} else {
			$scope.portListME = $scope.portListME.map(port =>
				Object.assign({}, port, { portStatus: false })
			);
			$scope.portListAP = $scope.portListAP.map(port =>
				Object.assign({}, port, { portStatus: false })
			);
			$scope.portListEurope = $scope.portListEurope.map(port =>
				Object.assign({}, port, { portStatus: false })
			);
			$scope.portListAmerica = $scope.portListAmerica.map(port =>
				Object.assign({}, port, { portStatus: false })
			);
		}
	};
	$scope.specPort = function(portStatus) {
		if (!portStatus) {
			$scope.portAllStatus = false;
		}
	};
	$scope.selectAllBunkerType = function(status) {
		if (status) {
			$scope.bunkerHSFOStatus = true;
			$scope.bunkerMGOStatus = true;
			$scope.bunkerVLSFOStatus = true;
			$scope.bunkerLSMGOStatus = true;
			$scope.bunkerMOPSStatus = true;
			$scope.bunkerBIOFStatus = true;
			$scope.bunkerBIOFUCOMEStatus = true;
			$scope.bunkerBIOFFAMEStatus = true;
		} else {
			$scope.bunkerHSFOStatus = false;
			$scope.bunkerMGOStatus = false;
			$scope.bunkerVLSFOStatus = false;
			$scope.bunkerLSMGOStatus = false;
			$scope.bunkerMOPSStatus = false;
			$scope.bunkerBIOFStatus = false;
			$scope.bunkerBIOFUCOMEStatus = false;
			$scope.bunkerBIOFFAMEStatus = false;
		}
	};
	
	$scope.specBunkType = function(btStatus) {
		if (!btStatus) {
			$scope.bunkerFuelTypeAllStatus = false;
		}
	};
	$scope.setPortStatus = function(tabName) {
	  if (tabName != null && tabName != undefined && tabName == 'MIDDLE_EAST') {
			$scope.tabMEStatus = true;
			$scope.tabAPStatus = false;
			$scope.tabEuropeStatus = false;
			$scope.tabAmericaStatus = false;
	  } else if (tabName != null && tabName != undefined && tabName == 'ASIA_PACIFIC') {
			$scope.tabAPStatus = true;
			$scope.tabMEStatus = false;
			$scope.tabEuropeStatus = false;
			$scope.tabAmericaStatus = false;
	  } else if (tabName != null && tabName != undefined && tabName == 'EUROPE') {
			$scope.tabEuropeStatus = true;
			$scope.tabMEStatus = false;
			$scope.tabAPStatus = false;
			$scope.tabAmericaStatus = false;
	  } else if (tabName != null && tabName != undefined && tabName == 'AMERICA') {
			$scope.tabAmericaStatus = true;
			$scope.tabMEStatus = false;
			$scope.tabAPStatus = false;
			$scope.tabEuropeStatus = false;
	  }
	};
	
	$scope.getListMiddleEast = function() {
        $http.post('app/bunkerplats/listMiddleEast', $scope.bunkerPlatts).success(function(data) {
			console.log("data.objPortMaster");
			console.log(data.objPortMaster);
			if (data.success == true) {
				console.log(data);
				$scope.rowCollectionME = data.dataListME;
				$scope.portDetailsME = $scope.rowCollectionME[0].port.split('-');
			}
		});
	};
	$scope.getListMiddleEast();
	
	$scope.getListAsiaPacific = function() {
        $http.post('app/bunkerplats/listAsiaPacific', $scope.bunkerPlatts).success(function(data) {
			console.log("data.objPortMaster");
			console.log(data.objPortMaster);
			if (data.success == true) {
				console.log(data);
				$scope.rowCollectionAP = data.dataListAP;
				$scope.portDetailsAP = $scope.rowCollectionAP[0].port.split('-');
			}
		});
	};
	$scope.getListAsiaPacific();
	
	$scope.getListEurope = function() {
        $http.post('app/bunkerplats/listEurope', $scope.bunkerPlatts).success(function(data) {
			console.log("data.objPortMaster");
			console.log(data.objPortMaster);
			if (data.success == true) {
				console.log(data);
				$scope.rowCollectionEurope = data.dataListEurope;
				$scope.portDetailsEurope = $scope.rowCollectionEurope[0].port.split('-');
			}
		});
	};
	$scope.getListEurope();
	
	$scope.getListAmerica = function() {
        $http.post('app/bunkerplats/listAmerica', $scope.bunkerPlatts).success(function(data) {
			console.log("data.objPortMaster");
			console.log(data.objPortMaster);
			if (data.success == true) {
				console.log(data);
				$scope.rowCollectionAmerica = data.dataListAmerica;
				$scope.portDetailsAmerica = $scope.rowCollectionAmerica[0].port.split('-');
			}
		});
	};
	$scope.getListAmerica();
	
	
    $scope.openFileUploadModal = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'custratereqbulkfileupload',
                scope : $scope
            });
        }

    }
    
	$scope.resetData = function() {
	$scope.bunkerPlatts ={
            fromDateFilter :'',
            toDateFilter :''    
    };
	//$scope.getList();
	$scope.getListMiddleEast();
	$scope.getListAsiaPacific();
	$scope.getListEurope();
	$scope.getListAmerica();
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
									ngDialog.close();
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
											ngDialog.close();
										}




									}else{
										logger.logError("File Upload Error!!");
										$('.LoadingIndicator').hide();
										ngDialog.close();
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

	$scope.EditRowME = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollectionME[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewNewEditDetails', {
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
	$scope.EditRowAP = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollectionAP[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewNewEditDetails', {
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
	$scope.EditRowEurope = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollectionEurope[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewNewEditDetails', {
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
	$scope.EditRowAmerica = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollectionAmerica[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewNewEditDetails', {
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
	$scope.deleteRowME = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollectionME[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewNewDeleteDetails', {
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
					$scope.getListMiddleEast();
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
	$scope.deleteRowAP = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollectionAP[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewNewDeleteDetails', {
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
					$scope.getListAsiaPacific();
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
	$scope.deleteRowEurope = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollectionEurope[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewNewDeleteDetails', {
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
					$scope.getListEurope();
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
	$scope.deleteRowAemrica = function(bunkerCode, index) {
		const bunkerID = bunkerCode.split('-');
		if (bunkerID != null && bunkerID != undefined && bunkerID.length > 1) {
			const portCode = $scope.rowCollectionAmerica[index].port.split('-');
			$scope.bunkerCode = bunkerID;
			$scope.portCode = portCode;
		 		ngDialog.open({
            		scope : $scope,
            		template : 'views/commercial/BunkerPlats/BunkerPlattsEditMulti',
            		controller : $controller('viewNewDeleteDetails', {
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
					$scope.getListAemrica();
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
 				$http.post('app/bunkerplats/generateExcelReportRegional', $scope.bunkerPlatts).success(function(data) {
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



app.controller('viewNewEditDetails', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    $scope.cancel = function() {
        ngDialog.close();    
    };
    $scope.selectOneforEdit=function(indexNo){
		$location.path('/bunkerPlatts/edit/' + $scope.bunkerCode[indexNo]);
        ngDialog.close();    
    }  
});

app.controller('confirmNewReUpload', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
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

app.controller('viewNewDeleteDetails', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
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

