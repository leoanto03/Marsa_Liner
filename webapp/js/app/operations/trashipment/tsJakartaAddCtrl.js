'use strict';

app.controller('tsJakartaAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller, ngDialog,$filter,$timeout) {

    var maybeObject = {};
    maybeObject = sharedProperties.getObject();

    $scope.containerTypeList = [];
    $scope.currencyList = [];
    $scope.mloList = [];
    $scope.payerList = [];
    
    $scope.hideBreadcrumb=true;
    $scope.portCheck = false;

    $scope.containerTypeList = maybeObject.listRateControlBean;

    $scope.rateControlDataClear = {};
    $scope.rateControlData = {
        pol : '',
        pod : '',
        todate : '',
        fromdate : '',
        rateType : 'Both',
        currency : '',
        exchangeRate : '1',
        stack : '',
        shipment : '',
        portType:'',
        mlo:'',
		mloName:'',
		payerName:'',
		payer: '',
		files: [],
		fileList: []
    };

    $scope.stackList = [
      //  {id: 'IWS', text: 'IWS'},
        {id: 'MARSALINER', text: 'MARSALINER'},
        {id: 'TGX', text: 'TGX'},
        {id: 'TASS', text: 'TASS'}
      ];
    
    $scope.getDropdownValue = function() {
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas.currencyList;
        }).error(function(data) {
        });
        
         $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        debugger;
        $scope.mloList = datas;
    }).error(function(datas) {
        $scope.mloList = [];
    });

    }
    $scope.getDropdownValue();
    
    
	$scope.$watch('rateControlData.mlo', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			var url = 'app/deadFreightQuotation/getPayerList?customer=' + newValue;
			$http.get(url).success(function(datas) {
				$scope.payerList = datas.payerList;
			});
		}

	});
    
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FIFO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/FO";
        data["text"] = "CY/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/CY";
        data["text"] = "FI/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/HK";
        data["text"] = "FI/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/FO";
        data["text"] = "HK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/CY";
        data["text"] = "HK/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/HK";
        data["text"] = "CY/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "CY/CY";
        data["text"] = "CY/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/TK";
        data["text"] = "FI/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/FO";
        data["text"] = "TK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
        $scope.termsofshipmentList.push(data);
    }
    $scope.termsofshipmentList = [];
    $scope.getTermsOfShipment();

    $scope.checked = false;

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $scope.rateControlValidate = {
        isEdit : false,
        rEdit : false
    };

    $scope.typelist = [];

    $scope.typelist.push('Both');
    $scope.typelist.push('Load');
    $scope.typelist.push('Discharge');

    $scope.rateControlDataClear = angular.copy($scope.rateControlData);

    $scope.cancelRateControl = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.salesmarketing.pricing.ratecontrol.ratecontrolList');
    }

    $scope.cancel = function() {
        $state.go('app.salesmarketing.transhipment.tsJakarta');
    };

    $scope.reset = function() {
        $scope.rateControlData.fromdate = data.fromdate;
        $scope.rateControlData.todate = data.todate;
    };

    $scope.getCalc = function(index, rate) {

        console.log($scope.rateControlData.exchangeRate);
        console.log(rate);

        $scope.displayedCollection[index].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        if (index == 1) {

            $scope.displayedCollection[2].rate = rate;
            $scope.displayedCollection[2].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 3) {
            $scope.displayedCollection[6].rate = rate;
            $scope.displayedCollection[8].rate = rate;
            $scope.displayedCollection[12].rate = rate;
            $scope.displayedCollection[14].rate = rate;

            $scope.displayedCollection[6].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[8].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[12].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[14].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 4) {
            $scope.displayedCollection[5].rate = rate;
            $scope.displayedCollection[7].rate = rate;
            $scope.displayedCollection[9].rate = rate;
            $scope.displayedCollection[13].rate = rate;            
            $scope.displayedCollection[15].rate = rate;

            $scope.displayedCollection[5].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[7].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[9].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[13].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);            
            $scope.displayedCollection[15].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        }

    };

    $scope.getCalcAed = function(index, rateaed) {

        $scope.displayedCollection[index].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        if (index == 1) {

            $scope.displayedCollection[2].rateaed = rateaed;
            $scope.displayedCollection[2].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 3) {
            $scope.displayedCollection[6].rateaed = rateaed;
            $scope.displayedCollection[8].rateaed = rateaed;
            $scope.displayedCollection[12].rateaed = rateaed;
            $scope.displayedCollection[14].rateaed = rateaed;

            $scope.displayedCollection[6].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[8].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[12].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[14].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 4) {
            $scope.displayedCollection[5].rateaed = rateaed;
            $scope.displayedCollection[7].rateaed = rateaed;
            $scope.displayedCollection[9].rateaed = rateaed;
            $scope.displayedCollection[13].rateaed = rateaed;           
            $scope.displayedCollection[15].rateaed = rateaed;

            $scope.displayedCollection[5].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[7].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[9].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[13].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);            
            $scope.displayedCollection[15].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        }

    };

    $scope.exchagerateCalc = function() {
        for ( var i = 0; i < 16; i++) {
            $scope.displayedCollection[i].rateaed = (parseFloat($scope.displayedCollection[i].rate) * $scope.rateControlData.exchangeRate).toFixed(2);
        }
    };

    $scope.checkPort = function() {
        console.log(rateControlData.pol);
        if (rateControlData.pol == "AEJE1" || rateControlData.pol == "AEJE2" || rateControlData.pol == "AEJE3") {
            console.log(rateControlData.pol);
            rateControlData.currency = 'AED';
        }
    };

    $scope.$watch('rateControlData.pol', function(newValue, oldValue) {
        console.log(oldValue);
        console.log(newValue);

        if (newValue == "AEJE1" || newValue == "AEJE2" || newValue == "AEJE3") {
            $scope.rateControlData.currency = 'AED';
        } else {
            $scope.rateControlData.currency = '';
        }
        
        if (newValue == "INCOK") {
            $scope.portCheck = true;
        } else {
            $scope.portCheck = false;
        }

    });
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    //$scope.reasonField = true;
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.rateControlData.fileList, {
                filename: $scope.excelfile.name
            }, true);
        }


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			if ($scope.rateControlData.fileList == null) {
				$scope.rateControlData.fileList = [];
			}
			obj = $filter('filter')($scope.rateControlData.fileList, {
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
							$scope.rateControlData.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								customerCode: '',
								checkFlag: true
							});
						}, 1000);

					}
				}
			});

		}

	}
    
	$scope.deleteuploadfiles = function(filename, index) {

		$scope.tempfiles = [];
		$scope.tempfilename = [];
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			}

		});

		angular.forEach($scope.rateControlData.fileList, function(row, index) {
			if (filename != row.filename) {
				$scope.tempfilename.push(row);
			}

		});

		$scope.files = $scope.tempfiles;
		$scope.rateControlData.fileList = $scope.tempfilename;

	}
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    

    $scope.save = function(rateControlAddForm, rateControlData, rateControlValidate) {

        var isValid = true;
        var warningMsg = "";

        $scope.rateControlData.fromdate = $('#fromdate').val();
        $scope.rateControlData.todate = $('#todate').val();
        
		if ($scope.rateControlData.pol == 'INCOK' && $scope.rateControlData.portType == 'D') {
			$scope.rateControlData.portType = 'Domestic';
		} else if ($scope.rateControlData.pol == 'INCOK' &&  $scope.rateControlData.portType == 'I') {
			$scope.rateControlData.portType = 'International';
		} else { 
			$scope.rateControlData.portType = '';
		}

        var addRowData = rateControlData;
        var rateControlList = $scope.displayedCollection;
        
        var gtdata = JSON.stringify($("#handson0").handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            

		var objWholeData = {
			'mlo': rateControlData.mlo,
			'payer': rateControlData.payer,
			'pol': rateControlData.pol,
			'pod': rateControlData.pod,
			'fromdate': rateControlData.fromdate,
			'todate': rateControlData.todate,
			'rateType': rateControlData.rateType,
			'currency': rateControlData.currency,
			'exchangeRate': rateControlData.exchangeRate,
			'lratecontrol': rateControlList,
			'stack': rateControlData.stack,
			'shipment': rateControlData.shipment,
			'portType': rateControlData.portType,
			'handson' :gtJSON,
		};
        
        if ($scope.rateControlData.mlo == '') {
            warningMsg = "<li>Please Select the Customer!</li>";
            isValid = false;
        }
        
        if ($scope.rateControlData.payer == '') {
            warningMsg = "<li>Please select the Payer!</li>";
            isValid = false;
        }

        if ($scope.rateControlData.fromdate == '') {
            warningMsg = "<li>Please Enter From Date!</li>";
            isValid = false;
        }
        if ($scope.rateControlData.todate == '') {
            warningMsg += "<li>Please Enter To Date!</li>";
            isValid = false;
        }
        if ($scope.rateControlData.pol == '') {
            warningMsg += "<li>Please Select Port!</li>";
            isValid = false;
        }

        if ($scope.rateControlData.currency == '') {
            warningMsg += "<li>Please Select Currency!</li>";
            isValid = false;
        }

        if ($scope.rateControlData.exchangeRate == '') {
            warningMsg += "<li>Please Enter Exchange Rate!</li>";
            isValid = false;
        }

        if ($scope.rateControlData.exchangeRate == '') {
            warningMsg += "<li>Please Enter Exchange Rate!</li>";
            isValid = false;
        }

        if (rateControlData.pol == "AEJE1" || rateControlData.pol == "AEJE2" || rateControlData.pol == "AEJE3") {

            for ( var i = 0; i < 16; i++) {
                if (i == 1 || i == 2 || i == 4 || i == 5) {
                    if ($scope.displayedCollection[i].rateaed == 0.00 || $scope.displayedCollection[i].rateaed == 0) {
                        warningMsg = "<li>Please Enter values for D40, D45, M40, M45 Rates!</li>";
                        isValid = false;
                    }
                }
            }

        }
        
		if (rateControlData.pol == "INCOK" && (rateControlData.portType == undefined || rateControlData.portType == "")) {
			warningMsg += "<li>Please Select Port Type!</li>";
			isValid = false;

		}

        /*
         * if($scope.rateControlData.pod == ''){ warningMsg+="<li>Please
         * Select POD!</li>"; isValid=false; }
         */

        if (isValid) {

            var myURL = 'app/tsJakarta/add';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                if (data.success) {
					if ($scope.files.length > 0) {

						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotation", data.quotationNo);
							$.ajax({
								type: "POST",
								url: "app/tsJakarta/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									logger.logSuccess("Saved successfully!");
									$state.go('app.salesmarketing.transhipment.tsJakarta');
								}
							});
						});

					}else{
						logger.logSuccess("Saved successfully!");
									$state.go('app.salesmarketing.transhipment.tsJakarta');
					}
                    
                } else {
                    logger.logError("Not Saved!");
                }
            }).error(function(data) {
                logger.logError("Not Saved!");
            });

        } else {
            logger.logError("\n" + warningMsg);
            isValid = true;
        }

    }

    $scope.FetchContainerList = function() {
        $http.get('app/tsPortCost/getContainerTypeList').success(function(data) {
            $scope.containerTypeList = data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getDropdownvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            console.log(datas.portList);
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
        });

		$http.get('app/tsJakarta/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;
    
				$scope.doubleshowTable(0, 1);

				hideActivePapers(0, 'handson', $scope.surchargesData, $scope.container,'');
			}
		}).error(function(data) {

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
    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
    
    
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");

        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");

        }

    }
    
    
    function hideActivePapers(index, handsontable, data, container, approved) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF THC", "M20", "M40", "M45", "D20", "D40", "D45"],
            colWidths : [ 200, 50, 50, 50, 50, 50, 50 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
                "type" : "numeric"
            } ],
            autoWrapRow : true,
            contextMenu : false,

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type' && changes.length == 1) {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                    }

                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }

                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                if (approved != '' && approved != null && approved != undefined && approved != 'null') {
                    cellProperties.readOnly = true;
                    cellProperties.contextMenu = false; 
                }
                return cellProperties;
            }

        });

    }
    
});

app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});

app.controller('tsJakartaEditCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window,$filter,$timeout) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedRateControlCode = splitPath[splitPath.length - 1];
    $scope.portCheck = false;

    $scope.rateControlDataClear = {};

    $scope.rateControlValidate = {
        isEdit : true,
        rEdit : true
    }

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });

    $scope.portList = [];
    $scope.mloList = [];
    $scope.payerList = [];

	$scope.rateControlData = {
		mlo: '',
		mloName:'',
		payerName:'',
		payer: '',
		pol: '',
		pod: '',
		todate: '',
		fromdate: '',
		rateType: '',
		currency: '',
		exchangeRate: '1',
		stack: '',
		shipment: '',
		portType: '',
		files: [],
		fileList: []
    };

    $scope.currencyList = [];
    
    $scope.stackList = [
      //  {id: 'IWS', text: 'IWS'},
        {id: 'MARSALINER', text: 'MARSALINER'},
        {id: 'TGX', text: 'TGX'},
        {id: 'TASS', text: 'TASS'}
      ];

    $scope.getDropdownValue = function() {
	
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas.currencyList;
        }).error(function(data) {
        });
        
        $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        debugger;
        $scope.mloList = datas;
    }).error(function(datas) {
        $scope.mloList = [];
    });

    }

    $scope.getDropdownValue();
    
    $scope.$watch('rateControlData.mlo', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			var url = 'app/deadFreightQuotation/getPayerList?customer=' + newValue;
			$http.get(url).success(function(datas) {
				$scope.payerList = datas.payerList;
			});
		}

	});
    
    
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FIFO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/FO";
        data["text"] = "CY/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/CY";
        data["text"] = "FI/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/HK";
        data["text"] = "FI/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/FO";
        data["text"] = "HK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/CY";
        data["text"] = "HK/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/HK";
        data["text"] = "CY/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "CY/CY";
        data["text"] = "CY/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/TK";
        data["text"] = "FI/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/FO";
        data["text"] = "TK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
        $scope.termsofshipmentList.push(data);
    }
    $scope.termsofshipmentList = [];
    $scope.getTermsOfShipment();

    $scope.typelist = [];

    $scope.typelist.push('Both');
    $scope.typelist.push('Load');
    $scope.typelist.push('Discharge');

    $scope.getDropdownEditvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
        });

		$http.get('app/tsJakarta/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;
				
				$scope.getRateControlEditData(selectedRateControlCode);
				$scope.doubleshowTable(0, 1);

			}
		}).error(function(data) {

		});      
        
    }

    $scope.getDropdownEditvalue();
    
     $scope.$watch('rateControlData.pol', function(newValue, oldValue) {
        console.log(oldValue);
        console.log(newValue);
        
        if (newValue == "INCOK") {
            $scope.portCheck = true;
        } else {
            $scope.portCheck = false;
        }

    });

    $scope.containerTypeList = [];
    $scope.getSurchargeNOTDefault = [];

    $scope.getRateControlEditData = function(rccode) {
        var url = 'app/tsJakarta/getRateControlEditList?rateControlCode=' + rccode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.mlo = result.lratecontrol[0].mlo;
            $scope.rateControlData.mloName = result.lratecontrol[0].mloName;
            $scope.rateControlData.payerName = result.lratecontrol[0].payerName;
            $scope.rateControlData.payer = result.lratecontrol[0].payer;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.rateType = result.lratecontrol[0].rateType;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
            $scope.rateControlData.exchangeRate = result.lratecontrol[0].exchangeRate;
            $scope.rateControlData.stack = result.lratecontrol[0].stack;
            $scope.rateControlData.shipment = result.lratecontrol[0].shipment;
            $scope.rateControlData.createdDt = result.lratecontrol[0].createdDt;
            $scope.rateControlData.createdBy = result.lratecontrol[0].createdBy;
            $scope.rateControlData.fileList = result.files;
           /* $scope.containerTypeList = result.lratecontrol[0].lratecontrol;
			if (result.lratecontrol[0].portType == 'Domestic') {
				$scope.rateControlData.portType = 'D';
			} else if (result.lratecontrol[0].portType == 'International') {
				$scope.rateControlData.portType = 'I';
			} */
            
            if($scope.rateControlData.shipment==null || $scope.rateControlData.shipment==undefined){
                $scope.rateControlData.shipment='' 
            }
			
			hideActivePapers(0, 'handson',result.lratecontrol[0].handson, $scope.container,'');

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getRateControlEditData(selectedRateControlCode);

    /*
     * $scope.onChangeport = function(pod, pol) {
     * 
     * if (pod != null && pol != null && pod != "" && pol != "") { if (pod ==
     * pol) { alert("POL and POD names should be different"); } } else { } };
     */

    $scope.FetchEditContainerType = function() {
        $http.get('app/tsPortCost/getContainerTypeList').success(function(data) {
            $scope.containerTypeList = data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.cancel = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.salesmarketing.transhipment.tsJakarta');
    }

    $scope.getCalc = function(index, rate) {

        console.log($scope.rateControlData.exchangeRate);
        console.log(rate);

        $scope.displayedCollection[index].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        if (index == 1) {

            $scope.displayedCollection[2].rate = rate;
            $scope.displayedCollection[2].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 3) {
            $scope.displayedCollection[6].rate = rate;
            $scope.displayedCollection[8].rate = rate;
            $scope.displayedCollection[12].rate = rate;
            $scope.displayedCollection[14].rate = rate;

            $scope.displayedCollection[6].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[8].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[12].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[14].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 4) {
            $scope.displayedCollection[5].rate = rate;
            $scope.displayedCollection[7].rate = rate;
            $scope.displayedCollection[9].rate = rate;
            $scope.displayedCollection[13].rate = rate;
            $scope.displayedCollection[15].rate = rate;


            $scope.displayedCollection[5].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[7].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[9].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[13].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);            
            $scope.displayedCollection[15].rateaed = (parseFloat(rate) * $scope.rateControlData.exchangeRate).toFixed(2);

        }

    };

    $scope.getCalcAed = function(index, rateaed) {

        $scope.displayedCollection[index].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        if (index == 1) {

            $scope.displayedCollection[2].rateaed = rateaed;
            $scope.displayedCollection[2].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 3) {
            $scope.displayedCollection[6].rateaed = rateaed;
            $scope.displayedCollection[8].rateaed = rateaed;
            $scope.displayedCollection[12].rateaed = rateaed;
            $scope.displayedCollection[14].rateaed = rateaed;

            $scope.displayedCollection[6].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[8].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[12].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[14].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        } else if (index == 4) {
            $scope.displayedCollection[5].rateaed = rateaed;
            $scope.displayedCollection[7].rateaed = rateaed;
            $scope.displayedCollection[9].rateaed = rateaed;
            $scope.displayedCollection[13].rateaed = rateaed;            
            $scope.displayedCollection[15].rateaed = rateaed;

            $scope.displayedCollection[5].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[7].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[9].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);
            $scope.displayedCollection[13].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);            
            $scope.displayedCollection[15].rate = (parseFloat(rateaed) / $scope.rateControlData.exchangeRate).toFixed(2);

        }

    };

    $scope.exchagerateCalc = function() {
        for ( var i = 0; i < 16; i++) {
            $scope.displayedCollection[i].rateaed = (parseFloat($scope.displayedCollection[i].rate) * $scope.rateControlData.exchangeRate).toFixed(2);
        }
    };
    
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.rateControlData.fileList, {
                filename: $scope.excelfile.name
            }, true);
        }


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			if ($scope.rateControlData.fileList == null) {
				$scope.rateControlData.fileList = [];
			}
			obj = $filter('filter')($scope.rateControlData.fileList, {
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
							$scope.rateControlData.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								customerCode: '',
								checkFlag: true
							});
						}, 1000);

					}
				}
			});

		}

	}
    
	$scope.deleteuploadfiles = function(filename, index) {

		$scope.tempfiles = [];
		$scope.tempfilename = [];
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			}

		});

		angular.forEach($scope.rateControlData.fileList, function(row, index) {
			if (filename != row.filename) {
				$scope.tempfilename.push(row);
			}

		});

		$scope.files = $scope.tempfiles;
		$scope.rateControlData.fileList = $scope.tempfilename;

	}
	
	$scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $scope.save = function(rateControlAddForm, rateControlData, rateControlValidate) {

        var isValid = true;
        var warningMsg = "";

        var addRowData = rateControlData;

        var rateControlList = $scope.displayedCollection;

        $scope.rateControlData.fromdate = $('#fromdate').val();
        $scope.rateControlData.todate = $('#todate').val();
        
        if ($scope.rateControlData.pol == 'INCOK' && $scope.rateControlData.portType == 'D') {
			$scope.rateControlData.portType = 'Domestic';
		} else if ($scope.rateControlData.pol == 'INCOK' &&  $scope.rateControlData.portType == 'I') {
			$scope.rateControlData.portType = 'International';
		} else { 
			$scope.rateControlData.portType = '';
		}
		
		 var gtdata = JSON.stringify($("#handson0").handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);

        var objWholeData = {
			'mlo': rateControlData.mlo,
			'payer': rateControlData.payer,
            'pol' : rateControlData.pol,
            'pod' : rateControlData.pod,
            'fromdate' : rateControlData.fromdate,
            'todate' : rateControlData.todate,
            'rateType' : rateControlData.rateType,
            'currency' : rateControlData.currency,
            'exchangeRate' : rateControlData.exchangeRate,
            'rateControlCode' : selectedRateControlCode,
            'lratecontrol' : rateControlList,
            'stack' : rateControlData.stack,
            'shipment' : rateControlData.shipment,
             'portType' : rateControlData.portType,
             'handson' : gtJSON
        };
        
        if ($scope.rateControlData.mlo == '') {
            warningMsg = "<li>Please Select the Customer!</li>";
            isValid = false;
        }
        
        if ($scope.rateControlData.payer == '') {
            warningMsg = "<li>Please select the Payer!</li>";
            isValid = false;
        }

        if ($scope.rateControlData.fromdate == '') {
            warningMsg = "<li>Please Enter From Date!</li>";
            isValid = false;
        }
        if ($scope.rateControlData.todate == '') {
            warningMsg += "<li>Please Enter To Date!</li>";
            isValid = false;
        }
        if ($scope.rateControlData.pol == '') {
            warningMsg += "<li>Please Select POL!</li>";
            isValid = false;
        }
        if (rateControlData.pol == "INCOK" && (rateControlData.portType == undefined || rateControlData.portType == "")) {
			warningMsg += "<li>Please Select Port Type!</li>";
			isValid = false;
			
		}

        if (isValid) {

            var myURL = 'app/tsJakarta/update';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                if (data.success) {
                   if ($scope.files.length > 0) {

						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotation", data.quotationNo);
							$.ajax({
								type: "POST",
								url: "app/tsJakarta/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									logger.logSuccess("Updated successfully!");
									$state.go('app.salesmarketing.transhipment.tsJakarta');
								}
							});
						});

					}else{
						logger.logSuccess("Saved successfully!");
									$state.go('app.salesmarketing.transhipment.tsJakarta');
					}
                } else {
                    logger.logError("Error While Updating!");
                }
            }).error(function(data) {
                logger.logError("Error While sendidng JSON!");
            });

        } else {
            logger.logError("\n" + warningMsg);
            isValid = true;
        }

    }

    $scope.FetchingValues = function(data) {
        if (data.$$hashKey == undefined) {
            $scope.rateControlData = angular.copy($scope.rateControlDataClear);
            $scope.rateControlValidate.isEdit = false;
        } else {
            $scope.rateControlData.rateControlCode = data.rateControlCode;
            $scope.rateControlValidate.isEdit = true;
        }
    }
    
	$scope.doubleshowTable = function(index, row) {

		$("#handsondiv" + index).css("display", "block");
		$scope.addindex = index;
		
	}
    
    
    function hideActivePapers(index, handsontable, data, container, approved) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF THC", "M20", "M40", "M45", "D20", "D40", "D45"],
            colWidths : [ 200, 50, 50, 50, 50, 50, 50 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
                "type" : "numeric"
            } ],
            autoWrapRow : true,
            contextMenu : false,

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type' && changes.length == 1) {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                    }

                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }

                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                if (approved != '' && approved != null && approved != undefined && approved != 'null') {
                    cellProperties.readOnly = true;
                    cellProperties.contextMenu = false; 
                }
                return cellProperties;
            }

        });

    }

});

/* View */

app.controller('tsJakartaViewCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window,$filter,$timeout) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedRateControlCode = splitPath[splitPath.length - 1];

    $scope.rateControlDataClear = {};

    $scope.rateControlValidate = {
        isEdit : true,
        rEdit : true
    }

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });

    $scope.portList = [];

	$scope.rateControlData = {
		mlo: '',
		mloName:'',
		payerName:'',
		payer: '',
		pol: '',
		pod: '',
		todate: '',
		fromdate: '',
		rateType: '',
		stack: '',
		shipment: ''
	};

    $scope.typelist = [];

    $scope.typelist.push('Both');
    $scope.typelist.push('Load');
    $scope.typelist.push('Discharge');

    $scope.getDropdownEditvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
        });
        
        $http.get('app/tsJakarta/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;
				
				$scope.getRateControlEditData(selectedRateControlCode);
				$scope.doubleshowTable(0, 1);

			}
		}).error(function(data) {

		});      
    }

    $scope.getDropdownEditvalue();
    
    

    $scope.stackList = [
          // {id: 'IWS', text: 'IWS'},
           {id: 'MARSALINER', text: 'MARSALINER'},
           {id: 'TGX', text: 'TGX'},
           {id: 'TASS', text: 'TASS'}
         ];
         
         
          $scope.getTermsOfShipment = function() {

           var data = {};
           data["id"] = "FIFO";
           data["text"] = "FIFO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/FO";
           data["text"] = "CY/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/CY";
           data["text"] = "FI/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/HK";
           data["text"] = "FI/HK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "HK/FO";
           data["text"] = "HK/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "HK/CY";
           data["text"] = "HK/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/HK";
           data["text"] = "CY/HK";
           $scope.termsofshipmentList.push(data);

           data = {};
           data["id"] = "CY/CY";
           data["text"] = "CY/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/TK";
           data["text"] = "FI/TK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "TK/FO";
           data["text"] = "TK/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/TK";
           data["text"] = "CY/TK";
           $scope.termsofshipmentList.push(data);
       }
       $scope.termsofshipmentList = [];
       $scope.getTermsOfShipment();

    $scope.containerTypeList = [];
    $scope.getSurchargeNOTDefault = [];
    
    $scope.getRateControlEditData = function(selectedRateControlCode) {
        var url = 'app/tsJakarta/getRateControlEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.mlo = result.lratecontrol[0].mlo;
            $scope.rateControlData.mloName = result.lratecontrol[0].mloName;
            $scope.rateControlData.payerName = result.lratecontrol[0].payerName;
            $scope.rateControlData.payer = result.lratecontrol[0].payer;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
            // $scope.rateControlData.pod=result.lratecontrol[0].pod;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.rateType = result.lratecontrol[0].rateType;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
            $scope.rateControlData.exchangeRate = result.lratecontrol[0].exchangeRate;
            $scope.rateControlData.stack = result.lratecontrol[0].stack;
            $scope.rateControlData.shipment = result.lratecontrol[0].shipment;
            $scope.rateControlData.createdDt = result.lratecontrol[0].createdDt;
            $scope.rateControlData.createdBy = result.lratecontrol[0].createdBy;
            $scope.rateControlData.fileList = result.files;
            //$scope.containerTypeList = result.lratecontrol[0].lratecontrol;
            
            hideActivePapers(0, 'handson',result.lratecontrol[0].handson, $scope.container,'');

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getRateControlEditData(selectedRateControlCode);

    $scope.onChangeport = function(pod, pol) {

        if (pod != null && pol != null && pod != "" && pol != "") {
            if (pod == pol) {
                alert("POL and POD names should be different");
            }
        } else {
        }
    };

    $scope.FetchEditContainerType = function() {
        $http.get('app/tsPortCost/getContainerTypeList').success(function(data) {
            $scope.containerTypeList = data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.cancel = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.salesmarketing.transhipment.tsJakarta');
    }

    $scope.FetchingValues = function(data) {
        if (data.$$hashKey == undefined) {
            $scope.rateControlData = angular.copy($scope.rateControlDataClear);
            $scope.rateControlValidate.isEdit = false;
        } else {
            $scope.rateControlData.rateControlCode = data.rateControlCode;
            $scope.rateControlValidate.isEdit = true;
        }
    }
    
    
	
	$scope.doubleshowTable = function(index, row) {

		$("#handsondiv" + index).css("display", "block");
		$scope.addindex = index;
		
	}
    
    
    function hideActivePapers(index, handsontable, data, container, approved) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF THC", "M20", "M40", "M45", "D20", "D40", "D45"],
            colWidths : [ 200, 50, 50, 50, 50, 50, 50 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
                "type" : "numeric"
            } ],
            autoWrapRow : true,
            contextMenu : false,

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type' && changes.length == 1) {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                    }

                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }

                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};

              //  if (approved != '' && approved != null && approved != undefined && approved != 'null') {
                    cellProperties.readOnly = true;
                    cellProperties.contextMenu = false; 
                //}
                return cellProperties;
            }

        });

    }

});
/* Copy */
app.controller('tsJakartaCopyCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller, ngDialog,$filter,$timeout) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedRateControlCode = splitPath[splitPath.length - 1];

    $scope.rateControlDataClear = {};

    $scope.rateControlValidate = {
        isEdit : true,
        rEdit : true
    }

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });

    $scope.portList = [];
    $scope.oldrateControlData = {};

	$scope.rateControlData = {
		mlo: '',
		mloName:'',
		payerName:'',
		payer: '',
		pol: '',
		pod: '',
		todate: '',
		fromdate: '',
		rateType: '',
		stack: '',
		shipment: '',
		files:[],
		filesList:[]
	};

    $scope.typelist = [];

    $scope.typelist.push('Both');
    $scope.typelist.push('Load');
    $scope.typelist.push('Discharge');

    $scope.getDropdownEditvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            $scope.polList = datas.portList;
            $scope.podList = datas.portList;
        });
        
        $http.get('app/tsJakarta/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;
				
				$scope.getRateControlEditData(selectedRateControlCode);
				$scope.doubleshowTable(0, 1);

			}
		}).error(function(data) {

		});  
		
    }

    $scope.getDropdownEditvalue();
    
    
     $scope.getDropdownValue = function() {
        $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas.currencyList;
        }).error(function(data) {
        });
        
         $http.get('app/commonUtility/getCustomerList').success(function(datas) {
        debugger;
        $scope.mloList = datas;
    }).error(function(datas) {
        $scope.mloList = [];
    });

    }
    $scope.getDropdownValue();
    
    $scope.$watch('rateControlData.mlo', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			var url = 'app/deadFreightQuotation/getPayerList?customer=' + newValue;
			$http.get(url).success(function(datas) {
				$scope.payerList = datas.payerList;
			});
		}

	});

    $scope.stackList = [
          // {id: 'IWS', text: 'IWS'},
           {id: 'MARSALINER', text: 'MARSALINER'},
           {id: 'TGX', text: 'TGX'},
           {id: 'TASS', text: 'TASS'}
         ];
         
         
          $scope.getTermsOfShipment = function() {

           var data = {};
           data["id"] = "FIFO";
           data["text"] = "FIFO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/FO";
           data["text"] = "CY/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/CY";
           data["text"] = "FI/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/HK";
           data["text"] = "FI/HK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "HK/FO";
           data["text"] = "HK/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "HK/CY";
           data["text"] = "HK/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/HK";
           data["text"] = "CY/HK";
           $scope.termsofshipmentList.push(data);

           data = {};
           data["id"] = "CY/CY";
           data["text"] = "CY/CY";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "FI/TK";
           data["text"] = "FI/TK";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "TK/FO";
           data["text"] = "TK/FO";
           $scope.termsofshipmentList.push(data);
           data = {};
           data["id"] = "CY/TK";
           data["text"] = "CY/TK";
           $scope.termsofshipmentList.push(data);
       }
       $scope.termsofshipmentList = [];
       $scope.getTermsOfShipment();

    $scope.containerTypeList = [];
    $scope.getSurchargeNOTDefault = [];
    
    $scope.getRateControlEditData = function(selectedRateControlCode) {
        var url = 'app/tsJakarta/getRateControlEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode = result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.mlo = result.lratecontrol[0].mlo;
            $scope.rateControlData.mloName = result.lratecontrol[0].mloName;
            $scope.rateControlData.payerName = result.lratecontrol[0].payerName;
            $scope.rateControlData.payer = result.lratecontrol[0].payer;
            $scope.rateControlData.pol = result.lratecontrol[0].pol;
            // $scope.rateControlData.pod=result.lratecontrol[0].pod;
            $scope.rateControlData.fromdate = result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate = result.lratecontrol[0].todate;
            $scope.rateControlData.rateType = result.lratecontrol[0].rateType;
            $scope.rateControlData.currency = result.lratecontrol[0].currency;
            $scope.rateControlData.exchangeRate = result.lratecontrol[0].exchangeRate;
            $scope.rateControlData.stack = result.lratecontrol[0].stack;
            $scope.rateControlData.shipment = result.lratecontrol[0].shipment;
            $scope.containerTypeList = result.lratecontrol[0].lratecontrol;
            $scope.rateControlData.fileList = result.files;
            
            $scope.oldrateControlData = angular.copy($scope.rateControlData);
            
            hideActivePapers(0, 'handson',result.lratecontrol[0].handson, $scope.container,'');

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getRateControlEditData(selectedRateControlCode);

    $scope.onChangeport = function(pod, pol) {

        if (pod != null && pol != null && pod != "" && pol != "") {
            if (pod == pol) {
                alert("POL and POD names should be different");
            }
        } else {
        }
    };

    $scope.FetchEditContainerType = function() {
        $http.get('app/tsPortCost/getContainerTypeList').success(function(data) {
            $scope.containerTypeList = data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.cancel = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.salesmarketing.transhipment.tsJakarta');
    }

    $scope.FetchingValues = function(data) {
        if (data.$$hashKey == undefined) {
            $scope.rateControlData = angular.copy($scope.rateControlDataClear);
            $scope.rateControlValidate.isEdit = false;
        } else {
            $scope.rateControlData.rateControlCode = data.rateControlCode;
            $scope.rateControlValidate.isEdit = true;
        }
    }
    
    
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.rateControlData.fileList, {
                filename: $scope.excelfile.name
            }, true);
        }


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			if ($scope.rateControlData.fileList == null) {
				$scope.rateControlData.fileList = [];
			}
			obj = $filter('filter')($scope.rateControlData.fileList, {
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
							$scope.rateControlData.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								customerCode: '',
								checkFlag: true
							});
						}, 1000);

					}
				}
			});

		}

	}
    
	$scope.deleteuploadfiles = function(filename, index) {

		$scope.tempfiles = [];
		$scope.tempfilename = [];
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			}

		});

		angular.forEach($scope.rateControlData.fileList, function(row, index) {
			if (filename != row.filename) {
				$scope.tempfilename.push(row);
			}

		});

		$scope.files = $scope.tempfiles;
		$scope.rateControlData.fileList = $scope.tempfilename;

	}
	
	$scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.checkFlag = false;
     
	$scope.saveAs = function(rateControlAddForm, rateControlData, rateControlValidate) {

		var isValid = true;
		var warningMsg = "";

		$scope.rateControlData.fromdate = $('#fromdate').val();
		$scope.rateControlData.todate = $('#todate').val();

		if ($scope.rateControlData.pol == 'INCOK' && $scope.rateControlData.portType == 'D') {
			$scope.rateControlData.portType = 'Domestic';
		} else if ($scope.rateControlData.pol == 'INCOK' && $scope.rateControlData.portType == 'I') {
			$scope.rateControlData.portType = 'International';
		} else {
			$scope.rateControlData.portType = '';
		}

		if ($scope.oldrateControlData.mlo == $scope.rateControlData.mlo && $scope.oldrateControlData.fromdate === $scope.rateControlData.fromdate 
		          && $scope.oldrateControlData.todate === $scope.rateControlData.todate && $scope.oldrateControlData.rateType === $scope.rateControlData.rateType) {
			$scope.checkFlag = true;
		}else{
			$scope.checkFlag = false;
		}

 var gtdata = JSON.stringify($("#handson0").handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);


		if (!$scope.checkFlag) {
			var addRowData = rateControlData;
			var rateControlList = $scope.displayedCollection;

			var objWholeData = {
				'mlo': rateControlData.mlo,
				'payer': rateControlData.payer,
				'pol': rateControlData.pol,
				'pod': rateControlData.pod,
				'fromdate': rateControlData.fromdate,
				'todate': rateControlData.todate,
				'rateType': rateControlData.rateType,
				'currency': rateControlData.currency,
				'exchangeRate': rateControlData.exchangeRate,
				'lratecontrol': rateControlList,
				'stack': rateControlData.stack,
				'shipment': rateControlData.shipment,
				'portType': rateControlData.portType,
				'handson' : gtJSON
			};

			if ($scope.rateControlData.mlo == '') {
				warningMsg = "<li>Please Select the Customer!</li>";
				isValid = false;
			}

			if ($scope.rateControlData.payer == '') {
				warningMsg = "<li>Please select the Payer!</li>";
				isValid = false;
			}

			if ($scope.rateControlData.fromdate == '') {
				warningMsg = "<li>Please Enter From Date!</li>";
				isValid = false;
			}
			if ($scope.rateControlData.todate == '') {
				warningMsg += "<li>Please Enter To Date!</li>";
				isValid = false;
			}
			if ($scope.rateControlData.pol == '') {
				warningMsg += "<li>Please Select Port!</li>";
				isValid = false;
			}

			if ($scope.rateControlData.currency == '') {
				warningMsg += "<li>Please Select Currency!</li>";
				isValid = false;
			}

			if ($scope.rateControlData.exchangeRate == '') {
				warningMsg += "<li>Please Enter Exchange Rate!</li>";
				isValid = false;
			}

			if ($scope.rateControlData.exchangeRate == '') {
				warningMsg += "<li>Please Enter Exchange Rate!</li>";
				isValid = false;
			}

			if (rateControlData.pol == "AEJE1" || rateControlData.pol == "AEJE2" || rateControlData.pol == "AEJE3") {

				for (var i = 0; i < 16; i++) {
					if (i == 1 || i == 2 || i == 4 || i == 5) {
						if ($scope.displayedCollection[i].rateaed == 0.00 || $scope.displayedCollection[i].rateaed == 0) {
							warningMsg = "<li>Please Enter values for D40, D45, M40, M45 Rates!</li>";
							isValid = false;
						}
					}
				}

			}

			if (rateControlData.pol == "INCOK" && (rateControlData.portType == undefined || rateControlData.portType == "")) {
				warningMsg += "<li>Please Select Port Type!</li>";
				isValid = false;

			}

			/*
			 * if($scope.rateControlData.pod == ''){ warningMsg+="<li>Please
			 * Select POD!</li>"; isValid=false; }
			 */

			if (isValid) {

				var myURL = 'app/tsJakarta/add';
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
					if (data.success) {
						if ($scope.files.length > 0) {

						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotation", data.quotationNo);
							$.ajax({
								type: "POST",
								url: "app/tsJakarta/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									logger.logSuccess("Saved successfully!");
									$state.go('app.salesmarketing.transhipment.tsJakarta');
								}
							});
						});

					}else{
						logger.logSuccess("Saved successfully!");
									$state.go('app.salesmarketing.transhipment.tsJakarta');
					}
					} else {
						logger.logError("Not Saved!");
					}
				}).error(function(data) {
					logger.logError("Not Saved!");
				});

			} else {
				logger.logError("\n" + warningMsg);
				isValid = true;
			}

		} else {
			logger.logError($scope.oldrateControlData.rateControlCode+" Valid Tariff is Available for (Rate Type: "+$scope.oldrateControlData.rateType+"---- Valid From: " +$scope.oldrateControlData.fromdate+ "---- Valid Till:"+$scope.oldrateControlData.todate+") for customer "+$scope.oldrateControlData.mloName+" .Kindly amend validity date (or) the Rate Type for the tariff");
		}

	}
	
	$scope.doubleshowTable = function(index, row) {

		$("#handsondiv" + index).css("display", "block");
		$scope.addindex = index;
		
	}
    
    
    function hideActivePapers(index, handsontable, data, container, approved) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF THC", "M20", "M40", "M45", "D20", "D40", "D45"],
            colWidths : [ 200, 50, 50, 50, 50, 50, 50 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
                "type" : "numeric"
            } ],
            autoWrapRow : true,
            contextMenu : false,

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type' && changes.length == 1) {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                    }

                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }

                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                if (approved != '' && approved != null && approved != undefined && approved != 'null') {
                    cellProperties.readOnly = true;
                    cellProperties.contextMenu = false; 
                }
                return cellProperties;
            }

        });

    }

});
