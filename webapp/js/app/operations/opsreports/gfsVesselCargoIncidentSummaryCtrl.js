'use strict';
app.controller('gfsVesselCargoIncidentSummaryCtrl', function($scope, $rootScope, $http, sharedProperties, $location, logger, $log, ngDialog, $state, $modal, utilsService, $stateParams) {

	// ✅ Initialize pagination defaults
	$scope.limitCount = 10;
	$scope.offsetCount = 0;
	$scope.hideUploadIcon = true;
	$scope.hideEditIcon = true;

	$('#incidentDatePicker').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false,
		minDate: "01/01/2015"
	})

	// ✅ Main function to get cargo incident summary list
	$scope.getCargoIncidentSummaryList = function() {
		var limit = angular.isNumber($scope.limitCount) ? $scope.limitCount : 10;
		var offset = angular.isNumber($scope.offsetCount) ? $scope.offsetCount : 0;

		var url = 'app/gfsVesCargoInciSummary/list?limit=' + limit + '&offset=' + offset;

		$http.get(url).success(function(response) {
			if (response.success) {
				$scope.rowCollection = angular.copy(response.dataList);
			} else {
				logger.logError("Failed to load cargo incident summary list.");
			}
		}, function(error) {
			logger.logError("Error retrieving cargo incident summary. Please try again.");
		});

		$scope.offsetCount += $scope.limitCount;
	};
	// ✅ Load on page load
	$scope.getCargoIncidentSummaryList();

	// 🛡️ Safe navigation
	$scope.goToSummary = function() {
		$state.go('app.operations.opsreports.gfsvesselcargoincidentsummary');
	};

	// ✅ Route to Add page
	$scope.add = function() {
		$state.go('app.operations.opsreports.gfsvesselcargoincidentsummary-add');
	};

	// ✅ Navigate to Edit page
	$scope.editRow = function(item) {
		$state.go('app.operations.opsreports.gfsvesselcargoincidentsummary-edit', { slno: item.slno });
	};

	// ✅ Delete record
	$scope.deleteRow = function(item) {
		if (confirm("Are you sure you want to delete this cargo incident?")) {
			var url = 'app/gfsVesCargoInciSummary/delete?slno=' + item.slno;

			$http.get(url).success(function(response) {
				if (response.success) {
					logger.logSuccess("Cargo incident deleted successfully.");
					$state.reload(); // refresh list
				} else {
					logger.logError("Failed to delete cargo incident.");
				}
			}, function(error) {
				logger.logError("Server error while deleting cargo incident.");
			});
		} else {
			logger.logInfo("Deletion cancelled.");
		}
	};

	$scope.vesselList = [];
	$scope.voyageList = [];

	$scope.gfsvesselCargo = {
		vesselCode: '',
		voyageCode: '',
		validFrom: '',
		validTo: '',
		fileName: '',
		filePath: ''
	};

	$scope.reset = function() {
		$scope.gfsvesselCargo = {
			vesselCode: '',
			voyageCode: '',
			validFrom: '',
			validTo: '',
			fileName: '',
			filePath: ''
		};
	};

	// Get vessel dropdown
	$scope.getDropdownvalue = function() {
		$http.get('app/commonUtility/getVesselList').success(function(datas) {
			$scope.vesselList = datas;
		});
	};
	$scope.getDropdownvalue();

	// Watch for vessel selection and fetch voyage list
	$scope.$watch('gfsvesselCargo.vesselCode', function(newValue, oldValue) {
		if (newValue) {
			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
				$scope.voyageList = datas;
			});
		}
	});

	// Export Excel
	$scope.excelexport = function(gfsvesselCargo) {
		$scope.isClicked = true;
		$scope.gfsvesselCargo.filePath = "filePath/Gfs_Vessel_Cargo_Incident_Summay.xlsx";
		$scope.gfsvesselCargo.fileName = "Gfs_Vessel_Cargo_Incident_Summay.xlsx";
		
		var url = 'app/gfsVesCargoInciSummary/exportExcel';
		$http.post(url, gfsvesselCargo).success(function(data) {
			if (data.success == true) {
				$scope.isClicked = false;
				logger.logSuccess("Report Exported successfully!");
				$("#tbgfsvesselCargoExcelExport").bind('click', function() {
				});
				$('#tbgfsvesselCargoExcelExport').simulateClick('click');
			} else {
				$scope.isClicked = false;
				if (data.message != '') {
					logger.logError(data.message);
				} else {
					logger.logError("Error while Exporting the File");
				}
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
			$scope.isClicked = false;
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
	
	// File Upload Option
	$scope.fileUpload = function() {
		ngDialog.close();
		ngDialog.open({
			template: 'fileModal',
			scope: $scope
		});
	};

	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}

	$rootScope.closeFileDialog = function() {
		ngDialog.close();
	};

	$rootScope.uploadIncidentSummary = function() {
		ngDialog.close();
		var excelfile = $scope.excelfile;
		var fileExtension = excelfile.name;
		var fName = [];
		fName = fileExtension.split(".");

		var frmData = new FormData();
		frmData.append("file", excelfile);
		$.ajax({
			type: "POST",
			url: "app/gfsVesCargoInciSummary/uploadfile",
			data: frmData,
			contentType: false,
			processData: false,
			success: function(result) {
				if (result.success) {
					logger.logSuccess(result.message);
					$state.go('app.operations.opsreports.gfsvesselcargoincidentsummary');
				} else {
					logger.logError(result.message);
				}

			}

		});
	}

});
// ADD Controller
app.controller('gfsVesselCargoIncidentSummaryAdd', function($scope, $rootScope, $http, sharedProperties, $location, logger, $log, ngDialog, $state, $modal, utilsService, $stateParams, $filter, $timeout) {

	$scope.gfsCargoSum = {
		vesselId: '',
		voyageNo: '',
		sector: '',
		incidentDate: '',
		pol: '',
		customer: '',
		claimAmount: '',
		commodity: '',
		remark: '',
		claimee: '',
		isAmountRec: 'N',
		amountRec: '',
		files: []
	};

	$scope.port = [];
	$scope.sectorList = [];
	$scope.isEditMode = false;
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.customerList = [];

	// ✅ Load Sector List
	$scope.getSectorList = function() {
		$http.get('app/commonUtility/getSectorList').success(function(response) {
			if (response.length > 0) {
				$scope.sectorList = response;
			} else {
				logger.logError("Failed to load sector list.");
			}
		}, function(error) {
			logger.logError("Error fetching sector list.");
		});
	};
	$scope.getSectorList();

	// ✅ Get vessel list based on sector selected
	$scope.$watch('gfsCargoSum.sector', function(newValue) {
		if (newValue) {
			$http.get('app/commonUtility/getSectorVessel?sectorCode=' + newValue).success(function(data) {
				$scope.vesselList = data;
				$scope.vesselList.sort((a, b) => a.text.localeCompare(b.text));
			}).error(function() {
				logger.logError("Unable to fetch vessel list.");
			});
		} else {
			$scope.vesselList = [];
			$scope.gfsCargoSum.vesselId = '';
		}
	});

	// ✅ Get voyage list based on selected vessel
	$scope.$watch('gfsCargoSum.vesselId', function(newValue) {
		if (newValue) {
			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(response) {
				$scope.voyageList = response || [];

				// ✳️ Restore voyageNo on edit
				if ($scope.isEditMode && $scope.gfsCargoSum.voyageNo) {
					const found = $scope.voyageList.find(
						item => item.id === $scope.gfsCargoSum.voyageNo
					);
					if (found) {
						$scope.gfsCargoSum.voyageNo = found.id;
					} else {
						$scope.gfsCargoSum.voyageNo = '';
					}
				} else {
					// Clear selection in add mode
					$scope.gfsCargoSum.voyageNo = '';
				}
			});
		} else {
			$scope.voyageList = [];
			$scope.gfsCargoSum.voyageNo = '';
		}
	});

	// ✅ Load Port List
	$scope.getPortList = function() {
		$http.get('app/commonUtility/getPort').success(function(response) {
			if (response.success) {
				$scope.port = response.commonUtilityBean;
			} else {
				logger.logError("Failed to load POL list.");
			}
		}, function(error) {
			logger.logError("Error fetching POL list.");
		});
	};
	$scope.getPortList();

	// ✅ Load Customer List
	$scope.loadCustomerList = function() {
		$http.get('app/gfsVesCargoInciSummary/customerList')
			.success(function(response) {
				if (response) {
					$scope.customerList = response; // simple string array: ['XYZ', 'ABC']
				}
			}, function(error) {
				logger.logError("Error loading customer list");
			});
	};
	$scope.loadCustomerList();

	// ✅ Cancel and go back to list
	$scope.cancel = function() {
		$state.go('app.operations.opsreports.gfsvesselcargoincidentsummary');
	};

	// ✅ Reset the form
	$scope.resetForm = function() {
		if ($scope.isEditMode) {
			$http.get('app/gfsVesCargoInciSummary/editSummary?slno=' + slno).success(function(response) {
				if (response.success) {
					$scope.gfsCargoSum = angular.copy(response.gfsVesCarInc);
				}
			}, function(error) {
				logger.logError("Error resetting form.");
			});
		} else {
			$scope.gfsCargoSum = {
				sector: '',
				incidentDate: '',
				vesselId: '',
				voyageNo: '',
				pol: '',
				customer: '',
				claimAmount: '',
				commodity: '',
				remark: '',
				claimee: '',
				isAmountRec: '',
				amountRec: '',
				files: []
			};
		}
	};
	
	// FILE UPLOAD START
	
	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}
	$scope.files = [];

	$scope.gfsCargoSum.files = [];
	$scope.adduploadfiles = function() {
		debugger
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.gfsCargoSum.files, {
				filename: $scope.excelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + "same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$timeout(function() {
				$scope.files.push($scope.excelfile);
				$scope.gfsCargoSum.files.push({
					filename: $scope.excelfile.name,
					filepath: '',
					slno: ''
				});

			}, 1000);
		}
	}

	$scope.deleteuploadfiles = function(filename) {
		$scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.delete1 = [];
		$scope.add1 = [];

		$scope.tempfiles = $scope.gfsCargoSum.files;

		for (var i = 0; i < $scope.tempfiles.length; i++) {
			if (filename == $scope.tempfiles[i].filename) {

				$scope.delete1.push($scope.tempfiles[i]);
				$scope.delete1 = [];

			} else {

				$scope.add1.push($scope.tempfiles[i]);

			}
			$scope.gfsCargoSum.files = $scope.delete1;
			$scope.gfsCargoSum.files = $scope.add1;

		}

	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.downloadNewFile = function(id) {
		$("#cargoIncFileDownload" + id).bind('click', function() {
			// alert('clicked');

		});
		$("#cargoIncFileDownload" + id).simulateClick('click');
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
	
	// FILE UPLOAD END

	$scope.save = function() {
		var url = 'app/gfsVesCargoInciSummary/save';
		$http.post(url, $scope.gfsCargoSum).success(function(response) {
			if (response.success) {
				
				if ($scope.files.length > 0) {
						angular.forEach($scope.files, function(files, index) {
							var slno = response.slno;
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("slno", slno);
							$.ajax({
								type: "POST",
								url: "app/gfsVesCargoInciSummary/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
								}
							});
						});
					}
					
				logger.logSuccess("Cargo incident saved successfully!");
				$state.go('app.operations.opsreports.gfsvesselcargoincidentsummary');
			} else {
				logger.logError(response.message || "Error in Save!");
			}
		}, function(error) {
			logger.logError("Server error during submission.");
		});
	};

	// ✏️ Edit //////
	var slno = $stateParams.slno;

	if (slno) {
		$scope.isEditMode = true;

		$http.get('app/gfsVesCargoInciSummary/editSummary?slno=' + slno).success(function(response) {
			if (response.success) {
				$scope.gfsCargoSum = angular.copy(response.gfsVesCarInc);
				$scope.gfsCargoSum.files = response.gfsVesCarInc.files;
			} else {
				logger.logError("Failed to load data for edit.");
			}
		}, function(error) {
			logger.logError("Error loading cargo incident data.");
		});
	}

	// ✏️ Update existing entry
	$scope.update = function() {
		var url = 'app/gfsVesCargoInciSummary/update';
		$http.post(url, $scope.gfsCargoSum).success(function(response) {
			if (response.success) {
				
				if ($scope.files.length > 0) {
						angular.forEach($scope.files, function(files, index) {
							var slno = $stateParams.slno;
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("slno", slno);
							$.ajax({
								type: "POST",
								url: "app/gfsVesCargoInciSummary/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
								}
							});
						});
					}
					
				logger.logSuccess("Cargo incident updated successfully!");
				$state.go('app.operations.opsreports.gfsvesselcargoincidentsummary');
			} else {
				logger.logError(response.message || "Update failed!");
			}
		}, function(error) {
			logger.logError("Server error during update.");
		});
	};

});


