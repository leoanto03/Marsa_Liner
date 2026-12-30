/**
 * 
 */'use strict';

app.controller('AgencytariffmasterfileeAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller, ngDialog,$timeout) {

	
	 $scope.isEdit = false;

	$scope.agencytariffData = {
		agentId: '',
		port: '',
		lpol:[],
		todate: '',
		fromdate: '',
		agencytariffDataDet: []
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
		$state.go('app.master.general.Agencytariffmasterfile');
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
		$scope.agencytariffData.agencytariffDataDet.push(drtable);
	}


	//add Row
	$scope.addCredRow = function(agencytariffDataDet) {
		var len = agencytariffDataDet.length;
		var table = {
			siNo: 1,
			fromdatefile: '',
			files: '',
			select: ''
		};
		table.siNo = len + 1;
		agencytariffDataDet.push(table);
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
		$scope.agencytariffData.agencytariffDataDet = $scope.tablerow;

	};

	$rootScope.uploadFile = function(element, index) {

		console.log(element.files[0]);
		$scope.files.push(element.files[0]);
		$scope.agencytariffData.agencytariffDataDet[index].files = element.files[0].name;

		$scope.excelfile = $scope.agencytariffData.agencytariffDataDet[index].files;
	}
	$scope.files = [];

	$scope.adduploadfiles = function() {
		var obj = []
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			/* if($scope.agencytariffData.agencytariffDataDet[index].fileList==null){
							$scope.agencytariffData.agencytariffDataDet[index].fileList = [];
						}*/
			obj = $filter('filter')($scope.agencytariffData.agencytariffDataDet[index].files, {
				filename: $scope.excelfile.name
			}, true);
		}

		var file = $scope.excelfile.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.agencytariffData.agencytariffDataDet[index].files = [];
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

	$scope.exportAgencyTariffData = function() {
		
		//$scope.agencytariffData.port = $scope.agencytariffData.port.replace(/'/g, '').replace(/,/g, ' , ');
		
		// Split the string by commas and get the first element
		/*var portsArray = $scope.agencytariffData.port.split(',');
		$scope.agencytariffData.port = portsArray[0].trim();*/
		if ($scope.agencytariffData.port) {
			if (Array.isArray($scope.agencytariffData.port)) {
				$scope.agencytariffData.port = $scope.agencytariffData.port.join(",");
			} else if (typeof $scope.agencytariffData.port === "string") {
				$scope.agencytariffData.port = $scope.agencytariffData.port.replace(/'/g, "");
			}
		}


		if ($scope.agencytariffData.port != undefined && $scope.agencytariffData.port != '' && $scope.agencytariffData.port != null) {
			if ($scope.agencytariffData.fromdate != undefined && $scope.agencytariffData.fromdate != '' && $scope.agencytariffData.fromdate != null) {
			if ($scope.agencytariffData.todate != undefined && $scope.agencytariffData.todate != '' && $scope.agencytariffData.todate != null) {
				
					var url = 'app/agencyTariffMaster/generateExcel?port=' + $scope.agencytariffData.port + '&fromdate=' + $scope.agencytariffData.fromdate + '&todate=' + $scope.agencytariffData.todate;
					$http.get(url).success(function(data) {
						if (data.success == true) {
							logger.logSuccess(data.message);
							//                $('#ActiveTariffExport').append('<a id="tbExcelExport" stype="display:none" href="filePath/ActiveTariffExport.xlsx" download="ActiveTariffExport.xlsx"></a>');
							$("#tbExcelExport").bind('click', function() {
							});
							$('#tbExcelExport').simulateClick('click');
						}
						else{
							logger.logError(data.message);
						}
					}).error(function(data) {
						logger.logError("Error Please Try Again");
					});

				} else {
					logger.logError("Please select To Date");
				}
			} else {
				logger.logError("Please select From Date");
			}
		} else {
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


	$scope.save = function(agencytariffDataForm, agencytariffData) {



		if ($scope.agencytariffData.agentId != undefined && $scope.agencytariffData.agentId != '') {
			if ($scope.agencytariffData.port != undefined && $scope.agencytariffData.port != '') {

						var alertmsg = "";

						angular.forEach($scope.agencytariffData.agencytariffDataDet, function(row, index) {

							var ind = index + 1;

							if (row.fromdatefile == undefined || row.fromdatefile == '') {
								alertmsg += "<br> " + "Please Enter the fromdate in Row " + ind;
							}

							if (row.files == undefined || row.files == '') {
								alertmsg += "<br> " + " Please Upload the File in Row " + ind;
							}
							
						});

						if (alertmsg == "") {
							
							$scope.agencytariffData.port = $scope.agencytariffData.port.replace(/'/g, '').replace(/,/g, ' , ');

							var SaveData = $scope.agencytariffData;
							// var SaveData = $scope.agencytariffData;           
							console.log("Save Detail");
							console.log(SaveData);

							var myURL = 'app/agencyTariffMaster/add';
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
									$location.path("/master/tariffmaster/Agencytariffmasterfilelist");

								} else {

									logger.logError("Unable to Save!");
								}
							}).error(function(data) {
								logger.logSuccess("Already Exist!");
							});
						} else {
							logger.logError(alertmsg);
						}

			} else {
				logger.logError("Please Select The Port!");
			}

		} else {
			logger.logError("Please Select Name of the Agent!");
		}

	}
	
	
	
	/*$scope.$watch('agencytariffData.agentId', function(newValue, oldValue) {
		if (newValue != '') {
			$http.get('app/agencyTariffMaster/portlist?agentId=' + newValue).success(function(datas) {
				$scope.polList = datas;
        $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
            $("#port").multiselect({
                maxHeight: 200,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                       $scope.agencytariffData.podSeq ='';
                       $scope.agencytariffData.polSeq ='';

                  console.log(element);
                   var ct=""; 
                   if($scope.polList.length>0){   
                       console.log($scope.agencytariffData.lpol);
                       $scope.agencytariffData.port ='';
                      angular.forEach($scope.agencytariffData.lpol, function (item, key) {
                          console.log("port")
                          console.log(item);
                          if(ct==""){
                              ct = "'"+item.id+"'";
                          }else{
                              ct +=",'"+ item.id+"'";
                          }       
                          $scope.agencytariffData.port = ct;
                          console.log("pod selected")
                           console.log( $scope.agencytariffData.port)
                      });
                   }
                
                   else{
                       $scope.polList = [];
                       $scope.polList = 'Select';
                   }
                }
            });
            $("#port").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 2, false); 
			});
		}
	});*/
	
	$http.get('app/TransQuot/getPort').success(function(datas) {
        $scope.polList = datas;
        $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
            $("#port").multiselect({
                maxHeight: 200,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                       $scope.agencytariffData.podSeq ='';
                       $scope.agencytariffData.polSeq ='';

                  console.log(element);
                   var ct=""; 
                   if($scope.polList.length>0){   
                       console.log($scope.agencytariffData.lpol);
                       $scope.agencytariffData.port ='';
                      angular.forEach($scope.agencytariffData.lpol, function (item, key) {
                          console.log("port")
                          console.log(item);
                          if(ct==""){
                              ct = "'"+item.id+"'";
                          }else{
                              ct +=",'"+ item.id+"'";
                          }       
                          $scope.agencytariffData.port = ct;
                          console.log("pod selected")
                           console.log( $scope.agencytariffData.port)
                      });
                   }
                
                   else{
                       $scope.polList = [];
                       $scope.polList = 'Select';
                   }
                }
            });
            $("#port").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 2, false); 
        
    });

	/*$scope.getDropdownvalue = function() {
		$http.get('app/distance/getPort').success(function(datas) {
			console.log(datas.portList);
			$scope.polList = datas.portList;
			$scope.podList = datas.portList;
		});

	}

	$scope.getDropdownvalue();*/

	$scope.onChangeport = function(pod, pol) {

		if (pod != null && pol != null && pod != "" && pol != "") {
			if (pod == pol) {
				logger.logError("POL and POD names should be different");
			}
		} else {
		}
	};
});


app.controller('AgencytariffmasterfileeEditCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
	var path = $location.path();
    var splitPath = path.split("/");
    var selectedAgencytariffmasterCode = splitPath[splitPath.length - 1];

	$scope.agencytariffData = {
		agentId: '',
		port: '',
		todate: '',
		fromdate: '',
		agencytariffDataDet: [],
		atmidcode:''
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
		$scope.agencytariffData.agencytariffDataDet.push(drtable);
	}
	
	$scope.reset = function() {
		location.reload()
	};


	//add Row
	$scope.addCredRow = function(agencytariffDataDet) {
		var len = agencytariffDataDet.length;
		var table = {
			siNo: 0,
			fromdatefile: '',
			files: '',
			select: ''
		};
		table.siNo = len + 1;
		agencytariffDataDet.push(table);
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
		$scope.agencytariffData.agencytariffDataDet = $scope.tablerow;

	};

	$rootScope.uploadFile = function(element, index) {

		console.log(element.files[0]);
		$scope.files.push(element.files[0]);
		$scope.agencytariffData.agencytariffDataDet[index].files = element.files[0].name;

		$scope.excelfile = $scope.agencytariffData.agencytariffDataDet[index].files;
	}
	$scope.files = [];

	$scope.adduploadfiles = function() {
		var obj = []
		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			/* if($scope.agencytariffData.agencytariffDataDet[index].fileList==null){
							$scope.agencytariffData.agencytariffDataDet[index].fileList = [];
						}*/
			obj = $filter('filter')($scope.agencytariffData.agencytariffDataDet[index].files, {
				filename: $scope.excelfile.name
			}, true);
		}

		var file = $scope.excelfile.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.agencytariffData.agencytariffDataDet[index].files = [];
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
		var url = 'app/agencyTariffMaster/getEditList?atmidcode=' + selectedAgencytariffmasterCode;
		$http.get(url).success(function(result) {
			$scope.agencytariffData.agentId = result.agentId;
			$scope.agencytariffData.port = result.port;
			$scope.agencytariffData.fromdate = result.fromdate;
			$scope.agencytariffData.todate = result.todate;
			$scope.agencytariffData.atmidcode = result.atmidcode;
			$scope.agencytariffData.agencytariffDataDet = result.agencytariffDataDet;

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
	}

	$scope.getRateControlEditData(selectedAgencytariffmasterCode);


	$scope.cancel = function() {
		$scope.rateControlData = angular.copy($scope.rateControlDataClear);
		$state.go('app.master.general.Agencytariffmasterfile');
	}

	$scope.update = function(agencytariffDataForm, agencytariffData) {
		
		var objWholeData = {
            
            'fromdate' : agencytariffData.fromdate,
            'todate' : agencytariffData.todate,
            'port' : agencytariffData.type,
            'agentId' : agencytariffData.agentId,
            'atmidcode' : selectedAgencytariffmasterCode,
            'agencytariffDataDet' : agencytariffData.agencytariffDataDet
        };
		
		if ($scope.agencytariffData.agentId != undefined && $scope.agencytariffData.agentId != '') {
			if ($scope.agencytariffData.port != undefined && $scope.agencytariffData.port != '') {

						var alertmsg = "";

						angular.forEach($scope.agencytariffData.agencytariffDataDet, function(row, index) {

							var ind = index + 1;

							if (row.fromdatefile == undefined || row.fromdatefile == '') {
								alertmsg += "<br> " + "Please Enter the fromdate in Row " + ind;
							}

							if (row.files == undefined || row.files == '') {
								alertmsg += "<br> " + " Please Upload the File in Row " + ind;
							}
							
						});

						if (alertmsg == "") {

							// var SaveData = $scope.agencytariffData;           
							console.log("Save Detail");
							console.log(objWholeData);

							var myURL = 'app/agencyTariffMaster/update';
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
									$location.path("/master/tariffmaster/Agencytariffmasterfilelist");

								} else {

									logger.logError("Unable to Save!");
								}
							}).error(function(data) {
								logger.logSuccess("Already Exist!");
							});
						} else {
							logger.logError(alertmsg);
						}

			} else {
				logger.logError("Please Select The Port!");
			}

		} else {
			logger.logError("Please Select Name of the Agent!");
		}

	}

	$scope.FetchingValues = function(data) {
		if (data.$$hashKey == undefined) {
			$scope.rateControlData = angular.copy($scope.rateControlDataClear);
			$scope.agencytariffValidate.isEdit = false;
		} else {
			$scope.rateControlData.rateControlCode = data.rateControlCode;
			$scope.agencytariffValidate.isEdit = true;
		}
	}

});

/* View */

app.controller('AgencytariffmasterfileeViewCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
	var path = $location.path();
    var splitPath = path.split("/");
    var selectedAgencytariffmasterCode = splitPath[splitPath.length - 1];

	$scope.agencytariffData = {
		agentId: '',
		port: '',
		todate: '',
		fromdate: '',
		agencytariffDataDet: [],
		atmidcode:''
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
		var url = 'app/agencyTariffMaster/getEditList?atmidcode=' + selectedAgencytariffmasterCode;
		$http.get(url).success(function(result) {
			$scope.agencytariffData.agentId = result.agentId;
			$scope.agencytariffData.port = result.port;
			$scope.agencytariffData.fromdate = result.fromdate;
			$scope.agencytariffData.todate = result.todate;
			$scope.agencytariffData.atmidcode = result.atmidcode;
			$scope.agencytariffData.agencytariffDataDet = result.agencytariffDataDet;

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
	}

	$scope.getRateControlEditData(selectedAgencytariffmasterCode);


	$scope.cancel = function() {
		$scope.rateControlData = angular.copy($scope.rateControlDataClear);
		$state.go('app.master.general.Agencytariffmasterfile');
	}

});
