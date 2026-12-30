/**
 * 
 */'use strict';

app.controller('PorttariffmasterfileAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller, ngDialog) {

	
	 $scope.isEdit = false;

	$scope.porttariffData = {
		port: '',
		todate: '',
		fromdate: '',
		porttariffDataDet: []
	};

	$scope.getTariffAgentName = function() {
		$http.get('app/agencyTariff/agentName').success(function(datas) {
			$scope.agentNameList = datas.agentNameList;
			console.log("list")
			console.log($scope.agentNameList)
		}).error(function(data) {
		});
	};
	$scope.getTariffAgentName();
	
	$scope.cancel = function() {
		$state.go('app.master.general.Porttariffmasterfile');
	};

$scope.reset = function() {
		location.reload()
	};

	$scope.loadDrTable = function() {
		var drtable = {};

		drtable = {
			siNo: 1,
			fromdatefile: '',
			files: '',
			select: ''

		};
		$scope.porttariffData.porttariffDataDet.push(drtable);
	}


	//add Row
	$scope.addCredRow = function(porttariffDataDet) {
		var len = porttariffDataDet.length;
		var table = {
			siNo: 1,
			fromdatefile: '',
			files: '',
			select: ''
		};
		table.siNo = len + 1;
		porttariffDataDet.push(table);
	};

	$scope.loadDrTable();

	$scope.removeCredRow = function(table) {
		$scope.tablerow = [];
		angular.forEach(table, function(row, index) {
			var check = row.select;
			console.log(index);
			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {

			}
		});
		angular.forEach($scope.tablerow, function(row, index) {
			row.siNo = index + 1;
		});
		$scope.porttariffData.porttariffDataDet = $scope.tablerow;

	};

	$rootScope.uploadFile = function(element, index) {

		console.log(element.files[0]);
		$scope.files.push(element.files[0]);
		$scope.porttariffData.porttariffDataDet[index].files = element.files[0].name;

		$scope.excelfile = $scope.porttariffData.porttariffDataDet[index].files;
	}
	$scope.files = [];

	$scope.adduploadfiles = function() {
		var obj = []
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			/* if($scope.porttariffData.porttariffDataDet[index].fileList==null){
							$scope.porttariffData.porttariffDataDet[index].fileList = [];
						}*/
			obj = $filter('filter')($scope.porttariffData.porttariffDataDet[index].files, {
				filename: $scope.excelfile.name
			}, true);
		}

		var file = $scope.excelfile.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.porttariffData.porttariffDataDet[index].files = [];
			$scope.excelfile = '';
		}

	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}
	
	 
    $scope.exportPortTariffData = function() {
        if($scope.porttariffData.port != undefined && $scope.porttariffData.port != '' && $scope.porttariffData.port != null)
        {
        var url = 'app/portTariffMaster/generateExcel?port=' + $scope.porttariffData.port;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
//                $('#ActiveTariffExport').append('<a id="tbExcelExport" stype="display:none" href="filePath/ActiveTariffExport.xlsx" download="ActiveTariffExport.xlsx"></a>');
                $("#tbExcelExport").bind('click', function() {
                });
                $('#tbExcelExport').simulateClick('click');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        }else{
            logger.logError("Please select port");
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


	$scope.save = function(porttariffDataForm, porttariffData) {

			if ($scope.porttariffData.port != undefined && $scope.porttariffData.port != '') {
				if ($scope.porttariffData.fromdate != undefined && $scope.porttariffData.fromdate != '') {
					if ($scope.porttariffData.todate != undefined && $scope.porttariffData.todate != '') {

						var alertmsg = "";

						angular.forEach($scope.porttariffData.porttariffDataDet, function(row, index) {

							var ind = index + 1;

							if (row.fromdatefile == undefined || row.fromdatefile == '') {
								alertmsg += "<br> " + "Please Enter the fromdate in Row " + ind;
							}

							if (row.files == undefined || row.files == '') {
								alertmsg += "<br> " + " Please Upload the File in Row " + ind;
							}
							
						});

						if (alertmsg == "") {

							var SaveData = $scope.porttariffData;
							// var SaveData = $scope.porttariffData;           
							console.log("Save Detail");
							console.log(SaveData);

							var myURL = 'app/portTariffMaster/add';
							$http({
								url: myURL,
								data: SaveData,
								method: 'post',
								dataType: 'json',
								headers: {
									'Accept': 'application/json',
									'Content-Type': 'application/json'
								}
							}).success(function(data) {

								if (data.success == true) {

									logger.logSuccess(" Added Successfully");
									$location.path("/master/tariffmaster/Porttariffmasterfilelist");

								} else {

									logger.logError("Unable to Save!");
								}
							}).error(function(data) {
								logger.logSuccess("Already Exist!");
							});
						} else {
							logger.logError(alertmsg);
						}
					}
					else {
						logger.logError("Please Enter the ToDate!");
					}
				}

				else {
					logger.logError("Please Enter the fromdate!");
				}

			} else {
				logger.logError("Please Select The Port!");
			}

		

	}

	$scope.getDropdownvalue = function() {
		$http.get('app/distance/getPort').success(function(datas) {
			console.log(datas.portList);
			$scope.polList = datas.portList;
			$scope.podList = datas.portList;
		});

	}

	$scope.getDropdownvalue();

	$scope.onChangeport = function(pod, pol) {

		if (pod != null && pol != null && pod != "" && pol != "") {
			if (pod == pol) {
				logger.logError("POL and POD names should be different");
			}
		} else {
		}
	};
});


app.controller('PorttariffmasterfileEditCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
	var path = $location.path();
    var splitPath = path.split("/");
    var selectedAgencytariffmasterCode = splitPath[splitPath.length - 1];

	$scope.porttariffData = {
		agentId: '',
		port: '',
		todate: '',
		fromdate: '',
		porttariffDataDet: [],
		ptmidcode:''
	};
	
	$scope.isEdit = true;
	
	$scope.getTariffAgentName = function() {
		$http.get('app/agencyTariff/agentName').success(function(datas) {
			$scope.agentNameList = datas.agentNameList;
			console.log("list")
			console.log($scope.agentNameList)
		}).error(function(data) {
		});
	};
	$scope.getTariffAgentName();
	
	$scope.loadDrTable = function() {
		var drtable = {};

		drtable = {
			siNo: 1,
			fromdatefile: '',
			files: '',
			select: ''

		};
		$scope.porttariffData.porttariffDataDet.push(drtable);
	}
	
	$scope.reset = function() {
		location.reload()
	};


	//add Row
	$scope.addCredRow = function(porttariffDataDet) {
		var len = porttariffDataDet.length;
		var table = {
			siNo: 0,
			fromdatefile: '',
			files: '',
			select: ''
		};
		table.siNo = len + 1;
		porttariffDataDet.push(table);
	};

	$scope.loadDrTable();

	$scope.removeCredRow = function(table) {
		$scope.tablerow = [];
		angular.forEach(table, function(row, index) {
			var check = row.select;
			console.log(index);
			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {

			}
		});
		angular.forEach($scope.tablerow, function(row, index) {
			row.siNo = index + 1;
		});
		$scope.porttariffData.porttariffDataDet = $scope.tablerow;

	};

	$rootScope.uploadFile = function(element, index) {

		console.log(element.files[0]);
		$scope.files.push(element.files[0]);
		$scope.porttariffData.porttariffDataDet[index].files = element.files[0].name;

		$scope.excelfile = $scope.porttariffData.porttariffDataDet[index].files;
	}
	$scope.files = [];

	$scope.adduploadfiles = function() {
		var obj = []
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			/* if($scope.porttariffData.porttariffDataDet[index].fileList==null){
							$scope.porttariffData.porttariffDataDet[index].fileList = [];
						}*/
			obj = $filter('filter')($scope.porttariffData.porttariffDataDet[index].files, {
				filename: $scope.excelfile.name
			}, true);
		}

		var file = $scope.excelfile.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.porttariffData.porttariffDataDet[index].files = [];
			$scope.excelfile = '';
		}

	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.exportagencyTariffData = function() {
		var url = 'app/agencyTariffDetails/agencyTariffExcelExport?voyage=' + $scope.voyageCosting.voyageNo;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				logger.logSuccess("Report Exported successfully!");
				$("#tbagencyExcelExport").bind('click', function() {
				});
				$('#tbagencyExcelExport').simulateClick('click');
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	}



	$scope.getDropdownEditvalue = function() {
		$http.get('app/distance/getPort').success(function(datas) {
			$scope.polList = datas.portList;
			$scope.podList = datas.portList;
			$scope.getRateControlEditData(selectedAgencytariffmasterCode);
		});
	}

	$scope.getDropdownEditvalue();


	


	$scope.getRateControlEditData = function(selectedAgencytariffmasterCode) {
		var url = 'app/portTariffMaster/getEditList?ptmidcode=' + selectedAgencytariffmasterCode;
		$http.get(url).success(function(result) {
			$scope.porttariffData.agentId = result.agentId;
			$scope.porttariffData.port = result.port;
			$scope.porttariffData.fromdate = result.fromdate;
			$scope.porttariffData.todate = result.todate;
			$scope.porttariffData.ptmidcode = result.ptmidcode;
			$scope.porttariffData.porttariffDataDet = result.porttariffDataDet;

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
	}

	$scope.getRateControlEditData(selectedAgencytariffmasterCode);


	$scope.cancel = function() {
		$scope.rateControlData = angular.copy($scope.rateControlDataClear);
		$state.go('app.master.general.Porttariffmasterfile');
	}

	$scope.update = function(porttariffDataForm, porttariffData) {
		
		var objWholeData = {
            
            'fromdate' : porttariffData.fromdate,
            'todate' : porttariffData.todate,
            'port' : porttariffData.type,
            'ptmidcode' : selectedAgencytariffmasterCode,
            'porttariffDataDet' : porttariffData.porttariffDataDet
        };
		
			if ($scope.porttariffData.port != undefined && $scope.porttariffData.port != '') {
				if ($scope.porttariffData.fromdate != undefined && $scope.porttariffData.fromdate != '') {
					if ($scope.porttariffData.todate != undefined && $scope.porttariffData.todate != '') {

						var alertmsg = "";

						angular.forEach($scope.porttariffData.porttariffDataDet, function(row, index) {

							var ind = index + 1;

							if (row.fromdatefile == undefined || row.fromdatefile == '') {
								alertmsg += "<br> " + "Please Enter the fromdate in Row " + ind;
							}

							if (row.files == undefined || row.files == '') {
								alertmsg += "<br> " + " Please Upload the File in Row " + ind;
							}
							
						});

						if (alertmsg == "") {

							// var SaveData = $scope.porttariffData;           
							console.log("Save Detail");
							console.log(objWholeData);

							var myURL = 'app/portTariffMaster/update';
							$http({
								url: myURL,
								data: objWholeData,
								method: 'post',
								dataType: 'json',
								headers: {
									'Accept': 'application/json',
									'Content-Type': 'application/json'
								}
							}).success(function(data) {

								if (data.success == true) {

									logger.logSuccess(" Added Successfully");
									$location.path("/master/tariffmaster/Porttariffmasterfilelist");

								} else {

									logger.logError("Unable to Save!");
								}
							}).error(function(data) {
								logger.logSuccess("Already Exist!");
							});
						} else {
							logger.logError(alertmsg);
						}
					}
					else {
						logger.logError("Please Enter the ToDate!");
					}
				}

				else {
					logger.logError("Please Enter the fromdate!");
				}

			} else {
				logger.logError("Please Select The Port!");
			}

	}

	$scope.FetchingValues = function(data) {
		if (data.$$hashKey == undefined) {
			$scope.rateControlData = angular.copy($scope.rateControlDataClear);
			$scope.porttariffValidate.isEdit = false;
		} else {
			$scope.rateControlData.rateControlCode = data.rateControlCode;
			$scope.porttariffValidate.isEdit = true;
		}
	}

});

/* View */

app.controller('PorttariffmasterfileViewCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
	var path = $location.path();
    var splitPath = path.split("/");
    var selectedAgencytariffmasterCode = splitPath[splitPath.length - 1];

	$scope.porttariffData = {
		port: '',
		todate: '',
		fromdate: '',
		porttariffDataDet: [],
		ptmidcode:''
	};
	
	$scope.getTariffAgentName = function() {
		$http.get('app/agencyTariff/agentName').success(function(datas) {
			$scope.agentNameList = datas.agentNameList;
			console.log("list")
			console.log($scope.agentNameList)
		}).error(function(data) {
		});
	};
	$scope.getTariffAgentName();



	$scope.getDropdownEditvalue = function() {
		$http.get('app/distance/getPort').success(function(datas) {
			$scope.polList = datas.portList;
			$scope.podList = datas.portList;
			$scope.getRateControlEditData(selectedAgencytariffmasterCode);
		});
	}

	$scope.getDropdownEditvalue();


	


	$scope.getRateControlEditData = function(selectedAgencytariffmasterCode) {
		var url = 'app/portTariffMaster/getEditList?ptmidcode=' + selectedAgencytariffmasterCode;
		$http.get(url).success(function(result) {
			$scope.porttariffData.agentId = result.agentId;
			$scope.porttariffData.port = result.port;
			$scope.porttariffData.fromdate = result.fromdate;
			$scope.porttariffData.todate = result.todate;
			$scope.porttariffData.ptmidcode = result.ptmidcode;
			$scope.porttariffData.porttariffDataDet = result.porttariffDataDet;

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
	}

	$scope.getRateControlEditData(selectedAgencytariffmasterCode);


	$scope.cancel = function() {
		$scope.rateControlData = angular.copy($scope.rateControlDataClear);
		$state.go('app.master.general.Porttariffmasterfile');
	}

});
