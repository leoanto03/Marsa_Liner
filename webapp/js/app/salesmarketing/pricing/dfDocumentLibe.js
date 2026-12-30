'use strict';
app.controller('dfDocumentLibeCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $timeout) {
	$scope.showExcel = true;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.dfdocList = [];
	$scope.itemsByPage = 150;


	$scope.dfdocument = {
		sector: '',
		dfid: '',
		customer: '',
		port: '',
		effectivefrom: ''
	}
	console.log("loading")
	// Fetch the agent list from the server
	$scope.getList = function() {
		var url = 'dfdoc/dfDocumentLib/docList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).then(function(response) {
			if (response.data.success && !utilsService.isUndefinedOrNull(response.data.dfdocList)) {
				$scope.dfdocList = response.data.dfdocList;
				console.log("Agent list retrieved:", $scope.dfdocList);
				sharedProperties.setObject($scope.emptyObject);
			}
		}, function(error) {
			logger.logError("Error retrieving agent list. Please try again.");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};

	// Initial call to fetch the agent list
	$scope.getList();

	//$scope.portList = [];
	$scope.sectorList = [];
	$scope.customerList = [];

	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}
	$scope.generateSel = function(id) {
		$("#" + id).multiselect({
			maxHeight: 200,
			includeSelectAllOption: true,
			disableIfEmpty: true,
			enableCaseInsensitiveFiltering: true,
			onDropdownHide: function(event) {

			}
		});
	}

	$scope.generateSel('port');
	$http.get('app/commonUtility/getPortList').success(function(datas) {
		$scope.polList = datas;
		$scope.cleardata('port');
	});

	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;
		console.log($scope.sectorList)
	}).error(function(data) {

	});

	$http.get('app/commonUtility/getCustomerList').success(function(datas) {
		$scope.customerList = datas;
		console.log($scope.customerList)
	}).error(function(data) {

	});

	console.log("loading")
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
	$rootScope.uploadAgentFile = function(actionFlag) {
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
			url: "dfdoc/dfDocumentLib/uploadfile",
			data: frmData,
			contentType: false,
			processData: false,
			success: function(result) {
				if (result.success) {
					logger.logSuccess(result.message);
					$scope.getList();
				} else {
					logger.logError(result.message);
					$scope.getList();
				}
			},
			error: function() {
				logger.logError("File upload failed.");
			}
		});
	};
	$scope.add = function() {
		console.log();
		$location.url('/dfDocumentLibe/Add');
	};

	// Edit functionality    
	$scope.editRow = function(dfdocList) {
		console.log(dfdocList);
		$location.url('/dfDocumentLibe/Add?dfid=' + dfdocList.dfid);
	};
	$scope.deleteRow = function(dfid) {
		$scope.dfid = dfid;
		ngDialog.open({
			template: 'quotationinvaild',
			scope: $scope
		});
	};


	$scope.deleteconfirm = function() {

		ngDialog.close();
		var myURL = '';

		myURL = 'dfdoc/dfDocumentLib/deletedoc?dfid=' + $scope.dfid;
		$http({
			url: myURL,
			data: $scope.dfid,
			method: 'post',
			dataType: 'json',
			headers: {
				'Accept': 'application/json',
				'Content-Type': 'application/json'
			}
		}).success(function(data) {
			if (data == true) {
				var tableData = $scope.rowCollection;
				$scope.result = [];

				logger.logSuccess("Invalid Quotation Successfully");
				$scope.getList();
			} else {
				logger.logError("Error in Delete Quotation!");
			}
		}).error(function(data) {
			logger.logSuccess("Error in Delete Quotation!");
		});
	}

	$scope.resetData = function() {
		$scope.dfdocument = {
			sector: '',
			customer: '',
			port: ''
		}
		$scope.cleardata('port');
		$scope.getList();
	}
	$scope.downloadFileNew = function() {
		$("#tbbulkExportNew").bind('click', function() {
		});
		$('#tbbulkExportNew').simulateClick('click');
	}
	$scope.excelReport = function(objTranslationItem) {
		$scope.dfdocument = objTranslationItem;

		$scope.dfdocument.port = $scope.checkundefined($scope.dfdocument.port) ? '' : $scope.dfdocument.port.join("-");

		if (($scope.dfdocument.sector != "" && $scope.dfdocument.sector != undefined) || ($scope.dfdocument.port != "" && $scope.dfdocument.port != undefined) ||
			($scope.dfdocument.customer != "" && $scope.dfdocument.customer != undefined)) {
			$http.post("dfdoc/dfDocumentLib/competitionExcelExport", $scope.dfdocument).success(function(response) {
				$('.exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/DF_Summary.xlsx" download="DF_Summary.xlsx"></a>');
				$("#tbExcelExport").bind('click', function() {
				});
				$('#tbExcelExport').simulateClick('click');
			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select at least one field for Search!..");
		}
	}



	$scope.viewReport = function(objTranslationItem) {
		$scope.dfdocument = objTranslationItem;
		$scope.dfdocument.port = $scope.checkundefined($scope.dfdocument.port) ? '' : $scope.dfdocument.port.join("-");

		if (($scope.dfdocument.sector != "" && $scope.dfdocument.sector != undefined) || ($scope.dfdocument.port != "" && $scope.dfdocument.port != undefined) ||
			($scope.dfdocument.customer != "" && $scope.dfdocument.customer != undefined)) {

			$http.post('dfdoc/dfDocumentLib/searchReport', $scope.dfdocument).success(function(datas) {
				$scope.dfdocList = datas.lDFDocumentReportBean;
			}).error(function(datas) {
			});

		} else {
			logger.logError("Please select at least one field for Search!..");
		}

	}


	$scope.verifiedRow = function() {
		logger.logError('Quotation already verified');
	}

	$scope.verifyRow = function(flag, dfid, objTranslationItem) {
		$scope.quotationNo = dfid;
		ngDialog.openConfirm({
			template:

				' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to verify the Quotation?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

				'    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
			plain: true,
			scope: $scope
		}).then(function(value) {
			$http.post('dfdoc/dfDocumentLib/verifyflag?dfCode=' + dfid + '&flag=' + flag).success(function(data) {
				objTranslationItem.verifyflag = flag
				logger.logSuccess("flag Updated Successfully");

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		});
	};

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

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

});


app.controller('dfDocumentLibeAddCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $filter, $timeout) {
	$scope.AgentData = {};
	$scope.portList = [];
	$scope.sectorList = [];
	$scope.customerList = [];
	$scope.termsofshipmentList = [];

	$scope.cancel = function() {
		$location.path("dfDocumentLibe/list");
	};

	$scope.getTermsOfShipment = function() {

		var data = {};
		data["id"] = "FIFO";
		data["text"] = "FI/FO";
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

		data = {};
		data["id"] = "TK/CY";
		data["text"] = "TK/CY";
		$scope.termsofshipmentList.push(data);

		data = {};
		data["id"] = "HK/TK";
		data["text"] = "HK/TK";
		$scope.termsofshipmentList.push(data);

		data = {};
		data["id"] = "TK/HK";
		data["text"] = "TK/HK";
		$scope.termsofshipmentList.push(data);

		data = {};
		data["id"] = "HK/HK";
		data["text"] = "HK/HK";
		$scope.termsofshipmentList.push(data);

	}
	
	$scope.TypeList = [{
		id: '1',
		text: 'Sell by MARSALINER'
	}, {
		id: '2',
		text: 'Buy by MARSALINER'
	}];
	
	
	$scope.contractList = [{
		id: '1',
		text: 'Multiple Port Pair'
	}, {
		id: '2',
		text: 'Round Trip'
	}, {
		id: '3',
		text: 'Legwise'
	}];
	$scope.BAFList = [{
		id: '1',
		text: 'YES'
	}, {
		id: '2',
		text: 'NO'
	}];
	$scope.getTermsOfShipment();

	$http.get('app/commonUtility/getPortList').success(function(datas) {
		$scope.polList = datas;
		$scope.cleardata('portsDropdown');
	});

	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;
		console.log($scope.sectorList)
	}).error(function(data) {

	});

	$http.get('app/commonUtility/getCustomerList').success(function(datas) {
		$scope.customerList = datas;
		console.log($scope.customerList)
	}).error(function(data) {

	});

	$scope.dfdocument = {
		sector: '',
		dfid: '',
		customer: '',
		contractType: '',
		port: '',
		effectivefrom: '',
		durationMonth: '',
		durationDays: '',
		bsateu: 0.0,
		bsawgt: 0.0,
		bsarate: 0.0,
		endon: '',
		remarks: '',
		dftype: '',
		files: [],
		fileList: [],

	}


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
			obj = $filter('filter')($scope.dfdocument.fileList, {
				filename: $scope.excelfile.name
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
							$scope.dfdocument.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								dfid: ''
							});
						}, 1000);

					}
				}
			});

		}

	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}


	$scope.edit = false;


	$scope.cleardata = function(id) {
		$timeout(function() {
			//$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$scope.generateSel = function(id) {
		// Initialize the dropdown
		$("#" + id).multiselect({
			maxHeight: 200,
			includeSelectAllOption: true,
			disableIfEmpty: true,
			enableCaseInsensitiveFiltering: true,

			onChange: function(option, checked) {
				var value = $(option).val();

				// Get existing selectionOrder directly from DOM each time
				var selectedOrder = $("#" + id).data("selectionOrder") || [];

				if (checked) {
					if (!selectedOrder.includes(value)) {
						selectedOrder.push(value);
					}
				} else {
					selectedOrder = selectedOrder.filter(function(val) {
						return val !== value;
					});
				}

				// Write it back to DOM
				$("#" + id).data("selectionOrder", selectedOrder);
				console.log("Updated order:", selectedOrder);
			}
		});

		// Handle pre-set selection from edit
		var initial = $("#" + id).data("initialSelection");
		if (initial && Array.isArray(initial)) {
			$("#" + id).multiselect('select', initial);
			$("#" + id).data("selectionOrder", initial.slice()); // clone so it's not linked
		}
	};


	// Clear, generate once
	$scope.cleardata('portsDropdown');
	$scope.generateSel('portsDropdown');

	// Load edit data
	if ($location.search().dfid != undefined) {
		var url = 'dfdoc/dfDocumentLib/editAgent?dfCode=' + $location.search().dfid;
		$http.get(url).success(function(data) {
			$scope.edit = true;
			$scope.dfdocument = data;
			$scope.dfdocument.port = data.port.split('-');

			// Convert ports to multiselect values
			var formattedValues = $scope.dfdocument.port.map(function(val) {
				return 'string:' + val;
			});

			// Set initial selection BEFORE generateSel is called
			$("#portsDropdown").data("initialSelection", formattedValues);

			// Now regenerate with restored values
			$scope.generateSel('portsDropdown');

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	}



	$scope.saveDF = function(dfdocument) {
		
		// Remove "string:" prefix from each value
		var cleaned = $("#portsDropdown").data("selectionOrder").map(function(val) {
			return val.replace(/^string:/, '');
		});

		$scope.dfdocument.port = $scope.checkundefined($scope.dfdocument) ? '' : cleaned.join("-");

		$http.post('dfdoc/dfDocumentLib/save', $scope.dfdocument).success(function(result) {
			if (result.success) {
				$scope.dfdocument.dfid = result.dfid;
				angular.forEach($scope.files, function(files, index) {
					var frmData = new FormData();
					frmData.append("file", files);
					frmData.append("dfid", result.dfid);
					$.ajax({
						type: "POST",
						url: "dfdoc/dfDocumentLib/saveuploadfile",
						data: frmData,
						contentType: false,
						processData: false,
						success: function(result) {
							logger.logSuccess("File Uploaded Sucessfully!");
							$location.path("dfDocumentLibe/list");
						}
					});
				});
				logger.logSuccess("DF Document Library added successfully");
				$location.path("dfDocumentLibe/list");
			} else {
				logger.logError(result.message);
				return false;
			}
		});

	};

	$scope.update = function(agentForm, obj) {
		
		// Remove "string:" prefix from each value
		var cleaned = $("#portsDropdown").data("selectionOrder").map(function(val) {
			return val.replace(/^string:/, '');
		});

		$scope.dfdocument.port = $scope.checkundefined($scope.dfdocument) ? '' : cleaned.join("-");


		$http.post('dfdoc/dfDocumentLib/updateAgent', obj).success(function(result) {
			console.log(result);
			if (result.success) {
				angular.forEach($scope.files, function(files, index) {
					var frmData = new FormData();
					frmData.append("file", files);
					frmData.append("dfid", result.dfid);
					$.ajax({
						type: "POST",
						url: "dfdoc/dfDocumentLib/saveuploadfile",
						data: frmData,
						contentType: false,
						processData: false,
						success: function(result) {
							logger.logSuccess("File Uploaded Sucessfully!");
						}
					});
				});
				logger.logSuccess('Updated Successfully');
				$location.path("dfDocumentLibe/list");
			} else {
				logger.logError('Not Updated');
			}
		});

	};


});
